import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<User> users = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("欢迎来到学生管理系统！");

        while (true) {
            System.out.println("\n请选择操作：");
            System.out.println("1. 登录");
            System.out.println("2. 注册");
            System.out.println("3. 忘记密码");
            System.out.println("0. 退出系统");
            System.out.print("请输入您的选择：");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    login(users);
                    break;
                case 2:
                    regist(users);
                    break;
                case 0:
                    System.out.println("系统已退出，感谢使用！");
                    return;
                default:
                    System.out.println("输入无效，请重新选择！");
            }
        }
    }

    private static void regist(ArrayList<User> users) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入用户名:");
        String id = scanner.next();
        if(findUser(users,id) == null){
            if(isValidID(id)){
                System.out.println("输入密码:");
                String password = scanner.next();
                System.out.println("输入身份证号:");
                String IDCard = scanner.next();
                if(isValidIDCard(IDCard)){
                    System.out.println("输入手机号:");
                    String phone = scanner.next();
                    if(isValidPhone(phone)){
                        User newUser = new User(id, password, IDCard, phone);
                        users.add(newUser);
                        System.out.println("注册成功!");
                        return;
                    }
                }
            }
        }
        System.out.println("注册失败!");
        return;
    }
    private static boolean isValidPhone(String phone) {
        // 正则说明：
        // ^[1-9]    —— 首位不能为0
        // \\d{10}$  —— 后面必须是10位数字，总长度为11
        String regex = "^[1-9]\\d{10}$";
        return phone.matches(regex);
    }

    private static boolean isValidIDCard(String id) {
        // 正则解释：
        // ^           匹配开始
        // [1-9]       第一位不能为0
        // \\d{16}     接着16位数字
        // [0-9Xx]$    最后一位是数字或X/x
        String regex = "^[1-9]\\d{16}[0-9Xx]$";
        return id.matches(regex);
    }


    private static boolean isValidID(String id) {
        if(id.length()<16&&id.length()>2){
            int number=0;
            int letter=0;
            int other=0;
            for(int i=0;i<id.length();i++){
                char c = id.charAt(i);
                if(Character.isDigit(c)){number++;}
                else if(Character.isLetter(c)){letter++;}else{other++;}
            }
            if(other==0&&letter>0){return true;}else{return false;}
        }
        return false;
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
