package com.journalapp.journalapp.controller;

import com.journalapp.journalapp.model.JournalEntry;
import com.journalapp.journalapp.service.JournalService;
import org.apache.coyote.Response;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journals")
public class JournalEntryController {

    @Autowired
    JournalService service;

//    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry entry){
        entry.setDate(LocalDateTime.now());
        JournalEntry saved = service.saveEntry(entry);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }


    @GetMapping
    public ResponseEntity<List<JournalEntry>> getAllEntries(){
        List<JournalEntry> entries =  service.getAllEntries();

        return ResponseEntity.status(HttpStatus.OK).body(entries);
    }



    @GetMapping("/{id}")
    public ResponseEntity<JournalEntry> getById(@PathVariable ObjectId id){
        Optional<JournalEntry> optionalEntry = service.getEntry(id);

        if(optionalEntry.isPresent()){
            JournalEntry entry = optionalEntry.get();

            return ResponseEntity.status(HttpStatus.OK).body(entry);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable ObjectId id){
        if(service.getEntry(id).isPresent()){
            service.deleteByid(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }


    @PutMapping("/{id}")

    public ResponseEntity<JournalEntry> update(@PathVariable ObjectId id, @RequestBody JournalEntry updatedEntry){
        Optional<JournalEntry> optionalOld = service.getEntry(id);
        if(optionalOld.isPresent()){
            JournalEntry oldEntry = optionalOld.get();

            oldEntry.setTitle(updatedEntry.getTitle() != null && !updatedEntry.getTitle().equals("") ? updatedEntry.getTitle() : oldEntry.getTitle());
            oldEntry.setContent(updatedEntry.getContent() != null && !updatedEntry.getContent().equals("")? updatedEntry.getContent() : oldEntry.getContent());

            JournalEntry saved = service.saveEntry(oldEntry);

            return ResponseEntity.status(HttpStatus.OK).body(saved);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
