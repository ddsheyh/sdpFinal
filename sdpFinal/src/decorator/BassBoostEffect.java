package decorator;

public class BassBoostEffect implements AudioEffect{
    @Override
    public String applyEffect(String audio) {
        return audio + " [BassBoosted]";
    }
    @Override
    public String getEffectName() {
        return "BassBoost";
    }
}
