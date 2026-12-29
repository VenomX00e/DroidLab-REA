package p190r;

/* JADX INFO: renamed from: r.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2884t {

    /* JADX INFO: renamed from: a */
    public double f9860a;

    /* JADX INFO: renamed from: b */
    public double f9861b;

    public C2884t(double d3, double d4) {
        this.f9860a = d3;
        this.f9861b = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2884t)) {
            return false;
        }
        C2884t c2884t = (C2884t) obj;
        return Double.compare(this.f9860a, c2884t.f9860a) == 0 && Double.compare(this.f9861b, c2884t.f9861b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f9861b) + (Double.hashCode(this.f9860a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f9860a + ", _imaginary=" + this.f9861b + ')';
    }
}
