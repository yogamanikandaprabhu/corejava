package PremitiveDataType;

public class VariableType {

    // Instance variable
    int instanceVar = 45;

    // Static variable
    static int staticVar = 63;

    void show() {

        // Local variable
        int localVar = 37;

        System.out.println("INSTANCE VAR: " + instanceVar);
        System.out.println("STATIC VAR: " + staticVar);
        System.out.println("LOCAL VAR: " + localVar);
    }

    public static void main(String[] args) {

        VariableType obj1 = new VariableType();
        obj1.show();

        VariableType obj2 = new VariableType();

        obj1.instanceVar = 18;

        System.out.println("After the changes:");
        
        obj1.show();
        
    }
}

