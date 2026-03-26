
package view;
import controller.Metodos;
import br.pilhastring.util.PilhaString;
import javax.swing.JOptionPane;
public class Principal {
    public static void main(String[] args) throws Exception{
      PilhaString p = new PilhaString();
      Metodos m = new Metodos();
      String letra = "";
      StringBuffer buffer = new StringBuffer();

      while (true) {
        letra = JOptionPane.showInputDialog("Se quiser parar de escrever digite 'um', senão digite uma letra: ");

        if (letra == null || letra.equalsIgnoreCase("um")) {
        break;
        }

      p.push(letra);
      buffer.append(letra);
     }
      StringBuffer invertida = m.InverteString(p);
      System.out.println(invertida);
      System.out.print(m.ComparaPalavra(buffer, invertida));
        
    }
}
