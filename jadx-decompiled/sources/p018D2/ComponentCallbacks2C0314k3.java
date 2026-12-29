package p018D2;

import android.animation.ValueAnimator;
import android.content.ComponentCallbacks2;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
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
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p005B.AbstractC0025a;
import p013C2.C0112g;
import p013C2.RunnableC0095V;
import p013C2.ViewOnClickListenerC0120k;
import p024E3.AbstractC0437g;
import p152i3.C2239f;
import p152i3.C2246m;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3293q;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.k3 */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C0314k3 implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: U */
    public static volatile ComponentCallbacks2C0314k3 f1355U;

    /* JADX INFO: renamed from: A */
    public float f1356A;

    /* JADX INFO: renamed from: B */
    public float f1357B;

    /* JADX INFO: renamed from: C */
    public float f1358C;

    /* JADX INFO: renamed from: D */
    public float f1359D;

    /* JADX INFO: renamed from: E */
    public float f1360E;

    /* JADX INFO: renamed from: F */
    public long f1361F;

    /* JADX INFO: renamed from: G */
    public long f1362G;

    /* JADX INFO: renamed from: H */
    public boolean f1363H;

    /* JADX INFO: renamed from: I */
    public boolean f1364I;

    /* JADX INFO: renamed from: J */
    public float f1365J;

    /* JADX INFO: renamed from: K */
    public float f1366K;

    /* JADX INFO: renamed from: L */
    public RunnableC0294g3 f1367L;

    /* JADX INFO: renamed from: M */
    public long f1368M;

    /* JADX INFO: renamed from: N */
    public final Handler f1369N;

    /* JADX INFO: renamed from: O */
    public final Vibrator f1370O;

    /* JADX INFO: renamed from: P */
    public boolean f1371P;

    /* JADX INFO: renamed from: Q */
    public FrameLayout f1372Q;

    /* JADX INFO: renamed from: R */
    public boolean f1373R;

    /* JADX INFO: renamed from: S */
    public boolean f1374S;

    /* JADX INFO: renamed from: T */
    public RunnableC0294g3 f1375T;

    /* JADX INFO: renamed from: i */
    public final GestureDetectionService f1376i;

    /* JADX INFO: renamed from: j */
    public final C0112g f1377j;

    /* JADX INFO: renamed from: k */
    public final WindowManager f1378k;

    /* JADX INFO: renamed from: l */
    public FrameLayout f1379l;

    /* JADX INFO: renamed from: m */
    public FrameLayout f1380m;

    /* JADX INFO: renamed from: n */
    public FrameLayout f1381n;

    /* JADX INFO: renamed from: o */
    public String f1382o;

    /* JADX INFO: renamed from: p */
    public float f1383p;

    /* JADX INFO: renamed from: q */
    public float f1384q;

    /* JADX INFO: renamed from: r */
    public float f1385r;

    /* JADX INFO: renamed from: s */
    public float f1386s;

    /* JADX INFO: renamed from: t */
    public boolean f1387t;

    /* JADX INFO: renamed from: u */
    public boolean f1388u;

    /* JADX INFO: renamed from: v */
    public boolean f1389v;

    /* JADX INFO: renamed from: w */
    public boolean f1390w;

    /* JADX INFO: renamed from: x */
    public boolean f1391x;

    /* JADX INFO: renamed from: y */
    public int f1392y;

    /* JADX INFO: renamed from: z */
    public int f1393z;

    public ComponentCallbacks2C0314k3(GestureDetectionService gestureDetectionService, C0112g c0112g) {
        AbstractC3284h.m5898e(c0112g, "actionExecutor");
        this.f1376i = gestureDetectionService;
        this.f1377j = c0112g;
        this.f1382o = "right";
        this.f1383p = 180.0f;
        this.f1384q = 200.0f;
        this.f1385r = 50.0f;
        this.f1386s = 1.5f;
        this.f1388u = true;
        this.f1389v = true;
        this.f1390w = true;
        this.f1392y = 1080;
        this.f1393z = 2400;
        this.f1356A = 360.0f;
        this.f1357B = 540.0f;
        this.f1358C = 1200.0f;
        this.f1369N = new Handler(Looper.getMainLooper());
        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = f1355U;
        if (componentCallbacks2C0314k3 != null && !componentCallbacks2C0314k3.equals(this)) {
            try {
                componentCallbacks2C0314k3.m679b(true);
                try {
                    componentCallbacks2C0314k3.f1376i.unregisterComponentCallbacks(componentCallbacks2C0314k3);
                } catch (Exception unused) {
                }
                if (AbstractC3284h.m5894a(f1355U, componentCallbacks2C0314k3)) {
                    f1355U = null;
                }
            } catch (Exception e2) {
                AbstractC0025a.m54p("Error disposing previous TouchPadManager instance: ", e2.getMessage(), "TouchPadManager", e2);
            }
        }
        f1355U = this;
        Object systemService = this.f1376i.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f1378k = (WindowManager) systemService;
        Object systemService2 = this.f1376i.getSystemService("vibrator");
        this.f1370O = systemService2 instanceof Vibrator ? (Vibrator) systemService2 : null;
        this.f1376i.registerComponentCallbacks(this);
        m690n();
        m680c();
    }

    /* JADX INFO: renamed from: h */
    public static final ImageView m677h(ComponentCallbacks2C0314k3 componentCallbacks2C0314k3, float f, float f4, int i4, InterfaceC3202a interfaceC3202a) {
        int iM678a = componentCallbacks2C0314k3.m678a(f);
        int iM678a2 = componentCallbacks2C0314k3.m678a(f4);
        ImageView imageView = new ImageView(componentCallbacks2C0314k3.f1376i);
        imageView.setImageResource(i4);
        imageView.setColorFilter(Color.parseColor("#ADC6FF"));
        imageView.setPadding(iM678a2, iM678a2, iM678a2, iM678a2);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.parseColor("#33ADC6FF"));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(componentCallbacks2C0314k3.m678a(8.0f));
        gradientDrawable.setColor(-1);
        imageView.setBackground(new RippleDrawable(colorStateListValueOf, null, gradientDrawable));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iM678a, iM678a);
        int iM678a3 = componentCallbacks2C0314k3.m678a(0.5f);
        layoutParams.setMargins(iM678a3, 0, iM678a3, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setOnClickListener(new ViewOnClickListenerC0120k(componentCallbacks2C0314k3, 10, interfaceC3202a));
        return imageView;
    }

    /* JADX INFO: renamed from: a */
    public final int m678a(float f) {
        return (int) TypedValue.applyDimension(1, f, this.f1376i.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: b */
    public final void m679b(boolean z4) {
        C0357u0 c0357u0;
        WindowManager windowManager = this.f1378k;
        if (windowManager == null) {
            return;
        }
        this.f1369N.removeCallbacksAndMessages(null);
        this.f1367L = null;
        FrameLayout frameLayout = this.f1379l;
        if (frameLayout != null) {
            try {
                try {
                    frameLayout.animate().cancel();
                    frameLayout.clearAnimation();
                    windowManager.removeViewImmediate(frameLayout);
                } catch (Exception unused) {
                    windowManager.removeView(frameLayout);
                }
            } catch (Exception unused2) {
            }
            this.f1379l = null;
        }
        FrameLayout frameLayout2 = this.f1380m;
        if (frameLayout2 != null) {
            try {
                try {
                    frameLayout2.animate().cancel();
                    frameLayout2.clearAnimation();
                    windowManager.removeViewImmediate(frameLayout2);
                } catch (Exception unused3) {
                }
            } catch (Exception unused4) {
                windowManager.removeView(frameLayout2);
            }
            this.f1380m = null;
            this.f1381n = null;
        }
        FrameLayout frameLayout3 = this.f1372Q;
        if (frameLayout3 != null) {
            try {
                try {
                    frameLayout3.animate().cancel();
                    frameLayout3.clearAnimation();
                    windowManager.removeViewImmediate(frameLayout3);
                } catch (Exception unused5) {
                    windowManager.removeView(frameLayout3);
                }
            } catch (Exception unused6) {
            }
            this.f1372Q = null;
        }
        if (z4) {
            this.f1371P = false;
            this.f1373R = false;
        }
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService == null || (c0357u0 = gestureDetectionService.f6747E) == null) {
            return;
        }
        c0357u0.m843c(gestureDetectionService.m4105l(null));
    }

    /* JADX WARN: Failed to calculate best type for var: r0v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v0 ??, new type: com.lightsourcelabs.droidlab.GestureDetectionService
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v0 ??, new type: com.lightsourcelabs.droidlab.GestureDetectionService
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: android.content.SharedPreferences
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v16 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v17 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v29 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v10 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v12 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v7 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v8 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v9 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v0 ??, new type: android.content.Context
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderAllow(TypeUpdate.java:66)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryWiderObjects(FixTypesVisitor.java:795)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:249)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    /* JADX INFO: renamed from: c */
    public final void m680c() {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p018D2.ComponentCallbacks2C0314k3.m680c():void");
    }

    /* JADX INFO: renamed from: d */
    public final void m681d() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        FrameLayout frameLayout = this.f1380m;
        if (frameLayout != null && (viewPropertyAnimatorAnimate = frameLayout.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(120L)) != null) {
            duration.start();
        }
        FrameLayout frameLayout2 = this.f1379l;
        if (frameLayout2 != null) {
            frameLayout2.animate().scaleX(0.1f).scaleY(0.1f).alpha(0.0f).setDuration(180L).setInterpolator(new AccelerateInterpolator()).withEndAction(new RunnableC0095V(this, 19, frameLayout2)).start();
        } else if (!this.f1376i.getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_config_touchpad_floating_button", false)) {
            m679b(true);
        } else {
            this.f1371P = true;
            m683f();
        }
    }

    /* JADX INFO: renamed from: e */
    public final C2239f m682e() {
        Rect bounds;
        WindowManager windowManager = this.f1378k;
        if (windowManager == null) {
            return new C2239f(Integer.valueOf(this.f1392y), Integer.valueOf(this.f1393z));
        }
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

    /* JADX INFO: renamed from: f */
    public final void m683f() {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        WindowManager windowManager = this.f1378k;
        if (windowManager == null) {
            return;
        }
        GestureDetectionService gestureDetectionService = this.f1376i;
        SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        boolean z4 = sharedPreferences.getBoolean("service_active", false);
        boolean z5 = sharedPreferences.getBoolean("feature_config_touchpad_floating_button", false);
        if (!z4 || !Settings.canDrawOverlays(gestureDetectionService)) {
            m679b(true);
            return;
        }
        if (!z5 && !this.f1373R && !this.f1371P) {
            m679b(true);
            return;
        }
        FrameLayout frameLayout = this.f1379l;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.f1380m;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        FrameLayout frameLayout3 = this.f1372Q;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
            frameLayout3.setAlpha(1.0f);
            frameLayout3.setScaleX(1.0f);
            frameLayout3.setScaleY(1.0f);
            frameLayout3.setClickable(true);
            return;
        }
        int iM678a = m678a(55.0f);
        FrameLayout frameLayout4 = new FrameLayout(gestureDetectionService);
        frameLayout4.setElevation(m678a(10.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#1C1E24"));
        gradientDrawable.setCornerRadius(m678a(24.0f));
        frameLayout4.setBackground(gradientDrawable);
        ImageView imageView = new ImageView(gestureDetectionService);
        imageView.setImageResource(R.drawable.ic_touchpad_pill);
        imageView.setColorFilter(Color.parseColor("#ADC6FF"));
        imageView.setPadding(m678a(13.0f), m678a(13.0f), m678a(13.0f), m678a(13.0f));
        frameLayout4.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout4.setOnClickListener(new ViewOnClickListenerC0252Y(frameLayout4, this, windowManager, 8));
        C2239f c2239fM682e = m682e();
        boolean z6 = sharedPreferences.getBoolean("touchpad_floating_button_left", this.f1382o.equals("left"));
        float fM6058o = AbstractC3457a.m6058o(sharedPreferences.getFloat("touchpad_floating_button_y", 0.46f), 0.0f, 1.0f);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30 || (dimensionPixelSize = windowManager.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars()).top) <= 0) {
            int identifier = gestureDetectionService.getResources().getIdentifier("status_bar_height", "dimen", "android");
            dimensionPixelSize = identifier > 0 ? gestureDetectionService.getResources().getDimensionPixelSize(identifier) : m678a(24.0f);
        }
        if (i4 < 30 || (dimensionPixelSize2 = windowManager.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars()).bottom) <= 0) {
            int identifier2 = gestureDetectionService.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
            dimensionPixelSize2 = identifier2 > 0 ? gestureDetectionService.getResources().getDimensionPixelSize(identifier2) : m678a(48.0f);
        }
        int iIntValue = ((Number) c2239fM682e.f7683i).intValue() - iM678a;
        if (iIntValue < 0) {
            iIntValue = 0;
        }
        int iIntValue2 = (((Number) c2239fM682e.f7684j).intValue() - dimensionPixelSize2) - iM678a;
        int i5 = iIntValue2 < dimensionPixelSize ? dimensionPixelSize : iIntValue2;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(iM678a, iM678a, 2038, 524552, -3);
        layoutParams.gravity = 8388659;
        layoutParams.x = z6 ? 0 : iIntValue;
        layoutParams.y = (int) ((fM6058o * (i5 - dimensionPixelSize)) + dimensionPixelSize);
        if (i4 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        frameLayout4.setOnTouchListener(new ViewOnTouchListenerC0349s0(new C3292p(), new C3292p(), new C3293q(), layoutParams, new C3293q(), new C3291o(), this, iIntValue, dimensionPixelSize, i5, windowManager, frameLayout4));
        try {
            View view = this.f1372Q;
            if (view != null) {
                try {
                    try {
                        view.animate().cancel();
                        view.clearAnimation();
                        windowManager.removeViewImmediate(view);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    windowManager.removeView(view);
                }
                this.f1372Q = null;
            }
            windowManager.addView(frameLayout4, layoutParams);
            this.f1372Q = frameLayout4;
            frameLayout4.setScaleX(0.0f);
            frameLayout4.setScaleY(0.0f);
            frameLayout4.setAlpha(0.0f);
            frameLayout4.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(220L).setInterpolator(new OvershootInterpolator(1.2f)).start();
            Log.d("TouchPadManager", "TouchPad minimized floating button displayed and ready for interaction.");
        } catch (Exception e2) {
            AbstractC0025a.m54p("Error displaying TouchPad minimized floating button: ", e2.getMessage(), "TouchPadManager", e2);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m684g(boolean z4) {
        boolean zM1009h0;
        C0357u0 c0357u0;
        FrameLayout frameLayout;
        GestureDetectionService gestureDetectionService = this.f1376i;
        SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        boolean z5 = sharedPreferences.getBoolean("service_active", false);
        boolean z6 = sharedPreferences.getBoolean("feature_config_touchpad_visualize", false);
        boolean z7 = true;
        if (!z5 || (!z6 && !this.f1373R)) {
            Log.d("TouchPadManager", "TouchPad overlays suppressed: Not active or service inactive.");
            boolean z8 = sharedPreferences.getBoolean("feature_config_touchpad_floating_button", false);
            if (z5 && z8) {
                m683f();
                return;
            } else {
                m679b(true);
                return;
            }
        }
        this.f1390w = sharedPreferences.getBoolean("feature_config_touchpad_hide_on_keyboard", true);
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        boolean zM6011F = AbstractC3457a.m6011F();
        this.f1391x = zM6011F;
        if (this.f1390w && zM6011F) {
            Log.d("TouchPadManager", "TouchPad overlays suppressed: Keyboard is open.");
            m686j();
            return;
        }
        if (!Settings.canDrawOverlays(gestureDetectionService)) {
            Log.w("TouchPadManager", "TouchPad overlays suppressed: Overlay permission is not granted.");
            return;
        }
        if (TapAccessibilityService.f6868F != null) {
            zM1009h0 = true;
        } else {
            try {
                String str = gestureDetectionService.getPackageName() + "/" + TapAccessibilityService.class.getName();
                String string = Settings.Secure.getString(gestureDetectionService.getContentResolver(), "enabled_accessibility_services");
                if (string == null) {
                    string = "";
                }
                zM1009h0 = AbstractC0437g.m1009h0(string, str, false);
            } catch (Exception unused) {
                zM1009h0 = false;
            }
        }
        if (!zM1009h0) {
            Log.w("TouchPadManager", "TouchPad overlays suppressed: Accessibility Service permission is not granted.");
            return;
        }
        if (this.f1371P) {
            m683f();
            return;
        }
        WindowManager windowManager = this.f1378k;
        if (!z4 && (frameLayout = this.f1379l) != null) {
            if (frameLayout.isAttachedToWindow()) {
                View view = this.f1372Q;
                if (view != null) {
                    if (windowManager != null) {
                        try {
                            try {
                                windowManager.removeViewImmediate(view);
                            } catch (Exception unused2) {
                            }
                        } catch (Exception unused3) {
                            windowManager.removeView(view);
                        }
                    }
                    this.f1372Q = null;
                }
                FrameLayout frameLayout2 = this.f1379l;
                if (frameLayout2 != null && frameLayout2.getVisibility() == 0) {
                    FrameLayout frameLayout3 = this.f1379l;
                    if ((frameLayout3 != null ? frameLayout3.getAlpha() : 0.0f) >= 0.9f) {
                        z7 = false;
                    }
                }
                if (z7) {
                    FrameLayout frameLayout4 = this.f1379l;
                    if (frameLayout4 != null) {
                        frameLayout4.setVisibility(0);
                        frameLayout4.setScaleX(0.4f);
                        frameLayout4.setScaleY(0.4f);
                        frameLayout4.setAlpha(0.0f);
                        frameLayout4.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(220L).setInterpolator(new DecelerateInterpolator()).start();
                    }
                    FrameLayout frameLayout5 = this.f1380m;
                    if (frameLayout5 != null) {
                        frameLayout5.setVisibility(0);
                        frameLayout5.setAlpha(0.0f);
                        frameLayout5.animate().alpha(1.0f).setDuration(200L).start();
                    }
                }
                m689m();
                return;
            }
        }
        m679b(false);
        m690n();
        if (windowManager == null) {
            return;
        }
        FrameLayout frameLayout6 = new FrameLayout(gestureDetectionService);
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        int iM6059p = AbstractC3457a.m6059p((int) ((this.f1385r / 100.0f) * 240), 20, 240);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.argb(iM6059p, 18, 19, 23));
        gradientDrawable.setStroke(m678a(1.0f), Color.parseColor("#33ADC6FF"));
        gradientDrawable.setCornerRadius(m678a(16.0f));
        FrameLayout frameLayout7 = new FrameLayout(gestureDetectionService);
        frameLayout7.setBackground(gradientDrawable);
        frameLayout7.setElevation(m678a(4.0f));
        TextView textView = new TextView(gestureDetectionService);
        textView.setText("TOUCHPAD");
        textView.setTextColor(Color.parseColor("#ADC6FF"));
        textView.setTextSize(9.0f);
        textView.setAlpha(0.4f);
        textView.setGravity(17);
        frameLayout7.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        if (this.f1389v) {
            View frameLayout8 = new FrameLayout(gestureDetectionService);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(Color.parseColor("#77ADC6FF"));
            gradientDrawable2.setCornerRadius(m678a(6.0f));
            frameLayout8.setBackground(gradientDrawable2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m678a(12.0f), m678a(70.0f));
            layoutParams.gravity = this.f1382o.equals("right") ? 19 : 21;
            layoutParams.setMargins(m678a(6.0f), 0, m678a(6.0f), 0);
            frameLayout7.addView(frameLayout8, layoutParams);
        }
        float fM6058o = AbstractC3457a.m6058o(Math.max(100.0f, this.f1383p - 8.0f) / 6.0f, 18.0f, 38.0f);
        float fM6058o2 = AbstractC3457a.m6058o((fM6058o - 20.0f) / 2.0f, 1.0f, 7.0f);
        LinearLayout linearLayout = new LinearLayout(gestureDetectionService);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(m678a(2.0f), m678a(2.0f), m678a(2.0f), m678a(2.0f));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(Color.parseColor("#1C1E24"));
        gradientDrawable3.setCornerRadius(m678a(14.0f));
        gradientDrawable3.setStroke(m678a(1.0f), Color.parseColor("#33ADC6FF"));
        linearLayout.setBackground(gradientDrawable3);
        final int i4 = 1;
        linearLayout.addView(m677h(this, fM6058o, fM6058o2, R.drawable.ic_back, new InterfaceC3202a(this) { // from class: D2.f3

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ComponentCallbacks2C0314k3 f1158j;

            {
                this.f1158j = this;
            }

            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i4) {
                    case 0:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = this.f1158j;
                        componentCallbacks2C0314k3.m688l();
                        componentCallbacks2C0314k3.m681d();
                        break;
                    case 1:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_BACK", null, 6);
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_HOME", null, 6);
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        C0112g.m254k(this.f1158j.f1377j, "OPEN_RECENT_APPS", null, 6);
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        C0112g.m254k(this.f1158j.f1377j, "EXPAND_NOTIFICATIONS", null, 6);
                        break;
                    default:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k4 = this.f1158j;
                        componentCallbacks2C0314k4.f1382o = componentCallbacks2C0314k4.f1382o.equals("right") ? "left" : "right";
                        componentCallbacks2C0314k4.f1376i.getSharedPreferences("droidlab_prefs", 0).edit().putString("feature_config_touchpad_hand_side", componentCallbacks2C0314k4.f1382o).apply();
                        componentCallbacks2C0314k4.m684g(true);
                        break;
                }
                return C2246m.f7694a;
            }
        }));
        final int i5 = 2;
        linearLayout.addView(m677h(this, fM6058o, fM6058o2, R.drawable.ic_home, new InterfaceC3202a(this) { // from class: D2.f3

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ComponentCallbacks2C0314k3 f1158j;

            {
                this.f1158j = this;
            }

            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i5) {
                    case 0:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = this.f1158j;
                        componentCallbacks2C0314k3.m688l();
                        componentCallbacks2C0314k3.m681d();
                        break;
                    case 1:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_BACK", null, 6);
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_HOME", null, 6);
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        C0112g.m254k(this.f1158j.f1377j, "OPEN_RECENT_APPS", null, 6);
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        C0112g.m254k(this.f1158j.f1377j, "EXPAND_NOTIFICATIONS", null, 6);
                        break;
                    default:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k4 = this.f1158j;
                        componentCallbacks2C0314k4.f1382o = componentCallbacks2C0314k4.f1382o.equals("right") ? "left" : "right";
                        componentCallbacks2C0314k4.f1376i.getSharedPreferences("droidlab_prefs", 0).edit().putString("feature_config_touchpad_hand_side", componentCallbacks2C0314k4.f1382o).apply();
                        componentCallbacks2C0314k4.m684g(true);
                        break;
                }
                return C2246m.f7694a;
            }
        }));
        final int i6 = 3;
        linearLayout.addView(m677h(this, fM6058o, fM6058o2, R.drawable.ic_recents, new InterfaceC3202a(this) { // from class: D2.f3

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ComponentCallbacks2C0314k3 f1158j;

            {
                this.f1158j = this;
            }

            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i6) {
                    case 0:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = this.f1158j;
                        componentCallbacks2C0314k3.m688l();
                        componentCallbacks2C0314k3.m681d();
                        break;
                    case 1:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_BACK", null, 6);
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_HOME", null, 6);
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        C0112g.m254k(this.f1158j.f1377j, "OPEN_RECENT_APPS", null, 6);
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        C0112g.m254k(this.f1158j.f1377j, "EXPAND_NOTIFICATIONS", null, 6);
                        break;
                    default:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k4 = this.f1158j;
                        componentCallbacks2C0314k4.f1382o = componentCallbacks2C0314k4.f1382o.equals("right") ? "left" : "right";
                        componentCallbacks2C0314k4.f1376i.getSharedPreferences("droidlab_prefs", 0).edit().putString("feature_config_touchpad_hand_side", componentCallbacks2C0314k4.f1382o).apply();
                        componentCallbacks2C0314k4.m684g(true);
                        break;
                }
                return C2246m.f7694a;
            }
        }));
        final int i7 = 4;
        linearLayout.addView(m677h(this, fM6058o, fM6058o2, R.drawable.ic_notifications, new InterfaceC3202a(this) { // from class: D2.f3

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ComponentCallbacks2C0314k3 f1158j;

            {
                this.f1158j = this;
            }

            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i7) {
                    case 0:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = this.f1158j;
                        componentCallbacks2C0314k3.m688l();
                        componentCallbacks2C0314k3.m681d();
                        break;
                    case 1:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_BACK", null, 6);
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_HOME", null, 6);
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        C0112g.m254k(this.f1158j.f1377j, "OPEN_RECENT_APPS", null, 6);
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        C0112g.m254k(this.f1158j.f1377j, "EXPAND_NOTIFICATIONS", null, 6);
                        break;
                    default:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k4 = this.f1158j;
                        componentCallbacks2C0314k4.f1382o = componentCallbacks2C0314k4.f1382o.equals("right") ? "left" : "right";
                        componentCallbacks2C0314k4.f1376i.getSharedPreferences("droidlab_prefs", 0).edit().putString("feature_config_touchpad_hand_side", componentCallbacks2C0314k4.f1382o).apply();
                        componentCallbacks2C0314k4.m684g(true);
                        break;
                }
                return C2246m.f7694a;
            }
        }));
        final int i8 = 5;
        linearLayout.addView(m677h(this, fM6058o, fM6058o2, R.drawable.ic_swap_hand, new InterfaceC3202a(this) { // from class: D2.f3

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ComponentCallbacks2C0314k3 f1158j;

            {
                this.f1158j = this;
            }

            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i8) {
                    case 0:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = this.f1158j;
                        componentCallbacks2C0314k3.m688l();
                        componentCallbacks2C0314k3.m681d();
                        break;
                    case 1:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_BACK", null, 6);
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_HOME", null, 6);
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        C0112g.m254k(this.f1158j.f1377j, "OPEN_RECENT_APPS", null, 6);
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        C0112g.m254k(this.f1158j.f1377j, "EXPAND_NOTIFICATIONS", null, 6);
                        break;
                    default:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k4 = this.f1158j;
                        componentCallbacks2C0314k4.f1382o = componentCallbacks2C0314k4.f1382o.equals("right") ? "left" : "right";
                        componentCallbacks2C0314k4.f1376i.getSharedPreferences("droidlab_prefs", 0).edit().putString("feature_config_touchpad_hand_side", componentCallbacks2C0314k4.f1382o).apply();
                        componentCallbacks2C0314k4.m684g(true);
                        break;
                }
                return C2246m.f7694a;
            }
        }));
        final int i9 = 0;
        linearLayout.addView(m677h(this, fM6058o, fM6058o2, R.drawable.ic_minimize, new InterfaceC3202a(this) { // from class: D2.f3

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ComponentCallbacks2C0314k3 f1158j;

            {
                this.f1158j = this;
            }

            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i9) {
                    case 0:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = this.f1158j;
                        componentCallbacks2C0314k3.m688l();
                        componentCallbacks2C0314k3.m681d();
                        break;
                    case 1:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_BACK", null, 6);
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        C0112g.m254k(this.f1158j.f1377j, "TRIGGER_HOME", null, 6);
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        C0112g.m254k(this.f1158j.f1377j, "OPEN_RECENT_APPS", null, 6);
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        C0112g.m254k(this.f1158j.f1377j, "EXPAND_NOTIFICATIONS", null, 6);
                        break;
                    default:
                        ComponentCallbacks2C0314k3 componentCallbacks2C0314k4 = this.f1158j;
                        componentCallbacks2C0314k4.f1382o = componentCallbacks2C0314k4.f1382o.equals("right") ? "left" : "right";
                        componentCallbacks2C0314k4.f1376i.getSharedPreferences("droidlab_prefs", 0).edit().putString("feature_config_touchpad_hand_side", componentCallbacks2C0314k4.f1382o).apply();
                        componentCallbacks2C0314k4.m684g(true);
                        break;
                }
                return C2246m.f7694a;
            }
        }));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(m678a(this.f1383p), m678a(this.f1384q));
        float f = fM6058o + 8.0f + 6.0f;
        layoutParams2.topMargin = m678a(f);
        layoutParams2.gravity = (this.f1382o.equals("left") ? 3 : 5) | 48;
        frameLayout6.addView(frameLayout7, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(m678a(this.f1383p), -2);
        layoutParams3.gravity = (this.f1382o.equals("left") ? 3 : 5) | 48;
        frameLayout6.addView(linearLayout, layoutParams3);
        frameLayout7.setOnTouchListener(new ViewOnTouchListenerC0161B(i8, this));
        int i10 = Build.VERSION.SDK_INT;
        int i11 = this.f1382o.equals("left") ? 83 : 85;
        WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(m678a(this.f1383p), m678a(f + this.f1384q), 2038, 776, -3);
        layoutParams4.gravity = i11;
        layoutParams4.x = m678a(12.0f);
        layoutParams4.y = m678a(24.0f);
        if (i10 >= 28) {
            layoutParams4.layoutInDisplayCutoutMode = 1;
        }
        FrameLayout frameLayout9 = new FrameLayout(gestureDetectionService);
        frameLayout9.setClipChildren(false);
        frameLayout9.setClipToPadding(false);
        FrameLayout frameLayout10 = new FrameLayout(gestureDetectionService);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(1);
        gradientDrawable4.setColor(Color.parseColor("#ADC6FF"));
        gradientDrawable4.setStroke(m678a(1.5f), -1);
        frameLayout10.setBackground(gradientDrawable4);
        frameLayout10.setElevation(m678a(8.0f));
        View view2 = new View(gestureDetectionService);
        GradientDrawable gradientDrawable5 = new GradientDrawable();
        gradientDrawable5.setShape(1);
        gradientDrawable5.setColor(-1);
        view2.setBackground(gradientDrawable5);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(m678a(6.0f), m678a(6.0f));
        layoutParams5.gravity = 17;
        frameLayout10.addView(view2, layoutParams5);
        int iM678a = m678a(24.0f);
        frameLayout9.addView(frameLayout10, new FrameLayout.LayoutParams(iM678a, iM678a));
        this.f1380m = frameLayout9;
        this.f1381n = frameLayout10;
        m689m();
        WindowManager.LayoutParams layoutParams6 = new WindowManager.LayoutParams(-1, -1, 2038, 792, -3);
        layoutParams6.gravity = 51;
        if (i10 >= 28) {
            layoutParams6.layoutInDisplayCutoutMode = 1;
        }
        try {
            windowManager.addView(frameLayout9, layoutParams6);
            windowManager.addView(frameLayout6, layoutParams4);
            this.f1379l = frameLayout6;
            frameLayout6.setScaleX(0.4f);
            frameLayout6.setScaleY(0.4f);
            frameLayout6.setAlpha(0.0f);
            frameLayout6.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(240L).setInterpolator(new DecelerateInterpolator()).start();
            Log.d("TouchPadManager", "TouchPad overlays successfully initialized.");
            GestureDetectionService gestureDetectionService2 = GestureDetectionService.f6738R0;
            if (gestureDetectionService2 == null || (c0357u0 = gestureDetectionService2.f6747E) == null) {
                return;
            }
            c0357u0.m843c(gestureDetectionService2.m4105l(null));
        } catch (Exception e2) {
            AbstractC0025a.m54p("Error displaying TouchPad overlays: ", e2.getMessage(), "TouchPadManager", e2);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m685i(FrameLayout frameLayout, WindowManager.LayoutParams layoutParams, int i4, int i5, int i6) {
        WindowManager windowManager = this.f1378k;
        if (windowManager == null) {
            return;
        }
        if ((layoutParams.width / 2) + layoutParams.x < ((Number) m682e().f7683i).intValue() / 2) {
            i4 = 0;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(layoutParams.x, i4);
        valueAnimatorOfInt.setDuration(180L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new C0280e(layoutParams, windowManager, frameLayout, 5));
        valueAnimatorOfInt.start();
        this.f1376i.getSharedPreferences("droidlab_prefs", 0).edit().putBoolean("touchpad_floating_button_left", i4 == 0).putFloat("touchpad_floating_button_y", AbstractC3457a.m6058o(i6 > i5 ? (layoutParams.y - i5) / (i6 - i5) : 0.0f, 0.0f, 1.0f)).apply();
    }

    /* JADX INFO: renamed from: j */
    public final void m686j() {
        this.f1369N.removeCallbacksAndMessages(null);
        this.f1367L = null;
        FrameLayout frameLayout = this.f1379l;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.f1380m;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        FrameLayout frameLayout3 = this.f1372Q;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m687k() {
        this.f1369N.post(new RunnableC0294g3(this, 1));
    }

    /* JADX INFO: renamed from: l */
    public final void m688l() {
        if (this.f1388u) {
            try {
                Vibrator vibrator = this.f1370O;
                if (vibrator == null) {
                    return;
                }
                vibrator.vibrate(VibrationEffect.createOneShot(18L, -1));
            } catch (Exception e2) {
                AbstractC0025a.m53o("Haptic trigger failed: ", e2.getMessage(), "TouchPadManager");
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m689m() {
        FrameLayout frameLayout = this.f1381n;
        if (frameLayout == null) {
            return;
        }
        float fM678a = m678a(12.0f);
        frameLayout.setX(this.f1357B - fM678a);
        frameLayout.setY(this.f1358C - fM678a);
    }

    /* JADX INFO: renamed from: n */
    public final void m690n() {
        WindowManager windowManager = this.f1378k;
        if (windowManager == null) {
            return;
        }
        DisplayMetrics displayMetrics = this.f1376i.getResources().getDisplayMetrics();
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            AbstractC3284h.m5897d(bounds, "getBounds(...)");
            this.f1392y = bounds.width();
            this.f1393z = bounds.height();
        } else {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            this.f1392y = displayMetrics.widthPixels;
            this.f1393z = displayMetrics.heightPixels;
        }
        float f = this.f1392y;
        this.f1356A = f / displayMetrics.density;
        this.f1357B = AbstractC3457a.m6058o(this.f1357B, 0.0f, f);
        this.f1358C = AbstractC3457a.m6058o(this.f1358C, 0.0f, this.f1393z);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC3284h.m5898e(configuration, "newConfig");
        Log.d("TouchPadManager", "Screen metrics/orientation updated.");
        this.f1369N.post(new RunnableC0294g3(this, 2));
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
    }
}
