package androidx.lifecycle;

import p029F3.C0614s;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0620v;
import p171m3.InterfaceC2547h;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: androidx.lifecycle.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1778r implements InterfaceC1781u, InterfaceC0620v {

    /* JADX INFO: renamed from: i */
    public final AbstractC1776p f6132i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2547h f6133j;

    public C1778r(AbstractC1776p abstractC1776p, InterfaceC2547h interfaceC2547h) {
        InterfaceC0574W interfaceC0574W;
        AbstractC3284h.m5898e(interfaceC2547h, "coroutineContext");
        this.f6132i = abstractC1776p;
        this.f6133j = interfaceC2547h;
        if (((C1785y) abstractC1776p).f6139d != EnumC1775o.f6123i || (interfaceC0574W = (InterfaceC0574W) interfaceC2547h.mo1163s(C0614s.f2590j)) == null) {
            return;
        }
        interfaceC0574W.mo1112a(null);
    }

    @Override // androidx.lifecycle.InterfaceC1781u
    /* JADX INFO: renamed from: b */
    public final void mo3574b(InterfaceC1783w interfaceC1783w, EnumC1774n enumC1774n) {
        AbstractC1776p abstractC1776p = this.f6132i;
        if (((C1785y) abstractC1776p).f6139d.compareTo(EnumC1775o.f6123i) <= 0) {
            abstractC1776p.mo3598b(this);
            InterfaceC0574W interfaceC0574W = (InterfaceC0574W) this.f6133j.mo1163s(C0614s.f2590j);
            if (interfaceC0574W != null) {
                interfaceC0574W.mo1112a(null);
            }
        }
    }

    @Override // p029F3.InterfaceC0620v
    /* JADX INFO: renamed from: h */
    public final InterfaceC2547h mo1127h() {
        return this.f6133j;
    }
}
