package p010C;

/* JADX INFO: renamed from: C.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0045a {

    /* JADX INFO: renamed from: a */
    public static final long f115a = m133a(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f116b = 0;

    /* JADX INFO: renamed from: a */
    public static long m133a(float f, float f4) {
        return (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }
}
