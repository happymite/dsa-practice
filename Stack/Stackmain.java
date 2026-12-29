package Stack;

public class Stackmain {
    public static void main(String[] args) throws stackexception {
        CustomStack stack = new CustomStack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(28);
        // System.out.println(stack.peek());
        System.out.println(stack.pop());
        // System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
    }
}
