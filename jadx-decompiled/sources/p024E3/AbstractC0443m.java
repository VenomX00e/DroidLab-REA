package p024E3;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: E3.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0443m extends AbstractC0442l {
    /* JADX WARN: Code duplicated, block: B:106:0x0121  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX INFO: renamed from: W */
    public static final boolean m1029W(String str) {
        char c2;
        boolean z4;
        boolean z5;
        int i4;
        boolean z6;
        String str2;
        boolean z7;
        boolean z8 = true;
        int length = str.length() - 1;
        int i5 = 0;
        while (true) {
            c2 = ' ';
            if (i5 > length || str.charAt(i5) > ' ') {
                break;
            }
            i5++;
        }
        if (i5 > length) {
            return false;
        }
        while (length > i5 && str.charAt(length) <= ' ') {
            length--;
        }
        if (str.charAt(i5) == '+' || str.charAt(i5) == '-') {
            i5++;
        }
        if (i5 > length) {
            return false;
        }
        if (str.charAt(i5) != '0') {
            z4 = true;
            z5 = false;
        } else {
            int i6 = i5 + 1;
            if (i6 > length) {
                return true;
            }
            if ((str.charAt(i6) | ' ') == 120) {
                int i7 = i5 + 2;
                int i8 = i7;
                while (true) {
                    if (i8 > length) {
                        z4 = z8;
                        break;
                    }
                    char cCharAt = str.charAt(i8);
                    z4 = z8;
                    if (((cCharAt - '0') & 65535) >= 10 && (((cCharAt | ' ') - 97) & 65535) >= 6) {
                        break;
                    }
                    i8++;
                    z8 = z4;
                }
                boolean z9 = i7 != i8 ? z4 : false;
                if (i8 <= length) {
                    if (str.charAt(i8) == '.') {
                        int i9 = i8 + 1;
                        int i10 = i9;
                        while (i10 <= length) {
                            char cCharAt2 = str.charAt(i10);
                            char c4 = c2;
                            if (((cCharAt2 - '0') & 65535) >= 10 && (((cCharAt2 | ' ') - 97) & 65535) >= 6) {
                                break;
                            }
                            i10++;
                            c2 = c4;
                        }
                        z7 = i9 != i10 ? z4 : false;
                        i8 = i10;
                    } else {
                        z7 = false;
                    }
                    if (z9 || z7) {
                        i5 = i8;
                    }
                    if (i5 != -1 || i5 > length) {
                        return false;
                    }
                    z5 = z4;
                }
                i5 = -1;
                if (i5 != -1) {
                }
                return false;
            }
            z4 = true;
            z5 = false;
        }
        if (!z5) {
            int i11 = i5;
            while (i11 <= length && ((str.charAt(i11) - '0') & 65535) < 10) {
                i11++;
            }
            boolean z10 = i5 != i11 ? z4 : false;
            if (i11 > length) {
                i5 = i11;
            } else {
                if (str.charAt(i11) == '.') {
                    int i12 = i11 + 1;
                    i4 = i12;
                    while (i4 <= length && ((str.charAt(i4) - '0') & 65535) < 10) {
                        i4++;
                    }
                    if (i12 != i4) {
                        z6 = z4;
                    }
                    if (!z10 || z6) {
                        i5 = i4;
                    } else {
                        if (length == i4 + 2) {
                            str2 = "NaN";
                        } else {
                            str2 = length == i4 + 7 ? "Infinity" : null;
                        }
                        i5 = (str2 != null && AbstractC0437g.m1014m0(str, str2, i4, false) == i4) ? length + 1 : -1;
                    }
                } else {
                    i4 = i11;
                }
                z6 = false;
                if (z10) {
                    i5 = i4;
                } else {
                    i5 = i4;
                }
            }
            if (i5 == -1) {
                return false;
            }
            if (i5 > length) {
                return z4;
            }
        }
        int i13 = i5 + 1;
        int iCharAt = str.charAt(i5) | ' ';
        if (iCharAt != (z5 ? 112 : 101)) {
            if (z5 || (!(iCharAt == 102 || iCharAt == 100) || i13 <= length)) {
                return false;
            }
            return z4;
        }
        if (i13 > length) {
            return false;
        }
        if ((str.charAt(i13) == '+' || str.charAt(i13) == '-') && (i13 = i5 + 2) > length) {
            return false;
        }
        while (i13 <= length && ((str.charAt(i13) - '0') & 65535) < 10) {
            i13++;
        }
        if (i13 > length) {
            return z4;
        }
        if (i13 != length) {
            return false;
        }
        int iCharAt2 = str.charAt(i13) | ' ';
        if (iCharAt2 == 102 || iCharAt2 == 100) {
            return z4;
        }
        return false;
    }

    /* JADX INFO: renamed from: X */
    public static Float m1030X(String str) {
        AbstractC3284h.m5898e(str, "<this>");
        try {
            if (m1029W(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }
}
