class Solution {
    public List<String> readBinaryWatch(int turnedOn) 
    {
        List<String> result = new ArrayList<>(); 
        backtrack(0, turnedOn, 0, 0, result); 
        return result;
    }
    void backtrack(int idx, int remaining, int hour, int minute, List<String> times) {

        if (hour > 11 || minute > 59) {
            return;
        }

        if (remaining == 0) {
            times.add(hour + ":" + String.format("%02d", minute));
            return;
        }

        if (idx == 10) {
            return;
        }

        // First 4 LEDs represent hours
        if (idx < 4) {
            backtrack(
                idx + 1,
                remaining - 1,
                hour + (1 << idx),
                minute,
                times
            );
        }

        // Last 6 LEDs represent minutes
        else {
            backtrack(
                idx + 1,
                remaining - 1,
                hour,
                minute + (1 << (idx - 4)),
                times
            );
        }

        // Do not turn on the current LED
        backtrack(
            idx + 1,
            remaining,
            hour,
            minute,
            times
        );
    }
}