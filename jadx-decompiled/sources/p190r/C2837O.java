package p190r;

/* JADX INFO: renamed from: r.O */
/* JADX INFO: loaded from: classes.dex */
public final class C2837O {

    /* JADX INFO: renamed from: a */
    public float f9675a;

    /* JADX INFO: renamed from: b */
    public double f9676b;

    /* JADX INFO: renamed from: c */
    public boolean f9677c;

    /* JADX INFO: renamed from: a */
    public final long m5457a(float f, float f4, long j4) {
        if (!this.f9677c) {
            if (this.f9675a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            this.f9677c = true;
        }
        float f5 = f - this.f9675a;
        double d3 = j4 / 1000.0d;
        double d4 = this.f9676b;
        double d5 = f5;
        double d6 = (d4 * d5) + ((double) f4);
        double d7 = (d6 * d3) + d5;
        double dExp = Math.exp((-d4) * d3) * d7;
        double dExp2 = Math.exp((-this.f9676b) * d3) * d7;
        double d8 = -this.f9676b;
        return (((long) Float.floatToRawIntBits((float) ((Math.exp(d8 * d3) * d6) + (dExp2 * d8)))) & 4294967295L) | (Float.floatToRawIntBits((float) (dExp + ((double) this.f9675a))) << 32);
    }
}
