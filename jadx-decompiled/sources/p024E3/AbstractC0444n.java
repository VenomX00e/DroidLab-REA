package p024E3;

import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: E3.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0444n extends AbstractC0443m {
    /* JADX INFO: renamed from: Y */
    public static boolean m1031Y(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: Z */
    public static final boolean m1032Z(int i4, int i5, int i6, String str, String str2, boolean z4) {
        AbstractC3284h.m5898e(str, "<this>");
        AbstractC3284h.m5898e(str2, "other");
        return !z4 ? str.regionMatches(i4, str2, i5, i6) : str.regionMatches(z4, i4, str2, i5, i6);
    }

    /* JADX INFO: renamed from: a0 */
    public static String m1033a0(int i4, String str) {
        if (i4 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i4 + '.').toString());
        }
        if (i4 == 0) {
            return "";
        }
        int i5 = 1;
        if (i4 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i4];
            for (int i6 = 0; i6 < i4; i6++) {
                cArr[i6] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(str.length() * i4);
        if (1 <= i4) {
            while (true) {
                sb.append((CharSequence) str);
                if (i5 == i4) {
                    break;
                }
                i5++;
            }
        }
        String string = sb.toString();
        AbstractC3284h.m5895b(string);
        return string;
    }

    /* JADX INFO: renamed from: b0 */
    public static String m1034b0(String str, char c2, char c4) {
        AbstractC3284h.m5898e(str, "<this>");
        String strReplace = str.replace(c2, c4);
        AbstractC3284h.m5897d(strReplace, "replace(...)");
        return strReplace;
    }

    /* JADX INFO: renamed from: c0 */
    public static String m1035c0(String str, String str2, String str3) {
        AbstractC3284h.m5898e(str, "<this>");
        AbstractC3284h.m5898e(str2, "oldValue");
        AbstractC3284h.m5898e(str3, "newValue");
        int iM1014m0 = AbstractC0437g.m1014m0(str, str2, 0, false);
        if (iM1014m0 < 0) {
            return str;
        }
        int length = str2.length();
        int i4 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i5 = 0;
        do {
            sb.append((CharSequence) str, i5, iM1014m0);
            sb.append(str3);
            i5 = iM1014m0 + length;
            if (iM1014m0 >= str.length()) {
                break;
            }
            iM1014m0 = AbstractC0437g.m1014m0(str, str2, iM1014m0 + i4, false);
        } while (iM1014m0 > 0);
        sb.append((CharSequence) str, i5, str.length());
        String string = sb.toString();
        AbstractC3284h.m5897d(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m1036d0(String str, String str2, boolean z4) {
        AbstractC3284h.m5898e(str, "<this>");
        return !z4 ? str.startsWith(str2) : m1032Z(0, 0, str2.length(), str, str2, z4);
    }

    /* JADX INFO: renamed from: f0 */
    public static Integer m1038f0(String str) {
        boolean z4;
        int i4;
        int i5;
        AbstractC3284h.m5898e(str, "<this>");
        AbstractC3457a.m6056m(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i6 = 0;
        char cCharAt = str.charAt(0);
        int i7 = -2147483647;
        if (AbstractC3284h.m5900g(cCharAt, 48) < 0) {
            i4 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z4 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i7 = Integer.MIN_VALUE;
                z4 = true;
            }
        } else {
            z4 = false;
            i4 = 0;
        }
        int i8 = -59652323;
        while (i4 < length) {
            int iDigit = Character.digit((int) str.charAt(i4), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i6 < i8 && (i8 != -59652323 || i6 < (i8 = i7 / 10))) || (i5 = i6 * 10) < i7 + iDigit) {
                return null;
            }
            i6 = i5 - iDigit;
            i4++;
        }
        return z4 ? Integer.valueOf(i6) : Integer.valueOf(-i6);
    }

    /* JADX INFO: renamed from: g0 */
    public static Long m1039g0(String str) {
        boolean z4;
        AbstractC3457a.m6056m(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char cCharAt = str.charAt(0);
        long j4 = -9223372036854775807L;
        if (AbstractC3284h.m5900g(cCharAt, 48) < 0) {
            z4 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z4 = false;
                i4 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j4 = Long.MIN_VALUE;
                i4 = 1;
            }
        } else {
            z4 = false;
        }
        long j5 = 0;
        long j6 = -256204778801521550L;
        while (i4 < length) {
            int iDigit = Character.digit((int) str.charAt(i4), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j5 < j6) {
                if (j6 != -256204778801521550L) {
                    return null;
                }
                j6 = j4 / ((long) 10);
                if (j5 < j6) {
                    return null;
                }
            }
            long j7 = j5 * ((long) 10);
            long j8 = iDigit;
            if (j7 < j4 + j8) {
                return null;
            }
            j5 = j7 - j8;
            i4++;
        }
        return z4 ? Long.valueOf(j5) : Long.valueOf(-j5);
    }
}
