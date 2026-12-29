package p177o0;

import p045J0.EnumC0914j;
import p186q0.AbstractC2747L;
import p191r0.C2974r;

/* JADX INFO: renamed from: o0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2655u extends AbstractC2623F {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9060a;

    /* JADX INFO: renamed from: b */
    public final Object f9061b;

    public /* synthetic */ C2655u(int i4, Object obj) {
        this.f9060a = i4;
        this.f9061b = obj;
    }

    @Override // p177o0.AbstractC2623F
    /* JADX INFO: renamed from: b */
    public final EnumC0914j mo5081b() {
        switch (this.f9060a) {
            case 0:
                return ((AbstractC2747L) this.f9061b).getLayoutDirection();
            default:
                return ((C2974r) this.f9061b).getLayoutDirection();
        }
    }

    @Override // p177o0.AbstractC2623F
    /* JADX INFO: renamed from: c */
    public final int mo5082c() {
        switch (this.f9060a) {
            case 0:
                return ((AbstractC2747L) this.f9061b).m5083P();
            default:
                return ((C2974r) this.f9061b).getRoot().f9310D.f9417r.f8985i;
        }
    }
}
