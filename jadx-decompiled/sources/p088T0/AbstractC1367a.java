package p088T0;

import android.graphics.Color;

/* JADX INFO: renamed from: T0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1367a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f4916a = 0;

    static {
        new ThreadLocal();
    }

    /* JADX INFO: renamed from: a */
    public static int m2431a(int i4, int i5) {
        int iAlpha = Color.alpha(i5);
        int iAlpha2 = Color.alpha(i4);
        int i6 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / 255);
        return Color.argb(i6, m2432b(Color.red(i4), iAlpha2, Color.red(i5), iAlpha, i6), m2432b(Color.green(i4), iAlpha2, Color.green(i5), iAlpha, i6), m2432b(Color.blue(i4), iAlpha2, Color.blue(i5), iAlpha, i6));
    }

    /* JADX INFO: renamed from: b */
    public static int m2432b(int i4, int i5, int i6, int i7, int i8) {
        if (i8 == 0) {
            return 0;
        }
        return (((255 - i5) * (i6 * i7)) + ((i4 * 255) * i5)) / (i8 * 255);
    }
}
