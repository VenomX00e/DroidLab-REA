package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.O0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1899O0 {

    /* JADX INFO: renamed from: c */
    public static final C1899O0 f6595c = new C1899O0();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f6597b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C1879G0 f6596a = new C1879G0();

    /* JADX INFO: renamed from: a */
    public final InterfaceC1904R0 m3872a(Class cls) {
        InterfaceC1904R0 interfaceC1904R0M3841u;
        Charset charset = AbstractC1861A0.f6498a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f6597b;
        InterfaceC1904R0 interfaceC1904R0 = (InterfaceC1904R0) concurrentHashMap.get(cls);
        if (interfaceC1904R0 != null) {
            return interfaceC1904R0;
        }
        C1879G0 c1879g0 = this.f6596a;
        c1879g0.getClass();
        C1979t0 c1979t0 = AbstractC1906S0.f6608a;
        AbstractC1985v0.class.isAssignableFrom(cls);
        C1903Q0 c1903q0Mo3828a = ((C1879G0) c1879g0.f6544a).mo3828a(cls);
        if ((c1903q0Mo3828a.f6605d & 2) == 2) {
            C1979t0 c1979t1 = AbstractC1906S0.f6608a;
            C1979t0 c1979t2 = AbstractC1970q0.f6694a;
            interfaceC1904R0M3841u = new C1895M0(c1979t1, c1903q0Mo3828a.f6602a);
        } else {
            int i4 = AbstractC1897N0.f6594a;
            int i5 = AbstractC1873E0.f6527a;
            C1979t0 c1979t3 = AbstractC1906S0.f6608a;
            C1979t0 c1979t4 = c1903q0Mo3828a.m3876a() + (-1) != 1 ? AbstractC1970q0.f6694a : null;
            int i6 = AbstractC1885I0.f6556a;
            interfaceC1904R0M3841u = C1893L0.m3841u(c1903q0Mo3828a, c1979t3, c1979t4);
        }
        InterfaceC1904R0 interfaceC1904R1 = (InterfaceC1904R0) concurrentHashMap.putIfAbsent(cls, interfaceC1904R0M3841u);
        return interfaceC1904R1 != null ? interfaceC1904R1 : interfaceC1904R0M3841u;
    }
}
