package p114a2;

import p089T1.C1384h;
import p089T1.C1385i;

/* JADX INFO: renamed from: a2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1634b {

    /* JADX INFO: renamed from: a */
    public final long f5490a;

    /* JADX INFO: renamed from: b */
    public final C1385i f5491b;

    /* JADX INFO: renamed from: c */
    public final C1384h f5492c;

    public C1634b(long j4, C1385i c1385i, C1384h c1384h) {
        this.f5490a = j4;
        this.f5491b = c1385i;
        this.f5492c = c1384h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1634b) {
            C1634b c1634b = (C1634b) obj;
            if (this.f5490a == c1634b.f5490a && this.f5491b.equals(c1634b.f5491b) && this.f5492c.equals(c1634b.f5492c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j4 = this.f5490a;
        return ((((((int) ((j4 >>> 32) ^ j4)) ^ 1000003) * 1000003) ^ this.f5491b.hashCode()) * 1000003) ^ this.f5492c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f5490a + ", transportContext=" + this.f5491b + ", event=" + this.f5492c + "}";
    }
}
