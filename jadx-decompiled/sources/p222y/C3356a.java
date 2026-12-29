package p222y;

import java.util.concurrent.CancellationException;
import p035H.C0724h0;
import p045J0.C0918n;
import p068O1.C1142f;
import p107Z.C1506c;
import p154j0.InterfaceC2310a;
import p171m3.InterfaceC2542c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3356a implements InterfaceC2310a {

    /* JADX INFO: renamed from: i */
    public final C3359d f11331i;

    public C3356a(C3359d c3359d) {
        this.f11331i = c3359d;
    }

    @Override // p154j0.InterfaceC2310a
    /* JADX INFO: renamed from: W */
    public final long mo1239W(long j4, long j5, int i4) {
        if (i4 != 2 || C1506c.m2722d(j5) == 0.0f) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // p154j0.InterfaceC2310a
    /* JADX INFO: renamed from: d */
    public final Object mo1242d(long j4, long j5, InterfaceC2542c interfaceC2542c) {
        return new C0918n(C0918n.m1727a(j5, 0.0f, 0.0f, 1));
    }

    @Override // p154j0.InterfaceC2310a
    /* JADX INFO: renamed from: j */
    public final long mo4483j(long j4, int i4) {
        C3359d c3359d = this.f11331i;
        C1142f c1142f = c3359d.f11290c;
        if (i4 != 1 || Math.abs(((C0724h0) c1142f.f4259d).m1410g()) <= 1.0E-6d) {
            return 0L;
        }
        float fM1410g = ((C0724h0) c1142f.f4259d).m1410g() * c3359d.m5941j();
        float f = ((c3359d.m5939h().f11419b + c3359d.m5939h().f11420c) * (-Math.signum(((C0724h0) c1142f.f4259d).m1410g()))) + fM1410g;
        if (((C0724h0) c1142f.f4259d).m1410g() > 0.0f) {
            f = fM1410g;
            fM1410g = f;
        }
        return (((long) Float.floatToRawIntBits(-c3359d.f11297j.m2239e(-AbstractC3457a.m6058o(C1506c.m2722d(j4), fM1410g, f)))) << 32) | (((long) Float.floatToRawIntBits(C1506c.m2723e(j4))) & 4294967295L);
    }
}
