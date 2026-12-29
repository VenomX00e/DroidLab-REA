package p048J3;

import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p179o3.InterfaceC2667d;

/* JADX INFO: renamed from: J3.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0961x implements InterfaceC2542c, InterfaceC2667d {

    /* JADX INFO: renamed from: i */
    public final InterfaceC2542c f3706i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2547h f3707j;

    public C0961x(InterfaceC2542c interfaceC2542c, InterfaceC2547h interfaceC2547h) {
        this.f3706i = interfaceC2542c;
        this.f3707j = interfaceC2547h;
    }

    @Override // p179o3.InterfaceC2667d
    /* JADX INFO: renamed from: d */
    public final InterfaceC2667d mo1174d() {
        InterfaceC2542c interfaceC2542c = this.f3706i;
        if (interfaceC2542c instanceof InterfaceC2667d) {
            return (InterfaceC2667d) interfaceC2542c;
        }
        return null;
    }

    @Override // p171m3.InterfaceC2542c
    public final InterfaceC2547h getContext() {
        return this.f3707j;
    }

    @Override // p171m3.InterfaceC2542c
    public final void resumeWith(Object obj) {
        this.f3706i.resumeWith(obj);
    }
}
