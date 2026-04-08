    
public class Main {

   public static void main(String [] arg){


       Navegador nav = new Navegador();
      
       nav.visitarPagina("google.com", "Google");
       nav.visitarPagina("youtube.com", "YouTube");
       nav.visitarPagina("openai.com", "OpenAI");
      
       nav.mostrarHistorial();
     
       nav.retroceder();
       nav.retroceder();
      
       nav.mostrarHistorial();
   }    

}
