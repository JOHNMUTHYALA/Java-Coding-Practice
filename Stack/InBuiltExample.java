import java.util.*;

public class InBuiltExample {
    public static void main(String[] args) {
     /*   Stack<Integer> stack=new Stack<>();
        stack.push(10);
        stack.push(20);
        System.out.println(stack.pop());
    }
}
*/
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        System.out.println(queue.remove());
    }
}
