package p057M;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import p019D3.AbstractC0388i;
import p071P.C1194d;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;

/* JADX INFO: renamed from: M.e */
/* JADX INFO: loaded from: classes.dex */
public class C1038e extends AbstractC1037d {

    /* JADX INFO: renamed from: l */
    public final C1194d f3892l;

    /* JADX INFO: renamed from: m */
    public Object f3893m;

    /* JADX INFO: renamed from: n */
    public boolean f3894n;

    /* JADX INFO: renamed from: o */
    public int f3895o;

    public C1038e(C1194d c1194d, AbstractC1047n[] abstractC1047nArr) {
        super(c1194d.f4444j, abstractC1047nArr);
        this.f3892l = c1194d;
        this.f3895o = c1194d.f4446l;
    }

    /* JADX INFO: renamed from: c */
    public final void m1906c(int i4, C1046m c1046m, Object obj, int i5) {
        int i6 = i5 * 5;
        AbstractC1047n[] abstractC1047nArr = this.f3889i;
        if (i6 <= 30) {
            int iM903B = 1 << AbstractC0388i.m903B(i4, i6);
            if (c1046m.m1915h(iM903B)) {
                abstractC1047nArr[i5].m1931a(c1046m.f3907d, Integer.bitCount(c1046m.f3904a) * 2, c1046m.m1913f(iM903B));
                this.f3890j = i5;
                return;
            } else {
                int iM1926t = c1046m.m1926t(iM903B);
                C1046m c1046mM1925s = c1046m.m1925s(iM1926t);
                abstractC1047nArr[i5].m1931a(c1046m.f3907d, Integer.bitCount(c1046m.f3904a) * 2, iM1926t);
                m1906c(i4, c1046mM1925s, obj, i5 + 1);
                return;
            }
        }
        AbstractC1047n abstractC1047n = abstractC1047nArr[i5];
        Object[] objArr = c1046m.f3907d;
        abstractC1047n.m1931a(objArr, objArr.length, 0);
        while (true) {
            AbstractC1047n abstractC1047n2 = abstractC1047nArr[i5];
            if (AbstractC3284h.m5894a(abstractC1047n2.f3908i[abstractC1047n2.f3910k], obj)) {
                this.f3890j = i5;
                return;
            } else {
                abstractC1047nArr[i5].f3910k += 2;
            }
        }
    }

    @Override // p057M.AbstractC1037d, java.util.Iterator
    public final Object next() {
        if (this.f3892l.f4446l != this.f3895o) {
            throw new ConcurrentModificationException();
        }
        if (!this.f3891k) {
            throw new NoSuchElementException();
        }
        AbstractC1047n abstractC1047n = this.f3889i[this.f3890j];
        this.f3893m = abstractC1047n.f3908i[abstractC1047n.f3910k];
        this.f3894n = true;
        return super.next();
    }

    @Override // p057M.AbstractC1037d, java.util.Iterator
    public final void remove() {
        if (!this.f3894n) {
            throw new IllegalStateException();
        }
        boolean z4 = this.f3891k;
        C1194d c1194d = this.f3892l;
        if (!z4) {
            AbstractC3298v.m5909c(c1194d).remove(this.f3893m);
        } else {
            if (!z4) {
                throw new NoSuchElementException();
            }
            AbstractC1047n abstractC1047n = this.f3889i[this.f3890j];
            Object obj = abstractC1047n.f3908i[abstractC1047n.f3910k];
            AbstractC3298v.m5909c(c1194d).remove(this.f3893m);
            m1906c(obj != null ? obj.hashCode() : 0, c1194d.f4444j, obj, 0);
        }
        this.f3893m = null;
        this.f3894n = false;
        this.f3895o = c1194d.f4446l;
    }
}
