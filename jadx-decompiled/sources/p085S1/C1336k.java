package p085S1;

import java.util.Arrays;

/* JADX INFO: renamed from: S1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1336k extends AbstractC1343r {

    /* JADX INFO: renamed from: a */
    public final long f4843a;

    /* JADX INFO: renamed from: b */
    public final Integer f4844b;

    /* JADX INFO: renamed from: c */
    public final long f4845c;

    /* JADX INFO: renamed from: d */
    public final byte[] f4846d;

    /* JADX INFO: renamed from: e */
    public final String f4847e;

    /* JADX INFO: renamed from: f */
    public final long f4848f;

    /* JADX INFO: renamed from: g */
    public final AbstractC1347v f4849g;

    public C1336k(long j4, Integer num, long j5, byte[] bArr, String str, long j6, AbstractC1347v abstractC1347v) {
        this.f4843a = j4;
        this.f4844b = num;
        this.f4845c = j5;
        this.f4846d = bArr;
        this.f4847e = str;
        this.f4848f = j6;
        this.f4849g = abstractC1347v;
    }

    public final boolean equals(Object obj) {
        Integer num;
        String str;
        AbstractC1347v abstractC1347v;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1343r) {
            AbstractC1343r abstractC1343r = (AbstractC1343r) obj;
            if (this.f4843a == ((C1336k) abstractC1343r).f4843a && ((num = this.f4844b) != null ? num.equals(((C1336k) abstractC1343r).f4844b) : ((C1336k) abstractC1343r).f4844b == null)) {
                C1336k c1336k = (C1336k) abstractC1343r;
                AbstractC1347v abstractC1347v2 = c1336k.f4849g;
                String str2 = c1336k.f4847e;
                if (this.f4845c == c1336k.f4845c) {
                    if (Arrays.equals(this.f4846d, abstractC1343r instanceof C1336k ? ((C1336k) abstractC1343r).f4846d : c1336k.f4846d) && ((str = this.f4847e) != null ? str.equals(str2) : str2 == null) && this.f4848f == c1336k.f4848f && ((abstractC1347v = this.f4849g) != null ? abstractC1347v.equals(abstractC1347v2) : abstractC1347v2 == null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j4 = this.f4843a;
        int i4 = (((int) (j4 ^ (j4 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f4844b;
        int iHashCode = (i4 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j5 = this.f4845c;
        int iHashCode2 = (((iHashCode ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f4846d)) * 1000003;
        String str = this.f4847e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j6 = this.f4848f;
        int i5 = (iHashCode3 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        AbstractC1347v abstractC1347v = this.f4849g;
        return i5 ^ (abstractC1347v != null ? abstractC1347v.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f4843a + ", eventCode=" + this.f4844b + ", eventUptimeMs=" + this.f4845c + ", sourceExtension=" + Arrays.toString(this.f4846d) + ", sourceExtensionJsonProto3=" + this.f4847e + ", timezoneOffsetSeconds=" + this.f4848f + ", networkConnectionInfo=" + this.f4849g + "}";
    }
}
