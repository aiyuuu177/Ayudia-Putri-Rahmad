/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugasteori_mgg9;

/**
 *
 * @author dagii
 */
    class NailoongBiasa {
    void suara() {
        System.out.println("Nailoong: rawrrr kicik");
    }
}

class NailoongSuper extends NailoongBiasa {
    @Override
    void suara() {
        System.out.println("Nailoong Super: ROAAARRR!!! banter");
    }
}

public class OverridingNailoong {
    public static void main(String[] args) {

        NailoongBiasa biasa = new NailoongBiasa();
        NailoongBiasa superN = new NailoongSuper();

        biasa.suara();
        superN.suara();
    }
}