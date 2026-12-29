package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.F */
/* JADX INFO: loaded from: classes.dex */
public final class C1671F {

    /* JADX INFO: renamed from: b */
    public static final C1727s f5903b = new C1727s(1);

    /* JADX INFO: renamed from: a */
    public final Object f5904a;

    public C1671F(C1713l c1713l) {
        AbstractC1734x.m3559a(c1713l, "output");
        this.f5904a = c1713l;
        c1713l.f6011b = this;
    }

    /* JADX INFO: renamed from: a */
    public void m3330a(int i4, Object obj, InterfaceC1688X interfaceC1688X) {
        C1713l c1713l = (C1713l) this.f5904a;
        c1713l.m3524J0(i4, 3);
        interfaceC1688X.mo3357b((AbstractC1691a) obj, c1713l.f6011b);
        c1713l.m3524J0(i4, 4);
    }

    public C1671F() {
        InterfaceC1677L interfaceC1677L;
        C1685U c1685u = C1685U.f5935c;
        try {
            interfaceC1677L = (InterfaceC1677L) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            interfaceC1677L = f5903b;
        }
        InterfaceC1677L[] interfaceC1677LArr = {C1727s.f6031b, interfaceC1677L};
        C1670E c1670e = new C1670E();
        c1670e.f5902a = interfaceC1677LArr;
        Charset charset = AbstractC1734x.f6052a;
        this.f5904a = c1670e;
    }
}
