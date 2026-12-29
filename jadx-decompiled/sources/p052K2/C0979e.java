package p052K2;

import p185q.AbstractC2699K;
import p185q.AbstractC2711b;
import p185q.C2698J;

/* JADX INFO: renamed from: K2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0979e {

    /* JADX INFO: renamed from: a */
    public float f3758a;

    /* JADX INFO: renamed from: b */
    public float f3759b;

    /* JADX INFO: renamed from: a */
    public C2698J m1775a(float f) {
        double dM1776b = m1776b(f);
        double d3 = AbstractC2699K.f9189a;
        double d4 = d3 - 1.0d;
        return new C2698J(f, (float) (Math.exp((d3 / d4) * dM1776b) * ((double) (this.f3758a * this.f3759b))), (long) (Math.exp(dM1776b / d4) * 1000.0d));
    }

    /* JADX INFO: renamed from: b */
    public double m1776b(float f) {
        float[] fArr = AbstractC2711b.f9216a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.f3758a * this.f3759b)));
    }
}
