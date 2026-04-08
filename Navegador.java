public class Navegador {
   private PilaPaginas historial;
   public Navegador() {
       historial = new PilaPaginas();
   }
  
   public void visitarPagina(String url, String titulo) {
       PaginaWeb pagina = new PaginaWeb(url, titulo);
       historial.push(pagina);
       System.out.println("Visitando: " + pagina);
   }
  
   public void retroceder() {
       if (!historial.isEmpty()) {
           historial.pop();
           System.out.println("Retrocediendo...");
       }
       PaginaWeb actual = historial.peek();
       if (actual != null) {
           System.out.println("Página actual: " + actual);
       } else {
           System.out.println("No hay páginas en el historial");
       }
   }
 
   public void mostrarHistorial() {
       if (historial.isEmpty()) {
           System.out.println("Historial vacío");
           return;
       }
       System.out.println("Historial de navegación:");
       for (PaginaWeb p : historial.getPila()) {
           System.out.println(p);
       }
   }
}
