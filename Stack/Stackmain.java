package Stack;

public class Stackmain {
    public static void main(String[] args) throws stackexception {
        CustomStack stack = new CustomStack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(28);
        stack.push(40);
        stack.push(89);
        // System.out.println(stack.peek());
        System.out.println(stack.pop());
        // System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        // System.out.println(stack.pop());


         dynamicStack stack1 = new dynamicStack(5);
      stack1.push(10);
        stack1.push(20);
        stack1.push(30);
        stack1.push(28);
        stack1.push(40);
        stack1.push(89);
        System.out.println(stack1.pop());
        System.out.println(stack1.pop());
        System.out.println(stack1.pop());
        System.out.println(stack1.pop());
    }

}
