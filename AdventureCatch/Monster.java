public class Monster extends Character {
public Monster(String name, int hp, Weapon weapon) {
super(name, hp, weapon);
}


@Override
public String toString() {
String base;
if (getCurrentHealth() <= 0) {
base = String.format("%s is a monster and is dead", getName());
} else {
base = String.format("%s is a monster with %d HP", getName(), getCurrentHealth());
}
if (getWeapon() != null) {
base += String.format(" He has the weapon %s.", getWeapon().toString());
}
return base;
}


@Override
public void attack(Character character) throws DeadCharacterException {
if (getCurrentHealth() <= 0) throw new DeadCharacterException(this);


int dmg = (this.getWeapon() != null) ? getWeapon().getDamage() : 7;
character.takeDamage(dmg);


if (character.getCurrentHealth() < 0) {
character.setCurrentHealth(0);
}
}


@Override
public void takeDamage(int damage) throws DeadCharacterException {
if (getCurrentHealth() <= 0) throw new DeadCharacterException(this);


int actualDamage = (int) Math.floor(damage * 0.8);
setCurrentHealth(getCurrentHealth() - actualDamage);
if (getCurrentHealth() < 0) {
setCurrentHealth(0);
}
}
}