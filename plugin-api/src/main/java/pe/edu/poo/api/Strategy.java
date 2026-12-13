package pe.edu.poo.api;

/** Contrato común que deben implementar los componentes Java y Scala. */
public interface Strategy<I, O> {
    String id();
    boolean supports(ExecutionContext context);
    Result<O> execute(I input) throws ProcessingException;
}
