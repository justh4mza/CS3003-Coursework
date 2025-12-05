package networkCoursework;
import java.net.*;
import java.io.*;

public class SharedWarehouseState{

	private int apples = 1000;
	private int oranges = 1000;
	private boolean accessing=false; // true a thread has a lock, false otherwise
	private int threadsWaiting=0; // number of waiting writers

	
	//Attempt to aquire a lock

	public synchronized void acquireLock() throws InterruptedException{
		Thread me = Thread.currentThread(); // get a ref to the current thread
		System.out.println(me.getName()+" is attempting to acquire a lock!");	
		++threadsWaiting;
		while (accessing) {  // while someone else is accessing or threadsWaiting > 0
			System.out.println(me.getName()+" waiting to get a lock as someone else is accessing...");
			//wait for the lock to be released - see releaseLock() below
			wait();
		}
		// nobody has got a lock so get one
		--threadsWaiting;
		accessing = true;
		System.out.println(me.getName()+" got a lock!"); 
	}

	// Releases a lock to when a thread is finished

	public synchronized void releaseLock() {
		//release the lock and tell everyone
		accessing = false;
		notifyAll();
		Thread me = Thread.currentThread(); // get a ref to the current thread
		System.out.println(me.getName()+" released a lock!");
	}


	/* The processInput method */

	public synchronized String processInput(String myThreadName, String theInput) {
		System.out.println(myThreadName + " received "+ theInput);
		String theOutput = null;

		String[] parts = theInput.split(" ");
		String req = parts[0];
		// Check what the client said
		if (req.equalsIgnoreCase("CHECK_STOCK")) {
            theOutput = "There are " + apples + " and " + oranges+" Oranges";

        } else if (req.equalsIgnoreCase("BUY_APPLES")) {
            int qty = Integer.parseInt(parts[1]);
            apples -= qty;
            theOutput = "You bought " + qty + ", There are now " + apples + " Apples, and " + oranges+" Oranges";

        } else if (req.equalsIgnoreCase("BUY_ORANGES")) {
            int qty = Integer.parseInt(parts[1]);
            oranges -= qty;
            theOutput = "You bought " + qty + ", There are now " + apples + " Apples, and " + oranges+" Oranges";

        } else if (req.equalsIgnoreCase("ADD_APPLES")) {
            int qty = Integer.parseInt(parts[1]);
            apples += qty;
            theOutput = "Added " + qty + " apples. Stock: " + apples;

        } else if (req.equalsIgnoreCase("ADD_ORANGES")) {
            int qty = Integer.parseInt(parts[1]);
            oranges += qty;
            theOutput = "Added " + qty + " oranges. Stock: " + oranges;

        } else {
            theOutput = myThreadName + "unfamiliar request...please try CHECK_STOCK,BUY_APPLES X, BUY_ORANGES X,ADD_APPLES X, ADD_ORANGES X";
        }


		//Return the output message to the WarehouseServer
		System.out.println(theOutput);
		return theOutput;
	}	
}

