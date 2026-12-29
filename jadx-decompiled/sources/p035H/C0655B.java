package p035H;

import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: H.B */
/* JADX INFO: loaded from: classes.dex */
public final class C0655B extends AbstractC0746s0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f2721b = 0;

    /* JADX INFO: renamed from: c */
    public final Object f2722c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0655B(InterfaceC3202a interfaceC3202a) {
        super(interfaceC3202a);
        C0702Z c0702z = C0702Z.f2914n;
        this.f2722c = c0702z;
    }

    @Override // p035H.AbstractC0746s0
    /* JADX INFO: renamed from: a */
    public final C0748t0 mo1258a(Object obj) {
        switch (this.f2721b) {
            case 0:
                return new C0748t0(this, obj, obj == null, null, true);
            default:
                return new C0748t0(this, obj, obj == null, (InterfaceC0687R0) this.f2722c, true);
        }
    }

    @Override // p035H.AbstractC0746s0
    /* JADX INFO: renamed from: b */
    public InterfaceC0715d1 mo1259b() {
        switch (this.f2721b) {
            case 0:
                return (C0657C) this.f2722c;
            default:
                return super.mo1259b();
        }
    }

    public C0655B() {
        super(C0704a.f2920l);
        this.f2722c = new C0657C();
    }
}
