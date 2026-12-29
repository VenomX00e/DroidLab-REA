package p212w;

import p087T.AbstractC1363k;
import p186q0.InterfaceC2778i0;

/* JADX INFO: renamed from: w.u */
/* JADX INFO: loaded from: classes.dex */
public final class C3234u extends AbstractC1363k implements InterfaceC2778i0 {

    /* JADX INFO: renamed from: v */
    public float f10979v;

    /* JADX INFO: renamed from: w */
    public boolean f10980w;

    @Override // p186q0.InterfaceC2778i0
    /* JADX INFO: renamed from: f0 */
    public final Object mo5409f0(Object obj) {
        C3239z c3239z = obj instanceof C3239z ? (C3239z) obj : null;
        if (c3239z == null) {
            c3239z = new C3239z();
            c3239z.f10992a = 0.0f;
            c3239z.f10993b = true;
        }
        c3239z.f10992a = this.f10979v;
        c3239z.f10993b = this.f10980w;
        return c3239z;
    }
}
