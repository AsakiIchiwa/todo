package com.todo;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

public class NoteHandler extends DatabaseHelper {
    public NoteHandler(Context context) {
        super(context);
    }

    public boolean createNote(Note note) {
        ContentValues values = new ContentValues();
        values.put("title", note.getTitle());
        values.put("description", note.getDescription());

        SQLiteDatabase db = this.getWritableDatabase();

        db.insert("Note", null, values);
        boolean isSuccess = db.insert("Note", null, values) > 0;
        db.close();
        return isSuccess;
    }

    public ArrayList<Note> readNotes(){
        ArrayList<Note> notes = new ArrayList<>();

        String query = "SELECT * FROM Note ORDER BY id ASC";
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(query, null);

        if(cursor.moveToFirst()){
            do{
                @SuppressLint("Range") int id = Integer.parseInt(cursor.getString(cursor.getColumnIndex("id")));
                @SuppressLint("Range") String title = cursor.getString(cursor.getColumnIndex("title"));
                @SuppressLint("Range") String description = cursor.getString(cursor.getColumnIndex("description"));

                Note note = new Note(title, description);
                note.setId(id);
                notes.add(note);

            }while (cursor.moveToNext());
            cursor.close();
            db.close();

            }
        return notes;
    }
        public Note readSingleNote(int id){
        Note note = null;
        String query = "SELECT * FROM Note WHERE id = " + id;
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(query, null);
        if(cursor.moveToFirst()){
            @SuppressLint("Range") int noteId = Integer.parseInt(cursor.getString(cursor.getColumnIndex("id")));
            @SuppressLint("Range") String title = cursor.getString(cursor.getColumnIndex("title"));
            @SuppressLint("Range") String description = cursor.getString(cursor.getColumnIndex("description"));
            note = new Note(title, description);
            note.setId(noteId);
        }
            cursor.close();
            db.close();
            return note;
        }

        public boolean updateNote(Note note){
            ContentValues values = new ContentValues();
            values.put("title", note.getTitle());
            values.put("description", note.getDescription());
            SQLiteDatabase db = this.getWritableDatabase();
            boolean isSuccess = db.update("Note", values, "id ='" + note.getId() + "'", null) > 0;
            db.close();
            return isSuccess;
        }

        public boolean deleteNote(int id) {
            boolean isDeleted = false;
            SQLiteDatabase db = this.getWritableDatabase();
            isDeleted = db.delete("Note", "id ='" + id + "'", null) > 0;
            db.close();
            return isDeleted;
        }
    }
