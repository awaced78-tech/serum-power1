package id.serumpower;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class SerumItem extends Item {
    private static final int DURATION = 20 * 60 * 10; // 10 menit

    public SerumItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide()) {
            switch (level.getRandom().nextInt(3)) {
                case 0 -> { // Pelari kilat
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, DURATION, 4));
                }
                case 1 -> { // Manusia kuat
                    player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, DURATION, 2));
                    player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, DURATION, 1));
                }
                default -> { // Pelompat
                    player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, DURATION, 4));
                    player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, DURATION, 0));
                }
            }
            player.getItemInHand(hand).consume(1, player);
        }
        return InteractionResult.SUCCESS;
    }
}
