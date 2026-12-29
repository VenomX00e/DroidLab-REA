package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import p005B.AbstractC0025a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1943h0 {
    protected int zza;

    /* JADX INFO: renamed from: a */
    public final byte[] m3986a() {
        try {
            AbstractC1985v0 abstractC1985v0 = (AbstractC1985v0) this;
            int iM4055e = abstractC1985v0.m4055e();
            byte[] bArr = new byte[iM4055e];
            C1964o0 c1964o0 = new C1964o0(bArr, iM4055e);
            InterfaceC1904R0 interfaceC1904R0M3872a = C1899O0.f6595c.m3872a(abstractC1985v0.getClass());
            C1879G0 c1879g0 = c1964o0.f6688e;
            if (c1879g0 == null) {
                c1879g0 = new C1879G0(c1964o0);
            }
            interfaceC1904R0M3872a.mo3851c(abstractC1985v0, c1879g0);
            if (iM4055e - c1964o0.f6691h == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            throw new RuntimeException(AbstractC0025a.m48j("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo3987b(InterfaceC1904R0 interfaceC1904R0);
}
