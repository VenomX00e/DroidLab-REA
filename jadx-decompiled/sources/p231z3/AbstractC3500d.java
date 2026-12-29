package p231z3;

import p004A3.C0024a;
import p198s3.AbstractC3066a;

/* JADX INFO: renamed from: z3.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3500d {

    /* JADX INFO: renamed from: i */
    public static final AbstractC3497a f11821i;

    static {
        Integer num = AbstractC3066a.f10515a;
        f11821i = (num == null || num.intValue() >= 34) ? new C0024a() : new C3498b();
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo6121a(int i4);

    /* JADX INFO: renamed from: b */
    public boolean mo6122b() {
        return mo6121a(1) != 0;
    }

    /* JADX INFO: renamed from: c */
    public float mo6123c() {
        return mo6121a(24) / 1.6777216E7f;
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo6124d();

    /* JADX INFO: renamed from: e */
    public int mo6125e(int i4) {
        return mo37f(0, i4);
    }

    /* JADX INFO: renamed from: f */
    public int mo37f(int i4, int i5) {
        int iMo6124d;
        int i6;
        int iMo6121a;
        if (i5 <= i4) {
            throw new IllegalArgumentException(("Random range is empty: [" + Integer.valueOf(i4) + ", " + Integer.valueOf(i5) + ").").toString());
        }
        int i7 = i5 - i4;
        if (i7 > 0 || i7 == Integer.MIN_VALUE) {
            if (((-i7) & i7) == i7) {
                iMo6121a = mo6121a(31 - Integer.numberOfLeadingZeros(i7));
            } else {
                do {
                    iMo6124d = mo6124d() >>> 1;
                    i6 = iMo6124d % i7;
                } while ((i7 - 1) + (iMo6124d - i6) < 0);
                iMo6121a = i6;
            }
            return i4 + iMo6121a;
        }
        while (true) {
            int iMo6124d2 = mo6124d();
            if (i4 <= iMo6124d2 && iMo6124d2 < i5) {
                return iMo6124d2;
            }
        }
    }
}
