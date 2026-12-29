package p013C2;

/* JADX INFO: renamed from: C2.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0138y {

    /* JADX INFO: renamed from: a */
    public final float f399a;

    /* JADX INFO: renamed from: b */
    public float f400b;

    /* JADX INFO: renamed from: c */
    public boolean f401c;

    public C0138y(float f) {
        this.f399a = f;
    }

    /* JADX INFO: renamed from: a */
    public final float m397a(float f) {
        if (!this.f401c) {
            this.f400b = f;
            this.f401c = true;
            return f;
        }
        float f4 = this.f399a;
        float f5 = ((1.0f - f4) * this.f400b) + (f * f4);
        this.f400b = f5;
        return f5;
    }
}
