package p018D2;

import android.view.KeyCharacterMap;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.F2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0180F2 {

    /* JADX INFO: renamed from: a */
    public int f519a = 0;

    /* JADX INFO: renamed from: a */
    public Character m458a(int i4) {
        char c2 = (char) i4;
        if ((Integer.MIN_VALUE & i4) != 0) {
            int i5 = i4 & Integer.MAX_VALUE;
            int i6 = this.f519a;
            if (i6 != 0) {
                this.f519a = KeyCharacterMap.getDeadChar(i6, i5);
            } else {
                this.f519a = i5;
            }
        } else {
            int i7 = this.f519a;
            if (i7 != 0) {
                int deadChar = KeyCharacterMap.getDeadChar(i7, i4);
                if (deadChar > 0) {
                    c2 = (char) deadChar;
                }
                this.f519a = 0;
            }
        }
        return Character.valueOf(c2);
    }

    /* JADX INFO: renamed from: b */
    public double m459b(String str) throws Exception {
        double dM461d = m461d(str);
        while (true) {
            if (this.f519a < str.length() && str.charAt(this.f519a) == '+') {
                this.f519a++;
                dM461d += m461d(str);
            } else {
                if (this.f519a >= str.length() || str.charAt(this.f519a) != '-') {
                    break;
                }
                this.f519a++;
                dM461d -= m461d(str);
            }
        }
        return dM461d;
    }

    /* JADX INFO: renamed from: c */
    public double m460c(String str) throws Exception {
        if (this.f519a < str.length() && str.charAt(this.f519a) == '(') {
            this.f519a++;
            double dM459b = m459b(str);
            if (this.f519a < str.length() && str.charAt(this.f519a) == ')') {
                this.f519a++;
            }
            return dM459b;
        }
        int i4 = this.f519a;
        if (i4 < str.length() && str.charAt(this.f519a) == '-') {
            this.f519a++;
        }
        while (this.f519a < str.length() && (Character.isDigit(str.charAt(this.f519a)) || str.charAt(this.f519a) == '.')) {
            this.f519a++;
        }
        int i5 = this.f519a;
        if (i4 == i5) {
            throw new Exception("Unexpected char");
        }
        String strSubstring = str.substring(i4, i5);
        AbstractC3284h.m5897d(strSubstring, "substring(...)");
        return Double.parseDouble(strSubstring);
    }

    /* JADX INFO: renamed from: d */
    public double m461d(String str) throws Exception {
        double dM460c = m460c(str);
        while (true) {
            if (this.f519a < str.length() && str.charAt(this.f519a) == '*') {
                this.f519a++;
                dM460c *= m460c(str);
            } else if (this.f519a < str.length() && str.charAt(this.f519a) == '/') {
                this.f519a++;
                dM460c /= m460c(str);
            } else {
                if (this.f519a >= str.length() || str.charAt(this.f519a) != '%') {
                    break;
                }
                this.f519a++;
                dM460c %= m460c(str);
            }
        }
        return dM460c;
    }
}
