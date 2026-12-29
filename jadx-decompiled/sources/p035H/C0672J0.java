package p035H;

import java.util.ArrayList;
import p159k1.C2412i;

/* JADX INFO: renamed from: H.J0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0672J0 {

    /* JADX INFO: renamed from: a */
    public final C0674K0 f2798a;

    /* JADX INFO: renamed from: b */
    public final int[] f2799b;

    /* JADX INFO: renamed from: c */
    public final int f2800c;

    /* JADX INFO: renamed from: d */
    public final Object[] f2801d;

    /* JADX INFO: renamed from: e */
    public final int f2802e;

    /* JADX INFO: renamed from: f */
    public boolean f2803f;

    /* JADX INFO: renamed from: g */
    public int f2804g;

    /* JADX INFO: renamed from: h */
    public int f2805h;

    /* JADX INFO: renamed from: i */
    public int f2806i;

    /* JADX INFO: renamed from: j */
    public final C0685Q f2807j;

    /* JADX INFO: renamed from: k */
    public int f2808k;

    /* JADX INFO: renamed from: l */
    public int f2809l;

    /* JADX INFO: renamed from: m */
    public int f2810m;

    /* JADX INFO: renamed from: n */
    public boolean f2811n;

    public C0672J0(C0674K0 c0674k0) {
        this.f2798a = c0674k0;
        this.f2799b = c0674k0.f2812i;
        int i4 = c0674k0.f2813j;
        this.f2800c = i4;
        this.f2801d = c0674k0.f2814k;
        this.f2802e = c0674k0.f2815l;
        this.f2805h = i4;
        this.f2806i = -1;
        this.f2807j = new C0685Q();
    }

    /* JADX INFO: renamed from: a */
    public final C0710c m1294a(int i4) {
        ArrayList arrayList = this.f2798a.f2819p;
        int iM1375M = C0713d.m1375M(arrayList, i4, this.f2800c);
        if (iM1375M >= 0) {
            return (C0710c) arrayList.get(iM1375M);
        }
        C0710c c0710c = new C0710c(i4);
        arrayList.add(-(iM1375M + 1), c0710c);
        return c0710c;
    }

    /* JADX INFO: renamed from: b */
    public final Object m1295b(int[] iArr, int i4) {
        int length;
        if (!C0713d.m1390j(iArr, i4)) {
            return C0733m.f2959a;
        }
        int i5 = i4 * 5;
        if (i5 >= iArr.length) {
            length = iArr.length;
        } else {
            int i6 = iArr[i5 + 4];
            int i7 = 1;
            switch (iArr[i5 + 1] >> 29) {
                case 0:
                    i7 = 0;
                    break;
                case 1:
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    i7 = 2;
                    break;
                default:
                    i7 = 3;
                    break;
            }
            length = i7 + i6;
        }
        return this.f2801d[length];
    }

    /* JADX INFO: renamed from: c */
    public final void m1296c() {
        int i4;
        this.f2803f = true;
        C0674K0 c0674k0 = this.f2798a;
        c0674k0.getClass();
        if (this.f2798a != c0674k0 || (i4 = c0674k0.f2816m) <= 0) {
            C0713d.m1401u("Unexpected reader close()");
            throw null;
        }
        c0674k0.f2816m = i4 - 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m1297d() {
        if (this.f2808k == 0) {
            if (!(this.f2804g == this.f2805h)) {
                C0713d.m1401u("endGroup() not called at the end of a group");
                throw null;
            }
            int i4 = this.f2806i;
            int[] iArr = this.f2799b;
            int iM1395o = C0713d.m1395o(iArr, i4);
            this.f2806i = iM1395o;
            int i5 = this.f2800c;
            this.f2805h = iM1395o < 0 ? i5 : C0713d.m1389i(iArr, iM1395o) + iM1395o;
            int iM1354a = this.f2807j.m1354a();
            if (iM1354a < 0) {
                this.f2809l = 0;
                this.f2810m = 0;
            } else {
                this.f2809l = iM1354a;
                this.f2810m = iM1395o >= i5 - 1 ? this.f2802e : C0713d.m1388h(iArr, iM1395o + 1);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m1298e() {
        int i4 = this.f2804g;
        if (i4 < this.f2805h) {
            return m1295b(this.f2799b, i4);
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public final int m1299f() {
        int i4 = this.f2804g;
        if (i4 >= this.f2805h) {
            return 0;
        }
        return this.f2799b[i4 * 5];
    }

    /* JADX INFO: renamed from: g */
    public final Object m1300g(int i4, int i5) {
        int[] iArr = this.f2799b;
        int iM1397q = C0713d.m1397q(iArr, i4);
        int i6 = i4 + 1;
        int i7 = iM1397q + i5;
        return i7 < (i6 < this.f2800c ? iArr[(i6 * 5) + 4] : this.f2802e) ? this.f2801d[i7] : C0733m.f2959a;
    }

    /* JADX INFO: renamed from: h */
    public final Object m1301h() {
        int i4;
        if (this.f2808k > 0 || (i4 = this.f2809l) >= this.f2810m) {
            this.f2811n = false;
            return C0733m.f2959a;
        }
        this.f2811n = true;
        this.f2809l = i4 + 1;
        return this.f2801d[i4];
    }

    /* JADX INFO: renamed from: i */
    public final Object m1302i(int i4) {
        int[] iArr = this.f2799b;
        if (!C0713d.m1392l(iArr, i4)) {
            return null;
        }
        if (!C0713d.m1392l(iArr, i4)) {
            return C0733m.f2959a;
        }
        return this.f2801d[iArr[(i4 * 5) + 4]];
    }

    /* JADX INFO: renamed from: j */
    public final Object m1303j(int[] iArr, int i4) {
        if (!C0713d.m1391k(iArr, i4)) {
            return null;
        }
        int i5 = i4 * 5;
        int i6 = iArr[i5 + 4];
        int i7 = 1;
        switch (iArr[i5 + 1] >> 30) {
            case 0:
                i7 = 0;
                break;
            case 1:
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                i7 = 2;
                break;
            default:
                i7 = 3;
                break;
        }
        return this.f2801d[i7 + i6];
    }

    /* JADX INFO: renamed from: k */
    public final void m1304k(int i4) {
        if (!(this.f2808k == 0)) {
            C0713d.m1401u("Cannot reposition while in an empty region");
            throw null;
        }
        this.f2804g = i4;
        int[] iArr = this.f2799b;
        int i5 = this.f2800c;
        int iM1395o = i4 < i5 ? C0713d.m1395o(iArr, i4) : -1;
        this.f2806i = iM1395o;
        if (iM1395o < 0) {
            this.f2805h = i5;
        } else {
            this.f2805h = C0713d.m1389i(iArr, iM1395o) + iM1395o;
        }
        this.f2809l = 0;
        this.f2810m = 0;
    }

    /* JADX INFO: renamed from: l */
    public final int m1305l() {
        if (!(this.f2808k == 0)) {
            C0713d.m1401u("Cannot skip while in an empty region");
            throw null;
        }
        int i4 = this.f2804g;
        int[] iArr = this.f2799b;
        int iM1394n = C0713d.m1392l(iArr, i4) ? 1 : C0713d.m1394n(iArr, this.f2804g);
        int i5 = this.f2804g;
        this.f2804g = C0713d.m1389i(iArr, i5) + i5;
        return iM1394n;
    }

    /* JADX INFO: renamed from: m */
    public final void m1306m() {
        if (!(this.f2808k == 0)) {
            C0713d.m1401u("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.f2804g = this.f2805h;
        this.f2809l = 0;
        this.f2810m = 0;
    }

    /* JADX INFO: renamed from: n */
    public final void m1307n() {
        if (this.f2808k <= 0) {
            int i4 = this.f2806i;
            int i5 = this.f2804g;
            int[] iArr = this.f2799b;
            if (!(C0713d.m1395o(iArr, i5) == i4)) {
                C0713d.m1377O("Invalid slot table detected");
                throw null;
            }
            int i6 = this.f2809l;
            int i7 = this.f2810m;
            C0685Q c0685q = this.f2807j;
            if (i6 == 0 && i7 == 0) {
                c0685q.m1355b(-1);
            } else {
                c0685q.m1355b(i6);
            }
            this.f2806i = i5;
            this.f2805h = C0713d.m1389i(iArr, i5) + i5;
            int i8 = i5 + 1;
            this.f2804g = i8;
            this.f2809l = C0713d.m1397q(iArr, i5);
            this.f2810m = i5 >= this.f2800c - 1 ? this.f2802e : C0713d.m1388h(iArr, i8);
        }
    }

    public final String toString() {
        return "SlotReader(current=" + this.f2804g + ", key=" + m1299f() + ", parent=" + this.f2806i + ", end=" + this.f2805h + ')';
    }
}
