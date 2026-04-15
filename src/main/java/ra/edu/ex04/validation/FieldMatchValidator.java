package ra.edu.ex04.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.BeanWrapperImpl;

public class FieldMatchValidator implements ConstraintValidator<FieldMatch, Object> {

    private String firstFieldName;
    private String secondFieldName;

    @Override
    public void initialize(final FieldMatch constraintAnnotation) {
        // Lấy tên 2 trường được truyền vào từ Annotation
        firstFieldName = constraintAnnotation.first();
        secondFieldName = constraintAnnotation.second();
    }

    @Override
    public boolean isValid(final Object value, final ConstraintValidatorContext context) {
        try {
            // Sử dụng BeanWrapperImpl để lấy giá trị của trường thông qua tên (String)
            Object firstObj = new BeanWrapperImpl(value).getPropertyValue(firstFieldName);
            Object secondObj = new BeanWrapperImpl(value).getPropertyValue(secondFieldName);

            // --- XỬ LÝ BẪY NullPointerException ---
            // Cả 2 đều null coi như bằng nhau
            if (firstObj == null && secondObj == null) {
                return true;
            }
            // 1 trong 2 cái bị null thì chắc chắn không khớp
            if (firstObj == null || secondObj == null) {
                return false;
            }

            // Cả 2 khác null mới được phép dùng hàm equals()
            return firstObj.equals(secondObj);

        } catch (final Exception ignore) {
            // Bắt lỗi nếu lỡ truyền sai tên trường vào Annotation
            return false;
        }
    }
}