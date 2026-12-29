package p018D2;

import android.animation.ValueAnimator;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p013C2.ClipboardManagerOnPrimaryClipChangedListenerC0117i0;
import p013C2.RunnableC0095V;
import p013C2.RunnableC0136w;
import p013C2.ViewOnClickListenerC0120k;
import p146h2.C2148g;
import p152i3.C2239f;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3293q;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0291g0 {

    /* JADX INFO: renamed from: p */
    public static final Object f1161p = new Object();

    /* JADX INFO: renamed from: q */
    public static final ExecutorService f1162q = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: r */
    public static String f1163r;

    /* JADX INFO: renamed from: s */
    public static long f1164s;

    /* JADX INFO: renamed from: t */
    public static String f1165t;

    /* JADX INFO: renamed from: u */
    public static long f1166u;

    /* JADX INFO: renamed from: v */
    public static String f1167v;

    /* JADX INFO: renamed from: w */
    public static boolean f1168w;

    /* JADX INFO: renamed from: x */
    public static volatile long f1169x;

    /* JADX INFO: renamed from: a */
    public final GestureDetectionService f1170a;

    /* JADX INFO: renamed from: b */
    public final ClipboardManager f1171b;

    /* JADX INFO: renamed from: c */
    public final WindowManager f1172c;

    /* JADX INFO: renamed from: d */
    public final SharedPreferences f1173d;

    /* JADX INFO: renamed from: e */
    public final Handler f1174e;

    /* JADX INFO: renamed from: f */
    public boolean f1175f;

    /* JADX INFO: renamed from: g */
    public boolean f1176g;

    /* JADX INFO: renamed from: h */
    public FrameLayout f1177h;

    /* JADX INFO: renamed from: i */
    public FrameLayout f1178i;

    /* JADX INFO: renamed from: j */
    public FrameLayout f1179j;

    /* JADX INFO: renamed from: k */
    public View f1180k;

    /* JADX INFO: renamed from: l */
    public LinearLayout f1181l;

    /* JADX INFO: renamed from: m */
    public LinearLayout f1182m;

    /* JADX INFO: renamed from: n */
    public final ClipboardManagerOnPrimaryClipChangedListenerC0117i0 f1183n;

    /* JADX INFO: renamed from: o */
    public final RunnableC0136w f1184o;

    public C0291g0(GestureDetectionService gestureDetectionService) {
        this.f1170a = gestureDetectionService;
        Object systemService = gestureDetectionService.getSystemService("clipboard");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f1171b = (ClipboardManager) systemService;
        Object systemService2 = gestureDetectionService.getSystemService("window");
        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        this.f1172c = (WindowManager) systemService2;
        this.f1173d = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        this.f1174e = new Handler(Looper.getMainLooper());
        this.f1183n = new ClipboardManagerOnPrimaryClipChangedListenerC0117i0(1, this);
        this.f1184o = new RunnableC0136w(2, this);
    }

    /* JADX INFO: renamed from: a */
    public final int m663a(int i4) {
        return (int) (i4 * this.f1170a.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: b */
    public final void m664b(boolean z4) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        FrameLayout frameLayout = this.f1178i;
        FrameLayout frameLayout2 = this.f1179j;
        if (z4) {
            this.f1178i = null;
            this.f1179j = null;
            this.f1180k = null;
            this.f1181l = null;
            this.f1182m = null;
            Iterator it = AbstractC2349l.m4544P(AbstractC2348k.m4539u0(new View[]{frameLayout, frameLayout2})).iterator();
            while (it.hasNext()) {
                m668f((View) it.next());
            }
            return;
        }
        if (frameLayout == null) {
            return;
        }
        this.f1178i = null;
        View view = this.f1180k;
        LinearLayout linearLayout = this.f1181l;
        this.f1180k = null;
        this.f1181l = null;
        this.f1182m = null;
        this.f1179j = frameLayout;
        if (view != null) {
            view.setClickable(false);
        }
        if (linearLayout != null) {
            linearLayout.setClickable(false);
        }
        if (view != null && (viewPropertyAnimatorAnimate3 = view.animate()) != null) {
            viewPropertyAnimatorAnimate3.cancel();
        }
        if (linearLayout != null && (viewPropertyAnimatorAnimate2 = linearLayout.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
            viewPropertyAnimatorAnimate.alpha(0.0f);
            viewPropertyAnimatorAnimate.setDuration(180L);
            viewPropertyAnimatorAnimate.setInterpolator(new AccelerateInterpolator());
            viewPropertyAnimatorAnimate.start();
        }
        if (linearLayout == null) {
            m668f(frameLayout);
            return;
        }
        float height = linearLayout.getHeight();
        float fM663a = m663a(320);
        if (height < fM663a) {
            height = fM663a;
        }
        linearLayout.animate().translationY((height / 2.0f) + (((Number) m670h().f7684j).floatValue() / 2.0f) + m663a(16)).setDuration(220L).setInterpolator(new AccelerateInterpolator()).withEndAction(new RunnableC0095V(this, 4, frameLayout)).start();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m665c() {
        Object obj = this.f1170a.getSharedPreferences("FlutterSharedPreferences", 0).getAll().get("flutter.feature_config_clipboard_auto_paste");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        return bool != null ? bool.booleanValue() : this.f1173d.getBoolean("feature_config_clipboard_auto_paste", false);
    }

    /* JADX INFO: renamed from: d */
    public final void m666d(List list) {
        int i4;
        int i5;
        int i6;
        String str;
        int i7;
        int i8;
        Typeface typefaceCreateFromAsset;
        LinearLayout linearLayout = this.f1182m;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        boolean zIsEmpty = list.isEmpty();
        GestureDetectionService gestureDetectionService = this.f1170a;
        int i9 = 8;
        int i10 = 255;
        if (zIsEmpty) {
            TextView textView = new TextView(gestureDetectionService);
            textView.setText(textView.getContext().getString(R.string.clipboard_empty));
            textView.setGravity(17);
            textView.setTextColor(Color.argb(170, 255, 255, 255));
            textView.setPadding(m663a(8), m663a(30), m663a(8), m663a(30));
            linearLayout.addView(textView);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final C0286f0 c0286f0 = (C0286f0) it.next();
            LinearLayout linearLayout2 = new LinearLayout(gestureDetectionService);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            boolean z4 = c0286f0.f1151d;
            if (z4) {
                i4 = 52;
                i5 = 64;
                i6 = 48;
            } else {
                i4 = 68;
                i5 = 73;
                i6 = 67;
            }
            linearLayout2.setBackground(m669g(Color.rgb(i6, i4, i5), 4.0f, z4 ? Integer.valueOf(Color.argb(80, 173, 198, i10)) : null));
            linearLayout2.setClickable(true);
            LinearLayout linearLayout3 = new LinearLayout(gestureDetectionService);
            linearLayout3.setOrientation(1);
            linearLayout3.setPadding(m663a(12), m663a(10), m663a(i9), m663a(10));
            linearLayout3.setClickable(true);
            linearLayout3.setOnClickListener(new ViewOnClickListenerC0252Y(this, linearLayout3, c0286f0, 0));
            TextView textView2 = new TextView(gestureDetectionService);
            textView2.setText(c0286f0.f1149b);
            textView2.setMaxLines(4);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setTextSize(13.0f);
            textView2.setTextColor(-1);
            linearLayout3.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
            long j4 = c0286f0.f1150c;
            if (j4 <= 0) {
                str = "";
            } else {
                try {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(j4);
                    Calendar calendar2 = Calendar.getInstance();
                    String str2 = DateFormat.is24HourFormat(gestureDetectionService) ? "HH:mm" : "h:mm a";
                    str = new SimpleDateFormat(calendar2.get(1) == calendar.get(1) ? "MMM d, ".concat(str2) : "MMM d, yyyy, ".concat(str2), Locale.getDefault()).format(calendar.getTime());
                    AbstractC3284h.m5895b(str);
                } catch (Exception unused) {
                    str = "";
                }
            }
            if (str.length() > 0) {
                TextView textView3 = new TextView(gestureDetectionService);
                textView3.setText(str);
                textView3.setTextSize(10.5f);
                textView3.setTextColor(z4 ? Color.rgb(173, 198, 255) : Color.argb(140, 255, 255, 255));
                i7 = 0;
                textView3.setPadding(0, m663a(4), 0, 0);
                i8 = -2;
                linearLayout3.addView(textView3, new LinearLayout.LayoutParams(-1, -2));
            } else {
                i7 = 0;
                i8 = -2;
            }
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(i7, i8, 1.0f));
            LinearLayout linearLayout4 = new LinearLayout(gestureDetectionService);
            linearLayout4.setOrientation(i7);
            linearLayout4.setGravity(16);
            linearLayout4.setPadding(i7, i7, m663a(6), i7);
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(gestureDetectionService.getAssets(), "flutter_assets/fonts/MaterialIcons-Regular.otf");
            } catch (Exception unused2) {
                typefaceCreateFromAsset = null;
            }
            final TextView textView4 = new TextView(gestureDetectionService);
            char[] chars = Character.toChars(z4 ? 983241 : 62167);
            AbstractC3284h.m5897d(chars, "toChars(...)");
            textView4.setText(new String(chars));
            textView4.setTypeface(typefaceCreateFromAsset);
            textView4.setTextSize(18.0f);
            textView4.setPadding(m663a(6), m663a(8), m663a(6), m663a(8));
            textView4.setTextColor(z4 ? Color.rgb(173, 198, 255) : Color.argb(120, 255, 255, 255));
            textView4.setContentDescription(textView4.getContext().getString(z4 ? R.string.clipboard_unpin : R.string.clipboard_pin));
            textView4.setClickable(true);
            final int i11 = 0;
            textView4.setOnClickListener(new View.OnClickListener() { // from class: D2.Z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i12 = i11;
                    C0291g0 c0291g0 = this;
                    C0286f0 c0286f1 = c0286f0;
                    TextView textView5 = textView4;
                    switch (i12) {
                        case 0:
                            Object obj = C0291g0.f1161p;
                            Context context = textView5.getContext();
                            AbstractC3284h.m5897d(context, "getContext(...)");
                            C2148g.m4344K(context, c0286f1.f1148a);
                            Context context2 = textView5.getContext();
                            AbstractC3284h.m5897d(context2, "getContext(...)");
                            c0291g0.m666d(C2148g.m4338E(context2));
                            break;
                        default:
                            Object obj2 = C0291g0.f1161p;
                            Context context3 = textView5.getContext();
                            AbstractC3284h.m5897d(context3, "getContext(...)");
                            C2148g.m4360p(context3, c0286f1.f1148a);
                            Context context4 = textView5.getContext();
                            AbstractC3284h.m5897d(context4, "getContext(...)");
                            c0291g0.m666d(C2148g.m4338E(context4));
                            break;
                    }
                }
            });
            linearLayout4.addView(textView4);
            final TextView textView5 = new TextView(gestureDetectionService);
            char[] chars2 = Character.toChars(63126);
            AbstractC3284h.m5897d(chars2, "toChars(...)");
            textView5.setText(new String(chars2));
            textView5.setTypeface(typefaceCreateFromAsset);
            textView5.setTextSize(18.0f);
            textView5.setPadding(m663a(6), m663a(8), m663a(6), m663a(8));
            textView5.setTextColor(Color.rgb(255, 82, 82));
            textView5.setContentDescription(textView5.getContext().getString(R.string.clipboard_delete));
            textView5.setClickable(true);
            final int i12 = 1;
            textView5.setOnClickListener(new View.OnClickListener() { // from class: D2.Z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i13 = i12;
                    C0291g0 c0291g0 = this;
                    C0286f0 c0286f1 = c0286f0;
                    TextView textView6 = textView5;
                    switch (i13) {
                        case 0:
                            Object obj = C0291g0.f1161p;
                            Context context = textView6.getContext();
                            AbstractC3284h.m5897d(context, "getContext(...)");
                            C2148g.m4344K(context, c0286f1.f1148a);
                            Context context2 = textView6.getContext();
                            AbstractC3284h.m5897d(context2, "getContext(...)");
                            c0291g0.m666d(C2148g.m4338E(context2));
                            break;
                        default:
                            Object obj2 = C0291g0.f1161p;
                            Context context3 = textView6.getContext();
                            AbstractC3284h.m5897d(context3, "getContext(...)");
                            C2148g.m4360p(context3, c0286f1.f1148a);
                            Context context4 = textView6.getContext();
                            AbstractC3284h.m5897d(context4, "getContext(...)");
                            c0291g0.m666d(C2148g.m4338E(context4));
                            break;
                    }
                }
            });
            linearLayout4.addView(textView5);
            linearLayout2.addView(linearLayout4);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = m663a(8);
            linearLayout2.setLayoutParams(layoutParams);
            linearLayout.addView(linearLayout2);
            i10 = 255;
            i9 = 8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0109  */
    /* JADX WARN: Code duplicated, block: B:27:0x0115  */
    /* JADX WARN: Code duplicated, block: B:28:0x011e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0145  */
    /* JADX WARN: Code duplicated, block: B:35:0x0151  */
    /* JADX WARN: Code duplicated, block: B:36:0x015a  */
    /* JADX INFO: renamed from: e */
    public final void m667e() {
        int identifier;
        int iM663a;
        int identifier2;
        int iM663a2;
        SharedPreferences sharedPreferences = this.f1173d;
        if (sharedPreferences.getBoolean("feature_clipboard", false)) {
            GestureDetectionService gestureDetectionService = this.f1170a;
            if (!C2148g.m4336C(gestureDetectionService)) {
                this.f1176g = true;
                if (!this.f1175f) {
                    this.f1171b.addPrimaryClipChangedListener(this.f1183n);
                    this.f1175f = true;
                }
                Handler handler = this.f1174e;
                RunnableC0136w runnableC0136w = this.f1184o;
                handler.removeCallbacks(runnableC0136w);
                handler.post(runnableC0136w);
                boolean z4 = sharedPreferences.getBoolean("feature_config_clipboard_floating_button", true);
                WindowManager windowManager = this.f1172c;
                if (!z4) {
                    View view = this.f1177h;
                    if (view != null) {
                        try {
                            windowManager.removeView(view);
                        } catch (Exception unused) {
                        }
                    }
                    this.f1177h = null;
                    return;
                }
                if (this.f1177h == null && Settings.canDrawOverlays(gestureDetectionService) && !C2148g.m4336C(gestureDetectionService)) {
                    int iM663a3 = m663a(55);
                    FrameLayout frameLayout = new FrameLayout(gestureDetectionService);
                    frameLayout.setBackground(m669g(Color.rgb(28, 30, 36), 24.0f, null));
                    frameLayout.setElevation(m663a(10));
                    frameLayout.setOnClickListener(new ViewOnClickListenerC0261a0(this, 0));
                    TextView textView = new TextView(gestureDetectionService);
                    char[] chars = Character.toChars(63087);
                    AbstractC3284h.m5897d(chars, "toChars(...)");
                    textView.setText(new String(chars));
                    textView.setTypeface(Typeface.createFromAsset(textView.getContext().getAssets(), "flutter_assets/fonts/MaterialIcons-Regular.otf"));
                    textView.setTextSize(24.0f);
                    textView.setGravity(17);
                    textView.setTextColor(Color.rgb(173, 198, 255));
                    frameLayout.addView(textView, new FrameLayout.LayoutParams(-1, -1));
                    C2239f c2239fM670h = m670h();
                    boolean z5 = sharedPreferences.getBoolean("clipboard_button_left", false);
                    float fM6058o = AbstractC3457a.m6058o(sharedPreferences.getFloat("clipboard_button_y", 0.5f), 0.0f, 1.0f);
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 30) {
                        Insets insetsIgnoringVisibility = windowManager.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars());
                        AbstractC3284h.m5897d(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
                        if (insetsIgnoringVisibility.top > 0) {
                            iM663a = insetsIgnoringVisibility.top;
                        } else {
                            identifier = gestureDetectionService.getResources().getIdentifier("status_bar_height", "dimen", "android");
                            if (identifier > 0) {
                                iM663a = gestureDetectionService.getResources().getDimensionPixelSize(identifier);
                            } else {
                                iM663a = m663a(24);
                            }
                        }
                    } else {
                        identifier = gestureDetectionService.getResources().getIdentifier("status_bar_height", "dimen", "android");
                        if (identifier > 0) {
                            iM663a = gestureDetectionService.getResources().getDimensionPixelSize(identifier);
                        } else {
                            iM663a = m663a(24);
                        }
                    }
                    int i5 = iM663a;
                    if (i4 >= 30) {
                        Insets insetsIgnoringVisibility2 = windowManager.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars());
                        AbstractC3284h.m5897d(insetsIgnoringVisibility2, "getInsetsIgnoringVisibility(...)");
                        if (insetsIgnoringVisibility2.bottom > 0) {
                            iM663a2 = insetsIgnoringVisibility2.bottom;
                        } else {
                            identifier2 = gestureDetectionService.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                            if (identifier2 > 0) {
                                iM663a2 = gestureDetectionService.getResources().getDimensionPixelSize(identifier2);
                            } else {
                                iM663a2 = m663a(48);
                            }
                        }
                    } else {
                        identifier2 = gestureDetectionService.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                        if (identifier2 > 0) {
                            iM663a2 = gestureDetectionService.getResources().getDimensionPixelSize(identifier2);
                        } else {
                            iM663a2 = m663a(48);
                        }
                    }
                    int iIntValue = ((Number) c2239fM670h.f7683i).intValue() - iM663a3;
                    int i6 = iIntValue < 0 ? 0 : iIntValue;
                    int iIntValue2 = (((Number) c2239fM670h.f7684j).intValue() - iM663a2) - iM663a3;
                    if (iIntValue2 < i5) {
                        iIntValue2 = i5;
                    }
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(iM663a3, iM663a3, 2038, 264, -3);
                    layoutParams.gravity = 8388659;
                    layoutParams.x = z5 ? 0 : i6;
                    layoutParams.y = (int) ((fM6058o * (iIntValue2 - i5)) + i5);
                    if (i4 >= 28) {
                        layoutParams.layoutInDisplayCutoutMode = 1;
                    }
                    frameLayout.setOnTouchListener(new ViewOnTouchListenerC0266b0(new C3292p(), new C3292p(), new C3293q(), layoutParams, new C3293q(), new C3291o(), this, i6, i5, iIntValue2, frameLayout, 0));
                    try {
                        windowManager.addView(frameLayout, layoutParams);
                        this.f1177h = frameLayout;
                        frameLayout.setScaleX(0.0f);
                        frameLayout.setScaleY(0.0f);
                        frameLayout.setAlpha(0.0f);
                        frameLayout.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(220L).setInterpolator(new OvershootInterpolator(1.2f)).start();
                        return;
                    } catch (Exception unused2) {
                        this.f1177h = null;
                        return;
                    }
                }
                return;
            }
        }
        m673k();
    }

    /* JADX INFO: renamed from: f */
    public final void m668f(View view) {
        view.animate().cancel();
        FrameLayout frameLayout = view instanceof FrameLayout ? (FrameLayout) view : null;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                frameLayout.getChildAt(i4).animate().cancel();
            }
        }
        try {
            this.f1172c.removeView(view);
        } catch (Exception unused) {
        }
        if (this.f1179j == view) {
            this.f1179j = null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final GradientDrawable m669g(int i4, float f, Integer num) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i4);
        gradientDrawable.setCornerRadius(m663a((int) f));
        if (num != null) {
            gradientDrawable.setStroke(m663a(1), num.intValue());
        }
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: h */
    public final C2239f m670h() {
        Rect rect;
        int i4 = Build.VERSION.SDK_INT;
        WindowManager windowManager = this.f1172c;
        if (i4 >= 30) {
            rect = windowManager.getCurrentWindowMetrics().getBounds();
        } else {
            rect = new Rect();
            windowManager.getDefaultDisplay().getRectSize(rect);
        }
        AbstractC3284h.m5895b(rect);
        return new C2239f(Integer.valueOf(rect.width()), Integer.valueOf(rect.height()));
    }

    /* JADX INFO: renamed from: i */
    public final void m671i() {
        GestureDetectionService gestureDetectionService = this.f1170a;
        boolean zM4336C = C2148g.m4336C(gestureDetectionService);
        WindowManager windowManager = this.f1172c;
        if (zM4336C) {
            m664b(true);
            View view = this.f1177h;
            if (view != null) {
                try {
                    windowManager.removeView(view);
                } catch (Exception unused) {
                }
            }
            this.f1177h = null;
            return;
        }
        if (this.f1173d.getBoolean("feature_clipboard", false) && Settings.canDrawOverlays(gestureDetectionService)) {
            m664b(true);
            FrameLayout frameLayout = new FrameLayout(gestureDetectionService);
            frameLayout.setBackgroundColor(0);
            frameLayout.setClickable(false);
            View view2 = new View(gestureDetectionService);
            view2.setBackgroundColor(0);
            view2.setClickable(true);
            view2.setOnClickListener(new ViewOnClickListenerC0261a0(this, 1));
            frameLayout.addView(view2, new FrameLayout.LayoutParams(-1, -1));
            LinearLayout linearLayout = new LinearLayout(gestureDetectionService);
            linearLayout.setOrientation(1);
            linearLayout.setPadding(m663a(12), m663a(12), m663a(12), m663a(10));
            linearLayout.setBackground(m669g(Color.rgb(31, 32, 36), 4.0f, Integer.valueOf(Color.argb(38, 255, 255, 255))));
            linearLayout.setElevation(m663a(16));
            linearLayout.setClickable(true);
            LinearLayout linearLayout2 = new LinearLayout(gestureDetectionService);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            TextView textView = new TextView(gestureDetectionService);
            textView.setText(textView.getContext().getString(R.string.clipboard_title));
            textView.setTextColor(Color.rgb(203, 204, 209));
            textView.setTextSize(14.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, m663a(36), 1.0f);
            layoutParams.gravity = 16;
            linearLayout2.addView(textView, layoutParams);
            TextView textView2 = new TextView(gestureDetectionService);
            textView2.setText(textView2.getContext().getString(R.string.clipboard_clear_unpinned));
            textView2.setTextColor(Color.rgb(173, 198, 255));
            textView2.setTextSize(12.0f);
            textView2.setPadding(m663a(8), m663a(6), m663a(8), m663a(6));
            textView2.setClickable(true);
            textView2.setOnClickListener(new ViewOnClickListenerC0120k(textView2, 1, this));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.rightMargin = m663a(4);
            linearLayout2.addView(textView2, layoutParams2);
            ImageButton imageButton = new ImageButton(gestureDetectionService);
            imageButton.setImageResource(android.R.drawable.ic_menu_close_clear_cancel);
            imageButton.setColorFilter(Color.rgb(190, 191, 196));
            imageButton.setBackgroundColor(0);
            imageButton.setPadding(m663a(8), m663a(8), m663a(8), m663a(8));
            imageButton.setContentDescription(imageButton.getContext().getString(android.R.string.cancel));
            imageButton.setOnClickListener(new ViewOnClickListenerC0261a0(this, 2));
            linearLayout2.addView(imageButton, new LinearLayout.LayoutParams(m663a(36), m663a(36)));
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, m663a(36)));
            boolean zM665c = m665c();
            TextView textView3 = new TextView(gestureDetectionService);
            textView3.setText(textView3.getContext().getString(zM665c ? R.string.clipboard_tap_to_paste : R.string.clipboard_tap_to_copy));
            textView3.setTextColor(Color.rgb(173, 198, 255));
            textView3.setTextSize(11.0f);
            textView3.setPadding(0, 0, 0, m663a(10));
            linearLayout.addView(textView3);
            List listM4338E = C2148g.m4338E(gestureDetectionService);
            LinearLayout linearLayout3 = new LinearLayout(gestureDetectionService);
            linearLayout3.setOrientation(1);
            this.f1182m = linearLayout3;
            m666d(listM4338E);
            ScrollView scrollView = new ScrollView(gestureDetectionService);
            scrollView.addView(linearLayout3);
            linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
            TextView textView4 = new TextView(gestureDetectionService);
            textView4.setText(textView4.getContext().getString(R.string.clipboard_retention_short));
            textView4.setTextColor(Color.rgb(181, 183, 190));
            textView4.setTextSize(11.0f);
            textView4.setPadding(0, m663a(8), 0, 0);
            linearLayout.addView(textView4);
            C2239f c2239fM670h = m670h();
            int iM6059p = AbstractC3457a.m6059p((int) (((Number) c2239fM670h.f7684j).floatValue() * 0.62f), m663a(320), m663a(560));
            int iIntValue = ((Number) c2239fM670h.f7683i).intValue() - m663a(32);
            int iM663a = m663a(480);
            if (iIntValue > iM663a) {
                iIntValue = iM663a;
            }
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iIntValue, iM6059p, 17);
            layoutParams3.setMargins(m663a(16), 0, m663a(16), 0);
            frameLayout.addView(linearLayout, layoutParams3);
            try {
                windowManager.addView(frameLayout, new WindowManager.LayoutParams(-1, -1, 2038, 264, -3));
                this.f1178i = frameLayout;
                this.f1180k = view2;
                this.f1181l = linearLayout;
                view2.setAlpha(0.0f);
                linearLayout.setTranslationY(m663a(12));
                view2.animate().alpha(1.0f).setDuration(180L).setInterpolator(new DecelerateInterpolator()).start();
                linearLayout.animate().translationY(0.0f).setDuration(220L).setInterpolator(new DecelerateInterpolator()).start();
                f1162q.execute(new RunnableC0095V(this, 5, frameLayout));
            } catch (Exception unused2) {
                this.f1178i = null;
                this.f1180k = null;
                this.f1181l = null;
                this.f1182m = null;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m672j(FrameLayout frameLayout, WindowManager.LayoutParams layoutParams, int i4, int i5, int i6) {
        if ((layoutParams.width / 2) + layoutParams.x < ((Number) m670h().f7683i).intValue() / 2) {
            i4 = 0;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(layoutParams.x, i4);
        valueAnimatorOfInt.setDuration(180L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new C0280e(layoutParams, this, frameLayout, 1));
        valueAnimatorOfInt.start();
        this.f1173d.edit().putBoolean("clipboard_button_left", i4 == 0).putFloat("clipboard_button_y", AbstractC3457a.m6058o(i6 > i5 ? (layoutParams.y - i5) / (i6 - i5) : 0.0f, 0.0f, 1.0f)).apply();
    }

    /* JADX INFO: renamed from: k */
    public final void m673k() {
        this.f1176g = false;
        m664b(true);
        FrameLayout frameLayout = this.f1177h;
        if (frameLayout != null) {
            try {
                this.f1172c.removeView(frameLayout);
            } catch (Exception unused) {
            }
        }
        this.f1177h = null;
        if (this.f1175f) {
            try {
                this.f1171b.removePrimaryClipChangedListener(this.f1183n);
            } catch (Exception unused2) {
            }
            this.f1175f = false;
        }
        this.f1174e.removeCallbacks(this.f1184o);
    }
}
