package p052K2;

import java.util.ArrayDeque;
import p008B2.C0039g;

/* JADX INFO: renamed from: K2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0975a {

    /* JADX INFO: renamed from: a */
    public final C0977c f3733a = new C0977c();

    /* JADX INFO: renamed from: b */
    public final C0039g f3734b = new C0039g(6);

    /* JADX INFO: renamed from: c */
    public final C0979e f3735c;

    /* JADX INFO: renamed from: d */
    public final C0978d f3736d;

    /* JADX INFO: renamed from: e */
    public final C0976b f3737e;

    /* JADX INFO: renamed from: f */
    public final C0976b f3738f;

    /* JADX INFO: renamed from: g */
    public final ArrayDeque f3739g;

    /* JADX INFO: renamed from: h */
    public final ArrayDeque f3740h;

    /* JADX INFO: renamed from: i */
    public long f3741i;

    /* JADX INFO: renamed from: j */
    public int f3742j;

    public C0975a(float f) {
        C0979e c0979e = new C0979e();
        c0979e.f3758a = 1.0f;
        this.f3735c = c0979e;
        C0978d c0978d = new C0978d();
        c0978d.f3755a = 1.0f;
        this.f3736d = c0978d;
        C0976b c0976b = new C0976b();
        this.f3737e = c0976b;
        C0976b c0976b2 = new C0976b();
        this.f3738f = c0976b2;
        this.f3739g = new ArrayDeque();
        this.f3740h = new ArrayDeque();
        c0979e.f3758a = 0.2f;
        c0978d.f3755a = 0.2f;
        c0976b.f3746d = 0.05f;
        c0976b.f3748f = 64;
        c0976b2.f3748f = 64;
        m1773a();
        this.f3737e.f3746d = f;
        this.f3738f.f3746d = f;
    }

    /* JADX INFO: renamed from: a */
    public final void m1773a() {
        this.f3739g.clear();
        this.f3740h.clear();
        C0976b c0976b = this.f3737e;
        c0976b.f3743a = 0.0f;
        c0976b.f3744b = 0.0f;
        c0976b.f3745c = -1;
        C0976b c0976b2 = this.f3738f;
        c0976b2.f3743a = 0.0f;
        c0976b2.f3744b = 0.0f;
        c0976b2.f3745c = -1;
        this.f3741i = 0L;
        this.f3742j = 0;
    }
}
