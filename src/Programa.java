

import java.util.HashSet;
import java.util.Set;

public class Programa {
   public static void main(String[] args) {
       Pessoa pessoa1 = new Pessoa("Mike", 20);
       Pessoa pessoa2 = new Pessoa("Mike", 20);
       Pessoa pessoa3 = new Pessoa("Flavia", 19);
       Pessoa pessoa4 = new Pessoa("Eduardo", 23);
       Pessoa pessoa5 = new Pessoa("João", 27);
       HashSet<Pessoa> pessoas = new HashSet<>();
       pessoas.add(pessoa1);
       pessoas.add(pessoa2);
       pessoas.add(pessoa3);
       pessoas.add(pessoa4);
       pessoas.add(pessoa5);
       System.out.println("Quantidade de pessoas: " + pessoas.size());
       System.out.println("Pessoas cadastradas: ");
       for (Pessoa p : pessoas){
           System.out.println(p);
       }
       System.out.println();
       System.out.println("Coloquei 5 inserções de pessoas, mas o conjunto ficou com 4 pessoas.");
       System.out.println("Isso aconteceu porque Mike foi adicionado 2 vezes e o hashset não permite duplicidade ");
       System.out.println("caso esteja com o metodo equals e o Hashcode bem configurado.");
       System.out.println("HashCode(): calcula a 'gaveta' (bucket) do objeto. Como o hashCode() usa nome e idade,");
       System.out.println("Os dois Mikes (20) geram o mesmo número e vão para a mesma gaveta.");
       System.out.println("equals(): compara o objeto novo com o que já está na gaveta. Como o equals() compara");
       System.out.println("nome e idade, o resultado foi true e o segundo Mike foi descartado.");
       System.out.println("Sem esses métodos sobrescritos, o Java compararia só o endereço na memória,");
       System.out.println("e os dois Mikes seriam tratados como pessoas diferentes.");
    }
}
