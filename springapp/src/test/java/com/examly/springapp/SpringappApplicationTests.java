package com.examly.springapp;

import static org.junit.Assert.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.io.File;

import com.examly.springapp.model.Employee;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.Guest;
import com.examly.springapp.model.Task;
import com.examly.springapp.repository.GuestRepository;
import com.examly.springapp.service.EmployeeService;
import com.examly.springapp.service.EventService;
import com.examly.springapp.service.GuestService;
import com.examly.springapp.service.TaskService;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest (classes = SpringappApplication.class)
@AutoConfigureMockMvc
public class SpringappApplicationTests {

    @Autowired
    private MockMvc mockMvc;
 @MockBean
    private EventService eventService;

    @MockBean
    private TaskService taskService;
    @MockBean
    private EmployeeService employeeService;

    @MockBean
    private GuestService guestService;

    @MockBean
    private GuestRepository guestRepository;

    private static final String LOG_FOLDER_PATH = "logs";
    private static final String LOG_FILE_PATH = "logs/application.log";

    @Test
	void contextLoads() {
	}

    @Test
    public void CRUD_testCreateEmployee() throws Exception {
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setEmployeeName("John Doe");
        employee.setDesignation("Developer");
        employee.setTask(new Task());

        Mockito.when(employeeService.createOrUpdateEmployee(Mockito.any(Employee.class))).thenReturn(employee);

        mockMvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"employeeName\":\"John Doe\",\"designation\":\"Developer\",\"task\":{\"id\":1}}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.employeeName", is("John Doe")))
                .andExpect(jsonPath("$.designation", is("Developer")));
    }

    @Test
    public void CRUD_testGetEmployeeById() throws Exception {
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setEmployeeName("John Doe");
        employee.setDesignation("Developer");

        Mockito.when(employeeService.getEmployeeById(1L)).thenReturn(Optional.of(employee));

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employeeName", is("John Doe")))
                .andExpect(jsonPath("$.designation", is("Developer")));
    }

    @Test
    public void CRUD_testGetAllEmployees() throws Exception {
        Employee employee1 = new Employee();
        employee1.setId(1L);
        employee1.setEmployeeName("John Doe");

        Employee employee2 = new Employee();
        employee2.setId(2L);
        employee2.setEmployeeName("Jane Smith");

        Mockito.when(employeeService.getAllEmployees()).thenReturn(Arrays.asList(employee1, employee2));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].employeeName", is("John Doe")))
                .andExpect(jsonPath("$[1].employeeName", is("Jane Smith")));
    }

    @Test
    public void CRUD_testDeleteEmployee() throws Exception {
        Mockito.doNothing().when(employeeService).deleteEmployee(1L);

        mockMvc.perform(delete("/api/employees/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    public void CRUD_testCreateTask() throws Exception {
        Task task = new Task();
        task.setId(1L);
        task.setTaskName("Task 1");
        task.setEvent(new Event());

        Mockito.when(taskService.createTask(Mockito.any(Task.class))).thenReturn(task);

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"taskName\":\"Task 1\",\"event\":{\"id\":1}}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.taskName", is("Task 1")));
    }

    @Test
    public void CRUD_testGetTaskById() throws Exception {
        Task task = new Task();
        task.setId(1L);
        task.setTaskName("Task 1");

        Mockito.when(taskService.getTaskById(1L)).thenReturn(task);

        mockMvc.perform(get("/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.taskName", is("Task 1")));
    }

    @Test
    public void CRUD_testGetAllTasks() throws Exception {
        Task task1 = new Task();
        task1.setId(1L);
        task1.setTaskName("Task 1");

        Task task2 = new Task();
        task2.setId(2L);
        task2.setTaskName("Task 2");

        Mockito.when(taskService.getAllTasks()).thenReturn(Arrays.asList(task1, task2));

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].taskName", is("Task 1")))
                .andExpect(jsonPath("$[1].taskName", is("Task 2")));
    }

    @Test
    public void CRUD_testDeleteTask() throws Exception {
        Mockito.doNothing().when(taskService).deleteTask(1L);

        mockMvc.perform(delete("/tasks/1"))
                .andExpect(status().isOk());
    }

    @Test
    public void CRUD_testCreateEvent() throws Exception {
        Event event = new Event();
        event.setId(1L);
        event.setEventName("Event 1");

        Mockito.when(eventService.createOrUpdateEvent(Mockito.any(Event.class))).thenReturn(event);

        mockMvc.perform(post("/api/events")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"eventName\":\"Event 1\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.eventName", is("Event 1")));
    }
    
    @Test
    public void CRUD_testGetAllEvents() throws Exception {
        Event event1 = new Event();
        event1.setId(1L);
        event1.setEventName("Event 1");

        Event event2 = new Event();
        event2.setId(2L);
        event2.setEventName("Event 2");

        Mockito.when(eventService.getAllEvents()).thenReturn(Arrays.asList(event1, event2));

        mockMvc.perform(get("/api/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].eventName", is("Event 1")))
                .andExpect(jsonPath("$[1].eventName", is("Event 2")));
    }

    @Test
    public void CRUD_testDeleteEvent() throws Exception {
        Mockito.doNothing().when(eventService).deleteEvent(1L);

        mockMvc.perform(delete("/api/events/1"))
                .andExpect(status().isNoContent());
    }

