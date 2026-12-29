package p113a1;

import android.os.Build;
import android.view.View;
import java.util.Objects;
import p088T0.C1369c;

/* JADX INFO: renamed from: a1.T */
/* JADX INFO: loaded from: classes.dex */
public class C1601T {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f5445b = 0;

    /* JADX INFO: renamed from: a */
    public final C1603V f5446a;

    static {
        AbstractC1594L c1592j;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            c1592j = new C1593K();
        } else {
            c1592j = i4 >= 29 ? new C1592J() : new C1591I();
        }
        c1592j.mo3012b().f5447a.mo3033a().f5447a.mo3028b().f5447a.mo3029c();
    }

    public C1601T(C1603V c1603v) {
        this.f5446a = c1603v;
    }

    /* JADX INFO: renamed from: a */
    public C1603V mo3033a() {
        return this.f5446a;
    }

    /* JADX INFO: renamed from: b */
    public C1603V mo3028b() {
        return this.f5446a;
    }

    /* JADX INFO: renamed from: c */
    public C1603V mo3029c() {
        return this.f5446a;
    }

    /* JADX INFO: renamed from: d */
    public void mo3019d(View view) {
    }

    /* JADX INFO: renamed from: e */
    public C1611e mo3034e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1601T)) {
            return false;
        }
        C1601T c1601t = (C1601T) obj;
        return mo3021l() == c1601t.mo3021l() && mo3031k() == c1601t.mo3031k() && Objects.equals(mo3020i(), c1601t.mo3020i()) && Objects.equals(mo3030g(), c1601t.mo3030g()) && Objects.equals(mo3034e(), c1601t.mo3034e());
    }

    /* JADX INFO: renamed from: f */
    public C1369c mo3065f() {
        return mo3020i();
    }

    /* JADX INFO: renamed from: g */
    public C1369c mo3030g() {
        return C1369c.f4917e;
    }

    /* JADX INFO: renamed from: h */
    public C1369c mo3066h() {
        return mo3020i();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(mo3021l()), Boolean.valueOf(mo3031k()), mo3020i(), mo3030g(), mo3034e());
    }

    /* JADX INFO: renamed from: i */
    public C1369c mo3020i() {
        return C1369c.f4917e;
    }

    /* JADX INFO: renamed from: j */
    public C1369c mo3067j() {
        return mo3020i();
    }

    /* JADX INFO: renamed from: k */
    public boolean mo3031k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo3021l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo3022m(int i4) {
        return true;
    }

    /* JADX INFO: renamed from: n */
    public void mo3023n(C1369c[] c1369cArr) {
    }

    /* JADX INFO: renamed from: o */
    public void mo3024o(C1603V c1603v) {
    }

    /* JADX INFO: renamed from: p */
    public void mo3032p(C1369c c1369c) {
    }
}
