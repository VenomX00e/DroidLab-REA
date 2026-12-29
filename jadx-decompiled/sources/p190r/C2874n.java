package p190r;

/* JADX INFO: renamed from: r.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2874n extends AbstractC2882r {

    /* JADX INFO: renamed from: a */
    public float f9846a;

    public C2874n(float f) {
        this.f9846a = f;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: a */
    public final float mo5511a(int i4) {
        if (i4 == 0) {
            return this.f9846a;
        }
        return 0.0f;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: b */
    public final int mo5512b() {
        return 1;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: c */
    public final AbstractC2882r mo5513c() {
        return new C2874n(0.0f);
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: d */
    public final void mo5514d() {
        this.f9846a = 0.0f;
    }

    @Override // p190r.AbstractC2882r
    /* JADX INFO: renamed from: e */
    public final void mo5515e(float f, int i4) {
        if (i4 == 0) {
            this.f9846a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2874n) && ((C2874n) obj).f9846a == this.f9846a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9846a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f9846a;
    }
}
