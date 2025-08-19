public class Usenbaeva_Aibike_HW_5 {
    public static void main(String[] args) {
        Boss gameBoss = new Boss ();
        gameBoss.setHealth(700);
        gameBoss.setDamage(50);
        gameBoss.setDefenceType("No defence");

        System.out.println("BOSS" + "Health: " + gameBoss.getHealth()
                + " Damage: " + gameBoss.getDamage()
                + " Defence type: " + gameBoss.getDefenceType());

        Hero [] heroes = createHeroes();
        for (int i = 0; i < heroes.length; i++) {
            System.out.println("Hero: " + (i+1) + " Health: " + heroes[i].getHealth()
                    + " Damage: " + heroes[i].getDamage()
                    + " Super Power: " + (heroes[i].getSuperPower() == null ? "No Power" : heroes[i].getSuperPower()));
            
        }



    }
    public static Hero[] createHeroes(){
        Hero Physical = new Hero(280,25,"Physical");
        Hero Magical = new Hero(270, 15, "Magical");
        Hero Kinetic = new Hero(250, 10);

        ;

        Hero[] heroesArray = {Physical, Magical, Kinetic};
        return heroesArray;



    }




}
