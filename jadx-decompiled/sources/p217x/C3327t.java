package p217x;

import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0726i0;
import p035H.C0732l0;

/* JADX INFO: renamed from: x.t */
/* JADX INFO: loaded from: classes.dex */
public final class C3327t {

    /* JADX INFO: renamed from: a */
    public final Object f11248a;

    /* JADX INFO: renamed from: b */
    public final C3328u f11249b;

    /* JADX INFO: renamed from: c */
    public final C0726i0 f11250c = C0713d.m1368F(-1);

    /* JADX INFO: renamed from: d */
    public final C0726i0 f11251d = C0713d.m1368F(0);

    /* JADX INFO: renamed from: e */
    public final C0732l0 f11252e;

    /* JADX INFO: renamed from: f */
    public final C0732l0 f11253f;

    public C3327t(Object obj, C3328u c3328u) {
        this.f11248a = obj;
        this.f11249b = c3328u;
        C0702Z c0702z = C0702Z.f2914n;
        this.f11252e = C0713d.m1369G(null, c0702z);
        this.f11253f = C0713d.m1369G(null, c0702z);
    }

    /* JADX INFO: renamed from: a */
    public final C3327t m5926a() {
        C0726i0 c0726i0 = this.f11251d;
        if (c0726i0.m1412g() == 0) {
            this.f11249b.f11254i.add(this);
            C3327t c3327t = (C3327t) this.f11253f.getValue();
            if (c3327t != null) {
                c3327t.m5926a();
            } else {
                c3327t = null;
            }
            this.f11252e.setValue(c3327t);
        }
        c0726i0.m1413h(c0726i0.m1412g() + 1);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m5927b() {
        C0726i0 c0726i0 = this.f11251d;
        if (c0726i0.m1412g() <= 0) {
            throw new IllegalStateException("Release should only be called once");
        }
        c0726i0.m1413h(c0726i0.m1412g() - 1);
        if (c0726i0.m1412g() == 0) {
            this.f11249b.f11254i.remove(this);
            C0732l0 c0732l0 = this.f11252e;
            C3327t c3327t = (C3327t) c0732l0.getValue();
            if (c3327t != null) {
                c3327t.m5927b();
            }
            c0732l0.setValue(null);
        }
    }
}
