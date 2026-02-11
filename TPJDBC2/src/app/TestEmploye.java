package app;

import dao.EmployeDao;
import entities.Employe;

public class TestEmploye {
    public static void main(String[] args) throws Exception {
        EmployeDao dao = new EmployeDao();

        Employe e = new Employe("Saadia", "Technicienne");
        dao.insert(e);
        System.out.println("Employe créé : " + e);

        System.out.println("Liste des employés :");
        for (Employe emp : dao.findAll()) {
            System.out.println(emp);
        }

        e.setPoste("Superviseure");
        System.out.println("Update OK ? " + dao.update(e));

        System.out.println("Suppression OK ? " + dao.delete(e.getId()));
    }
}
