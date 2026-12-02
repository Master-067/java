
class Permissions {

    static final int ENTER = 1;   // 0001
    static final int LOCK = 2;    // 0010
    static final int GUEST = 4;   // 0100
    static final int FREEZE = 8;  // 1000

    // Set a permission
    static int grant(int current, int flag) {
        return current | flag;
    }

    // Remove a permission
    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    // Check permission
    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    // Toggle permission
    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    // Convert bit flags to readable text
    static String describe(int current) {
        String result = "";

        if ((current & ENTER) != 0) result += "ENTER|";
        if ((current & LOCK) != 0) result += "LOCK|";
        if ((current & GUEST) != 0) result += "GUEST|";
        if ((current & FREEZE) != 0) result += "FREEZE|";

        return result.isEmpty()
                ? "NONE"
                : result.substring(0, result.length() - 1);
    }

    public static void main(String[] args) {

        int permissions = 0;

        permissions = grant(permissions, ENTER);
        System.out.println("Grant ENTER    : " + describe(permissions));

        permissions = grant(permissions, GUEST);
        System.out.println("Grant GUEST    : " + describe(permissions));

        permissions = toggle(permissions, LOCK);
        System.out.println("Toggle LOCK    : " + describe(permissions));

        permissions = revoke(permissions, ENTER);
        System.out.println("Revoke ENTER   : " + describe(permissions));

        System.out.println("Has GUEST?     : " +
                           has(permissions, GUEST));

        System.out.println("Has ENTER?     : " +
                           has(permissions, ENTER));
    }
}
