package parser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Parser {
    private final List<String> lines = new ArrayList<>();
    private int index = -1;
    private String current;

    public Parser(File inputFile) throws IOException {
        for (String line : Files.readAllLines(inputFile.toPath())) {
            String clean = line.split("//", 2)[0].replaceAll("\\s+", "");
            if (!clean.isEmpty()) {
                lines.add(clean);
            }
        }
    }

    public boolean hasMoreInstructions() {
        return index + 1 < lines.size();
    }

    public void advance() {
        index++;
        current = lines.get(index);
    }

    public InstructionType instructionType() {
        if (current.startsWith("@")) return InstructionType.A_INSTRUCTION;
        if (current.startsWith("(")) return InstructionType.L_INSTRUCTION;
        return InstructionType.C_INSTRUCTION;
    }

    public String symbol() {
        if (current.startsWith("@")) return current.substring(1);
        if (current.startsWith("(") && current.endsWith(")")) {
            return current.substring(1, current.length() - 1);
        }
        return "";
    }

    public String dest() {
        int eqIdx = current.indexOf('=');
        return eqIdx != -1 ? current.substring(0, eqIdx) : "";
    }

    public String comp() {
        int start = current.indexOf('=') + 1; // 0 se não houver '='
        int semiIdx = current.indexOf(';');
        return semiIdx != -1 ? current.substring(start, semiIdx) : current.substring(start);
    }

    public String jump() {
        int semiIdx = current.indexOf(';');
        return semiIdx != -1 ? current.substring(semiIdx + 1) : "";
    }
}