package p118b0;

import java.util.Arrays;
import p112a0.AbstractC1570n;
import p112a0.C1574r;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1812f extends C1813g {

    /* JADX INFO: renamed from: e */
    public final C1823q f6348e;

    /* JADX INFO: renamed from: f */
    public final C1823q f6349f;

    /* JADX INFO: renamed from: g */
    public final float[] f6350g;

    public C1812f(C1823q c1823q, C1823q c1823q2) {
        float[] fArrM3703h;
        super(c1823q2, c1823q, c1823q2, null);
        this.f6348e = c1823q;
        this.f6349f = c1823q2;
        float[] fArr = C1807a.f6317b.f6318a;
        C1825s c1825s = c1823q.f6375d;
        float[] fArrM3703h2 = c1823q.f6380i;
        C1825s c1825s2 = c1823q2.f6375d;
        float[] fArrM3702g = c1823q2.f6381j;
        if (AbstractC1816j.m3699d(c1825s, c1825s2)) {
            fArrM3703h = AbstractC1816j.m3703h(fArrM3702g, fArrM3703h2);
        } else {
            float[] fArrM3705a = c1825s.m3705a();
            float[] fArrM3705a2 = c1825s2.m3705a();
            C1825s c1825s3 = AbstractC1816j.f6357b;
            boolean zM3699d = AbstractC1816j.m3699d(c1825s, c1825s3);
            float[] fArr2 = AbstractC1816j.f6360e;
            if (!zM3699d) {
                float[] fArrCopyOf = Arrays.copyOf(fArr2, 3);
                AbstractC3284h.m5897d(fArrCopyOf, "copyOf(this, size)");
                fArrM3703h2 = AbstractC1816j.m3703h(AbstractC1816j.m3698c(fArr, fArrM3705a, fArrCopyOf), fArrM3703h2);
            }
            if (!AbstractC1816j.m3699d(c1825s2, c1825s3)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr2, 3);
                AbstractC3284h.m5897d(fArrCopyOf2, "copyOf(this, size)");
                fArrM3702g = AbstractC1816j.m3702g(AbstractC1816j.m3703h(AbstractC1816j.m3698c(fArr, fArrM3705a2, fArrCopyOf2), c1823q2.f6380i));
            }
            fArrM3703h = AbstractC1816j.m3703h(fArrM3702g, fArrM3703h2);
        }
        this.f6350g = fArrM3703h;
    }

    @Override // p118b0.C1813g
    /* JADX INFO: renamed from: a */
    public final long mo3695a(long j4) {
        float fM2992h = C1574r.m2992h(j4);
        float fM2991g = C1574r.m2991g(j4);
        float fM2989e = C1574r.m2989e(j4);
        float fM2988d = C1574r.m2988d(j4);
        C1819m c1819m = this.f6348e.f6387p;
        float fMo2245b = (float) c1819m.mo2245b(fM2992h);
        float fMo2245b2 = (float) c1819m.mo2245b(fM2991g);
        float fMo2245b3 = (float) c1819m.mo2245b(fM2989e);
        float[] fArr = this.f6350g;
        float f = (fArr[6] * fMo2245b3) + (fArr[3] * fMo2245b2) + (fArr[0] * fMo2245b);
        float f4 = (fArr[7] * fMo2245b3) + (fArr[4] * fMo2245b2) + (fArr[1] * fMo2245b);
        float f5 = (fArr[8] * fMo2245b3) + (fArr[5] * fMo2245b2) + (fArr[2] * fMo2245b);
        C1823q c1823q = this.f6349f;
        float fMo2245b4 = (float) c1823q.f6384m.mo2245b(f);
        C1819m c1819m2 = c1823q.f6384m;
        return AbstractC1570n.m2961a(fMo2245b4, (float) c1819m2.mo2245b(f4), (float) c1819m2.mo2245b(f5), fM2988d, c1823q);
    }
}
