package p176o;

import java.util.ConcurrentModificationException;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2605n {

    /* JADX INFO: renamed from: a */
    public static final Object f8919a = new Object();

    /* JADX INFO: renamed from: b */
    public static final Object[] f8920b = new Object[0];

    /* JADX INFO: renamed from: c */
    public static final Object f8921c = new Object();

    /* JADX INFO: renamed from: a */
    public static final void m5025a(C2597f c2597f, int i4) {
        c2597f.f8906i = new int[i4];
        c2597f.f8907j = new Object[i4];
    }

    /* JADX INFO: renamed from: b */
    public static final int m5026b(C2597f c2597f, Object obj, int i4) {
        int i5 = c2597f.f8908k;
        if (i5 == 0) {
            return -1;
        }
        try {
            int iM5132a = AbstractC2673a.m5132a(i5, i4, c2597f.f8906i);
            if (iM5132a < 0 || AbstractC3284h.m5894a(obj, c2597f.f8907j[iM5132a])) {
                return iM5132a;
            }
            int i6 = iM5132a + 1;
            while (i6 < i5 && c2597f.f8906i[i6] == i4) {
                if (AbstractC3284h.m5894a(obj, c2597f.f8907j[i6])) {
                    return i6;
                }
                i6++;
            }
            for (int i7 = iM5132a - 1; i7 >= 0 && c2597f.f8906i[i7] == i4; i7--) {
                if (AbstractC3284h.m5894a(obj, c2597f.f8907j[i7])) {
                    return i7;
                }
            }
            return ~i6;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
