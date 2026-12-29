package p176o;

import p009B3.C0044d;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: o.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2607p {

    /* JADX INFO: renamed from: a */
    public float[] f8928a;

    /* JADX INFO: renamed from: b */
    public int f8929b;

    /* JADX INFO: renamed from: a */
    public final float m5029a(int i4) {
        if (i4 >= 0 && i4 < this.f8929b) {
            return this.f8928a[i4];
        }
        StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "Index ", " must be in 0..");
        sbM2668r.append(this.f8929b - 1);
        throw new IndexOutOfBoundsException(sbM2668r.toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2607p) {
            C2607p c2607p = (C2607p) obj;
            int i4 = c2607p.f8929b;
            int i5 = this.f8929b;
            if (i4 == i5) {
                float[] fArr = this.f8928a;
                float[] fArr2 = c2607p.f8928a;
                C0044d c0044dM6028W = AbstractC3457a.m6028W(0, i5);
                int i6 = c0044dM6028W.f107i;
                int i7 = c0044dM6028W.f108j;
                if (i6 > i7) {
                    return true;
                }
                while (fArr[i6] == fArr2[i6]) {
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
        float[] fArr = this.f8928a;
        int i4 = this.f8929b;
        int iHashCode = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            iHashCode += Float.hashCode(fArr[i5]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        float[] fArr = this.f8928a;
        int i4 = this.f8929b;
        for (int i5 = 0; i5 < i4; i5++) {
            float f = fArr[i5];
            if (i5 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                AbstractC3284h.m5897d(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i5 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(f);
        }
        sb.append((CharSequence) "]");
        String string2 = sb.toString();
        AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }
}
