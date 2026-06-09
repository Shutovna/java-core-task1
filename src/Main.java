public class Main {
    public static void main(String[] args) {
        MyStringBuilder sb = new MyStringBuilder();

        sb.append("Hello");
        sb.append(", ");
        sb.append("world");
        System.out.println("После append: " + sb);   // Hello, world

        sb.insert(5, " beautiful");
        System.out.println("После insert: " + sb);   // Hello beautiful, world

        sb.undo();   // отменяем insert
        System.out.println("После undo: " + sb);     // Hello, world

        sb.undo();   // отменяем append("world")
        System.out.println("После ещё одного undo: " + sb); // Hello,

        sb.undo();   // отменяем append(", ")
        System.out.println("После третьего undo: " + sb);   // Hello
    }
}
