package p177o0;

/* JADX INFO: renamed from: o0.N */
/* JADX INFO: loaded from: classes.dex */
public final class C2631N {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2634Q f9000a;

    /* JADX INFO: renamed from: b */
    public C2654t f9001b;

    /* JADX INFO: renamed from: c */
    public final C2630M f9002c = new C2630M(this, 2);

    /* JADX INFO: renamed from: d */
    public final C2630M f9003d = new C2630M(this, 0);

    /* JADX INFO: renamed from: e */
    public final C2630M f9004e = new C2630M(this, 1);

    public C2631N(InterfaceC2634Q interfaceC2634Q) {
        this.f9000a = interfaceC2634Q;
    }

    /* JADX INFO: renamed from: a */
    public final C2654t m5093a() {
        C2654t c2654t = this.f9001b;
        if (c2654t != null) {
            return c2654t;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }
}
