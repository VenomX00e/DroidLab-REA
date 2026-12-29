package p112a0;

import p111a.AbstractC1541a;
import p118b0.AbstractC1809c;
import p118b0.AbstractC1814h;
import p118b0.AbstractC1816j;
import p118b0.C1810d;
import p118b0.C1813g;
import p176o.C2610s;

/* JADX INFO: renamed from: a0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1574r {

    /* JADX INFO: renamed from: b */
    public static final long f5398b = AbstractC1570n.m2962b(4278190080L);

    /* JADX INFO: renamed from: c */
    public static final long f5399c;

    /* JADX INFO: renamed from: d */
    public static final long f5400d;

    /* JADX INFO: renamed from: e */
    public static final long f5401e;

    /* JADX INFO: renamed from: f */
    public static final long f5402f;

    /* JADX INFO: renamed from: g */
    public static final long f5403g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f5404h = 0;

    /* JADX INFO: renamed from: a */
    public final long f5405a;

    static {
        AbstractC1570n.m2962b(4282664004L);
        AbstractC1570n.m2962b(4287137928L);
        AbstractC1570n.m2962b(4291611852L);
        f5399c = AbstractC1570n.m2962b(4294967295L);
        f5400d = AbstractC1570n.m2962b(4294901760L);
        AbstractC1570n.m2962b(4278255360L);
        f5401e = AbstractC1570n.m2962b(4278190335L);
        AbstractC1570n.m2962b(4294967040L);
        AbstractC1570n.m2962b(4278255615L);
        AbstractC1570n.m2962b(4294902015L);
        f5402f = ((long) 0) << 32;
        f5403g = AbstractC1570n.m2961a(0.0f, 0.0f, 0.0f, 0.0f, C1810d.f6345s);
    }

    public /* synthetic */ C1574r(long j4) {
        this.f5405a = j4;
    }

    /* JADX INFO: renamed from: a */
    public static final long m2985a(long j4, AbstractC1809c abstractC1809c) {
        C1813g c1813gM3700e;
        AbstractC1809c abstractC1809cM2990f = m2990f(j4);
        int i4 = abstractC1809cM2990f.f6326c;
        int i5 = abstractC1809c.f6326c;
        if ((i4 | i5) < 0) {
            c1813gM3700e = AbstractC1816j.m3700e(abstractC1809cM2990f, abstractC1809c);
        } else {
            C2610s c2610s = AbstractC1814h.f6355a;
            int i6 = i4 | (i5 << 6);
            Object objM5044e = c2610s.m5044e(i6);
            if (objM5044e == null) {
                objM5044e = AbstractC1816j.m3700e(abstractC1809cM2990f, abstractC1809c);
                c2610s.m5047h(i6, objM5044e);
            }
            c1813gM3700e = (C1813g) objM5044e;
        }
        return c1813gM3700e.mo3695a(j4);
    }

    /* JADX INFO: renamed from: b */
    public static long m2986b(float f, long j4) {
        return AbstractC1570n.m2961a(m2992h(j4), m2991g(j4), m2989e(j4), f, m2990f(j4));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m2987c(long j4, long j5) {
        return j4 == j5;
    }

    /* JADX INFO: renamed from: d */
    public static final float m2988d(long j4) {
        float fM2814U;
        float f;
        if ((63 & j4) == 0) {
            fM2814U = (float) AbstractC1541a.m2814U((j4 >>> 56) & 255);
            f = 255.0f;
        } else {
            fM2814U = (float) AbstractC1541a.m2814U((j4 >>> 6) & 1023);
            f = 1023.0f;
        }
        return fM2814U / f;
    }

    /* JADX INFO: renamed from: e */
    public static final float m2989e(long j4) {
        int i4;
        int i5;
        int i6;
        if ((63 & j4) == 0) {
            return ((float) AbstractC1541a.m2814U((j4 >>> 32) & 255)) / 255.0f;
        }
        short s4 = (short) ((j4 >>> 16) & 65535);
        int i7 = Short.MIN_VALUE & s4;
        int i8 = ((65535 & s4) >>> 10) & 31;
        int i9 = s4 & 1023;
        if (i8 != 0) {
            int i10 = i9 << 13;
            if (i8 == 31) {
                i4 = 255;
                if (i10 != 0) {
                    i10 |= 4194304;
                }
            } else {
                i4 = i8 + 112;
            }
            int i11 = i4;
            i5 = i10;
            i6 = i11;
        } else {
            if (i9 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i9 + 1056964608) - AbstractC1578v.f5410a;
                return i7 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i6 = 0;
            i5 = 0;
        }
        return Float.intBitsToFloat((i6 << 23) | (i7 << 16) | i5);
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC1809c m2990f(long j4) {
        float[] fArr = C1810d.f6327a;
        return C1810d.f6347u[(int) (j4 & 63)];
    }

    /* JADX INFO: renamed from: g */
    public static final float m2991g(long j4) {
        int i4;
        int i5;
        int i6;
        if ((63 & j4) == 0) {
            return ((float) AbstractC1541a.m2814U((j4 >>> 40) & 255)) / 255.0f;
        }
        short s4 = (short) ((j4 >>> 32) & 65535);
        int i7 = Short.MIN_VALUE & s4;
        int i8 = ((65535 & s4) >>> 10) & 31;
        int i9 = s4 & 1023;
        if (i8 != 0) {
            int i10 = i9 << 13;
            if (i8 == 31) {
                i4 = 255;
                if (i10 != 0) {
                    i10 |= 4194304;
                }
            } else {
                i4 = i8 + 112;
            }
            int i11 = i4;
            i5 = i10;
            i6 = i11;
        } else {
            if (i9 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i9 + 1056964608) - AbstractC1578v.f5410a;
                return i7 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i6 = 0;
            i5 = 0;
        }
        return Float.intBitsToFloat((i6 << 23) | (i7 << 16) | i5);
    }

    /* JADX INFO: renamed from: h */
    public static final float m2992h(long j4) {
        int i4;
        int i5;
        int i6;
        if ((63 & j4) == 0) {
            return ((float) AbstractC1541a.m2814U((j4 >>> 48) & 255)) / 255.0f;
        }
        short s4 = (short) ((j4 >>> 48) & 65535);
        int i7 = Short.MIN_VALUE & s4;
        int i8 = ((65535 & s4) >>> 10) & 31;
        int i9 = s4 & 1023;
        if (i8 != 0) {
            int i10 = i9 << 13;
            if (i8 == 31) {
                i4 = 255;
                if (i10 != 0) {
                    i10 |= 4194304;
                }
            } else {
                i4 = i8 + 112;
            }
            int i11 = i4;
            i5 = i10;
            i6 = i11;
        } else {
            if (i9 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i9 + 1056964608) - AbstractC1578v.f5410a;
                return i7 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i6 = 0;
            i5 = 0;
        }
        return Float.intBitsToFloat((i6 << 23) | (i7 << 16) | i5);
    }

    /* JADX INFO: renamed from: i */
    public static String m2993i(long j4) {
        return "Color(" + m2992h(j4) + ", " + m2991g(j4) + ", " + m2989e(j4) + ", " + m2988d(j4) + ", " + m2990f(j4).f6324a + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1574r) {
            return this.f5405a == ((C1574r) obj).f5405a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5405a);
    }

    public final String toString() {
        return m2993i(this.f5405a);
    }
}
