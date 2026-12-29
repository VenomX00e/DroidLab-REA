package p222y;

import p190r.InterfaceC2870l;
import p199t.InterfaceC3100d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y.n */
/* JADX INFO: loaded from: classes.dex */
public final class C3369n implements InterfaceC3100d {

    /* JADX INFO: renamed from: b */
    public final C3359d f11382b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3100d f11383c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC2870l f11384d;

    public C3369n(C3359d c3359d, InterfaceC3100d interfaceC3100d) {
        this.f11382b = c3359d;
        this.f11383c = interfaceC3100d;
        this.f11384d = interfaceC3100d.mo5753b();
    }

    @Override // p199t.InterfaceC3100d
    /* JADX INFO: renamed from: a */
    public final float mo5752a(float f, float f4, float f5) {
        float fMo5752a = this.f11383c.mo5752a(f, f4, f5);
        C3359d c3359d = this.f11382b;
        if (fMo5752a == 0.0f) {
            int i4 = c3359d.f11292e;
            if (i4 == 0) {
                return 0.0f;
            }
            float fM5942k = i4 * (-1.0f);
            if (((Boolean) c3359d.f11286E.getValue()).booleanValue()) {
                fM5942k += c3359d.m5942k();
            }
            return AbstractC3457a.m6058o(fM5942k, -f5, f5);
        }
        float fM5942k2 = c3359d.f11292e * (-1);
        while (fMo5752a > 0.0f && fM5942k2 < fMo5752a) {
            fM5942k2 += c3359d.m5942k();
        }
        while (fMo5752a < 0.0f && fM5942k2 > fMo5752a) {
            fM5942k2 -= c3359d.m5942k();
        }
        return fM5942k2;
    }

    @Override // p199t.InterfaceC3100d
    /* JADX INFO: renamed from: b */
    public final InterfaceC2870l mo5753b() {
        return this.f11384d;
    }
}
