package p018D2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.U */
/* JADX INFO: loaded from: classes.dex */
public final class C0236U {

    /* JADX INFO: renamed from: a */
    public final GestureDetectionService f879a;

    /* JADX INFO: renamed from: c */
    public FrameLayout f881c;

    /* JADX INFO: renamed from: d */
    public C0228S f882d;

    /* JADX INFO: renamed from: e */
    public C0221Q f883e;

    /* JADX INFO: renamed from: f */
    public TextView f884f;

    /* JADX INFO: renamed from: g */
    public boolean f885g;

    /* JADX INFO: renamed from: h */
    public boolean f886h;

    /* JADX INFO: renamed from: k */
    public ValueAnimator f889k;

    /* JADX INFO: renamed from: l */
    public ValueAnimator f890l;

    /* JADX INFO: renamed from: b */
    public final Handler f880b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i */
    public float f887i = 0.5f;

    /* JADX INFO: renamed from: j */
    public float f888j = 0.5f;

    /* JADX INFO: renamed from: m */
    public final RunnableC0209N f891m = new RunnableC0209N(this, 1);

    public C0236U(GestureDetectionService gestureDetectionService) {
        this.f879a = gestureDetectionService;
    }

    /* JADX INFO: renamed from: a */
    public final int m580a(float f) {
        return (int) TypedValue.applyDimension(1, f, this.f879a.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: b */
    public final void m581b() {
        if (this.f881c == null || !this.f885g) {
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            Context context = tapAccessibilityService != null ? tapAccessibilityService : this.f879a;
            Object systemService = context.getSystemService("window");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, tapAccessibilityService != null ? 2032 : 2038, 280, -3);
            layoutParams.gravity = 8388627;
            layoutParams.x = 0;
            layoutParams.y = 0;
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setVisibility(8);
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.leftMargin = m580a(8.0f);
            linearLayout.setLayoutParams(layoutParams2);
            C0228S c0228s = new C0228S(context, 0);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(m580a(7.0f), m580a(190.0f));
            layoutParams3.setMarginStart(0);
            c0228s.setLayoutParams(layoutParams3);
            c0228s.setElevation(m580a(8.0f));
            c0228s.setOutlineProvider(new C0232T(0));
            c0228s.setClipToOutline(false);
            this.f882d = c0228s;
            linearLayout.addView(c0228s);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            int iM580a = m580a(14.0f);
            int iM580a2 = m580a(8.0f);
            linearLayout2.setPadding(iM580a, iM580a2, iM580a, iM580a2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(m580a(28.0f));
            gradientDrawable.setColor(Color.parseColor("#14151C"));
            linearLayout2.setBackground(gradientDrawable);
            linearLayout2.setElevation(m580a(8.0f));
            linearLayout2.setOutlineProvider(new C0364w(2, this));
            linearLayout2.setClipToOutline(false);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.setMarginStart(m580a(12.0f));
            layoutParams4.setMarginEnd(m580a(16.0f));
            linearLayout2.setLayoutParams(layoutParams4);
            FrameLayout frameLayout2 = new FrameLayout(context);
            int iM580a3 = m580a(24.0f);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(Color.parseColor("#1FADC6FF"));
            frameLayout2.setBackground(gradientDrawable2);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(iM580a3, iM580a3);
            layoutParams5.setMarginEnd(m580a(8.0f));
            frameLayout2.setLayoutParams(layoutParams5);
            C0221Q c0221q = new C0221Q(context);
            int iM580a4 = m580a(16.0f);
            c0221q.setLayoutParams(new FrameLayout.LayoutParams(iM580a4, iM580a4, 17));
            this.f883e = c0221q;
            frameLayout2.addView(c0221q);
            linearLayout2.addView(frameLayout2);
            TextView textView = new TextView(context);
            textView.setText("50%");
            textView.setTextColor(-1);
            textView.setTextSize(13.0f);
            textView.setTypeface(Typeface.create("sans-serif-medium", 1));
            textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.f884f = textView;
            linearLayout2.addView(textView);
            linearLayout.addView(linearLayout2);
            frameLayout.addView(linearLayout);
            try {
                windowManager.addView(frameLayout, layoutParams);
                this.f885g = true;
                this.f881c = frameLayout;
            } catch (Exception e2) {
                AbstractC0025a.m60v("Failed to add BrightnessSliderHud to WindowManager: ", e2.getMessage(), "BrightnessSliderHud");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m582c() {
        FrameLayout frameLayout = this.f881c;
        if (frameLayout == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f889k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f886h = true;
        frameLayout.setVisibility(0);
        float width = frameLayout.getWidth() > 0 ? frameLayout.getWidth() : m580a(160.0f);
        frameLayout.setTranslationX(-width);
        frameLayout.setAlpha(0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(260L);
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator(0.65f));
        valueAnimatorOfFloat.addUpdateListener(new C0352t(frameLayout, width, 3));
        valueAnimatorOfFloat.start();
        this.f889k = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: d */
    public final void m583d(boolean z4) {
        FrameLayout frameLayout = this.f881c;
        if (frameLayout == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f889k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f890l;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (!this.f886h || z4) {
            this.f886h = false;
            frameLayout.setVisibility(8);
            return;
        }
        float width = frameLayout.getWidth() > 0 ? frameLayout.getWidth() : m580a(160.0f);
        int i4 = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(220L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator(1.8f));
        valueAnimatorOfFloat.addUpdateListener(new C0352t(frameLayout, width, i4));
        valueAnimatorOfFloat.addListener(new C0320m(this, i4, frameLayout));
        valueAnimatorOfFloat.start();
        this.f889k = valueAnimatorOfFloat;
    }
}
