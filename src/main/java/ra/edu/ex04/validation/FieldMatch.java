package ra.edu.ex04.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = FieldMatchValidator.class)
// Target là TYPE tức là Annotation này phải được đặt trên đầu một Class (DTO)
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface FieldMatch {

    String message() default "Hai trường dữ liệu không khớp nhau!";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    // Khai báo 2 thuộc tính để truyền tên trường cần so sánh
    String first();
    String second();
}