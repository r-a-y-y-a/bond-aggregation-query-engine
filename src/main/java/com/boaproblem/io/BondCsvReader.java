package com.boaproblem.io;

import com.boaproblem.model.Bond;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;

public final class BondCsvReader {

    private BondCsvReader() {}

    public static HashMap<String, Bond> read(Path path) throws IOException {
        HashMap<String, Bond> bonds = new HashMap<>();
        List<String> lines = Files.readAllLines(path);
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            String[] cols = line.split(",", -1);
            String bondId         = cols[0].trim();
            double couponRate     = Double.parseDouble(cols[1].trim());
            int couponFrequency   = Integer.parseInt(cols[2].trim());
            int monthsSinceCoupon = Integer.parseInt(cols[3].trim());
            bonds.put(bondId, new Bond(bondId, couponRate, couponFrequency, monthsSinceCoupon));
        }
        return bonds;
    }
}
