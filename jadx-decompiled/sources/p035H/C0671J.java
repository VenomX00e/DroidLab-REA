package p035H;

import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: H.J */
/* JADX INFO: loaded from: classes.dex */
public final class C0671J implements InterfaceC0664F0 {

    /* JADX INFO: renamed from: i */
    public final InterfaceC3204c f2796i;

    /* JADX INFO: renamed from: j */
    public InterfaceC0673K f2797j;

    public C0671J(InterfaceC3204c interfaceC3204c) {
        this.f2796i = interfaceC3204c;
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: a */
    public final void mo1255a() {
        this.f2797j = (InterfaceC0673K) this.f2796i.mo64h(C0713d.f2933h);
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: b */
    public final void mo1256b() {
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: c */
    public final void mo1257c() {
        InterfaceC0673K interfaceC0673K = this.f2797j;
        if (interfaceC0673K != null) {
            interfaceC0673K.mo1308a();
        }
        this.f2797j = null;
    }
}
