import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class Test{
    public static void main(String[] args) {


        // 把原先的 passwordEncoder 划掉，直接自己 new 一个（注意导包）
        PasswordEncoder testEncoder = new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();

        // 1. 让纯正的 BCrypt 立即生成一个新密文
        String freshHash = testEncoder.encode("123456");
        System.out.println("===== 手动生成的新密文：" + freshHash + " =====");

        // 2. 让它立刻验证这个新密文
        boolean freshMatch = testEncoder.matches("123456", freshHash);
        System.out.println("===== 手动对比结果：" + freshMatch + " =====");
    }

}


