package p008B2;

import p225y2.C3451b;
import p225y2.C3452c;
import p225y2.InterfaceC3456g;

/* JADX INFO: renamed from: B2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0040h implements InterfaceC3456g {

    /* JADX INFO: renamed from: a */
    public boolean f101a = false;

    /* JADX INFO: renamed from: b */
    public boolean f102b = false;

    /* JADX INFO: renamed from: c */
    public C3452c f103c;

    /* JADX INFO: renamed from: d */
    public final C0037e f104d;

    public C0040h(C0037e c0037e) {
        this.f104d = c0037e;
    }

    @Override // p225y2.InterfaceC3456g
    /* JADX INFO: renamed from: c */
    public final InterfaceC3456g mo32c(String str) {
        if (this.f101a) {
            throw new C3451b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f101a = true;
        this.f104d.m78d(this.f103c, str, this.f102b);
        return this;
    }

    @Override // p225y2.InterfaceC3456g
    /* JADX INFO: renamed from: d */
    public final InterfaceC3456g mo33d(boolean z4) {
        if (this.f101a) {
            throw new C3451b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f101a = true;
        this.f104d.m77c(this.f103c, z4 ? 1 : 0, this.f102b);
        return this;
    }
}
