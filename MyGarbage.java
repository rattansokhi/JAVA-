public class MyGarbage {
    private int id;

    public MyGarbage(int id) {
        this.id = id;
	System.out.println("Hello i am the object no"+id);
    }

    public void finalize() {
        System.out.println("Object with ID " + id + " is being finalized.");
        // Any cleanup operations can be performed here
    }

    public static void main(String[] args) {
        // Creating objects
        MyGarbage obj1 = new MyGarbage(1);
        MyGarbage obj2 = new MyGarbage(2);
       

 
        // Nullifying references to objects
        obj1 = null;
        obj2 = null;
        
	//System.out.println("Hello after nullifying i am the object no"+obj1.id);
	//it will generate Exception Cannot read field "id" because "<local1>" is null 

        // Requesting garbage collection
        System.gc(); // This may not force immediate garbage collection
        
        // Other operations
        System.out.println("Program is still running...");
    }
}
