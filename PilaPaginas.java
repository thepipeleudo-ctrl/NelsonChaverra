import java.util.Stack;
public class PilaPaginas {
   private Stack<PaginaWeb> pila;
   public PilaPaginas() {
       pila = new Stack<>();
   }
   public void push(PaginaWeb pagina) {
       pila.push(pagina);
   }
   public PaginaWeb pop() {
       if (!pila.isEmpty()) {
           return pila.pop();
       }
       return null;
   }
   public PaginaWeb peek() {
       if (!pila.isEmpty()) {
           return pila.peek();
       }
       return null;
   }
   public boolean isEmpty() {
       return pila.isEmpty();
   }
   public Stack<PaginaWeb> getPila() {
       return pila;
   }
}   
