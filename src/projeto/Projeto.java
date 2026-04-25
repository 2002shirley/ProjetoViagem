
package projeto;

import javax.swing.JOptionPane;



public class Projeto {

    
    public static void main(String[] args) {
        Object[] opcoes = {"Planejar viagem", "Sair"};

        Object opcaoEscolhida = JOptionPane.showInputDialog(
                null,
                "O que deseja fazer ? ",
                "",
                JOptionPane.INFORMATION_MESSAGE,null,
                opcoes,
                opcoes[0]);
        
        if(opcaoEscolhida.equals("Planejar viagem")){
            
         String nome =  JOptionPane.showInputDialog("Digite o nome do viajante :");
            
            
            
        }else{
            JOptionPane.showMessageDialog(null, "Sistema finalizado!");
        }
        
    }


}
