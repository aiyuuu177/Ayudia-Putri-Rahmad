/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugasteori_mgg9;

/**
 *
 * @author dagii
 */
class OverloadingNailoong {

    // method 1
    void lompat() {
        System.out.println("Nailoong lompat kicik");
    }

    // method 2 (overloading)
    void lompat(int tinggi) {
        System.out.println("Nailoong lompat setinggi " + tinggi + " cm!");
    }

    // method 3 (overloading)
    void lompat(int tinggi, String efek) {
        System.out.println("Nailoong lompat " + tinggi + " cm dengan efek " + efek + " waow");
    }

    public static void main(String[] args) {

        OverloadingNailoong n = new OverloadingNailoong();

        n.lompat();
        n.lompat(50);
        n.lompat(100, "petir");
    }
}
