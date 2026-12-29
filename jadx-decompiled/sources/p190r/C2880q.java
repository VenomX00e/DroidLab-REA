package p190r;

import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: r.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2880q extends AbstractC2882r {

    /* JADX INFO: renamed from: a */
    public float f9855a;

    /* JADX INFO: renamed from: b */
    public float f9856b;

    /* JADX INFO: renamed from: c */
    public float f9857c;

    /* JADX INFO: renamed from: d */
    public float f9858d;

    public C2880q(float f, float f4, float f5, float f6) {
        this.f9855a = f;
        this.f9856b = f4;
        this.f9857c = f5;
        this.f9858d = f6;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: a */
    public final float mo5511a(int i4) {
        if (i4 == 0) {
            return this.f9855a;
        }
        if (i4 == 1) {
            return this.f9856b;
        }
        if (i4 == 2) {
            return this.f9857c;
        }
        if (i4 != 3) {
            return 0.0f;
        }
        return this.f9858d;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: b */
    public final int mo5512b() {
        return 4;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: c */
    public final AbstractC2882r mo5513c() {
        return new C2880q(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: d */
    public final void mo5514d() {
        this.f9855a = 0.0f;
        this.f9856b = 0.0f;
        this.f9857c = 0.0f;
        this.f9858d = 0.0f;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: e */
    public final void mo5515e(float f, int i4) {
        if (i4 == 0) {
            this.f9855a = f;
            return;
        }
        if (i4 == 1) {
            this.f9856b = f;
        } else if (i4 == 2) {
            this.f9857c = f;
        } else {
            if (i4 != 3) {
                return;
            }
            this.f9858d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2880q)) {
            return false;
        }
        C2880q c2880q = (C2880q) obj;
        return c2880q.f9855a == this.f9855a && c2880q.f9856b == this.f9856b && c2880q.f9857c == this.f9857c && c2880q.f9858d == this.f9858d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9858d) + AbstractC1489d.m2658h(this.f9857c, AbstractC1489d.m2658h(this.f9856b, Float.hashCode(this.f9855a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f9855a + ", v2 = " + this.f9856b + ", v3 = " + this.f9857c + ", v4 = " + this.f9858d;
    }
}
