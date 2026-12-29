package p107Z;

import p019D3.AbstractC0388i;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: Z.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1504a {

    /* JADX INFO: renamed from: a */
    public static final long f5248a = AbstractC1541a.m2825f(0.0f, 0.0f);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f5249b = 0;

    /* JADX INFO: renamed from: a */
    public static final boolean m2713a(long j4, long j5) {
        return j4 == j5;
    }

    /* JADX INFO: renamed from: b */
    public static final float m2714b(long j4) {
        return Float.intBitsToFloat((int) (j4 >> 32));
    }

    /* JADX INFO: renamed from: c */
    public static final float m2715c(long j4) {
        return Float.intBitsToFloat((int) (j4 & 4294967295L));
    }

    /* JADX INFO: renamed from: d */
    public static String m2716d(long j4) {
        if (m2714b(j4) == m2715c(j4)) {
            return "CornerRadius.circular(" + AbstractC0388i.m924W(m2714b(j4)) + ')';
        }
        return "CornerRadius.elliptical(" + AbstractC0388i.m924W(m2714b(j4)) + ", " + AbstractC0388i.m924W(m2715c(j4)) + ')';
    }
}
