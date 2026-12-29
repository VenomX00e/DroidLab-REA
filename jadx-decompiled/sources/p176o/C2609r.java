package p176o;

import java.util.Arrays;
import p009B3.C0044d;
import p106Y2.AbstractC1489d;
import p156j3.AbstractC2348k;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: o.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2609r {

    /* JADX INFO: renamed from: a */
    public int[] f8936a;

    /* JADX INFO: renamed from: b */
    public int f8937b;

    public C2609r(int i4) {
        this.f8936a = i4 == 0 ? AbstractC2602k.f8913a : new int[i4];
    }

    /* JADX INFO: renamed from: a */
    public final void m5036a(int i4) {
        int i5 = this.f8937b + 1;
        int[] iArr = this.f8936a;
        if (iArr.length < i5) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i5, (iArr.length * 3) / 2));
            AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
            this.f8936a = iArrCopyOf;
        }
        int[] iArr2 = this.f8936a;
        int i6 = this.f8937b;
        iArr2[i6] = i4;
        this.f8937b = i6 + 1;
    }

    /* JADX INFO: renamed from: b */
    public final int m5037b(int i4) {
        if (i4 >= 0 && i4 < this.f8937b) {
            return this.f8936a[i4];
        }
        StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "Index ", " must be in 0..");
        sbM2668r.append(this.f8937b - 1);
        throw new IndexOutOfBoundsException(sbM2668r.toString());
    }

    /* JADX INFO: renamed from: c */
    public final int m5038c(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.f8937b)) {
            StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "Index ", " must be in 0..");
            sbM2668r.append(this.f8937b - 1);
            throw new IndexOutOfBoundsException(sbM2668r.toString());
        }
        int[] iArr = this.f8936a;
        int i6 = iArr[i4];
        if (i4 != i5 - 1) {
            AbstractC2348k.m4532n0(i4, i4 + 1, i5, iArr, iArr);
        }
        this.f8937b--;
        return i6;
    }

    /* JADX INFO: renamed from: d */
    public final void m5039d(int i4, int i5) {
        if (i4 < 0 || i4 >= this.f8937b) {
            StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "set index ", " must be between 0 .. ");
            sbM2668r.append(this.f8937b - 1);
            throw new IndexOutOfBoundsException(sbM2668r.toString());
        }
        int[] iArr = this.f8936a;
        int i6 = iArr[i4];
        iArr[i4] = i5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2609r) {
            C2609r c2609r = (C2609r) obj;
            int i4 = c2609r.f8937b;
            int i5 = this.f8937b;
            if (i4 == i5) {
                int[] iArr = this.f8936a;
                int[] iArr2 = c2609r.f8936a;
                C0044d c0044dM6028W = AbstractC3457a.m6028W(0, i5);
                int i6 = c0044dM6028W.f107i;
                int i7 = c0044dM6028W.f108j;
                if (i6 > i7) {
                    return true;
                }
                while (iArr[i6] == iArr2[i6]) {
                    if (i6 == i7) {
                        return true;
                    }
                    i6++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f8936a;
        int i4 = this.f8937b;
        int iHashCode = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            iHashCode += Integer.hashCode(iArr[i5]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f8936a;
        int i4 = this.f8937b;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = iArr[i5];
            if (i5 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                AbstractC3284h.m5897d(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i5 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i6);
        }
        sb.append((CharSequence) "]");
        String string2 = sb.toString();
        AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public /* synthetic */ C2609r() {
        this(16);
    }
}
