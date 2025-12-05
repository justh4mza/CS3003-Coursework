package networkCoursework;

import java.net.*;
import java.io.*;

public class WarehouseServer {
  public static void main(String[] args) throws IOException {

	ServerSocket WarehouseServerSocket = null;
    boolean listening = true;
    String WarehouseServerName = "WarehouseServer";
    int WarehouseServerNumber = 4545;
    

    //Create the shared object in the global scope...
    
    SharedWarehouseState ourSharedWarehouseStateObject = new SharedWarehouseState();
        
    // Make the server socket

    try {
    	WarehouseServerSocket = new ServerSocket(WarehouseServerNumber);
    } catch (IOException e) {
      System.err.println("Could not start " + WarehouseServerName + " specified port.");
      System.exit(-1);
    }
    System.out.println(WarehouseServerName + " started");

    //Got to do this in the correct order with only four clients!  Can automate this...
    
    while (listening){
      new WarehouseServerThread(WarehouseServerSocket.accept(), "WarehouseServerThread1", ourSharedWarehouseStateObject).start();
      new WarehouseServerThread(WarehouseServerSocket.accept(), "WarehouseServerThread2", ourSharedWarehouseStateObject).start();
      new WarehouseServerThread(WarehouseServerSocket.accept(), "WarehouseServerThread3", ourSharedWarehouseStateObject).start();
      new WarehouseServerThread(WarehouseServerSocket.accept(), "WarehouseServerThread4", ourSharedWarehouseStateObject).start();
      System.out.println("New " + WarehouseServerName + " thread started.");
    }
    WarehouseServerSocket.close();
  }
}