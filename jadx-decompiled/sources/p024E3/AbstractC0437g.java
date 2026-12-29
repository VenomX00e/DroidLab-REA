package p024E3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p005B.AbstractC0025a;
import p009B3.C0042b;
import p009B3.C0044d;
import p018D2.C0200K2;
import p019D3.C0390k;
import p106Y2.AbstractC1489d;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2351n;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: E3.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0437g extends AbstractC0444n {
    /* JADX INFO: renamed from: A0 */
    public static String m1004A0(String str, String str2) {
        AbstractC3284h.m5898e(str, "<this>");
        AbstractC3284h.m5898e(str2, "delimiter");
        AbstractC3284h.m5898e(str, "missingDelimiterValue");
        int iM1017p0 = m1017p0(str, str2, 0, false, 6);
        if (iM1017p0 == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iM1017p0, str.length());
        AbstractC3284h.m5897d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: B0 */
    public static String m1005B0(String str, char c2, String str2) {
        int iLastIndexOf = str.lastIndexOf(c2, m1013l0(str));
        if (iLastIndexOf == -1) {
            return str2;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        AbstractC3284h.m5897d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: C0 */
    public static String m1006C0(String str, String str2) {
        AbstractC3284h.m5898e(str, "<this>");
        AbstractC3284h.m5898e(str, "missingDelimiterValue");
        int iM1017p0 = m1017p0(str, str2, 0, false, 6);
        if (iM1017p0 == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iM1017p0);
        AbstractC3284h.m5897d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: D0 */
    public static String m1007D0(int i4, String str) {
        AbstractC3284h.m5898e(str, "<this>");
        if (i4 < 0) {
            throw new IllegalArgumentException(AbstractC0025a.m46h(i4, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i4 > length) {
            i4 = length;
        }
        String strSubstring = str.substring(0, i4);
        AbstractC3284h.m5897d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: E0 */
    public static CharSequence m1008E0(CharSequence charSequence) {
        AbstractC3284h.m5898e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i4 = 0;
        boolean z4 = false;
        while (i4 <= length) {
            boolean zM6012G = AbstractC3457a.m6012G(charSequence.charAt(!z4 ? i4 : length));
            if (z4) {
                if (!zM6012G) {
                    break;
                }
                length--;
            } else if (zM6012G) {
                i4++;
            } else {
                z4 = true;
            }
        }
        return charSequence.subSequence(i4, length + 1);
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m1009h0(CharSequence charSequence, CharSequence charSequence2, boolean z4) {
        AbstractC3284h.m5898e(charSequence, "<this>");
        AbstractC3284h.m5898e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (m1017p0(charSequence, (String) charSequence2, 0, z4, 2) >= 0) {
                return true;
            }
        } else if (m1015n0(charSequence, charSequence2, 0, charSequence.length(), z4, false) >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public static char m1011j0(String str) {
        AbstractC3284h.m5898e(str, "<this>");
        if (str.length() != 0) {
            return str.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: k0 */
    public static Character m1012k0(CharSequence charSequence) {
        AbstractC3284h.m5898e(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    /* JADX INFO: renamed from: l0 */
    public static final int m1013l0(CharSequence charSequence) {
        AbstractC3284h.m5898e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: m0 */
    public static final int m1014m0(CharSequence charSequence, String str, int i4, boolean z4) {
        AbstractC3284h.m5898e(charSequence, "<this>");
        AbstractC3284h.m5898e(str, "string");
        return (z4 || !(charSequence instanceof String)) ? m1015n0(charSequence, str, i4, charSequence.length(), z4, false) : ((String) charSequence).indexOf(str, i4);
    }

    /* JADX INFO: renamed from: n0 */
    public static final int m1015n0(CharSequence charSequence, CharSequence charSequence2, int i4, int i5, boolean z4, boolean z5) {
        C0042b c0042b;
        if (z5) {
            int iM1013l0 = m1013l0(charSequence);
            if (i4 > iM1013l0) {
                i4 = iM1013l0;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            c0042b = new C0042b(i4, i5, -1);
        } else {
            if (i4 < 0) {
                i4 = 0;
            }
            int length = charSequence.length();
            if (i5 > length) {
                i5 = length;
            }
            c0042b = new C0044d(i4, i5, 1);
        }
        boolean z6 = charSequence instanceof String;
        int i6 = c0042b.f109k;
        int i7 = c0042b.f108j;
        int i8 = c0042b.f107i;
        if (!z6 || !(charSequence2 instanceof String)) {
            boolean z7 = z4;
            if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z8 = z7;
                    z7 = z8;
                    if (m1020s0(charSequence4, 0, charSequence3, i8, charSequence2.length(), z8)) {
                        return i8;
                    }
                    if (i8 != i7) {
                        i8 += i6;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    }
                }
            }
        } else if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
            int i9 = i8;
            while (true) {
                String str = (String) charSequence2;
                boolean z9 = z4;
                if (AbstractC0444n.m1032Z(0, i9, str.length(), str, (String) charSequence, z9)) {
                    return i9;
                }
                if (i9 != i7) {
                    i9 += i6;
                    z4 = z9;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: o0 */
    public static int m1016o0(CharSequence charSequence, char c2, int i4, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        AbstractC3284h.m5898e(charSequence, "<this>");
        return !(charSequence instanceof String) ? m1018q0(charSequence, new char[]{c2}, i4, false) : ((String) charSequence).indexOf(c2, i4);
    }

    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ int m1017p0(CharSequence charSequence, String str, int i4, boolean z4, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return m1014m0(charSequence, str, i4, z4);
    }

    /* JADX INFO: renamed from: q0 */
    public static final int m1018q0(CharSequence charSequence, char[] cArr, int i4, boolean z4) {
        AbstractC3284h.m5898e(charSequence, "<this>");
        if (!z4 && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i4);
        }
        if (i4 < 0) {
            i4 = 0;
        }
        int iM1013l0 = m1013l0(charSequence);
        if (i4 > iM1013l0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i4);
            for (char c2 : cArr) {
                if (AbstractC3457a.m6006A(c2, cCharAt, z4)) {
                    return i4;
                }
            }
            if (i4 == iM1013l0) {
                return -1;
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m1019r0(CharSequence charSequence) {
        AbstractC3284h.m5898e(charSequence, "<this>");
        for (int i4 = 0; i4 < charSequence.length(); i4++) {
            if (!AbstractC3457a.m6012G(charSequence.charAt(i4))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s0 */
    public static final boolean m1020s0(CharSequence charSequence, int i4, CharSequence charSequence2, int i5, int i6, boolean z4) {
        AbstractC3284h.m5898e(charSequence, "<this>");
        AbstractC3284h.m5898e(charSequence2, "other");
        if (i5 < 0 || i4 < 0 || i4 > charSequence.length() - i6 || i5 > charSequence2.length() - i6) {
            return false;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            if (!AbstractC3457a.m6006A(charSequence.charAt(i4 + i7), charSequence2.charAt(i5 + i7), z4)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t0 */
    public static String m1021t0(String str, String str2) {
        AbstractC3284h.m5898e(str, "<this>");
        if (!AbstractC0444n.m1036d0(str, str2, false)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        AbstractC3284h.m5897d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: u0 */
    public static String m1022u0(String str) {
        AbstractC3284h.m5898e(str, "<this>");
        if (!str.endsWith(".debug")) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - 6);
        AbstractC3284h.m5897d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: v0 */
    public static String m1023v0(String str, String str2) {
        AbstractC3284h.m5898e(str, "<this>");
        if (str.length() < str2.length() + str2.length() || !AbstractC0444n.m1036d0(str, str2, false) || !str.endsWith(str2)) {
            return str;
        }
        String strSubstring = str.substring(str2.length(), str.length() - str2.length());
        AbstractC3284h.m5897d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: w0 */
    public static final void m1024w0(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(AbstractC1489d.m2665o(i4, "Limit must be non-negative, but was ").toString());
        }
    }

    /* JADX INFO: renamed from: x0 */
    public static final List m1025x0(CharSequence charSequence, String str, int i4) {
        m1024w0(i4);
        int iM1014m0 = m1014m0(charSequence, str, 0, false);
        if (iM1014m0 == -1 || i4 == 1) {
            return AbstractC2350m.m4591t(charSequence.toString());
        }
        boolean z4 = i4 > 0;
        int i5 = 10;
        if (z4 && i4 <= 10) {
            i5 = i4;
        }
        ArrayList arrayList = new ArrayList(i5);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iM1014m0).toString());
            length = str.length() + iM1014m0;
            if (z4 && arrayList.size() == i4 - 1) {
                break;
            }
            iM1014m0 = m1014m0(charSequence, str, length, false);
        } while (iM1014m0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: y0 */
    public static List m1026y0(CharSequence charSequence, String[] strArr, int i4) {
        int i5 = (i4 & 4) != 0 ? 0 : 2;
        AbstractC3284h.m5898e(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return m1025x0(charSequence, str, i5);
            }
        }
        m1024w0(i5);
        C0390k c0390k = new C0390k(new C0433c(charSequence, i5, new C0200K2(1, AbstractC2348k.m4531m0(strArr))));
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(c0390k));
        Iterator it = c0390k.iterator();
        while (true) {
            C0432b c0432b = (C0432b) it;
            if (!c0432b.hasNext()) {
                return arrayList;
            }
            C0044d c0044d = (C0044d) c0432b.next();
            AbstractC3284h.m5898e(c0044d, "range");
            arrayList.add(charSequence.subSequence(c0044d.f107i, c0044d.f108j + 1).toString());
        }
    }

    /* JADX INFO: renamed from: z0 */
    public static List m1027z0(String str, char[] cArr, int i4) {
        int i5 = (i4 & 4) != 0 ? 0 : 3;
        AbstractC3284h.m5898e(str, "<this>");
        if (cArr.length == 1) {
            return m1025x0(str, String.valueOf(cArr[0]), i5);
        }
        m1024w0(i5);
        C0390k c0390k = new C0390k(new C0433c(str, i5, new C0200K2(2, cArr)));
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(c0390k));
        Iterator it = c0390k.iterator();
        while (true) {
            C0432b c0432b = (C0432b) it;
            if (!c0432b.hasNext()) {
                return arrayList;
            }
            C0044d c0044d = (C0044d) c0432b.next();
            AbstractC3284h.m5898e(c0044d, "range");
            arrayList.add(str.subSequence(c0044d.f107i, c0044d.f108j + 1).toString());
        }
    }
}
