package test;

import code.Code;
import symbol_table.SymbolTable;

public class AssemblerTest {
    public static void main(String[] args) {
        // Testes de Code (incluindo sinônimos DM e ADM)
        assertEq("011", Code.dest("MD"), "dest MD");
        assertEq("011", Code.dest("DM"), "dest DM");
        assertEq("111", Code.dest("AMD"), "dest AMD");
        assertEq("111", Code.dest("ADM"), "dest ADM");
        assertEq("000", Code.dest(""), "dest vazio");

        assertEq("0011111", Code.comp("D+1"), "comp D+1");
        assertEq("1110111", Code.comp("M+1"), "comp M+1");
        assertEq("1010011", Code.comp("D-M"), "comp D-M");

        assertEq("001", Code.jump("JGT"), "jump JGT");
        assertEq("111", Code.jump("JMP"), "jump JMP");
        assertEq("000", Code.jump(""), "jump vazio");

        // Exemplo completo do enunciado: MD=M+1 -> 1111110111011000
        String fullC = "111" + Code.comp("M+1") + Code.dest("MD") + Code.jump("");
        assertEq("1111110111011000", fullC, "C-instruction MD=M+1");

        // Testes de SymbolTable
        SymbolTable st = new SymbolTable();
        assertEq("0", String.valueOf(st.getAddress("SP")), "SP");
        assertEq("15", String.valueOf(st.getAddress("R15")), "R15");
        assertEq("16384", String.valueOf(st.getAddress("SCREEN")), "SCREEN");
        assertEq("24576", String.valueOf(st.getAddress("KBD")), "KBD");
        st.addEntry("LOOP", 4);
        assertEq("true", String.valueOf(st.contains("LOOP")), "contains LOOP");
        assertEq("4", String.valueOf(st.getAddress("LOOP")), "address LOOP");

        System.out.println("Todos os testes unitarios passaram!");
    }

    private static void assertEq(String expected, String actual, String label) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + " -> esperado: " + expected + ", obtido: " + actual);
        }
    }
}