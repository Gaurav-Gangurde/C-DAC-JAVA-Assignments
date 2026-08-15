import com.example.access.PublicClass;
// import com.example.access.PackagePrivateClass; // This would cause a compile error because the class is package-private

public class AccessTest {
    public static void main(String[] args) {
        System.out.println("Testing Access Modifiers:");
        
        // We can access PublicClass and its public method because it is public
        PublicClass publicObj = new PublicClass();
        publicObj.showPublicMessage();

        /*
         * The following code is commented out because it will result in a compile-time error.
         * PackagePrivateClass is not declared as public, meaning it is only accessible 
         * within its own package (com.example.access).
         * Since AccessTest is in the default package, it cannot access PackagePrivateClass
         * or its package-private method showPackagePrivateMessage().
         * 
         * PackagePrivateClass privateObj = new PackagePrivateClass();
         * privateObj.showPackagePrivateMessage();
         */
        System.out.println("Cannot access PackagePrivateClass or its methods from outside its package.");
    }
}
