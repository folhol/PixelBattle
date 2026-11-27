package pixelbattle.enemies;

import pixelbattle.core.Enemy;
import pixelbattle.core.Fighter;
import pixelbattle.core.Skill;
import pixelbattle.core.Target;
import pixelbattle.core.Ultimate;
import pixelbattle.engine.Sprite;

public class Ogre extends Enemy {
    public Ogre() {
        super("Огр", 200, new Sprite("ogre_idle_anim", 4, 4));
        addSkill(new Skill("Удар кийком", Target.ENEMY, 0, (user, target) -> {
            int dmg = random(14, 20);
            if (user.getHp() < user.getMaxHp() / 2) dmg += 8;
            return user.getName() + " б'є кийком " + target.getName() + ": "
                    + target.takeDamage(dmg) + " шкоди";
        }));

        setUltimate(new Ultimate() {
            @Override
            public String getName() { return "Землетрус"; }

            @Override
            public String getDescription() { return "12 шкоди героям та 20 HP огру"; }

            @Override
            public String activate(Fighter user, Fighter[] allies, Fighter[] enemies) {
                int total = 0;
                for (Fighter enemy : enemies) {
                    if (enemy.isAlive()) {
                        total += enemy.takeDamage(12);
                    }
                }
                int healed = user.heal(20);
                return user.getName() + " викликає землетрус: " + total + " шкоди, +" + healed + " HP";
            }
        });
    }

    @Override
    protected int modifyIncomingDamage(int damage) {
        return Math.min(damage, 25);
    }
}
