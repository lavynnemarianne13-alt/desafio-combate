public class Champion {

    private final String name;
    private int life;
    private final int attack;
    private final int armor;

public Champion(String name, int life, int attack, int armor){
    this.name=name;
    this.life=life;
    this.attack=attack;
    this.armor=armor;
}

public String getName(){
    return name;
}
public int getLife(){
    return life;
}
public int getAttack(){
    return attack;
}
public int gerArmor(){
    return armor;
}
public void takeDamage(Champion other){
    int dano= other.attack - this.armor;
    if(dano<1){
        dano=1;
    }
    life-=dano;
    if(life<0){
        life=0 ;
    }
}
public String status(){
    if(life==0){
        return name + ": " + life + " de vida" +" (morreu)";
    }else{
        return name + ": " + life + " de vida";
    }
}
    
}
