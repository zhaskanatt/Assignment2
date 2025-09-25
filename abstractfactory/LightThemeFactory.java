package abstractfactory;

public class LightThemeFactory implements UIThemeFactory {
    @Override
    public Button createButton() { return new LightButton(); }
    @Override
    public Checkbox createCheckbox() { return new LightCheckbox(); }
}
