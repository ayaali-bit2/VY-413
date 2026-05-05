package org.example;
import java.io.FileWriter;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        FileWriter writer = null;
        try {
            writer = new FileWriter("large_file.txt");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            writer.write("A".repeat(35000));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}