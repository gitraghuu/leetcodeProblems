
class Solution {
public:
    string removeKdigits(string num, int k) {

        deque<char> dq;

        for (char ch : num) {

            while (k > 0 && !dq.empty() && dq.back() > ch) {
                dq.pop_back();
                k--;
            }

            dq.push_back(ch);
        }

        // Remove remaining digits from the end
        while (k > 0 && !dq.empty()) {
            dq.pop_back();
            k--;
        }

        string ans;
        bool leadingZero = true;

        // Remove leading zeros
        for (char ch : dq) {

            if (leadingZero && ch == '0') {
                continue;
            }

            leadingZero = false;
            ans += ch;
        }

        return ans.empty() ? "0" : ans;
    }
};