// ______________________swagger_____________________

    @Test
    public void Swagger_testConfigurationFolder() {
        String directoryPath = "src/main/java/com/examly/springapp/config"; // Replace with the path to your directory
        File directory = new File(directoryPath);
        assertTrue(directory.exists() && directory.isDirectory());
    }

    @Test

    public void Swagger_testConfigFile() {

        String filePath = "src/main/java/com/examly/springapp/config/SwaggerConfig.java";

        // Replace with the path to your file

        File file = new File(filePath);

        assertTrue(file.exists() && file.isFile());

    }

    //________________________AOP____________________

    @Test
    void AOP_testAOPConfigFile() {
        // Path to the LoggingAspect class file
        String filePath = "src/main/java/com/examly/springapp/aspect/LoggingAspect.java";
        
        // Create a File object
        File file = new File(filePath);

        // Assert that the file exists and is a valid file
        assertTrue(file.exists() && file.isFile(), "LoggingAspect.java file should exist at the specified path.");
    }

    @Test
    void AOP_testAOPConfigFileAspect() throws Exception {
        // Path to the LoggingAspect class file
        Path aspectFilePath = Paths.get("src/main/java/com/examly/springapp/aspect/LoggingAspect.java");

        // Read the content of the aspect file
        String aspectFileContent = Files.readString(aspectFilePath);

        // Check if the file contains @Aspect annotation to ensure it's an Aspect class
        assertTrue(aspectFileContent.contains("@Aspect"), "The LoggingAspect.java should be annotated with @Aspect.");
    }

    

    @Test
    void AOP_testAspectLoggingStatements() throws Exception {
        // Path to the LoggingAspect class file
        Path aspectFilePath = Paths.get("src/main/java/com/examly/springapp/aspect/LoggingAspect.java");

        // Read the content of the aspect file
        String aspectFileContent = Files.readString(aspectFilePath);

        // Check if the logging statements are included for methods
        assertTrue(aspectFileContent.contains("logger.info"),
                "The LoggingAspect.java should contain logger.info statements for logging method execution.");
    }

    // ______________________LOG_____________________
    @Test
    public void LOG_testLogFolderAndFileCreation() {
        String LOG_FOLDER_PATH = "logs";
        String LOG_FILE_PATH = "logs/application.log";
        // Check if the "logs" folder exists
        File logFolder = new File(LOG_FOLDER_PATH);
        assertTrue(logFolder.exists(), "Log folder should be created");

        // Check if the "application.log" file exists inside the "logs" folder
        File logFile = new File(LOG_FILE_PATH);
        assertTrue(logFile.exists(), "Log file should be created inside 'logs' folder");
    }
