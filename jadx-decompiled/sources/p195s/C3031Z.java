package p195s;

import p112a0.AbstractC1570n;
import p112a0.C1574r;
import p212w.C3237x;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: s.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C3031Z {

    /* JADX INFO: renamed from: a */
    public final long f10396a;

    /* JADX INFO: renamed from: b */
    public final C3237x f10397b;

    public C3031Z() {
        long jM2962b = AbstractC1570n.m2962b(4284900966L);
        float f = 0;
        C3237x c3237x = new C3237x(f, f, f, f);
        this.f10396a = jM2962b;
        this.f10397b = c3237x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C3031Z.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        C3031Z c3031z = (C3031Z) obj;
        return C1574r.m2987c(this.f10396a, c3031z.f10396a) && AbstractC3284h.m5894a(this.f10397b, c3031z.f10397b);
    }

    public final int hashCode() {
        int i4 = C1574r.f5404h;
        return this.f10397b.hashCode() + (Long.hashCode(this.f10396a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        AbstractC3030Y.m5731b(this.f10396a, sb, ", drawPadding=");
        sb.append(this.f10397b);
        sb.append(')');
        return sb.toString();
    }
}
