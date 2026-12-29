package p038H3;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0775h extends C0776i {

    /* JADX INFO: renamed from: a */
    public final Throwable f3159a;

    public C0775h(Throwable th) {
        this.f3159a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0775h) {
            return AbstractC3284h.m5894a(this.f3159a, ((C0775h) obj).f3159a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f3159a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p038H3.C0776i
    public final String toString() {
        return "Closed(" + this.f3159a + ')';
    }
}
