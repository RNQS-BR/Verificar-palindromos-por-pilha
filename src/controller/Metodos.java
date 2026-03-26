
package controller;
import br.pilhastring.util.PilhaString;
public class Metodos {
    public StringBuffer InverteString(PilhaString p) throws Exception{
      StringBuffer sb = new StringBuffer();        
        while(!p.pilhavazia()){
         sb.append(p.pop());
        }
     
       return sb;
    }

    public boolean ComparaPalavra(StringBuffer palavra, StringBuffer invertida){
     return palavra.toString().equals(invertida.toString());
 }
}