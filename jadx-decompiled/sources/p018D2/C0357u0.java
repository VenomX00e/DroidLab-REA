package p018D2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import p008B2.C0039g;
import p013C2.ViewOnClickListenerC0120k;
import p093U1.C1415e;
import p095V1.InterfaceC1421b;
import p105Y1.C1485d;
import p109Z1.C1513c;
import p109Z1.C1520j;
import p114a2.InterfaceC1635c;
import p114a2.InterfaceC1636d;
import p120b2.InterfaceC1844c;
import p147h3.InterfaceC2156a;
import p152i3.C2239f;
import p152i3.C2243j;
import p156j3.AbstractC2349l;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3293q;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0357u0 implements InterfaceC1421b {

    /* JADX INFO: renamed from: p */
    public static C0357u0 f1786p;

    /* JADX INFO: renamed from: i */
    public Object f1787i;

    /* JADX INFO: renamed from: j */
    public Object f1788j;

    /* JADX INFO: renamed from: k */
    public Object f1789k;

    /* JADX INFO: renamed from: l */
    public Object f1790l;

    /* JADX INFO: renamed from: m */
    public Object f1791m;

    /* JADX INFO: renamed from: n */
    public Object f1792n;

    /* JADX INFO: renamed from: o */
    public Object f1793o;

    /* JADX INFO: renamed from: a */
    public void m841a() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f1792n;
        Iterator it = AbstractC2349l.m4560f0(linkedHashMap.keySet()).iterator();
        while (it.hasNext()) {
            View view = (View) linkedHashMap.remove((String) it.next());
            if (view != null) {
                view.animate().cancel();
                try {
                    ((WindowManager) this.f1791m).removeView(view);
                } catch (Exception unused) {
                }
            }
        }
        if (AbstractC3284h.m5894a(f1786p, this)) {
            f1786p = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m842b(int i4) {
        return (int) (i4 * ((GestureDetectionService) this.f1787i).getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0199  */
    /* JADX WARN: Code duplicated, block: B:44:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:48:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:49:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.view.ViewManager, android.view.WindowManager] */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.graphics.drawable.Drawable, android.graphics.drawable.GradientDrawable] */
    /* JADX INFO: renamed from: c */
    public void m843c(boolean z4) {
        ?? r25;
        ?? r24;
        GestureDetectionService gestureDetectionService;
        int dimensionPixelSize;
        ?? r26;
        int iM842b;
        int iIntValue;
        int iIntValue2;
        int i4;
        WindowManager.LayoutParams layoutParams;
        int i5;
        C0357u0 c0357u0 = this;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c0357u0.f1792n;
        ?? r14 = (WindowManager) c0357u0.f1791m;
        GestureDetectionService gestureDetectionService2 = (GestureDetectionService) c0357u0.f1787i;
        SharedPreferences sharedPreferences = (SharedPreferences) c0357u0.f1790l;
        ?? r4 = 0;
        boolean z5 = sharedPreferences.getBoolean("service_active", false);
        ?? r5 = sharedPreferences;
        for (C0353t0 c0353t0 : (List) c0357u0.f1789k) {
            String str = c0353t0.f1772a;
            String str2 = c0353t0.f1773b;
            ?? r6 = (!str.equals("floatweb") || AbstractC0262a1.f1032b.isEmpty()) ? r4 : 1;
            if (!z5 || z4 || r6 != 0 || !r5.getBoolean("feature_config_".concat(str2), r4) || !Settings.canDrawOverlays(gestureDetectionService2)) {
                r25 = r5;
                r24 = r4;
                gestureDetectionService = gestureDetectionService2;
                View view = (View) linkedHashMap.remove(str2);
                if (view != null) {
                    view.animate().cancel();
                    try {
                        r14.removeView(view);
                    } catch (Exception unused) {
                    }
                }
            } else if (linkedHashMap.containsKey(str2)) {
                r25 = r5;
                r24 = r4;
                gestureDetectionService = gestureDetectionService2;
            } else {
                int iM842b2 = c0357u0.m842b(55);
                ?? frameLayout = new FrameLayout(gestureDetectionService2);
                int iRgb = Color.rgb(28, 30, 36);
                ?? gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(r4);
                gradientDrawable.setColor(iRgb);
                gradientDrawable.setCornerRadius(c0357u0.m842b((int) 24.0f));
                frameLayout.setBackground(gradientDrawable);
                frameLayout.setElevation(c0357u0.m842b(10));
                frameLayout.setContentDescription(c0353t0.f1772a);
                frameLayout.setOnClickListener(new ViewOnClickListenerC0120k(c0357u0, 2, c0353t0));
                TextView textView = new TextView(gestureDetectionService2);
                char[] chars = Character.toChars(c0353t0.f1775d);
                AbstractC3284h.m5897d(chars, "toChars(...)");
                textView.setText(new String(chars));
                textView.setTypeface((Typeface) ((C2243j) c0357u0.f1793o).getValue());
                textView.setTextSize(24.0f);
                textView.setGravity(17);
                textView.setTextColor(Color.rgb(173, 198, 255));
                frameLayout.addView(textView, new FrameLayout.LayoutParams(-1, -1));
                C2239f c2239fM844d = c0357u0.m844d();
                boolean z6 = r5.getBoolean(str2.concat("_left"), r4);
                float fM6058o = AbstractC3457a.m6058o(r5.getFloat(str2.concat("_y"), c0353t0.f1776e), 0.0f, 1.0f);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 < 30 || (dimensionPixelSize = r14.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars()).top) <= 0) {
                    int identifier = gestureDetectionService2.getResources().getIdentifier("status_bar_height", "dimen", "android");
                    dimensionPixelSize = identifier > 0 ? gestureDetectionService2.getResources().getDimensionPixelSize(identifier) : c0357u0.m842b(24);
                }
                try {
                    if (i6 >= 30) {
                        ?? r27 = r5;
                        iM842b = r14.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars()).bottom;
                        r26 = r27;
                        r25 = r27;
                        if (iM842b <= 0) {
                        }
                        iIntValue = ((Number) c2239fM844d.f7683i).intValue() - iM842b2;
                        if (iIntValue < 0) {
                            iIntValue = 0;
                        }
                        iIntValue2 = (((Number) c2239fM844d.f7684j).intValue() - iM842b) - iM842b2;
                        if (iIntValue2 < dimensionPixelSize) {
                            i4 = dimensionPixelSize;
                        } else {
                            i4 = iIntValue2;
                        }
                        layoutParams = new WindowManager.LayoutParams(iM842b2, iM842b2, 2038, 524552, -3);
                        layoutParams.gravity = 8388659;
                        if (z6) {
                            i5 = 0;
                        } else {
                            i5 = iIntValue;
                        }
                        layoutParams.x = i5;
                        layoutParams.y = (int) ((fM6058o * (i4 - dimensionPixelSize)) + dimensionPixelSize);
                        if (i6 >= 28) {
                            layoutParams.layoutInDisplayCutoutMode = 1;
                        }
                        gestureDetectionService = gestureDetectionService2;
                        r24 = 0;
                        r24 = 0;
                        frameLayout.setOnTouchListener(new ViewOnTouchListenerC0349s0(new C3292p(), new C3292p(), new C3293q(), layoutParams, new C3293q(), new C3291o(), c0357u0, iIntValue, dimensionPixelSize, i4, (FrameLayout) frameLayout, c0353t0));
                        r14.addView(frameLayout, layoutParams);
                        linkedHashMap.put(str2, frameLayout);
                        frameLayout.setScaleX(0.0f);
                        frameLayout.setScaleY(0.0f);
                        frameLayout.setAlpha(0.0f);
                        frameLayout.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(220L).setInterpolator(new OvershootInterpolator(1.2f)).start();
                    } else {
                        r26 = r5;
                    }
                    r14.addView(frameLayout, layoutParams);
                    linkedHashMap.put(str2, frameLayout);
                    frameLayout.setScaleX(0.0f);
                    frameLayout.setScaleY(0.0f);
                    frameLayout.setAlpha(0.0f);
                    frameLayout.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(220L).setInterpolator(new OvershootInterpolator(1.2f)).start();
                } catch (Exception unused2) {
                    linkedHashMap.remove(str2);
                }
                int identifier2 = gestureDetectionService2.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                if (identifier2 > 0) {
                    iM842b = gestureDetectionService2.getResources().getDimensionPixelSize(identifier2);
                    r25 = r26;
                } else {
                    iM842b = c0357u0.m842b(48);
                    r25 = r26;
                }
                iIntValue = ((Number) c2239fM844d.f7683i).intValue() - iM842b2;
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                iIntValue2 = (((Number) c2239fM844d.f7684j).intValue() - iM842b) - iM842b2;
                if (iIntValue2 < dimensionPixelSize) {
                    i4 = dimensionPixelSize;
                } else {
                    i4 = iIntValue2;
                }
                layoutParams = new WindowManager.LayoutParams(iM842b2, iM842b2, 2038, 524552, -3);
                layoutParams.gravity = 8388659;
                if (z6) {
                    i5 = 0;
                } else {
                    i5 = iIntValue;
                }
                layoutParams.x = i5;
                layoutParams.y = (int) ((fM6058o * (i4 - dimensionPixelSize)) + dimensionPixelSize);
                if (i6 >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                gestureDetectionService = gestureDetectionService2;
                r24 = 0;
                r24 = 0;
                frameLayout.setOnTouchListener(new ViewOnTouchListenerC0349s0(new C3292p(), new C3292p(), new C3293q(), layoutParams, new C3293q(), new C3291o(), c0357u0, iIntValue, dimensionPixelSize, i4, (FrameLayout) frameLayout, c0353t0));
            }
            c0357u0 = this;
            gestureDetectionService2 = gestureDetectionService;
            r4 = r24;
            r5 = r25;
        }
    }

    /* JADX INFO: renamed from: d */
    public C2239f m844d() {
        Rect bounds;
        WindowManager windowManager = (WindowManager) this.f1791m;
        if (Build.VERSION.SDK_INT >= 30) {
            bounds = windowManager.getCurrentWindowMetrics().getBounds();
        } else {
            Rect rect = new Rect();
            windowManager.getDefaultDisplay().getRectSize(rect);
            bounds = rect;
        }
        AbstractC3284h.m5895b(bounds);
        return new C2239f(Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height()));
    }

    /* JADX INFO: renamed from: e */
    public void m845e(C0353t0 c0353t0, FrameLayout frameLayout, WindowManager.LayoutParams layoutParams, int i4, int i5, int i6) {
        String str = c0353t0.f1773b;
        if ((layoutParams.width / 2) + layoutParams.x < ((Number) m844d().f7683i).intValue() / 2) {
            i4 = 0;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(layoutParams.x, i4);
        valueAnimatorOfInt.setDuration(180L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new C0280e(layoutParams, this, frameLayout, 2));
        valueAnimatorOfInt.start();
        ((SharedPreferences) this.f1790l).edit().putBoolean(str.concat("_left"), i4 == 0).putFloat(str.concat("_y"), AbstractC3457a.m6058o(i6 > i5 ? (layoutParams.y - i5) / (i6 - i5) : 0.0f, 0.0f, 1.0f)).apply();
    }

    @Override // p147h3.InterfaceC2156a
    public Object get() {
        return new C1520j((Context) ((InterfaceC2156a) this.f1787i).get(), (C1415e) ((InterfaceC2156a) this.f1788j).get(), (InterfaceC1636d) ((InterfaceC2156a) this.f1789k).get(), (C1513c) ((C0039g) this.f1790l).get(), (Executor) ((InterfaceC2156a) this.f1791m).get(), (InterfaceC1844c) ((InterfaceC2156a) this.f1792n).get(), new C1485d(14), new C1485d(13), (InterfaceC1635c) ((InterfaceC2156a) this.f1793o).get());
    }
}
