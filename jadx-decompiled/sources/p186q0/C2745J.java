package p186q0;

import java.util.Map;
import p177o0.InterfaceC2659y;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: q0.J */
/* JADX INFO: loaded from: classes.dex */
public final class C2745J implements InterfaceC2659y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9421a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f9422b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f9423c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC3204c f9424d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC2747L f9425e;

    public C2745J(int i4, int i5, Map map, InterfaceC3204c interfaceC3204c, AbstractC2747L abstractC2747L) {
        this.f9421a = i4;
        this.f9422b = i5;
        this.f9423c = map;
        this.f9424d = interfaceC3204c;
        this.f9425e = abstractC2747L;
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: b */
    public final Map mo5112b() {
        return this.f9423c;
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: c */
    public final void mo5113c() {
        this.f9424d.mo64h(this.f9425e.f9429p);
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: d */
    public final InterfaceC3204c mo5114d() {
        return null;
    }

    @Override // p177o0.InterfaceC2659y
    public final int getHeight() {
        return this.f9422b;
    }

    @Override // p177o0.InterfaceC2659y
    public final int getWidth() {
        return this.f9421a;
    }
}
