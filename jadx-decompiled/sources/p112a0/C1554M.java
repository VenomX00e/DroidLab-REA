package p112a0;

import android.graphics.Shader;
import p068O1.C1122A;

/* JADX INFO: renamed from: a0.M */
/* JADX INFO: loaded from: classes.dex */
public final class C1554M extends AbstractC1570n {

    /* JADX INFO: renamed from: e */
    public final long f5371e;

    public C1554M(long j4) {
        this.f5371e = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1554M) {
            return C1574r.m2987c(this.f5371e, ((C1554M) obj).f5371e);
        }
        return false;
    }

    @Override // p112a0.AbstractC1570n
    /* JADX INFO: renamed from: g */
    public final void mo2864g(float f, long j4, C1122A c1122a) {
        c1122a.m2006c(1.0f);
        long jM2986b = this.f5371e;
        if (f != 1.0f) {
            jM2986b = C1574r.m2986b(C1574r.m2988d(jM2986b) * f, jM2986b);
        }
        c1122a.m2008e(jM2986b);
        if (((Shader) c1122a.f4140c) != null) {
            c1122a.m2010g(null);
        }
    }

    public final int hashCode() {
        int i4 = C1574r.f5404h;
        return Long.hashCode(this.f5371e);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C1574r.m2993i(this.f5371e)) + ')';
    }
}
