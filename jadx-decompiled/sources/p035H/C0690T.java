package p035H;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.T */
/* JADX INFO: loaded from: classes.dex */
public final class C0690T {

    /* JADX INFO: renamed from: a */
    public final Integer f2870a;

    /* JADX INFO: renamed from: b */
    public final Object f2871b;

    public C0690T(Integer num, Object obj) {
        this.f2870a = num;
        this.f2871b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0690T)) {
            return false;
        }
        C0690T c0690t = (C0690T) obj;
        return this.f2870a.equals(c0690t.f2870a) && AbstractC3284h.m5894a(this.f2871b, c0690t.f2871b);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.f2870a.hashCode() * 31;
        Object obj = this.f2871b;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        return iHashCode + iHashCode2;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f2870a + ", right=" + this.f2871b + ')';
    }
}
