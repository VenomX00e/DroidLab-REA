package p103Y;

import java.util.Arrays;
import java.util.Comparator;
import p156j3.AbstractC2348k;
import p186q0.AbstractC2739D;
import p186q0.C2736A;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: Y.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1478t implements Comparator {

    /* JADX INFO: renamed from: a */
    public static final C1478t f5156a = new C1478t();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C1475q c1475q = (C1475q) obj;
        C1475q c1475q2 = (C1475q) obj2;
        int i4 = 0;
        if (AbstractC1461c.m2585t(c1475q) && AbstractC1461c.m2585t(c1475q2)) {
            C2736A c2736aM5296t = AbstractC2739D.m5296t(c1475q);
            C2736A c2736aM5296t2 = AbstractC2739D.m5296t(c1475q2);
            if (!AbstractC3284h.m5894a(c2736aM5296t, c2736aM5296t2)) {
                Object[] objArrCopyOf = new C2736A[16];
                int i5 = 0;
                while (c2736aM5296t != null) {
                    int i6 = i5 + 1;
                    if (objArrCopyOf.length < i6) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i6, objArrCopyOf.length * 2));
                        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
                    }
                    if (i5 != 0) {
                        AbstractC2348k.m4533o0(objArrCopyOf, objArrCopyOf, 0 + 1, 0, i5);
                    }
                    objArrCopyOf[0] = c2736aM5296t;
                    i5++;
                    c2736aM5296t = c2736aM5296t.m5257q();
                }
                Object[] objArrCopyOf2 = new C2736A[16];
                int i7 = 0;
                while (c2736aM5296t2 != null) {
                    int i8 = i7 + 1;
                    if (objArrCopyOf2.length < i8) {
                        objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i8, objArrCopyOf2.length * 2));
                        AbstractC3284h.m5897d(objArrCopyOf2, "copyOf(this, newSize)");
                    }
                    if (i7 != 0) {
                        AbstractC2348k.m4533o0(objArrCopyOf2, objArrCopyOf2, 0 + 1, 0, i7);
                    }
                    objArrCopyOf2[0] = c2736aM5296t2;
                    i7++;
                    c2736aM5296t2 = c2736aM5296t2.m5257q();
                }
                int iMin = Math.min(i5 - 1, i7 - 1);
                if (iMin >= 0) {
                    while (AbstractC3284h.m5894a(objArrCopyOf[i4], objArrCopyOf2[i4])) {
                        if (i4 != iMin) {
                            i4++;
                        }
                    }
                    return AbstractC3284h.m5900g(((C2736A) objArrCopyOf[i4]).m5258r(), ((C2736A) objArrCopyOf2[i4]).m5258r());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            }
        } else {
            if (AbstractC1461c.m2585t(c1475q)) {
                return -1;
            }
            if (AbstractC1461c.m2585t(c1475q2)) {
                return 1;
            }
        }
        return 0;
    }
}
