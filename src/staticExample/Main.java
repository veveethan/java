package staticExample;

public class Main {
    public static void main(String[] args) {

        Human veve=new Human(21,"Dhoni",450000,true);
        Human rahul=new Human(23,"Virat",56000,false);
        Human monish=new Human(23,"Virat",56000,false);

        System.out.println( veve.population);
        System.out.println(rahul.population);
        System.out.println(monish.population
        );
    }
}
