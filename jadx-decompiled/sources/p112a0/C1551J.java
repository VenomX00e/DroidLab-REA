package p112a0;

import p106Y2.AbstractC1489d;
import p107Z.C1506c;
import p195s.AbstractC3030Y;

/* JADX INFO: renamed from: a0.J */
/* JADX INFO: loaded from: classes.dex */
public final class C1551J {

    /* JADX INFO: renamed from: d */
    public static final C1551J f5357d = new C1551J(0L, 0.0f, 7);

    /* JADX INFO: renamed from: a */
    public final long f5358a;

    /* JADX INFO: renamed from: b */
    public final long f5359b;

    /* JADX INFO: renamed from: c */
    public final float f5360c;

    public C1551J(long j4, long j5, float f) {
        this.f5358a = j4;
        this.f5359b = j5;
        this.f5360c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1551J)) {
            return false;
        }
        C1551J c1551j = (C1551J) obj;
        return C1574r.m2987c(this.f5358a, c1551j.f5358a) && C1506c.m2720b(this.f5359b, c1551j.f5359b) && this.f5360c == c1551j.f5360c;
    }

    public final int hashCode() {
        int i4 = C1574r.f5404h;
        return Float.hashCode(this.f5360c) + AbstractC1489d.m2663m(this.f5359b, Long.hashCode(this.f5358a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        AbstractC3030Y.m5731b(this.f5358a, sb, ", offset=");
        sb.append((Object) C1506c.m2728j(this.f5359b));
        sb.append(", blurRadius=");
        sb.append(this.f5360c);
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ C1551J(long j4, float f, int i4) {
        this((i4 & 1) != 0 ? AbstractC1570n.m2962b(4278190080L) : j4, 0L, (i4 & 4) != 0 ? 0.0f : f);
    }
}
