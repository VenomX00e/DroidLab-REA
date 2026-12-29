package p190r;

import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p035H.InterfaceC0706a1;

/* JADX INFO: renamed from: r.E */
/* JADX INFO: loaded from: classes.dex */
public final class C2827E implements InterfaceC0706a1 {

    /* JADX INFO: renamed from: i */
    public Float f9635i;

    /* JADX INFO: renamed from: j */
    public Float f9636j;

    /* JADX INFO: renamed from: k */
    public final C0732l0 f9637k;

    /* JADX INFO: renamed from: l */
    public C2845X f9638l;

    /* JADX INFO: renamed from: m */
    public boolean f9639m;

    /* JADX INFO: renamed from: n */
    public boolean f9640n;

    /* JADX INFO: renamed from: o */
    public long f9641o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2831I f9642p;

    public C2827E(C2831I c2831i, Float f, Float f4, C2826D c2826d) {
        C2871l0 c2871l0 = AbstractC2873m0.f9837a;
        this.f9642p = c2831i;
        this.f9635i = f;
        this.f9636j = f4;
        this.f9637k = C0713d.m1369G(f, C0702Z.f2914n);
        this.f9638l = new C2845X(c2826d, c2871l0, this.f9635i, this.f9636j, null);
    }

    @Override // p035H.InterfaceC0706a1
    public final Object getValue() {
        return this.f9637k.getValue();
    }
}
