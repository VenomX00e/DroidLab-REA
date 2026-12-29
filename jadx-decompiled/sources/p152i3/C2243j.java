package p152i3;

import java.io.Serializable;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: i3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2243j implements InterfaceC2237d, Serializable {

    /* JADX INFO: renamed from: i */
    public InterfaceC3202a f7687i;

    /* JADX INFO: renamed from: j */
    public volatile Object f7688j;

    /* JADX INFO: renamed from: k */
    public final Object f7689k;

    public C2243j(InterfaceC3202a interfaceC3202a) {
        AbstractC3284h.m5898e(interfaceC3202a, "initializer");
        this.f7687i = interfaceC3202a;
        this.f7688j = C2245l.f7693a;
        this.f7689k = this;
    }

    @Override // p152i3.InterfaceC2237d
    public final Object getValue() {
        Object objMo135a;
        Object obj = this.f7688j;
        C2245l c2245l = C2245l.f7693a;
        if (obj != c2245l) {
            return obj;
        }
        synchronized (this.f7689k) {
            objMo135a = this.f7688j;
            if (objMo135a == c2245l) {
                InterfaceC3202a interfaceC3202a = this.f7687i;
                AbstractC3284h.m5895b(interfaceC3202a);
                objMo135a = interfaceC3202a.mo135a();
                this.f7688j = objMo135a;
                this.f7687i = null;
            }
        }
        return objMo135a;
    }

    public final String toString() {
        return this.f7688j != C2245l.f7693a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
