package networkCoursework;
import java.io.*;
import java.net.*;

public class CustomerAClient {


	    public static void main(String[] args) throws IOException {

	    	//initialising variables that will be used frequently
	    	
	        Socket customerASocket = null;
	        PrintWriter out = null;
	        BufferedReader in = null;
	        int customerSocketNumber = 4545;
	        String customerServerName = "localhost";
	        String customerClientID = "CustomerAClient";

	        try {
	        	customerASocket = new Socket(customerServerName, customerSocketNumber);
	            out = new PrintWriter(customerASocket.getOutputStream(), true);
	            in = new BufferedReader(new InputStreamReader(customerASocket.getInputStream()));
	        } catch (UnknownHostException e) {
	            System.err.println("Don't know about host: localhost ");
	            System.exit(1);
	        } catch (IOException e) {
	            System.err.println("Couldn't get I/O for the connection to: "+ customerSocketNumber);
	            System.exit(1);
	        }

	        BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));
	        String fromServer;
	        String fromUser;

	        System.out.println("Initialised " + customerClientID + " client and IO connections");
	        

	        while (true) {
	            
	            fromUser = stdIn.readLine();
	            if (fromUser != null) {
	                System.out.println(customerClientID + " sending " + fromUser + " to WarehouseServer");
	                out.println(fromUser);
	            }
	            fromServer = in.readLine();
	            System.out.println(customerClientID + " received " + fromServer + " from WarehouseServer");
	        }
	            
	        
	
	    }
	}


