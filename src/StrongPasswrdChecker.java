class StrongPasswordChecker {
    public int strongPasswordChecker(String password) {
        int n = password.length();
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        for (int i = 0; i < n; i++) {
            char c = password.charAt(i);
            if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
        }
        int missingTypes = (hasLower ? 0 : 1) + (hasUpper ? 0 : 1) + (hasDigit ? 0 : 1);
        if (n < 6) {
            return Math.max(6 - n, missingTypes);
        }
        int replace = 0;
        int oneMod = 0;
        int twoMod = 0;
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && password.charAt(j) == password.charAt(i)) {
                j++;
            }
            int len = j - i;
            if (len >= 3) {
                replace += len / 3;
                if (len % 3 == 0) oneMod++;
                else if (len % 3 == 1) twoMod++;
            }
            i = j;
        }
        if (n <= 20) {
            return Math.max(replace, missingTypes);
        }
        int deletes = n - 20;
        int remDeletes = deletes;
        int useFromOneMod = Math.min(remDeletes, oneMod);
        replace -= useFromOneMod;
        remDeletes -= useFromOneMod;
        int useFromTwoMod = Math.min(remDeletes / 2, twoMod);
        replace -= useFromTwoMod;
        remDeletes -= useFromTwoMod * 2;
        replace -= remDeletes / 3;
        replace = Math.max(0, replace);
        return deletes + Math.max(replace, missingTypes);
    }
}