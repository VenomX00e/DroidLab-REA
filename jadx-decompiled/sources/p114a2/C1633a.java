package p114a2;

import p005B.AbstractC0025a;

/* JADX INFO: renamed from: a2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1633a {

    /* JADX INFO: renamed from: f */
    public static final C1633a f5484f = new C1633a(10485760, 200, 10000, 604800000, 81920);

    /* JADX INFO: renamed from: a */
    public final long f5485a;

    /* JADX INFO: renamed from: b */
    public final int f5486b;

    /* JADX INFO: renamed from: c */
    public final int f5487c;

    /* JADX INFO: renamed from: d */
    public final long f5488d;

    /* JADX INFO: renamed from: e */
    public final int f5489e;

    public C1633a(long j4, int i4, int i5, long j5, int i6) {
        this.f5485a = j4;
        this.f5486b = i4;
        this.f5487c = i5;
        this.f5488d = j5;
        this.f5489e = i6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1633a) {
            C1633a c1633a = (C1633a) obj;
            if (this.f5485a == c1633a.f5485a && this.f5486b == c1633a.f5486b && this.f5487c == c1633a.f5487c && this.f5488d == c1633a.f5488d && this.f5489e == c1633a.f5489e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j4 = this.f5485a;
        int i4 = (((((((int) (j4 ^ (j4 >>> 32))) ^ 1000003) * 1000003) ^ this.f5486b) * 1000003) ^ this.f5487c) * 1000003;
        long j5 = this.f5488d;
        return ((i4 ^ ((int) ((j5 >>> 32) ^ j5))) * 1000003) ^ this.f5489e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.f5485a);
        sb.append(", loadBatchSize=");
        sb.append(this.f5486b);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.f5487c);
        sb.append(", eventCleanUpAge=");
        sb.append(this.f5488d);
        sb.append(", maxBlobByteSizePerRow=");
        return AbstractC0025a.m50l(sb, this.f5489e, "}");
    }
}
