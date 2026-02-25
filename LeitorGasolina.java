package aula2;

import java.util.Scanner;

public class LeitorGasolina {

    public static void main(String[] args) {

//VARIAVEIS     
    	double valorLitro, valorDistancia, consumoMedio, litrosGastos, custoTotal;
 
//SCANNER
        Scanner ler = new Scanner(System.in);
       
//DADOS       
        System.out.println("Informe o valor do litro:");
        valorLitro = ler.nextDouble();
        
        System.out.println("Informe a distancia:");
        valorDistancia = ler.nextDouble();
        
        System.out.println("Informe o consumo medio do automovel:");
        consumoMedio = ler.nextDouble();
        
//CALCULO
        litrosGastos = valorDistancia / consumoMedio;
        
        custoTotal = litrosGastos * valorLitro;

        System.out.println("A quantidade de litros gastos:" + litrosGastos);
        ler.close();
       
        System.out.println("O custo total foi:" + custoTotal);
        ler.close();       
}
