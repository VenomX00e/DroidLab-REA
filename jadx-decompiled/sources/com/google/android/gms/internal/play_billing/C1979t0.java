package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1979t0 implements InterfaceC1888J0 {

    /* JADX INFO: renamed from: b */
    public static final C1979t0 f6713b = new C1979t0(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6714a;

    public /* synthetic */ C1979t0(int i4) {
        this.f6714a = i4;
    }

    /* JADX INFO: renamed from: c */
    public static final C1882H0 m4043c(Object obj, Object obj2) {
        C1882H0 c1882h0 = (C1882H0) obj;
        C1882H0 c1882h1 = (C1882H0) obj2;
        if (!c1882h1.isEmpty()) {
            if (!c1882h0.f6554i) {
                if (c1882h0.isEmpty()) {
                    c1882h0 = new C1882H0();
                } else {
                    C1882H0 c1882h2 = new C1882H0(c1882h0);
                    c1882h2.f6554i = true;
                    c1882h0 = c1882h2;
                }
            }
            c1882h0.m3834b();
            if (!c1882h1.isEmpty()) {
                c1882h0.putAll(c1882h1);
            }
        }
        return c1882h0;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1888J0
    /* JADX INFO: renamed from: a */
    public C1903Q0 mo3828a(Class cls) {
        switch (this.f6714a) {
            case 0:
                if (!AbstractC1985v0.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C1903Q0) AbstractC1985v0.m4052h(cls.asSubclass(AbstractC1985v0.class)).mo3806d(3);
                } catch (Exception e2) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e2);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1888J0
    /* JADX INFO: renamed from: b */
    public boolean mo3829b(Class cls) {
        switch (this.f6714a) {
            case 0:
                return AbstractC1985v0.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
