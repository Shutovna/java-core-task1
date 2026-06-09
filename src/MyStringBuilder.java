import java.util.ArrayDeque;
import java.util.Deque;

public class MyStringBuilder {
    private char[] value;
    private int count;
    private final Deque<Snapshot> history = new ArrayDeque<>();
    private static final int MAX_HISTORY = 50;

    private record Snapshot(char[] value, int count) {
            private Snapshot(char[] value, int count) {
                this.value = value.clone();
                this.count = count;
            }

            @Override
            public char[] value() {
                return value.clone();
            }
        }

    public MyStringBuilder() {
        this(16);
    }

    public MyStringBuilder(int capacity) {
        value = new char[capacity];
        count = 0;
    }

    public MyStringBuilder(String str) {
        this(str.length() + 16);
        append(str);
    }

    private void saveState() {
        if (history.size() >= MAX_HISTORY) {
            history.pollFirst();
        }
        history.push(new Snapshot(value, count));
    }

    public void undo() {
        if (history.isEmpty()) {
            throw new IllegalStateException("Нет действий для отмены");
        }
        Snapshot previous = history.pop();
        this.value = previous.value();
        this.count = previous.count();
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity > value.length) {
            int newCapacity = Math.max(minCapacity, value.length * 2);
            char[] newValue = new char[newCapacity];
            System.arraycopy(value, 0, newValue, 0, count);
            value = newValue;
        }
    }

    public MyStringBuilder append(String str) {
        if (str == null) str = "null";
        saveState();
        int len = str.length();
        ensureCapacity(count + len);
        str.getChars(0, len, value, count);
        count += len;
        return this;
    }

    public MyStringBuilder append(char c) {
        saveState();
        ensureCapacity(count + 1);
        value[count++] = c;
        return this;
    }

    public MyStringBuilder insert(int offset, String str) {
        if (offset < 0 || offset > count) throw new StringIndexOutOfBoundsException(offset);
        if (str == null) str = "null";
        saveState();
        int len = str.length();
        ensureCapacity(count + len);
        System.arraycopy(value, offset, value, offset + len, count - offset);
        str.getChars(0, len, value, offset);
        count += len;
        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        if (start < 0) throw new StringIndexOutOfBoundsException(start);
        if (end > count) end = count;
        if (start > end) throw new StringIndexOutOfBoundsException();
        saveState();
        int len = end - start;
        if (len > 0) {
            System.arraycopy(value, end, value, start, count - end);
            count -= len;
        }
        return this;
    }

    public MyStringBuilder replace(int start, int end, String str) {
        saveState();
        delete(start, end);
        insert(start, str);
        return this;
    }

    public int length() {
        return count;
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }
}