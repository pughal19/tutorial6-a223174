import java.util.Scanner;
import java.util.Stack;

class UndoEditor {
    private Stack<String> textStack;
    private Stack<String> undoStack;

    public UndoEditor() {
        textStack = new Stack<>();
        undoStack = new Stack<>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

    public String undo() {
        if (textStack.isEmpty()) {
            return null;
        }
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }

    public void displayUndoHistory() {
        System.out.println("Undo history:");
        System.out.println(String.join(" ", undoStack));
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        System.out.println(String.join(" ", textStack));
    }
}

public class MyUndoEditor {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        while (in.hasNextLine()) {
            String word = in.nextLine().trim();

            if (word.equals("EXIT")) {
                break;
            }

            if (word.equalsIgnoreCase("UNDO")) {
                if (editor.undo() == null) {
                    System.out.println("Nothing to undo.");
                }
            } else if (!word.isEmpty()) {
                editor.addText(word);
            }
        }
        in.close();

        editor.displayFinalSentence();
        editor.displayUndoHistory();
    }
}