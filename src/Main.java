import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<User> users = new ArrayList<>();
        System.out.println("欢迎来到学生管理系统");
        System.out.println("请选择操作1登录 2注册 3忘记密码");
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        switch (a){
            case 1:login(users);
        }
    }
    public static void login(ArrayList<User> users){
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入用户名");
        String username = scanner.nextLine();
        User currentUser = findUser(users, username);
        if(currentUser == null){
            System.out.println("用户名未注册，请先注册");
            return;
        }
        int chance = 3;
        while(chance>0){
            System.out.println("请输入密码");
            String password = scanner.nextLine();
            String verifyCode=generateCode();
            System.out.println(verifyCode);
            System.out.println("请输入验证码");
            String code = scanner.nextLine();
            if(!code.equals(verifyCode)){
                System.out.println("验证码错误,重新输入");
                continue;
            }
            if(password.equals(currentUser.getPassword())){
                System.out.println("登陆成功");
                return;
            }else {
                chance--;
                if (chance > 0) {
                    System.out.println("密码错误,请重试,你还有 " + chance + " 次机会");
                } else {
                    System.out.println("密码错误次数过多，账号暂时锁定！");
                }
            }
        }

    }
    public static User findUser(ArrayList<User> users, String username){
        for (User u : users) {
            if (u.getId().equals(username)) {
                return u;
            }
        }
        return null; // 用户不存在
    }
    public static String generateCode() {
        Random random = new Random();
        ArrayList<Character> list = new ArrayList<>();

        // 生成4个随机字母（大写或小写）
        for (int i = 0; i < 4; i++) {
            // 随机决定是大写还是小写
            if (random.nextBoolean()) {
                // 大写 A-Z
                list.add((char) ('A' + random.nextInt(26)));
            } else {
                // 小写 a-z
                list.add((char) ('a' + random.nextInt(26)));
            }
        }

        // 生成一个随机数字（0-9）
        list.add((char) ('0' + random.nextInt(10)));

        // 打乱顺序
        Collections.shuffle(list);

        // 拼接成字符串
        StringBuilder sb = new StringBuilder();
        for (char c : list) {
            sb.append(c);
        }

        return sb.toString();
    }
}