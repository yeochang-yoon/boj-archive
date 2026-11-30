
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String infix = br.readLine();

        Deque<Character> stack = new ArrayDeque<>();

        // 괄호가 열리면 해당 괄호가 닫힐때 까지 그 괄호에 해당하는 친구 보류?
        StringBuilder postfix = new StringBuilder();

        int count = 0;
        for (int i = 0; i < infix.length(); i++) {

            char c = infix.charAt(i);

            // 알파벳이면 그냥 출력
            if (c >= 65 && c <= 90) {
                postfix.append(c);
            }
            // 여는 괄호면 연산자 순위는 해당 괄호 내부에서 판단 함.
            else if (c == '(') {
                stack.push(c);
            }
            // 닫는 괄호면 해당 괄호 내부에 있는 모든 연산자 출력
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '('){
                    postfix.append(stack.pop());
                }
                stack.pop();
            }
            // 더하기 빼기 -> 곱하기 나누기는 바로 출력, 같은 더하기 빼기면 하나 출력하고 자기 자신 다시 push
            else if (c == '+' || c == '-') {
                while (!stack.isEmpty()) {
                    if (stack.peek() == '(') {
                        break;
                    } else if (stack.peek() == '+' || stack.peek() == '-') {
                        postfix.append(stack.pop());
                        break;
                    }
                    postfix.append(stack.pop());
                }
                stack.push(c);
            }
            // 곱하기 나누기 -> 내 앞 곱하기 나누기만 출력하고 그냥 괄호면 패스
            else if (c == '*' || c == '/') {
                if (!stack.isEmpty() && (stack.peek() == '*' || stack.peek() == '/')) {
                    postfix.append(stack.pop());
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            postfix.append(stack.pop());
        }

        System.out.println(postfix);
    }
}
