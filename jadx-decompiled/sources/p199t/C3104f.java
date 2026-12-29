package p199t;

import p190r.AbstractC2854d;
import p190r.C2869k0;
import p190r.C2885u;
import p190r.InterfaceC2870l;

/* JADX INFO: renamed from: t.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3104f implements InterfaceC3100d {

    /* JADX INFO: renamed from: b */
    public final C2869k0 f10632b = AbstractC2854d.m5487n(125, 2, new C2885u(0.25f, 0.1f, 0.25f));

    @Override // p199t.InterfaceC3100d
    /* JADX INFO: renamed from: a */
    public final float mo5752a(float f, float f4, float f5) {
        float fAbs = Math.abs((f4 + f) - f);
        float f6 = (0.3f * f5) - (0.0f * fAbs);
        float f7 = f5 - f6;
        if ((fAbs <= f5) && f7 < fAbs) {
            f6 = f5 - fAbs;
        }
        return f - f6;
    }

    @Override // p199t.InterfaceC3100d
    /* JADX INFO: renamed from: b */
    public final InterfaceC2870l mo5753b() {
        return this.f10632b;
    }
}
