

import java.io.*;


class Counter {
    public String filesDir;
    public String option;
    public String[] args;
    int startIndex;

    public Counter( String filesDir,String option, String[] args, int startIndex) {
        this.filesDir = filesDir;
        this.args = args;
        this.option = option;
        this.startIndex = startIndex;
    }
    public int[] getCounts(String fileNamePath) {
        int byteCount = 0;
        int lineCount = 0;
        int charCount = 0;
        int wordCount = 0;

        boolean inWord = false;
        try(FileInputStream fis = new FileInputStream(fileNamePath)) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while((bytesRead = fis.read(buffer)) != -1) {
                byteCount += bytesRead;

                for (int i = 0; i < bytesRead;i++) {
                    char c = (char) buffer[i];
                    charCount++;
                    if (c == '\n') lineCount++;

                    if (Character.isWhitespace(c)) {
                        inWord = false;
                    } else {
                        if(!inWord) {
                            inWord = true;
                            wordCount++;
                        }
                    }
                }
            }

            return new int[]{byteCount, lineCount, wordCount, charCount};
        } catch (FileNotFoundException e) {
            System.out.println("File Not found!!");
        } catch (IOException e) {
            System.out.println("Error in byte count: " + e.getMessage());
        }
        return null;
    }

    public void countHandler() {
        for(int i = startIndex; i < args.length; i++) {
            String fileName = args[i];
            //byte, line, word, char
            int[] counts = getCounts(filesDir + "/" + fileName);
            if(counts == null) continue;
            switch (option) {
                case "-c":
                    System.out.printf("Byte count: %d %s\n", counts[0], fileName);
                    break;
                case "-l":
                    System.out.printf("Line count: %d %s\n", counts[1], fileName);
                    break;
                case "-w":
                    System.out.printf("Word count: %d %s\n", counts[2], fileName);
                    break;
                case "-m":
                    System.out.printf("Char count: %d %s\n", counts[3], fileName);
                    break;
                default:
                    System.out.printf("Counts: Byte: %d, Line: %d, Word: %d, Char: %d %s\n", counts[0], counts[1], counts[2], counts[3], fileName);
                    break;
            }
        }
    }

}

public class CustomWC {

    public static void main(String[] args) {
        Counter counter = null;
        if(args.length < 2) {
            System.out.println("Please enter at least one filename!!");
        } else {
            if(args[0].startsWith("-")) {
                counter =  new Counter(args[0], args[1], args, 2);
            } else {

                counter =  new Counter(args[0], "-clwm", args, 1);
            }
            counter.countHandler();
        }
    }
}
