public class Monster extends GameCharacter {

    private String monsterType;

    public Monster(String monsterType) {
        this.monsterType = monsterType;
    }

    public String getMonsterType() {
        return monsterType;
    }

    private void setMonsterType(String type) {
        this.monsterType = type;
    }

    @Override
    public int getAttackPoint(Attack attack) {
        int attackPoint = attack.calculateAttackPoints(StaticMethods.generateRandomNumber(1, 10));
        return attackPoint;
    }

}
