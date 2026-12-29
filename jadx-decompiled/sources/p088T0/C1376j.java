package p088T0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import p080R0.AbstractC1312d;
import p084S0.C1321c;
import p084S0.C1322d;
import p102X0.C1456e;

/* JADX INFO: renamed from: T0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1376j extends AbstractC1312d {
    /* JADX INFO: renamed from: V */
    public static Font m2449V(FontFamily fontFamily, int i4) {
        FontStyle fontStyle = new FontStyle((i4 & 1) != 0 ? 700 : 400, (i4 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM2450W = m2450W(fontStyle, font.getStyle());
        for (int i5 = 1; i5 < fontFamily.getSize(); i5++) {
            Font font2 = fontFamily.getFont(i5);
            int iM2450W2 = m2450W(fontStyle, font2.getStyle());
            if (iM2450W2 < iM2450W) {
                font = font2;
                iM2450W = iM2450W2;
            }
        }
        return font;
    }

    /* JADX INFO: renamed from: W */
    public static int m2450W(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: k */
    public final Typeface mo2397k(Context context, C1321c c1321c, Resources resources, int i4) {
        try {
            FontFamily.Builder builder = null;
            for (C1322d c1322d : c1321c.f4780a) {
                try {
                    Font fontBuild = new Font.Builder(resources, c1322d.f4786f).setWeight(c1322d.f4782b).setSlant(c1322d.f4783c ? 1 : 0).setTtcIndex(c1322d.f4785e).setFontVariationSettings(c1322d.f4784d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m2449V(fontFamilyBuild, i4).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: l */
    public final Typeface mo2398l(Context context, C1456e[] c1456eArr, int i4) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (C1456e c1456e : c1456eArr) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(c1456e.f5106a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                    } else {
                        try {
                            Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(c1456e.f5108c).setSlant(c1456e.f5109d ? 1 : 0).setTtcIndex(c1456e.f5107b).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(fontBuild);
                            } else {
                                builder.addFont(fontBuild);
                            }
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException unused) {
                }
            }
            if (builder != null) {
                FontFamily fontFamilyBuild = builder.build();
                return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m2449V(fontFamilyBuild, i4).getStyle()).build();
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: m */
    public final Typeface mo2399m(Context context, Resources resources, int i4, String str, int i5) {
        try {
            Font fontBuild = new Font.Builder(resources, i4).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: p */
    public final C1456e mo2400p(C1456e[] c1456eArr, int i4) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
