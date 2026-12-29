package p013C2;

/* JADX INFO: renamed from: C2.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0137x {

    /* JADX INFO: renamed from: a */
    public final float f395a;

    /* JADX INFO: renamed from: b */
    public float f396b;

    /* JADX INFO: renamed from: c */
    public float f397c;

    /* JADX INFO: renamed from: d */
    public boolean f398d;

    public C0137x(float f) {
        this.f395a = f;
    }

    /* JADX INFO: renamed from: a */
    public final float m396a(float f) {
        if (this.f398d) {
            float f4 = ((this.f396b + f) - this.f397c) * this.f395a;
            this.f397c = f;
            this.f396b = f4;
            return f4;
        }
        this.f397c = f;
        this.f396b = 0.0f;
        this.f398d = true;
        return 0.0f;
    }
}
