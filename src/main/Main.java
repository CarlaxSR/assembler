package main;

import code.Code;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import parser.InstructionType;
import parser.Parser;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            System.out.println("Uso: java -cp out main.Main <caminho/Prog.asm>");
            return;
        }

        File input = new File(args[0]);
        File output = new File(input.getAbsolutePath().replaceAll("\\.asm$", ".hack"));

        Parser parser = new Parser(input);
        try (FileWriter out = new FileWriter(output)) {
            while (parser.hasMoreInstructions()) {
                parser.advance();
                InstructionType type = parser.instructionType();

                if (type == InstructionType.A_INSTRUCTION) {
                    int value = Integer.parseInt(parser.symbol());
                    out.write(to16BitBinary(value) + "\n");
                } else if (type == InstructionType.C_INSTRUCTION) {
                    String bin = "111"
                        + Code.comp(parser.comp())
                        + Code.dest(parser.dest())
                        + Code.jump(parser.jump());
                    out.write(bin + "\n");
                }
            }
        }
        System.out.println("Gerado: " + output.getAbsolutePath());
    }

    private static String to16BitBinary(int value) {
        return String.format("0%15s", Integer.toBinaryString(value)).replace(' ', '0');
    }
}