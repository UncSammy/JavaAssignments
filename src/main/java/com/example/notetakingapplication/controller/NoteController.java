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

        notesListView.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldNote, selectedNote) -> {
                    if (selectedNote != null) {
                        titleField.setText(selectedNote.getTitle());
                        contentArea.setText(selectedNote.getContent());
                    }
                });
    }

    @FXML
    private void addNote() {
        String title = titleField.getText();
        String content = contentArea.getText();

        if (title.trim().isEmpty() || content.trim().isEmpty()) {
            return;
        }

        notebook.addNote(new Note(title, content));
        notesListView.getItems().setAll(notebook.getNotes());

        titleField.clear();
        contentArea.clear();
    }

    @FXML
    private void editNote() {
        Note selectedNote = notesListView.getSelectionModel().getSelectedItem();

        if (selectedNote == null) {
            return;
        }

        String title = titleField.getText();
        String content = contentArea.getText();

        if (title.trim().isEmpty() || content.trim().isEmpty()) {
            return;
        }

        selectedNote.setTitle(title);
        selectedNote.setContent(content);

        notesListView.refresh();
        notesListView.getSelectionModel().select(selectedNote);
    }

    @FXML
    private void deleteNote() {
        Note selectedNote = notesListView.getSelectionModel().getSelectedItem();

        if (selectedNote == null) {
            return;
        }

        notebook.removeNote(selectedNote);
        notesListView.getItems().setAll(notebook.getNotes());

        titleField.clear();
        contentArea.clear();
    }
}