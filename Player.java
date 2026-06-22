public class Player extends Character {
    private int xp;
    private int lvl;

    public Player() {
        hp = 100;
        mp = 30;
        attack = 15;
        def = 10;
        xp = 0;
        lvl = 1;
    }

    private void lvlUp() {
        if (xp >= 100) {
            lvl += 1;
            System.out.println(name + " has been Level Up!");
        }
    }

    public void doDef(Enemy enemy, Player player) {
        int totalDef = enemy.attack - (player.getDef() + 20/100);
        player.hp -= totalDef;

        System.out.println(player.name + " recieve " + totalDef + " points damage.");
    }

    public void getExp(Enemy enemy, Player player) {
        if (!enemy.isAlive()) {
            player.xp += enemy.giveXp();
            System.out.println(player.name + " recieve " + enemy.giveXp() + " exp.");
            lvlUp();
        }
    }
}