public class Sorcerer extends Character implements Healer {

    private final int healCapacity;  // must be declared

    public Sorcerer(String name, int maxHealth, int healCapacity, Weapon weapon) {
        super(name, maxHealth, weapon);
        this.healCapacity = healCapacity;
    }

    @Override
    public int getHealCapacity() {
        return healCapacity;
    }

    @Override
    public void heal(Character character) throws DeadCharacterException {
        if (getCurrentHealth() <= 0) throw new DeadCharacterException(this);

        int newHealth = character.getCurrentHealth() + healCapacity;
        if (newHealth > character.getMaxHealth()) newHealth = character.getMaxHealth();
        character.setCurrentHealth(newHealth);
    }

    @Override
    public String toString() {
        String base;
        if (getCurrentHealth() <= 0) {
            base = String.format("%s is a dead sorcerer. So bad, it could heal %d HP.", getName(), healCapacity);
        } else {
            base = String.format("%s is a sorcerer with %d HP. It can heal %d HP.", getName(), getCurrentHealth(), healCapacity);
        }
        if (getWeapon() != null) base += " He has the weapon " + getWeapon();
        return base;
    }

    @Override
    public void attack(Character character) throws DeadCharacterException {
        if (getCurrentHealth() <= 0) throw new DeadCharacterException(this);

        heal(this);  // can throw
        int dmg = (getWeapon() != null) ? getWeapon().getDamage() : 10;
        character.takeDamage(dmg);

        if (character.getCurrentHealth() < 0) character.setCurrentHealth(0);
    }

    @Override
    public void takeDamage(int damage) throws DeadCharacterException {
        if (getCurrentHealth() <= 0) throw new DeadCharacterException(this);

        setCurrentHealth(getCurrentHealth() - damage);
        if (getCurrentHealth() < 0) setCurrentHealth(0);
    }
}
