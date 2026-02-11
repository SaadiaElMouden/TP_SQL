package app;

import util.Connexion;

public class TestConnexion {
    public static void main(String[] args) throws Exception {
        System.out.println("OK: " + Connexion.getInstance().getConnection());
    }
}
