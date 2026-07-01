/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joysistvi.recordingapp.repository;


// Repo needs model
import com.joysistvi.recordingapp.model.Song;
import java.util.List;

public interface SongRepo {
    boolean addSong(Song song);
    List<Song> getAllSongs();
    boolean updateSongTitle(int id, String newTitle);
    boolean deleteSong(int id);
}

