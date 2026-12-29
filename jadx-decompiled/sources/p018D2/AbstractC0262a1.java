package p018D2;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.ArrayList;
import java.util.Locale;
import p005B.AbstractC0025a;
import p013C2.C0126n;
import p013C2.RunnableC0083I;
import p013C2.RunnableC0131r;
import p013C2.ViewOnClickListenerC0120k;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p028F2.C0546w0;
import p152i3.C2239f;
import p156j3.AbstractC2349l;
import p159k1.C2412i;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3293q;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.a1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0262a1 {

    /* JADX INFO: renamed from: a */
    public static WindowManager f1031a;

    /* JADX INFO: renamed from: b */
    public static final ArrayList f1032b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public static boolean f1033c;

    /* JADX INFO: renamed from: a */
    public static FrameLayout m606a(Context context) {
        Typeface typefaceCreateFromAsset;
        int iM612g = m612g(context, 48.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM612g, iM612g);
        layoutParams.gravity = 17;
        frameLayout.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.rgb(28, 30, 36));
        gradientDrawable.setCornerRadius(m612g(context, 24.0f));
        frameLayout.setBackground(gradientDrawable);
        frameLayout.setElevation(m612g(context, 10.0f));
        try {
            typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "flutter_assets/fonts/MaterialIcons-Regular.otf");
        } catch (Exception unused) {
            typefaceCreateFromAsset = null;
        }
        TextView textView = new TextView(context);
        char[] chars = Character.toChars(63551);
        AbstractC3284h.m5897d(chars, "toChars(...)");
        textView.setText(new String(chars));
        textView.setTypeface(typefaceCreateFromAsset);
        textView.setTextSize(24.0f);
        textView.setGravity(17);
        textView.setTextColor(Color.rgb(173, 198, 255));
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(textView);
        return frameLayout;
    }

    /* JADX INFO: renamed from: b */
    public static void m607b(Context context, C0249X0 c0249x0) {
        C2239f c2239fM615j = m615j(context);
        WindowManager windowManager = (WindowManager) c2239fM615j.f7683i;
        int iIntValue = ((Number) c2239fM615j.f7684j).intValue();
        int iM612g = m612g(context, 12.0f);
        int iM612g2 = m612g(context, 48.0f);
        int iM612g3 = c0249x0.f973g;
        if (iM612g3 <= 0) {
            iM612g3 = m612g(context, 320.0f);
        }
        int iM612g4 = c0249x0.f974h;
        if (iM612g4 <= 0) {
            iM612g4 = m612g(context, 460.0f);
        }
        c0249x0.f973g = iM612g3;
        c0249x0.f974h = iM612g4;
        boolean z4 = c0249x0.f970d;
        int i4 = z4 ? (iM612g * 2) + iM612g2 : iM612g3 + (iM612g * 2);
        int i5 = z4 ? (iM612g * 2) + iM612g2 : (iM612g * 2) + iM612g4;
        boolean zM616k = m616k(context);
        int i6 = c0249x0.f970d ? 8 : 0;
        int i7 = i6 | 288;
        if (zM616k) {
            i7 = i6 | 524576;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i4, i5, iIntValue, i7, -3);
        layoutParams.gravity = 8388659;
        layoutParams.x = c0249x0.f971e;
        layoutParams.y = c0249x0.f972f;
        C3293q c3293q = new C3293q();
        C3293q c3293q2 = new C3293q();
        int i8 = 2;
        RunnableC0131r runnableC0131r = new RunnableC0131r(c0249x0, i8, windowManager);
        C0245W0 c0245w0 = new C0245W0(context, new C0295h(c0249x0, c3293q, c3293q2, i8), new C0202L0(c0249x0, c3293q, c3293q2, runnableC0131r, 1), new C0206M0(c0249x0, runnableC0131r, context, iM612g, windowManager, 1), new C0158A0(c0249x0, 1, context), new C0126n(6, c0249x0), new C0546w0(iM612g, 10, c0249x0, context));
        c0245w0.setClipChildren(false);
        c0245w0.setClipToPadding(false);
        c0249x0.f978l = c0245w0;
        View viewM606a = c0249x0.f970d ? m606a(context) : m608c(context, c0249x0);
        c0245w0.addView(viewM606a);
        windowManager.addView(c0245w0, layoutParams);
        viewM606a.setAlpha(0.0f);
        viewM606a.setScaleX(0.65f);
        viewM606a.setScaleY(0.65f);
        viewM606a.animate().alpha(c0249x0.f975i).scaleX(1.0f).scaleY(1.0f).setDuration(340L).setInterpolator(new OvershootInterpolator(1.2f)).start();
    }

    /* JADX INFO: renamed from: c */
    public static LinearLayout m608c(final Context context, final C0249X0 c0249x0) {
        final int iM612g = m612g(context, 12.0f);
        LinearLayout linearLayout = new LinearLayout(context);
        final int i4 = 1;
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        final int i5 = 0;
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-15459804);
        gradientDrawable.setCornerRadius(m612g(context, 16.0f));
        gradientDrawable.setStroke(m612g(context, 1.0f), Color.argb(60, 173, 198, 255));
        linearLayout.setBackground(gradientDrawable);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(iM612g, iM612g, iM612g, iM612g);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setElevation(m612g(context, 10.0f));
        linearLayout.setAlpha(c0249x0.f975i);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(-14998734);
        final int i6 = 2;
        int i7 = 3;
        gradientDrawable2.setCornerRadii(new float[]{m612g(context, 16.0f), m612g(context, 16.0f), m612g(context, 16.0f), m612g(context, 16.0f), 0.0f, 0.0f, 0.0f, 0.0f});
        linearLayout2.setBackground(gradientDrawable2);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, m612g(context, 42.0f)));
        linearLayout2.setPadding(m612g(context, 10.0f), 0, m612g(context, 10.0f), 0);
        TextView textView = new TextView(context);
        textView.setText("‹");
        textView.setTextSize(20.0f);
        textView.setTextColor(-5388545);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setPadding(m612g(context, 6.0f), m612g(context, 2.0f), m612g(context, 6.0f), m612g(context, 2.0f));
        textView.setOnClickListener(new View.OnClickListener() { // from class: D2.S0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebView webView;
                switch (i5) {
                    case 0:
                        C0249X0 c0249x1 = c0249x0;
                        WebView webView2 = c0249x1.f979m;
                        if (webView2 != null && webView2.canGoBack() && (webView = c0249x1.f979m) != null) {
                            webView.goBack();
                            break;
                        }
                        break;
                    case 1:
                        AbstractC0262a1.m610e(c0249x0);
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        WebView webView3 = c0249x0.f979m;
                        if (webView3 != null) {
                            webView3.reload();
                        }
                        break;
                    default:
                        AbstractC0262a1.m610e(c0249x0);
                        break;
                }
            }
        });
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(context);
        textView2.setText(c0249x0.f969c);
        textView2.setTextColor(-1);
        textView2.setTypeface(null, 1);
        textView2.setTextSize(13.0f);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginStart(m612g(context, 4.0f));
        layoutParams2.setMarginEnd(m612g(context, 4.0f));
        textView2.setLayoutParams(layoutParams2);
        c0249x0.f981o = textView2;
        linearLayout2.addView(textView2);
        TextView textView3 = new TextView(context);
        textView3.setText("−");
        textView3.setTextSize(18.0f);
        textView3.setTextColor(-5388545);
        textView3.setGravity(17);
        textView3.setIncludeFontPadding(false);
        textView3.setPadding(m612g(context, 6.0f), m612g(context, 2.0f), m612g(context, 6.0f), m612g(context, 2.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: D2.T0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                int iM612g2;
                int iM612g3;
                switch (i5) {
                    case 0:
                        AbstractC0262a1.m623r(context, c0249x0);
                        break;
                    default:
                        WindowManager windowManager2 = AbstractC0262a1.f1031a;
                        C0249X0 c0249x1 = c0249x0;
                        C0245W0 c0245w0 = c0249x1.f978l;
                        if (c0245w0 != null && (windowManager = AbstractC0262a1.f1031a) != null) {
                            ViewGroup.LayoutParams layoutParams3 = c0245w0.getLayoutParams();
                            WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
                            if (layoutParams4 != null) {
                                Context context2 = context;
                                int iM612g4 = AbstractC0262a1.m612g(context2, 12.0f);
                                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                                int i8 = displayMetrics.widthPixels;
                                int i9 = displayMetrics.heightPixels;
                                int i10 = layoutParams4.width;
                                int i11 = layoutParams4.height;
                                int i12 = layoutParams4.x;
                                int i13 = layoutParams4.y;
                                if (c0249x1.f977k) {
                                    c0249x1.f977k = false;
                                    int i14 = iM612g4 * 2;
                                    iM612g2 = AbstractC0262a1.m612g(context2, 320.0f) + i14;
                                    iM612g3 = AbstractC0262a1.m612g(context2, 460.0f) + i14;
                                    TextView textView4 = c0249x1.f982p;
                                    if (textView4 != null) {
                                        textView4.setText("↗");
                                    }
                                } else {
                                    c0249x1.f977k = true;
                                    iM612g2 = i8 - AbstractC0262a1.m612g(context2, 24.0f);
                                    int i15 = iM612g4 * 2;
                                    int iM612g5 = AbstractC0262a1.m612g(context2, 420.0f) + i15;
                                    if (iM612g2 > iM612g5) {
                                        iM612g2 = iM612g5;
                                    }
                                    int iM612g6 = i9 - AbstractC0262a1.m612g(context2, 48.0f);
                                    iM612g3 = AbstractC0262a1.m612g(context2, 640.0f) + i15;
                                    if (iM612g6 <= iM612g3) {
                                        iM612g3 = iM612g6;
                                    }
                                    TextView textView5 = c0249x1.f982p;
                                    if (textView5 != null) {
                                        textView5.setText("↙");
                                    }
                                }
                                C3293q c3293q = new C3293q();
                                c3293q.f11162i = i12;
                                C3293q c3293q2 = new C3293q();
                                c3293q2.f11162i = i13;
                                WindowManager.LayoutParams layoutParams5 = layoutParams4;
                                if (c3293q.f11162i + iM612g2 > i8) {
                                    int i16 = i8 - iM612g2;
                                    if (i16 < 0) {
                                        i16 = 0;
                                    }
                                    c3293q.f11162i = i16;
                                }
                                if (c3293q2.f11162i + iM612g3 > i9) {
                                    int i17 = i9 - iM612g3;
                                    if (i17 < 0) {
                                        i17 = 0;
                                    }
                                    c3293q2.f11162i = i17;
                                }
                                ValueAnimator valueAnimator = c0249x1.f984r;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat.setDuration(240L);
                                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.8f));
                                int i18 = iM612g3;
                                int i19 = iM612g2;
                                valueAnimatorOfFloat.addUpdateListener(new C0194J0(layoutParams5, i10, i19, i11, i18, i12, c3293q, i13, c3293q2, c0249x1, windowManager, c0245w0, 1));
                                valueAnimatorOfFloat.addListener(new C0222Q0(c0249x1, i19, iM612g4, i18, context2, 1));
                                valueAnimatorOfFloat.start();
                                c0249x1.f984r = valueAnimatorOfFloat;
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout2.addView(textView3);
        TextView textView4 = new TextView(context);
        textView4.setText(c0249x0.f977k ? "↙" : "↗");
        textView4.setTextSize(16.0f);
        textView4.setTextColor(-5388545);
        textView4.setGravity(17);
        textView4.setIncludeFontPadding(false);
        textView4.setPadding(m612g(context, 6.0f), m612g(context, 2.0f), m612g(context, 6.0f), m612g(context, 2.0f));
        textView4.setOnClickListener(new View.OnClickListener() { // from class: D2.T0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                int iM612g2;
                int iM612g3;
                switch (i4) {
                    case 0:
                        AbstractC0262a1.m623r(context, c0249x0);
                        break;
                    default:
                        WindowManager windowManager2 = AbstractC0262a1.f1031a;
                        C0249X0 c0249x1 = c0249x0;
                        C0245W0 c0245w0 = c0249x1.f978l;
                        if (c0245w0 != null && (windowManager = AbstractC0262a1.f1031a) != null) {
                            ViewGroup.LayoutParams layoutParams3 = c0245w0.getLayoutParams();
                            WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
                            if (layoutParams4 != null) {
                                Context context2 = context;
                                int iM612g4 = AbstractC0262a1.m612g(context2, 12.0f);
                                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                                int i8 = displayMetrics.widthPixels;
                                int i9 = displayMetrics.heightPixels;
                                int i10 = layoutParams4.width;
                                int i11 = layoutParams4.height;
                                int i12 = layoutParams4.x;
                                int i13 = layoutParams4.y;
                                if (c0249x1.f977k) {
                                    c0249x1.f977k = false;
                                    int i14 = iM612g4 * 2;
                                    iM612g2 = AbstractC0262a1.m612g(context2, 320.0f) + i14;
                                    iM612g3 = AbstractC0262a1.m612g(context2, 460.0f) + i14;
                                    TextView textView5 = c0249x1.f982p;
                                    if (textView5 != null) {
                                        textView5.setText("↗");
                                    }
                                } else {
                                    c0249x1.f977k = true;
                                    iM612g2 = i8 - AbstractC0262a1.m612g(context2, 24.0f);
                                    int i15 = iM612g4 * 2;
                                    int iM612g5 = AbstractC0262a1.m612g(context2, 420.0f) + i15;
                                    if (iM612g2 > iM612g5) {
                                        iM612g2 = iM612g5;
                                    }
                                    int iM612g6 = i9 - AbstractC0262a1.m612g(context2, 48.0f);
                                    iM612g3 = AbstractC0262a1.m612g(context2, 640.0f) + i15;
                                    if (iM612g6 <= iM612g3) {
                                        iM612g3 = iM612g6;
                                    }
                                    TextView textView6 = c0249x1.f982p;
                                    if (textView6 != null) {
                                        textView6.setText("↙");
                                    }
                                }
                                C3293q c3293q = new C3293q();
                                c3293q.f11162i = i12;
                                C3293q c3293q2 = new C3293q();
                                c3293q2.f11162i = i13;
                                WindowManager.LayoutParams layoutParams5 = layoutParams4;
                                if (c3293q.f11162i + iM612g2 > i8) {
                                    int i16 = i8 - iM612g2;
                                    if (i16 < 0) {
                                        i16 = 0;
                                    }
                                    c3293q.f11162i = i16;
                                }
                                if (c3293q2.f11162i + iM612g3 > i9) {
                                    int i17 = i9 - iM612g3;
                                    if (i17 < 0) {
                                        i17 = 0;
                                    }
                                    c3293q2.f11162i = i17;
                                }
                                ValueAnimator valueAnimator = c0249x1.f984r;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat.setDuration(240L);
                                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.8f));
                                int i18 = iM612g3;
                                int i19 = iM612g2;
                                valueAnimatorOfFloat.addUpdateListener(new C0194J0(layoutParams5, i10, i19, i11, i18, i12, c3293q, i13, c3293q2, c0249x1, windowManager, c0245w0, 1));
                                valueAnimatorOfFloat.addListener(new C0222Q0(c0249x1, i19, iM612g4, i18, context2, 1));
                                valueAnimatorOfFloat.start();
                                c0249x1.f984r = valueAnimatorOfFloat;
                                break;
                            }
                        }
                        break;
                }
            }
        });
        c0249x0.f982p = textView4;
        linearLayout2.addView(textView4);
        String lowerCase = m614i(context, "floatweb_close_button_position", "top").toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        boolean zEquals = lowerCase.equals("bottom");
        if (!zEquals) {
            TextView textView5 = new TextView(context);
            textView5.setText("×");
            textView5.setTextSize(20.0f);
            textView5.setTextColor(Color.argb(220, 255, 120, 120));
            textView5.setGravity(17);
            textView5.setIncludeFontPadding(false);
            textView5.setPadding(m612g(context, 6.0f), m612g(context, 2.0f), m612g(context, 6.0f), m612g(context, 2.0f));
            textView5.setOnClickListener(new View.OnClickListener() { // from class: D2.S0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WebView webView;
                    switch (i4) {
                        case 0:
                            C0249X0 c0249x1 = c0249x0;
                            WebView webView2 = c0249x1.f979m;
                            if (webView2 != null && webView2.canGoBack() && (webView = c0249x1.f979m) != null) {
                                webView.goBack();
                                break;
                            }
                            break;
                        case 1:
                            AbstractC0262a1.m610e(c0249x0);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            WebView webView3 = c0249x0.f979m;
                            if (webView3 != null) {
                                webView3.reload();
                            }
                            break;
                        default:
                            AbstractC0262a1.m610e(c0249x0);
                            break;
                    }
                }
            });
            linearLayout2.addView(textView5);
        }
        linearLayout.addView(linearLayout2);
        ProgressBar progressBar = new ProgressBar(context, null, R.attr.progressBarStyleHorizontal);
        progressBar.setIndeterminate(false);
        progressBar.setMax(100);
        progressBar.setProgress(0);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        gradientDrawable3.setColor(-5388545);
        progressBar.setProgressDrawable(gradientDrawable3);
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, m612g(context, 2.0f)));
        progressBar.setVisibility(0);
        c0249x0.f980n = progressBar;
        linearLayout.addView(progressBar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        WebView webView = c0249x0.f979m;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
        } else {
            webView = new WebView(context);
            webView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            webView.setBackgroundColor(-15459804);
            webView.setFocusable(true);
            webView.setFocusableInTouchMode(true);
            webView.setClickable(true);
            webView.requestFocus();
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setAllowFileAccess(true);
            settings.setAllowContentAccess(true);
            settings.setMixedContentMode(0);
            if (c0249x0.f976j) {
                settings.setUserAgentString("Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.2.0 Safari/537.36");
            }
            webView.setOnTouchListener(new ViewOnTouchListenerC0161B(i4, c0249x0));
            webView.setWebViewClient(new C0253Y0(c0249x0));
            webView.setWebChromeClient(new C0257Z0(c0249x0));
            webView.loadUrl(c0249x0.f968b);
        }
        c0249x0.f979m = webView;
        frameLayout.addView(webView);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout3.setGravity(17);
        linearLayout3.setBackgroundColor(-15459804);
        linearLayout3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout3.setPadding(m612g(context, 20.0f), m612g(context, 20.0f), m612g(context, 20.0f), m612g(context, 20.0f));
        linearLayout3.setVisibility(8);
        TextView textView6 = new TextView(context);
        textView6.setText("⚡");
        textView6.setTextSize(28.0f);
        textView6.setGravity(17);
        linearLayout3.addView(textView6);
        TextView textView7 = new TextView(context);
        textView7.setText("Can't reach host");
        textView7.setTextColor(-1);
        textView7.setTypeface(null, 1);
        textView7.setTextSize(15.0f);
        textView7.setGravity(17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = m612g(context, 8.0f);
        textView7.setLayoutParams(layoutParams3);
        linearLayout3.addView(textView7);
        TextView textView8 = new TextView(context);
        textView8.setText("Check connection or make sure device is on the same local network.");
        textView8.setTextColor(Color.argb(160, 255, 255, 255));
        textView8.setTextSize(12.0f);
        textView8.setGravity(17);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = m612g(context, 4.0f);
        layoutParams4.bottomMargin = m612g(context, 14.0f);
        textView8.setLayoutParams(layoutParams4);
        linearLayout3.addView(textView8);
        TextView textView9 = new TextView(context);
        textView9.setText("Try Again");
        textView9.setTextColor(-15459804);
        textView9.setTypeface(null, 1);
        textView9.setTextSize(12.5f);
        textView9.setGravity(17);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(0);
        gradientDrawable4.setColor(-5388545);
        gradientDrawable4.setCornerRadius(m612g(context, 8.0f));
        textView9.setBackground(gradientDrawable4);
        textView9.setPadding(m612g(context, 16.0f), m612g(context, 8.0f), m612g(context, 16.0f), m612g(context, 8.0f));
        textView9.setOnClickListener(new ViewOnClickListenerC0120k(linearLayout3, 4, c0249x0));
        linearLayout3.addView(textView9);
        c0249x0.f983q = linearLayout3;
        frameLayout.addView(linearLayout3);
        linearLayout.addView(frameLayout);
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        GradientDrawable gradientDrawable5 = new GradientDrawable();
        gradientDrawable5.setShape(0);
        gradientDrawable5.setColor(-14998734);
        gradientDrawable5.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, m612g(context, 16.0f), m612g(context, 16.0f), m612g(context, 16.0f), m612g(context, 16.0f)});
        linearLayout4.setBackground(gradientDrawable5);
        linearLayout4.setLayoutParams(new LinearLayout.LayoutParams(-1, m612g(context, 32.0f)));
        linearLayout4.setPadding(m612g(context, 12.0f), 0, m612g(context, 8.0f), 0);
        TextView textView10 = new TextView(context);
        textView10.setText(((int) (c0249x0.f975i * 100)) + "%");
        textView10.setTextSize(11.0f);
        textView10.setTextColor(-5388545);
        textView10.setGravity(17);
        GradientDrawable gradientDrawable6 = new GradientDrawable();
        gradientDrawable6.setShape(0);
        gradientDrawable6.setColor(Color.argb(35, 173, 198, 255));
        gradientDrawable6.setCornerRadius(m612g(context, 6.0f));
        textView10.setBackground(gradientDrawable6);
        textView10.setPadding(m612g(context, 6.0f), m612g(context, 2.0f), m612g(context, 6.0f), m612g(context, 2.0f));
        textView10.setOnClickListener(new ViewOnClickListenerC0252Y(c0249x0, linearLayout, textView10, i4));
        linearLayout4.addView(textView10);
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(m612g(context, 6.0f), -1));
        linearLayout4.addView(view);
        TextView textView11 = new TextView(context);
        textView11.setText(c0249x0.f976j ? "Desktop" : "Mobile");
        textView11.setTextSize(11.0f);
        textView11.setTextColor(-5388545);
        textView11.setGravity(17);
        GradientDrawable gradientDrawable7 = new GradientDrawable();
        gradientDrawable7.setShape(0);
        gradientDrawable7.setColor(Color.argb(35, 173, 198, 255));
        gradientDrawable7.setCornerRadius(m612g(context, 6.0f));
        textView11.setBackground(gradientDrawable7);
        textView11.setPadding(m612g(context, 6.0f), m612g(context, 2.0f), m612g(context, 6.0f), m612g(context, 2.0f));
        textView11.setOnClickListener(new ViewOnClickListenerC0120k(c0249x0, i7, textView11));
        linearLayout4.addView(textView11);
        View view2 = new View(context);
        view2.setLayoutParams(new LinearLayout.LayoutParams(m612g(context, 6.0f), -1));
        linearLayout4.addView(view2);
        TextView textView12 = new TextView(context);
        textView12.setText("↻ Reload");
        textView12.setTextSize(11.0f);
        textView12.setTextColor(-5388545);
        textView12.setGravity(17);
        GradientDrawable gradientDrawable8 = new GradientDrawable();
        gradientDrawable8.setShape(0);
        gradientDrawable8.setColor(Color.argb(35, 173, 198, 255));
        gradientDrawable8.setCornerRadius(m612g(context, 6.0f));
        textView12.setBackground(gradientDrawable8);
        textView12.setPadding(m612g(context, 6.0f), m612g(context, 2.0f), m612g(context, 6.0f), m612g(context, 2.0f));
        textView12.setOnClickListener(new View.OnClickListener() { // from class: D2.S0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                WebView webView2;
                switch (i6) {
                    case 0:
                        C0249X0 c0249x1 = c0249x0;
                        WebView webView3 = c0249x1.f979m;
                        if (webView3 != null && webView3.canGoBack() && (webView2 = c0249x1.f979m) != null) {
                            webView2.goBack();
                            break;
                        }
                        break;
                    case 1:
                        AbstractC0262a1.m610e(c0249x0);
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        WebView webView4 = c0249x0.f979m;
                        if (webView4 != null) {
                            webView4.reload();
                        }
                        break;
                    default:
                        AbstractC0262a1.m610e(c0249x0);
                        break;
                }
            }
        });
        linearLayout4.addView(textView12);
        if (zEquals) {
            View view3 = new View(context);
            view3.setLayoutParams(new LinearLayout.LayoutParams(m612g(context, 6.0f), -1));
            linearLayout4.addView(view3);
            TextView textView13 = new TextView(context);
            textView13.setText("✕ Close");
            textView13.setTextSize(11.0f);
            textView13.setTextColor(Color.parseColor("#FF5C5C"));
            textView13.setGravity(17);
            textView13.setIncludeFontPadding(false);
            GradientDrawable gradientDrawable9 = new GradientDrawable();
            gradientDrawable9.setShape(0);
            gradientDrawable9.setColor(Color.argb(35, 255, 92, 92));
            gradientDrawable9.setCornerRadius(m612g(context, 6.0f));
            textView13.setBackground(gradientDrawable9);
            textView13.setPadding(m612g(context, 6.0f), m612g(context, 2.0f), m612g(context, 6.0f), m612g(context, 2.0f));
            final int i8 = 3;
            textView13.setOnClickListener(new View.OnClickListener() { // from class: D2.S0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    WebView webView2;
                    switch (i8) {
                        case 0:
                            C0249X0 c0249x1 = c0249x0;
                            WebView webView3 = c0249x1.f979m;
                            if (webView3 != null && webView3.canGoBack() && (webView2 = c0249x1.f979m) != null) {
                                webView2.goBack();
                                break;
                            }
                            break;
                        case 1:
                            AbstractC0262a1.m610e(c0249x0);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            WebView webView4 = c0249x0.f979m;
                            if (webView4 != null) {
                                webView4.reload();
                            }
                            break;
                        default:
                            AbstractC0262a1.m610e(c0249x0);
                            break;
                    }
                }
            });
            linearLayout4.addView(textView13);
        }
        View view4 = new View(context);
        view4.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        linearLayout4.addView(view4);
        final C3293q c3293q = new C3293q();
        final C3293q c3293q2 = new C3293q();
        final C3292p c3292p = new C3292p();
        final C3292p c3292p2 = new C3292p();
        final C3291o c3291o = new C3291o();
        TextView textView14 = new TextView(context);
        textView14.setText("◢");
        textView14.setTextSize(12.0f);
        textView14.setTextColor(-5388545);
        textView14.setGravity(17);
        textView14.setIncludeFontPadding(false);
        GradientDrawable gradientDrawable10 = new GradientDrawable();
        gradientDrawable10.setShape(0);
        gradientDrawable10.setColor(Color.argb(35, 173, 198, 255));
        gradientDrawable10.setCornerRadius(m612g(context, 4.0f));
        textView14.setBackground(gradientDrawable10);
        textView14.setPadding(m612g(context, 8.0f), m612g(context, 4.0f), m612g(context, 8.0f), m612g(context, 4.0f));
        textView14.setOnTouchListener(new View.OnTouchListener() { // from class: D2.U0
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
            
                if (r5 != 3) goto L19;
             */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean onTouch(View view5, MotionEvent motionEvent) {
                WindowManager windowManager = AbstractC0262a1.f1031a;
                C0249X0 c0249x1 = c0249x0;
                C0245W0 c0245w0 = c0249x1.f978l;
                if (c0245w0 != null) {
                    ViewGroup.LayoutParams layoutParams5 = c0245w0.getLayoutParams();
                    WindowManager.LayoutParams layoutParams6 = layoutParams5 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams5 : null;
                    if (layoutParams6 != null) {
                        int actionMasked = motionEvent.getActionMasked();
                        C3293q c3293q3 = c3293q;
                        C3293q c3293q4 = c3293q2;
                        C3292p c3292p3 = c3292p;
                        C3292p c3292p4 = c3292p2;
                        C3291o c3291o2 = c3291o;
                        if (actionMasked == 0) {
                            c3293q3.f11162i = layoutParams6.width;
                            c3293q4.f11162i = layoutParams6.height;
                            c3292p3.f11161i = motionEvent.getRawX();
                            c3292p4.f11161i = motionEvent.getRawY();
                            c3291o2.f11160i = true;
                            ViewParent parent2 = c0245w0.getParent();
                            if (parent2 == null) {
                                return true;
                            }
                            parent2.requestDisallowInterceptTouchEvent(true);
                            return true;
                        }
                        Context context2 = context;
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (!c3291o2.f11160i) {
                                    return true;
                                }
                                int rawX = (int) (motionEvent.getRawX() - c3292p3.f11161i);
                                int rawY = (int) (motionEvent.getRawY() - c3292p4.f11161i);
                                int iM612g2 = AbstractC0262a1.m612g(context2, 220.0f);
                                int i9 = iM612g * 2;
                                int i10 = iM612g2 + i9;
                                int iM612g3 = AbstractC0262a1.m612g(context2, 260.0f) + i9;
                                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                                int i11 = displayMetrics.widthPixels - layoutParams6.x;
                                int iM612g4 = AbstractC0262a1.m612g(context2, 560.0f) + i9;
                                if (i11 > iM612g4) {
                                    i11 = iM612g4;
                                }
                                int i12 = displayMetrics.heightPixels - layoutParams6.y;
                                int iM612g5 = AbstractC0262a1.m612g(context2, 780.0f) + i9;
                                if (i12 > iM612g5) {
                                    i12 = iM612g5;
                                }
                                int i13 = c3293q3.f11162i + rawX;
                                if (i11 < i10) {
                                    i11 = i10;
                                }
                                int iM6059p = AbstractC3457a.m6059p(i13, i10, i11);
                                int i14 = c3293q4.f11162i + rawY;
                                if (i12 < iM612g3) {
                                    i12 = iM612g3;
                                }
                                int iM6059p2 = AbstractC3457a.m6059p(i14, iM612g3, i12);
                                layoutParams6.width = iM6059p;
                                layoutParams6.height = iM6059p2;
                                c0249x1.f973g = iM6059p - i9;
                                c0249x1.f974h = iM6059p2 - i9;
                                c0249x1.f977k = false;
                                TextView textView15 = c0249x1.f982p;
                                if (textView15 != null) {
                                    textView15.setText("↗");
                                }
                                try {
                                    ((WindowManager) AbstractC0262a1.m615j(context2).f7683i).updateViewLayout(c0245w0, layoutParams6);
                                    return true;
                                } catch (Exception unused) {
                                    return true;
                                }
                            }
                        }
                        c3291o2.f11160i = false;
                        AbstractC0262a1.m621p(context2, c0249x1);
                        return true;
                    }
                }
                return false;
            }
        });
        linearLayout4.addView(textView14);
        linearLayout.addView(linearLayout4);
        return linearLayout;
    }

    /* JADX INFO: renamed from: d */
    public static void m609d() {
        new Handler(Looper.getMainLooper()).post(new RunnableC0083I(4));
    }

    /* JADX INFO: renamed from: e */
    public static void m610e(C0249X0 c0249x0) {
        Context context;
        C0245W0 c0245w0 = c0249x0.f978l;
        String str = c0249x0.f967a;
        if ((c0245w0 == null || (context = c0245w0.getContext()) == null) && (context = GestureDetectionService.f6738R0) == null) {
            context = TapAccessibilityService.f6868F;
        }
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
            String string = sharedPreferences.getString("flutter.feature_config_floatweb_active_ids", "");
            String str2 = string != null ? string : "";
            ArrayList arrayList = str2.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(str2, new String[]{","}, 6));
            arrayList.remove(str);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("flutter.feature_config_floatweb_active_ids", AbstractC2349l.m4551W(arrayList, ",", null, null, null, 62));
            editorEdit.remove("flutter.feature_config_floatweb_pos_x_" + str);
            editorEdit.remove("flutter.feature_config_floatweb_pos_y_" + str);
            editorEdit.remove("flutter.feature_config_floatweb_collapsed_" + str);
            editorEdit.remove("flutter.feature_config_floatweb_url_" + str);
            editorEdit.remove("flutter.feature_config_floatweb_title_" + str);
            editorEdit.remove("flutter.feature_config_floatweb_width_" + str);
            editorEdit.remove("flutter.feature_config_floatweb_height_" + str);
            editorEdit.remove("flutter.feature_config_floatweb_opacity_" + str);
            editorEdit.remove("flutter.feature_config_floatweb_desktop_" + str);
            editorEdit.remove("flutter.feature_config_floatweb_maximized_" + str);
            editorEdit.apply();
        }
        m611f(c0249x0);
        f1032b.remove(c0249x0);
        m618m();
    }

    /* JADX INFO: renamed from: f */
    public static void m611f(C0249X0 c0249x0) {
        C0245W0 c0245w0;
        WindowManager windowManager = f1031a;
        if (windowManager == null || (c0245w0 = c0249x0.f978l) == null) {
            return;
        }
        try {
            WebView webView = c0249x0.f979m;
            if (webView != null) {
                webView.destroy();
            }
            c0249x0.f979m = null;
            windowManager.removeView(c0245w0);
        } catch (Exception e2) {
            AbstractC0025a.m60v("Error dismissing instance view: ", e2.getMessage(), "FloatWebManager");
        }
        c0249x0.f978l = null;
    }

    /* JADX INFO: renamed from: g */
    public static int m612g(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: h */
    public static int m613h(SharedPreferences sharedPreferences, String str, int i4) {
        try {
            return sharedPreferences.getInt(str, i4);
        } catch (ClassCastException unused) {
            try {
                return (int) sharedPreferences.getLong(str, i4);
            } catch (Exception unused2) {
                return i4;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m614i(Context context, String str, String str2) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("FlutterSharedPreferences", 0);
        Object obj = sharedPreferences.getAll().get("feature_config_".concat(str));
        return (obj == null && (obj = sharedPreferences2.getAll().get("flutter.feature_config_".concat(str))) == null && (obj = sharedPreferences2.getAll().get("feature_config_".concat(str))) == null) ? str2 : obj.toString();
    }

    /* JADX INFO: renamed from: j */
    public static C2239f m615j(Context context) {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null) {
            Object systemService = tapAccessibilityService.getSystemService("window");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            return new C2239f((WindowManager) systemService, 2032);
        }
        WindowManager windowManager = f1031a;
        if (windowManager == null) {
            Object systemService2 = context.getSystemService("window");
            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
            windowManager = (WindowManager) systemService2;
            f1031a = windowManager;
        }
        return new C2239f(windowManager, 2038);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m616k(Context context) {
        return context.getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_config_floatweb_lockscreen", context.getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_config_floatweb_lockscreen", false));
    }

    /* JADX INFO: renamed from: l */
    public static String m617l(String str) {
        if (str == null || AbstractC0437g.m1019r0(str)) {
            return "https://google.com";
        }
        String string = AbstractC0437g.m1008E0(str).toString();
        return (AbstractC0444n.m1036d0(string, "http://", true) || AbstractC0444n.m1036d0(string, "https://", true)) ? string : "http://".concat(string);
    }

    /* JADX INFO: renamed from: m */
    public static void m618m() {
        C0357u0 c0357u0;
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService == null || (c0357u0 = gestureDetectionService.f6747E) == null) {
            return;
        }
        c0357u0.m843c(gestureDetectionService.m4105l(null));
    }

    /* JADX INFO: renamed from: n */
    public static void m619n(Context context) {
        AbstractC3284h.m5898e(context, "context");
        new Handler(Looper.getMainLooper()).post(new RunnableC0185H(context, 10));
    }

    /* JADX INFO: renamed from: o */
    public static void m620o(Context context) {
        if (!context.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
            Log.d("FloatWebManager", "restoreFloatWeb: service is inactive. Suppressing float web restore.");
        } else if (Settings.canDrawOverlays(context)) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0185H(context, 11));
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m621p(Context context, C0249X0 c0249x0) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("FlutterSharedPreferences", 0).edit();
        String str = c0249x0.f967a;
        editorEdit.putLong(AbstractC0025a.m58t("flutter.feature_config_floatweb_pos_x_", str), c0249x0.f971e);
        editorEdit.putLong("flutter.feature_config_floatweb_pos_y_" + str, c0249x0.f972f);
        editorEdit.putBoolean("flutter.feature_config_floatweb_collapsed_" + str, c0249x0.f970d);
        editorEdit.putString("flutter.feature_config_floatweb_url_" + str, c0249x0.f968b);
        editorEdit.putString("flutter.feature_config_floatweb_title_" + str, c0249x0.f969c);
        editorEdit.putLong("flutter.feature_config_floatweb_width_" + str, c0249x0.f973g);
        editorEdit.putLong("flutter.feature_config_floatweb_height_" + str, c0249x0.f974h);
        editorEdit.putFloat("flutter.feature_config_floatweb_opacity_" + str, c0249x0.f975i);
        editorEdit.putBoolean("flutter.feature_config_floatweb_desktop_" + str, c0249x0.f976j);
        editorEdit.putBoolean("flutter.feature_config_floatweb_maximized_" + str, c0249x0.f977k);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: q */
    public static void m622q(Context context, String str) {
        AbstractC3284h.m5898e(context, "context");
        if (!context.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
            Log.d("FloatWebManager", "showFloatWeb: service is inactive. Suppressing float web.");
        } else if (Settings.canDrawOverlays(context)) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0276d0(1, context, str));
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m623r(final Context context, final C0249X0 c0249x0) {
        final WindowManager windowManager;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        final C0245W0 c0245w0 = c0249x0.f978l;
        if (c0245w0 == null || (windowManager = f1031a) == null) {
            return;
        }
        ValueAnimator valueAnimator = c0249x0.f984r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c0249x0.f970d = !c0249x0.f970d;
        int iM612g = m612g(context, 12.0f);
        int iM612g2 = m612g(context, 48.0f);
        int iM612g3 = c0249x0.f973g;
        if (iM612g3 <= 0) {
            iM612g3 = m612g(context, 320.0f);
        }
        int iM612g4 = c0249x0.f974h;
        if (iM612g4 <= 0) {
            iM612g4 = m612g(context, 460.0f);
        }
        final int width = c0245w0.getWidth();
        final int height = c0245w0.getHeight();
        boolean z4 = c0249x0.f970d;
        int i4 = z4 ? (iM612g * 2) + iM612g2 : iM612g3 + (iM612g * 2);
        int i5 = iM612g * 2;
        final int i6 = z4 ? i5 + iM612g2 : i5 + iM612g4;
        ViewGroup.LayoutParams layoutParams = c0245w0.getLayoutParams();
        AbstractC3284h.m5896c(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        final WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        View childAt = c0245w0.getChildCount() > 0 ? c0245w0.getChildAt(0) : null;
        if (childAt != null && (viewPropertyAnimatorAnimate = childAt.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(120L)) != null) {
            final int i7 = i4;
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: D2.V0
                @Override // java.lang.Runnable
                public final void run() {
                    View viewM608c;
                    WindowManager windowManager2 = AbstractC0262a1.f1031a;
                    FrameLayout frameLayout = c0245w0;
                    frameLayout.removeAllViews();
                    C0249X0 c0249x1 = c0249x0;
                    boolean z5 = c0249x1.f970d;
                    WindowManager.LayoutParams layoutParams3 = layoutParams2;
                    Context context2 = context;
                    if (z5) {
                        layoutParams3.flags |= 8;
                        c0249x1.f981o = null;
                        c0249x1.f982p = null;
                        viewM608c = AbstractC0262a1.m606a(context2);
                    } else {
                        layoutParams3.flags &= -9;
                        viewM608c = AbstractC0262a1.m608c(context2, c0249x1);
                    }
                    View view = viewM608c;
                    if (AbstractC0262a1.m616k(context2)) {
                        layoutParams3.flags |= 524288;
                    }
                    view.setAlpha(0.0f);
                    frameLayout.addView(view);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(220L);
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.6f));
                    valueAnimatorOfFloat.addUpdateListener(new C0190I0(layoutParams3, width, i7, height, i6, windowManager, frameLayout, 1));
                    valueAnimatorOfFloat.addListener(new C0315l(context2, c0249x1, view, 2));
                    valueAnimatorOfFloat.start();
                    c0249x1.f984r = valueAnimatorOfFloat;
                }
            });
            if (viewPropertyAnimatorWithEndAction != null) {
                viewPropertyAnimatorWithEndAction.start();
            }
        }
        m618m();
    }
}
