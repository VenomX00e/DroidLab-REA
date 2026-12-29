package p185q;

import p190r.InterfaceC2890z;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q.I */
/* JADX INFO: loaded from: classes.dex */
public final class C2697I {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2890z f9185a;

    public C2697I(InterfaceC2890z interfaceC2890z) {
        this.f9185a = interfaceC2890z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2697I)) {
            return false;
        }
        C2697I c2697i = (C2697I) obj;
        c2697i.getClass();
        return Float.compare(0.0f, 0.0f) == 0 && AbstractC3284h.m5894a(this.f9185a, c2697i.f9185a);
    }

    public final int hashCode() {
        return this.f9185a.hashCode() + (Float.hashCode(0.0f) * 31);
    }

    public final String toString() {
        return "Fade(alpha=0.0, animationSpec=" + this.f9185a + ')';
    }
}
