package androidx.datastore.preferences.protobuf;

import p039I.C0792D;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1702f0 {
    /* JADX INFO: renamed from: a */
    public static C1700e0 m3428a(Object obj) {
        AbstractC1732v abstractC1732v = (AbstractC1732v) obj;
        C1700e0 c1700e0 = abstractC1732v.unknownFields;
        if (c1700e0 != C1700e0.f5971f) {
            return c1700e0;
        }
        C1700e0 c1700e1 = new C1700e0(0, new int[8], new Object[8], true);
        abstractC1732v.unknownFields = c1700e1;
        return c1700e1;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3429b(int i4, C0792D c0792d, Object obj) throws C1736z {
        AbstractC1709j abstractC1709j = (AbstractC1709j) c0792d.f3178d;
        int i5 = c0792d.f3175a;
        int i6 = i5 >>> 3;
        int i7 = i5 & 7;
        if (i7 == 0) {
            c0792d.m1599y(0);
            ((C1700e0) obj).m3422c(i6 << 3, Long.valueOf(abstractC1709j.mo3452n()));
            return true;
        }
        if (i7 == 1) {
            c0792d.m1599y(1);
            ((C1700e0) obj).m3422c((i6 << 3) | 1, Long.valueOf(abstractC1709j.mo3449k()));
            return true;
        }
        if (i7 == 2) {
            ((C1700e0) obj).m3422c((i6 << 3) | 2, c0792d.m1581g());
            return true;
        }
        if (i7 != 3) {
            if (i7 == 4) {
                return false;
            }
            if (i7 != 5) {
                throw C1736z.m3562b();
            }
            c0792d.m1599y(5);
            ((C1700e0) obj).m3422c(5 | (i6 << 3), Integer.valueOf(abstractC1709j.mo3448j()));
            return true;
        }
        C1700e0 c1700e0 = new C1700e0(0, new int[8], new Object[8], true);
        int i8 = i6 << 3;
        int i9 = i8 | 4;
        int i10 = i4 + 1;
        if (i10 >= 100) {
            throw new C1736z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0792d.m1575a() != Integer.MAX_VALUE && m3429b(i10, c0792d, c1700e0)) {
        }
        if (i9 != c0792d.f3175a) {
            throw new C1736z("Protocol message end-group tag did not match expected tag.");
        }
        if (c1700e0.f5976e) {
            c1700e0.f5976e = false;
        }
        ((C1700e0) obj).m3422c(i8 | 3, c1700e0);
        return true;
    }
}
