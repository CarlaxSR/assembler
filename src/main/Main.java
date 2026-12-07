package main;

import code.Code;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import parser.InstructionType;
import parser.Parser;
import symbol_table.SymbolTable;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            System.out.println("Uso: java -cp out main.Main <caminho/Prog.asm>");
            return;
        }

        File input = new File(args[0]);
        File output = new File(input.getAbsolutePath().replaceAll("\\.asm$", ".hack"));
        SymbolTable st = new SymbolTable();

        // === Primeira passagem: registra rótulos (XXX) ===
        Parser firstPass = new Parser(input);
        int romAddress = 0;
        while (firstPass.hasMoreInstructions()) {
            firstPass.advance();
            if (firstPass.instructionType() == InstructionType.L_INSTRUCTION) {
                st.addEntry(firstPass.symbol(), romAddress);
            } else {
                romAddress++;
            }
        }

        // === Segunda passagem: traduz instruções e aloca variáveis a partir de 16 ===
        Parser secondPass = new Parser(input);
        int nextVariableAddress = 16;
        try (FileWriter out = new FileWriter(output)) {
            while (secondPass.hasMoreInstructions()) {
                secondPass.advance();
                InstructionType type = secondPass.instructionType();

                if (type == InstructionType.A_INSTRUCTION) {
                    String sym = secondPass.symbol();
                    int value;
                    if (sym.matches("\\d+")) {
                        value = Integer.parseInt(sym);
                    } else {
                        if (!st.contains(sym)) {
                            st.addEntry(sym, nextVariableAddress++);
                        }
                        value = st.getAddress(sym);
                    }
                    out.write(to16BitBinary(value) + "\n");
                } else if (type == InstructionType.C_INSTRUCTION) {
                    String bin = "111"
                        + Code.comp(secondPass.comp())
                        + Code.dest(secondPass.dest())
                        + Code.jump(secondPass.jump());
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