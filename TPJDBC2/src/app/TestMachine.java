package app;

import entities.Employe;
import entities.Machine;
import service.EmployeService;
import service.MachineService;

public class TestMachine {

    public static void main(String[] args) {
        EmployeService eSvc = new EmployeService();
        MachineService mSvc = new MachineService();

        try {
            
            Employe e = new Employe("Saadia", "Technicienne");
            eSvc.createEmploye(e);
            System.out.println("Employé créé : " + e);

          
            Machine m = new Machine("TourneuseX", "Usinage", e);
            mSvc.createMachine(m);
            System.out.println("Machine créée : " + m);

            
            System.out.println("\nListe des machines :");
            for (Machine machine : mSvc.listMachines()) {
                System.out.println(machine.getId() + " | " + machine.getNom() + " | "
                        + machine.getType() + " | Employé=" + machine.getEmploye().getNom()
                        + " (id=" + machine.getEmploye().getId() + ")");
            }

            
            m.setNom("TourneuseX-Pro");
            m.setType("Usinage avancé");
            System.out.println("\nUpdate OK ? " + mSvc.updateMachine(m));

            
            System.out.println("Delete machine OK ? " + mSvc.deleteMachine(m));

            
            System.out.println("Delete employé OK ? " + eSvc.deleteEmploye(e));

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
