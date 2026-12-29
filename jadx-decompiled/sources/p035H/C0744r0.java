package p035H;

import p029F3.InterfaceC0620v;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: H.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0744r0 implements InterfaceC0717e0, InterfaceC0620v {

    /* JADX INFO: renamed from: i */
    public final InterfaceC2547h f3028i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC0717e0 f3029j;

    public C0744r0(InterfaceC0717e0 interfaceC0717e0, InterfaceC2547h interfaceC2547h) {
        this.f3028i = interfaceC2547h;
        this.f3029j = interfaceC0717e0;
    }

    @Override // p035H.InterfaceC0706a1
    public final Object getValue() {
        return this.f3029j.getValue();
    }

    @Override // p029F3.InterfaceC0620v
    /* JADX INFO: renamed from: h */
    public final InterfaceC2547h mo1127h() {
        return this.f3028i;
    }

    @Override // p035H.InterfaceC0717e0
    public final void setValue(Object obj) {
        this.f3029j.setValue(obj);
    }
}
