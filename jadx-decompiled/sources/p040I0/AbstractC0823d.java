package p040I0;

/* JADX INFO: renamed from: I0.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0823d {

    /* JADX INFO: renamed from: a */
    public static final float f3233a;

    /* JADX INFO: renamed from: b */
    public static final float f3234b;

    /* JADX INFO: renamed from: c */
    public static final float f3235c;

    static {
        m1617a(0.0f);
        m1617a(0.5f);
        f3233a = 0.5f;
        m1617a(-1.0f);
        f3234b = -1.0f;
        m1617a(1.0f);
        f3235c = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public static void m1617a(float f) {
        if ((0.0f > f || f > 1.0f) && f != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }
}
