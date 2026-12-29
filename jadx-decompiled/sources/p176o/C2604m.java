package p176o;

import java.util.Arrays;
import p156j3.AbstractC2348k;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2604m implements Cloneable {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ boolean f8915i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ long[] f8916j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object[] f8917k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ int f8918l;

    public C2604m(int i4) {
        if (i4 == 0) {
            this.f8916j = AbstractC2673a.f9076b;
            this.f8917k = AbstractC2673a.f9077c;
            return;
        }
        int i5 = i4 * 8;
        for (int i6 = 4; i6 < 32; i6++) {
            int i7 = (1 << i6) - 12;
            if (i5 <= i7) {
                i5 = i7;
                break;
            }
        }
        int i8 = i5 / 8;
        this.f8916j = new long[i8];
        this.f8917k = new Object[i8];
    }

    /* JADX INFO: renamed from: a */
    public final void m5019a() {
        int i4 = this.f8918l;
        Object[] objArr = this.f8917k;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = null;
        }
        this.f8918l = 0;
        this.f8915i = false;
    }

    /* JADX INFO: renamed from: b */
    public final Object m5020b(long j4) {
        Object obj;
        int iM5133b = AbstractC2673a.m5133b(this.f8916j, this.f8918l, j4);
        if (iM5133b < 0 || (obj = this.f8917k[iM5133b]) == AbstractC2605n.f8919a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public final long m5021c(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.f8918l)) {
            AbstractC2673a.m5134c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        if (this.f8915i) {
            long[] jArr = this.f8916j;
            Object[] objArr = this.f8917k;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj = objArr[i7];
                if (obj != AbstractC2605n.f8919a) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f8915i = false;
            this.f8918l = i6;
        }
        return this.f8916j[i4];
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        AbstractC3284h.m5896c(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C2604m c2604m = (C2604m) objClone;
        c2604m.f8916j = (long[]) this.f8916j.clone();
        c2604m.f8917k = (Object[]) this.f8917k.clone();
        return c2604m;
    }

    /* JADX INFO: renamed from: d */
    public final void m5022d(long j4, Object obj) {
        Object obj2 = AbstractC2605n.f8919a;
        int iM5133b = AbstractC2673a.m5133b(this.f8916j, this.f8918l, j4);
        if (iM5133b >= 0) {
            this.f8917k[iM5133b] = obj;
            return;
        }
        int i4 = ~iM5133b;
        int i5 = this.f8918l;
        if (i4 < i5) {
            Object[] objArr = this.f8917k;
            if (objArr[i4] == obj2) {
                this.f8916j[i4] = j4;
                objArr[i4] = obj;
                return;
            }
        }
        if (this.f8915i) {
            long[] jArr = this.f8916j;
            if (i5 >= jArr.length) {
                Object[] objArr2 = this.f8917k;
                int i6 = 0;
                for (int i7 = 0; i7 < i5; i7++) {
                    Object obj3 = objArr2[i7];
                    if (obj3 != obj2) {
                        if (i7 != i6) {
                            jArr[i6] = jArr[i7];
                            objArr2[i6] = obj3;
                            objArr2[i7] = null;
                        }
                        i6++;
                    }
                }
                this.f8915i = false;
                this.f8918l = i6;
                i4 = ~AbstractC2673a.m5133b(this.f8916j, i6, j4);
            }
        }
        int i8 = this.f8918l;
        if (i8 >= this.f8916j.length) {
            int i9 = (i8 + 1) * 8;
            for (int i10 = 4; i10 < 32; i10++) {
                int i11 = (1 << i10) - 12;
                if (i9 <= i11) {
                    i9 = i11;
                    break;
                }
            }
            int i12 = i9 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f8916j, i12);
            AbstractC3284h.m5897d(jArrCopyOf, "copyOf(this, newSize)");
            this.f8916j = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8917k, i12);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            this.f8917k = objArrCopyOf;
        }
        int i13 = this.f8918l - i4;
        if (i13 != 0) {
            long[] jArr2 = this.f8916j;
            int i14 = i4 + 1;
            AbstractC3284h.m5898e(jArr2, "<this>");
            System.arraycopy(jArr2, i4, jArr2, i14, i13);
            Object[] objArr3 = this.f8917k;
            AbstractC2348k.m4533o0(objArr3, objArr3, i14, i4, this.f8918l);
        }
        this.f8916j[i4] = j4;
        this.f8917k[i4] = obj;
        this.f8918l++;
    }

    /* JADX INFO: renamed from: e */
    public final int m5023e() {
        if (this.f8915i) {
            int i4 = this.f8918l;
            long[] jArr = this.f8916j;
            Object[] objArr = this.f8917k;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                Object obj = objArr[i6];
                if (obj != AbstractC2605n.f8919a) {
                    if (i6 != i5) {
                        jArr[i5] = jArr[i6];
                        objArr[i5] = obj;
                        objArr[i6] = null;
                    }
                    i5++;
                }
            }
            this.f8915i = false;
            this.f8918l = i5;
        }
        return this.f8918l;
    }

    /* JADX INFO: renamed from: f */
    public final Object m5024f(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.f8918l)) {
            AbstractC2673a.m5134c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        if (this.f8915i) {
            long[] jArr = this.f8916j;
            Object[] objArr = this.f8917k;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj = objArr[i7];
                if (obj != AbstractC2605n.f8919a) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f8915i = false;
            this.f8918l = i6;
        }
        return this.f8917k[i4];
    }

    public final String toString() {
        if (m5023e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f8918l * 28);
        sb.append('{');
        int i4 = this.f8918l;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            sb.append(m5021c(i5));
            sb.append('=');
            Object objM5024f = m5024f(i5);
            if (objM5024f != sb) {
                sb.append(objM5024f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC3284h.m5897d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public /* synthetic */ C2604m(Object obj) {
        this(10);
    }
}
