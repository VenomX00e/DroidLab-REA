package p052K2;

/* JADX INFO: renamed from: K2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0976b {

    /* JADX INFO: renamed from: a */
    public float f3743a;

    /* JADX INFO: renamed from: b */
    public float f3744b;

    /* JADX INFO: renamed from: c */
    public int f3745c = -1;

    /* JADX INFO: renamed from: d */
    public float f3746d;

    /* JADX INFO: renamed from: e */
    public float f3747e;

    /* JADX INFO: renamed from: f */
    public int f3748f;

    /* JADX INFO: renamed from: a */
    public final void m1774a(float f) {
        int i4 = this.f3745c - 1;
        this.f3745c = i4;
        if (i4 < 0) {
            this.f3743a = 0.0f;
        }
        float f4 = this.f3746d;
        this.f3747e = f4;
        float f5 = this.f3743a;
        float f6 = f5 / 5.0f;
        if (f6 > f4) {
            this.f3747e = f6;
        }
        float f7 = this.f3744b - f;
        float f8 = this.f3747e;
        if (f7 >= f8) {
            this.f3744b = f;
            return;
        }
        if (f7 >= 0.0f || f <= f8) {
            return;
        }
        this.f3744b = f;
        if (f > f5) {
            this.f3745c = this.f3748f - 1;
            this.f3743a = f;
        }
    }
}
