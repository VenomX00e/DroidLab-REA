package p112a0;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import p118b0.AbstractC1809c;
import p118b0.C1810d;

/* JADX INFO: renamed from: a0.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1566j {
    /* JADX INFO: renamed from: a */
    public static final AbstractC1809c m2957a(Bitmap bitmap) {
        AbstractC1809c abstractC1809cM2995b;
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (abstractC1809cM2995b = AbstractC1577u.m2995b(colorSpace)) == null) ? C1810d.f6329c : abstractC1809cM2995b;
    }

    /* JADX INFO: renamed from: b */
    public static final Bitmap m2958b(int i4, int i5, int i6, boolean z4, AbstractC1809c abstractC1809c) {
        return Bitmap.createBitmap((DisplayMetrics) null, i4, i5, AbstractC1570n.m2978s(i6), z4, AbstractC1577u.m2994a(abstractC1809c));
    }
}
