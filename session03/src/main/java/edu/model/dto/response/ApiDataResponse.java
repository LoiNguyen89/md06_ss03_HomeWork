package edu.model.dto.response;

import lombok.*;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ApiDataResponse<T> {
    private Boolean success;
    private String message;
    private T data;
    private String errors;
    private HttpStatus status;
}
