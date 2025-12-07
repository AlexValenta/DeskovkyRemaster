//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SpravceDeskovek spravceDeskovek = new SpravceDeskovek();
        GUI gui = new GUI(spravceDeskovek);
        Deskovka deskovka = new Deskovka("Monopoly", true, 1);
        spravceDeskovek.pridejDeskovku(deskovka);
        gui.setVisible(true);
        }
    }
