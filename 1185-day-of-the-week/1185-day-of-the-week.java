class Solution {
    public String dayOfTheWeek(int day, int month, int year) {
        String[] days = {
            "Sunday", "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday"
        };
        int[] monthDays = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int totalDays = 0;
        for (int y = 1971; y < year; y++) {
            if (isLeapYear(y)) {
                totalDays = totalDays + 366;
            } else {
                totalDays = totalDays + 365;
            }
        }
        for (int m = 1; m < month; m++) {
            totalDays = totalDays + monthDays[m - 1];
            if (m == 2 && isLeapYear(year)) {
                totalDays = totalDays + 1;
            }
        }
        totalDays = totalDays + (day - 1);
        return days[(5 + totalDays) % 7];
    }

    private boolean isLeapYear(int y) {
        if (y % 400 == 0) {
            return true;
        }
        if (y % 100 == 0) {
            return false;
        }
        return y % 4 == 0;
    }
}