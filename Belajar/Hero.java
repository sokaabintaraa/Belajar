class Hero {
    String name;
    double attackPower, health, magicPower;

    //constructor
    Hero(String name, double attackPower, double magicPower, double health){
        this.name = name;
        this.attackPower = attackPower;
        this.health = health;
        this.magicPower = magicPower;
    }

    //method attack
    void attack(Hero enemy){
        System.out.println("\n" + this.name + " attack " + enemy.name);
        enemy.takeDamage(this.attackPower);
    }

    void magic(Hero enemy){
        System.out.println("\n" + this.name + " nuke " + enemy.name);
        enemy.takeDamage(this.magicPower);
    }

    void takeDamage(double damage){
        System.out.println(this.name + " receive damage " + damage);
        this.health = this.health - damage;
    }

    void display(){
        System.out.println("Nama : " + this.name);
        System.out.println("Health : " + this.health);
        System.out.println("Power : " + this.attackPower);
        System.out.println("Magic : " + this.magicPower);
    }
}