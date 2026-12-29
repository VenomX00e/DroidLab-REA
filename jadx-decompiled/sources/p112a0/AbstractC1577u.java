package p112a0;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;
import p118b0.AbstractC1809c;
import p118b0.C1810d;
import p118b0.C1822p;
import p118b0.C1823q;
import p118b0.C1824r;
import p118b0.C1825s;
import p118b0.InterfaceC1815i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: a0.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1577u {
    /* JADX INFO: renamed from: a */
    public static final ColorSpace m2994a(AbstractC1809c abstractC1809c) {
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6329c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6341o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6342p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6339m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6334h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6333g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6344r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6343q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6335i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6336j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6331e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6332f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6330d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6337k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6340n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (AbstractC3284h.m5894a(abstractC1809c, C1810d.f6338l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(abstractC1809c instanceof C1823q)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        C1823q c1823q = (C1823q) abstractC1809c;
        float[] fArrM3705a = c1823q.f6375d.m3705a();
        C1824r c1824r = c1823q.f6378g;
        ColorSpace.Rgb.TransferParameters transferParameters = c1824r != null ? new ColorSpace.Rgb.TransferParameters(c1824r.f6390b, c1824r.f6391c, c1824r.f6392d, c1824r.f6393e, c1824r.f6394f, c1824r.f6395g, c1824r.f6389a) : null;
        if (transferParameters != null) {
            return new ColorSpace.Rgb(abstractC1809c.f6324a, c1823q.f6379h, fArrM3705a, transferParameters);
        }
        String str = abstractC1809c.f6324a;
        float[] fArr = c1823q.f6379h;
        final C1822p c1822p = c1823q.f6383l;
        final int i4 = 0;
        DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: a0.s
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d3) {
                switch (i4) {
                    case 0:
                        break;
                }
                return ((Number) c1822p.mo64h(Double.valueOf(d3))).doubleValue();
            }
        };
        final C1822p c1822p2 = c1823q.f6386o;
        final int i5 = 1;
        C1823q c1823q2 = (C1823q) abstractC1809c;
        return new ColorSpace.Rgb(str, fArr, fArrM3705a, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: a0.s
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d3) {
                switch (i5) {
                    case 0:
                        break;
                }
                return ((Number) c1822p2.mo64h(Double.valueOf(d3))).doubleValue();
            }
        }, c1823q2.f6376e, c1823q2.f6377f);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC1809c m2995b(final ColorSpace colorSpace) {
        C1825s c1825s;
        int id = colorSpace.getId();
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return C1810d.f6329c;
        }
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return C1810d.f6341o;
        }
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return C1810d.f6342p;
        }
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return C1810d.f6339m;
        }
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return C1810d.f6334h;
        }
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return C1810d.f6333g;
        }
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return C1810d.f6344r;
        }
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return C1810d.f6343q;
        }
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return C1810d.f6335i;
        }
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return C1810d.f6336j;
        }
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return C1810d.f6331e;
        }
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return C1810d.f6332f;
        }
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return C1810d.f6330d;
        }
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return C1810d.f6337k;
        }
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return C1810d.f6340n;
        }
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return C1810d.f6338l;
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return C1810d.f6329c;
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        if (rgb.getWhitePoint().length == 3) {
            float f = rgb.getWhitePoint()[0];
            float f4 = rgb.getWhitePoint()[1];
            float f5 = f + f4 + rgb.getWhitePoint()[2];
            c1825s = new C1825s(f / f5, f4 / f5);
        } else {
            c1825s = new C1825s(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
        }
        C1825s c1825s2 = c1825s;
        C1824r c1824r = transferParameters != null ? new C1824r(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null;
        String name = rgb.getName();
        float[] primaries = rgb.getPrimaries();
        float[] transform = rgb.getTransform();
        final int i4 = 0;
        InterfaceC1815i interfaceC1815i = new InterfaceC1815i() { // from class: a0.t
            @Override // p118b0.InterfaceC1815i
            /* JADX INFO: renamed from: b */
            public final double mo2245b(double d3) {
                switch (i4) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d3);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d3);
                }
            }
        };
        final int i5 = 1;
        return new C1823q(name, primaries, c1825s2, transform, interfaceC1815i, new InterfaceC1815i() { // from class: a0.t
            @Override // p118b0.InterfaceC1815i
            /* JADX INFO: renamed from: b */
            public final double mo2245b(double d3) {
                switch (i5) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d3);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d3);
                }
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), c1824r, rgb.getId());
    }
}
