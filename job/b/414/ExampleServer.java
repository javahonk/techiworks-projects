import ExampleModule.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.PortableServer.POA;

class ExampleImpl extends ExampleInterfacePOA {
    private ORB orb;

    public void setORB(ORB orb_val) {
        orb = orb_val;
    }

    @Override
    public String sayHello() {
        return "Hello from CORBA!";
    }
}

public class ExampleServer {
    public static void main(String[] args) {
        try {
            // Create and initialize the ORB
            ORB orb = ORB.init(args, null);
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            // Create servant and register it with the ORB
            ExampleImpl exampleImpl = new ExampleImpl();
            exampleImpl.setORB(orb);

            // Get the object reference from the servant
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(exampleImpl);
            ExampleInterface href = ExampleInterfaceHelper.narrow(ref);

            // Register the object reference in the naming service
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            String name = "Example";
            NameComponent path[] = ncRef.to_name(name);
            ncRef.rebind(path, href);

            System.out.println("ExampleServer ready and waiting ...");

            // Wait for invocations from clients
            orb.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
