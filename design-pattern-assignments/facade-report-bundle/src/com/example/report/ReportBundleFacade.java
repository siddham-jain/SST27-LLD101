package com.example.report;

import java.nio.file.Path;
import java.util.Map;

public class ReportBundleFacade {
    AuditLog log;
    JsonWriter jw;
    Zipper z;

    public ReportBundleFacade(AuditLog log, JsonWriter jw, Zipper z) {
        this.log = log;
        this.jw = jw;
        this.z = z;
    }

    public Path export(Map<String,Object> data, Path outDir, String baseName) {
        Path json = jw.write(data, outDir, baseName);
        Path zip = z.zip(json, outDir.resolve(baseName + ".zip"));
        log.log("exported " + zip);
        return zip;
    }
}
