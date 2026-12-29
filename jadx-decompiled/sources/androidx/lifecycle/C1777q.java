package androidx.lifecycle;

import p029F3.C0614s;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: androidx.lifecycle.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1777q extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f6130m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C1778r f6131n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1777q(C1778r c1778r, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f6131n = c1778r;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C1777q c1777q = (C1777q) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c1777q.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C1777q c1777q = new C1777q(this.f6131n, interfaceC2542c);
        c1777q.f6130m = obj;
        return c1777q;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        InterfaceC0620v interfaceC0620v = (InterfaceC0620v) this.f6130m;
        C1778r c1778r = this.f6131n;
        AbstractC1776p abstractC1776p = c1778r.f6132i;
        if (((C1785y) abstractC1776p).f6139d.compareTo(EnumC1775o.f6124j) >= 0) {
            abstractC1776p.mo3597a(c1778r);
        } else {
            InterfaceC0574W interfaceC0574W = (InterfaceC0574W) interfaceC0620v.mo1127h().mo1163s(C0614s.f2590j);
            if (interfaceC0574W != null) {
                interfaceC0574W.mo1112a(null);
            }
        }
        return C2246m.f7694a;
    }
}
