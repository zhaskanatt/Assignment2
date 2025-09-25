package abstractfactory;

public class LightCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Render Light Checkbox");
    }
}
