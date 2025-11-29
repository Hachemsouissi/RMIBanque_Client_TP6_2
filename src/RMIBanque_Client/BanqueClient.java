package RMIBanque_Client;

import rmiService.IBanque;
import metier.Compte;

import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Properties;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            Properties env = new Properties();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.rmi.registry.RegistryContextFactory");
            env.put(Context.PROVIDER_URL, "rmi://localhost:1099");
            InitialContext ctx = new InitialContext(env);

            IBanque banque = (IBanque) ctx.lookup("IBanque");

            Compte c1 = new Compte(1001, 500.0);
            String resCreate = banque.creerCompte(c1);
            System.out.println("création : " + resCreate);

            String info = banque.getInfoCompte(1001);
            System.out.println("info compte 1001 : " + info);

            Compte cDuplicate = new Compte(1001, 1000.0);
            System.out.println("tentative doublon : " + banque.creerCompte(cDuplicate));

            System.out.println("Client terminé.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
