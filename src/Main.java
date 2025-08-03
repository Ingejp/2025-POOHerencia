//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Recomendacion rec1 = new Recomendacion("Interestelar");
        Recomendacion rec2 = new RecomendacionPorGenero("Spider-Man", "Animación");
        Recomendacion rec3 = new RecomendacionPopular("Oppenheimer", 1);

        Daschboard menu = new Daschboard();

        menu.mostrarElemento(rec1.mostrar());
        menu.mostrarElemento(rec2.mostrar());
        menu.mostrarElemento(rec3.mostrar());
    }
}