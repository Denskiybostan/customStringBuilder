package org.example;

import java.util.ArrayDeque;
import java.util.Deque;

public class CustomStringBuilder {
    private StringBuilder sb = new StringBuilder();
    private Deque<Memento> history = new ArrayDeque<>();
    public CustomStringBuilder append (String str) {
        saveSnapShot();
        sb.append(str);
        return this;
    }
    public CustomStringBuilder delete(int start, int end) {
        saveSnapShot();
        sb.delete(start, end);
        return this;
    }
    public CustomStringBuilder insert(int offset, String str) {
        saveSnapShot();
        sb.insert(offset, str);
        return this;
    }

    private void saveSnapShot() {
        history.push(new Memento(sb.toString()));
    }
    public void undo() {
        if (!history.isEmpty()) {
            sb = new StringBuilder(history.pop().getState());
        }
    }

    private static class Memento {
        private final String state;

        private Memento(String state) {
            this.state = state;
        }
        public String getState() {
            return state;
        }
    }
    @Override
    public String toString() {
        return sb.toString();
    }
    public int length() {
        return sb.length();
    }
    public char charAt(int index) {
        return sb.charAt(index);
    }
}
