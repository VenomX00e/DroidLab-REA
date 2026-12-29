package p160k2;

import p146h2.C2142a;
import p151i2.InterfaceC2230h;
import p215w2.C3272a;

/* JADX INFO: renamed from: k2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2422g implements InterfaceC2417b {

    /* JADX INFO: renamed from: b */
    public static C2422g f8404b;

    /* JADX INFO: renamed from: c */
    public static final C2423h f8405c = new C2423h(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a */
    public Object f8406a;

    public /* synthetic */ C2422g(Object obj) {
        this.f8406a = obj;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C2422g m4761b() {
        try {
            if (f8404b == null) {
                f8404b = new C2422g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8404b;
    }

    @Override // p160k2.InterfaceC2417b
    /* JADX INFO: renamed from: a */
    public void mo2083a(C2142a c2142a) {
        C3272a c3272a = (C3272a) this.f8406a;
        if (c2142a.f7402j == 0) {
            c3272a.mo3794k(null, c3272a.f6495w);
            return;
        }
        C2422g c2422g = c3272a.f6487o;
        if (c2422g != null) {
            ((InterfaceC2230h) c2422g.f8406a).mo4402c(c2142a);
        }
    }
}
