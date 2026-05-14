import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Scanner;
import java.io.*;
void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Введите строку с ip-адрессом");
    String b = scanner.nextLine();
    String c = "(\\d?\\d|[0-2][0-4]\\d|25[0-5])\\.\\1\\.\\1\\.\\1";
    Pattern p = Pattern.compile(c);
    Matcher m = p.matcher(b);
    String r = "Адресс v4: ";
    while(m.find()){
        System.out.println("Адресс v4: " + m.group());
        r += m.group() + " ";
    }
    try{
        File f = new File("text.txt");
        if(f.createNewFile()){
            System.out.println("File created");
        }
        else{
            System.out.println("File already exists");
        }
    }
    catch(Exception ex){
        System.out.println(ex);
    }
    try(FileWriter writer = new FileWriter("text.txt")){
        writer.write(res);
    }
    catch(IOException ex){
        System.out.println(ex);
    }
}
