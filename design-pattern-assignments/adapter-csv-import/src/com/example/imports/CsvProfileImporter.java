package com.example.imports;

import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public class CsvProfileImporter implements ProfileImporter {

    NaiveCsvReader naiveCsvReader;
    ProfileService profileService;

    public CsvProfileImporter(NaiveCsvReader naiveCsvReader, ProfileService profileService) {
        this.naiveCsvReader = Objects.requireNonNull(naiveCsvReader);
        this.profileService = Objects.requireNonNull(profileService);   
    }

    @Override
    public int importFrom(Path csvFile) {
        List<String[]> rows = naiveCsvReader.read(csvFile);
        int rowNumber = 0;
        for (String[] row : rows) {
            rowNumber++;
            if (row.length < 3){
                System.out.println("Skipping " + rowNumber + ": Invalid number of columns, required at least 3, found " + row.length);
                continue;
            }
            
            String id = row[0].trim();
            String name = row[1].trim();
            String email = row[2].trim();

            if(id.isEmpty()){
                System.out.println("Skipping " + rowNumber + ": Invalid id (empty)");
                continue;
            }
            if(name.isEmpty()){
                System.out.println("Skipping " + rowNumber + ": Invalid name (empty)");
                continue;
            }
            if(email.isEmpty()){
                System.out.println("Skipping " + rowNumber + ": Invalid email (empty)");
                continue;
            }

            if(!email.contains("@")){
                System.out.println("Skipping " + rowNumber + ": Invalid email (missing @)");
                continue;
            }

            try{
                profileService.createProfile(id, email, name);
                System.out.println("Imported " + rowNumber + ": " + id + " " + email + " " + name);
            } catch(IllegalArgumentException e){
                System.out.println("Invalid row, required 3 columns, found " + row.length);
                continue;
            }
        }
        return rows.size();
    }
}
