package decorator;

public class ReverbEffect implements AudioEffect{
    @Override
    public String applyEffect(String audio) {
        return audio + " [Reverb]";
    }
    @Override
    public String getEffectName() {
        return "Reverb";
    }
}
