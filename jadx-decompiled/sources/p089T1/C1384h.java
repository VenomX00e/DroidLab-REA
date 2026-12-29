package p089T1;

import java.util.HashMap;
import java.util.Map;
import p074P2.C1235d;

/* JADX INFO: renamed from: T1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1384h {

    /* JADX INFO: renamed from: a */
    public final String f4959a;

    /* JADX INFO: renamed from: b */
    public final Integer f4960b;

    /* JADX INFO: renamed from: c */
    public final C1389m f4961c;

    /* JADX INFO: renamed from: d */
    public final long f4962d;

    /* JADX INFO: renamed from: e */
    public final long f4963e;

    /* JADX INFO: renamed from: f */
    public final Map f4964f;

    public C1384h(String str, Integer num, C1389m c1389m, long j4, long j5, HashMap map) {
        this.f4959a = str;
        this.f4960b = num;
        this.f4961c = c1389m;
        this.f4962d = j4;
        this.f4963e = j5;
        this.f4964f = map;
    }

    /* JADX INFO: renamed from: a */
    public final String m2451a(String str) {
        String str2 = (String) this.f4964f.get(str);
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: b */
    public final int m2452b(String str) {
        String str2 = (String) this.f4964f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: c */
    public final C1235d m2453c() {
        C1235d c1235d = new C1235d();
        String str = this.f4959a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        c1235d.f4534a = str;
        c1235d.f4535b = this.f4960b;
        C1389m c1389m = this.f4961c;
        if (c1389m == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        c1235d.f4536c = c1389m;
        c1235d.f4537d = Long.valueOf(this.f4962d);
        c1235d.f4538e = Long.valueOf(this.f4963e);
        c1235d.f4539f = new HashMap(this.f4964f);
        return c1235d;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1384h) {
            C1384h c1384h = (C1384h) obj;
            String str = c1384h.f4959a;
            Integer num2 = c1384h.f4960b;
            if (this.f4959a.equals(str) && ((num = this.f4960b) != null ? num.equals(num2) : num2 == null) && this.f4961c.equals(c1384h.f4961c) && this.f4962d == c1384h.f4962d && this.f4963e == c1384h.f4963e && this.f4964f.equals(c1384h.f4964f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f4959a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f4960b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f4961c.hashCode()) * 1000003;
        long j4 = this.f4962d;
        int i4 = (iHashCode2 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003;
        long j5 = this.f4963e;
        return ((i4 ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003) ^ this.f4964f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f4959a + ", code=" + this.f4960b + ", encodedPayload=" + this.f4961c + ", eventMillis=" + this.f4962d + ", uptimeMillis=" + this.f4963e + ", autoMetadata=" + this.f4964f + "}";
    }
}
