package p018D2;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Locale;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0443m;
import p146h2.C2148g;
import p152i3.C2239f;
import p156j3.AbstractC2349l;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.d0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0276d0 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1083i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f1084j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f1085k;

    public /* synthetic */ RunnableC0276d0(int i4, Context context, String str) {
        this.f1083i = i4;
        this.f1084j = context;
        this.f1085k = str;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011c  */
    @Override // java.lang.Runnable
    public final void run() {
        Float fM1030X;
        float fFloatValue;
        C2239f c2239f;
        boolean zEqualsIgnoreCase = false;
        switch (this.f1083i) {
            case 0:
                Context context = this.f1084j;
                String str = this.f1085k;
                synchronized (C0291g0.f1161p) {
                    Object obj = C0291g0.f1161p;
                    String strM4361q = C2148g.m4361q(str);
                    if (strM4361q != null) {
                        context.getSharedPreferences("clipboard_history", 0).edit().putString("last_observed_v1", strM4361q).apply();
                        break;
                    }
                }
                return;
            default:
                Context context2 = this.f1084j;
                String str2 = this.f1085k;
                Float fValueOf = Float.valueOf(380.0f);
                AbstractC0262a1.f1031a = (WindowManager) AbstractC0262a1.m615j(context2).f7683i;
                ArrayList arrayList = AbstractC0262a1.f1032b;
                if (!arrayList.isEmpty()) {
                    C0249X0 c0249x0 = (C0249X0) AbstractC2349l.m4547S(arrayList);
                    if (c0249x0.f970d) {
                        AbstractC0262a1.m623r(context2, c0249x0);
                    }
                    if (str2 != null && !AbstractC0437g.m1019r0(str2)) {
                        String strM617l = AbstractC0262a1.m617l(str2);
                        if (!AbstractC3284h.m5894a(c0249x0.f968b, strM617l)) {
                            AbstractC3284h.m5898e(strM617l, "<set-?>");
                            c0249x0.f968b = strM617l;
                            WebView webView = c0249x0.f979m;
                            if (webView != null) {
                                webView.loadUrl(strM617l);
                            }
                            AbstractC0262a1.m621p(context2, c0249x0);
                        }
                    }
                    AbstractC0262a1.m618m();
                    return;
                }
                SharedPreferences sharedPreferences = context2.getSharedPreferences("FlutterSharedPreferences", 0);
                String string = sharedPreferences.getString("flutter.feature_config_floatweb_active_ids", "");
                String str3 = string != null ? string : "";
                ArrayList arrayList2 = str3.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(str3, new String[]{","}, 6));
                String strM614i = AbstractC0262a1.m614i(context2, "floatweb_default_url", "https://google.com");
                if (str2 == null || AbstractC0437g.m1019r0(str2)) {
                    str2 = strM614i;
                }
                String strM617l2 = AbstractC0262a1.m617l(str2);
                String strValueOf = String.valueOf(System.currentTimeMillis());
                arrayList2.add(strValueOf);
                sharedPreferences.edit().putString("flutter.feature_config_floatweb_active_ids", AbstractC2349l.m4551W(arrayList2, ",", null, null, null, 62)).apply();
                int iM612g = AbstractC0262a1.m612g(context2, 35.0f);
                int iM612g2 = AbstractC0262a1.m612g(context2, 90.0f);
                SharedPreferences sharedPreferences2 = context2.getSharedPreferences("droidlab_prefs", 0);
                SharedPreferences sharedPreferences3 = context2.getSharedPreferences("FlutterSharedPreferences", 0);
                Object obj2 = sharedPreferences2.getAll().get("feature_config_floatweb_default_opacity");
                if (obj2 == null && (obj2 = sharedPreferences3.getAll().get("flutter.feature_config_floatweb_default_opacity")) == null && (obj2 = sharedPreferences3.getAll().get("feature_config_floatweb_default_opacity")) == null) {
                    fFloatValue = 1.0f;
                } else if (obj2 instanceof Number) {
                    fFloatValue = ((Number) obj2).floatValue();
                } else if (!(obj2 instanceof String) || (fM1030X = AbstractC0443m.m1030X((String) obj2)) == null) {
                    fFloatValue = 1.0f;
                } else {
                    fFloatValue = fM1030X.floatValue();
                }
                float fM6058o = AbstractC3457a.m6058o(fFloatValue, 0.2f, 1.0f);
                SharedPreferences sharedPreferences4 = context2.getSharedPreferences("droidlab_prefs", 0);
                SharedPreferences sharedPreferences5 = context2.getSharedPreferences("FlutterSharedPreferences", 0);
                Object obj3 = sharedPreferences4.getAll().get("feature_config_floatweb_desktop_mode");
                if (obj3 != null || (obj3 = sharedPreferences5.getAll().get("flutter.feature_config_floatweb_desktop_mode")) != null || (obj3 = sharedPreferences5.getAll().get("feature_config_floatweb_desktop_mode")) != null) {
                    if (obj3 instanceof Boolean) {
                        zEqualsIgnoreCase = ((Boolean) obj3).booleanValue();
                    } else if (obj3 instanceof String) {
                        zEqualsIgnoreCase = ((String) obj3).equalsIgnoreCase("true");
                    } else if ((obj3 instanceof Number) && ((Number) obj3).intValue() != 0) {
                        zEqualsIgnoreCase = true;
                    }
                }
                boolean z4 = zEqualsIgnoreCase;
                String lowerCase = AbstractC0262a1.m614i(context2, "floatweb_size_preset", "medium").toLowerCase(Locale.ROOT);
                AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                if (lowerCase.equals("compact")) {
                    c2239f = new C2239f(Float.valueOf(280.0f), fValueOf);
                } else {
                    c2239f = lowerCase.equals("large") ? new C2239f(fValueOf, Float.valueOf(560.0f)) : new C2239f(Float.valueOf(330.0f), Float.valueOf(460.0f));
                }
                float fFloatValue2 = ((Number) c2239f.f7683i).floatValue();
                float fFloatValue3 = ((Number) c2239f.f7684j).floatValue();
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                int i4 = displayMetrics.widthPixels;
                int i5 = displayMetrics.heightPixels;
                int iM612g3 = AbstractC0262a1.m612g(context2, fFloatValue2);
                int i6 = (int) (i4 * 0.95f);
                int i7 = iM612g3 > i6 ? i6 : iM612g3;
                int iM612g4 = AbstractC0262a1.m612g(context2, fFloatValue3);
                int i8 = (int) (i5 * 0.85f);
                C0249X0 c0249x1 = new C0249X0(strValueOf, strM617l2, "FloatWeb", false, iM612g, iM612g2, i7, iM612g4 > i8 ? i8 : iM612g4, fM6058o, z4, false);
                AbstractC0262a1.m621p(context2, c0249x1);
                AbstractC0262a1.m607b(context2, c0249x1);
                arrayList.add(c0249x1);
                AbstractC0262a1.m618m();
                return;
        }
    }
}
