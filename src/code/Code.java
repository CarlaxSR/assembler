package code;

import java.util.Map;

public class Code {
    private static final Map<String, String> DEST_TABLE = Map.ofEntries(
        Map.entry("",    "000"),
        Map.entry("M",   "001"),
        Map.entry("D",   "010"),
        Map.entry("MD",  "011"),
        Map.entry("DM",  "011"), // Sinônimo usado em Rect.asm e Pong.asm
        Map.entry("A",   "100"),
        Map.entry("AM",  "101"),
        Map.entry("AD",  "110"),
        Map.entry("AMD", "111"),
        Map.entry("ADM", "111")  // Sinônimo aceito pela especificação
    );

    private static final Map<String, String> COMP_TABLE = Map.ofEntries(
        // a = 0
        Map.entry("0",   "0101010"),
        Map.entry("1",   "0111111"),
        Map.entry("-1",  "0111010"),
        Map.entry("D",   "0001100"),
        Map.entry("A",   "0110000"),
        Map.entry("!D",  "0001101"),
        Map.entry("!A",  "0110001"),
        Map.entry("-D",  "0001111"),
        Map.entry("-A",  "0110011"),
        Map.entry("D+1", "0011111"),
        Map.entry("A+1", "0110111"),
        Map.entry("D-1", "0001110"),
        Map.entry("A-1", "0110010"),
        Map.entry("D+A", "0000010"),
        Map.entry("D-A", "0010011"),
        Map.entry("A-D", "0000111"),
        Map.entry("D&A", "0000000"),
        Map.entry("D|A", "0010101"),
        // a = 1
        Map.entry("M",   "1110000"),
        Map.entry("!M",  "1110001"),
        Map.entry("-M",  "1110011"),
        Map.entry("M+1", "1110111"),
        Map.entry("M-1", "1110010"),
        Map.entry("D+M", "1000010"),
        Map.entry("D-M", "1010011"),
        Map.entry("M-D", "1000111"),
        Map.entry("D&M", "1000000"),
        Map.entry("D|M", "1010101")
    );

    private static final Map<String, String> JUMP_TABLE = Map.of(
        "",    "000",
        "JGT", "001",
        "JEQ", "010",
        "JGE", "011",
        "JLT", "100",
        "JNE", "101",
        "JLE", "110",
        "JMP", "111"
    );

    public static String dest(String mnemonic) {
        String bits = DEST_TABLE.get(mnemonic);
        if (bits == null) throw new IllegalArgumentException("dest inválido: " + mnemonic);
        return bits;
    }

    public static String comp(String mnemonic) {
        String bits = COMP_TABLE.get(mnemonic);
        if (bits == null) throw new IllegalArgumentException("comp inválido: " + mnemonic);
        return bits;
    }

    public static String jump(String mnemonic) {
        String bits = JUMP_TABLE.get(mnemonic);
        if (bits == null) throw new IllegalArgumentException("jump inválido: " + mnemonic);
        return bits;
    }
}