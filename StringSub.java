class Main {
    public static void main(String[] args) {

        String str = "abcabcdd";

        int maxLength = 0;
        for (int i = 0; i < str.length(); i++) {
            String sub = "";
            for (int j = i; j < str.length(); j++) {
                char ch = str.charAt(j);
                if (sub.indexOf(ch) != -1) {
                    break;
                }
                sub = sub + ch;
                int length = sub.length();
                if (length > maxLength) {
                    maxLength = length;
                }
            }
        }

        System.out.println(maxLength);
    }
}