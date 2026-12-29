package androidx.datastore.preferences.protobuf;

import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1718n0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC3457a f6020a;

    static {
        f6020a = (AbstractC1712k0.f6006e && AbstractC1712k0.f6005d && !AbstractC1695c.m3419a()) ? new C1714l0(1) : new C1714l0(0);
    }

    /* JADX INFO: renamed from: a */
    public static int m3544a(String str) {
        int length = str.length();
        int i4 = 0;
        int i5 = 0;
        while (i5 < length && str.charAt(i5) < 128) {
            i5++;
        }
        int i6 = length;
        while (i5 < length) {
            char cCharAt = str.charAt(i5);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                while (i5 < length2) {
                    char cCharAt2 = str.charAt(i5);
                    if (cCharAt2 < 2048) {
                        i4 += (127 - cCharAt2) >>> 31;
                    } else {
                        i4 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i5) < 65536) {
                                throw new C1716m0(i5, length2);
                            }
                            i5++;
                        }
                    }
                    i5++;
                }
                i6 += i4;
                break;
            }
            i6 += (127 - cCharAt) >>> 31;
            i5++;
        }
        if (i6 >= length) {
            return i6;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i6) + 4294967296L));
    }
}
