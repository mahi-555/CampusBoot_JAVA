import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;

public class Container {
    private final Map<String, Object> beans = new LinkedHashMap<>();

    public void scan(Class<?>... classes) {
        for (Class<?> clazz : classes) {
            Component component = clazz.getAnnotation(Component.class);

            if (component == null) {
                System.out.println("[Container] Skipped: " + clazz.getSimpleName()
                        + " (no @Component)");
                continue;
            }

            try {
                Constructor<?> constructor = clazz.getDeclaredConstructor();
                constructor.setAccessible(true);
                Object instance = constructor.newInstance();

                String beanName = component.value();
                if (beanName == null || beanName.trim().isEmpty()) {
                    beanName = Character.toLowerCase(clazz.getSimpleName().charAt(0))
                            + clazz.getSimpleName().substring(1);
                }

                beans.put(beanName, instance);
                System.out.println("[Container] Registered: " + beanName
                        + " (" + clazz.getSimpleName() + ")");
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException("Could not create bean: "
                        + clazz.getName(), e);
            }
        }
    }

    public void injectValues(Map<String, String> config) {
        for (Object bean : beans.values()) {
            Class<?> beanClass = bean.getClass();

            for (Field field : beanClass.getDeclaredFields()) {
                Value valueAnnotation = field.getAnnotation(Value.class);
                if (valueAnnotation == null) {
                    continue;
                }

                String key = valueAnnotation.value();
                if (!config.containsKey(key)) {
                    continue;
                }

                String configuredValue = config.get(key);

                try {
                    field.setAccessible(true);

                    if (field.getType() == String.class) {
                        field.set(bean, configuredValue);
                    } else if (field.getType() == int.class
                            || field.getType() == Integer.class) {
                        field.set(bean, Integer.parseInt(configuredValue));
                    } else {
                        throw new IllegalArgumentException(
                                "Unsupported @Value field type: " + field.getType());
                    }

                    System.out.println("[Container] Injected: " + key + " -> "
                            + beanClass.getSimpleName() + "." + field.getName());
                } catch (ReflectiveOperationException | NumberFormatException e) {
                    throw new RuntimeException("Could not inject config key: " + key, e);
                }
            }
        }
    }

    public Object getBean(String name) {
        return beans.get(name);
    }

    public Map<String, Object> getBeans() {
        return beans;
    }
}
