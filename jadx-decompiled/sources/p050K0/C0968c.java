package p050K0;

import java.util.Arrays;
import p146h2.C2148g;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: K0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0968c implements InterfaceC0966a {

    /* JADX INFO: renamed from: a */
    public final float[] f3717a;

    /* JADX INFO: renamed from: b */
    public final float[] f3718b;

    public C0968c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f3717a = fArr;
        this.f3718b = fArr2;
    }

    @Override // p050K0.InterfaceC0966a
    /* JADX INFO: renamed from: a */
    public final float mo1720a(float f) {
        return C2148g.m4348b(f, this.f3718b, this.f3717a);
    }

    @Override // p050K0.InterfaceC0966a
    /* JADX INFO: renamed from: b */
    public final float mo1721b(float f) {
        return C2148g.m4348b(f, this.f3717a, this.f3718b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0968c)) {
            return false;
        }
        C0968c c0968c = (C0968c) obj;
        return Arrays.equals(this.f3717a, c0968c.f3717a) && Arrays.equals(this.f3718b, c0968c.f3718b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3718b) + (Arrays.hashCode(this.f3717a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f3717a);
        AbstractC3284h.m5897d(string, "toString(this)");
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.f3718b);
        AbstractC3284h.m5897d(string2, "toString(this)");
        sb.append(string2);
        sb.append('}');
        return sb.toString();
    }
}
