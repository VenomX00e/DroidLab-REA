package p176o;

import java.util.Arrays;
import p156j3.AbstractC2348k;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.J */
/* JADX INFO: loaded from: classes.dex */
public final class C2591J implements Cloneable {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ int[] f8889i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object[] f8890j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ int f8891k;

    public C2591J(int i4) {
        int i5;
        int i6 = 4;
        while (true) {
            i5 = 40;
            if (i6 >= 32) {
                break;
            }
            int i7 = (1 << i6) - 12;
            if (40 <= i7) {
                i5 = i7;
                break;
            }
            i6++;
        }
        int i8 = i5 / 4;
        this.f8889i = new int[i8];
        this.f8890j = new Object[i8];
    }

    /* JADX INFO: renamed from: a */
    public final void m5010a(int i4, Object obj) {
        int i5 = this.f8891k;
        if (i5 != 0 && i4 <= this.f8889i[i5 - 1]) {
            m5013d(i4, obj);
            return;
        }
        if (i5 >= this.f8889i.length) {
            int i6 = (i5 + 1) * 4;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f8889i, i9);
            AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
            this.f8889i = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8890j, i9);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            this.f8890j = objArrCopyOf;
        }
        this.f8889i[i5] = i4;
        this.f8890j[i5] = obj;
        this.f8891k = i5 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C2591J clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        AbstractC3284h.m5896c(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C2591J c2591j = (C2591J) objClone;
        c2591j.f8889i = (int[]) this.f8889i.clone();
        c2591j.f8890j = (Object[]) this.f8890j.clone();
        return c2591j;
    }

    /* JADX INFO: renamed from: c */
    public final Object m5012c(int i4) {
        Object obj;
        int iM5132a = AbstractC2673a.m5132a(this.f8891k, i4, this.f8889i);
        if (iM5132a < 0 || (obj = this.f8890j[iM5132a]) == AbstractC2605n.f8921c) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public final void m5013d(int i4, Object obj) {
        int iM5132a = AbstractC2673a.m5132a(this.f8891k, i4, this.f8889i);
        if (iM5132a >= 0) {
            this.f8890j[iM5132a] = obj;
            return;
        }
        int i5 = ~iM5132a;
        int i6 = this.f8891k;
        if (i5 < i6) {
            Object[] objArr = this.f8890j;
            if (objArr[i5] == AbstractC2605n.f8921c) {
                this.f8889i[i5] = i4;
                objArr[i5] = obj;
                return;
            }
        }
        if (i6 >= this.f8889i.length) {
            int i7 = (i6 + 1) * 4;
            for (int i8 = 4; i8 < 32; i8++) {
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = i7 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f8889i, i10);
            AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
            this.f8889i = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8890j, i10);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            this.f8890j = objArrCopyOf;
        }
        int i11 = this.f8891k;
        if (i11 - i5 != 0) {
            int[] iArr = this.f8889i;
            int i12 = i5 + 1;
            AbstractC2348k.m4532n0(i12, i5, i11, iArr, iArr);
            Object[] objArr2 = this.f8890j;
            AbstractC2348k.m4533o0(objArr2, objArr2, i12, i5, this.f8891k);
        }
        this.f8889i[i5] = i4;
        this.f8890j[i5] = obj;
        this.f8891k++;
    }

    public final String toString() {
        int i4 = this.f8891k;
        if (i4 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i4 * 28);
        sb.append('{');
        int i5 = this.f8891k;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(this.f8889i[i6]);
            sb.append('=');
            Object obj = this.f8890j[i6];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC3284h.m5897d(string, "buffer.toString()");
        return string;
    }
}