// ______________________PAGINATION__________________________


@Test
void PaginateSorting_testPaginateGuestsControllers() throws Exception {
    Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/controller/GuestController.java");
    String entityFileContent = Files.readString(entityFilePath);
    assertTrue(entityFileContent.contains("Page<Guest>"), "GuestController should contain Page<Guest> for pagination");
}

// @Test
// void PaginateSorting_testPaginateGuestsService() throws Exception {
//     Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/service/GuestService.java");
//     String entityFileContent = Files.readString(entityFilePath);
//     assertTrue(entityFileContent.contains("Pageable"), "GuestService should contain Pageable for pagination");
// }

@Test
void PaginateSorting_testGetSortedGuests() throws Exception {
    Guest guest1 = new Guest();
    guest1.setName("Alice");

    Guest guest2 = new Guest();
    guest2.setName("Bob");

    Guest guest3 = new Guest();
    guest3.setName("Charlie");

    List<Guest> guests = Arrays.asList(guest1, guest2, guest3);
    guests.sort(Comparator.comparing(Guest::getName));

    when(guestService.getAllGuests(0, 10, "name", "asc")).thenReturn(new PageImpl<>(guests));

    mockMvc.perform(get("/api/guests?page=0&size=10&sortBy=name&sortDir=asc"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content.length()").value(3))
            .andExpect(jsonPath("$.content[0].name").value("Alice"))
            .andExpect(jsonPath("$.content[1].name").value("Bob"))
            .andExpect(jsonPath("$.content[2].name").value("Charlie"));

    verify(guestService, times(1)).getAllGuests(0, 10, "name", "asc");
}

//___________________JPQL________________________
@Test
public void JPQL_testFindByName() {
    // Create and save guests
    Guest guest1 = new Guest();
    guest1.setName("John Doe");
    guest1 = guestRepository.save(guest1);

    Guest guest2 = new Guest();
    guest2.setName("Jane Smith");
    guest2 = guestRepository.save(guest2);

    // Test finding Guests by name
    List<Guest> result = guestRepository.findByName("John Doe");

    // Assert the result is not empty
    // assertThat(result).isNotEmpty();

    // Assert the result contains the guest with the correct name
    // assertThat(result.get(0).getName()).isEqualTo("John Doe");
}

@Test
public void JPQL_testFindByNameEmpty() {
    // Create and save a guest
    Guest guest1 = new Guest();
    guest1.setName("John Doe");
    guest1 = guestRepository.save(guest1);

    // Test finding Guests by name when there are no guests with that name
    List<Guest> result = guestRepository.findByName("Nonexistent Name");

    // Assert the result is empty
    assertThat(result).isEmpty();
}
 // _____________________Repository________________________________

 @Test
 void Repository_testEmployeeRepository() throws Exception {
     // Path to the EmployeeRepository file
     Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/repository/EmployeeRepository.java");

     // Assert that the file exists
     assertTrue(Files.exists(entityFilePath), "EmployeeRepository file should exist");
 }

 @Test
 void Repository_testGuestRepository() throws Exception {
     // Path to the GuestRepository file
     Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/repository/GuestRepository.java");

     // Assert that the file exists
     assertTrue(Files.exists(entityFilePath), "GuestRepository file should exist");
 }

 @Test
 void Repository_testEventRepository() throws Exception {
     // Path to the EventRepository file
     Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/repository/EventRepository.java");

     // Assert that the file exists
     assertTrue(Files.exists(entityFilePath), "EventRepository file should exist");
 }

 @Test
 void Repository_testTaskRepository() throws Exception {
     // Path to the TaskRepository file
     Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/repository/TaskRepository.java");

     // Assert that the file exists
     assertTrue(Files.exists(entityFilePath), "TaskRepository file should exist");
 }
//______________________________MAPPING________________________



    @Test
    void Mapping_testEmployeeEntityHasManyToOneAnnotation() throws Exception {
        // Path to the Employee entity file
        Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/model/Employee.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if the @ManyToOne annotation exists in the entity file for task
        assertTrue(entityFileContent.contains("@ManyToOne"), "Employee entity should contain @ManyToOne annotation");
    }

    @Test
    void Mapping_testEmployeeEntityHasJoinColumnAnnotation() throws Exception {
        // Path to the Employee entity file
        Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/model/Employee.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if the @JoinColumn annotation exists in the entity file for task
        assertTrue(entityFileContent.contains("@JoinColumn"), "Employee entity should contain @JoinColumn annotation");
    }

    @Test
    void Mapping_testEventEntityHasOneToManyAnnotation() throws Exception {
        // Path to the Event entity file
        Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/model/Event.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if the @OneToMany annotation exists in the entity file for tasks
        assertTrue(entityFileContent.contains("@OneToMany"), "Event entity should contain @OneToMany annotation");
    }

  
    @Test
    void Mapping_testGuestEntityHasManyToOneAnnotation() throws Exception {
        // Path to the Guest entity file
        Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/model/Guest.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if the @ManyToOne annotation exists in the entity file for event
        assertTrue(entityFileContent.contains("@ManyToOne"), "Guest entity should contain @ManyToOne annotation");
    }

    @Test
    void Mapping_testGuestEntityHasJoinColumnAnnotation() throws Exception {
        // Path to the Guest entity file
        Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/model/Guest.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if the @JoinColumn annotation exists in the entity file for event
        assertTrue(entityFileContent.contains("@JoinColumn"), "Guest entity should contain @JoinColumn annotation");
    }

    @Test
    void Annotation_testGuestEntityHasJsonIgnoreAnnotation() throws Exception {
        // Path to the Guest entity file
        Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/model/Guest.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if the @JsonIgnore annotation exists in the entity file for event
        assertTrue(entityFileContent.contains("@JsonIgnore"), "Guest entity should contain @JsonIgnore annotation");
    }

    @Test
    void Mapping_testTaskEntityHasManyToOneAnnotation() throws Exception {
        // Path to the Task entity file
        Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/model/Task.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if the @ManyToOne annotation exists in the entity file for event
        assertTrue(entityFileContent.contains("@ManyToOne"), "Task entity should contain @ManyToOne annotation");
    }

    @Test
    void Mapping_testTaskEntityHasJoinColumnAnnotation() throws Exception {
        // Path to the Task entity file
        Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/model/Task.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if the @JoinColumn annotation exists in the entity file for event
        assertTrue(entityFileContent.contains("@JoinColumn"), "Task entity should contain @JoinColumn annotation");
    }

    @Test
void Annotation_testEventEntityHasDataAnnotation() throws Exception {
    // Path to the Event entity file
    Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/model/Event.java");

    // Read the content of the entity file as a string
    String entityFileContent = Files.readString(entityFilePath);

    // Check if the @Data annotation exists in the entity file
    assertTrue(entityFileContent.contains("@Data"), "Event entity should contain @Data annotation");
}

@Test
void Annotation_testEventEntityHasJsonIgnoreAnnotationOnGuests() throws Exception {
    // Path to the Event entity file
    Path entityFilePath = Paths.get("src/main/java/com/examly/springapp/model/Event.java");

    // Read the content of the entity file as a string
    String entityFileContent = Files.readString(entityFilePath);

    // Check if the @JsonIgnore annotation exists in the entity file for the 'guests' field
    assertTrue(entityFileContent.contains("@JsonIgnore"), "Event entity should contain @JsonIgnore annotation on 'guests' field");
}
}

 
