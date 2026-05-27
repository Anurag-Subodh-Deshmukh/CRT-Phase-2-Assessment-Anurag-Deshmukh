// Q3 — POST /api/students with validation, 400 on failure, 201 on success
// -----------------------------------------------------------------------

// ---- DTO Class ----

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class StudentDTO {

    @NotBlank(message = "Name must not be blank")
    private String name;

    @Min(value = 18, message = "Age must be 18 or above")
    private int age;

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}


// ---- Controller ----

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @PostMapping
    public ResponseEntity<String> createStudent(
            @Valid @RequestBody StudentDTO dto,
            BindingResult result) {

        if (result.hasErrors()) {
            // Collect all validation messages into one string
            String errorMsg = result.getAllErrors()
                    .stream()
                    .map(e -> e.getDefaultMessage())
                    .collect(java.util.stream.Collectors.joining("; "));
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMsg);
        }

        // Persist student here (service call omitted for brevity)
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body("Student created successfully");
    }
}
