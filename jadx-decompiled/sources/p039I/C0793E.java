package p039I;

import java.util.Arrays;
import p035H.C0678M0;
import p035H.C0713d;
import p035H.C0751v;
import p080R0.AbstractC1312d;
import p156j3.AbstractC2348k;
import p162l.C2488j0;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: I.E */
/* JADX INFO: loaded from: classes.dex */
public final class C0793E extends AbstractC1312d {

    /* JADX INFO: renamed from: f */
    public int f3180f;

    /* JADX INFO: renamed from: h */
    public int f3182h;

    /* JADX INFO: renamed from: j */
    public int f3184j;

    /* JADX INFO: renamed from: k */
    public int f3185k;

    /* JADX INFO: renamed from: l */
    public int f3186l;

    /* JADX INFO: renamed from: e */
    public AbstractC0791C[] f3179e = new AbstractC0791C[16];

    /* JADX INFO: renamed from: g */
    public int[] f3181g = new int[16];

    /* JADX INFO: renamed from: i */
    public Object[] f3183i = new Object[16];

    /* JADX INFO: renamed from: V */
    public static final int m1601V(C0793E c0793e, int i4) {
        c0793e.getClass();
        if (i4 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i4);
    }

    /* JADX INFO: renamed from: W */
    public final void m1602W() {
        this.f3180f = 0;
        this.f3182h = 0;
        AbstractC2348k.m4537s0(this.f3183i, 0, this.f3184j);
        this.f3184j = 0;
    }

    /* JADX INFO: renamed from: X */
    public final void m1603X(C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) {
        int i4;
        if (m1605Z()) {
            C0792D c0792d = new C0792D(this);
            C0793E c0793e = (C0793E) c0792d.f3178d;
            do {
                AbstractC0791C abstractC0791C = c0793e.f3179e[c0792d.f3175a];
                AbstractC3284h.m5895b(abstractC0791C);
                abstractC0791C.mo1572a(c0792d, c2488j0, c0678m0, c0751v);
                int i5 = c0792d.f3175a;
                if (i5 >= c0793e.f3180f) {
                    break;
                }
                AbstractC0791C abstractC0791C2 = c0793e.f3179e[i5];
                AbstractC3284h.m5895b(abstractC0791C2);
                c0792d.f3176b += abstractC0791C2.f3173a;
                c0792d.f3177c += abstractC0791C2.f3174b;
                i4 = c0792d.f3175a + 1;
                c0792d.f3175a = i4;
            } while (i4 < c0793e.f3180f);
        }
        m1602W();
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m1604Y() {
        return this.f3180f == 0;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m1605Z() {
        return this.f3180f != 0;
    }

    /* JADX INFO: renamed from: a0 */
    public final AbstractC0791C m1606a0() {
        AbstractC0791C abstractC0791C = this.f3179e[this.f3180f - 1];
        AbstractC3284h.m5895b(abstractC0791C);
        return abstractC0791C;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m1607b0(AbstractC0791C abstractC0791C) {
        int i4 = abstractC0791C.f3173a;
        int i5 = abstractC0791C.f3174b;
        if (i4 == 0 && i5 == 0) {
            m1608c0(abstractC0791C);
            return;
        }
        C0713d.m1377O("Cannot push " + abstractC0791C + " without arguments because it expects " + i4 + " ints and " + i5 + " objects.");
        throw null;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m1608c0(AbstractC0791C abstractC0791C) {
        this.f3185k = 0;
        this.f3186l = 0;
        int i4 = this.f3180f;
        AbstractC0791C[] abstractC0791CArr = this.f3179e;
        if (i4 == abstractC0791CArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(abstractC0791CArr, i4 + (i4 > 1024 ? 1024 : i4));
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            this.f3179e = (AbstractC0791C[]) objArrCopyOf;
        }
        int i5 = this.f3182h;
        int i6 = abstractC0791C.f3173a;
        int i7 = abstractC0791C.f3174b;
        int i8 = i5 + i6;
        int[] iArr = this.f3181g;
        int length = iArr.length;
        if (i8 > length) {
            int i9 = length + (length > 1024 ? 1024 : length);
            if (i9 >= i8) {
                i8 = i9;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i8);
            AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
            this.f3181g = iArrCopyOf;
        }
        int i10 = this.f3184j + i7;
        Object[] objArr = this.f3183i;
        int length2 = objArr.length;
        if (i10 > length2) {
            int i11 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i11 >= i10) {
                i10 = i11;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i10);
            AbstractC3284h.m5897d(objArrCopyOf2, "copyOf(this, newSize)");
            this.f3183i = objArrCopyOf2;
        }
        AbstractC0791C[] abstractC0791CArr2 = this.f3179e;
        int i12 = this.f3180f;
        this.f3180f = i12 + 1;
        abstractC0791CArr2[i12] = abstractC0791C;
        this.f3182h += abstractC0791C.f3173a;
        this.f3184j += i7;
    }
}
