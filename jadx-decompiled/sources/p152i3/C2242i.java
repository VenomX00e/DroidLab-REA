package p152i3;

import java.io.Serializable;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: i3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2242i implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Object f7686i;

    public /* synthetic */ C2242i(Object obj) {
        this.f7686i = obj;
    }

    /* JADX INFO: renamed from: a */
    public static final Throwable m4403a(Object obj) {
        if (obj instanceof C2241h) {
            return ((C2241h) obj).f7685i;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2242i) {
            return AbstractC3284h.m5894a(this.f7686i, ((C2242i) obj).f7686i);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f7686i;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f7686i;
        if (obj instanceof C2241h) {
            return ((C2241h) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
