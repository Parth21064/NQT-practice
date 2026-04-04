public class Q12 {
    public static void main(String[] args) {
        char []alpha=new char[26];

        alpha=new char[]{'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};

        String str="abcdefhgi lkjmon pqsrtuvwxysdfdgfjhnbvcgfh";

        int count=0;

        for(int i=0;i<str.length();i++){
            for(int j=0;j<26;j++){
                if (str.charAt(i)==alpha[j]) {
                    alpha[j]='#';
                    count++;
                }
                if (count==26) {
                    break;
                }
            }
        }

        if (count==26) {
            System.out.println("True");
        }
        else
            System.out.println("False");
    }
}
