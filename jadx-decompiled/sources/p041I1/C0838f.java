package p041I1;

import androidx.window.extensions.layout.WindowLayoutComponent;
import p022E1.C0407a;
import p027F1.AbstractC0462e;
import p051K1.C0969a;
import p051K1.C0971c;
import p051K1.C0972d;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: I1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0838f extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public static final C0838f f3273j = new C0838f(0);

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        WindowLayoutComponent windowLayoutComponentM1620a;
        try {
            ClassLoader classLoader = InterfaceC0840h.class.getClassLoader();
            C0837e c0837e = classLoader != null ? new C0837e(classLoader, new C0407a(classLoader)) : null;
            if (c0837e == null || (windowLayoutComponentM1620a = c0837e.m1620a()) == null) {
                return null;
            }
            AbstractC3284h.m5897d(classLoader, "loader");
            C0407a c0407a = new C0407a(classLoader);
            int iM1051a = AbstractC0462e.m1051a();
            if (iM1051a >= 2) {
                return new C0972d(windowLayoutComponentM1620a);
            }
            return iM1051a == 1 ? new C0971c(windowLayoutComponentM1620a, c0407a) : new C0969a();
        } catch (Throwable unused) {
            C0839g c0839g = C0839g.f3274a;
            return null;
        }
    }
}
