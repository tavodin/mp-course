package io.github.tavodin.mp_course.dto.errors;

import java.time.Instant;
import java.util.List;

public class ValidationError extends CustomError {

    private List<FieldMessage> errors;

    public ValidationError(Instant timestamp, Integer status, String error, String path, List<FieldMessage> errors) {
        super(timestamp, status, error, path);
        this.errors = errors;
    }

    public List<FieldMessage> getErrors() {
        return errors;
    }
}
