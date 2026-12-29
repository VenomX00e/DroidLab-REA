package p101X;

import p003A2.C0020c;
import p045J0.InterfaceC0906b;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: X.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1447c implements InterfaceC0906b {

    /* JADX INFO: renamed from: i */
    public InterfaceC1445a f5084i;

    /* JADX INFO: renamed from: j */
    public C0020c f5085j;

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f5084i.mo2543a().mo1705a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final C0020c m2548b(InterfaceC3204c interfaceC3204c) {
        C0020c c0020c = new C0020c(20, false);
        c0020c.f43j = (AbstractC3285i) interfaceC3204c;
        this.f5085j = c0020c;
        return c0020c;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f5084i.mo2543a().mo1707k();
    }
}
