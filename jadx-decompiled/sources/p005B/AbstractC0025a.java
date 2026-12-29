package p005B;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.util.Log;
import android.widget.LinearLayout;
import p035H.C0713d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: B.a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0025a {
    /* JADX INFO: renamed from: a */
    public static float m39a(float f, float f4, float f5, float f6) {
        return (f * f4 * f5) + f6;
    }

    /* JADX INFO: renamed from: b */
    public static int m40b(int i4, int i5, int i6) {
        return (Integer.hashCode(i4) + i5) * i6;
    }

    /* JADX INFO: renamed from: c */
    public static int m41c(int i4, int i5, String str) {
        return (str.hashCode() + i4) * i5;
    }

    /* JADX INFO: renamed from: d */
    public static Paint m42d(int i4, Paint.Style style) {
        Paint paint = new Paint(i4);
        paint.setStyle(style);
        return paint;
    }

    /* JADX INFO: renamed from: e */
    public static LinearLayout m43e(Context context, int i4, int i5) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(i4);
        linearLayout.setGravity(i5);
        return linearLayout;
    }

    /* JADX INFO: renamed from: f */
    public static Object m44f(ValueAnimator valueAnimator, String str, String str2) {
        AbstractC3284h.m5898e(valueAnimator, str);
        Object animatedValue = valueAnimator.getAnimatedValue();
        AbstractC3284h.m5896c(animatedValue, str2);
        return animatedValue;
    }

    /* JADX INFO: renamed from: g */
    public static String m45g(int i4, int i5, String str, String str2) {
        return str + i4 + str2 + i5;
    }

    /* JADX INFO: renamed from: h */
    public static String m46h(int i4, String str, String str2) {
        return str + i4 + str2;
    }

    /* JADX INFO: renamed from: i */
    public static String m47i(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: j */
    public static String m48j(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* JADX INFO: renamed from: k */
    public static String m49k(String str, String str2, String str3, SharedPreferences sharedPreferences, String str4) {
        return sharedPreferences.getString(str + str2 + str3, str4);
    }

    /* JADX INFO: renamed from: l */
    public static String m50l(StringBuilder sb, int i4, String str) {
        sb.append(i4);
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: m */
    public static StringBuilder m51m(String str, String str2) {
        AbstractC3284h.m5897d(str, str2);
        return new StringBuilder();
    }

    /* JADX INFO: renamed from: n */
    public static StringBuilder m52n(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    /* JADX INFO: renamed from: o */
    public static void m53o(String str, String str2, String str3) {
        Log.w(str3, str + str2);
    }

    /* JADX INFO: renamed from: p */
    public static void m54p(String str, String str2, String str3, Exception exc) {
        Log.e(str3, str + str2, exc);
    }

    /* JADX INFO: renamed from: q */
    public static void m55q(String str, String str2, String str3, String str4) {
        Log.d(str4, str + str2 + str3);
    }

    /* JADX INFO: renamed from: r */
    public static void m56r(StringBuilder sb, int i4, String str, String str2, String str3) {
        sb.append(i4);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    /* JADX INFO: renamed from: s */
    public static void m57s(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    /* JADX INFO: renamed from: t */
    public static String m58t(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: u */
    public static String m59u(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* JADX INFO: renamed from: v */
    public static void m60v(String str, String str2, String str3) {
        Log.e(str3, str + str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m61w(StringBuilder sb, int i4, String str, String str2, String str3) {
        sb.append(i4);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        C0713d.m1378P(sb.toString());
        throw null;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ int m62x(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("opaque")) {
            return 1;
        }
        if (str.equals("transparent")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode.".concat(str));
    }
}
