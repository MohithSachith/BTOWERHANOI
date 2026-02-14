import java.util.Stack;

public class SimpleTower extends Tower {

    Stack<Integer> disks;

    SimpleTower(int t) {
        super(t);
        disks = new Stack<>();
    }

    void push(int disk) {
        disks.push(disk);
    }

    int pop() {
        return disks.pop();
    }
}
