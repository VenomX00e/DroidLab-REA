package p133e3;

import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2066l {

    /* JADX INFO: renamed from: a */
    public final String f7151a;

    /* JADX INFO: renamed from: b */
    public final String f7152b;

    public C2066l(String str, String str2) {
        this.f7151a = str;
        this.f7152b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2066l.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2066l c2066l = (C2066l) obj;
        return AbstractC1541a.m2797C(this.f7151a, c2066l.f7151a) && AbstractC1541a.m2797C(this.f7152b, c2066l.f7152b);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7152b) + AbstractC1489d.m2661k(C2066l.class.hashCode() * 31, 31, this.f7151a);
    }

    public final String toString() {
        return "PlatformAccountIdentifiers(obfuscatedAccountId=" + this.f7151a + ", obfuscatedProfileId=" + this.f7152b + ")";
    }
}
