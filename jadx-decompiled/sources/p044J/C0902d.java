package p044J;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0902d implements RandomAccess {

    /* JADX INFO: renamed from: i */
    public Object[] f3517i;

    /* JADX INFO: renamed from: j */
    public C0899a f3518j;

    /* JADX INFO: renamed from: k */
    public int f3519k = 0;

    public C0902d(Object[] objArr) {
        this.f3517i = objArr;
    }

    /* JADX INFO: renamed from: b */
    public final void m1674b(int i4, Object obj) {
        m1682j(this.f3519k + 1);
        Object[] objArr = this.f3517i;
        int i5 = this.f3519k;
        if (i4 != i5) {
            AbstractC2348k.m4533o0(objArr, objArr, i4 + 1, i4, i5);
        }
        objArr[i4] = obj;
        this.f3519k++;
    }

    /* JADX INFO: renamed from: c */
    public final void m1675c(Object obj) {
        m1682j(this.f3519k + 1);
        Object[] objArr = this.f3517i;
        int i4 = this.f3519k;
        objArr[i4] = obj;
        this.f3519k = i4 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m1676d(int i4, C0902d c0902d) {
        if (c0902d.m1684l()) {
            return;
        }
        m1682j(this.f3519k + c0902d.f3519k);
        Object[] objArr = this.f3517i;
        int i5 = this.f3519k;
        if (i4 != i5) {
            AbstractC2348k.m4533o0(objArr, objArr, c0902d.f3519k + i4, i4, i5);
        }
        AbstractC2348k.m4533o0(c0902d.f3517i, objArr, i4, 0, c0902d.f3519k);
        this.f3519k += c0902d.f3519k;
    }

    /* JADX INFO: renamed from: e */
    public final void m1677e(int i4, List list) {
        if (list.isEmpty()) {
            return;
        }
        m1682j(list.size() + this.f3519k);
        Object[] objArr = this.f3517i;
        if (i4 != this.f3519k) {
            AbstractC2348k.m4533o0(objArr, objArr, list.size() + i4, i4, this.f3519k);
        }
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            objArr[i4 + i5] = list.get(i5);
        }
        this.f3519k = list.size() + this.f3519k;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1678f(int i4, Collection collection) {
        int i5 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        m1682j(collection.size() + this.f3519k);
        Object[] objArr = this.f3517i;
        if (i4 != this.f3519k) {
            AbstractC2348k.m4533o0(objArr, objArr, collection.size() + i4, i4, this.f3519k);
        }
        for (Object obj : collection) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                AbstractC2350m.m4568F();
                throw null;
            }
            objArr[i5 + i4] = obj;
            i5 = i6;
        }
        this.f3519k = collection.size() + this.f3519k;
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final List m1679g() {
        C0899a c0899a = this.f3518j;
        if (c0899a != null) {
            return c0899a;
        }
        C0899a c0899a2 = new C0899a(this);
        this.f3518j = c0899a2;
        return c0899a2;
    }

    /* JADX INFO: renamed from: h */
    public final void m1680h() {
        Object[] objArr = this.f3517i;
        int i4 = this.f3519k;
        while (true) {
            i4--;
            if (-1 >= i4) {
                this.f3519k = 0;
                return;
            }
            objArr[i4] = null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m1681i(Object obj) {
        int i4 = this.f3519k - 1;
        if (i4 >= 0) {
            for (int i5 = 0; !AbstractC3284h.m5894a(this.f3517i[i5], obj); i5++) {
                if (i5 != i4) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m1682j(int i4) {
        Object[] objArr = this.f3517i;
        if (objArr.length < i4) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i4, objArr.length * 2));
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            this.f3517i = objArrCopyOf;
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m1683k(Object obj) {
        int i4 = this.f3519k;
        if (i4 <= 0) {
            return -1;
        }
        Object[] objArr = this.f3517i;
        int i5 = 0;
        while (!AbstractC3284h.m5894a(obj, objArr[i5])) {
            i5++;
            if (i5 >= i4) {
                return -1;
            }
        }
        return i5;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m1684l() {
        return this.f3519k == 0;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m1685m() {
        return this.f3519k != 0;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m1686n(Object obj) {
        int iM1683k = m1683k(obj);
        if (iM1683k < 0) {
            return false;
        }
        m1687o(iM1683k);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final Object m1687o(int i4) {
        Object[] objArr = this.f3517i;
        Object obj = objArr[i4];
        int i5 = this.f3519k;
        if (i4 != i5 - 1) {
            AbstractC2348k.m4533o0(objArr, objArr, i4, i4 + 1, i5);
        }
        int i6 = this.f3519k - 1;
        this.f3519k = i6;
        objArr[i6] = null;
        return obj;
    }

    /* JADX INFO: renamed from: p */
    public final void m1688p(int i4, int i5) {
        if (i5 > i4) {
            int i6 = this.f3519k;
            if (i5 < i6) {
                Object[] objArr = this.f3517i;
                AbstractC2348k.m4533o0(objArr, objArr, i4, i5, i6);
            }
            int i7 = this.f3519k;
            int i8 = i7 - (i5 - i4);
            int i9 = i7 - 1;
            if (i8 <= i9) {
                int i10 = i8;
                while (true) {
                    this.f3517i[i10] = null;
                    if (i10 == i9) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.f3519k = i8;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m1689q(Comparator comparator) {
        Arrays.sort(this.f3517i, 0, this.f3519k, comparator);
    }
}
