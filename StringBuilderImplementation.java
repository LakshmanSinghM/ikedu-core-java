import java.util.Stack;

class SnapShot {
    char[] value;
    int count;

    SnapShot(char[] value, int count) {
        // deep copy
        this.value = new char[value.length];
        System.arraycopy(value, 0, this.value, 0, value.length);
        this.count = count;
    }
}

class MyStringBuilder {
    char[] value;
    int count;
    Stack<SnapShot> stack = new Stack<>();

    MyStringBuilder() {
        value = new char[16];
        save(); // initial empty state
    }

    private void ensureCapacity(int minCap) {
        if (minCap > value.length) {
            int newCapacity = value.length * 2 + 2;
            char[] newArr = new char[newCapacity];
            System.arraycopy(value, 0, newArr, 0, count);
            value = newArr;
        }
    }

    public MyStringBuilder append(String s) {
        int minCap = count + s.length();
        ensureCapacity(minCap);

        for (int i = 0; i < s.length(); i++) {
            value[count++] = s.charAt(i);
        }

        save(); // store full state/snapshot
        return this;
    }

    private void save() {
        stack.push(new SnapShot(value, count));
    }

    public MyStringBuilder undo() {
        if (stack.size() <= 1)
            return this; // keep at least one state

        stack.pop(); // remove current
        SnapShot prev = stack.peek();

        this.value = new char[prev.value.length];
        System.arraycopy(prev.value, 0, this.value, 0, prev.value.length);
        this.count = prev.count;

        return this;
    }

    public String toString() {
        return new String(value, 0, count);
    }

    // we can many more methods like delete and all
}

public class StringBuilderImplementation {

    public static void main(String[] args) {
        MyStringBuilder sb = new MyStringBuilder();
        sb.append("hello");
        sb.append("hi");
        sb.append("ok");
        sb.append("by");
        System.out.println(sb);
        sb.undo();
        System.out.println(sb);
        sb.undo();
        sb.undo();
        System.out.println(sb);

        // output
        // hellohiokby
        // hellohiok
        // hello
    }
}