package p190r;

import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: r.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2878p extends AbstractC2882r {

    /* JADX INFO: renamed from: a */
    public float f9849a;

    /* JADX INFO: renamed from: b */
    public float f9850b;

    /* JADX INFO: renamed from: c */
    public float f9851c;

    public C2878p(float f, float f4, float f5) {
        this.f9849a = f;
        this.f9850b = f4;
        this.f9851c = f5;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: a */
    public final float mo5511a(int i4) {
        if (i4 == 0) {
            return this.f9849a;
        }
        if (i4 == 1) {
            return this.f9850b;
        }
        if (i4 != 2) {
            return 0.0f;
        }
        return this.f9851c;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: b */
    public final int mo5512b() {
        return 3;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: c */
    public final AbstractC2882r mo5513c() {
        return new C2878p(0.0f, 0.0f, 0.0f);
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: d */
    public final void mo5514d() {
        this.f9849a = 0.0f;
        this.f9850b = 0.0f;
        this.f9851c = 0.0f;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: e */
    public final void mo5515e(float f, int i4) {
        if (i4 == 0) {
            this.f9849a = f;
        } else if (i4 == 1) {
            this.f9850b = f;
        } else {
            if (i4 != 2) {
                return;
            }
            this.f9851c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2878p)) {
            return false;
        }
        C2878p c2878p = (C2878p) obj;
        return c2878p.f9849a == this.f9849a && c2878p.f9850b == this.f9850b && c2878p.f9851c == this.f9851c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9851c) + AbstractC1489d.m2658h(this.f9850b, Float.hashCode(this.f9849a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f9849a + ", v2 = " + this.f9850b + ", v3 = " + this.f9851c;
    }
}
