/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package appunidade2.simulador.main;

import appunidade2.simulador.code.Robo;
import appunidade2.simulador.code.Caixa;
import appunidade2.simulador.code.Utils;


/**
 *
 * @author Leandro
 */
public class AppUnidade2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          Robo robo = new Robo();
          robo.printStatus();
          for (int d = 0; d < 4; d++){
              for(int j = 1; j <= 10; j++){
                  robo.printPos();
                  switch(d){
                      case 0: //move ao longo do eixo x para frente
                          robo.move(50 + j * 4, 50);
                          break;
                      case 1: //move ao longo do eixo y para cima
                          robo.move(90, 50 + j *4);
                          break;
                      case 2:// move ao longo do eixo x para tras
                          robo.move(90 - j * 4, 90);
                          break;
                      case 3: //move ao longo do eixo y para baixo
                          robo.move(50, 90 - j * 4);
                          break;
                  }
              }
          }
        Utils.log("------------------------------------");

        robo.printPos();
        Utils.log("------------------------------------");

        Caixa caixa1 = new Caixa("Caixa de Livros",     15, 20, 20, 30, 0.40f, 0.40f, 0.30f);
        Caixa caixa2 = new Caixa("Caixa de HDs",        25, 30, 20, 40, 0.50f, 0.50f, 0.30f);
        Caixa caixa3 = new Caixa("Caixa de Impressoras", 3, 20, 20, 40, 0.60f, 0.60f, 0.40f);
        
    }
    
}
