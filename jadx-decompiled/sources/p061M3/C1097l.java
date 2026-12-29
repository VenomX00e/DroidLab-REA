package p061M3;

import p029F3.AbstractC0612r;
import p053K3.AbstractC0981a;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: M3.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1097l extends AbstractC0612r {

    /* JADX INFO: renamed from: k */
    public static final C1097l f4082k = new C1097l();

    @Override // p029F3.AbstractC0612r
    /* JADX INFO: renamed from: h */
    public final void mo1104h(InterfaceC2547h interfaceC2547h, Runnable runnable) {
        C1090e.f4070l.f4072k.m1982b(runnable, true, false);
    }

    @Override // p029F3.AbstractC0612r
    /* JADX INFO: renamed from: l */
    public final AbstractC0612r mo1193l(int i4) {
        AbstractC0981a.m1780a(i4);
        return i4 >= AbstractC1096k.f4079d ? this : super.mo1193l(i4);
    }

    @Override // p029F3.AbstractC0612r
    public final String toString() {
        return "Dispatchers.IO";
    }
}
