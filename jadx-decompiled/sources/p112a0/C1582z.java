package p112a0;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import java.util.List;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;
import p107Z.C1509f;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: a0.z */
/* JADX INFO: loaded from: classes.dex */
public final class C1582z extends AbstractC1550I {

    /* JADX INFO: renamed from: g */
    public final List f5413g;

    /* JADX INFO: renamed from: h */
    public final long f5414h;

    /* JADX INFO: renamed from: i */
    public final long f5415i;

    public C1582z(List list, long j4, long j5) {
        this.f5413g = list;
        this.f5414h = j4;
        this.f5415i = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1582z)) {
            return false;
        }
        C1582z c1582z = (C1582z) obj;
        return this.f5413g.equals(c1582z.f5413g) && C1506c.m2720b(this.f5414h, c1582z.f5414h) && C1506c.m2720b(this.f5415i, c1582z.f5415i);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + AbstractC1489d.m2663m(this.f5415i, AbstractC1489d.m2663m(this.f5414h, this.f5413g.hashCode() * 961, 31), 31);
    }

    public final String toString() {
        String str;
        long j4 = this.f5414h;
        String str2 = "";
        if (AbstractC2686a.m5174D(j4)) {
            str = "start=" + ((Object) C1506c.m2728j(j4)) + ", ";
        } else {
            str = "";
        }
        long j5 = this.f5415i;
        if (AbstractC2686a.m5174D(j5)) {
            str2 = "end=" + ((Object) C1506c.m2728j(j5)) + ", ";
        }
        return "LinearGradient(colors=" + this.f5413g + ", stops=null, " + str + str2 + "tileMode=Clamp)";
    }

    @Override // p112a0.AbstractC1550I
    /* JADX INFO: renamed from: x */
    public final Shader mo2857x(long j4) {
        long j5 = this.f5414h;
        float fM2739d = C1506c.m2722d(j5) == Float.POSITIVE_INFINITY ? C1509f.m2739d(j4) : C1506c.m2722d(j5);
        float fM2737b = C1506c.m2723e(j5) == Float.POSITIVE_INFINITY ? C1509f.m2737b(j4) : C1506c.m2723e(j5);
        long j6 = this.f5415i;
        float fM2739d2 = C1506c.m2722d(j6) == Float.POSITIVE_INFINITY ? C1509f.m2739d(j4) : C1506c.m2722d(j6);
        float fM2737b2 = C1506c.m2723e(j6) == Float.POSITIVE_INFINITY ? C1509f.m2737b(j4) : C1506c.m2723e(j6);
        long jM5193e = AbstractC2686a.m5193e(fM2739d, fM2737b);
        long jM5193e2 = AbstractC2686a.m5193e(fM2739d2, fM2737b2);
        List list = this.f5413g;
        AbstractC1570n.m2981v(list);
        float fM2722d = C1506c.m2722d(jM5193e);
        float fM2723e = C1506c.m2723e(jM5193e);
        float fM2722d2 = C1506c.m2722d(jM5193e2);
        float fM2723e2 = C1506c.m2723e(jM5193e2);
        int size = list.size();
        int[] iArr = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr[i4] = AbstractC1570n.m2977r(((C1574r) list.get(i4)).f5405a);
        }
        return new LinearGradient(fM2722d, fM2723e, fM2722d2, fM2723e2, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }
}
