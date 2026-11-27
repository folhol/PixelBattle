package pixelbattle.heroes;

import pixelbattle.core.Fighter;
import pixelbattle.core.Hero;
import pixelbattle.core.Skill;
import pixelbattle.core.Target;
import pixelbattle.core.Ultimate;
import pixelbattle.engine.Sprite;

public class Archer extends Hero {
    public Archer() {
        super("Лучниця", 80, new Sprite("elf_f_idle_anim", 4, 4));
        addSkill(new Skill("Постріл", Target.ENEMY, 0, (user, target) ->
                user.getName() + " стріляє в " + target.getName() + ": "
                        + target.takeDamage(random(10, 16)) + " шкоди"));

        addSkill(new Skill("Подвійний постріл", Target.ENEMY, 1, (user, target) -> {
            int dmg = target.takeDamage(random(7, 11));
            dmg += target.takeDamage(random(7, 11));
            return user.getName() + " стріляє двічі в " + target.getName() + ": " + dmg + " шкоди";
        }));

        setUltimate(new Ultimate() {
            private int arrows = 3;

            @Override
            public String getName() { return "Злива стріл"; }

            @Override
            public String getDescription() { return "Кожен ворог отримує кілька пострілів"; }

            @Override
            public String activate(Fighter user, Fighter[] allies, Fighter[] enemies) {
                int total = 0;
                for (Fighter enemy : enemies) {
                    if (enemy.isAlive()) {
                        for (int i = 0; i < arrows; i++) {
                            total += enemy.takeDamage(random(4, 8));
                        }
                    }
                }
                arrows++;
                return user.getName() + " використовує Зливу стріл: " + total + " шкоди";
            }
        });
    }

    @Override
    protected int modifyIncomingDamage(int damage) {
        return chance(25) ? 0 : damage;
    }
}
