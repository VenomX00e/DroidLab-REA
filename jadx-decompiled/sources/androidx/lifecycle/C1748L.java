package androidx.lifecycle;

import java.io.Closeable;
import p216w3.AbstractC3284h;
import p229z1.C3493e;

/* JADX INFO: renamed from: androidx.lifecycle.L */
/* JADX INFO: loaded from: classes.dex */
public final class C1748L implements InterfaceC1781u, Closeable {

    /* JADX INFO: renamed from: i */
    public final String f6083i;

    /* JADX INFO: renamed from: j */
    public final C1747K f6084j;

    /* JADX INFO: renamed from: k */
    public boolean f6085k;

    public C1748L(String str, C1747K c1747k) {
        this.f6083i = str;
        this.f6084j = c1747k;
    }

    @Override // androidx.lifecycle.InterfaceC1781u
    /* JADX INFO: renamed from: b */
    public final void mo3574b(InterfaceC1783w interfaceC1783w, EnumC1774n enumC1774n) {
        if (enumC1774n == EnumC1774n.ON_DESTROY) {
            this.f6085k = false;
            interfaceC1783w.getLifecycle().mo3598b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    /* JADX INFO: renamed from: e */
    public final void m3575e(AbstractC1776p abstractC1776p, C3493e c3493e) {
        AbstractC3284h.m5898e(c3493e, "registry");
        AbstractC3284h.m5898e(abstractC1776p, "lifecycle");
        if (this.f6085k) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f6085k = true;
        abstractC1776p.mo3597a(this);
        c3493e.m6119c(this.f6083i, this.f6084j.f6082e);
    }
}
