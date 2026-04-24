package com.guilhermedilio.tasklist.controller;

import com.guilhermedilio.tasklist.dto.TaskRequestDTO;
import com.guilhermedilio.tasklist.dto.UpdateTaskRequestDTO;
import com.guilhermedilio.tasklist.entity.Task;
import com.guilhermedilio.tasklist.entity.enums.StatusTask;
import com.guilhermedilio.tasklist.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class TaskControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper; // Transforma Objetos Java em JSON

  @Autowired
  private TaskRepository repository;

  @BeforeEach
  public void setUp() {
    repository.deleteAll();
  }

  @Test
  public void deveCriarUmaTarefaViaHttp() throws Exception {
    TaskRequestDTO dto = new TaskRequestDTO("Tarefa API", "Testando POST", "Detalhes");

    mockMvc.perform(post("/tasks") // Simula o verbo POST
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(dto))) // Envia o DTO como JSON

            // Validações (Asserts)
            .andExpect(status().isCreated()) // Espera Status 201
            .andExpect(jsonPath("$.name").value("Tarefa API")) // Verifica o corpo da resposta
            .andExpect(jsonPath("$.status").value("PENDENTE"));
  }

  @Test
  public void deveListarTodasAsTarefasViaHttp() throws Exception {
    repository.save(criarTaskBase());
    repository.save(criarTaskBase());

    mockMvc.perform(get("/tasks") // Simula o verbo GET
                    .contentType(MediaType.APPLICATION_JSON))

            .andExpect(status().isOk()) // Espera Status 200
            .andExpect(jsonPath("$").isArray()) // Espera um Array JSON
            .andExpect(jsonPath("$.length()").value(2)); // Com 2 itens
  }

  @Test
  public void deveBuscarTarefaPorIdViaHttp() throws Exception {
    Task savedTask = repository.save(criarTaskBase());

    mockMvc.perform(get("/tasks/" + savedTask.getId())
                    .contentType(MediaType.APPLICATION_JSON))

            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(savedTask.getId()))
            .andExpect(jsonPath("$.name").value("Tarefa Teste"));
  }

  @Test
  public void deveRetornar404AoBuscarIdInexistenteViaHttp() throws Exception {
    mockMvc.perform(get("/tasks/999")
                    .contentType(MediaType.APPLICATION_JSON))

            .andExpect(status().isNotFound()); // Espera o erro 404 que criamos no GlobalExceptionHandler!
  }

  @Test
  public void deveAtualizarTarefaParcialmenteViaHttp() throws Exception {
    Task savedTask = repository.save(criarTaskBase());

    // Manda atualizar so o nome
    UpdateTaskRequestDTO dto = new UpdateTaskRequestDTO("Nome Alterado via PATCH", null, null);

    mockMvc.perform(patch("/tasks/" + savedTask.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(dto)))

            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Nome Alterado via PATCH"))
            .andExpect(jsonPath("$.description").value("Desc Teste")); // Mantem a descrição antiga
  }

  @Test
  public void deveCompletarTarefaViaHttp() throws Exception {
    Task savedTask = repository.save(criarTaskBase());

    mockMvc.perform(patch("/tasks/" + savedTask.getId() + "/complete")
                    .contentType(MediaType.APPLICATION_JSON))

            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("CONCLUIDA"));
  }

  @Test
  public void deveDeletarTarefaViaHttp() throws Exception {
    Task savedTask = repository.save(criarTaskBase());

    mockMvc.perform(delete("/tasks/" + savedTask.getId())
                    .contentType(MediaType.APPLICATION_JSON))

            .andExpect(status().isNoContent()); // Espera o Status 204
  }

  // Método auxiliar igual aos outros testes
  private Task criarTaskBase() {
    return Task.builder()
            .name("Tarefa Teste")
            .description("Desc Teste")
            .details("Detalhes Teste")
            .status(StatusTask.PENDENTE)
            .build();
  }
}