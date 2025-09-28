package design.hard;
import java.util.*;

public class TextEditor {
}



class TextEditor1 {
    private Stack<String> undoStack = new Stack<>();
    private Stack<String> redoStack = new Stack<>();
    private String text = "";

    public void type(String input) {
        undoStack.push(text);
        text += input;
        redoStack.clear();
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
        }
    }

    public String getText() { return text; }
}

// ✅ Main for TextEditor
class TextEditorDemo {
    public static void main(String[] args) {
        TextEditor1 editor = new TextEditor1();
        editor.type("Hello");
        System.out.println("Text: " + editor.getText()); // Hello
        editor.type(" World");
        System.out.println("Text: " + editor.getText()); // Hello World
        editor.undo();
        System.out.println("After undo: " + editor.getText()); // Hello
        editor.redo();
        System.out.println("After redo: " + editor.getText()); // Hello World
    }
}


