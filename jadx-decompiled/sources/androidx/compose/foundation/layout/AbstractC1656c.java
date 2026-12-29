package androidx.compose.foundation.layout;

import p087T.InterfaceC1364l;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1656c {

    /* JADX INFO: renamed from: a */
    public static final FillElement f5789a = new FillElement(1.0f, 2);

    /* JADX INFO: renamed from: b */
    public static final FillElement f5790b = new FillElement(1.0f, 3);

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1364l m3280a(InterfaceC1364l interfaceC1364l, float f) {
        return interfaceC1364l.mo2415d(f == 1.0f ? f5789a : new FillElement(f, 2));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1364l m3281b(InterfaceC1364l interfaceC1364l, float f) {
        return interfaceC1364l.mo2415d(new SizeElement(0.0f, f, 0.0f, f, 5));
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1364l m3282c(InterfaceC1364l interfaceC1364l, InterfaceC3204c interfaceC3204c) {
        return interfaceC1364l.mo2415d(new OffsetPxElement(interfaceC3204c));
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1364l m3283d(InterfaceC1364l interfaceC1364l, float f) {
        return interfaceC1364l.mo2415d(new PaddingElement(f, f, f, f));
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC1364l m3284e(InterfaceC1364l interfaceC1364l, float f, float f4) {
        return interfaceC1364l.mo2415d(new PaddingElement(f, f4, f, f4));
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC1364l m3285f(InterfaceC1364l interfaceC1364l, float f, float f4, int i4) {
        if ((i4 & 1) != 0) {
            f = 0;
        }
        if ((i4 & 2) != 0) {
            f4 = 0;
        }
        return m3284e(interfaceC1364l, f, f4);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC1364l m3286g(InterfaceC1364l interfaceC1364l, float f, float f4, float f5, int i4) {
        if ((i4 & 1) != 0) {
            f = 0;
        }
        if ((i4 & 2) != 0) {
            f4 = 0;
        }
        float f6 = 0;
        if ((i4 & 8) != 0) {
            f5 = 0;
        }
        return interfaceC1364l.mo2415d(new PaddingElement(f, f4, f6, f5));
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC1364l m3287h(InterfaceC1364l interfaceC1364l, float f) {
        return interfaceC1364l.mo2415d(new SizeElement(f, f, f, f));
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC1364l m3288i(InterfaceC1364l interfaceC1364l, float f, float f4) {
        return interfaceC1364l.mo2415d(new SizeElement(f, f4, f, f4));
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC1364l m3289j(float f) {
        return new SizeElement(f, 0.0f, f, 0.0f, 10);
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC1364l m3290k(InterfaceC1364l interfaceC1364l, float f) {
        return interfaceC1364l.mo2415d(new SizeElement(Float.NaN, 0.0f, f, 0.0f, 10));
    }
}
