import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Validator {
    public static List<String> validate(Object obj) {
        List<String> violations = new ArrayList<>();

        if (obj == null) {
            return violations;
        }

        for (Field field : obj.getClass().getDeclaredFields()) {
            Range range = field.getAnnotation(Range.class);

            if (range == null || field.getType() != int.class) {
                continue;
            }

            try {
                field.setAccessible(true);
                int actualValue = field.getInt(obj);

                if (actualValue < range.min() || actualValue > range.max()) {
                    violations.add(field.getName() + " - " + range.message()
                            + " (actual: " + actualValue + ")");
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Could not validate field: "
                        + field.getName(), e);
            }
        }

        return violations;
    }
}
