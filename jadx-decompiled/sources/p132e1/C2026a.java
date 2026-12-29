package p132e1;

/* JADX INFO: renamed from: e1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2026a {

    /* JADX INFO: renamed from: a */
    public int f7025a;

    /* JADX INFO: renamed from: b */
    public int f7026b;

    /* JADX INFO: renamed from: c */
    public float f7027c;

    /* JADX INFO: renamed from: d */
    public float f7028d;

    /* JADX INFO: renamed from: e */
    public long f7029e;

    /* JADX INFO: renamed from: f */
    public long f7030f;

    /* JADX INFO: renamed from: g */
    public long f7031g;

    /* JADX INFO: renamed from: h */
    public float f7032h;

    /* JADX INFO: renamed from: i */
    public int f7033i;

    /* JADX INFO: renamed from: a */
    public final float m4264a(long j4) {
        long j5 = this.f7029e;
        if (j4 < j5) {
            return 0.0f;
        }
        long j6 = this.f7031g;
        if (j6 < 0 || j4 < j6) {
            return ViewOnTouchListenerC2031f.m4273b((j4 - j5) / this.f7025a, 0.0f, 1.0f) * 0.5f;
        }
        float f = this.f7032h;
        return (ViewOnTouchListenerC2031f.m4273b((j4 - j6) / this.f7033i, 0.0f, 1.0f) * f) + (1.0f - f);
    }
}
