package p192r1;

import java.util.Arrays;

/* JADX INFO: renamed from: r1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2993b {

    /* JADX INFO: renamed from: a */
    public final float[] f10302a;

    public C2993b(float[] fArr) {
        this.f10302a = fArr;
        if (fArr.length != 8) {
            throw new IllegalArgumentException("Points array size should be 8");
        }
    }

    /* JADX INFO: renamed from: a */
    public final float m5690a() {
        return this.f10302a[6];
    }

    /* JADX INFO: renamed from: b */
    public final float m5691b() {
        return this.f10302a[7];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2993b)) {
            return false;
        }
        return Arrays.equals(this.f10302a, ((C2993b) obj).f10302a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f10302a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("anchor0: (");
        float[] fArr = this.f10302a;
        sb.append(fArr[0]);
        sb.append(", ");
        sb.append(fArr[1]);
        sb.append(") control0: (");
        sb.append(fArr[2]);
        sb.append(", ");
        sb.append(fArr[3]);
        sb.append("), control1: (");
        sb.append(fArr[4]);
        sb.append(", ");
        sb.append(fArr[5]);
        sb.append("), anchor1: (");
        sb.append(m5690a());
        sb.append(", ");
        sb.append(m5691b());
        sb.append(')');
        return sb.toString();
    }
}
