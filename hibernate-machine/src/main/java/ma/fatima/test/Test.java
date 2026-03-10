package ma.fatima.test;


import ma.fatima.entities.Machine;
import ma.fatima.entities.Salle;
import ma.fatima.services.MachineService;
import ma.fatima.services.SalleService;

import java.util.Date;

public class Test {

    public static void main(String[] args) {

        SalleService ss=new SalleService();
        MachineService ms=new MachineService();

        Salle s1=new Salle("A1","Informatique");
        Salle s2=new Salle("B1","Réseau");

        ss.create(s1);
        ss.create(s2);

        Machine m1=new Machine("PC001","HP",new Date(),s1);
        Machine m2=new Machine("PC002","Dell",new Date(),s2);
        Machine m3=new Machine("PC003","Lenovo",new Date(),s1);

        ms.create(m1);
        ms.create(m2);
        ms.create(m3);

        System.out.println("Liste des salles");

        for(Salle s:ss.findAll()){

            System.out.println("Salle:"+s.getCode());

            for(Machine m:s.getMachines()){

                System.out.println("Machine:"+m.getRef()+" marque:"+m.getMarque());

            }

        }

    }
}