import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class Homework9 {
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<String, String>();

        File file = new File("db.txt");
        try {
            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNext()) {
                String id = fileScanner.next().trim();
                String password = fileScanner.next().trim();
                map.put(id, password);
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("db.txt 파일을 찾을 수 없습니다.");
            return;
        }

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("id와 password를 입력해주세요.");
            System.out.print("id : ");
            String id = scanner.nextLine().trim();

            if (!map.containsKey(id)) {
                System.out.println("입력하신 id는 존재하지 않습니다. 다시 입력해주세요.");
                System.out.println();
                continue;
            }

            System.out.print("password : ");
            String password = scanner.nextLine().trim();

            String savedPassword = map.get(id);
            if (!savedPassword.equals(password)) {
                System.out.println("비밀번호가 일치하지 않습니다. 다시 입력해주세요.");
                System.out.println();
                continue;
            }

            System.out.println("id와 비밀번호가 일치합니다.");
            break;
        }

        scanner.close();
    }
}
