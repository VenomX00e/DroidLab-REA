package p152i3;

import java.io.Serializable;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: i3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2241h implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Throwable f7685i;

    public C2241h(Throwable th) {
        AbstractC3284h.m5898e(th, "exception");
        this.f7685i = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2241h) {
            return AbstractC3284h.m5894a(this.f7685i, ((C2241h) obj).f7685i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7685i.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f7685i + ')';
    }
}
