package pe.edu.poo.adaptive;

import pe.edu.poo.api.Strategy;

/** Descubre, valida e instancia una clase de plugin usando Java Reflection. */
public class ReflectionPluginLoader {
    @SuppressWarnings("unchecked")
    public <I, O> Strategy<I, O> load(String className) throws PluginLoadException {
        try {
            Class<?> candidate = Class.forName(className);
            if (!Strategy.class.isAssignableFrom(candidate)) {
                throw new PluginLoadException("La clase " + className + " no implementa Strategy.");
            }
            return (Strategy<I, O>) candidate.getDeclaredConstructor().newInstance();
        } catch (PluginLoadException ex) {
            throw ex;
        } catch (ReflectiveOperationException | LinkageError ex) {
            throw new PluginLoadException("No se pudo cargar el plugin: " + className, ex);
        }
    }
}
