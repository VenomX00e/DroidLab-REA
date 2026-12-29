package p079R;

import java.util.ArrayList;
import java.util.Iterator;
import p019D3.AbstractC0388i;
import p019D3.C0386g;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2351n;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: R.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1295m implements Iterable, InterfaceC3340a {

    /* JADX INFO: renamed from: m */
    public static final C1295m f4694m = new C1295m(0, 0, 0, null);

    /* JADX INFO: renamed from: i */
    public final long f4695i;

    /* JADX INFO: renamed from: j */
    public final long f4696j;

    /* JADX INFO: renamed from: k */
    public final int f4697k;

    /* JADX INFO: renamed from: l */
    public final int[] f4698l;

    public C1295m(long j4, long j5, int i4, int[] iArr) {
        this.f4695i = j4;
        this.f4696j = j5;
        this.f4697k = i4;
        this.f4698l = iArr;
    }

    /* JADX INFO: renamed from: b */
    public final C1295m m2297b(C1295m c1295m) {
        C1295m c1295mM2298c;
        int[] iArr;
        C1295m c1295m2 = f4694m;
        if (c1295m == c1295m2) {
            return this;
        }
        if (this == c1295m2) {
            return c1295m2;
        }
        int i4 = c1295m.f4697k;
        int i5 = c1295m.f4697k;
        int[] iArr2 = c1295m.f4698l;
        long j4 = c1295m.f4696j;
        long j5 = c1295m.f4695i;
        int i6 = this.f4697k;
        if (i4 == i6 && iArr2 == (iArr = this.f4698l)) {
            return new C1295m(this.f4695i & (~j5), this.f4696j & (~j4), i6, iArr);
        }
        if (iArr2 != null) {
            c1295mM2298c = this;
            for (int i7 : iArr2) {
                c1295mM2298c = c1295mM2298c.m2298c(i7);
            }
        } else {
            c1295mM2298c = this;
        }
        if (j4 != 0) {
            for (int i8 = 0; i8 < 64; i8++) {
                if (((1 << i8) & j4) != 0) {
                    c1295mM2298c = c1295mM2298c.m2298c(i8 + i5);
                }
            }
        }
        if (j5 != 0) {
            for (int i9 = 0; i9 < 64; i9++) {
                if (((1 << i9) & j5) != 0) {
                    c1295mM2298c = c1295mM2298c.m2298c(i9 + 64 + i5);
                }
            }
        }
        return c1295mM2298c;
    }

    /* JADX INFO: renamed from: c */
    public final C1295m m2298c(int i4) {
        int[] iArr;
        int iM2329b;
        int i5 = this.f4697k;
        int i6 = i4 - i5;
        if (i6 >= 0 && i6 < 64) {
            long j4 = 1 << i6;
            long j5 = this.f4696j;
            if ((j5 & j4) != 0) {
                return new C1295m(this.f4695i, j5 & (~j4), i5, this.f4698l);
            }
        } else if (i6 >= 64 && i6 < 128) {
            long j6 = 1 << (i6 - 64);
            long j7 = this.f4695i;
            if ((j7 & j6) != 0) {
                return new C1295m((~j6) & j7, this.f4696j, i5, this.f4698l);
            }
        } else if (i6 < 0 && (iArr = this.f4698l) != null && (iM2329b = AbstractC1302t.m2329b(iArr, i4)) >= 0) {
            int length = iArr.length;
            int i7 = length - 1;
            if (i7 == 0) {
                return new C1295m(this.f4695i, this.f4696j, this.f4697k, null);
            }
            int[] iArr2 = new int[i7];
            if (iM2329b > 0) {
                AbstractC2348k.m4532n0(0, 0, iM2329b, iArr, iArr2);
            }
            if (iM2329b < i7) {
                AbstractC2348k.m4532n0(iM2329b, iM2329b + 1, length, iArr, iArr2);
            }
            return new C1295m(this.f4695i, this.f4696j, this.f4697k, iArr2);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2299d(int i4) {
        int[] iArr;
        int i5 = i4 - this.f4697k;
        if (i5 >= 0 && i5 < 64) {
            return ((1 << i5) & this.f4696j) != 0;
        }
        if (i5 < 64 || i5 >= 128) {
            return i5 <= 0 && (iArr = this.f4698l) != null && AbstractC1302t.m2329b(iArr, i4) >= 0;
        }
        return ((1 << (i5 - 64)) & this.f4695i) != 0;
    }

    /* JADX INFO: renamed from: f */
    public final C1295m m2300f(C1295m c1295m) {
        C1295m c1295mM2301g;
        int[] iArr;
        C1295m c1295mM2301g2 = c1295m;
        C1295m c1295m2 = f4694m;
        if (c1295mM2301g2 == c1295m2) {
            return this;
        }
        if (this == c1295m2) {
            return c1295mM2301g2;
        }
        int i4 = c1295mM2301g2.f4697k;
        int i5 = c1295mM2301g2.f4697k;
        int[] iArr2 = c1295mM2301g2.f4698l;
        long j4 = c1295mM2301g2.f4696j;
        long j5 = c1295mM2301g2.f4695i;
        long j6 = this.f4696j;
        long j7 = this.f4695i;
        int i6 = this.f4697k;
        if (i4 == i6 && iArr2 == (iArr = this.f4698l)) {
            return new C1295m(j7 | j5, j6 | j4, i6, iArr);
        }
        int i7 = 0;
        int[] iArr3 = this.f4698l;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i8 : iArr3) {
                    c1295mM2301g2 = c1295mM2301g2.m2301g(i8);
                }
            }
            int i9 = this.f4697k;
            if (j6 != 0) {
                for (int i10 = 0; i10 < 64; i10++) {
                    if (((1 << i10) & j6) != 0) {
                        c1295mM2301g2 = c1295mM2301g2.m2301g(i10 + i9);
                    }
                }
            }
            if (j7 != 0) {
                while (i7 < 64) {
                    if (((1 << i7) & j7) != 0) {
                        c1295mM2301g2 = c1295mM2301g2.m2301g(i7 + 64 + i9);
                    }
                    i7++;
                }
            }
            return c1295mM2301g2;
        }
        if (iArr2 != null) {
            c1295mM2301g = this;
            for (int i11 : iArr2) {
                c1295mM2301g = c1295mM2301g.m2301g(i11);
            }
        } else {
            c1295mM2301g = this;
        }
        if (j4 != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if (((1 << i12) & j4) != 0) {
                    c1295mM2301g = c1295mM2301g.m2301g(i12 + i5);
                }
            }
        }
        if (j5 != 0) {
            while (i7 < 64) {
                if (((1 << i7) & j5) != 0) {
                    c1295mM2301g = c1295mM2301g.m2301g(i7 + 64 + i5);
                }
                i7++;
            }
        }
        return c1295mM2301g;
    }

    /* JADX INFO: renamed from: g */
    public final C1295m m2301g(int i4) {
        long j4;
        int i5;
        int[] iArr;
        long j5;
        int i6 = this.f4697k;
        int i7 = i4 - i6;
        long j6 = this.f4695i;
        long j7 = this.f4696j;
        int[] iArr2 = this.f4698l;
        long j8 = 1;
        if (i7 >= 0 && i7 < 64) {
            long j9 = 1 << i7;
            if ((j7 & j9) == 0) {
                return new C1295m(j6, j7 | j9, i6, iArr2);
            }
        } else if (i7 < 64 || i7 >= 128) {
            int i8 = 0;
            if (i7 < 128) {
                if (iArr2 == null) {
                    return new C1295m(j6, j7, i6, new int[]{i4});
                }
                int iM2329b = AbstractC1302t.m2329b(iArr2, i4);
                if (iM2329b < 0) {
                    int i9 = -(iM2329b + 1);
                    int length = iArr2.length;
                    int[] iArr3 = new int[length + 1];
                    AbstractC2348k.m4532n0(0, 0, i9, iArr2, iArr3);
                    AbstractC2348k.m4532n0(i9 + 1, i9, length, iArr2, iArr3);
                    iArr3[i9] = i4;
                    return new C1295m(this.f4695i, this.f4696j, this.f4697k, iArr3);
                }
            } else if (!m2299d(i4)) {
                int i10 = ((i4 + 1) / 64) * 64;
                int i11 = this.f4697k;
                ArrayList arrayList = null;
                long j10 = j6;
                while (true) {
                    if (i11 >= i10) {
                        j4 = j7;
                        i5 = i11;
                        break;
                    }
                    if (j7 != 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            if (iArr2 != null) {
                                int length2 = iArr2.length;
                                int i12 = 0;
                                while (i12 < length2) {
                                    arrayList.add(Integer.valueOf(iArr2[i12]));
                                    i12++;
                                    j8 = j8;
                                }
                            }
                        }
                        j5 = j8;
                        for (int i13 = 0; i13 < 64; i13++) {
                            if (((j5 << i13) & j7) != 0) {
                                arrayList.add(Integer.valueOf(i13 + i11));
                            }
                        }
                    } else {
                        j5 = j8;
                    }
                    if (j10 == 0) {
                        i5 = i10;
                        j4 = 0;
                        break;
                    }
                    i11 += 64;
                    j7 = j10;
                    j8 = j5;
                    j10 = 0;
                }
                if (arrayList != null) {
                    int[] iArr4 = new int[arrayList.size()];
                    int size = arrayList.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = arrayList.get(i14);
                        i14++;
                        iArr4[i8] = ((Number) obj).intValue();
                        i8++;
                    }
                    iArr = iArr4;
                } else {
                    iArr = iArr2;
                }
                return new C1295m(j10, j4, i5, iArr).m2301g(i4);
            }
        } else {
            long j11 = 1 << (i7 - 64);
            if ((j6 & j11) == 0) {
                return new C1295m(j11 | j6, j7, i6, iArr2);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return AbstractC0388i.m904C(new C1294l(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(this));
        Iterator it = iterator();
        while (true) {
            C0386g c0386g = (C0386g) it;
            if (!c0386g.hasNext()) {
                break;
            }
            arrayList.add(String.valueOf(((Number) c0386g.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = arrayList.get(i5);
            i4++;
            if (i4 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
