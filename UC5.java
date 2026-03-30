public class UC5 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        StringBuilder namesBuilder = new StringBuilder();
        boolean first = true;

        for (String name : args) {
            if (!first) {
                namesBuilder.append(", ");
            }
            namesBuilder.append(name);
            first = false;
        }

        System.out.println("Hello, " + namesBuilder.toString() + "!");
    }
}