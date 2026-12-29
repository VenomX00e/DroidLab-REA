package p118b0;

/* JADX INFO: renamed from: b0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1824r {

    /* JADX INFO: renamed from: a */
    public final double f6389a;

    /* JADX INFO: renamed from: b */
    public final double f6390b;

    /* JADX INFO: renamed from: c */
    public final double f6391c;

    /* JADX INFO: renamed from: d */
    public final double f6392d;

    /* JADX INFO: renamed from: e */
    public final double f6393e;

    /* JADX INFO: renamed from: f */
    public final double f6394f;

    /* JADX INFO: renamed from: g */
    public final double f6395g;

    public /* synthetic */ C1824r(double d3, double d4, double d5, double d6, double d7) {
        this(d3, d4, d5, d6, d7, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1824r)) {
            return false;
        }
        C1824r c1824r = (C1824r) obj;
        return Double.compare(this.f6389a, c1824r.f6389a) == 0 && Double.compare(this.f6390b, c1824r.f6390b) == 0 && Double.compare(this.f6391c, c1824r.f6391c) == 0 && Double.compare(this.f6392d, c1824r.f6392d) == 0 && Double.compare(this.f6393e, c1824r.f6393e) == 0 && Double.compare(this.f6394f, c1824r.f6394f) == 0 && Double.compare(this.f6395g, c1824r.f6395g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f6395g) + ((Double.hashCode(this.f6394f) + ((Double.hashCode(this.f6393e) + ((Double.hashCode(this.f6392d) + ((Double.hashCode(this.f6391c) + ((Double.hashCode(this.f6390b) + (Double.hashCode(this.f6389a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f6389a + ", a=" + this.f6390b + ", b=" + this.f6391c + ", c=" + this.f6392d + ", d=" + this.f6393e + ", e=" + this.f6394f + ", f=" + this.f6395g + ')';
    }

    public C1824r(double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        this.f6389a = d3;
        this.f6390b = d4;
        this.f6391c = d5;
        this.f6392d = d6;
        this.f6393e = d7;
        this.f6394f = d8;
        this.f6395g = d9;
        if (Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d8) || Double.isNaN(d9) || Double.isNaN(d3)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d7 < 0.0d || d7 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d7);
        }
        if (d7 == 0.0d && (d4 == 0.0d || d3 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d7 >= 1.0d && d6 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d4 == 0.0d || d3 == 0.0d) && d6 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d6 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d4 < 0.0d || d3 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
