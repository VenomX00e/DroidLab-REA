package p109Z1;

import java.util.Set;

/* JADX INFO: renamed from: Z1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1512b {

    /* JADX INFO: renamed from: a */
    public final long f5271a;

    /* JADX INFO: renamed from: b */
    public final long f5272b;

    /* JADX INFO: renamed from: c */
    public final Set f5273c;

    public C1512b(long j4, long j5, Set set) {
        this.f5271a = j4;
        this.f5272b = j5;
        this.f5273c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1512b) {
            C1512b c1512b = (C1512b) obj;
            if (this.f5271a == c1512b.f5271a && this.f5272b == c1512b.f5272b && this.f5273c.equals(c1512b.f5273c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j4 = this.f5271a;
        int i4 = (((int) (j4 ^ (j4 >>> 32))) ^ 1000003) * 1000003;
        long j5 = this.f5272b;
        return ((i4 ^ ((int) ((j5 >>> 32) ^ j5))) * 1000003) ^ this.f5273c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f5271a + ", maxAllowedDelay=" + this.f5272b + ", flags=" + this.f5273c + "}";
    }
}
