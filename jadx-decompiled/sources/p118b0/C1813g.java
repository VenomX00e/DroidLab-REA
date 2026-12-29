package p118b0;

import p112a0.C1574r;

/* JADX INFO: renamed from: b0.g */
/* JADX INFO: loaded from: classes.dex */
public class C1813g {

    /* JADX INFO: renamed from: a */
    public final AbstractC1809c f6351a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1809c f6352b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1809c f6353c;

    /* JADX INFO: renamed from: d */
    public final float[] f6354d;

    public C1813g(AbstractC1809c abstractC1809c, AbstractC1809c abstractC1809c2, AbstractC1809c abstractC1809c3, float[] fArr) {
        this.f6351a = abstractC1809c;
        this.f6352b = abstractC1809c2;
        this.f6353c = abstractC1809c3;
        this.f6354d = fArr;
    }

    /* JADX INFO: renamed from: a */
    public long mo3695a(long j4) {
        float fM2992h = C1574r.m2992h(j4);
        float fM2991g = C1574r.m2991g(j4);
        float fM2989e = C1574r.m2989e(j4);
        float fM2988d = C1574r.m2988d(j4);
        AbstractC1809c abstractC1809c = this.f6352b;
        long jMo3692d = abstractC1809c.mo3692d(fM2992h, fM2991g, fM2989e);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo3692d >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo3692d & 4294967295L));
        float fMo3693e = abstractC1809c.mo3693e(fM2992h, fM2991g, fM2989e);
        float[] fArr = this.f6354d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fMo3693e *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f4 = fIntBitsToFloat2;
        return this.f6353c.mo3694f(f, f4, fMo3693e, fM2988d, this.f6351a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Illegal instructions before constructor call */
    public C1813g(AbstractC1809c abstractC1809c, AbstractC1809c abstractC1809c2, int i4) {
        float[] fArr;
        long j4 = abstractC1809c.f6325b;
        long j5 = AbstractC1808b.f6319a;
        AbstractC1809c abstractC1809cM3696a = AbstractC1808b.m3688a(j4, j5) ? AbstractC1816j.m3696a(abstractC1809c) : abstractC1809c;
        AbstractC1809c abstractC1809cM3696a2 = AbstractC1808b.m3688a(abstractC1809c2.f6325b, j5) ? AbstractC1816j.m3696a(abstractC1809c2) : abstractC1809c2;
        if (i4 == 3) {
            boolean zM3688a = AbstractC1808b.m3688a(abstractC1809c.f6325b, j5);
            boolean zM3688a2 = AbstractC1808b.m3688a(abstractC1809c2.f6325b, j5);
            if (!(zM3688a && zM3688a2) && (zM3688a || zM3688a2)) {
                C1825s c1825s = ((C1823q) (zM3688a ? abstractC1809c : abstractC1809c2)).f6375d;
                float[] fArrM3705a = AbstractC1816j.f6360e;
                float[] fArrM3705a2 = zM3688a ? c1825s.m3705a() : fArrM3705a;
                fArrM3705a = zM3688a2 ? c1825s.m3705a() : fArrM3705a;
                fArr = new float[]{fArrM3705a2[0] / fArrM3705a[0], fArrM3705a2[1] / fArrM3705a[1], fArrM3705a2[2] / fArrM3705a[2]};
            } else {
                fArr = null;
            }
        } else {
            fArr = null;
        }
        this(abstractC1809c2, abstractC1809cM3696a, abstractC1809cM3696a2, fArr);
    }
}
