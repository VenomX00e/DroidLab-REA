package p137f3;

import p080R0.AbstractC1312d;
import p156j3.AbstractC2350m;

/* JADX INFO: renamed from: f3.N */
/* JADX INFO: loaded from: classes.dex */
public final class C2099N {

    /* JADX INFO: renamed from: a */
    public final String f7278a;

    /* JADX INFO: renamed from: b */
    public final EnumC2097L f7279b;

    public C2099N(String str, EnumC2097L enumC2097L) {
        this.f7278a = str;
        this.f7279b = enumC2097L;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2099N)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2099N c2099n = (C2099N) obj;
        return AbstractC1312d.m2383n(AbstractC2350m.m4592u(this.f7278a, this.f7279b), AbstractC2350m.m4592u(c2099n.f7278a, c2099n.f7279b));
    }

    public final int hashCode() {
        return AbstractC2350m.m4592u(this.f7278a, this.f7279b).hashCode();
    }

    public final String toString() {
        return "StringListResult(jsonEncodedValue=" + this.f7278a + ", type=" + this.f7279b + ")";
    }
}
