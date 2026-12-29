package p112a0;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.List;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: a0.F */
/* JADX INFO: loaded from: classes.dex */
public final class C1547F extends AbstractC1550I {

    /* JADX INFO: renamed from: g */
    public final List f5337g;

    /* JADX INFO: renamed from: h */
    public final long f5338h;

    /* JADX INFO: renamed from: i */
    public final float f5339i;

    public C1547F(List list, long j4, float f) {
        this.f5337g = list;
        this.f5338h = j4;
        this.f5339i = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1547F)) {
            return false;
        }
        C1547F c1547f = (C1547F) obj;
        return this.f5337g.equals(c1547f.f5337g) && C1506c.m2720b(this.f5338h, c1547f.f5338h) && this.f5339i == c1547f.f5339i;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + AbstractC1489d.m2658h(this.f5339i, AbstractC1489d.m2663m(this.f5338h, this.f5337g.hashCode() * 961, 31), 31);
    }

    public final String toString() {
        String str;
        long j4 = this.f5338h;
        String str2 = "";
        if ((9223372034707292159L & j4) != 9205357640488583168L) {
            str = "center=" + ((Object) C1506c.m2728j(j4)) + ", ";
        } else {
            str = "";
        }
        float f = this.f5339i;
        if (!Float.isInfinite(f) && !Float.isNaN(f)) {
            str2 = "radius=" + f + ", ";
        }
        return "RadialGradient(colors=" + this.f5337g + ", stops=null, " + str + str2 + "tileMode=Clamp)";
    }

    @Override // p112a0.AbstractC1550I
    /* JADX INFO: renamed from: x */
    public final Shader mo2857x(long j4) {
        float fM2739d;
        float fM2737b;
        long j5 = this.f5338h;
        if (AbstractC2686a.m5177G(j5)) {
            long jM2802H = AbstractC1541a.m2802H(j4);
            fM2739d = C1506c.m2722d(jM2802H);
            fM2737b = C1506c.m2723e(jM2802H);
        } else {
            fM2739d = C1506c.m2722d(j5) == Float.POSITIVE_INFINITY ? C1509f.m2739d(j4) : C1506c.m2722d(j5);
            fM2737b = C1506c.m2723e(j5) == Float.POSITIVE_INFINITY ? C1509f.m2737b(j4) : C1506c.m2723e(j5);
        }
        long jM5193e = AbstractC2686a.m5193e(fM2739d, fM2737b);
        float fM2738c = this.f5339i;
        if (fM2738c == Float.POSITIVE_INFINITY) {
            fM2738c = C1509f.m2738c(j4) / 2;
        }
        float f = fM2738c;
        List list = this.f5337g;
        AbstractC1570n.m2981v(list);
        float fM2722d = C1506c.m2722d(jM5193e);
        float fM2723e = C1506c.m2723e(jM5193e);
        int size = list.size();
        int[] iArr = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr[i4] = AbstractC1570n.m2977r(((C1574r) list.get(i4)).f5405a);
        }
        return new RadialGradient(fM2722d, fM2723e, f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }
}
