package decorator;

public interface AudioEffect {
    String applyEffect(String audio);
    String getEffectName();
}
