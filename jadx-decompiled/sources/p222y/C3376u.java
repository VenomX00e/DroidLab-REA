package p222y;

import p035H.C0741q;
import p035H.C0752v0;
import p071P.AbstractC1197g;
import p079R.C1305w;
import p167m.C2528a;
import p176o.C2615x;
import p211v3.InterfaceC3204c;
import p212w.C3222i;
import p216w3.AbstractC3284h;
import p217x.C3313f;
import p217x.C3315h;
import p217x.C3322o;

/* JADX INFO: renamed from: y.u */
/* JADX INFO: loaded from: classes.dex */
public final class C3376u {

    /* JADX INFO: renamed from: a */
    public final C3359d f11407a;

    /* JADX INFO: renamed from: b */
    public final C3375t f11408b;

    /* JADX INFO: renamed from: c */
    public final C1305w f11409c;

    public C3376u(C3359d c3359d, C3375t c3375t, C1305w c1305w) {
        this.f11407a = c3359d;
        this.f11408b = c3375t;
        this.f11409c = c1305w;
    }

    /* JADX INFO: renamed from: a */
    public final void m5950a(int i4, Object obj, C0741q c0741q, int i5) {
        int i6;
        Object obj2;
        C0741q c0741q2;
        c0741q.m1447T(-1201380429);
        int i7 = (c0741q.m1462e(i4) ? 4 : 2) | i5 | (c0741q.m1467i(obj) ? 32 : 16) | (c0741q.m1465g(this) ? 256 : 128);
        if ((i7 & 147) == 146 && c0741q.m1429A()) {
            c0741q.m1442O();
            i6 = i4;
            obj2 = obj;
            c0741q2 = c0741q;
        } else {
            i6 = i4;
            obj2 = obj;
            c0741q2 = c0741q;
            C2528a.m4933b(obj2, i6, this.f11407a.f11313z, AbstractC1197g.m2143b(1142237095, new C3222i(i4, 1, this), c0741q), c0741q2, ((i7 >> 3) & 14) | 3072 | ((i7 << 3) & 112));
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C3322o(this, i6, obj2, i5);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m5951b(Object obj) {
        C2615x c2615x = (C2615x) this.f11409c.f4742b;
        int iM5067c = c2615x.m5067c(obj);
        if (iM5067c >= 0) {
            return c2615x.f8968c[iM5067c];
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final int m5952c() {
        C3375t c3375t = this.f11408b;
        c3375t.getClass();
        return c3375t.f11406a.f4741a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: d */
    public final Object m5953d(int i4) {
        Object obj;
        Object objMo64h;
        C1305w c1305w = this.f11409c;
        Object[] objArr = (Object[]) c1305w.f4743c;
        int i5 = i4 - c1305w.f4741a;
        if (i5 >= 0) {
            AbstractC3284h.m5898e(objArr, "<this>");
            if (i5 <= objArr.length - 1) {
                obj = objArr[i5];
            } else {
                obj = null;
            }
        } else {
            obj = null;
        }
        if (obj != null) {
            return obj;
        }
        C3375t c3375t = this.f11408b;
        c3375t.getClass();
        C3315h c3315hM2345b = c3375t.f11406a.m2345b(i4);
        int i6 = i4 - c3315hM2345b.f11209a;
        InterfaceC3204c interfaceC3204c = (InterfaceC3204c) c3315hM2345b.f11211c.f5312j;
        return (interfaceC3204c == null || (objMo64h = interfaceC3204c.mo64h(Integer.valueOf(i6))) == null) ? new C3313f(i4) : objMo64h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3376u)) {
            return false;
        }
        return AbstractC3284h.m5894a(this.f11408b, ((C3376u) obj).f11408b);
    }

    public final int hashCode() {
        return this.f11408b.hashCode();
    }
}
