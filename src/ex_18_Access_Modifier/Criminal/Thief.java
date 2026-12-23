package ex_18_Access_Modifier.Criminal;

import ex_18_Access_Modifier.Police.Inspector;

public class Thief {
    public static void main(String[] args) {
        Inspector t1= new Inspector(6);
        //   t1.canIshoot(); //'canIshoot()' has protected access in 'ex_18_Access_Modifier.Police.Inspector
        // System.out.println(t1.gun); // 'gun' has private access in 'ex_18_Access_Modifier.Police.Inspector'

    }
}
