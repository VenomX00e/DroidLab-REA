package p023E2;

import java.util.List;
import p002A1.C0017c;
import p156j3.AbstractC2348k;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: E2.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0412e {

    /* JADX INFO: renamed from: a */
    public static final List f2018a = AbstractC2348k.m4531m0(new EnumC0427t[]{EnumC0427t.f2109j, EnumC0427t.f2111l, EnumC0427t.f2108i, EnumC0427t.f2110k});

    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    /* JADX INFO: renamed from: a */
    public static EnumC0427t m968a(EnumC0426s enumC0426s, int i4) {
        int i5;
        AbstractC3284h.m5898e(enumC0426s, "physical");
        int i6 = 0;
        if (i4 == 0) {
            i5 = 0;
        } else if (i4 == 1) {
            i5 = 1;
        } else if (i4 == 2) {
            i5 = 2;
        } else if (i4 != 3) {
            i5 = 0;
        } else {
            i5 = 3;
        }
        int iOrdinal = enumC0426s.ordinal();
        if (iOrdinal == 0) {
            i6 = 2;
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                i6 = 3;
            } else {
                if (iOrdinal != 3) {
                    throw new C0017c();
                }
                i6 = 1;
            }
        }
        return (EnumC0427t) f2018a.get(((i6 - i5) + 4) % 4);
    }
}
