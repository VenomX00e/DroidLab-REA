package p190r;

/* JADX INFO: renamed from: r.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2876o extends AbstractC2882r {

    /* JADX INFO: renamed from: a */
    public float f9847a;

    /* JADX INFO: renamed from: b */
    public float f9848b;

    public C2876o(float f, float f4) {
        this.f9847a = f;
        this.f9848b = f4;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: a */
    public final float mo5511a(int i4) {
        if (i4 == 0) {
            return this.f9847a;
        }
        if (i4 != 1) {
            return 0.0f;
        }
        return this.f9848b;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: b */
    public final int mo5512b() {
        return 2;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: c */
    public final AbstractC2882r mo5513c() {
        return new C2876o(0.0f, 0.0f);
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: d */
    public final void mo5514d() {
        this.f9847a = 0.0f;
        this.f9848b = 0.0f;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: e */
    public final void mo5515e(float f, int i4) {
        if (i4 == 0) {
            this.f9847a = f;
        } else {
            if (i4 != 1) {
                return;
            }
            this.f9848b = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2876o)) {
            return false;
        }
        C2876o c2876o = (C2876o) obj;
        return c2876o.f9847a == this.f9847a && c2876o.f9848b == this.f9848b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9848b) + (Float.hashCode(this.f9847a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f9847a + ", v2 = " + this.f9848b;
    }
}
