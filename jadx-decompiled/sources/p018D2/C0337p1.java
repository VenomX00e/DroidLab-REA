package p018D2;

import android.R;
import android.animation.ValueAnimator;
import android.app.KeyguardManager;
import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p005B.AbstractC0025a;
import p013C2.AbstractC0100a;
import p013C2.RunnableC0083I;
import p013C2.RunnableC0104c;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p152i3.C2239f;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2351n;
import p156j3.AbstractC2360w;
import p156j3.C2357t;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3293q;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0337p1 {

    /* JADX INFO: renamed from: a */
    public static AppWidgetHost f1581a;

    /* JADX INFO: renamed from: b */
    public static WindowManager f1582b;

    /* JADX INFO: renamed from: d */
    public static String f1584d;

    /* JADX INFO: renamed from: f */
    public static boolean f1586f;

    /* JADX INFO: renamed from: g */
    public static boolean f1587g;

    /* JADX INFO: renamed from: h */
    public static FrameLayout f1588h;

    /* JADX INFO: renamed from: i */
    public static boolean f1589i;

    /* JADX INFO: renamed from: j */
    public static boolean f1590j;

    /* JADX INFO: renamed from: c */
    public static final ArrayList f1583c = new ArrayList();

    /* JADX INFO: renamed from: e */
    public static final Handler f1585e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: A */
    public static boolean m734A(Context context) {
        AbstractC3284h.m5898e(context, "context");
        return m766n(context, "floatwidget_lockscreen", false);
    }

    /* JADX INFO: renamed from: B */
    public static void m735B(Context context, String str) {
        ArrayList arrayList;
        FrameLayout frameLayout;
        final WindowManager.LayoutParams layoutParams;
        long j4;
        Context context2 = context;
        AbstractC3284h.m5898e(context2, "context");
        List<String> listM739F = m739F(context, str);
        boolean zIsEmpty = listM739F.isEmpty();
        ArrayList arrayList2 = f1583c;
        if (!zIsEmpty) {
            arrayList = new ArrayList();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                C0307j1 c0307j1 = (C0307j1) obj;
                if (!listM739F.isEmpty()) {
                    for (String str2 : listM739F) {
                        if (AbstractC3284h.m5894a(str2, c0307j1.f1290a) || AbstractC3284h.m5894a(str2, String.valueOf(c0307j1.f1291b))) {
                            if (!c0307j1.f1300k) {
                                arrayList.add(obj);
                                break;
                            }
                            break;
                        }
                    }
                }
            }
        } else if (AbstractC3284h.m5894a(str != null ? AbstractC0437g.m1008E0(str).toString() : null, "last_active")) {
            String str3 = f1584d;
            if (str3 == null) {
                C0307j1 c0307j2 = (C0307j1) AbstractC2349l.m4553Y(arrayList2);
                str3 = c0307j2 != null ? c0307j2.f1290a : null;
            }
            arrayList = new ArrayList();
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                C0307j1 c0307j3 = (C0307j1) obj2;
                if (c0307j3.f1290a.equals(str3) || AbstractC3284h.m5894a(String.valueOf(c0307j3.f1291b), str3)) {
                    if (!c0307j3.f1300k) {
                        arrayList.add(obj2);
                    }
                }
            }
        } else {
            arrayList = new ArrayList();
            int size3 = arrayList2.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList2.get(i6);
                i6++;
                if (!((C0307j1) obj3).f1300k) {
                    arrayList.add(obj3);
                }
            }
        }
        ArrayList arrayList3 = arrayList;
        int size4 = arrayList3.size();
        int i7 = 0;
        while (i7 < size4) {
            int i8 = i7 + 1;
            final C0307j1 c0307j4 = (C0307j1) arrayList3.get(i7);
            c0307j4.m675a();
            m763k(c0307j4);
            final C0312k1 c0312k1 = c0307j4.f1308s;
            if (c0312k1 != null && (frameLayout = c0307j4.f1309t) != null && (layoutParams = c0307j4.f1311v) != null) {
                final WindowManager windowManager = (WindowManager) m773u(context2).f7683i;
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                int i9 = displayMetrics.widthPixels;
                int i10 = displayMetrics.heightPixels;
                final int iM762j = m762j(context2, 36.0f);
                final int i11 = layoutParams.x;
                final int i12 = layoutParams.y;
                final int i13 = layoutParams.width;
                final int i14 = layoutParams.height;
                final int i15 = (i13 / 2) + i11 < i9 / 2 ? 0 : i9 - iM762j;
                final int iM6059p = AbstractC3457a.m6059p(i12, m762j(context2, 40.0f), (i10 - iM762j) - m762j(context2, 60.0f));
                c0307j4.f1305p = EnumC0317l1.f1406o;
                c0307j4.f1300k = true;
                try {
                    float f = Settings.Global.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f);
                    j4 = f <= 0.05f ? 0L : (long) (300 * f);
                } catch (Exception unused) {
                    j4 = 300;
                }
                if (j4 > 0) {
                    try {
                        if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) > 0.05f) {
                            final ImageView imageView = new ImageView(context);
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(m762j(context, 22.0f), m762j(context, 22.0f));
                            layoutParams2.gravity = 17;
                            imageView.setLayoutParams(layoutParams2);
                            imageView.setAlpha(0.0f);
                            try {
                                imageView.setImageDrawable(context.getPackageManager().getApplicationIcon(c0307j4.f1292c));
                            } catch (Exception unused2) {
                                imageView.setImageResource(R.drawable.sym_def_app_icon);
                            }
                            frameLayout.addView(imageView);
                            final float fM762j = m762j(context, 14.0f);
                            final float f4 = iM762j / 2.0f;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.setDuration(j4);
                            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.6f));
                            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: D2.i1
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    WindowManager windowManager2 = windowManager;
                                    FrameLayout frameLayout2 = c0312k1;
                                    float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "va", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                    int i16 = i11;
                                    int i17 = (int) (((i15 - i16) * fFloatValue) + i16);
                                    WindowManager.LayoutParams layoutParams3 = layoutParams;
                                    layoutParams3.x = i17;
                                    int i18 = i12;
                                    layoutParams3.y = (int) (((iM6059p - i18) * fFloatValue) + i18);
                                    int i19 = i13;
                                    int i20 = iM762j;
                                    int i21 = (int) (((i20 - i19) * fFloatValue) + i19);
                                    if (i21 < i20) {
                                        i21 = i20;
                                    }
                                    layoutParams3.width = i21;
                                    int i22 = i14;
                                    int i23 = (int) (((i20 - i22) * fFloatValue) + i22);
                                    if (i23 >= i20) {
                                        i20 = i23;
                                    }
                                    layoutParams3.height = i20;
                                    C0307j1 c0307j5 = c0307j4;
                                    AppWidgetHostView appWidgetHostView = c0307j5.f1307r;
                                    if (appWidgetHostView != null) {
                                        appWidgetHostView.setAlpha(AbstractC3457a.m6058o(1.0f - (1.8f * fFloatValue), 0.0f, 1.0f) * c0307j5.f1299j);
                                    }
                                    imageView.setAlpha(AbstractC3457a.m6058o((fFloatValue - 0.4f) * 1.67f, 0.0f, 1.0f));
                                    GradientDrawable gradientDrawable = c0307j5.f1310u;
                                    if (gradientDrawable != null) {
                                        float f5 = f4;
                                        float f6 = fM762j;
                                        gradientDrawable.setCornerRadius(((f5 - f6) * fFloatValue) + f6);
                                    }
                                    try {
                                        windowManager2.updateViewLayout(frameLayout2, layoutParams3);
                                    } catch (Exception unused3) {
                                    }
                                }
                            });
                            context2 = context;
                            valueAnimatorOfFloat.addListener(new C0322m1(c0307j4, windowManager, c0312k1, context2, i15, iM6059p));
                            c0307j4.f1306q = valueAnimatorOfFloat;
                            valueAnimatorOfFloat.start();
                        }
                    } catch (Exception unused3) {
                    }
                }
                context2 = context;
                try {
                    windowManager.removeView(c0312k1);
                } catch (Exception unused4) {
                }
                c0307j4.f1308s = null;
                c0307j4.f1311v = null;
                c0307j4.f1309t = null;
                m746M(context2, c0307j4, Integer.valueOf(i15), Integer.valueOf(iM6059p));
                c0307j4.f1305p = EnumC0317l1.f1407p;
                if (c0307j4.f1304o) {
                    m751R(context2);
                }
                m745L(context2, c0307j4);
            }
            i7 = i8;
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m736C(Context context) {
        RunnableC0185H runnableC0185H = new RunnableC0185H(context, 12);
        if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
            runnableC0185H.run();
        } else {
            f1585e.post(runnableC0185H);
        }
    }

    /* JADX INFO: renamed from: D */
    public static float m737D(Context context, int i4) {
        float f = context.getResources().getDisplayMetrics().density;
        return f > 0.0f ? i4 / f : i4;
    }

    /* JADX INFO: renamed from: E */
    public static void m738E(C0307j1 c0307j1) {
        RunnableC0104c runnableC0104c = c0307j1.f1288A;
        Handler handler = f1585e;
        if (runnableC0104c != null) {
            handler.removeCallbacks(runnableC0104c);
        }
        RunnableC0104c runnableC0104c2 = new RunnableC0104c(7, c0307j1);
        c0307j1.f1288A = runnableC0104c2;
        handler.postDelayed(runnableC0104c2, 5000L);
    }

    /* JADX INFO: renamed from: F */
    public static List m739F(Context context, String str) {
        String string;
        JSONArray jSONArrayOptJSONArray;
        if (str != null && (string = AbstractC0437g.m1008E0(str).toString()) != null && string.length() != 0 && !string.equals("all")) {
            if (!string.equals("last_active")) {
                int i4 = 0;
                if (AbstractC0444n.m1036d0(string, "preset:", false)) {
                    String strSubstring = string.substring(7);
                    AbstractC3284h.m5897d(strSubstring, "substring(...)");
                    String string2 = AbstractC0437g.m1008E0(strSubstring).toString();
                    String strM768p = m768p(context, "floatwidget_presets", "");
                    if (!AbstractC0437g.m1019r0(strM768p)) {
                        try {
                            JSONArray jSONArray = new JSONArray(strM768p);
                            int length = jSONArray.length();
                            for (int i5 = 0; i5 < length; i5++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                                if (AbstractC3284h.m5894a(jSONObject.optString("id"), string2) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("widgetIds")) != null) {
                                    ArrayList arrayList = new ArrayList();
                                    int length2 = jSONArrayOptJSONArray.length();
                                    for (int i6 = 0; i6 < length2; i6++) {
                                        String string3 = jSONArrayOptJSONArray.getString(i6);
                                        AbstractC3284h.m5897d(string3, "getString(...)");
                                        String string4 = AbstractC0437g.m1008E0(string3).toString();
                                        if (string4.length() > 0) {
                                            arrayList.add(string4);
                                        }
                                    }
                                    return arrayList;
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                List listM1026y0 = AbstractC0437g.m1026y0(string, new String[]{","}, 6);
                ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
                Iterator it = listM1026y0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(AbstractC0437g.m1008E0((String) it.next()).toString());
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                while (i4 < size) {
                    Object obj = arrayList2.get(i4);
                    i4++;
                    if (((String) obj).length() > 0) {
                        arrayList3.add(obj);
                    }
                }
                return arrayList3;
            }
            String str2 = f1584d;
            if (str2 == null) {
                C0307j1 c0307j1 = (C0307j1) AbstractC2349l.m4553Y(f1583c);
                str2 = c0307j1 != null ? c0307j1.f1290a : null;
            }
            if (str2 != null) {
                return AbstractC2350m.m4591t(str2);
            }
        }
        return C2357t.f8136i;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d9  */
    /* JADX INFO: renamed from: G */
    public static void m740G(Context context, String str, boolean z4) {
        int i4;
        AppWidgetProviderInfo appWidgetInfo;
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(str, "widgetId");
        ArrayList arrayList = f1583c;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                C0307j1 c0307j1 = (C0307j1) obj;
                if (c0307j1.f1290a.equals(str) || AbstractC3284h.m5894a(String.valueOf(c0307j1.f1291b), str)) {
                    return;
                }
            }
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
        String string = sharedPreferences.getString("flutter.feature_config_floatwidget_saved_configs", "");
        if (string == null) {
            string = "";
        }
        String string2 = sharedPreferences2.getString("feature_config_floatwidget_saved_configs", string);
        String str2 = string2 != null ? string2 : "";
        if (AbstractC0437g.m1019r0(str2)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str2);
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            int length = jSONArray.length();
            for (0; i4 < length; i4 + 1) {
                JSONObject jSONObject = jSONArray.getJSONObject(i4);
                String strOptString = jSONObject.optString("id");
                String strValueOf = String.valueOf(jSONObject.optInt("appWidgetId"));
                i4 = (AbstractC3284h.m5894a(strOptString, str) || AbstractC3284h.m5894a(strValueOf, str)) ? 0 : i4 + 1;
                int iOptInt = jSONObject.optInt("appWidgetId");
                String strOptString2 = jSONObject.optString("providerPackage");
                if (strOptString2.length() == 0) {
                    strOptString2 = jSONObject.optString("packageName");
                }
                String strOptString3 = jSONObject.optString("providerClass");
                if (strOptString3.length() == 0) {
                    strOptString3 = jSONObject.optString("className");
                }
                AbstractC3284h.m5895b(strOptString2);
                if (!AbstractC0437g.m1019r0(strOptString2)) {
                    AbstractC3284h.m5895b(strOptString3);
                    if (AbstractC0437g.m1019r0(strOptString3)) {
                        if (iOptInt > 0 && (appWidgetInfo = appWidgetManager.getAppWidgetInfo(iOptInt)) != null) {
                            strOptString2 = appWidgetInfo.provider.getPackageName();
                            strOptString3 = appWidgetInfo.provider.getClassName();
                        }
                    }
                } else if (iOptInt > 0) {
                    strOptString2 = appWidgetInfo.provider.getPackageName();
                    strOptString3 = appWidgetInfo.provider.getClassName();
                }
                C2239f c2239fM765m = m765m(context);
                int iIntValue = ((Number) c2239fM765m.f7683i).intValue();
                int iIntValue2 = ((Number) c2239fM765m.f7684j).intValue();
                float fM767o = m767o(context, 1.0f);
                boolean zM766n = m766n(context, "floatwidget_default_snap_edges", true);
                boolean zM766n2 = m766n(context, "floatwidget_default_pass_through", false);
                boolean zM766n3 = m766n(context, "floatwidget_default_auto_hide_keyboard", true);
                String str3 = strOptString2;
                boolean zM766n4 = m766n(context, "floatwidget_default_haptic", true);
                boolean zM777y = m777y(context);
                String strOptString4 = jSONObject.optString("label");
                if (strOptString.length() == 0) {
                    strOptString = strValueOf;
                }
                StringBuilder sb = new StringBuilder();
                String str4 = strOptString3;
                sb.append("feature_config_floatwidget_pos_x_");
                sb.append(strOptString);
                int iM771s = m771s(sharedPreferences, "flutter.feature_config_floatwidget_pos_x_" + strOptString, m771s(sharedPreferences2, sb.toString(), jSONObject.optInt("posX", (context.getResources().getDisplayMetrics().widthPixels - iIntValue) / 2)));
                int iM771s2 = m771s(sharedPreferences, "flutter.feature_config_floatwidget_pos_y_" + strOptString, m771s(sharedPreferences2, "feature_config_floatwidget_pos_y_" + strOptString, jSONObject.optInt("posY", (context.getResources().getDisplayMetrics().heightPixels - iIntValue2) / 3)));
                int iM771s3 = m771s(sharedPreferences, "flutter.feature_config_floatwidget_width_" + strOptString, m771s(sharedPreferences2, "feature_config_floatwidget_width_" + strOptString, jSONObject.optInt("width", iIntValue)));
                int iM771s4 = m771s(sharedPreferences, "flutter.feature_config_floatwidget_height_" + strOptString, m771s(sharedPreferences2, "feature_config_floatwidget_height_" + strOptString, jSONObject.optInt("height", iIntValue2)));
                float fM770r = m770r(sharedPreferences, "flutter.feature_config_floatwidget_opacity_" + strOptString, (float) jSONObject.optDouble("opacity", fM767o));
                boolean zM769q = m769q(sharedPreferences, "flutter.feature_config_floatwidget_passthrough_" + strOptString, jSONObject.optBoolean("isPassThrough", zM766n2));
                boolean zM769q2 = m769q(sharedPreferences, "flutter.feature_config_floatwidget_snapping_" + strOptString, jSONObject.optBoolean("edgeSnapping", zM766n));
                boolean zM769q3 = m769q(sharedPreferences, "flutter.feature_config_floatwidget_autohide_kb_" + strOptString, jSONObject.optBoolean("autoHideKeyboard", zM766n3));
                boolean zM769q4 = m769q(sharedPreferences, "flutter.feature_config_floatwidget_haptic_" + strOptString, jSONObject.optBoolean("hapticEnabled", zM766n4));
                float f = zM777y ? 1.0f : fM770r;
                boolean z5 = zM777y ? false : zM769q2;
                boolean z6 = zM777y ? false : zM769q;
                AbstractC3284h.m5895b(strOptString);
                AbstractC3284h.m5895b(str3);
                AbstractC3284h.m5895b(str4);
                AbstractC3284h.m5895b(strOptString4);
                m748O(context, new C0307j1(strOptString, iOptInt, str3, str4, strOptString4, iM771s, iM771s2, iM771s3, iM771s4, f, z6, z5, zM769q3, zM769q4), z4);
                return;
            }
        } catch (Exception e2) {
            Log.e("FloatWidgetManager", "Error restoring widget " + str + ": " + e2.getMessage(), e2);
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m742I(Context context, boolean z4) {
        AbstractC3284h.m5898e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
        String string = sharedPreferences.getString("flutter.feature_config_floatwidget_active_ids", "");
        if (string == null) {
            string = "";
        }
        String string2 = sharedPreferences2.getString("feature_config_floatwidget_active_ids", string);
        if (string2 == null) {
            string2 = "";
        }
        List listM1026y0 = AbstractC0437g.m1026y0(string2, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
        Iterator it = listM1026y0.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC0437g.m1008E0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                m740G(context, (String) obj2, z4);
            }
        }
        if (f1583c.isEmpty()) {
            String string3 = sharedPreferences.getString("flutter.feature_config_floatwidget_saved_configs", "");
            if (string3 == null) {
                string3 = "";
            }
            String string4 = sharedPreferences2.getString("feature_config_floatwidget_saved_configs", string3);
            String str = string4 != null ? string4 : "";
            if (AbstractC0437g.m1019r0(str)) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i6 = 0; i6 < length; i6++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i6);
                    String strOptString = jSONObject.optString("id");
                    if (strOptString.length() == 0) {
                        strOptString = String.valueOf(jSONObject.optInt("appWidgetId"));
                    }
                    AbstractC3284h.m5895b(strOptString);
                    if (!AbstractC0437g.m1019r0(strOptString)) {
                        m740G(context, strOptString, z4);
                    }
                }
            } catch (Exception e2) {
                AbstractC0025a.m60v("Failed parsing saved configs: ", e2.getMessage(), "FloatWidgetManager");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:48:0x011f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0123  */
    /* JADX WARN: Code duplicated, block: B:52:0x012c  */
    /* JADX WARN: Code duplicated, block: B:55:0x014f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0153  */
    /* JADX WARN: Code duplicated, block: B:58:0x0157  */
    /* JADX WARN: Code duplicated, block: B:93:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
    
        if (android.provider.Settings.Global.getFloat(r26.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.05f) goto L83;
     */
    /* JADX INFO: renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m744K(final Context context, String str) {
        Object obj;
        int i4;
        View view;
        WindowManager.LayoutParams layoutParams;
        final WindowManager windowManager;
        int iIntValue;
        final int i5;
        final int i6;
        final int iM762j;
        final int i7;
        final int i8;
        final int i9;
        final int i10;
        long j4;
        AppWidgetHost appWidgetHostM775w;
        AppWidgetManager appWidgetManager;
        AppWidgetProviderInfo appWidgetProviderInfoM764l;
        AppWidgetManager appWidgetManager2;
        int i11;
        String message;
        String str2;
        int i12;
        final WindowManager.LayoutParams layoutParams2;
        int i13;
        final ImageView imageView;
        C0307j1 c0307j1;
        AbstractC3284h.m5898e(context, "context");
        ArrayList arrayList = f1583c;
        int size = arrayList.size();
        int i14 = 0;
        do {
            if (i14 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i14);
            i14++;
            c0307j1 = (C0307j1) obj;
            if (c0307j1.f1290a.equals(str)) {
                break;
            }
        } while (!AbstractC3284h.m5894a(String.valueOf(c0307j1.f1291b), str));
        final C0307j1 c0307j2 = (C0307j1) obj;
        if (c0307j2 != null && c0307j2.f1300k) {
            f1584d = c0307j2.f1290a;
            c0307j2.m675a();
            i4 = c0307j2.f1291b;
            view = c0307j2.f1312w;
            if (view == null || (layoutParams = c0307j2.f1313x) == null) {
                return;
            }
            C2239f c2239fM773u = m773u(context);
            windowManager = (WindowManager) c2239fM773u.f7683i;
            iIntValue = ((Number) c2239fM773u.f7684j).intValue();
            i5 = layoutParams.x;
            i6 = layoutParams.y;
            iM762j = m762j(context, 36.0f);
            i7 = c0307j2.f1295f;
            i8 = c0307j2.f1296g;
            i9 = c0307j2.f1297h;
            i10 = c0307j2.f1298i;
            j4 = 300;
            try {
                float f = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
                j4 = f <= 0.05f ? 0L : (long) (300 * f);
            } catch (Exception unused) {
            }
            if (j4 > 0) {
            }
            try {
                windowManager.removeView(view);
            } catch (Exception unused2) {
            }
            c0307j2.f1312w = null;
            c0307j2.f1313x = null;
            c0307j2.f1300k = false;
            c0307j2.f1305p = EnumC0317l1.f1401j;
            m748O(context, c0307j2, true);
            if (c0307j2.f1304o) {
                m751R(context);
            }
            m745L(context, c0307j2);
            return;
        }
        return;
        try {
            windowManager.removeView(view);
        } catch (Exception unused3) {
        }
        c0307j2.f1312w = null;
        c0307j2.f1313x = null;
        c0307j2.f1305p = EnumC0317l1.f1408q;
        c0307j2.f1300k = false;
        appWidgetHostM775w = m775w(context);
        appWidgetManager = AppWidgetManager.getInstance(context);
        appWidgetProviderInfoM764l = m764l(context, c0307j2.f1292c, c0307j2.f1293d);
        if (appWidgetProviderInfoM764l == null || i4 <= 0) {
            appWidgetManager2 = appWidgetManager;
            i11 = i4;
        } else {
            i11 = i4;
            appWidgetProviderInfoM764l = appWidgetManager.getAppWidgetInfo(i11);
            appWidgetManager2 = appWidgetManager;
            if (appWidgetProviderInfoM764l != null) {
                String packageName = appWidgetProviderInfoM764l.provider.getPackageName();
                AbstractC3284h.m5897d(packageName, "getPackageName(...)");
                c0307j2.f1292c = packageName;
                String className = appWidgetProviderInfoM764l.provider.getClassName();
                AbstractC3284h.m5897d(className, "getClassName(...)");
                c0307j2.f1293d = className;
            }
        }
        if (appWidgetProviderInfoM764l == null) {
            return;
        }
        try {
            final AppWidgetHostView appWidgetHostViewCreateView = appWidgetHostM775w.createView(context.getApplicationContext(), i11, appWidgetProviderInfoM764l);
            appWidgetHostViewCreateView.setAppWidget(i11, appWidgetProviderInfoM764l);
            c0307j2.f1307r = appWidgetHostViewCreateView;
            appWidgetHostViewCreateView.setAlpha(0.0f);
            final C0312k1 c0312k1 = new C0312k1(context, c0307j2);
            c0307j2.f1308s = c0312k1;
            if (c0307j2.f1301l) {
                i12 = 16778040;
            } else {
                i12 = 16778024;
            }
            if (m734A(context)) {
                i12 |= 524288;
            }
            layoutParams2 = new WindowManager.LayoutParams(iM762j, iM762j, iIntValue, i12, -3);
            layoutParams2.gravity = 8388659;
            layoutParams2.x = i5;
            layoutParams2.y = i6;
            i13 = Build.VERSION.SDK_INT;
            if (i13 >= 30) {
                layoutParams2.layoutInDisplayCutoutMode = 3;
            } else if (i13 >= 28) {
                layoutParams2.layoutInDisplayCutoutMode = 1;
            }
            c0307j2.f1311v = layoutParams2;
            final GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius(m762j(context, 14.0f));
            c0307j2.f1310u = gradientDrawable;
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setBackground(gradientDrawable);
            frameLayout.setClipToOutline(true);
            frameLayout.setAlpha(c0307j2.f1299j);
            c0307j2.f1309t = frameLayout;
            imageView = new ImageView(context);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(m762j(context, 22.0f), m762j(context, 22.0f));
            layoutParams3.gravity = 17;
            imageView.setLayoutParams(layoutParams3);
            imageView.setAlpha(1.0f);
            try {
                imageView.setImageDrawable(context.getPackageManager().getApplicationIcon(c0307j2.f1292c));
            } catch (Exception unused4) {
                imageView.setImageResource(R.drawable.sym_def_app_icon);
            }
            frameLayout.addView(appWidgetHostViewCreateView, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(imageView);
            FrameLayout frameLayoutM757e = m757e(context, c0307j2);
            c0307j2.f1315z = frameLayoutM757e;
            frameLayoutM757e.setVisibility(8);
            frameLayout.addView(frameLayoutM757e);
            c0312k1.addView(frameLayout);
            try {
                windowManager.addView(c0312k1, layoutParams2);
                final float f4 = iM762j / 2.0f;
                final float fM762j = m762j(context, 14.0f);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(j4);
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.6f));
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: D2.h1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        WindowManager windowManager2 = windowManager;
                        C0312k1 c0312k2 = c0312k1;
                        float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "va", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        int i15 = i5;
                        int i16 = (int) (((i7 - i15) * fFloatValue) + i15);
                        WindowManager.LayoutParams layoutParams4 = layoutParams2;
                        layoutParams4.x = i16;
                        int i17 = i6;
                        layoutParams4.y = (int) (((i8 - i17) * fFloatValue) + i17);
                        int i18 = iM762j;
                        float f5 = i18;
                        layoutParams4.width = (int) (((i9 - i18) * fFloatValue) + f5);
                        layoutParams4.height = (int) (((i10 - i18) * fFloatValue) + f5);
                        imageView.setAlpha(AbstractC3457a.m6058o(1.0f - (2.2f * fFloatValue), 0.0f, 1.0f));
                        appWidgetHostViewCreateView.setAlpha(AbstractC3457a.m6058o((fFloatValue - 0.25f) * 1.33f, 0.0f, 1.0f) * c0307j2.f1299j);
                        float f6 = fM762j;
                        float f7 = f4;
                        float f8 = ((f6 - f7) * fFloatValue) + f7;
                        GradientDrawable gradientDrawable2 = gradientDrawable;
                        gradientDrawable2.setCornerRadius(f8);
                        if (fFloatValue > 0.8f) {
                            AppWidgetHost appWidgetHost = C0337p1.f1581a;
                            gradientDrawable2.setStroke(C0337p1.m762j(context, 1.0f), 452984831);
                        }
                        try {
                            windowManager2.updateViewLayout(c0312k2, layoutParams4);
                        } catch (Exception unused5) {
                        }
                    }
                });
                valueAnimatorOfFloat.addListener(new C0327n1(c0307j2, frameLayout, imageView, layoutParams2, i7, i8, i9, i10, windowManager, c0312k1, context, appWidgetHostViewCreateView, appWidgetManager2));
                c0307j2.f1306q = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
            } catch (Exception e2) {
                e = e2;
                message = e.getMessage();
                str2 = "Error adding restoring frame: ";
                AbstractC0025a.m54p(str2, message, "FloatWidgetManager", e);
                return;
            }
        } catch (Exception e4) {
            e = e4;
            message = e.getMessage();
            str2 = "Error creating AppWidgetHostView during restore: ";
        }
        c0307j2.f1312w = null;
        c0307j2.f1313x = null;
        c0307j2.f1305p = EnumC0317l1.f1408q;
        c0307j2.f1300k = false;
        appWidgetHostM775w = m775w(context);
        appWidgetManager = AppWidgetManager.getInstance(context);
        appWidgetProviderInfoM764l = m764l(context, c0307j2.f1292c, c0307j2.f1293d);
        if (appWidgetProviderInfoM764l == null) {
            appWidgetManager2 = appWidgetManager;
            i11 = i4;
        } else {
            appWidgetManager2 = appWidgetManager;
            i11 = i4;
        }
        if (appWidgetProviderInfoM764l == null) {
            return;
        }
        final AppWidgetHostView appWidgetHostViewCreateView2 = appWidgetHostM775w.createView(context.getApplicationContext(), i11, appWidgetProviderInfoM764l);
        appWidgetHostViewCreateView2.setAppWidget(i11, appWidgetProviderInfoM764l);
        c0307j2.f1307r = appWidgetHostViewCreateView2;
        appWidgetHostViewCreateView2.setAlpha(0.0f);
        final C0312k1 c0312k2 = new C0312k1(context, c0307j2);
        c0307j2.f1308s = c0312k2;
        if (c0307j2.f1301l) {
            i12 = 16778040;
        } else {
            i12 = 16778024;
        }
        if (m734A(context)) {
            i12 |= 524288;
        }
        layoutParams2 = new WindowManager.LayoutParams(iM762j, iM762j, iIntValue, i12, -3);
        layoutParams2.gravity = 8388659;
        layoutParams2.x = i5;
        layoutParams2.y = i6;
        i13 = Build.VERSION.SDK_INT;
        if (i13 >= 30) {
            layoutParams2.layoutInDisplayCutoutMode = 3;
        } else if (i13 >= 28) {
            layoutParams2.layoutInDisplayCutoutMode = 1;
        }
        c0307j2.f1311v = layoutParams2;
        final GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(0);
        gradientDrawable2.setCornerRadius(m762j(context, 14.0f));
        c0307j2.f1310u = gradientDrawable2;
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout2.setBackground(gradientDrawable2);
        frameLayout2.setClipToOutline(true);
        frameLayout2.setAlpha(c0307j2.f1299j);
        c0307j2.f1309t = frameLayout2;
        imageView = new ImageView(context);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(m762j(context, 22.0f), m762j(context, 22.0f));
        layoutParams4.gravity = 17;
        imageView.setLayoutParams(layoutParams4);
        imageView.setAlpha(1.0f);
        imageView.setImageDrawable(context.getPackageManager().getApplicationIcon(c0307j2.f1292c));
        frameLayout2.addView(appWidgetHostViewCreateView2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout2.addView(imageView);
        FrameLayout frameLayoutM757e2 = m757e(context, c0307j2);
        c0307j2.f1315z = frameLayoutM757e2;
        frameLayoutM757e2.setVisibility(8);
        frameLayout2.addView(frameLayoutM757e2);
        c0312k2.addView(frameLayout2);
        windowManager.addView(c0312k2, layoutParams2);
        final float f5 = iM762j / 2.0f;
        final float fM762j2 = m762j(context, 14.0f);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(j4);
        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(1.6f));
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: D2.h1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                WindowManager windowManager2 = windowManager;
                C0312k1 c0312k3 = c0312k2;
                float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "va", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                int i15 = i5;
                int i16 = (int) (((i7 - i15) * fFloatValue) + i15);
                WindowManager.LayoutParams layoutParams5 = layoutParams2;
                layoutParams5.x = i16;
                int i17 = i6;
                layoutParams5.y = (int) (((i8 - i17) * fFloatValue) + i17);
                int i18 = iM762j;
                float f6 = i18;
                layoutParams5.width = (int) (((i9 - i18) * fFloatValue) + f6);
                layoutParams5.height = (int) (((i10 - i18) * fFloatValue) + f6);
                imageView.setAlpha(AbstractC3457a.m6058o(1.0f - (2.2f * fFloatValue), 0.0f, 1.0f));
                appWidgetHostViewCreateView2.setAlpha(AbstractC3457a.m6058o((fFloatValue - 0.25f) * 1.33f, 0.0f, 1.0f) * c0307j2.f1299j);
                float f7 = fM762j2;
                float f8 = f5;
                float f9 = ((f7 - f8) * fFloatValue) + f8;
                GradientDrawable gradientDrawable3 = gradientDrawable2;
                gradientDrawable3.setCornerRadius(f9);
                if (fFloatValue > 0.8f) {
                    AppWidgetHost appWidgetHost = C0337p1.f1581a;
                    gradientDrawable3.setStroke(C0337p1.m762j(context, 1.0f), 452984831);
                }
                try {
                    windowManager2.updateViewLayout(c0312k3, layoutParams5);
                } catch (Exception unused5) {
                }
            }
        });
        valueAnimatorOfFloat2.addListener(new C0327n1(c0307j2, frameLayout2, imageView, layoutParams2, i7, i8, i9, i10, windowManager, c0312k2, context, appWidgetHostViewCreateView2, appWidgetManager2));
        c0307j2.f1306q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.start();
        frameLayout2.addView(appWidgetHostViewCreateView2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout2.addView(imageView);
        FrameLayout frameLayoutM757e3 = m757e(context, c0307j2);
        c0307j2.f1315z = frameLayoutM757e3;
        frameLayoutM757e3.setVisibility(8);
        frameLayout2.addView(frameLayoutM757e3);
        c0312k2.addView(frameLayout2);
        windowManager.addView(c0312k2, layoutParams2);
        final float f6 = iM762j / 2.0f;
        final float fM762j3 = m762j(context, 14.0f);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(j4);
        valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(1.6f));
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: D2.h1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                WindowManager windowManager2 = windowManager;
                C0312k1 c0312k3 = c0312k2;
                float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "va", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                int i15 = i5;
                int i16 = (int) (((i7 - i15) * fFloatValue) + i15);
                WindowManager.LayoutParams layoutParams5 = layoutParams2;
                layoutParams5.x = i16;
                int i17 = i6;
                layoutParams5.y = (int) (((i8 - i17) * fFloatValue) + i17);
                int i18 = iM762j;
                float f7 = i18;
                layoutParams5.width = (int) (((i9 - i18) * fFloatValue) + f7);
                layoutParams5.height = (int) (((i10 - i18) * fFloatValue) + f7);
                imageView.setAlpha(AbstractC3457a.m6058o(1.0f - (2.2f * fFloatValue), 0.0f, 1.0f));
                appWidgetHostViewCreateView2.setAlpha(AbstractC3457a.m6058o((fFloatValue - 0.25f) * 1.33f, 0.0f, 1.0f) * c0307j2.f1299j);
                float f8 = fM762j3;
                float f9 = f6;
                float f10 = ((f8 - f9) * fFloatValue) + f9;
                GradientDrawable gradientDrawable3 = gradientDrawable2;
                gradientDrawable3.setCornerRadius(f10);
                if (fFloatValue > 0.8f) {
                    AppWidgetHost appWidgetHost = C0337p1.f1581a;
                    gradientDrawable3.setStroke(C0337p1.m762j(context, 1.0f), 452984831);
                }
                try {
                    windowManager2.updateViewLayout(c0312k3, layoutParams5);
                } catch (Exception unused5) {
                }
            }
        });
        valueAnimatorOfFloat3.addListener(new C0327n1(c0307j2, frameLayout2, imageView, layoutParams2, i7, i8, i9, i10, windowManager, c0312k2, context, appWidgetHostViewCreateView2, appWidgetManager2));
        c0307j2.f1306q = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.start();
    }

    /* JADX INFO: renamed from: L */
    public static void m745L(Context context, C0307j1 c0307j1) {
        int i4;
        int i5;
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(c0307j1, "instance");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("FlutterSharedPreferences", 0).edit();
        String str = c0307j1.f1290a;
        editorEdit.putLong("flutter.feature_config_floatwidget_pos_x_".concat(str), c0307j1.f1295f);
        editorEdit.putLong("flutter.feature_config_floatwidget_pos_y_".concat(str), c0307j1.f1296g);
        editorEdit.putLong("flutter.feature_config_floatwidget_width_".concat(str), c0307j1.f1297h);
        editorEdit.putLong("flutter.feature_config_floatwidget_height_".concat(str), c0307j1.f1298i);
        editorEdit.putFloat("flutter.feature_config_floatwidget_opacity_".concat(str), c0307j1.f1299j);
        editorEdit.putBoolean("flutter.feature_config_floatwidget_minimized_".concat(str), c0307j1.f1300k);
        editorEdit.putBoolean("flutter.feature_config_floatwidget_passthrough_".concat(str), c0307j1.f1301l);
        editorEdit.putBoolean("flutter.feature_config_floatwidget_snapping_".concat(str), c0307j1.f1302m);
        editorEdit.putBoolean("flutter.feature_config_floatwidget_autohide_kb_".concat(str), c0307j1.f1303n);
        editorEdit.putBoolean("flutter.feature_config_floatwidget_haptic_".concat(str), c0307j1.f1304o);
        editorEdit.apply();
        SharedPreferences.Editor editorEdit2 = context.getSharedPreferences("droidlab_prefs", 0).edit();
        editorEdit2.putInt("feature_config_floatwidget_pos_x_".concat(str), c0307j1.f1295f);
        editorEdit2.putInt("feature_config_floatwidget_pos_y_".concat(str), c0307j1.f1296g);
        editorEdit2.putInt("feature_config_floatwidget_width_".concat(str), c0307j1.f1297h);
        editorEdit2.putInt("feature_config_floatwidget_height_".concat(str), c0307j1.f1298i);
        editorEdit2.apply();
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
        String string = sharedPreferences.getString("flutter.feature_config_floatwidget_saved_configs", "");
        if (string == null) {
            string = "";
        }
        String string2 = sharedPreferences2.getString("feature_config_floatwidget_saved_configs", string);
        String str2 = string2 != null ? string2 : "";
        if (!AbstractC0437g.m1019r0(str2)) {
            try {
                JSONArray jSONArray = new JSONArray(str2);
                int length = jSONArray.length();
                while (i4 < length) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i4);
                    String strOptString = jSONObject.optString("id");
                    String strValueOf = String.valueOf(jSONObject.optInt("appWidgetId"));
                    i4 = (AbstractC3284h.m5894a(strOptString, str) || AbstractC3284h.m5894a(strValueOf, str) || ((i5 = c0307j1.f1291b) > 0 && AbstractC3284h.m5894a(strValueOf, String.valueOf(i5)))) ? 0 : i4 + 1;
                    jSONObject.put("posX", c0307j1.f1295f);
                    jSONObject.put("posY", c0307j1.f1296g);
                    jSONObject.put("width", c0307j1.f1297h);
                    jSONObject.put("height", c0307j1.f1298i);
                    jSONObject.put("opacity", c0307j1.f1299j);
                    jSONObject.put("isMinimized", c0307j1.f1300k);
                    jSONObject.put("isPassThrough", c0307j1.f1301l);
                    jSONObject.put("edgeSnapping", c0307j1.f1302m);
                    jSONObject.put("autoHideKeyboard", c0307j1.f1303n);
                    jSONObject.put("hapticEnabled", c0307j1.f1304o);
                    if (!AbstractC0437g.m1019r0(c0307j1.f1292c)) {
                        jSONObject.put("providerPackage", c0307j1.f1292c);
                        jSONObject.put("packageName", c0307j1.f1292c);
                    }
                    if (!AbstractC0437g.m1019r0(c0307j1.f1293d)) {
                        jSONObject.put("providerClass", c0307j1.f1293d);
                        jSONObject.put("className", c0307j1.f1293d);
                    }
                    String string3 = jSONArray.toString();
                    AbstractC3284h.m5897d(string3, "toString(...)");
                    sharedPreferences.edit().putString("flutter.feature_config_floatwidget_saved_configs", string3).apply();
                    sharedPreferences2.edit().putString("feature_config_floatwidget_saved_configs", string3).apply();
                    break;
                }
            } catch (Exception e2) {
                AbstractC0025a.m60v("Error updating saved widget config: ", e2.getMessage(), "FloatWidgetManager");
            }
        }
        m752S(context);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0042  */
    /* JADX WARN: Code duplicated, block: B:15:0x005c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0061  */
    /* JADX WARN: Code duplicated, block: B:20:0x007c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0080  */
    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /* JADX WARN: Code duplicated, block: B:35:0x012b A[Catch: Exception -> 0x014b, TryCatch #0 {Exception -> 0x014b, blocks: (B:29:0x011d, B:32:0x0124, B:40:0x0144, B:41:0x0147, B:35:0x012b, B:37:0x0131), top: B:46:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0131 A[Catch: Exception -> 0x014b, TryCatch #0 {Exception -> 0x014b, blocks: (B:29:0x011d, B:32:0x0124, B:40:0x0144, B:41:0x0147, B:35:0x012b, B:37:0x0131), top: B:46:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[LOOP:0: B:36:0x012f->B:52:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: M */
    public static void m746M(Context context, C0307j1 c0307j1, Integer num, Integer num2) {
        int iIntValue;
        int i4;
        int iM6059p;
        int i5;
        WindowManager.LayoutParams layoutParams;
        int i6;
        ImageView imageView;
        ArrayList arrayList;
        int size;
        Object obj;
        C2239f c2239fM773u = m773u(context);
        WindowManager windowManager = (WindowManager) c2239fM773u.f7683i;
        int iIntValue2 = ((Number) c2239fM773u.f7684j).intValue();
        int iM762j = m762j(context, 36.0f);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i7 = displayMetrics.widthPixels;
        int i8 = displayMetrics.heightPixels;
        int i9 = 0;
        try {
            try {
                if (num == null) {
                    if ((c0307j1.f1297h / 2) + c0307j1.f1295f < i7 / 2) {
                        i4 = 0;
                    } else {
                        iIntValue = i7 - iM762j;
                    }
                    if (num2 != null) {
                        iM6059p = num2.intValue();
                    } else {
                        iM6059p = AbstractC3457a.m6059p(c0307j1.f1296g, m762j(context, 40.0f), (i8 - iM762j) - m762j(context, 60.0f));
                    }
                    if (m734A(context)) {
                        i5 = R.drawable.dropdown_ic_arrow_focused_holo_dark;
                    } else {
                        i5 = 16778024;
                    }
                    layoutParams = new WindowManager.LayoutParams(iM762j, iM762j, iIntValue2, i5, -3);
                    layoutParams.gravity = 8388659;
                    layoutParams.x = i4;
                    layoutParams.y = iM6059p;
                    i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 30) {
                        layoutParams.layoutInDisplayCutoutMode = 3;
                    } else if (i6 >= 28) {
                        layoutParams.layoutInDisplayCutoutMode = 1;
                    }
                    c0307j1.f1313x = layoutParams;
                    FrameLayout frameLayout = new FrameLayout(context);
                    frameLayout.setLayoutParams(new FrameLayout.LayoutParams(iM762j, iM762j));
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    gradientDrawable.setColor(-15592681);
                    gradientDrawable.setStroke(m762j(context, 1.5f), -2136094977);
                    frameLayout.setBackground(gradientDrawable);
                    frameLayout.setElevation(m762j(context, 8.0f));
                    imageView = new ImageView(context);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(m762j(context, 22.0f), m762j(context, 22.0f));
                    layoutParams2.gravity = 17;
                    imageView.setLayoutParams(layoutParams2);
                    imageView.setImageDrawable(context.getPackageManager().getApplicationIcon(c0307j1.f1292c));
                    frameLayout.addView(imageView);
                    c0307j1.f1312w = frameLayout;
                    frameLayout.setOnTouchListener(new ViewOnTouchListenerC0178F0(c0307j1, new C3292p(), new C3292p(), new C3293q(), new C3293q(), new C3291o(), ViewConfiguration.get(context).getScaledTouchSlop(), context, frameLayout));
                    windowManager.addView(frameLayout, layoutParams);
                    arrayList = f1583c;
                    if (arrayList != null || !arrayList.isEmpty()) {
                        size = arrayList.size();
                        while (i9 < size) {
                            obj = arrayList.get(i9);
                            i9++;
                            if (((C0307j1) obj).f1290a.equals(c0307j1.f1290a)) {
                                m745L(context, c0307j1);
                                return;
                            }
                        }
                    }
                    arrayList.add(c0307j1);
                    m745L(context, c0307j1);
                    return;
                }
                iIntValue = num.intValue();
                imageView.setImageDrawable(context.getPackageManager().getApplicationIcon(c0307j1.f1292c));
            } catch (Exception unused) {
                imageView.setImageResource(R.drawable.sym_def_app_icon);
            }
            windowManager.addView(frameLayout, layoutParams);
            arrayList = f1583c;
            if (arrayList != null) {
                size = arrayList.size();
                while (i9 < size) {
                    obj = arrayList.get(i9);
                    i9++;
                    if (((C0307j1) obj).f1290a.equals(c0307j1.f1290a)) {
                    }
                }
                arrayList.add(c0307j1);
            } else {
                size = arrayList.size();
                while (i9 < size) {
                    obj = arrayList.get(i9);
                    i9++;
                    if (((C0307j1) obj).f1290a.equals(c0307j1.f1290a)) {
                    }
                }
                arrayList.add(c0307j1);
            }
            m745L(context, c0307j1);
            return;
        } catch (Exception e2) {
            AbstractC0025a.m54p("Failed adding capsule overlay: ", e2.getMessage(), "FloatWidgetManager", e2);
            return;
        }
        i4 = iIntValue;
        if (num2 != null) {
            iM6059p = num2.intValue();
        } else {
            iM6059p = AbstractC3457a.m6059p(c0307j1.f1296g, m762j(context, 40.0f), (i8 - iM762j) - m762j(context, 60.0f));
        }
        if (m734A(context)) {
            i5 = R.drawable.dropdown_ic_arrow_focused_holo_dark;
        } else {
            i5 = 16778024;
        }
        layoutParams = new WindowManager.LayoutParams(iM762j, iM762j, iIntValue2, i5, -3);
        layoutParams.gravity = 8388659;
        layoutParams.x = i4;
        layoutParams.y = iM6059p;
        i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            layoutParams.layoutInDisplayCutoutMode = 3;
        } else if (i6 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        c0307j1.f1313x = layoutParams;
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(iM762j, iM762j));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(-15592681);
        gradientDrawable2.setStroke(m762j(context, 1.5f), -2136094977);
        frameLayout2.setBackground(gradientDrawable2);
        frameLayout2.setElevation(m762j(context, 8.0f));
        imageView = new ImageView(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(m762j(context, 22.0f), m762j(context, 22.0f));
        layoutParams3.gravity = 17;
        imageView.setLayoutParams(layoutParams3);
        frameLayout2.addView(imageView);
        c0307j1.f1312w = frameLayout2;
        frameLayout2.setOnTouchListener(new ViewOnTouchListenerC0178F0(c0307j1, new C3292p(), new C3292p(), new C3293q(), new C3293q(), new C3291o(), ViewConfiguration.get(context).getScaledTouchSlop(), context, frameLayout2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
    
        if (android.provider.Settings.Global.getFloat(r22.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.05f) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01fc, code lost:
    
        if (android.provider.Settings.Global.getFloat(r22.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.05f) goto L60;
     */
    /* JADX INFO: renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m747N(Context context, boolean z4) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        long j4;
        float f;
        long j5;
        if (m777y(context)) {
            FrameLayout frameLayout3 = f1588h;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
                frameLayout3.setAlpha(0.0f);
                return;
            }
            return;
        }
        if (z4 || m776x()) {
            frameLayout = f1588h;
            if (frameLayout != null) {
                frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, Color.argb(130, 10, 12, 16), Color.argb(220, 10, 12, 16)}));
                f1590j = false;
                frameLayout.setVisibility(0);
                frameLayout.animate().cancel();
                j5 = 120;
                try {
                    float f4 = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
                    j5 = f4 <= 0.05f ? 0L : (long) (120 * f4);
                } catch (Exception unused) {
                }
                if (j5 > 0) {
                }
                frameLayout.setAlpha(1.0f);
                return;
            }
            C2239f c2239fM773u = m773u(context);
            WindowManager windowManager = (WindowManager) c2239fM773u.f7683i;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, m762j(context, 260.0f), ((Number) c2239fM773u.f7684j).intValue(), m734A(context) ? R.drawable.edit_text_holo_light : 16778040, -3);
            layoutParams.gravity = 81;
            layoutParams.x = 0;
            layoutParams.y = 0;
            layoutParams.windowAnimations = 0;
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                layoutParams.layoutInDisplayCutoutMode = 3;
            } else if (i4 >= 28) {
                layoutParams.layoutInDisplayCutoutMode = 1;
            }
            frameLayout2 = new FrameLayout(context);
            frameLayout2.setClipChildren(false);
            frameLayout2.setClipToPadding(false);
            frameLayout2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, Color.argb(130, 10, 12, 16), Color.argb(220, 10, 12, 16)}));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 81;
            layoutParams2.bottomMargin = m762j(context, 40.0f);
            linearLayout.setLayoutParams(layoutParams2);
            FrameLayout frameLayout4 = new FrameLayout(context);
            int iM762j = m762j(context, 48.0f);
            frameLayout4.setLayoutParams(new LinearLayout.LayoutParams(iM762j, iM762j));
            frameLayout4.setClipChildren(false);
            frameLayout4.setClipToPadding(false);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(Color.argb(230, 28, 30, 38));
            gradientDrawable.setStroke(m762j(context, 1.5f), Color.argb(100, 255, 255, 255));
            frameLayout4.setBackground(gradientDrawable);
            TextView textView = new TextView(context);
            textView.setText("✕");
            textView.setTextSize(18.0f);
            textView.setTextColor(-1);
            textView.setGravity(17);
            textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout4.addView(textView);
            linearLayout.addView(frameLayout4);
            TextView textView2 = new TextView(context);
            textView2.setText("Drop to close");
            textView2.setTextSize(11.0f);
            textView2.setTextColor(Color.argb(180, 255, 255, 255));
            textView2.setGravity(17);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.topMargin = m762j(context, 6.0f);
            textView2.setLayoutParams(layoutParams3);
            linearLayout.addView(textView2);
            frameLayout2.addView(linearLayout);
            f1588h = frameLayout2;
            try {
                frameLayout2.setAlpha(0.0f);
                frameLayout2.setVisibility(0);
                windowManager.addView(frameLayout2, layoutParams);
                j4 = 150;
                try {
                    float f5 = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
                    j4 = f5 <= 0.05f ? 0L : (long) (150 * f5);
                } catch (Exception unused2) {
                }
                if (j4 > 0) {
                    try {
                        f = 1.0f;
                    } catch (Exception unused3) {
                        f = 1.0f;
                    }
                } else {
                    f = 1.0f;
                }
                frameLayout2.setAlpha(f);
                return;
            } catch (Exception unused4) {
                return;
            }
        }
        return;
        frameLayout2.animate().alpha(f).setDuration(j4).setInterpolator(new DecelerateInterpolator(1.5f)).start();
        return;
        frameLayout.animate().alpha(1.0f).setDuration(j5).setInterpolator(new DecelerateInterpolator(1.5f)).start();
    }

    /* JADX WARN: Code duplicated, block: B:131:0x03da  */
    /* JADX WARN: Code duplicated, block: B:132:0x03dc  */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03f4, code lost:
    
        if (android.provider.Settings.Global.getFloat(r24.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.05f) goto L142;
     */
    /* JADX INFO: renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m748O(final Context context, final C0307j1 c0307j1, boolean z4) {
        AppWidgetHostView appWidgetHostView;
        final FrameLayout frameLayout;
        Object obj;
        long j4;
        EnumC0317l1 enumC0317l1;
        float f;
        int i4;
        AbstractC3284h.m5898e(context, "context");
        String str = c0307j1.f1290a;
        int i5 = c0307j1.f1291b;
        if (!context.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
            Log.d("FloatWidgetManager", "showWidget: service is inactive. Suppressing float widget.");
            return;
        }
        AppWidgetHost appWidgetHostM775w = m775w(context);
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        AppWidgetProviderInfo appWidgetProviderInfoM764l = m764l(context, c0307j1.f1292c, c0307j1.f1293d);
        if (appWidgetProviderInfoM764l == null && i5 > 0 && (appWidgetProviderInfoM764l = appWidgetManager.getAppWidgetInfo(i5)) != null) {
            String packageName = appWidgetProviderInfoM764l.provider.getPackageName();
            AbstractC3284h.m5897d(packageName, "getPackageName(...)");
            c0307j1.f1292c = packageName;
            String className = appWidgetProviderInfoM764l.provider.getClassName();
            AbstractC3284h.m5897d(className, "getClassName(...)");
            c0307j1.f1293d = className;
        }
        if (appWidgetProviderInfoM764l == null) {
            StringBuilder sbM52n = AbstractC0025a.m52n("Provider info not found for ", c0307j1.f1292c, "/", c0307j1.f1293d, " (appWidgetId=");
            sbM52n.append(i5);
            sbM52n.append("). Package may be uninstalled.");
            Log.w("FloatWidgetManager", sbM52n.toString());
            return;
        }
        C2239f c2239fM773u = m773u(context);
        WindowManager windowManager = (WindowManager) c2239fM773u.f7683i;
        int iIntValue = ((Number) c2239fM773u.f7684j).intValue();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i6 = displayMetrics.widthPixels;
        int i7 = displayMetrics.heightPixels;
        int iM762j = m762j(context, 140.0f);
        int iM762j2 = m762j(context, 100.0f);
        int i8 = (int) (i6 * 0.95f);
        int i9 = (int) (i7 * 0.85f);
        if (c0307j1.f1297h <= 0) {
            c0307j1.f1297h = m762j(context, 300.0f);
        }
        if (c0307j1.f1298i <= 0) {
            c0307j1.f1298i = m762j(context, 220.0f);
        }
        c0307j1.f1297h = AbstractC3457a.m6059p(c0307j1.f1297h, iM762j, i8);
        int iM6059p = AbstractC3457a.m6059p(c0307j1.f1298i, iM762j2, i9);
        c0307j1.f1298i = iM6059p;
        if (c0307j1.f1295f == 0 && c0307j1.f1296g == 0) {
            c0307j1.f1295f = (i6 - c0307j1.f1297h) / 2;
            c0307j1.f1296g = (i7 - iM6059p) / 3;
        }
        int i10 = c0307j1.f1295f;
        int i11 = i6 - c0307j1.f1297h;
        if (i11 < 0) {
            i11 = 0;
        }
        c0307j1.f1295f = AbstractC3457a.m6059p(i10, 0, i11);
        int i12 = c0307j1.f1296g;
        int iM762j3 = m762j(context, 32.0f);
        int i13 = i7 - c0307j1.f1298i;
        int iM762j4 = m762j(context, 32.0f);
        if (i13 < iM762j4) {
            i13 = iM762j4;
        }
        c0307j1.f1296g = AbstractC3457a.m6059p(i12, iM762j3, i13);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = f1583c;
        int size = arrayList2.size();
        int i14 = 0;
        while (i14 < size) {
            Object obj2 = arrayList2.get(i14);
            int i15 = i14 + 1;
            int i16 = size;
            C0307j1 c0307j2 = (C0307j1) obj2;
            if (c0307j2.f1290a.equals(str) || c0307j2.f1300k) {
                i4 = iIntValue;
            } else {
                i4 = iIntValue;
                if (c0307j2.f1305p != EnumC0317l1.f1400i && c0307j2.f1308s != null) {
                    arrayList.add(obj2);
                }
            }
            size = i16;
            i14 = i15;
            iIntValue = i4;
        }
        int i17 = iIntValue;
        if (!arrayList.isEmpty()) {
            int iM762j5 = m762j(context, 16.0f);
            int iM762j6 = m762j(context, 48.0f);
            int iM762j7 = (i7 - c0307j1.f1298i) - m762j(context, 70.0f);
            int size2 = arrayList.size();
            int i18 = 0;
            while (true) {
                if (i18 >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i18);
                int i19 = i18 + 1;
                ArrayList arrayList3 = arrayList;
                C0307j1 c0307j3 = (C0307j1) obj3;
                int i20 = size2;
                if (Math.max(0, Math.min(c0307j1.f1295f + c0307j1.f1297h, c0307j3.f1295f + c0307j3.f1297h) - Math.max(c0307j1.f1295f, c0307j3.f1295f)) * Math.max(0, Math.min(c0307j1.f1296g + c0307j1.f1298i, c0307j3.f1296g + c0307j3.f1298i) - Math.max(c0307j1.f1296g, c0307j3.f1296g)) > Math.min(c0307j1.f1297h * c0307j1.f1298i, c0307j3.f1297h * c0307j3.f1298i) * 0.25f) {
                    C0307j1 c0307j4 = (C0307j1) AbstractC2349l.m4552X(arrayList3);
                    int i21 = c0307j4.f1296g;
                    int iM6059p2 = c0307j4.f1298i + i21 + iM762j5;
                    int iM6059p3 = c0307j1.f1295f;
                    if (iM6059p2 > iM762j7) {
                        iM6059p2 = (i21 - c0307j1.f1298i) - iM762j5;
                    }
                    if (iM6059p2 < iM762j6) {
                        int size3 = arrayList3.size();
                        int iM762j8 = (m762j(context, 28.0f) * size3) + c0307j1.f1295f;
                        int i22 = i6 - c0307j1.f1297h;
                        if (i22 < 0) {
                            i22 = 0;
                        }
                        iM6059p3 = AbstractC3457a.m6059p(iM762j8, 0, i22);
                        iM6059p2 = AbstractC3457a.m6059p((m762j(context, 36.0f) * size3) + iM762j6, iM762j6, iM762j7 < iM762j6 ? iM762j6 : iM762j7);
                    }
                    int i23 = i6 - c0307j1.f1297h;
                    if (i23 < 0) {
                        i23 = 0;
                    }
                    c0307j1.f1295f = AbstractC3457a.m6059p(iM6059p3, 0, i23);
                    if (iM762j7 < iM762j6) {
                        iM762j7 = iM762j6;
                    }
                    c0307j1.f1296g = AbstractC3457a.m6059p(iM6059p2, iM762j6, iM762j7);
                    break;
                }
                i18 = i19;
                arrayList = arrayList3;
                size2 = i20;
            }
        } else {
            break;
            break;
        }
        if (c0307j1.f1300k) {
            m746M(context, c0307j1, null, null);
            return;
        }
        try {
            AppWidgetHostView appWidgetHostViewCreateView = appWidgetHostM775w.createView(context.getApplicationContext(), i5, appWidgetProviderInfoM764l);
            appWidgetHostViewCreateView.setAppWidget(i5, appWidgetProviderInfoM764l);
            c0307j1.f1307r = appWidgetHostViewCreateView;
            int iM737D = (int) m737D(context, c0307j1.f1297h);
            int iM737D2 = (int) m737D(context, c0307j1.f1298i);
            Bundle bundle = new Bundle();
            bundle.putInt("appWidgetMinWidth", iM737D);
            bundle.putInt("appWidgetMaxWidth", iM737D);
            bundle.putInt("appWidgetMinHeight", iM737D2);
            bundle.putInt("appWidgetMaxHeight", iM737D2);
            try {
                appWidgetHostViewCreateView.updateAppWidgetSize(bundle, iM737D, iM737D2, iM737D, iM737D2);
                appWidgetHostView = appWidgetHostViewCreateView;
                try {
                    appWidgetManager.updateAppWidgetOptions(i5, bundle);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                appWidgetHostView = appWidgetHostViewCreateView;
            }
            final C0312k1 c0312k1 = new C0312k1(context, c0307j1);
            c0307j1.f1308s = c0312k1;
            boolean zM777y = m777y(context);
            boolean zM766n = m766n(context, "floatwidget_default_pass_through", c0307j1.f1301l);
            float fM6058o = AbstractC3457a.m6058o(m767o(context, c0307j1.f1299j), 0.2f, 1.0f);
            boolean zM766n2 = m766n(context, "floatwidget_default_snap_edges", c0307j1.f1302m);
            boolean zM766n3 = m766n(context, "floatwidget_default_auto_hide_keyboard", c0307j1.f1303n);
            boolean zM766n4 = m766n(context, "floatwidget_default_haptic", c0307j1.f1304o);
            if (zM777y) {
                zM766n = false;
            }
            c0307j1.f1301l = zM766n;
            if (zM777y) {
                fM6058o = 1.0f;
            }
            c0307j1.f1299j = fM6058o;
            if (zM777y) {
                zM766n2 = false;
            }
            c0307j1.f1302m = zM766n2;
            if (zM777y) {
                zM766n3 = false;
            }
            c0307j1.f1303n = zM766n3;
            c0307j1.f1304o = zM766n4;
            int i24 = zM766n ? 16778040 : 16778024;
            if (m734A(context)) {
                i24 |= 524288;
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(c0307j1.f1297h, c0307j1.f1298i, i17, i24, -3);
            layoutParams.gravity = 8388659;
            layoutParams.x = c0307j1.f1295f;
            layoutParams.y = c0307j1.f1296g;
            int i25 = Build.VERSION.SDK_INT;
            if (i25 >= 30) {
                layoutParams.layoutInDisplayCutoutMode = 3;
            } else if (i25 >= 28) {
                layoutParams.layoutInDisplayCutoutMode = 1;
            }
            c0307j1.f1311v = layoutParams;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius(m762j(context, 14.0f));
            c0307j1.f1310u = gradientDrawable;
            frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setBackground(gradientDrawable);
            frameLayout.setClipToOutline(true);
            frameLayout.setAlpha(zM777y ? 1.0f : c0307j1.f1299j);
            c0307j1.f1309t = frameLayout;
            frameLayout.addView(appWidgetHostView, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayoutM757e = m757e(context, c0307j1);
            c0307j1.f1315z = frameLayoutM757e;
            frameLayoutM757e.setVisibility(8);
            frameLayout.addView(frameLayoutM757e);
            c0312k1.addView(frameLayout);
            if (i25 >= 30) {
                c0312k1.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: D2.c1
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        AbstractC3284h.m5898e(view, "<unused var>");
                        AbstractC3284h.m5898e(windowInsets, "insets");
                        C0307j1 c0307j5 = c0307j1;
                        if (c0307j5.f1303n) {
                            boolean zIsVisible = windowInsets.isVisible(WindowInsets.Type.ime());
                            Context context2 = context;
                            FrameLayout frameLayout2 = frameLayout;
                            C0312k1 c0312k2 = c0312k1;
                            int i26 = 0;
                            long j5 = 0;
                            if (zIsVisible && !c0307j5.f1289B && !c0307j5.f1300k) {
                                c0307j5.f1289B = true;
                                AbstractC3284h.m5898e(context2, "context");
                                try {
                                    float f4 = Settings.Global.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f);
                                    if (f4 > 0.05f) {
                                        j5 = (long) (180 * f4);
                                    }
                                } catch (Exception unused3) {
                                    j5 = 180;
                                }
                                ViewPropertyAnimator viewPropertyAnimatorAlpha = frameLayout2.animate().alpha(0.0f);
                                AppWidgetHost appWidgetHost = C0337p1.f1581a;
                                viewPropertyAnimatorAlpha.translationY(-C0337p1.m762j(context2, 16.0f)).setDuration(j5).setInterpolator(new AccelerateInterpolator(1.4f)).withEndAction(new RunnableC0287f1(c0312k2, i26)).start();
                            } else if (!zIsVisible && c0307j5.f1289B) {
                                c0307j5.f1289B = false;
                                c0312k2.setVisibility(0);
                                AbstractC3284h.m5898e(context2, "context");
                                try {
                                    float f5 = Settings.Global.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f);
                                    if (f5 > 0.05f) {
                                        j5 = (long) (220 * f5);
                                    }
                                } catch (Exception unused4) {
                                    j5 = 220;
                                }
                                frameLayout2.animate().alpha(c0307j5.f1299j).translationY(0.0f).setDuration(j5).setInterpolator(new DecelerateInterpolator(1.6f)).start();
                            }
                        }
                        return windowInsets;
                    }
                });
            }
            try {
                windowManager.addView(c0312k1, layoutParams);
                try {
                    if (!arrayList2.isEmpty()) {
                        int size4 = arrayList2.size();
                        int i26 = 0;
                        do {
                            if (i26 < size4) {
                                obj = arrayList2.get(i26);
                                i26++;
                            }
                        } while (!((C0307j1) obj).f1290a.equals(str));
                        f1584d = str;
                        m745L(context, c0307j1);
                        j4 = 220;
                        f = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
                        if (f <= 0.05f) {
                            j4 = 0;
                        } else {
                            j4 = (long) (220 * f);
                        }
                        enumC0317l1 = EnumC0317l1.f1401j;
                        if (!z4 && j4 > 0) {
                        }
                        frameLayout.setAlpha(c0307j1.f1299j);
                        frameLayout.setScaleX(1.0f);
                        frameLayout.setScaleY(1.0f);
                        frameLayout.setTranslationY(0.0f);
                        c0307j1.f1305p = enumC0317l1;
                        return;
                    }
                    f = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
                    if (f <= 0.05f) {
                        j4 = 0;
                    } else {
                        j4 = (long) (220 * f);
                    }
                } catch (Exception unused3) {
                }
                arrayList2.add(c0307j1);
                f1584d = str;
                m745L(context, c0307j1);
                j4 = 220;
                enumC0317l1 = EnumC0317l1.f1401j;
                if (!z4) {
                }
                frameLayout.setAlpha(c0307j1.f1299j);
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(1.0f);
                frameLayout.setTranslationY(0.0f);
                c0307j1.f1305p = enumC0317l1;
                return;
            } catch (Exception e2) {
                AbstractC0025a.m54p("Error adding FloatWidget to WindowManager: ", e2.getMessage(), "FloatWidgetManager", e2);
                return;
            }
        } catch (Exception e4) {
            AbstractC0025a.m54p("Error creating AppWidgetHostView: ", e4.getMessage(), "FloatWidgetManager", e4);
            return;
        }
        frameLayout.setAlpha(0.0f);
        frameLayout.setScaleX(0.96f);
        frameLayout.setScaleY(0.96f);
        frameLayout.setTranslationY(-m762j(context, 8.0f));
        c0307j1.f1305p = enumC0317l1;
        frameLayout.animate().alpha(c0307j1.f1299j).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(j4).setInterpolator(new DecelerateInterpolator(1.8f)).start();
    }

    /* JADX INFO: renamed from: P */
    public static void m749P() {
        if (f1586f && f1583c.isEmpty()) {
            try {
                AppWidgetHost appWidgetHost = f1581a;
                if (appWidgetHost != null) {
                    appWidgetHost.stopListening();
                }
                f1586f = false;
                Log.d("FloatWidgetManager", "AppWidgetHost stopped listening.");
            } catch (Throwable th) {
                AbstractC0025a.m60v("Failed to stop listening to AppWidgetHost: ", th.getMessage(), "FloatWidgetManager");
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m750Q(Context context, String str) {
        Object obj;
        C0307j1 c0307j1;
        Object obj2;
        int iM6059p;
        C0307j1 c0307j2;
        AbstractC3284h.m5898e(context, "context");
        List<String> listM739F = m739F(context, str);
        boolean zIsEmpty = listM739F.isEmpty();
        ArrayList arrayList = f1583c;
        int i4 = 0;
        if (zIsEmpty) {
            if (arrayList.isEmpty()) {
                m742I(context, false);
                return;
            } else {
                m759g();
                return;
            }
        }
        if (listM739F.size() <= 1) {
            String str2 = (String) AbstractC2349l.m4547S(listM739F);
            int size = arrayList.size();
            int i5 = 0;
            do {
                if (i5 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i5);
                i5++;
                c0307j1 = (C0307j1) obj;
                if (c0307j1.f1290a.equals(str2)) {
                    break;
                }
            } while (!AbstractC3284h.m5894a(String.valueOf(c0307j1.f1291b), str2));
            C0307j1 c0307j3 = (C0307j1) obj;
            if (c0307j3 == null) {
                m740G(context, str2, false);
                return;
            }
            String str3 = c0307j3.f1290a;
            f1584d = str3;
            m760h(context, str3);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj3 = arrayList.get(i6);
            i6++;
            C0307j1 c0307j4 = (C0307j1) obj3;
            if (!listM739F.isEmpty()) {
                for (String str4 : listM739F) {
                    if (AbstractC3284h.m5894a(str4, c0307j4.f1290a) || AbstractC3284h.m5894a(str4, String.valueOf(c0307j4.f1291b))) {
                        arrayList2.add(obj3);
                        break;
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            while (i4 < size3) {
                Object obj4 = arrayList2.get(i4);
                i4++;
                m760h(context, ((C0307j1) obj4).f1290a);
            }
            return;
        }
        if (listM739F.isEmpty()) {
            return;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i7 = displayMetrics.widthPixels;
        int i8 = displayMetrics.heightPixels;
        int iM762j = m762j(context, 52.0f);
        int iM762j2 = (i8 - m762j(context, 68.0f)) - iM762j;
        int iM762j3 = m762j(context, 200.0f);
        if (iM762j2 < iM762j3) {
            iM762j2 = iM762j3;
        }
        char c2 = 3;
        int iM6059p2 = AbstractC3457a.m6059p(listM739F.size(), 1, 3);
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        int size4 = listM739F.size();
        int i9 = 0;
        while (i9 < size4) {
            String str5 = (String) listM739F.get(i9);
            char c4 = c2;
            int size5 = arrayList.size();
            do {
                if (i4 >= size5) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList.get(i4);
                i4++;
                c0307j2 = (C0307j1) obj2;
                if (c0307j2.f1290a.equals(str5)) {
                    break;
                }
            } while (!AbstractC3284h.m5894a(String.valueOf(c0307j2.f1291b), str5));
            C0307j1 c0307j5 = (C0307j1) obj2;
            C2239f c2239fM765m = m765m(context);
            int iIntValue = ((Number) c2239fM765m.f7683i).intValue();
            int iIntValue2 = ((Number) c2239fM765m.f7684j).intValue();
            List list = listM739F;
            if (iM6059p2 != 1) {
                iM6059p = iM6059p2 != 2 ? AbstractC3457a.m6059p((iM762j2 - m762j(context, 24.0f)) / 3, m762j(context, 110.0f), m762j(context, 200.0f)) : AbstractC3457a.m6059p((iM762j2 - m762j(context, 16.0f)) / 2, m762j(context, 140.0f), m762j(context, 260.0f));
            } else {
                if (iIntValue2 > iM762j2) {
                    iIntValue2 = iM762j2;
                }
                iM6059p = iIntValue2;
            }
            int i10 = (int) (i7 * 0.94f);
            if (iIntValue > i10) {
                iIntValue = i10;
            }
            int i11 = (i7 - iIntValue) / 2;
            if (i11 < 0) {
                i11 = 0;
            }
            int iM762j4 = iM6059p2 != 1 ? (((iM6059p2 != 2 ? m762j(context, 12.0f) : m762j(context, 16.0f)) + iM6059p) * i9) + iM762j : (i8 - iM6059p) / 3;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            int i12 = i7;
            int i13 = iM762j;
            int i14 = iM762j2;
            editorEdit.putLong(AbstractC0025a.m58t("flutter.feature_config_floatwidget_pos_x_", str5), i11);
            editorEdit.putLong("flutter.feature_config_floatwidget_pos_y_" + str5, iM762j4);
            editorEdit.putLong("flutter.feature_config_floatwidget_width_" + str5, iIntValue);
            editorEdit.putLong("flutter.feature_config_floatwidget_height_" + str5, iM6059p);
            editorEdit.apply();
            if (c0307j5 != null) {
                c0307j5.f1295f = i11;
                c0307j5.f1296g = iM762j4;
                c0307j5.f1297h = iIntValue;
                c0307j5.f1298i = iM6059p;
                WindowManager.LayoutParams layoutParams = c0307j5.f1311v;
                if (layoutParams != null) {
                    layoutParams.x = i11;
                    layoutParams.y = iM762j4;
                    layoutParams.width = iIntValue;
                    layoutParams.height = iM6059p;
                    try {
                        ((WindowManager) m773u(context).f7683i).updateViewLayout(c0307j5.f1308s, layoutParams);
                    } catch (Exception unused) {
                    }
                }
                if (c0307j5.f1300k) {
                    m744K(context, c0307j5.f1290a);
                }
            } else {
                m740G(context, str5, false);
            }
            i9++;
            c2 = c4;
            i8 = i8;
            listM739F = list;
            i7 = i12;
            iM762j = i13;
            iM762j2 = i14;
            i4 = 0;
        }
    }

    /* JADX INFO: renamed from: R */
    public static void m751R(Context context) {
        Vibrator defaultVibrator;
        try {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 31) {
                Object systemService = context.getSystemService("vibrator_manager");
                VibratorManager vibratorManagerM187b = AbstractC0100a.m184C(systemService) ? AbstractC0100a.m187b(systemService) : null;
                if (vibratorManagerM187b == null || (defaultVibrator = vibratorManagerM187b.getDefaultVibrator()) == null) {
                    return;
                }
                defaultVibrator.vibrate(VibrationEffect.createPredefined(2));
                return;
            }
            Object systemService2 = context.getSystemService("vibrator");
            Vibrator vibrator = systemService2 instanceof Vibrator ? (Vibrator) systemService2 : null;
            if (i4 >= 29) {
                if (vibrator != null) {
                    vibrator.vibrate(VibrationEffect.createPredefined(2));
                }
            } else if (vibrator != null) {
                vibrator.vibrate(20L);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: S */
    public static void m752S(Context context) {
        int i4 = 0;
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        ArrayList arrayList = f1583c;
        ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(arrayList));
        int size = arrayList.size();
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            arrayList2.add(((C0307j1) obj).f1290a);
        }
        sharedPreferences.edit().putString("flutter.feature_config_floatwidget_active_ids", AbstractC2349l.m4551W(arrayList2, ",", null, null, null, 62)).apply();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX INFO: renamed from: a */
    public static final void m753a(C0307j1 c0307j1) {
        Context context;
        GradientDrawable gradientDrawable;
        if (c0307j1.f1314y) {
            return;
        }
        c0307j1.f1314y = true;
        if (c0307j1.f1305p != EnumC0317l1.f1403l) {
            c0307j1.f1305p = EnumC0317l1.f1402k;
        }
        FrameLayout frameLayout = c0307j1.f1309t;
        if (frameLayout != null && (context = frameLayout.getContext()) != null && (gradientDrawable = c0307j1.f1310u) != null) {
            gradientDrawable.setStroke(m762j(context, 1.5f), -2136094977);
        }
        FrameLayout frameLayout2 = c0307j1.f1315z;
        if (frameLayout2 == null) {
            return;
        }
        Context context2 = frameLayout2.getContext();
        frameLayout2.setVisibility(0);
        AbstractC3284h.m5895b(context2);
        long j4 = 150;
        try {
            float f = Settings.Global.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f);
            j4 = f <= 0.05f ? 0L : (long) (150 * f);
        } catch (Exception unused) {
        }
        if (j4 > 0) {
            try {
                if (Settings.Global.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.05f) {
                    frameLayout2.setAlpha(1.0f);
                    frameLayout2.setScaleX(1.0f);
                    frameLayout2.setScaleY(1.0f);
                } else {
                    frameLayout2.setAlpha(0.0f);
                    frameLayout2.setScaleX(0.96f);
                    frameLayout2.setScaleY(0.96f);
                    frameLayout2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(j4).setInterpolator(new DecelerateInterpolator(1.5f)).start();
                }
            } catch (Exception unused2) {
            }
        } else {
            frameLayout2.setAlpha(1.0f);
            frameLayout2.setScaleX(1.0f);
            frameLayout2.setScaleY(1.0f);
        }
        m738E(c0307j1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (android.provider.Settings.Global.getFloat(r11.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.05f) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009d, code lost:
    
        if (android.provider.Settings.Global.getFloat(r11.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.05f) goto L46;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m754b(Context context, C0307j1 c0307j1) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        c0307j1.m675a();
        c0307j1.f1305p = EnumC0317l1.f1409r;
        AbstractC3284h.m5898e(context, "context");
        long j4 = 180;
        try {
            float f = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            j4 = f <= 0.05f ? 0L : (long) (180 * f);
        } catch (Exception unused) {
        }
        boolean z4 = c0307j1.f1300k;
        ArrayList arrayList = f1583c;
        if (z4) {
            frameLayout2 = c0307j1.f1312w;
            if (frameLayout2 != null && j4 > 0) {
            }
            m761i(context, c0307j1);
            arrayList.remove(c0307j1);
            m752S(context);
            if (arrayList.isEmpty()) {
                m749P();
                return;
            }
            return;
        }
        C0312k1 c0312k1 = c0307j1.f1308s;
        frameLayout = c0307j1.f1309t;
        if (c0312k1 != null && frameLayout != null && j4 > 0) {
        }
        m761i(context, c0307j1);
        arrayList.remove(c0307j1);
        m752S(context);
        if (arrayList.isEmpty()) {
            m749P();
            return;
        }
        return;
        int i4 = context.getResources().getDisplayMetrics().widthPixels;
        WindowManager.LayoutParams layoutParams = c0307j1.f1311v;
        int i5 = layoutParams != null ? layoutParams.x : c0307j1.f1295f;
        frameLayout.animate().scaleX(0.94f).scaleY(0.94f).alpha(0.0f).translationX(i5 < (i4 - i5) - (layoutParams != null ? layoutParams.width : c0307j1.f1297h) ? -m762j(context, 20.0f) : m762j(context, 20.0f)).setDuration(j4).setInterpolator(new DecelerateInterpolator(1.4f)).withEndAction(new RunnableC0267b1(context, c0307j1, 0)).start();
        return;
        frameLayout2.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(j4).setInterpolator(new AccelerateInterpolator(1.5f)).withEndAction(new RunnableC0267b1(context, c0307j1, 2)).start();
    }

    /* JADX INFO: renamed from: c */
    public static void m755c(final MainActivity mainActivity) {
        AbstractC3284h.m5898e(mainActivity, "context");
        final float fM6058o = AbstractC3457a.m6058o(m767o(mainActivity, 1.0f), 0.2f, 1.0f);
        final boolean zM766n = m766n(mainActivity, "floatwidget_default_snap_edges", true);
        final boolean zM766n2 = m766n(mainActivity, "floatwidget_default_pass_through", false);
        final boolean zM766n3 = m766n(mainActivity, "floatwidget_default_auto_hide_keyboard", true);
        final boolean zM766n4 = m766n(mainActivity, "floatwidget_default_haptic", true);
        C2239f c2239fM765m = m765m(mainActivity);
        ((Number) c2239fM765m.f7683i).intValue();
        ((Number) c2239fM765m.f7684j).intValue();
        f1585e.post(new Runnable() { // from class: D2.g1
            @Override // java.lang.Runnable
            public final void run() {
                for (C0307j1 c0307j1 : AbstractC2349l.m4560f0(C0337p1.f1583c)) {
                    float f = fM6058o;
                    c0307j1.f1299j = f;
                    c0307j1.f1302m = zM766n;
                    boolean z4 = zM766n2;
                    c0307j1.f1301l = z4;
                    c0307j1.f1303n = zM766n3;
                    c0307j1.f1304o = zM766n4;
                    FrameLayout frameLayout = c0307j1.f1309t;
                    if (frameLayout != null) {
                        frameLayout.setAlpha(f);
                    }
                    WindowManager.LayoutParams layoutParams = c0307j1.f1311v;
                    if (layoutParams != null) {
                        AppWidgetHost appWidgetHost = C0337p1.f1581a;
                        WindowManager windowManager = (WindowManager) C0337p1.m773u(mainActivity).f7683i;
                        int i4 = layoutParams.flags;
                        int i5 = z4 ? i4 | 16 : i4 & (-17);
                        layoutParams.flags = i5;
                        if (i4 != i5) {
                            try {
                                windowManager.updateViewLayout(c0307j1.f1308s, layoutParams);
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static void m756d(Context context, float f, float f4, C0307j1 c0307j1) {
        FrameLayout frameLayout;
        boolean zM778z;
        GradientDrawable gradientDrawable;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorScaleX2;
        ViewPropertyAnimator viewPropertyAnimatorScaleY2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        if (m777y(context) || (frameLayout = f1588h) == null || f1590j || frameLayout.getVisibility() != 0 || !m776x() || (zM778z = m778z(context, f, f4, c0307j1)) == f1589i) {
            return;
        }
        f1589i = zM778z;
        View childAt = frameLayout.getChildAt(0);
        LinearLayout linearLayout = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
        View childAt2 = linearLayout != null ? linearLayout.getChildAt(0) : null;
        FrameLayout frameLayout2 = childAt2 instanceof FrameLayout ? (FrameLayout) childAt2 : null;
        if (frameLayout2 != null && (viewPropertyAnimatorAnimate3 = frameLayout2.animate()) != null) {
            viewPropertyAnimatorAnimate3.cancel();
        }
        long j4 = 120;
        try {
            float f5 = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            j4 = f5 <= 0.05f ? 0L : (long) (120 * f5);
        } catch (Exception unused) {
        }
        if (!zM778z) {
            if (frameLayout2 != null && (viewPropertyAnimatorAnimate = frameLayout2.animate()) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(j4)) != null) {
                duration.start();
            }
            Drawable background = frameLayout2 != null ? frameLayout2.getBackground() : null;
            gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(Color.argb(230, 28, 30, 38));
                gradientDrawable.setStroke(m762j(context, 1.5f), Color.argb(100, 255, 255, 255));
                return;
            }
            return;
        }
        m751R(context);
        if (frameLayout2 != null && (viewPropertyAnimatorAnimate2 = frameLayout2.animate()) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorAnimate2.scaleX(1.18f)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(1.18f)) != null && (duration2 = viewPropertyAnimatorScaleY2.setDuration(j4)) != null && (interpolator = duration2.setInterpolator(new OvershootInterpolator(1.3f))) != null) {
            interpolator.start();
        }
        Drawable background2 = frameLayout2 != null ? frameLayout2.getBackground() : null;
        gradientDrawable = background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(Color.argb(230, 220, 53, 69));
            gradientDrawable.setStroke(m762j(context, 2.0f), -1);
        }
    }

    /* JADX INFO: renamed from: e */
    public static FrameLayout m757e(final Context context, final C0307j1 c0307j1) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.argb(30, 18, 19, 23));
        gradientDrawable.setCornerRadius(m762j(context, 14.0f));
        gradientDrawable.setStroke(m762j(context, 2.0f), -2136094977);
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, m762j(context, 36.0f));
        layoutParams.gravity = 48;
        layoutParams.setMargins(m762j(context, 8.0f), m762j(context, 6.0f), m762j(context, 8.0f), 0);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(context);
        textView.setText(c0307j1.f1294e);
        textView.setTextSize(11.0f);
        textView.setTextColor(-1);
        textView.setGravity(16);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(Color.argb(200, 25, 29, 38));
        gradientDrawable2.setCornerRadius(m762j(context, 4.0f));
        textView.setBackground(gradientDrawable2);
        textView.setPadding(m762j(context, 8.0f), m762j(context, 3.0f), m762j(context, 8.0f), m762j(context, 3.0f));
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(textView);
        frameLayout.addView(linearLayout);
        TextView textView2 = new TextView(context);
        textView2.setText("◢");
        textView2.setTextSize(16.0f);
        textView2.setTextColor(-5388545);
        textView2.setGravity(17);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(m762j(context, 32.0f), m762j(context, 32.0f));
        layoutParams2.gravity = 8388693;
        layoutParams2.setMargins(0, 0, m762j(context, 4.0f), m762j(context, 4.0f));
        textView2.setLayoutParams(layoutParams2);
        frameLayout.addView(textView2);
        final C3292p c3292p = new C3292p();
        final C3292p c3292p2 = new C3292p();
        final C3293q c3293q = new C3293q();
        final C3293q c3293q2 = new C3293q();
        textView2.setOnTouchListener(new View.OnTouchListener() { // from class: D2.d1
            /* JADX WARN: Code duplicated, block: B:20:0x00b1 A[Catch: Exception -> 0x00bb, TryCatch #0 {Exception -> 0x00bb, blocks: (B:18:0x00ad, B:20:0x00b1, B:21:0x00b6), top: B:31:0x00ad }] */
            /* JADX WARN: Code duplicated, block: B:24:0x00bf  */
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int iM737D;
                int iM737D2;
                Bundle bundle;
                AppWidgetHostView appWidgetHostView;
                AppWidgetHost appWidgetHost = C0337p1.f1581a;
                C0307j1 c0307j2 = c0307j1;
                C0337p1.m738E(c0307j2);
                int actionMasked = motionEvent.getActionMasked();
                C3292p c3292p3 = c3292p;
                C3292p c3292p4 = c3292p2;
                C3293q c3293q3 = c3293q;
                C3293q c3293q4 = c3293q2;
                if (actionMasked == 0) {
                    c0307j2.m675a();
                    c0307j2.f1305p = EnumC0317l1.f1404m;
                    c3292p3.f11161i = motionEvent.getRawX();
                    c3292p4.f11161i = motionEvent.getRawY();
                    c3293q3.f11162i = c0307j2.f1297h;
                    c3293q4.f11162i = c0307j2.f1298i;
                    return true;
                }
                Context context2 = context;
                if (actionMasked == 1) {
                    c0307j2.f1305p = EnumC0317l1.f1401j;
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context2);
                    iM737D = (int) C0337p1.m737D(context2, c0307j2.f1297h);
                    iM737D2 = (int) C0337p1.m737D(context2, c0307j2.f1298i);
                    bundle = new Bundle();
                    bundle.putInt("appWidgetMinWidth", iM737D);
                    bundle.putInt("appWidgetMaxWidth", iM737D);
                    bundle.putInt("appWidgetMinHeight", iM737D2);
                    bundle.putInt("appWidgetMaxHeight", iM737D2);
                    try {
                        appWidgetHostView = c0307j2.f1307r;
                        if (appWidgetHostView != null) {
                            appWidgetHostView.updateAppWidgetSize(bundle, iM737D, iM737D2, iM737D, iM737D2);
                        }
                        appWidgetManager.updateAppWidgetOptions(c0307j2.f1291b, bundle);
                    } catch (Exception unused) {
                    }
                    if (c0307j2.f1304o) {
                        C0337p1.m751R(context2);
                    }
                    C0337p1.m745L(context2, c0307j2);
                } else if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return false;
                    }
                    c0307j2.f1305p = EnumC0317l1.f1401j;
                    AppWidgetManager appWidgetManager2 = AppWidgetManager.getInstance(context2);
                    iM737D = (int) C0337p1.m737D(context2, c0307j2.f1297h);
                    iM737D2 = (int) C0337p1.m737D(context2, c0307j2.f1298i);
                    bundle = new Bundle();
                    bundle.putInt("appWidgetMinWidth", iM737D);
                    bundle.putInt("appWidgetMaxWidth", iM737D);
                    bundle.putInt("appWidgetMinHeight", iM737D2);
                    bundle.putInt("appWidgetMaxHeight", iM737D2);
                    appWidgetHostView = c0307j2.f1307r;
                    if (appWidgetHostView != null) {
                        appWidgetHostView.updateAppWidgetSize(bundle, iM737D, iM737D2, iM737D, iM737D2);
                    }
                    appWidgetManager2.updateAppWidgetOptions(c0307j2.f1291b, bundle);
                    if (c0307j2.f1304o) {
                        C0337p1.m751R(context2);
                    }
                    C0337p1.m745L(context2, c0307j2);
                } else {
                    int rawX = (int) (motionEvent.getRawX() - c3292p3.f11161i);
                    int rawY = (int) (motionEvent.getRawY() - c3292p4.f11161i);
                    DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                    int i4 = (int) (displayMetrics.widthPixels * 0.98f);
                    int i5 = (int) (displayMetrics.heightPixels * 0.9f);
                    int iM762j = C0337p1.m762j(context2, 140.0f);
                    int iM762j2 = C0337p1.m762j(context2, 100.0f);
                    int iM6059p = AbstractC3457a.m6059p(c3293q3.f11162i + rawX, iM762j, i4);
                    int iM6059p2 = AbstractC3457a.m6059p(c3293q4.f11162i + rawY, iM762j2, i5);
                    c0307j2.f1297h = iM6059p;
                    c0307j2.f1298i = iM6059p2;
                    WindowManager.LayoutParams layoutParams3 = c0307j2.f1311v;
                    if (layoutParams3 != null) {
                        layoutParams3.width = iM6059p;
                        layoutParams3.height = iM6059p2;
                        try {
                            ((WindowManager) C0337p1.m773u(context2).f7683i).updateViewLayout(c0307j2.f1308s, layoutParams3);
                        } catch (Exception unused2) {
                        }
                    }
                }
                return true;
            }
        });
        return frameLayout;
    }

    /* JADX INFO: renamed from: f */
    public static void m758f(MainActivity mainActivity, String str) {
        AbstractC3284h.m5898e(mainActivity, "context");
        m760h(mainActivity, str);
        SharedPreferences sharedPreferences = mainActivity.getSharedPreferences("FlutterSharedPreferences", 0);
        String string = sharedPreferences.getString("flutter.feature_config_floatwidget_saved_configs", "");
        String str2 = string != null ? string : "";
        if (str2.length() > 0) {
            try {
                JSONArray jSONArray = new JSONArray(str2);
                JSONArray jSONArray2 = new JSONArray();
                int length = jSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i4);
                    String strOptString = jSONObject.optString("id");
                    String strValueOf = String.valueOf(jSONObject.optInt("appWidgetId"));
                    if (AbstractC3284h.m5894a(strOptString, str) || AbstractC3284h.m5894a(strValueOf, str)) {
                        int iOptInt = jSONObject.optInt("appWidgetId");
                        if (iOptInt != 0) {
                            try {
                                AppWidgetHost appWidgetHost = f1581a;
                                if (appWidgetHost != null) {
                                    appWidgetHost.deleteAppWidgetId(iOptInt);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    } else {
                        jSONArray2.put(jSONObject);
                    }
                }
                sharedPreferences.edit().putString("flutter.feature_config_floatwidget_saved_configs", jSONArray2.toString()).apply();
            } catch (Exception e2) {
                AbstractC0025a.m60v("Failed deleting saved widget config: ", e2.getMessage(), "FloatWidgetManager");
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m759g() {
        RunnableC0083I runnableC0083I = new RunnableC0083I(5);
        if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
            runnableC0083I.run();
        } else {
            f1585e.post(runnableC0083I);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m760h(Context context, String str) {
        Object obj;
        C0307j1 c0307j1;
        AbstractC3284h.m5898e(context, "context");
        ArrayList arrayList = f1583c;
        int size = arrayList.size();
        int i4 = 0;
        do {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i4);
            i4++;
            c0307j1 = (C0307j1) obj;
            if (c0307j1.f1290a.equals(str)) {
                break;
            }
        } while (!AbstractC3284h.m5894a(String.valueOf(c0307j1.f1291b), str));
        C0307j1 c0307j2 = (C0307j1) obj;
        if (c0307j2 == null) {
            return;
        }
        m754b(context, c0307j2);
    }

    /* JADX INFO: renamed from: i */
    public static void m761i(Context context, C0307j1 c0307j1) {
        FrameLayout frameLayout;
        WindowManager windowManager = (WindowManager) m773u(context).f7683i;
        C0312k1 c0312k1 = c0307j1.f1308s;
        if (c0312k1 != null) {
            try {
                try {
                    windowManager.removeView(c0312k1);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                Object systemService = context.getSystemService("window");
                WindowManager windowManager2 = systemService instanceof WindowManager ? (WindowManager) systemService : null;
                if (windowManager2 != null) {
                    windowManager2.removeView(c0312k1);
                }
            }
        }
        FrameLayout frameLayout2 = c0307j1.f1312w;
        if (frameLayout2 != null) {
            try {
                try {
                    windowManager.removeView(frameLayout2);
                } catch (Exception unused3) {
                }
            } catch (Exception unused4) {
                Object systemService2 = context.getSystemService("window");
                WindowManager windowManager3 = systemService2 instanceof WindowManager ? (WindowManager) systemService2 : null;
                if (windowManager3 != null) {
                    windowManager3.removeView(frameLayout2);
                }
            }
        }
        c0307j1.f1308s = null;
        c0307j1.f1312w = null;
        c0307j1.f1309t = null;
        c0307j1.f1315z = null;
        c0307j1.f1305p = EnumC0317l1.f1400i;
        if (!f1583c.isEmpty() || (frameLayout = f1588h) == null) {
            return;
        }
        try {
            try {
                windowManager.removeView(frameLayout);
            } catch (Exception unused5) {
            }
        } catch (Exception unused6) {
            Object systemService3 = context.getSystemService("window");
            WindowManager windowManager4 = systemService3 instanceof WindowManager ? (WindowManager) systemService3 : null;
            if (windowManager4 != null) {
                windowManager4.removeView(frameLayout);
            }
        }
        f1588h = null;
        f1590j = false;
    }

    /* JADX INFO: renamed from: j */
    public static int m762j(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        if (android.provider.Settings.Global.getFloat(r1.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.05f) goto L31;
     */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m763k(C0307j1 c0307j1) {
        FrameLayout frameLayout;
        long j4;
        if (c0307j1.f1314y) {
            c0307j1.f1314y = false;
            if (c0307j1.f1305p == EnumC0317l1.f1402k) {
                c0307j1.f1305p = EnumC0317l1.f1401j;
            }
            GradientDrawable gradientDrawable = c0307j1.f1310u;
            if (gradientDrawable != null) {
                gradientDrawable.setStroke(0, 0);
            }
            RunnableC0104c runnableC0104c = c0307j1.f1288A;
            if (runnableC0104c != null) {
                f1585e.removeCallbacks(runnableC0104c);
            }
            c0307j1.f1288A = null;
            frameLayout = c0307j1.f1315z;
            if (frameLayout == null) {
                return;
            }
            Context context = frameLayout.getContext();
            AbstractC3284h.m5895b(context);
            j4 = 120;
            try {
                float f = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
                j4 = f <= 0.05f ? 0L : (long) (120 * f);
            } catch (Exception unused) {
            }
            if (j4 > 0) {
            }
            frameLayout.setVisibility(8);
            return;
        }
        return;
        frameLayout.animate().alpha(0.0f).scaleX(0.96f).scaleY(0.96f).setDuration(j4).setInterpolator(new AccelerateInterpolator(1.5f)).withEndAction(new RunnableC0104c(6, frameLayout)).start();
    }

    /* JADX INFO: renamed from: l */
    public static AppWidgetProviderInfo m764l(Context context, String str, String str2) {
        List<AppWidgetProviderInfo> installedProviders;
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(str, "packageName");
        AbstractC3284h.m5898e(str2, "className");
        Object obj = null;
        if (AbstractC0437g.m1019r0(str) || AbstractC0437g.m1019r0(str2) || (installedProviders = AppWidgetManager.getInstance(context).getInstalledProviders()) == null) {
            return null;
        }
        for (Object obj2 : installedProviders) {
            AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) obj2;
            if (AbstractC3284h.m5894a(appWidgetProviderInfo.provider.getPackageName(), str) && AbstractC3284h.m5894a(appWidgetProviderInfo.provider.getClassName(), str2)) {
                obj = obj2;
                break;
            }
        }
        return (AppWidgetProviderInfo) obj;
    }

    /* JADX INFO: renamed from: m */
    public static C2239f m765m(Context context) {
        AbstractC3284h.m5898e(context, "context");
        String lowerCase = m768p(context, "floatwidget_default_size_preset", "standard").toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        if (lowerCase.equals("compact")) {
            return new C2239f(Integer.valueOf(m762j(context, 260.0f)), Integer.valueOf(m762j(context, 180.0f)));
        }
        return lowerCase.equals("expanded") ? new C2239f(Integer.valueOf(m762j(context, 340.0f)), Integer.valueOf(m762j(context, 280.0f))) : new C2239f(Integer.valueOf(m762j(context, 300.0f)), Integer.valueOf(m762j(context, 220.0f)));
    }

    /* JADX INFO: renamed from: n */
    public static boolean m766n(Context context, String str, boolean z4) {
        AbstractC3284h.m5898e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
        AbstractC3284h.m5895b(sharedPreferences);
        String strConcat = "flutter.feature_config_".concat(str);
        AbstractC3284h.m5895b(sharedPreferences2);
        return m769q(sharedPreferences, strConcat, m769q(sharedPreferences2, "feature_config_".concat(str), z4));
    }

    /* JADX INFO: renamed from: o */
    public static float m767o(Context context, float f) {
        AbstractC3284h.m5898e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
        AbstractC3284h.m5895b(sharedPreferences);
        String strConcat = "flutter.feature_config_".concat("floatwidget_default_opacity");
        AbstractC3284h.m5895b(sharedPreferences2);
        return m770r(sharedPreferences, strConcat, m770r(sharedPreferences2, "feature_config_".concat("floatwidget_default_opacity"), f));
    }

    /* JADX INFO: renamed from: p */
    public static String m768p(Context context, String str, String str2) {
        AbstractC3284h.m5898e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
        AbstractC3284h.m5895b(sharedPreferences);
        String strConcat = "flutter.feature_config_".concat(str);
        AbstractC3284h.m5895b(sharedPreferences2);
        try {
            String string = sharedPreferences2.getString("feature_config_".concat(str), str2);
            if (string != null) {
                str2 = string;
            }
        } catch (Exception unused) {
        }
        try {
            String string2 = sharedPreferences.getString(strConcat, str2);
            return string2 == null ? str2 : string2;
        } catch (Exception unused2) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: q */
    public static boolean m769q(SharedPreferences sharedPreferences, String str, boolean z4) {
        try {
            if (sharedPreferences.contains(str)) {
                return sharedPreferences.getBoolean(str, z4);
            }
        } catch (Exception unused) {
        }
        return z4;
    }

    /* JADX INFO: renamed from: r */
    public static float m770r(SharedPreferences sharedPreferences, String str, float f) {
        try {
            if (sharedPreferences.contains(str)) {
                Object obj = sharedPreferences.getAll().get(str);
                Number number = obj instanceof Number ? (Number) obj : null;
                if (number != null) {
                    return number.floatValue();
                }
            }
        } catch (Exception unused) {
        }
        return f;
    }

    /* JADX INFO: renamed from: s */
    public static int m771s(SharedPreferences sharedPreferences, String str, int i4) {
        try {
            if (sharedPreferences.contains(str)) {
                Object obj = sharedPreferences.getAll().get(str);
                Number number = obj instanceof Number ? (Number) obj : null;
                if (number != null) {
                    return number.intValue();
                }
            }
        } catch (Exception unused) {
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8 A[Catch: Exception -> 0x0077, TryCatch #0 {Exception -> 0x0077, blocks: (B:15:0x0054, B:18:0x0072, B:21:0x007c, B:24:0x008a, B:25:0x008e, B:27:0x0097, B:36:0x00be, B:41:0x0104, B:43:0x0108, B:56:0x0140, B:47:0x0114, B:49:0x011f, B:51:0x0135, B:33:0x00a8, B:35:0x00b0), top: B:67:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0 A[Catch: Exception -> 0x0077, TryCatch #0 {Exception -> 0x0077, blocks: (B:15:0x0054, B:18:0x0072, B:21:0x007c, B:24:0x008a, B:25:0x008e, B:27:0x0097, B:36:0x00be, B:41:0x0104, B:43:0x0108, B:56:0x0140, B:47:0x0114, B:49:0x011f, B:51:0x0135, B:33:0x00a8, B:35:0x00b0), top: B:67:0x0054 }] */
    /* JADX INFO: renamed from: t */
    public static List m772t(MainActivity mainActivity) {
        ArrayList arrayList;
        Object obj;
        AppWidgetProviderInfo appWidgetInfo;
        String string;
        int i4;
        int i5;
        boolean z4;
        MainActivity mainActivity2 = mainActivity;
        String str = "height";
        String str2 = "width";
        String str3 = "opacity";
        String str4 = "isPassThrough";
        String str5 = "isMinimized";
        String str6 = "label";
        String str7 = "providerClass";
        String str8 = "providerPackage";
        AbstractC3284h.m5898e(mainActivity2, "context");
        String string2 = mainActivity2.getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter.feature_config_floatwidget_saved_configs", "");
        String str9 = string2 != null ? string2 : "";
        if (str9.length() == 0) {
            return C2357t.f8136i;
        }
        ArrayList arrayList2 = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str9);
            PackageManager packageManager = mainActivity2.getPackageManager();
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(mainActivity2);
            int length = jSONArray.length();
            ArrayList arrayList3 = arrayList2;
            int i6 = 0;
            while (i6 < length) {
                int i7 = length;
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i6);
                    int i8 = i6;
                    String strOptString = jSONObject.optString("id");
                    JSONArray jSONArray2 = jSONArray;
                    int iOptInt = jSONObject.optInt("appWidgetId");
                    String strOptString2 = jSONObject.optString(str8);
                    String str10 = str8;
                    if (strOptString2.length() == 0) {
                        strOptString2 = jSONObject.optString("packageName");
                    }
                    String strOptString3 = jSONObject.optString(str7);
                    String str11 = str7;
                    if (strOptString3.length() == 0) {
                        strOptString3 = jSONObject.optString("className");
                    }
                    AbstractC3284h.m5895b(strOptString2);
                    if (!AbstractC0437g.m1019r0(strOptString2)) {
                        AbstractC3284h.m5895b(strOptString3);
                        if (!AbstractC0437g.m1019r0(strOptString3)) {
                            obj = "className";
                        } else if (iOptInt > 0) {
                            obj = "className";
                            appWidgetInfo = appWidgetManager.getAppWidgetInfo(iOptInt);
                            if (appWidgetInfo != null) {
                                strOptString2 = appWidgetInfo.provider.getPackageName();
                                strOptString3 = appWidgetInfo.provider.getClassName();
                            }
                        } else {
                            obj = "className";
                        }
                    } else if (iOptInt > 0) {
                        obj = "className";
                        appWidgetInfo = appWidgetManager.getAppWidgetInfo(iOptInt);
                        if (appWidgetInfo != null) {
                            strOptString2 = appWidgetInfo.provider.getPackageName();
                            strOptString3 = appWidgetInfo.provider.getClassName();
                        }
                    } else {
                        obj = "className";
                    }
                    String str12 = strOptString2;
                    String str13 = strOptString3;
                    String strOptString4 = jSONObject.optString(str6);
                    String str14 = str6;
                    boolean zOptBoolean = jSONObject.optBoolean(str5, false);
                    boolean zOptBoolean2 = jSONObject.optBoolean(str4, false);
                    String str15 = str4;
                    String str16 = str5;
                    double dOptDouble = jSONObject.optDouble(str3, 1.0d);
                    int iOptInt2 = jSONObject.optInt(str2, m762j(mainActivity2, 300.0f));
                    int iOptInt3 = jSONObject.optInt(str, m762j(mainActivity2, 220.0f));
                    try {
                        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str12, 0);
                        AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
                        string = packageManager.getApplicationLabel(applicationInfo).toString();
                    } catch (Exception unused) {
                        string = str12;
                    }
                    ArrayList arrayList4 = f1583c;
                    try {
                        if (arrayList4 == null || !arrayList4.isEmpty()) {
                            i4 = iOptInt2;
                            int size = arrayList4.size();
                            i5 = iOptInt3;
                            int i9 = 0;
                            while (true) {
                                if (i9 < size) {
                                    Object obj2 = arrayList4.get(i9);
                                    int i10 = i9 + 1;
                                    int i11 = size;
                                    C0307j1 c0307j1 = (C0307j1) obj2;
                                    if (!c0307j1.f1290a.equals(strOptString) && c0307j1.f1291b != iOptInt) {
                                        i9 = i10;
                                        size = i11;
                                    }
                                    z4 = true;
                                }
                                C2239f c2239f = new C2239f("id", strOptString);
                                C2239f c2239f2 = new C2239f("appWidgetId", Integer.valueOf(iOptInt));
                                C2239f c2239f3 = new C2239f(str10, str12);
                                boolean z5 = z4;
                                C2239f c2239f4 = new C2239f("packageName", str12);
                                C2239f c2239f5 = new C2239f(str11, str13);
                                C2239f c2239f6 = new C2239f(obj, str13);
                                str6 = str14;
                                String str17 = str3;
                                String str18 = str2;
                                String str19 = str;
                                Map mapM4614m = AbstractC2360w.m4614m(c2239f, c2239f2, c2239f3, c2239f4, c2239f5, c2239f6, new C2239f(str6, strOptString4), new C2239f("appName", string), new C2239f(str16, Boolean.valueOf(zOptBoolean)), new C2239f(str15, Boolean.valueOf(zOptBoolean2)), new C2239f(str3, Double.valueOf(dOptDouble)), new C2239f(str2, Integer.valueOf(i4)), new C2239f(str, Integer.valueOf(i5)), new C2239f("isActive", Boolean.valueOf(z5)));
                                arrayList = arrayList3;
                                arrayList.add(mapM4614m);
                                i6 = i8 + 1;
                                mainActivity2 = mainActivity;
                                arrayList3 = arrayList;
                                str4 = str15;
                                str7 = str11;
                                str8 = str10;
                                length = i7;
                                jSONArray = jSONArray2;
                                str3 = str17;
                                str2 = str18;
                                str = str19;
                                appWidgetManager = appWidgetManager;
                                str5 = str16;
                            }
                        } else {
                            i4 = iOptInt2;
                            i5 = iOptInt3;
                        }
                        arrayList.add(mapM4614m);
                        i6 = i8 + 1;
                        mainActivity2 = mainActivity;
                        arrayList3 = arrayList;
                        str4 = str15;
                        str7 = str11;
                        str8 = str10;
                        length = i7;
                        jSONArray = jSONArray2;
                        str3 = str17;
                        str2 = str18;
                        str = str19;
                        appWidgetManager = appWidgetManager;
                        str5 = str16;
                    } catch (Exception e2) {
                        e = e2;
                        AbstractC0025a.m60v("Failed parsing saved widgets list: ", e.getMessage(), "FloatWidgetManager");
                        return arrayList;
                    }
                    z4 = false;
                    C2239f c2239f7 = new C2239f("id", strOptString);
                    C2239f c2239f8 = new C2239f("appWidgetId", Integer.valueOf(iOptInt));
                    C2239f c2239f9 = new C2239f(str10, str12);
                    boolean z6 = z4;
                    C2239f c2239f10 = new C2239f("packageName", str12);
                    C2239f c2239f11 = new C2239f(str11, str13);
                    C2239f c2239f12 = new C2239f(obj, str13);
                    str6 = str14;
                    String str110 = str3;
                    String str111 = str2;
                    String str112 = str;
                    Map mapM4614m2 = AbstractC2360w.m4614m(c2239f7, c2239f8, c2239f9, c2239f10, c2239f11, c2239f12, new C2239f(str6, strOptString4), new C2239f("appName", string), new C2239f(str16, Boolean.valueOf(zOptBoolean)), new C2239f(str15, Boolean.valueOf(zOptBoolean2)), new C2239f(str3, Double.valueOf(dOptDouble)), new C2239f(str2, Integer.valueOf(i4)), new C2239f(str, Integer.valueOf(i5)), new C2239f("isActive", Boolean.valueOf(z6)));
                    arrayList = arrayList3;
                } catch (Exception e4) {
                    e = e4;
                    arrayList = arrayList3;
                }
            }
            return arrayList3;
        } catch (Exception e5) {
            e = e5;
            arrayList = arrayList2;
        }
    }

    /* JADX INFO: renamed from: u */
    public static C2239f m773u(Context context) {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null) {
            Object systemService = tapAccessibilityService.getSystemService("window");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            return new C2239f((WindowManager) systemService, 2032);
        }
        WindowManager windowManager = f1582b;
        if (windowManager == null) {
            Object systemService2 = context.getSystemService("window");
            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
            windowManager = (WindowManager) systemService2;
            f1582b = windowManager;
        }
        return new C2239f(windowManager, 2038);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b4, code lost:
    
        if (android.provider.Settings.Global.getFloat(r12.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.05f) goto L52;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m774v(Context context) {
        long j4;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        FrameLayout frameLayout = f1588h;
        if (frameLayout == null || f1590j || frameLayout.getVisibility() == 8) {
            return;
        }
        f1590j = true;
        f1589i = false;
        frameLayout.animate().cancel();
        View childAt = frameLayout.getChildAt(0);
        LinearLayout linearLayout = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
        View childAt2 = linearLayout != null ? linearLayout.getChildAt(0) : null;
        FrameLayout frameLayout2 = childAt2 instanceof FrameLayout ? (FrameLayout) childAt2 : null;
        if (frameLayout2 != null && (viewPropertyAnimatorAnimate = frameLayout2.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        if (frameLayout2 != null) {
            frameLayout2.setScaleX(1.0f);
        }
        if (frameLayout2 != null) {
            frameLayout2.setScaleY(1.0f);
        }
        Drawable background = frameLayout2 != null ? frameLayout2.getBackground() : null;
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(Color.argb(230, 28, 30, 38));
            gradientDrawable.setStroke(m762j(context, 1.5f), Color.argb(100, 255, 255, 255));
        }
        AbstractC3284h.m5898e(context, "context");
        j4 = 100;
        try {
            float f = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            j4 = f <= 0.05f ? 0L : (long) (100 * f);
        } catch (Exception unused) {
        }
        if (j4 > 0) {
        }
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        f1590j = false;
        return;
        frameLayout.animate().alpha(0.0f).setDuration(j4).withEndAction(new RunnableC0181G(frameLayout, 2)).start();
    }

    /* JADX INFO: renamed from: w */
    public static AppWidgetHost m775w(Context context) {
        AppWidgetHost appWidgetHost;
        AbstractC3284h.m5898e(context, "context");
        AppWidgetHost appWidgetHost2 = f1581a;
        if (appWidgetHost2 == null) {
            appWidgetHost2 = new AppWidgetHost(context.getApplicationContext(), 4475991);
            f1581a = appWidgetHost2;
        }
        if (!f1586f && (appWidgetHost = f1581a) != null) {
            try {
                appWidgetHost.startListening();
                f1586f = true;
                Log.d("FloatWidgetManager", "AppWidgetHost started listening.");
                return appWidgetHost2;
            } catch (Throwable th) {
                AbstractC0025a.m60v("Failed to start listening to AppWidgetHost: ", th.getMessage(), "FloatWidgetManager");
            }
        }
        return appWidgetHost2;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m776x() {
        ArrayList arrayList = f1583c;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (((C0307j1) obj).f1305p == EnumC0317l1.f1403l) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m777y(Context context) {
        AbstractC3284h.m5898e(context, "context");
        Object systemService = context.getSystemService("keyguard");
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        return keyguardManager != null && keyguardManager.isKeyguardLocked();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX INFO: renamed from: z */
    public static boolean m778z(Context context, float f, float f4, C0307j1 c0307j1) {
        boolean z4;
        if (!m777y(context)) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int i4 = displayMetrics.widthPixels;
            int i5 = displayMetrics.heightPixels;
            int iM762j = f1589i ? m762j(context, 28.0f) : 0;
            int iM762j2 = (i5 - m762j(context, 180.0f)) - iM762j;
            float f5 = i4;
            float f6 = f5 / 2.0f;
            int iM762j3 = m762j(context, 120.0f) + iM762j;
            if (f >= 0.12f * f5 && f <= f5 * 0.88f) {
                boolean z5 = f4 >= ((float) iM762j2) && Math.abs(f - f6) <= ((float) iM762j3);
                if (c0307j1 != null) {
                    int i6 = c0307j1.f1296g + c0307j1.f1298i;
                    float f7 = (c0307j1.f1297h / 2.0f) + c0307j1.f1295f;
                    int iM762j4 = (i5 - m762j(context, 140.0f)) - iM762j;
                    int iM762j5 = m762j(context, 140.0f) + iM762j;
                    if (i6 < iM762j4 || Math.abs(f7 - f6) > iM762j5) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                } else {
                    z4 = false;
                }
                if (z5 || z4) {
                    return true;
                }
            }
        }
        return false;
    }
}
