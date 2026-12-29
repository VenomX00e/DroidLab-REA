package p085S1;

import java.util.ArrayList;

/* JADX INFO: renamed from: S1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1337l extends AbstractC1344s {

    /* JADX INFO: renamed from: a */
    public final long f4850a;

    /* JADX INFO: renamed from: b */
    public final long f4851b;

    /* JADX INFO: renamed from: c */
    public final C1335j f4852c;

    /* JADX INFO: renamed from: d */
    public final Integer f4853d;

    /* JADX INFO: renamed from: e */
    public final String f4854e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f4855f;

    public C1337l(long j4, long j5, C1335j c1335j, Integer num, String str, ArrayList arrayList) {
        EnumC1348w enumC1348w = EnumC1348w.f4865i;
        this.f4850a = j4;
        this.f4851b = j5;
        this.f4852c = c1335j;
        this.f4853d = num;
        this.f4854e = str;
        this.f4855f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1344s)) {
            return false;
        }
        C1337l c1337l = (C1337l) ((AbstractC1344s) obj);
        if (this.f4850a != c1337l.f4850a) {
            return false;
        }
        c1337l.getClass();
        Object obj2 = EnumC1348w.f4865i;
        ArrayList arrayList = c1337l.f4855f;
        String str = c1337l.f4854e;
        Integer num = c1337l.f4853d;
        C1335j c1335j = c1337l.f4852c;
        if (this.f4851b != c1337l.f4851b || !this.f4852c.equals(c1335j)) {
            return false;
        }
        Integer num2 = this.f4853d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str2 = this.f4854e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return this.f4855f.equals(arrayList) && obj2.equals(obj2);
    }

    public final int hashCode() {
        long j4 = this.f4850a;
        long j5 = this.f4851b;
        int iHashCode = (((((((int) (j4 ^ (j4 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j5 >>> 32) ^ j5))) * 1000003) ^ this.f4852c.hashCode()) * 1000003;
        Integer num = this.f4853d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f4854e;
        return ((((iHashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ this.f4855f.hashCode()) * 1000003) ^ EnumC1348w.f4865i.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f4850a + ", requestUptimeMs=" + this.f4851b + ", clientInfo=" + this.f4852c + ", logSource=" + this.f4853d + ", logSourceName=" + this.f4854e + ", logEvents=" + this.f4855f + ", qosTier=" + EnumC1348w.f4865i + "}";
    }
}
