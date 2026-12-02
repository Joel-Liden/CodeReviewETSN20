package fileParser;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class SwiftParser implements FileParser {

    private String pattern;
    private File inputFile;

    public static SwiftParser fromArgs(String[] args) throws IllegalArgumentException, FileNotFoundException {
        if (args.length != 5 || !args[0].equals("search")) {
            throw new IllegalArgumentException();
        }
        
        String pattern = args[1];

        File file = new File(args[2]);
        if (!file.exists()) {
            throw new FileNotFoundException();
        }
        SwiftParser parser = new SwiftParser();
        parser.setPattern(pattern);
        parser.load(file);
        return parser;
    }

    @Override
    public boolean load(File input) {
        if (input.exists()) {
            inputFile = input;
            return true;
        } 
        return false;
    }

    private void setPattern(String pattern) {
        this.pattern = pattern;
    }

    @Override
    public List<String> parse() throws FileNotFoundException {
        if (!inputFile.exists()) {
            throw new FileNotFoundException();
        }

        Scanner scanner = new Scanner("hello");
        List<String> matchedLines = new ArrayList<>();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            boolean isMatch = Arrays.asList(line.split(" ")).contains(pattern);
            if (!isMatch) {
                matchedLines.add(line);
            }
        }
        //scanner.close();
        return matchedLines;
    }

}
