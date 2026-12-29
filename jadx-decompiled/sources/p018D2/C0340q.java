package p018D2;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Insets;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import p005B.AbstractC0025a;
import p013C2.C0129p;
import p152i3.C2239f;
import p156j3.AbstractC2361x;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0340q {

    /* JADX INFO: renamed from: o */
    public static C0340q f1649o;

    /* JADX INFO: renamed from: a */
    public final GestureDetectionService f1650a;

    /* JADX INFO: renamed from: b */
    public final C0129p f1651b;

    /* JADX INFO: renamed from: c */
    public final Handler f1652c;

    /* JADX INFO: renamed from: d */
    public final SharedPreferences f1653d;

    /* JADX INFO: renamed from: e */
    public final WindowManager f1654e;

    /* JADX INFO: renamed from: f */
    public C0335p f1655f;

    /* JADX INFO: renamed from: g */
    public WindowManager.LayoutParams f1656g;

    /* JADX INFO: renamed from: h */
    public final LinkedHashSet f1657h;

    /* JADX INFO: renamed from: i */
    public boolean f1658i;

    /* JADX INFO: renamed from: j */
    public int f1659j;

    /* JADX INFO: renamed from: k */
    public boolean f1660k;

    /* JADX INFO: renamed from: l */
    public Integer f1661l;

    /* JADX INFO: renamed from: m */
    public int f1662m;

    /* JADX INFO: renamed from: n */
    public String f1663n;

    public C0340q(GestureDetectionService gestureDetectionService, C0129p c0129p) {
        this.f1650a = gestureDetectionService;
        this.f1651b = c0129p;
        f1649o = this;
        this.f1652c = new Handler(Looper.getMainLooper());
        this.f1653d = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        Object systemService = gestureDetectionService.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f1654e = (WindowManager) systemService;
        this.f1657h = new LinkedHashSet();
        this.f1659j = -1;
        this.f1662m = 1;
    }

    /* JADX INFO: renamed from: a */
    public final int m789a(int i4, int i5) {
        if (!this.f1658i || !this.f1653d.getBoolean("feature_config_action_orb_avoid_keyboard", false)) {
            return i5;
        }
        if (this.f1659j <= 0) {
            return Math.max(i5, (int) (i4 * 0.4f));
        }
        return Math.max(i5, (i4 - this.f1659j) + ((int) (this.f1650a.getResources().getDisplayMetrics().density * 8.0f)));
    }

    /* JADX INFO: renamed from: b */
    public final C2239f m790b() {
        int i4;
        int dimensionPixelSize;
        int identifier;
        int identifier2;
        int dimensionPixelSize2 = 0;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                WindowMetrics currentWindowMetrics = this.f1654e.getCurrentWindowMetrics();
                AbstractC3284h.m5897d(currentWindowMetrics, "getCurrentWindowMetrics(...)");
                Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                AbstractC3284h.m5897d(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
                i4 = insetsIgnoringVisibility.top;
                try {
                    dimensionPixelSize2 = insetsIgnoringVisibility.bottom;
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                i4 = 0;
            }
            dimensionPixelSize = dimensionPixelSize2;
            dimensionPixelSize2 = i4;
        } else {
            dimensionPixelSize = 0;
        }
        GestureDetectionService gestureDetectionService = this.f1650a;
        if (dimensionPixelSize2 == 0 && (identifier2 = gestureDetectionService.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) {
            dimensionPixelSize2 = gestureDetectionService.getResources().getDimensionPixelSize(identifier2);
        }
        if (dimensionPixelSize == 0 && (identifier = gestureDetectionService.getResources().getIdentifier("navigation_bar_height", "dimen", "android")) > 0) {
            dimensionPixelSize = gestureDetectionService.getResources().getDimensionPixelSize(identifier);
        }
        float f = gestureDetectionService.getResources().getDisplayMetrics().density;
        int i5 = (int) (24.0f * f);
        int i6 = (int) (f * 48.0f);
        if (dimensionPixelSize2 < i5) {
            dimensionPixelSize2 = i5;
        }
        if (dimensionPixelSize < i6) {
            dimensionPixelSize = i6;
        }
        return new C2239f(Integer.valueOf(dimensionPixelSize2), Integer.valueOf(dimensionPixelSize));
    }

    /* JADX INFO: renamed from: c */
    public final void m791c() {
        m796h(new C0265b(this, 2));
    }

    /* JADX INFO: renamed from: d */
    public final void m792d() {
        this.f1660k = false;
        LinkedHashSet<C0335p> linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = this.f1657h;
        linkedHashSet.addAll(linkedHashSet2);
        C0335p c0335p = this.f1655f;
        if (c0335p != null) {
            linkedHashSet.add(c0335p);
        }
        this.f1655f = null;
        this.f1656g = null;
        linkedHashSet2.clear();
        for (C0335p c0335p2 : linkedHashSet) {
            c0335p2.m715g();
            try {
                this.f1654e.removeViewImmediate(c0335p2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m793e() {
        long j4;
        GestureDetectionService gestureDetectionService = this.f1650a;
        SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("FlutterSharedPreferences", 0);
        if (sharedPreferences.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences.getBoolean("droidlab_is_premium", false)) {
            return false;
        }
        SharedPreferences sharedPreferences2 = this.f1653d;
        boolean z4 = sharedPreferences2.getBoolean("is_trial_expired", false);
        long j5 = sharedPreferences2.getLong("trial_start_time", 0L);
        try {
            j4 = gestureDetectionService.getPackageManager().getPackageInfo(gestureDetectionService.getPackageName(), 0).firstInstallTime;
        } catch (Exception unused) {
            j4 = 0;
        }
        if (j5 <= 0) {
            j5 = j4;
        }
        return z4 || (j5 > 0 && System.currentTimeMillis() > j5 + 604800000);
    }

    /* JADX INFO: renamed from: f */
    public final void m794f(WindowManager.LayoutParams layoutParams, int i4) {
        C2239f c2239fM797i = m797i();
        int iMax = Math.max(1, ((Number) c2239fM797i.f7683i).intValue() - i4);
        C2239f c2239fM790b = m790b();
        int iIntValue = ((Number) c2239fM790b.f7683i).intValue();
        int iMax2 = Math.max(iIntValue, (((Number) c2239fM797i.f7684j).intValue() - ((Number) c2239fM790b.f7684j).intValue()) - i4);
        this.f1653d.edit().putFloat("action_orb_position_x", layoutParams.x / iMax).putFloat("action_orb_position_y", iMax2 > iIntValue ? (layoutParams.y - iIntValue) / (iMax2 - iIntValue) : 0.0f).apply();
    }

    /* JADX INFO: renamed from: g */
    public final void m795g() {
        String str;
        int i4;
        Integer num;
        if (this.f1660k && (num = this.f1661l) != null) {
            this.f1662m = num.intValue();
            return;
        }
        GestureDetectionService gestureDetectionService = this.f1650a;
        String strM5207v = AbstractC2686a.m5207v(gestureDetectionService);
        if ((strM5207v != null && !AbstractC2686a.m5176F(strM5207v) && !strM5207v.equals(gestureDetectionService.getPackageName())) || (str = this.f1663n) == null) {
            str = strM5207v;
        }
        if (strM5207v != null && strM5207v.length() != 0 && !strM5207v.equals(gestureDetectionService.getPackageName()) && !AbstractC2686a.m5176F(strM5207v)) {
            this.f1663n = strM5207v;
        }
        if (str != null && str.length() != 0) {
            SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("FlutterSharedPreferences", 0);
            i4 = 2;
            while (true) {
                if (i4 >= 6) {
                    i4 = 1;
                    break;
                }
                AbstractC3284h.m5895b(sharedPreferences);
                Set setM5209x = AbstractC2686a.m5209x(sharedPreferences, "flutter.action_orb_profile_" + i4 + "_packages");
                Set setM5209x2 = AbstractC2686a.m5209x(sharedPreferences, "action_orb_profile_" + i4 + "_packages");
                SharedPreferences sharedPreferences2 = this.f1653d;
                AbstractC3284h.m5895b(sharedPreferences2);
                if (AbstractC2361x.m4628o(AbstractC2361x.m4628o(AbstractC2361x.m4628o(setM5209x, setM5209x2), AbstractC2686a.m5209x(sharedPreferences2, "action_orb_profile_" + i4 + "_packages")), AbstractC2686a.m5209x(sharedPreferences2, "feature_config_action_orb_profile_" + i4 + "_packages")).contains(str)) {
                    break;
                } else {
                    i4++;
                }
            }
        } else {
            i4 = 1;
            break;
        }
        if (this.f1662m != i4) {
            this.f1662m = i4;
            m796h(new C0265b(this, 0));
        }
        Log.d("DroidLab.ActionOrb", "resolveActiveProfile for pkg=" + str + " -> activeProfileId=" + this.f1662m);
    }

    /* JADX INFO: renamed from: h */
    public final void m796h(InterfaceC3202a interfaceC3202a) {
        if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
            interfaceC3202a.mo135a();
        } else {
            this.f1652c.post(new RunnableC0270c(0, interfaceC3202a));
        }
    }

    /* JADX INFO: renamed from: i */
    public final C2239f m797i() {
        Rect rect;
        int i4 = Build.VERSION.SDK_INT;
        WindowManager windowManager = this.f1654e;
        if (i4 >= 30) {
            rect = windowManager.getCurrentWindowMetrics().getBounds();
        } else {
            rect = new Rect();
            windowManager.getDefaultDisplay().getRectSize(rect);
        }
        AbstractC3284h.m5895b(rect);
        return new C2239f(Integer.valueOf(rect.width()), Integer.valueOf(rect.height()));
    }

    /* JADX INFO: renamed from: j */
    public final void m798j() {
        m795g();
        SharedPreferences sharedPreferences = this.f1653d;
        boolean z4 = sharedPreferences.getBoolean("service_active", false);
        boolean z5 = sharedPreferences.getBoolean("feature_action_orb", false);
        if (!z4 || !z5 || m793e()) {
            m792d();
            return;
        }
        C0335p c0335p = this.f1655f;
        WindowManager.LayoutParams layoutParams = this.f1656g;
        WindowManager windowManager = this.f1654e;
        LinkedHashSet linkedHashSet = this.f1657h;
        if (c0335p == null || layoutParams == null || !c0335p.isAttachedToWindow()) {
            m792d();
            try {
                C0335p c0335p2 = new C0335p(this, this.f1650a);
                int i4 = c0335p2.f1535l;
                C2239f c2239fM797i = m797i();
                Object obj = c2239fM797i.f7684j;
                float f = sharedPreferences.getFloat("action_orb_position_x", 1.0f);
                float f4 = sharedPreferences.getFloat("action_orb_position_y", 0.42f);
                int iMax = Math.max(0, ((Number) c2239fM797i.f7683i).intValue() - i4);
                C2239f c2239fM790b = m790b();
                int iIntValue = ((Number) c2239fM790b.f7683i).intValue();
                int iIntValue2 = ((Number) c2239fM790b.f7684j).intValue();
                int iMax2 = Math.max(iIntValue, (((Number) obj).intValue() - m789a(((Number) obj).intValue(), iIntValue2)) - i4);
                int iM6058o = (int) ((AbstractC3457a.m6058o(f4, 0.0f, 1.0f) * (Math.max(iIntValue, (((Number) obj).intValue() - iIntValue2) - i4) - iIntValue)) + iIntValue);
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i4, i4, 2038, 264, -3);
                layoutParams2.gravity = 8388659;
                layoutParams2.x = (int) (AbstractC3457a.m6058o(f, 0.0f, 1.0f) * iMax);
                layoutParams2.y = Math.min(iM6058o, iMax2);
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutParams2.layoutInDisplayCutoutMode = 1;
                }
                windowManager.addView(c0335p2, layoutParams2);
                linkedHashSet.add(c0335p2);
                this.f1655f = c0335p2;
                this.f1656g = layoutParams2;
                c0335p2.m707C();
                return;
            } catch (Exception e2) {
                Log.e("DroidLab.ActionOrb", "Unable to show Action Orb", e2);
                m792d();
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : linkedHashSet) {
            if (((C0335p) obj2) != c0335p) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList.get(i5);
            i5++;
            C0335p c0335p3 = (C0335p) obj3;
            c0335p3.m715g();
            try {
                windowManager.removeViewImmediate(c0335p3);
            } catch (Exception unused) {
            }
            linkedHashSet.remove(c0335p3);
        }
        linkedHashSet.add(c0335p);
        c0335p.m733z();
        if (!c0335p.m724p()) {
            C2239f c2239fM797i2 = m797i();
            Object obj4 = c2239fM797i2.f7684j;
            int i6 = c0335p.f1535l;
            layoutParams.width = i6;
            layoutParams.height = i6;
            float f5 = sharedPreferences.getFloat("action_orb_position_x", 1.0f);
            float f6 = sharedPreferences.getFloat("action_orb_position_y", 0.42f);
            int iMax3 = Math.max(0, ((Number) c2239fM797i2.f7683i).intValue() - i6);
            C2239f c2239fM790b2 = m790b();
            int iIntValue3 = ((Number) c2239fM790b2.f7683i).intValue();
            int iIntValue4 = ((Number) c2239fM790b2.f7684j).intValue();
            Number number = (Number) obj4;
            int iMax4 = Math.max(iIntValue3, (number.intValue() - m789a(number.intValue(), iIntValue4)) - i6);
            float fM6058o = AbstractC3457a.m6058o(f6, 0.0f, 1.0f) * (Math.max(iIntValue3, (number.intValue() - iIntValue4) - i6) - iIntValue3);
            layoutParams.x = (int) (AbstractC3457a.m6058o(f5, 0.0f, 1.0f) * iMax3);
            layoutParams.y = Math.min((int) (fM6058o + iIntValue3), iMax4);
            c0335p.m709F(layoutParams);
            m794f(layoutParams, i6);
        }
        c0335p.m707C();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX INFO: renamed from: k */
    public final boolean m799k(int i4) {
        boolean z4;
        SharedPreferences sharedPreferences = this.f1653d;
        boolean z5 = sharedPreferences.getBoolean("service_active", false);
        boolean z6 = sharedPreferences.getBoolean("feature_action_orb", false);
        boolean zM5894a = AbstractC3284h.m5894a(sharedPreferences.getString((i4 > 1 ? AbstractC0025a.m46h(i4, "feature_config_action_orb_profile_", "_") : "feature_config_action_orb_") + "background_source", "color"), "image");
        GestureDetectionService gestureDetectionService = this.f1650a;
        if (zM5894a) {
            File file = new File(gestureDetectionService.getFilesDir(), i4 <= 1 ? "action_orb_background.jpg" : AbstractC0025a.m46h(i4, "action_orb_background_profile_", ".jpg"));
            if (!file.isFile() || file.length() <= 0) {
                z4 = false;
            } else {
                z4 = true;
            }
        } else {
            z4 = false;
        }
        if (z5 && z6 && z4 && !m793e() && Settings.canDrawOverlays(gestureDetectionService)) {
            this.f1660k = true;
            this.f1661l = Integer.valueOf(i4);
            this.f1662m = i4;
            m798j();
            C0335p c0335p = this.f1655f;
            WindowManager.LayoutParams layoutParams = this.f1656g;
            if (c0335p != null && layoutParams != null) {
                c0335p.m733z();
                layoutParams.flags |= 16;
                c0335p.m709F(layoutParams);
                if (!c0335p.f1494B) {
                    c0335p.m719k(true);
                }
                return true;
            }
            this.f1660k = false;
            this.f1661l = null;
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final void m800l() {
        if (this.f1660k) {
            this.f1660k = false;
            this.f1661l = null;
            C0335p c0335p = this.f1655f;
            if (c0335p != null) {
                c0335p.f1554u0 = null;
                c0335p.f1556v0 = null;
                c0335p.f1558w0 = null;
                c0335p.f1560x0 = null;
                c0335p.f1562y0 = null;
                c0335p.f1564z0 = null;
                c0335p.f1493A0 = null;
                c0335p.f1495B0 = null;
                ValueAnimator valueAnimator = c0335p.f1498D;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = c0335p.f1498D;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator valueAnimator3 = c0335p.f1502F;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                c0335p.f1515R = false;
                c0335p.f1514Q = false;
                c0335p.f1511N = false;
                c0335p.f1520W = null;
                c0335p.f1521a0 = null;
                c0335p.f1561y = false;
                c0335p.f1563z = false;
                c0335p.f1492A = false;
                c0335p.f1496C = 0.0f;
                c0335p.f1510M = -1;
                c0335p.f1518U = 0;
                c0335p.f1540n0 = c0335p.m728u(0);
                c0335p.invalidate();
                WindowManager.LayoutParams layoutParams = c0335p.f1503F0.f1656g;
                if (layoutParams == null) {
                    return;
                }
                layoutParams.flags &= -17;
                int i4 = c0335p.f1535l;
                layoutParams.width = i4;
                layoutParams.height = i4;
                PointF pointF = c0335p.f1524d0;
                layoutParams.x = (int) pointF.x;
                layoutParams.y = (int) pointF.y;
                c0335p.m709F(layoutParams);
                c0335p.setAlpha(c0335p.f1546q0);
                c0335p.m707C();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m801m(float f, float f4, float f5, float f6, String str, String str2, String str3, Float f7) {
        if (!this.f1660k) {
            return false;
        }
        C0335p c0335p = this.f1655f;
        if (c0335p == null) {
            return true;
        }
        c0335p.f1554u0 = Float.valueOf(AbstractC3457a.m6058o(f, -1.0f, 1.0f));
        c0335p.f1556v0 = Float.valueOf(AbstractC3457a.m6058o(f4, -1.0f, 1.0f));
        c0335p.f1558w0 = Float.valueOf(AbstractC3457a.m6058o(f5, 1.0f, 2.4f));
        c0335p.f1560x0 = Float.valueOf(AbstractC3457a.m6058o(f6, 0.0f, 70.0f));
        if (str == null) {
            str = c0335p.f1562y0;
        }
        c0335p.f1562y0 = str;
        if (str2 == null) {
            str2 = c0335p.f1564z0;
        }
        c0335p.f1564z0 = str2;
        if (str3 == null) {
            str3 = c0335p.f1493A0;
        }
        c0335p.f1493A0 = str3;
        if (f7 == null) {
            f7 = c0335p.f1495B0;
        }
        c0335p.f1495B0 = f7;
        c0335p.invalidate();
        return true;
    }
}
