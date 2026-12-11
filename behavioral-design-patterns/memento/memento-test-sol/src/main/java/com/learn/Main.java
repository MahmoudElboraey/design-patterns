package com.learn;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

class TextEditorState {
    private final String content;

    public TextEditorState(String content){
        this.content = content;
    }

    public String getContent () {
        return this.content;
    }

}


class History {
    private final int N;
    private final Deque<TextEditorState> prevStates = new ArrayDeque<>();
    private final Deque<TextEditorState> nextStates = new ArrayDeque<>();

    public History(int n){
        this.N = n;
    }

    public TextEditorState undo(TextEditorState state){
        if (prevStates.isEmpty()){
             return null;
        }
        nextStates.offerLast(state);
        return prevStates.pollLast();
    }

    public TextEditorState redo(TextEditorState state){
        if (nextStates.isEmpty()){
            return null;
        }
        prevStates.offerLast(state);
        return nextStates.pollLast();


    }

    public TextEditorState saveHistoryState(TextEditorState current){
        nextStates.clear();
        prevStates.offerLast(current);
        if (prevStates.size() > N){
            prevStates.removeFirst();
        }
        return current;

    }

}

class TextEditor {
    private String content = "";

    public void setContent(String content){
        this.content = content;
    }


    public String getContent () {
        return this.content;
    }

    public TextEditorState save(){
        return new TextEditorState(content);
    }

    public void restore(TextEditorState state) {
        if (state != null) this.content = state.getContent();
    }

}

public class Main {
    public static void main(String[] args) {

        TextEditor textEditor = new TextEditor();
        History history = new History(10);
        history.saveHistoryState(textEditor.save());


        textEditor.setContent("Hello, ");
        history.saveHistoryState(textEditor.save());

        textEditor.setContent("World! ");
        history.saveHistoryState(textEditor.save());


        textEditor.setContent("Welcome to design pattern course");
        textEditor.restore(history.undo(textEditor.save()));
        textEditor.restore(history.undo(textEditor.save()));
//        textEditor.restore(history.redo(textEditor.save()));


        System.out.println(textEditor.getContent());

    }
}
