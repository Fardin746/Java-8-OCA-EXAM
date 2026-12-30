public class Demo {

    public int notValid() {
        int y = 10;
        int x;
        int reply = x + y; // DOES NOT COMPILE
        return reply;
    }
}


//    A local variable is a variable defi ned within a method. Local variables must be initialized
//    before use. They do not have a default value and contain garbage data until initialized. The
//    compiler will not let you read an uninitialized value. For example, the following code
//    generates a compiler error: