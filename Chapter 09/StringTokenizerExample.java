import java.util.StringTokenizer;
class StringTokenizerExample {
 public static void main(String[] args) {
  String text = "Java is an object oriented programming language";
  // Creating StringTokenizer object
  StringTokenizer st = new StringTokenizer(text);
  // Extracting tokens
  while (st.hasMoreTokens()) {
  System.out.println(st.nextToken());
        }
    }
}