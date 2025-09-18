/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package appunidade2.simulador.code;

/**
 *
 * @author Leandro
 */
public class Robo {
    float posicaoX;
    float posicaoY;
    
    int orientacao;
    static final int FRENTE = 0;
    static final int ATRAS = 1;
    static final int ESQUERDA = 2;
    static final int DIREITA = 3;
    
    final String nome;
    final float peso;
    final float velocidadeMax = 5;
    final float pesoCargaMax= 20;
    final String tipoTracao = "esteira";
    
    public void setOrientacao(char tecla){
        if(tecla == 'w'){
            this.orientacao = FRENTE;
        } else if (tecla == 's'){
            this.orientacao = ATRAS;
        }else if (tecla == 'a'){
            this.orientacao = ESQUERDA;
        }else if (tecla == 'd'){
            this.orientacao = DIREITA;
        }
    }
    
    public Robo() {
        this.nome = "R-ATM";
        this.peso = 70;
        this.posicaoX = 50;
        this.posicaoY = 50;
    }
    
    public Robo(String nome) {
        this.nome = nome;
        this.peso = 70;
        this.posicaoX= 50;
        this.posicaoY = 50;
    }
    public Robo(String nome, float peso) {
        this.nome = nome;
        this.peso = peso;
        this.posicaoX= 50;
        this.posicaoY = 50;
    }
    public Robo(String nome, float peso, float posX, float posY) {
        this.nome = nome;
        this.peso = peso;
        this.posicaoX = posX;
        this.posicaoY = posY;
    }
    
    public void move(float pos){
        this.posicaoY = pos;
    }
    public void move(float posX, float posY){
        this.posicaoX = posX;
        this.posicaoY = posY;
    }
    public void moveX(float dist){
        this.posicaoX += dist;
    }
    
    public void moveY(float dist){
        this.posicaoY += dist;
    }
    public void printStatus(){
        //criei a class Utils e um metodo log para nao precisar usar o System.out.println
        Utils.log("------------------Info R-ATM----------------");
        Utils.log("Nome do Robô: " + nome);
        Utils.log("Peso do Robô: " + peso);
        Utils.log("Velocidade Max: " + velocidadeMax);
        Utils.log("Carga Max do Robô: " + pesoCargaMax);
        Utils.log("Tipo Tração do Robô: " + tipoTracao);
        Utils.log("Posição X do Robô: " + posicaoX);
        Utils.log("Posição Y do Robô: " + posicaoY);
        Utils.log("-------------------------------------------");
    }
    public void printPos(){
        Utils.log("(x, y) = (" + posicaoX + ", " + posicaoY + ")");
    }
}
