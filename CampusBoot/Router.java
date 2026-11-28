import java.lang.reflect.Method;
import java.util.Map;

public class Router {
    public static String dispatch(Container container, String path) {
        for (Map.Entry<String, Object> entry : container.getBeans().entrySet()) {
            Object bean = entry.getValue();

            for (Method method : bean.getClass().getDeclaredMethods()) {
                Route route = method.getAnnotation(Route.class);

                if (route != null && route.path().equals(path)) {
                    try {
                        if (method.getParameterCount() != 0
                                || method.getReturnType() != String.class) {
                            throw new IllegalStateException(
                                    "@Route method must take no parameters and return String: "
                                            + method.getName());
                        }

                        method.setAccessible(true);
                        return (String) method.invoke(bean);
                    } catch (ReflectiveOperationException e) {
                        throw new RuntimeException("Could not invoke route: " + path, e);
                    }
                }
            }
        }

        return "404 Not Found: " + path;
    }
}
