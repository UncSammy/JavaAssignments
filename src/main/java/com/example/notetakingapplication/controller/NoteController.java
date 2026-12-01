
package com.example.notetakingapplication.controller;

import com.example.notetakingapplication.model.Note;
import com.example.notetakingapplication.model.Notebook;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class NoteController {

    @FXML
    private TextField titleField;

    @FXML
    private TextArea contentArea;

    @FXML
    private ListView<Note> notesListView;

    private Notebook notebook;

    @FXML
    public void initialize() {
        notebook = new Notebook();
    }

    @FXML
    private void addNote() {

        String title = titleField.getText();
        String content = contentArea.getText();

        if (title == null || content == null
                || title.trim().isEmpty()
                || content.trim().isEmpty()) {
            return;
        }

        Note note = new Note(title, content);

        notebook.addNote(note);

        notesListView.getItems().setAll(notebook.getNotes());

        titleField.clear();
        contentArea.clear();
    }
}
