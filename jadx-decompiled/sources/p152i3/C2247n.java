package p152i3;

import java.io.Serializable;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: i3.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2247n implements InterfaceC2237d, Serializable {

    /* JADX INFO: renamed from: i */
    public AbstractC3285i f7695i;

    /* JADX INFO: renamed from: j */
    public Object f7696j;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, v3.a, w3.i] */
    @Override // p152i3.InterfaceC2237d
    public final Object getValue() {
        if (this.f7696j == C2245l.f7693a) {
            ?? r4 = this.f7695i;
            AbstractC3284h.m5895b(r4);
            this.f7696j = r4.mo135a();
            this.f7695i = null;
        }
        return this.f7696j;
    }

    public final String toString() {
        return this.f7696j != C2245l.f7693a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
