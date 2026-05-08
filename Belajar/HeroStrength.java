//this.name akan mengakses atribut name kalau ada di kelas ini
// jika tidak ada maka akan emngakses atribut name dari super class

// super.name akan selalu mengakses atribut superclass

//subclass constructor
public class HeroStrength extends Hero{
    String type = "Strength";



    HeroStrength(String nameInput, double attackInput, double magicInput,double healthInput) {
        super(nameInput, magicInput, attackInput, healthInput);
    }

    @Override
    void display(){
        super.display();
        System.out.println("Type : " + this.type);
    }

    @Override
    void takeDamage(double damage){
        System.out.println(this.name + " receive half damage " + damage + " -> " + 0.5*damage);
        this.health = this.health - 0.5*damage;
    }

    
}
