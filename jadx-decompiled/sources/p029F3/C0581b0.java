package p029F3;

import p171m3.InterfaceC2542c;

/* JADX INFO: renamed from: F3.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0581b0 extends C0590g {

    /* JADX INFO: renamed from: q */
    public final C0602m f2544q;

    public C0581b0(C0602m c0602m, InterfaceC2542c interfaceC2542c) {
        super(1, interfaceC2542c);
        this.f2544q = c0602m;
    }

    @Override // p029F3.C0590g
    /* JADX INFO: renamed from: p */
    public final Throwable mo1129p(C0587e0 c0587e0) {
        Throwable thM1132c;
        C0602m c0602m = this.f2544q;
        c0602m.getClass();
        Object obj = C0587e0.f2558i.get(c0602m);
        if (!(obj instanceof C0585d0) || (thM1132c = ((C0585d0) obj).m1132c()) == null) {
            return obj instanceof C0606o ? ((C0606o) obj).f2578a : c0587e0.mo1117n();
        }
        return thM1132c;
    }

    @Override // p029F3.C0590g
    /* JADX INFO: renamed from: y */
    public final String mo1130y() {
        return "AwaitContinuation";
    }
}
