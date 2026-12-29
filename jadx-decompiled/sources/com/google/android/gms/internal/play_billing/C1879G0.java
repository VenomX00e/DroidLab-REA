package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C1711k;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.G0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1879G0 implements InterfaceC1888J0 {

    /* JADX INFO: renamed from: b */
    public static final C1979t0 f6543b = new C1979t0(3);

    /* JADX INFO: renamed from: a */
    public final Object f6544a;

    public C1879G0(InterfaceC1888J0... interfaceC1888J0Arr) {
        this.f6544a = interfaceC1888J0Arr;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1888J0
    /* JADX INFO: renamed from: a */
    public C1903Q0 mo3828a(Class cls) {
        for (int i4 = 0; i4 < 2; i4++) {
            InterfaceC1888J0 interfaceC1888J0 = ((InterfaceC1888J0[]) this.f6544a)[i4];
            if (interfaceC1888J0.mo3829b(cls)) {
                return interfaceC1888J0.mo3828a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1888J0
    /* JADX INFO: renamed from: b */
    public boolean mo3829b(Class cls) {
        for (int i4 = 0; i4 < 2; i4++) {
            if (((InterfaceC1888J0[]) this.f6544a)[i4].mo3829b(cls)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m3830c(int i4, Object obj, InterfaceC1904R0 interfaceC1904R0) throws C1711k {
        C1964o0 c1964o0 = (C1964o0) this.f6544a;
        c1964o0.m4028h0(i4, 3);
        interfaceC1904R0.mo3851c((AbstractC1943h0) obj, c1964o0.f6688e);
        c1964o0.m4028h0(i4, 4);
    }

    /* JADX INFO: renamed from: d */
    public void m3831d(int i4, Object obj, InterfaceC1904R0 interfaceC1904R0) throws C1711k {
        AbstractC1943h0 abstractC1943h0 = (AbstractC1943h0) obj;
        C1964o0 c1964o0 = (C1964o0) this.f6544a;
        c1964o0.m4030j0((i4 << 3) | 2);
        c1964o0.m4030j0(abstractC1943h0.mo3987b(interfaceC1904R0));
        interfaceC1904R0.mo3851c(abstractC1943h0, c1964o0.f6688e);
    }

    public C1879G0() {
        C1899O0 c1899o0 = C1899O0.f6595c;
        C1879G0 c1879g0 = new C1879G0(C1979t0.f6713b, f6543b);
        Charset charset = AbstractC1861A0.f6498a;
        this.f6544a = c1879g0;
    }

    public C1879G0(C1964o0 c1964o0) {
        Charset charset = AbstractC1861A0.f6498a;
        this.f6544a = c1964o0;
        c1964o0.f6688e = this;
    }
}
