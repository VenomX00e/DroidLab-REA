package p028F2;

import android.content.Context;
import p029F3.InterfaceC0620v;
import p053K3.C0983c;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.P */
/* JADX INFO: loaded from: classes.dex */
public final class C0491P extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Context f2303m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0491P(Context context, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2303m = context;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C0491P c0491p = (C0491P) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c0491p.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0491P(this.f2303m, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        try {
            C0983c c0983c = C0493S.f2306a;
            Context context = this.f2303m;
            AbstractC3284h.m5895b(context);
            C0493S.m1076a(context);
        } catch (Throwable unused) {
        }
        return C2246m.f7694a;
    }
}
