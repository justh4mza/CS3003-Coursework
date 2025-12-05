
package networkCoursework;

	import java.io.*;
	import java.net.*;

	public class SupplierClient {

	    public static void main(String[] args) throws IOException {

	        // Set up the socket, in and out variables
	        Socket supplierSocket = null;
	        PrintWriter out = null;
	        BufferedReader in = null;
	        int SupplierSocketNumber = 4545;
	        String supplierServerName = "localhost";
	        String supplierClientID = "SupplierClient";

	        try {
	        	supplierSocket = new Socket(supplierServerName, SupplierSocketNumber );
	            out = new PrintWriter(supplierSocket.getOutputStream(), true);
	            in = new BufferedReader(new InputStreamReader(supplierSocket.getInputStream()));
	        } catch (UnknownHostException e) {
	            System.err.println("Don't know about host: localhost ");
	            System.exit(1);
	        } catch (IOException e) {
	            System.err.println("Couldn't get I/O for the connection to: " + SupplierSocketNumber );
	            System.exit(1);
	        }

	        BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));
	        String fromServer;
	        String fromUser;

	        System.out.println("Initialised " + supplierClientID + " client and IO connections");

	        while (true) {
	            fromUser = stdIn.readLine();
	            if (fromUser != null) {
	                System.out.println(supplierClientID + " sending " + fromUser + " to WarehouseServer");
	                out.println(fromUser);
	            }
	            fromServer = in.readLine();
	            System.out.println(supplierClientID + " received " + fromServer + " from WarehouseServer");
	        }
	    }
	}


