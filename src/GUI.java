import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI extends JFrame {
    private JButton previousButton;
    private JButton saveButton;
    private JButton nextButton;
    private JCheckBox koupenoCheckBox;
    private JRadioButton opt1RadioButton;
    private JRadioButton opt2RadioButton;
    private JRadioButton opt3RadioButton;
    private JPanel panel;
    private JLabel nazev;
    private int indexAktualniDeskovky = 0;
    private final SpravceDeskovek spravceDeskovek;


    public GUI(SpravceDeskovek spravceDeskovek){
        this.spravceDeskovek = spravceDeskovek;
        initComponents();
        updateGUI();


        saveButton.addActionListener(e -> ulozDeskovku());
        nextButton.addActionListener(e -> dalsiButton());
        previousButton.addActionListener(e -> minulyButton());
        }

        private void dalsiButton(){
            previousButton.setEnabled(true);
            if (indexAktualniDeskovky < spravceDeskovek.getPocetDeskovek() - 1) {
                indexAktualniDeskovky++;
                updateGUI();
            }else{
                nextButton.setEnabled(false);
            }
        }
        private void minulyButton(){
            nextButton.setEnabled(true);
            if (indexAktualniDeskovky > 0) {
                indexAktualniDeskovky--;
                updateGUI();
            }else{
                previousButton.setEnabled(false);
            }
        }


    private void initComponents() {
        setContentPane(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setTitle("List Deskovek");
    }


    private void ulozDeskovku(){
        String nazevHry = nazev.getText();
        boolean zakoupeno = koupenoCheckBox.isSelected();
        int oblibenost = 1;
        if(opt2RadioButton.isSelected()){
            oblibenost = 2;
        }else if(opt3RadioButton.isSelected()){
            oblibenost = 3;
        }
        Deskovka aktualniDeskovka = spravceDeskovek.getDeskovka(indexAktualniDeskovky);
        aktualniDeskovka.setNazev(nazevHry);
        aktualniDeskovka.setZakoupeno(zakoupeno);
        aktualniDeskovka.setOblibenost(oblibenost);
    }

    private void updateGUI(){
    if (spravceDeskovek.getPocetDeskovek() == 0)
    {
    nazev.setText("");
    koupenoCheckBox.setSelected(false);
    opt1RadioButton.setSelected(true);
    }
    else{
    Deskovka aktualniDeskovka = spravceDeskovek.getDeskovka(indexAktualniDeskovky);
    nazev.setText(aktualniDeskovka.getNazev());
    koupenoCheckBox.setSelected(aktualniDeskovka.isZakoupeno());
        switch (aktualniDeskovka.getOblibenost()) {
            case 1:
                opt1RadioButton.setSelected(true);
                break;
            case 2:
                opt2RadioButton.setSelected(true);
                break;
            case 3:
                opt3RadioButton.setSelected(true);
                break;
        }
    }
    }
}
