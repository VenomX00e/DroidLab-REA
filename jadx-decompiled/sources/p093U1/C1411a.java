package p093U1;

import p190r.AbstractC2864i;

/* JADX INFO: renamed from: U1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1411a {

    /* JADX INFO: renamed from: a */
    public final int f5011a;

    /* JADX INFO: renamed from: b */
    public final long f5012b;

    public C1411a(long j4, int i4) {
        if (i4 == 0) {
            throw new NullPointerException("Null status");
        }
        this.f5011a = i4;
        this.f5012b = j4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1411a)) {
            return false;
        }
        C1411a c1411a = (C1411a) obj;
        return AbstractC2864i.m5503a(this.f5011a, c1411a.f5011a) && this.f5012b == c1411a.f5012b;
    }

    public final int hashCode() {
        int iM5506d = (AbstractC2864i.m5506d(this.f5011a) ^ 1000003) * 1000003;
        long j4 = this.f5012b;
        return iM5506d ^ ((int) ((j4 >>> 32) ^ j4));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i4 = this.f5011a;
        if (i4 == 1) {
            str = "OK";
        } else if (i4 == 2) {
            str = "TRANSIENT_ERROR";
        } else if (i4 != 3) {
            str = i4 != 4 ? "null" : "INVALID_PAYLOAD";
        } else {
            str = "FATAL_ERROR";
        }
        sb.append(str);
        sb.append(", nextRequestWaitMillis=");
        sb.append(this.f5012b);
        sb.append("}");
        return sb.toString();
    }
}
