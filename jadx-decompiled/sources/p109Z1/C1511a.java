package p109Z1;

import java.util.HashMap;
import p077Q1.EnumC1266c;
import p105Y1.C1485d;

/* JADX INFO: renamed from: Z1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1511a {

    /* JADX INFO: renamed from: a */
    public final C1485d f5269a;

    /* JADX INFO: renamed from: b */
    public final HashMap f5270b;

    public C1511a(C1485d c1485d, HashMap map) {
        this.f5269a = c1485d;
        this.f5270b = map;
    }

    /* JADX INFO: renamed from: a */
    public final long m2742a(EnumC1266c enumC1266c, long j4, int i4) {
        long jM2648h = j4 - this.f5269a.m2648h();
        C1512b c1512b = (C1512b) this.f5270b.get(enumC1266c);
        long j5 = c1512b.f5271a;
        int i5 = i4 - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i5) * j5 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j5 > 1 ? j5 : 2L) * ((long) i5)))), jM2648h), c1512b.f5272b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1511a)) {
            return false;
        }
        C1511a c1511a = (C1511a) obj;
        return this.f5269a.equals(c1511a.f5269a) && this.f5270b.equals(c1511a.f5270b);
    }

    public final int hashCode() {
        return ((this.f5269a.hashCode() ^ 1000003) * 1000003) ^ this.f5270b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f5269a + ", values=" + this.f5270b + "}";
    }
}
