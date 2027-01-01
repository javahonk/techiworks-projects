import javax.naming.Context;
import javax.naming.InitialContext;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;

public class RMI_IIOPServer {
    public static void main(String[] args) {
        try {
            // Create and initialize the ORB
            ORB orb = ORB.init(args, null);

            // Get the root naming context
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // Resolve the object reference in the Naming Service
            String name = "Example";
            ExampleModule.ExampleInterface exampleImpl = ExampleInterfaceHelper.narrow(ncRef.resolve_str(name));

            // Create RMI server
            ExampleRMIImpl rmiServer = new ExampleRMIImpl(orb, exampleImpl);
            LocateRegistry.createRegistry(1099);
            Naming.rebind("ExampleRMI", rmiServer);

            System.out.println("RMI-IIOP Server ready and waiting ...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
