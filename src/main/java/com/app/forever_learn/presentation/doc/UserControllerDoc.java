package com.app.forever_learn.presentation.doc;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/user")
@Tag(name = "User Manager", description = "APIs for user account operations")
public interface UserControllerDoc {
}
