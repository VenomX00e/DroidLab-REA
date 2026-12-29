package p118b0;

import p074P2.C1240i;

/* JADX INFO: renamed from: b0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1810d {

    /* JADX INFO: renamed from: a */
    public static final float[] f6327a;

    /* JADX INFO: renamed from: b */
    public static final float[] f6328b;

    /* JADX INFO: renamed from: c */
    public static final C1823q f6329c;

    /* JADX INFO: renamed from: d */
    public static final C1823q f6330d;

    /* JADX INFO: renamed from: e */
    public static final C1823q f6331e;

    /* JADX INFO: renamed from: f */
    public static final C1823q f6332f;

    /* JADX INFO: renamed from: g */
    public static final C1823q f6333g;

    /* JADX INFO: renamed from: h */
    public static final C1823q f6334h;

    /* JADX INFO: renamed from: i */
    public static final C1823q f6335i;

    /* JADX INFO: renamed from: j */
    public static final C1823q f6336j;

    /* JADX INFO: renamed from: k */
    public static final C1823q f6337k;

    /* JADX INFO: renamed from: l */
    public static final C1823q f6338l;

    /* JADX INFO: renamed from: m */
    public static final C1823q f6339m;

    /* JADX INFO: renamed from: n */
    public static final C1823q f6340n;

    /* JADX INFO: renamed from: o */
    public static final C1823q f6341o;

    /* JADX INFO: renamed from: p */
    public static final C1823q f6342p;

    /* JADX INFO: renamed from: q */
    public static final C1817k f6343q;

    /* JADX INFO: renamed from: r */
    public static final C1817k f6344r;

    /* JADX INFO: renamed from: s */
    public static final C1823q f6345s;

    /* JADX INFO: renamed from: t */
    public static final C1818l f6346t;

    /* JADX INFO: renamed from: u */
    public static final AbstractC1809c[] f6347u;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f6327a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f6328b = fArr2;
        C1824r c1824r = new C1824r(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C1824r c1824r2 = new C1824r(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C1825s c1825s = AbstractC1816j.f6359d;
        C1823q c1823q = new C1823q("sRGB IEC61966-2.1", fArr, c1825s, c1824r, 0);
        f6329c = c1823q;
        C1823q c1823q2 = new C1823q("sRGB IEC61966-2.1 (Linear)", fArr, c1825s, 1.0d, 0.0f, 1.0f, 1);
        f6330d = c1823q2;
        C1823q c1823q3 = new C1823q("scRGB-nl IEC 61966-2-2:2003", fArr, c1825s, null, new C1240i(5), new C1240i(6), -0.799f, 2.399f, c1824r, 2);
        f6331e = c1823q3;
        C1823q c1823q4 = new C1823q("scRGB IEC 61966-2-2:2003", fArr, c1825s, 1.0d, -0.5f, 7.499f, 3);
        f6332f = c1823q4;
        C1823q c1823q5 = new C1823q("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, c1825s, new C1824r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f6333g = c1823q5;
        C1823q c1823q6 = new C1823q("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, c1825s, new C1824r(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f6334h = c1823q6;
        C1823q c1823q7 = new C1823q("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new C1825s(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f6335i = c1823q7;
        C1823q c1823q8 = new C1823q("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, c1825s, c1824r, 7);
        f6336j = c1823q8;
        C1823q c1823q9 = new C1823q("NTSC (1953)", fArr2, AbstractC1816j.f6356a, new C1824r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        f6337k = c1823q9;
        C1823q c1823q10 = new C1823q("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, c1825s, new C1824r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f6338l = c1823q10;
        C1823q c1823q11 = new C1823q("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, c1825s, 2.2d, 0.0f, 1.0f, 10);
        f6339m = c1823q11;
        C1823q c1823q12 = new C1823q("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, AbstractC1816j.f6357b, new C1824r(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f6340n = c1823q12;
        C1825s c1825s2 = AbstractC1816j.f6358c;
        C1823q c1823q13 = new C1823q("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, c1825s2, 1.0d, -65504.0f, 65504.0f, 12);
        f6341o = c1823q13;
        C1823q c1823q14 = new C1823q("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, c1825s2, 1.0d, -65504.0f, 65504.0f, 13);
        f6342p = c1823q14;
        C1817k c1817k = new C1817k(14, 1, AbstractC1808b.f6320b, "Generic XYZ");
        f6343q = c1817k;
        long j4 = AbstractC1808b.f6321c;
        C1817k c1817k2 = new C1817k(15, 0, j4, "Generic L*a*b*");
        f6344r = c1817k2;
        C1823q c1823q15 = new C1823q("None", fArr, c1825s, c1824r2, 16);
        f6345s = c1823q15;
        C1818l c1818l = new C1818l(j4, "Oklab", 17);
        f6346t = c1818l;
        f6347u = new AbstractC1809c[]{c1823q, c1823q2, c1823q3, c1823q4, c1823q5, c1823q6, c1823q7, c1823q8, c1823q9, c1823q10, c1823q11, c1823q12, c1823q13, c1823q14, c1817k, c1817k2, c1823q15, c1818l};
    }
}
