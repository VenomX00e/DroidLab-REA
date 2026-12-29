package p133e3;

import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: e3.s */
/* JADX INFO: loaded from: classes.dex */
public final class C2073s {

    /* JADX INFO: renamed from: a */
    public final EnumC2072r f7185a;

    /* JADX INFO: renamed from: b */
    public final String f7186b;

    /* JADX INFO: renamed from: c */
    public final long f7187c;

    public C2073s(EnumC2072r enumC2072r, String str, long j4) {
        AbstractC3284h.m5898e(str, "debugMessage");
        this.f7185a = enumC2072r;
        this.f7186b = str;
        this.f7187c = j4;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2073s.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2073s c2073s = (C2073s) obj;
        return AbstractC1541a.m2797C(this.f7185a, c2073s.f7185a) && AbstractC1541a.m2797C(this.f7186b, c2073s.f7186b) && AbstractC1541a.m2797C(Long.valueOf(this.f7187c), Long.valueOf(c2073s.f7187c));
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(Long.valueOf(this.f7187c)) + AbstractC1489d.m2661k((AbstractC1541a.m2798D(this.f7185a) + (C2073s.class.hashCode() * 31)) * 31, 31, this.f7186b);
    }

    public final String toString() {
        return "PlatformBillingResult(responseCode=" + this.f7185a + ", debugMessage=" + this.f7186b + ", subResponseCode=" + this.f7187c + ")";
    }
}
