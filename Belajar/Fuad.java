public class Fuad {

    public static void main(String[] args) {
        Hero hero1 = new Hero ("Amba", 10, 0,  100);
        HeroStrength hero2 = new HeroStrength("Imut", 0, 10, 100);
        HeroIntelligence hero3 = new HeroIntelligence("Rusdi", 20, 0, 100);


        hero1.display();
        hero2.display();
        hero3.display();

        hero3.magic(hero2);
        hero2.attack(hero3);

        hero1.display();
        hero2.display();
        hero3.display();
    }
}