import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Put a short phrase describing the program here.
 *
 * @author Aarush Katta
 *
 */
public final class Homework36 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Homework36() {
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) throws IOException {
        String inputFile = args[0];
        String outputFile = args[1];

        // With SimpleReader and SimpleWriter
        SimpleReader in = new SimpleReader1L(inputFile);
        SimpleWriter out = new SimpleWriter1L(outputFile);

        while (!in.atEOS()) {
            out.println(in.nextLine());
        }

        in.close();
        out.close();

        // With java.io classes
        BufferedReader input;
        PrintWriter output;

        try {
            input = new BufferedReader(new FileReader(outputFile));
            output = new PrintWriter(new BufferedWriter(new FileWriter(inputFile)));
        } catch (IOException e) {
            System.err.print("Error opening file");
            return;
        }

        String s = input.readLine();
        while (s != null) {
            output.print(s);

            s = input.readLine();
        }

        input.close();
        output.close();
    }
}
