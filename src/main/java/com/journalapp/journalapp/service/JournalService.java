package com.journalapp.journalapp.service;

import com.journalapp.journalapp.model.JournalEntry;
import com.journalapp.journalapp.repository.JournalRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JournalService {
    @Autowired
    private JournalRepository repository;

    // post
    public JournalEntry saveEntry(JournalEntry entry){

        repository.save(entry);
        return entry;
    }

    // get - all entries
    public List<JournalEntry> getAllEntries(){
        return repository.findAll();
    }

    // get a single entry
    public Optional<JournalEntry> getEntry(ObjectId id){
        return repository.findById(id);
    }

    // delete by id
    public void deleteByid(ObjectId id){
        repository.deleteById(id);
    }
}
