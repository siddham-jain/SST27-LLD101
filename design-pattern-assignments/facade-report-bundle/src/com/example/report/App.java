package com.example.report;
import java.nio.file.*; import java.util.*;

public class App {
    public static void main(String[] args) {
        Map<String,Object> data = Map.of("name", "Quarterly");
        AuditLog log = new AuditLog();
        JsonWriter jw = new JsonWriter(); 
        Zipper z = new Zipper(); 
        ReportBundleFacade facade = new ReportBundleFacade(log, jw, z);
        Path zip = facade.export(data, Path.of("out"), "report");
        System.out.println("DONE " + zip);
        // TODO: Replace the above with a single call to ReportBundleFacade.export(...)
    }
}
