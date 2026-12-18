package job_swith_ai.restApi_handle_multiple_exception.controller;

import job_swith_ai.restApi_handle_multiple_exception.exceptions.BadRequestException;
import job_swith_ai.restApi_handle_multiple_exception.exceptions.ResourceNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public String getUser(@PathVariable int id) {
        if (id <= 0) {
            throw new BadRequestException("Invalid user ID");
        }

        if (id != 1) {
            throw new ResourceNotFoundException("User not found");
        }

        return "User Found";
    }
}
