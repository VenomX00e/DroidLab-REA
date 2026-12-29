package p186q0;

import p103Y.InterfaceC1467i;
import p156j3.AbstractC2350m;

/* JADX INFO: renamed from: q0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2767d implements InterfaceC1467i {

    /* JADX INFO: renamed from: a */
    public static final C2767d f9517a = new C2767d();

    /* JADX INFO: renamed from: b */
    public static Boolean f9518b;

    @Override // p103Y.InterfaceC1467i
    /* JADX INFO: renamed from: a */
    public final boolean mo2594a() {
        Boolean bool = f9518b;
        if (bool != null) {
            return bool.booleanValue();
        }
        AbstractC2350m.m4567E("canFocus is read before it is written");
        throw null;
    }

    @Override // p103Y.InterfaceC1467i
    /* JADX INFO: renamed from: b */
    public final void mo2595b(boolean z4) {
        f9518b = Boolean.valueOf(z4);
    }
}
