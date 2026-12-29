package p176o;

import java.util.Arrays;
import p009B3.C0044d;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: o.y */
/* JADX INFO: loaded from: classes.dex */
public final class C2616y {

    /* JADX INFO: renamed from: a */
    public Object[] f8972a = new Object[16];

    /* JADX INFO: renamed from: b */
    public int f8973b;

    /* JADX INFO: renamed from: a */
    public final void m5071a(Object obj) {
        int i4 = this.f8973b + 1;
        Object[] objArr = this.f8972a;
        if (objArr.length < i4) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i4, (objArr.length * 3) / 2));
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            this.f8972a = objArrCopyOf;
        }
        Object[] objArr2 = this.f8972a;
        int i5 = this.f8973b;
        objArr2[i5] = obj;
        this.f8973b = i5 + 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2616y) {
            C2616y c2616y = (C2616y) obj;
            int i4 = c2616y.f8973b;
            int i5 = this.f8973b;
            if (i4 == i5) {
                Object[] objArr = this.f8972a;
                Object[] objArr2 = c2616y.f8972a;
                C0044d c0044dM6028W = AbstractC3457a.m6028W(0, i5);
                int i6 = c0044dM6028W.f107i;
                int i7 = c0044dM6028W.f108j;
                if (i6 > i7) {
                    return true;
                }
                while (AbstractC3284h.m5894a(objArr[i6], objArr2[i6])) {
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
        Object[] objArr = this.f8972a;
        int i4 = this.f8973b;
        int iHashCode = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[i5];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.f8972a;
        int i4 = this.f8973b;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[i5];
            if (i5 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                AbstractC3284h.m5897d(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i5 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
        }
        sb.append((CharSequence) "]");
        String string2 = sb.toString();
        AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }
}
