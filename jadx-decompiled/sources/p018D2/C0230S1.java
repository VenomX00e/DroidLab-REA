package p018D2;

import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.Arrays;
import java.util.Set;
import p005B.AbstractC0025a;
import p013C2.AbstractC0100a;
import p013C2.C0112g;
import p013C2.RunnableC0095V;
import p013C2.RunnableC0104c;
import p024E3.AbstractC0437g;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2361x;
import p156j3.C2359v;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.S1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0230S1 {

    /* JADX INFO: renamed from: D */
    public static volatile C0230S1 f822D;

    /* JADX INFO: renamed from: A */
    public float f823A;

    /* JADX INFO: renamed from: B */
    public final RunnableC0226R1 f824B;

    /* JADX INFO: renamed from: C */
    public final RunnableC0226R1 f825C;

    /* JADX INFO: renamed from: a */
    public final GestureDetectionService f826a;

    /* JADX INFO: renamed from: b */
    public WindowManager f827b;

    /* JADX INFO: renamed from: c */
    public FrameLayout f828c;

    /* JADX INFO: renamed from: d */
    public LinearLayout f829d;

    /* JADX INFO: renamed from: e */
    public ImageView f830e;

    /* JADX INFO: renamed from: f */
    public boolean f831f;

    /* JADX INFO: renamed from: g */
    public String f832g;

    /* JADX INFO: renamed from: h */
    public float f833h;

    /* JADX INFO: renamed from: i */
    public float f834i;

    /* JADX INFO: renamed from: j */
    public float f835j;

    /* JADX INFO: renamed from: k */
    public float f836k;

    /* JADX INFO: renamed from: l */
    public float f837l;

    /* JADX INFO: renamed from: m */
    public boolean f838m;

    /* JADX INFO: renamed from: n */
    public float f839n;

    /* JADX INFO: renamed from: o */
    public Set f840o;

    /* JADX INFO: renamed from: p */
    public long f841p;

    /* JADX INFO: renamed from: q */
    public volatile long f842q;

    /* JADX INFO: renamed from: r */
    public boolean f843r;

    /* JADX INFO: renamed from: s */
    public float f844s;

    /* JADX INFO: renamed from: t */
    public boolean f845t;

    /* JADX INFO: renamed from: u */
    public boolean f846u;

    /* JADX INFO: renamed from: v */
    public boolean f847v;

    /* JADX INFO: renamed from: w */
    public boolean f848w;

    /* JADX INFO: renamed from: x */
    public final Handler f849x;

    /* JADX INFO: renamed from: y */
    public RunnableC0104c f850y;

    /* JADX INFO: renamed from: z */
    public float f851z;

    public C0230S1(GestureDetectionService gestureDetectionService, C0112g c0112g) {
        AbstractC3284h.m5898e(c0112g, "actionExecutor");
        this.f826a = gestureDetectionService;
        this.f832g = "right";
        this.f833h = 30.0f;
        this.f834i = 120.0f;
        this.f835j = 20.0f;
        this.f837l = 8.0f;
        this.f838m = true;
        this.f839n = 1.0f;
        this.f840o = C2359v.f8138i;
        this.f849x = new Handler(Looper.getMainLooper());
        f822D = this;
        Object systemService = gestureDetectionService.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f827b = (WindowManager) systemService;
        m553g();
        this.f824B = new RunnableC0226R1(this, 1);
        this.f825C = new RunnableC0226R1(this, 0);
    }

    /* JADX INFO: renamed from: f */
    public static float m547f(SharedPreferences sharedPreferences, String str, float f) {
        try {
            return sharedPreferences.getFloat(str, f);
        } catch (ClassCastException unused) {
            try {
                return sharedPreferences.getInt(str, (int) f);
            } catch (Exception unused2) {
                try {
                    f = sharedPreferences.getLong(str, (long) f);
                } catch (Exception unused3) {
                }
                return f;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m548a(boolean z4) {
        this.f842q = System.currentTimeMillis();
        this.f839n = AbstractC3457a.m6058o(this.f839n + (z4 ? 0.25f : -0.25f), 0.25f, 4.0f);
        m556j(10L, 100);
        LinearLayout linearLayout = this.f829d;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(1);
            TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
            if (textView != null) {
                textView.setText(String.format("%.2fx", Arrays.copyOf(new Object[]{Float.valueOf(this.f839n)}, 1)));
            }
        }
        this.f826a.getSharedPreferences("droidlab_prefs", 0).edit().putFloat("feature_config_scroll_assist_base_speed", this.f839n).apply();
        this.f826a.getSharedPreferences("FlutterSharedPreferences", 0).edit().putFloat("flutter.feature_config_scroll_assist_base_speed", this.f839n).apply();
    }

    /* JADX INFO: renamed from: b */
    public final FrameLayout m549b(TapAccessibilityService tapAccessibilityService, String str, InterfaceC3202a interfaceC3202a) {
        FrameLayout frameLayout = new FrameLayout(tapAccessibilityService);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(m551d(36.0f), m551d(36.0f)));
        TextView textView = new TextView(tapAccessibilityService);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(2, 18.0f);
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.argb(80, 255, 255, 255));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(-1);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb(100, 139, 92, 246));
        AbstractC3284h.m5897d(colorStateListValueOf, "valueOf(...)");
        frameLayout.setBackground(new RippleDrawable(colorStateListValueOf, gradientDrawable, gradientDrawable2));
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setOnClickListener(new ViewOnClickListenerC0169D(1, interfaceC3202a));
        return frameLayout;
    }

    /* JADX INFO: renamed from: c */
    public final void m550c() {
        this.f845t = false;
        this.f843r = false;
        this.f846u = false;
        this.f844s = 0.0f;
        RunnableC0104c runnableC0104c = this.f850y;
        Handler handler = this.f849x;
        if (runnableC0104c != null) {
            handler.removeCallbacks(runnableC0104c);
        }
        this.f850y = null;
        handler.removeCallbacks(this.f825C);
        handler.removeCallbacks(this.f824B);
        m554h(this.f829d);
        this.f829d = null;
        m554h(this.f828c);
        this.f828c = null;
        this.f830e = null;
        this.f847v = false;
    }

    /* JADX INFO: renamed from: d */
    public final int m551d(float f) {
        return (int) TypedValue.applyDimension(1, f, this.f826a.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: e */
    public final void m552e(boolean z4) {
        GestureDetectionService gestureDetectionService = this.f826a;
        boolean z5 = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false);
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        boolean zM6011F = AbstractC3457a.m6011F();
        boolean z6 = z4 || gestureDetectionService.getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_config_scroll_assist_visualize", false);
        if (!z5 || !this.f831f || ((!this.f848w && !z6) || zM6011F || tapAccessibilityService == null)) {
            m550c();
            return;
        }
        if (this.f847v && this.f828c != null) {
            m558l();
            return;
        }
        TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
        if (tapAccessibilityService2 == null) {
            return;
        }
        Object systemService = tapAccessibilityService2.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f827b = (WindowManager) systemService;
        try {
            FrameLayout frameLayout = new FrameLayout(tapAccessibilityService2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            int i4 = (int) ((this.f833h / 100.0f) * 255);
            gradientDrawable.setColor(Color.argb(i4 <= 0 ? 1 : AbstractC3457a.m6059p(i4, 1, 255), 139, 92, 246));
            gradientDrawable.setCornerRadius(m551d(this.f835j / 2.0f));
            frameLayout.setBackground(gradientDrawable);
            float f = this.f835j * 0.8f;
            if (f < 6.0f) {
                f = 6.0f;
            }
            ImageView imageView = new ImageView(tapAccessibilityService2);
            imageView.setImageResource(R.drawable.ic_unfold_more);
            imageView.setColorFilter(-1);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m551d(f), m551d(f));
            layoutParams.gravity = 17;
            frameLayout.addView(imageView, layoutParams);
            this.f830e = imageView;
            int i5 = this.f832g.equals("left") ? 8388611 : 8388613;
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(m551d(this.f835j), m551d(this.f834i), 2032, 264, -3);
            layoutParams2.gravity = i5 | 16;
            layoutParams2.x = m551d(this.f837l);
            layoutParams2.y = m551d(this.f836k);
            frameLayout.setOnTouchListener(new ViewOnTouchListenerC0211N1(this, frameLayout));
            WindowManager windowManager = this.f827b;
            if (windowManager != null) {
                windowManager.addView(frameLayout, layoutParams2);
            }
            this.f828c = frameLayout;
            this.f847v = true;
            m557k();
            Log.d("ScrollAssistManager", "Pill overlay displayed successfully at position=" + this.f832g + ", yOffset=" + this.f836k + ".");
        } catch (Exception e2) {
            AbstractC0025a.m60v("Failed to display pill overlay: ", e2.getMessage(), "ScrollAssistManager");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m553g() {
        SharedPreferences sharedPreferences = this.f826a.getSharedPreferences("droidlab_prefs", 0);
        this.f831f = sharedPreferences.getBoolean("feature_scroll_assist", false);
        String string = sharedPreferences.getString("feature_config_scroll_assist_position", "right");
        this.f832g = string != null ? string : "right";
        this.f833h = m547f(sharedPreferences, "feature_config_scroll_assist_opacity", 30.0f);
        this.f834i = m547f(sharedPreferences, "feature_config_scroll_assist_height", 120.0f);
        this.f835j = m547f(sharedPreferences, "feature_config_scroll_assist_width", 20.0f);
        this.f836k = m547f(sharedPreferences, "feature_config_scroll_assist_y_offset", 0.0f);
        this.f837l = m547f(sharedPreferences, "feature_config_scroll_assist_edge_bias", 8.0f);
        this.f838m = sharedPreferences.getBoolean("feature_config_scroll_assist_haptic_enabled", true);
        this.f839n = m547f(sharedPreferences, "feature_config_scroll_assist_base_speed", 1.0f);
        String string2 = sharedPreferences.getString("feature_config_scroll_assist_whitelist_packages", "");
        String str = string2 != null ? string2 : "";
        this.f840o = str.length() == 0 ? AbstractC2361x.m4629p("com.android.chrome", "org.mozilla.firefox", "com.google.android.apps.maps", "com.instagram.android", "com.reddit.frontpage", "com.twitter.android", "com.facebook.katana") : AbstractC2349l.m4562h0(AbstractC0437g.m1026y0(str, new String[]{","}, 6));
        boolean z4 = sharedPreferences.getBoolean("feature_config_scroll_assist_visualize", false);
        Log.d("ScrollAssistManager", "Preferences loaded. Enabled: " + this.f831f + ", Position: " + this.f832g + ", Whitelist: " + this.f840o.size() + " apps, ForceVisualize: " + z4);
        this.f849x.post(new RunnableC0215O1(this, z4, 0));
    }

    /* JADX INFO: renamed from: h */
    public final void m554h(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        FrameLayout frameLayout = viewGroup instanceof FrameLayout ? (FrameLayout) viewGroup : null;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        LinearLayout linearLayout = viewGroup instanceof LinearLayout ? (LinearLayout) viewGroup : null;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        Object systemService = tapAccessibilityService != null ? tapAccessibilityService.getSystemService("window") : null;
        for (WindowManager windowManager : AbstractC2349l.m4544P(AbstractC2348k.m4539u0(new WindowManager[]{systemService instanceof WindowManager ? (WindowManager) systemService : null, this.f827b}))) {
            try {
                try {
                    windowManager.removeViewImmediate(viewGroup);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                windowManager.removeView(viewGroup);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m555i() {
        if (this.f845t) {
            this.f845t = false;
            this.f849x.removeCallbacks(this.f825C);
            m554h(this.f829d);
            this.f829d = null;
            Log.d("ScrollAssistManager", "Auto-scrolling stopped.");
            m557k();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m556j(long j4, int i4) {
        Vibrator defaultVibrator;
        try {
            int i5 = Build.VERSION.SDK_INT;
            GestureDetectionService gestureDetectionService = this.f826a;
            if (i5 >= 31) {
                Object systemService = gestureDetectionService.getSystemService("vibrator_manager");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                defaultVibrator = AbstractC0100a.m187b(systemService).getDefaultVibrator();
            } else {
                Object systemService2 = gestureDetectionService.getSystemService("vibrator");
                AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                defaultVibrator = (Vibrator) systemService2;
            }
            AbstractC3284h.m5895b(defaultVibrator);
            if (defaultVibrator.hasVibrator()) {
                defaultVibrator.vibrate(VibrationEffect.createOneShot(j4, AbstractC3457a.m6059p(i4, 1, 255)));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m557k() {
        ImageView imageView = this.f830e;
        if (imageView == null) {
            return;
        }
        this.f849x.post(new RunnableC0095V(this, 10, imageView));
    }

    /* JADX INFO: renamed from: l */
    public final void m558l() {
        View view = this.f828c;
        if (view == null) {
            return;
        }
        try {
            int i4 = this.f832g.equals("left") ? 8388611 : 8388613;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(m551d(this.f846u ? this.f835j * 2.0f : this.f835j), m551d(this.f834i), 2032, 264, -3);
            layoutParams.gravity = i4 | 16;
            layoutParams.x = m551d(this.f837l);
            layoutParams.y = m551d(this.f836k);
            GradientDrawable gradientDrawable = new GradientDrawable();
            boolean z4 = this.f846u;
            float f = z4 ? 0.85f : this.f833h / 100.0f;
            int i5 = z4 ? -5388545 : -7643914;
            int i6 = (int) (255 * f);
            int iM6059p = 1;
            if (i6 > 0) {
                iM6059p = AbstractC3457a.m6059p(i6, 1, 255);
            }
            gradientDrawable.setColor(Color.argb(iM6059p, Color.red(i5), Color.green(i5), Color.blue(i5)));
            gradientDrawable.setCornerRadius(m551d(this.f846u ? this.f835j : this.f835j / 2.0f));
            view.setBackground(gradientDrawable);
            int i7 = this.f846u ? -14804149 : -1;
            ImageView imageView = this.f830e;
            if (imageView != null) {
                imageView.setColorFilter(i7);
            }
            WindowManager windowManager = this.f827b;
            if (windowManager != null) {
                windowManager.updateViewLayout(view, layoutParams);
            }
        } catch (Exception e2) {
            AbstractC0025a.m60v("Failed to update pill layout: ", e2.getMessage(), "ScrollAssistManager");
        }
    }
}
