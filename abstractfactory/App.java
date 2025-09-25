package abstractfactory;

public class App {
    public static void main(String[] args) {
        UIThemeFactory light = new LightThemeFactory();
        UIThemeFactory dark = new DarkThemeFactory();

        System.out.println("== Light Theme ==");
        new Application(light).renderUI();

        System.out.println("\n== Dark Theme ==");
        new Application(dark).renderUI();
    }
}
