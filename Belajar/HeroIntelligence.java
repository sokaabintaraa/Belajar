
class HeroIntelligence extends Hero{

    String type = "Magic";



    HeroIntelligence(String nameInput, double attackInput, double magicInput, double healthInput) {
        super(nameInput, magicInput, attackInput, healthInput);
    }

    @Override
    void display(){
        super.display();
        System.out.println("Type : " + this.type);
    }

    @Override
    void takeDamage(double damage){
        System.out.println(this.name + " receive damage " + damage + " -> " + 1.5*damage);
        this.health = this.health - 1.5*damage;
        }
    }