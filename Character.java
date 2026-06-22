public abstract class Character {
    
    protected String name;
    protected int attack;
    protected int def;
    protected int hp;
    protected int mp;

    public int getDef() {
        return def;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void attackTarget(Character target){
        int damage = attack - target.getDef();
        if (damage < 0) {
            damage = 0;
        }

        target.hp -= damage;
        System.out.println(target.name + " takes " + damage + " points of damage.");
    }
}
