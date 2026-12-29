package p041I1;

import p038H3.C0784q;
import p038H3.InterfaceC0785r;
import p069O2.C1176m;
import p108Z0.InterfaceC1510a;

/* JADX INFO: renamed from: I1.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0841i implements InterfaceC1510a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3278a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3279b;

    public /* synthetic */ C0841i(int i4, Object obj) {
        this.f3278a = i4;
        this.f3279b = obj;
    }

    @Override // p108Z0.InterfaceC1510a
    public final void accept(Object obj) {
        switch (this.f3278a) {
            case 0:
                ((C0784q) ((InterfaceC0785r) this.f3279b)).mo1552q((C0843k) obj);
                break;
            default:
                ((C1176m) this.f3279b).setWindowInfoListenerDisplayFeatures((C0843k) obj);
                break;
        }
    }
}
