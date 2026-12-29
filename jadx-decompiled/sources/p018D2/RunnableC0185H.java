package p018D2;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetHostView;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p005B.AbstractC0025a;
import p013C2.C0126n;
import p013C2.RunnableC0095V;
import p019D3.AbstractC0388i;
import p024E3.AbstractC0437g;
import p106Y2.AbstractC1489d;
import p152i3.C2239f;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2351n;
import p156j3.AbstractC2360w;
import p156j3.C2357t;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p214w1.AbstractC3264e;
import p214w1.AbstractC3267h;
import p214w1.ExecutorC3262c;
import p216w3.AbstractC3284h;
import p231z3.AbstractC3497a;
import p231z3.AbstractC3500d;

/* JADX INFO: renamed from: D2.H */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0185H implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f536i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f537j;

    public /* synthetic */ RunnableC0185H(Context context, int i4) {
        this.f536i = i4;
        this.f537j = context;
    }

    /* JADX INFO: renamed from: a */
    private final void m464a() {
        ArrayList arrayList = C0337p1.f1583c;
        AppWidgetHost appWidgetHost = C0337p1.f1581a;
        Context context = this.f537j;
        int i4 = 0;
        if (!C0337p1.m734A(context)) {
            if (arrayList.isEmpty()) {
                return;
            }
            C0337p1.f1587g = true;
            int size = arrayList.size();
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                C0337p1.m761i(context, (C0307j1) obj);
            }
            arrayList.clear();
            return;
        }
        C0337p1.f1587g = false;
        String strM768p = C0337p1.m768p(context, "floatwidget_lockscreen_target", "all");
        if (!strM768p.equals("all") && !AbstractC0437g.m1019r0(strM768p)) {
            List listM739F = C0337p1.m739F(context, strM768p);
            if (!listM739F.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    C0307j1 c0307j1 = (C0307j1) obj2;
                    if (!listM739F.contains(c0307j1.f1290a) && !listM739F.contains(String.valueOf(c0307j1.f1291b))) {
                        arrayList2.add(obj2);
                    }
                }
                int size3 = arrayList2.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList2.get(i6);
                    i6++;
                    C0337p1.m761i(context, (C0307j1) obj3);
                }
                arrayList.removeAll(arrayList2);
                Iterator it = listM739F.iterator();
                while (it.hasNext()) {
                    C0337p1.m740G(context, (String) it.next(), false);
                }
            }
        } else if (arrayList.isEmpty()) {
            C0337p1.m742I(context, false);
        }
        C2239f c2239fM773u = C0337p1.m773u(context);
        WindowManager windowManager = (WindowManager) c2239fM773u.f7683i;
        int iIntValue = ((Number) c2239fM773u.f7684j).intValue();
        Iterator it2 = new ArrayList(arrayList).iterator();
        AbstractC3284h.m5897d(it2, "iterator(...)");
        while (it2.hasNext()) {
            C0307j1 c0307j2 = (C0307j1) it2.next();
            WindowManager.LayoutParams layoutParams = c0307j2.f1311v;
            C0312k1 c0312k1 = c0307j2.f1308s;
            if (layoutParams != null && c0312k1 != null) {
                int i7 = layoutParams.flags;
                int i8 = i7 | 524576;
                if (i7 != i8) {
                    layoutParams.flags = i8;
                }
                if (layoutParams.type != iIntValue) {
                    C0337p1.m761i(context, c0307j2);
                    C0337p1.m740G(context, c0307j2.f1290a, false);
                } else {
                    try {
                        windowManager.updateViewLayout(c0312k1, layoutParams);
                    } catch (Exception unused) {
                    }
                }
            }
            FrameLayout frameLayout = c0307j2.f1309t;
            if (frameLayout != null) {
                frameLayout.setAlpha(1.0f);
            }
            AppWidgetHostView appWidgetHostView = c0307j2.f1307r;
            if (appWidgetHostView != null) {
                appWidgetHostView.setAlpha(1.0f);
            }
            WindowManager.LayoutParams layoutParams2 = c0307j2.f1313x;
            FrameLayout frameLayout2 = c0307j2.f1312w;
            if (layoutParams2 != null && frameLayout2 != null) {
                int i9 = layoutParams2.flags;
                int i10 = 524576 | i9;
                if (i9 != i10) {
                    layoutParams2.flags = i10;
                }
                try {
                    windowManager.updateViewLayout(frameLayout2, layoutParams2);
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m465b() {
        if (AbstractC0363v2.f1821b != null) {
            return;
        }
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        final Context context = this.f537j;
        if (tapAccessibilityService == null) {
            Toast.makeText(context, "Please enable DroidLab in Accessibility Settings", 1).show();
            return;
        }
        List listM4172z = tapAccessibilityService.m4172z();
        AbstractC0363v2.f1822c = listM4172z;
        if (((ArrayList) listM4172z).isEmpty()) {
            Toast.makeText(context, "No text found on screen.", 0).show();
            return;
        }
        Object systemService = context.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        AbstractC0363v2.f1820a = (WindowManager) systemService;
        AbstractC0363v2.f1823d.clear();
        WindowManager windowManager = AbstractC0363v2.f1820a;
        if (windowManager == null) {
            return;
        }
        int i4 = Build.VERSION.SDK_INT;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, -2147482848, -3);
        layoutParams.gravity = 8388659;
        if (i4 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        layoutParams.x = 0;
        layoutParams.y = 0;
        C0359u2 c0359u2 = new C0359u2(context, 0);
        c0359u2.setFocusable(true);
        c0359u2.setFocusableInTouchMode(true);
        c0359u2.requestFocus();
        c0359u2.setBackgroundColor(Color.argb(12, 0, 0, 0));
        c0359u2.setSystemUiVisibility(1792);
        AbstractC0363v2.f1821b = c0359u2;
        View c0355t2 = new C0355t2(context);
        c0359u2.addView(c0355t2);
        LinearLayout linearLayoutM43e = AbstractC0025a.m43e(context, 0, 17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#E624252C"));
        gradientDrawable.setCornerRadius(AbstractC0363v2.m853c(context, 35.0f));
        linearLayoutM43e.setBackground(gradientDrawable);
        linearLayoutM43e.setPadding(AbstractC0363v2.m853c(context, 8.0f), 0, AbstractC0363v2.m853c(context, 8.0f), 0);
        linearLayoutM43e.setElevation(AbstractC0363v2.m853c(context, 8.0f));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, AbstractC0363v2.m853c(context, 70.0f));
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = AbstractC0363v2.m853c(context, 48.0f);
        layoutParams2.leftMargin = AbstractC0363v2.m853c(context, 16.0f);
        layoutParams2.rightMargin = AbstractC0363v2.m853c(context, 16.0f);
        linearLayoutM43e.setLayoutParams(layoutParams2);
        final int i5 = 0;
        linearLayoutM43e.addView(AbstractC0363v2.m851a(context, "copy", "Copy", new InterfaceC3202a() { // from class: D2.r2
            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i5) {
                    case 0:
                        String strM854d = AbstractC0363v2.m854d();
                        int length = strM854d.length();
                        Context context2 = context;
                        if (length > 0) {
                            Object systemService2 = context2.getSystemService("clipboard");
                            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("SnapText", strM854d));
                            Toast.makeText(context2, "Copied to clipboard", 0).show();
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context2, "Please select text first", 0).show();
                        }
                        break;
                    case 1:
                        String strM854d2 = AbstractC0363v2.m854d();
                        int length2 = strM854d2.length();
                        Context context3 = context;
                        if (length2 > 0) {
                            AbstractC0363v2.m856f(context3, strM854d2);
                        } else {
                            Toast.makeText(context3, "Please select text first", 0).show();
                        }
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        String strM854d3 = AbstractC0363v2.m854d();
                        int length3 = strM854d3.length();
                        Context context4 = context;
                        if (length3 > 0) {
                            AbstractC0363v2.m855e(context4, "https://www.google.com/search?q=" + Uri.encode(strM854d3));
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context4, "Please select text first", 0).show();
                        }
                        break;
                    default:
                        String strM854d4 = AbstractC0363v2.m854d();
                        int length4 = strM854d4.length();
                        Context context5 = context;
                        if (length4 > 0) {
                            AbstractC0363v2.m855e(context5, "https://translate.google.com/?sl=auto&tl=en&text=" + Uri.encode(strM854d4));
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context5, "Please select text first", 0).show();
                        }
                        break;
                }
                return C2246m.f7694a;
            }
        }));
        final int i6 = 1;
        linearLayoutM43e.addView(AbstractC0363v2.m851a(context, "refine", "Select Part", new InterfaceC3202a() { // from class: D2.r2
            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i6) {
                    case 0:
                        String strM854d = AbstractC0363v2.m854d();
                        int length = strM854d.length();
                        Context context2 = context;
                        if (length > 0) {
                            Object systemService2 = context2.getSystemService("clipboard");
                            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("SnapText", strM854d));
                            Toast.makeText(context2, "Copied to clipboard", 0).show();
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context2, "Please select text first", 0).show();
                        }
                        break;
                    case 1:
                        String strM854d2 = AbstractC0363v2.m854d();
                        int length2 = strM854d2.length();
                        Context context3 = context;
                        if (length2 > 0) {
                            AbstractC0363v2.m856f(context3, strM854d2);
                        } else {
                            Toast.makeText(context3, "Please select text first", 0).show();
                        }
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        String strM854d3 = AbstractC0363v2.m854d();
                        int length3 = strM854d3.length();
                        Context context4 = context;
                        if (length3 > 0) {
                            AbstractC0363v2.m855e(context4, "https://www.google.com/search?q=" + Uri.encode(strM854d3));
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context4, "Please select text first", 0).show();
                        }
                        break;
                    default:
                        String strM854d4 = AbstractC0363v2.m854d();
                        int length4 = strM854d4.length();
                        Context context5 = context;
                        if (length4 > 0) {
                            AbstractC0363v2.m855e(context5, "https://translate.google.com/?sl=auto&tl=en&text=" + Uri.encode(strM854d4));
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context5, "Please select text first", 0).show();
                        }
                        break;
                }
                return C2246m.f7694a;
            }
        }));
        final int i7 = 2;
        linearLayoutM43e.addView(AbstractC0363v2.m851a(context, "search", "Search", new InterfaceC3202a() { // from class: D2.r2
            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i7) {
                    case 0:
                        String strM854d = AbstractC0363v2.m854d();
                        int length = strM854d.length();
                        Context context2 = context;
                        if (length > 0) {
                            Object systemService2 = context2.getSystemService("clipboard");
                            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("SnapText", strM854d));
                            Toast.makeText(context2, "Copied to clipboard", 0).show();
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context2, "Please select text first", 0).show();
                        }
                        break;
                    case 1:
                        String strM854d2 = AbstractC0363v2.m854d();
                        int length2 = strM854d2.length();
                        Context context3 = context;
                        if (length2 > 0) {
                            AbstractC0363v2.m856f(context3, strM854d2);
                        } else {
                            Toast.makeText(context3, "Please select text first", 0).show();
                        }
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        String strM854d3 = AbstractC0363v2.m854d();
                        int length3 = strM854d3.length();
                        Context context4 = context;
                        if (length3 > 0) {
                            AbstractC0363v2.m855e(context4, "https://www.google.com/search?q=" + Uri.encode(strM854d3));
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context4, "Please select text first", 0).show();
                        }
                        break;
                    default:
                        String strM854d4 = AbstractC0363v2.m854d();
                        int length4 = strM854d4.length();
                        Context context5 = context;
                        if (length4 > 0) {
                            AbstractC0363v2.m855e(context5, "https://translate.google.com/?sl=auto&tl=en&text=" + Uri.encode(strM854d4));
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context5, "Please select text first", 0).show();
                        }
                        break;
                }
                return C2246m.f7694a;
            }
        }));
        final int i8 = 3;
        linearLayoutM43e.addView(AbstractC0363v2.m851a(context, "translate", "Translate", new InterfaceC3202a() { // from class: D2.r2
            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i8) {
                    case 0:
                        String strM854d = AbstractC0363v2.m854d();
                        int length = strM854d.length();
                        Context context2 = context;
                        if (length > 0) {
                            Object systemService2 = context2.getSystemService("clipboard");
                            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("SnapText", strM854d));
                            Toast.makeText(context2, "Copied to clipboard", 0).show();
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context2, "Please select text first", 0).show();
                        }
                        break;
                    case 1:
                        String strM854d2 = AbstractC0363v2.m854d();
                        int length2 = strM854d2.length();
                        Context context3 = context;
                        if (length2 > 0) {
                            AbstractC0363v2.m856f(context3, strM854d2);
                        } else {
                            Toast.makeText(context3, "Please select text first", 0).show();
                        }
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        String strM854d3 = AbstractC0363v2.m854d();
                        int length3 = strM854d3.length();
                        Context context4 = context;
                        if (length3 > 0) {
                            AbstractC0363v2.m855e(context4, "https://www.google.com/search?q=" + Uri.encode(strM854d3));
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context4, "Please select text first", 0).show();
                        }
                        break;
                    default:
                        String strM854d4 = AbstractC0363v2.m854d();
                        int length4 = strM854d4.length();
                        Context context5 = context;
                        if (length4 > 0) {
                            AbstractC0363v2.m855e(context5, "https://translate.google.com/?sl=auto&tl=en&text=" + Uri.encode(strM854d4));
                            AbstractC0363v2.m852b();
                        } else {
                            Toast.makeText(context5, "Please select text first", 0).show();
                        }
                        break;
                }
                return C2246m.f7694a;
            }
        }));
        linearLayoutM43e.addView(AbstractC0363v2.m851a(context, "select_all", "Select All", new C0126n(8, c0355t2)));
        linearLayoutM43e.addView(AbstractC0363v2.m851a(context, "close", "Close", new C0165C(3)));
        c0359u2.addView(linearLayoutM43e);
        windowManager.addView(c0359u2, layoutParams);
    }

    /* JADX INFO: renamed from: c */
    private final void m466c() {
        String str;
        String string;
        if (AbstractC0196J2.f618b != null || AbstractC0196J2.f624h) {
            return;
        }
        final Context context = this.f537j;
        Object systemService = context.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        AbstractC0196J2.f617a = (WindowManager) systemService;
        ArrayList arrayList = new ArrayList();
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.addCategory("android.intent.category.LAUNCHER");
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            AbstractC3284h.m5897d(listQueryIntentActivities, "queryIntentActivities(...)");
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && (str = activityInfo.packageName) != null) {
                    try {
                        string = resolveInfo.loadLabel(packageManager).toString();
                    } catch (Throwable unused) {
                        string = str;
                    }
                    arrayList.add(AbstractC2360w.m4614m(new C2239f("name", string), new C2239f("package", str)));
                }
            }
        } catch (Throwable th) {
            Log.e("SpotlightManager", "Failed to load installed apps", th);
        }
        AbstractC0196J2.f622f = AbstractC2349l.m4557c0(arrayList, new C0281e0(2));
        WindowManager windowManager = AbstractC0196J2.f617a;
        if (windowManager == null) {
            return;
        }
        int i4 = Build.VERSION.SDK_INT;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, -2147483360, -3);
        layoutParams.gravity = 8388659;
        layoutParams.softInputMode = 16;
        if (i4 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        if (i4 >= 31) {
            layoutParams.flags |= 4;
            layoutParams.setBlurBehindRadius(30);
        }
        layoutParams.x = 0;
        layoutParams.y = 0;
        C0359u2 c0359u2 = new C0359u2(context, 1);
        c0359u2.setFocusableInTouchMode(true);
        c0359u2.requestFocus();
        c0359u2.setBackgroundColor(Color.argb(102, 0, 0, 0));
        c0359u2.setSystemUiVisibility(1792);
        AbstractC0196J2.f618b = c0359u2;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = AbstractC0196J2.m483b(context, 60.0f);
        layoutParams2.bottomMargin = 0;
        relativeLayout.setLayoutParams(layoutParams2);
        c0359u2.addView(relativeLayout);
        int iGenerateViewId = View.generateViewId();
        final LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(iGenerateViewId);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#E624252C"));
        gradientDrawable.setCornerRadius(AbstractC0196J2.m483b(context, 28.0f));
        gradientDrawable.setStroke(AbstractC0196J2.m483b(context, 1.5f), Color.parseColor("#33FFFFFF"));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(AbstractC0196J2.m483b(context, 16.0f), AbstractC0196J2.m483b(context, 8.0f), AbstractC0196J2.m483b(context, 16.0f), AbstractC0196J2.m483b(context, 8.0f));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, AbstractC0196J2.m483b(context, 56.0f));
        layoutParams3.addRule(10);
        layoutParams3.leftMargin = AbstractC0196J2.m483b(context, 12.0f);
        layoutParams3.rightMargin = AbstractC0196J2.m483b(context, 12.0f);
        relativeLayout.addView(linearLayout, layoutParams3);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(new C0184G2());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(AbstractC0196J2.m483b(context, 24.0f), AbstractC0196J2.m483b(context, 24.0f));
        layoutParams4.rightMargin = AbstractC0196J2.m483b(context, 10.0f);
        imageView.setLayoutParams(layoutParams4);
        linearLayout.addView(imageView);
        final EditText editText = new EditText(context);
        editText.setHint("Search apps, actions, contacts, calculate math...");
        editText.setHintTextColor(Color.parseColor("#66FFFFFF"));
        editText.setTextColor(-1);
        editText.setTextSize(16.0f);
        editText.setBackground(null);
        editText.setGravity(16);
        editText.setSingleLine(true);
        editText.setImeOptions(3);
        editText.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        editText.setOnEditorActionListener(new C0164B2());
        linearLayout.addView(editText);
        int iGenerateViewId2 = View.generateViewId();
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setId(iGenerateViewId2);
        linearLayout2.setOrientation(1);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(Color.parseColor("#E614161C"));
        float fM483b = AbstractC0196J2.m483b(context, 20.0f);
        gradientDrawable2.setCornerRadii(new float[]{fM483b, fM483b, fM483b, fM483b, 0.0f, 0.0f, 0.0f, 0.0f});
        linearLayout2.setBackground(gradientDrawable2);
        linearLayout2.setPadding(0, 0, 0, AbstractC0196J2.m483b(context, 24.0f));
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(12);
        layoutParams5.bottomMargin = 0;
        relativeLayout.addView(linearLayout2, layoutParams5);
        AbstractC0196J2.f619c = linearLayout2;
        AbstractC0196J2.m487f(context, linearLayout2);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setVerticalScrollBarEnabled(false);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, iGenerateViewId);
        layoutParams6.addRule(2, iGenerateViewId2);
        layoutParams6.topMargin = AbstractC0196J2.m483b(context, 8.0f);
        layoutParams6.bottomMargin = AbstractC0196J2.m483b(context, 8.0f);
        layoutParams6.leftMargin = AbstractC0196J2.m483b(context, 12.0f);
        layoutParams6.rightMargin = AbstractC0196J2.m483b(context, 12.0f);
        final LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        gradientDrawable3.setColor(Color.parseColor("#E61D1E22"));
        gradientDrawable3.setCornerRadius(AbstractC0196J2.m483b(context, 16.0f));
        gradientDrawable3.setStroke(AbstractC0196J2.m483b(context, 1.5f), Color.parseColor("#22FFFFFF"));
        linearLayout3.setBackground(gradientDrawable3);
        linearLayout3.setPadding(AbstractC0196J2.m483b(context, 8.0f), AbstractC0196J2.m483b(context, 8.0f), AbstractC0196J2.m483b(context, 8.0f), AbstractC0196J2.m483b(context, 8.0f));
        linearLayout3.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        scrollView.addView(linearLayout3);
        relativeLayout.addView(scrollView, layoutParams6);
        scrollView.setVisibility(8);
        AbstractC0196J2.f620d = linearLayout3;
        AbstractC0196J2.f621e = scrollView;
        final int i5 = 0;
        scrollView.setOnTouchListener(new View.OnTouchListener() { // from class: D2.C2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean z4;
                boolean z5;
                boolean z6;
                switch (i5) {
                    case 0:
                        if (motionEvent.getAction() != 0) {
                            return false;
                        }
                        float rawX = motionEvent.getRawX();
                        float rawY = motionEvent.getRawY();
                        Log.d("SpotlightManager", "SpotlightManager: Scroll Touch ACTION_DOWN at (" + rawX + ", " + rawY + ")");
                        LinearLayout linearLayout4 = linearLayout3;
                        if (linearLayout4.getVisibility() == 0) {
                            int childCount = linearLayout4.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                View childAt = linearLayout4.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    int[] iArr = new int[2];
                                    childAt.getLocationOnScreen(iArr);
                                    int i7 = iArr[0];
                                    if (rawX >= i7 && rawX <= childAt.getWidth() + i7) {
                                        int i8 = iArr[1];
                                        if (rawY >= i8 && rawY <= childAt.getHeight() + i8) {
                                            Log.d("SpotlightManager", "SpotlightManager: Scroll Touch is inside results list item " + i6);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        Log.d("SpotlightManager", "SpotlightManager: Scroll Touch outside results list items. Handling dismiss/clear.");
                        EditText editText2 = editText;
                        if (AbstractC0437g.m1008E0(editText2.getText().toString()).toString().length() > 0) {
                            Log.d("SpotlightManager", "SpotlightManager: Clearing search query");
                            editText2.getText().clear();
                            editText2.clearFocus();
                            Object systemService2 = context.getSystemService("input_method");
                            InputMethodManager inputMethodManager = systemService2 instanceof InputMethodManager ? (InputMethodManager) systemService2 : null;
                            if (inputMethodManager != null) {
                                inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                            }
                        } else {
                            Log.d("SpotlightManager", "SpotlightManager: Dismissing overlay from scroll view touch");
                            AbstractC0196J2.m482a();
                        }
                        return true;
                    default:
                        if (motionEvent.getAction() != 0) {
                            return true;
                        }
                        final float rawX2 = motionEvent.getRawX();
                        final float rawY2 = motionEvent.getRawY();
                        Log.d("SpotlightManager", "SpotlightManager: Touch ACTION_DOWN at (" + rawX2 + ", " + rawY2 + ")");
                        InterfaceC3204c interfaceC3204c = new InterfaceC3204c() { // from class: D2.y2
                            /* JADX WARN: Code duplicated, block: B:16:0x003c  */
                            @Override // p211v3.InterfaceC3204c
                            /* JADX INFO: renamed from: h */
                            public final Object mo64h(Object obj) {
                                boolean z7;
                                View view2 = (View) obj;
                                boolean z8 = false;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    int[] iArr2 = new int[2];
                                    view2.getLocationOnScreen(iArr2);
                                    int i9 = iArr2[0];
                                    float f = i9;
                                    float f4 = rawX2;
                                    if (f4 < f || f4 > view2.getWidth() + i9) {
                                        z7 = false;
                                    } else {
                                        int i10 = iArr2[1];
                                        float f5 = i10;
                                        float f6 = rawY2;
                                        if (f6 < f5 || f6 > view2.getHeight() + i10) {
                                            z7 = false;
                                        } else {
                                            z7 = true;
                                        }
                                    }
                                    Log.d("SpotlightManager", "SpotlightManager: isInsideView checking " + view2.getClass().getSimpleName() + ": loc=[" + iArr2[0] + ", " + iArr2[1] + "], size=[" + view2.getWidth() + ", " + view2.getHeight() + "] -> match: " + z7);
                                    z8 = z7;
                                }
                                return Boolean.valueOf(z8);
                            }
                        };
                        boolean zBooleanValue = ((Boolean) interfaceC3204c.mo64h(linearLayout3)).booleanValue();
                        LinearLayout linearLayout5 = AbstractC0196J2.f620d;
                        if (linearLayout5 == null || linearLayout5.getVisibility() != 0) {
                            z4 = false;
                        } else {
                            int childCount2 = linearLayout5.getChildCount();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= childCount2) {
                                    z4 = false;
                                } else if (((Boolean) interfaceC3204c.mo64h(linearLayout5.getChildAt(i9))).booleanValue()) {
                                    Log.d("SpotlightManager", "SpotlightManager: Touch is inside results child " + i9);
                                    z4 = true;
                                } else {
                                    i9++;
                                }
                            }
                        }
                        LinearLayout linearLayout6 = AbstractC0196J2.f619c;
                        if (linearLayout6 == null || linearLayout6.getVisibility() != 0) {
                            z5 = true;
                            z6 = false;
                        } else {
                            int childCount3 = linearLayout6.getChildCount();
                            int i10 = 0;
                            z6 = false;
                            while (true) {
                                if (i10 < childCount3) {
                                    View childAt2 = linearLayout6.getChildAt(i10);
                                    ViewGroup viewGroup = childAt2 instanceof ViewGroup ? (ViewGroup) childAt2 : null;
                                    if (viewGroup != null) {
                                        int childCount4 = viewGroup.getChildCount();
                                        int i11 = 0;
                                        while (true) {
                                            if (i11 < childCount4) {
                                                View childAt3 = viewGroup.getChildAt(i11);
                                                z5 = true;
                                                ViewGroup viewGroup2 = childAt3 instanceof ViewGroup ? (ViewGroup) childAt3 : null;
                                                if (viewGroup2 != null) {
                                                    int childCount5 = viewGroup2.getChildCount();
                                                    for (int i12 = 0; i12 < childCount5; i12++) {
                                                        if (((Boolean) interfaceC3204c.mo64h(viewGroup2.getChildAt(i12))).booleanValue()) {
                                                            Log.d("SpotlightManager", "SpotlightManager: Touch is inside pinned icon/child " + i12 + " of layout " + i11);
                                                            z6 = true;
                                                        }
                                                    }
                                                }
                                                if (!z6) {
                                                    i11++;
                                                }
                                            } else {
                                                z5 = true;
                                            }
                                        }
                                    } else {
                                        z5 = true;
                                    }
                                    if (!z6) {
                                        i10++;
                                    }
                                } else {
                                    z5 = true;
                                }
                            }
                        }
                        Log.d("SpotlightManager", "SpotlightManager: Touch evaluation: insideSearch=" + zBooleanValue + ", insideResultsList=" + z4 + ", insidePinnedIcons=" + z6);
                        if (zBooleanValue || z4 || z6) {
                            return z5;
                        }
                        EditText editText3 = editText;
                        String string2 = AbstractC0437g.m1008E0(editText3.getText().toString()).toString();
                        Log.d("SpotlightManager", "SpotlightManager: Touch outside active elements. Query text length: " + string2.length());
                        if (string2.length() <= 0) {
                            Log.d("SpotlightManager", "SpotlightManager: Dismissing overlay");
                            AbstractC0196J2.m482a();
                            return z5;
                        }
                        Log.d("SpotlightManager", "SpotlightManager: Clearing search query and hiding keyboard");
                        editText3.getText().clear();
                        editText3.clearFocus();
                        Object systemService3 = context.getSystemService("input_method");
                        InputMethodManager inputMethodManager2 = systemService3 instanceof InputMethodManager ? (InputMethodManager) systemService3 : null;
                        if (inputMethodManager2 == null) {
                            return z5;
                        }
                        inputMethodManager2.hideSoftInputFromWindow(editText3.getWindowToken(), 0);
                        return z5;
                }
            }
        });
        final int i6 = 1;
        c0359u2.setOnTouchListener(new View.OnTouchListener() { // from class: D2.C2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean z4;
                boolean z5;
                boolean z6;
                switch (i6) {
                    case 0:
                        if (motionEvent.getAction() != 0) {
                            return false;
                        }
                        float rawX = motionEvent.getRawX();
                        float rawY = motionEvent.getRawY();
                        Log.d("SpotlightManager", "SpotlightManager: Scroll Touch ACTION_DOWN at (" + rawX + ", " + rawY + ")");
                        LinearLayout linearLayout4 = linearLayout;
                        if (linearLayout4.getVisibility() == 0) {
                            int childCount = linearLayout4.getChildCount();
                            for (int i7 = 0; i7 < childCount; i7++) {
                                View childAt = linearLayout4.getChildAt(i7);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    int[] iArr = new int[2];
                                    childAt.getLocationOnScreen(iArr);
                                    int i8 = iArr[0];
                                    if (rawX >= i8 && rawX <= childAt.getWidth() + i8) {
                                        int i9 = iArr[1];
                                        if (rawY >= i9 && rawY <= childAt.getHeight() + i9) {
                                            Log.d("SpotlightManager", "SpotlightManager: Scroll Touch is inside results list item " + i7);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        Log.d("SpotlightManager", "SpotlightManager: Scroll Touch outside results list items. Handling dismiss/clear.");
                        EditText editText2 = editText;
                        if (AbstractC0437g.m1008E0(editText2.getText().toString()).toString().length() > 0) {
                            Log.d("SpotlightManager", "SpotlightManager: Clearing search query");
                            editText2.getText().clear();
                            editText2.clearFocus();
                            Object systemService2 = context.getSystemService("input_method");
                            InputMethodManager inputMethodManager = systemService2 instanceof InputMethodManager ? (InputMethodManager) systemService2 : null;
                            if (inputMethodManager != null) {
                                inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                            }
                        } else {
                            Log.d("SpotlightManager", "SpotlightManager: Dismissing overlay from scroll view touch");
                            AbstractC0196J2.m482a();
                        }
                        return true;
                    default:
                        if (motionEvent.getAction() != 0) {
                            return true;
                        }
                        final float rawX2 = motionEvent.getRawX();
                        final float rawY2 = motionEvent.getRawY();
                        Log.d("SpotlightManager", "SpotlightManager: Touch ACTION_DOWN at (" + rawX2 + ", " + rawY2 + ")");
                        InterfaceC3204c interfaceC3204c = new InterfaceC3204c() { // from class: D2.y2
                            /* JADX WARN: Code duplicated, block: B:16:0x003c  */
                            @Override // p211v3.InterfaceC3204c
                            /* JADX INFO: renamed from: h */
                            public final Object mo64h(Object obj) {
                                boolean z7;
                                View view2 = (View) obj;
                                boolean z8 = false;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    int[] iArr2 = new int[2];
                                    view2.getLocationOnScreen(iArr2);
                                    int i10 = iArr2[0];
                                    float f = i10;
                                    float f4 = rawX2;
                                    if (f4 < f || f4 > view2.getWidth() + i10) {
                                        z7 = false;
                                    } else {
                                        int i11 = iArr2[1];
                                        float f5 = i11;
                                        float f6 = rawY2;
                                        if (f6 < f5 || f6 > view2.getHeight() + i11) {
                                            z7 = false;
                                        } else {
                                            z7 = true;
                                        }
                                    }
                                    Log.d("SpotlightManager", "SpotlightManager: isInsideView checking " + view2.getClass().getSimpleName() + ": loc=[" + iArr2[0] + ", " + iArr2[1] + "], size=[" + view2.getWidth() + ", " + view2.getHeight() + "] -> match: " + z7);
                                    z8 = z7;
                                }
                                return Boolean.valueOf(z8);
                            }
                        };
                        boolean zBooleanValue = ((Boolean) interfaceC3204c.mo64h(linearLayout)).booleanValue();
                        LinearLayout linearLayout5 = AbstractC0196J2.f620d;
                        if (linearLayout5 == null || linearLayout5.getVisibility() != 0) {
                            z4 = false;
                        } else {
                            int childCount2 = linearLayout5.getChildCount();
                            int i10 = 0;
                            while (true) {
                                if (i10 >= childCount2) {
                                    z4 = false;
                                } else if (((Boolean) interfaceC3204c.mo64h(linearLayout5.getChildAt(i10))).booleanValue()) {
                                    Log.d("SpotlightManager", "SpotlightManager: Touch is inside results child " + i10);
                                    z4 = true;
                                } else {
                                    i10++;
                                }
                            }
                        }
                        LinearLayout linearLayout6 = AbstractC0196J2.f619c;
                        if (linearLayout6 == null || linearLayout6.getVisibility() != 0) {
                            z5 = true;
                            z6 = false;
                        } else {
                            int childCount3 = linearLayout6.getChildCount();
                            int i11 = 0;
                            z6 = false;
                            while (true) {
                                if (i11 < childCount3) {
                                    View childAt2 = linearLayout6.getChildAt(i11);
                                    ViewGroup viewGroup = childAt2 instanceof ViewGroup ? (ViewGroup) childAt2 : null;
                                    if (viewGroup != null) {
                                        int childCount4 = viewGroup.getChildCount();
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 < childCount4) {
                                                View childAt3 = viewGroup.getChildAt(i12);
                                                z5 = true;
                                                ViewGroup viewGroup2 = childAt3 instanceof ViewGroup ? (ViewGroup) childAt3 : null;
                                                if (viewGroup2 != null) {
                                                    int childCount5 = viewGroup2.getChildCount();
                                                    for (int i13 = 0; i13 < childCount5; i13++) {
                                                        if (((Boolean) interfaceC3204c.mo64h(viewGroup2.getChildAt(i13))).booleanValue()) {
                                                            Log.d("SpotlightManager", "SpotlightManager: Touch is inside pinned icon/child " + i13 + " of layout " + i12);
                                                            z6 = true;
                                                        }
                                                    }
                                                }
                                                if (!z6) {
                                                    i12++;
                                                }
                                            } else {
                                                z5 = true;
                                            }
                                        }
                                    } else {
                                        z5 = true;
                                    }
                                    if (!z6) {
                                        i11++;
                                    }
                                } else {
                                    z5 = true;
                                }
                            }
                        }
                        Log.d("SpotlightManager", "SpotlightManager: Touch evaluation: insideSearch=" + zBooleanValue + ", insideResultsList=" + z4 + ", insidePinnedIcons=" + z6);
                        if (zBooleanValue || z4 || z6) {
                            return z5;
                        }
                        EditText editText3 = editText;
                        String string2 = AbstractC0437g.m1008E0(editText3.getText().toString()).toString();
                        Log.d("SpotlightManager", "SpotlightManager: Touch outside active elements. Query text length: " + string2.length());
                        if (string2.length() <= 0) {
                            Log.d("SpotlightManager", "SpotlightManager: Dismissing overlay");
                            AbstractC0196J2.m482a();
                            return z5;
                        }
                        Log.d("SpotlightManager", "SpotlightManager: Clearing search query and hiding keyboard");
                        editText3.getText().clear();
                        editText3.clearFocus();
                        Object systemService3 = context.getSystemService("input_method");
                        InputMethodManager inputMethodManager2 = systemService3 instanceof InputMethodManager ? (InputMethodManager) systemService3 : null;
                        if (inputMethodManager2 == null) {
                            return z5;
                        }
                        inputMethodManager2.hideSoftInputFromWindow(editText3.getWindowToken(), 0);
                        return z5;
                }
            }
        });
        editText.requestFocus();
        Object systemService2 = context.getSystemService("input_method");
        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        AbstractC0196J2.f623g.postDelayed(new RunnableC0095V((InputMethodManager) systemService2, 15, editText), 100L);
        editText.addTextChangedListener(new C0188H2(0, context));
        c0359u2.setAlpha(0.0f);
        c0359u2.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0172D2(relativeLayout, 0));
        windowManager.addView(c0359u2, layoutParams);
        if (AbstractC0196J2.f626j == null) {
            AbstractC0196J2.f626j = new C0192I2();
            try {
                IntentFilter intentFilter = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
                if (i4 >= 33) {
                    context.registerReceiver(AbstractC0196J2.f626j, intentFilter, 4);
                } else {
                    context.registerReceiver(AbstractC0196J2.f626j, intentFilter);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        c0359u2.requestApplyInsets();
        c0359u2.animate().alpha(1.0f).setDuration(250L).start();
    }

    /* JADX INFO: renamed from: d */
    private final void m467d() {
        (Build.VERSION.SDK_INT >= 28 ? AbstractC3267h.m5881a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC0185H(this.f537j, 18), new Random().nextInt(Math.max(1000, 1)) + 5000);
    }

    /* JADX WARN: Code duplicated, block: B:285:0x0751  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7 A[LOOP:3: B:46:0x00f1->B:48:0x00f7, LOOP_END] */
    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        String str;
        Iterator it;
        int i4 = this.f536i;
        Context context = this.f537j;
        switch (i4) {
            case 0:
                int i5 = C0205M.f657a;
                if (C0205M.f661e != null) {
                    C0205M.f658b.post(new RunnableC0177F(false));
                    return;
                }
                Context applicationContext = context.getApplicationContext();
                AbstractC3284h.m5897d(applicationContext, "getApplicationContext(...)");
                if (!Settings.canDrawOverlays(applicationContext)) {
                    Toast.makeText(applicationContext, R.string.audio_screen_overlay_permission, 0).show();
                    return;
                }
                C0205M.f659c = applicationContext;
                SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("FlutterSharedPreferences", 0);
                boolean z4 = sharedPreferences.getBoolean("flutter.feature_config_audio_screen_show_clock", true);
                boolean z5 = sharedPreferences.getBoolean("flutter.feature_config_audio_screen_show_player", true);
                boolean z6 = sharedPreferences.getBoolean("flutter.feature_config_audio_screen_hide_navbar", false);
                TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                Object systemService = ((!z6 || tapAccessibilityService == null) ? applicationContext : tapAccessibilityService).getSystemService("window");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                C0205M.f660d = (WindowManager) systemService;
                FrameLayout frameLayout = new FrameLayout(applicationContext);
                frameLayout.setBackgroundColor(-16777216);
                frameLayout.setAlpha(0.0f);
                int i6 = 1;
                frameLayout.setClickable(true);
                frameLayout.setFocusable(false);
                frameLayout.setFitsSystemWindows(false);
                frameLayout.setSystemUiVisibility(5894);
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 30) {
                    frameLayout.post(new RunnableC0181G(frameLayout, i6));
                }
                frameLayout.setOnTouchListener(new ViewOnTouchListenerC0161B(0, new GestureDetector(applicationContext, new C0201L())));
                if (z4) {
                    LinearLayout linearLayoutM43e = AbstractC0025a.m43e(applicationContext, 1, 1);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C0205M.m509c(applicationContext, 180.0f), -2, 49);
                    layoutParams.topMargin = C0205M.m509c(applicationContext, 62.0f);
                    linearLayoutM43e.setLayoutParams(layoutParams);
                    TextView textView = new TextView(applicationContext);
                    C0205M.f663g = textView;
                    textView.setTextColor(Color.argb(242, 255, 255, 255));
                    textView.setTextSize(2, 34.0f);
                    textView.setTypeface(Typeface.create("sans-serif-light", 0));
                    textView.setLetterSpacing(0.01f);
                    textView.setIncludeFontPadding(false);
                    textView.setMaxLines(1);
                    textView.setGravity(17);
                    textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    linearLayoutM43e.addView(textView);
                    TextView textView2 = new TextView(applicationContext);
                    C0205M.f664h = textView2;
                    textView2.setTextColor(Color.argb(168, 173, 198, 255));
                    textView2.setTextSize(2, 10.0f);
                    textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
                    textView2.setLetterSpacing(0.06f);
                    textView2.setIncludeFontPadding(false);
                    textView2.setGravity(17);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.topMargin = C0205M.m509c(applicationContext, 7.0f);
                    textView2.setLayoutParams(layoutParams2);
                    linearLayoutM43e.addView(textView2);
                    frameLayout.addView(linearLayoutM43e);
                }
                if (z5) {
                    int iMin = Math.min(applicationContext.getResources().getDisplayMetrics().widthPixels - C0205M.m509c(applicationContext, 48.0f), C0205M.m509c(applicationContext, 352.0f));
                    LinearLayout linearLayoutM43e2 = AbstractC0025a.m43e(applicationContext, 0, 16);
                    linearLayoutM43e2.setPadding(C0205M.m509c(applicationContext, 10.0f), C0205M.m509c(applicationContext, 9.0f), C0205M.m509c(applicationContext, 8.0f), C0205M.m509c(applicationContext, 9.0f));
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(Color.parseColor("#F0121317"));
                    gradientDrawable.setStroke(C0205M.m509c(applicationContext, 1.0f), Color.argb(40, 173, 198, 255));
                    gradientDrawable.setCornerRadius(C0205M.m509c(applicationContext, 14.0f));
                    linearLayoutM43e2.setBackground(gradientDrawable);
                    linearLayoutM43e2.setElevation(C0205M.m509c(applicationContext, 8.0f));
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iMin, -2, 81);
                    layoutParams3.bottomMargin = C0205M.m509c(applicationContext, 54.0f);
                    linearLayoutM43e2.setLayoutParams(layoutParams3);
                    ImageView imageView = new ImageView(applicationContext);
                    C0205M.f665i = imageView;
                    imageView.setImageResource(R.drawable.ic_play_pause);
                    int i8 = C0205M.f657a;
                    imageView.setImageTintList(ColorStateList.valueOf(i8));
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(Color.argb(28, 173, 198, 255));
                    gradientDrawable2.setCornerRadius(C0205M.m509c(applicationContext, 7.0f));
                    imageView.setBackground(gradientDrawable2);
                    imageView.setClipToOutline(true);
                    imageView.setOutlineProvider(new C0364w(1, applicationContext));
                    imageView.setPadding(C0205M.m509c(applicationContext, 8.0f), C0205M.m509c(applicationContext, 8.0f), C0205M.m509c(applicationContext, 8.0f), C0205M.m509c(applicationContext, 8.0f));
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(C0205M.m509c(applicationContext, 38.0f), C0205M.m509c(applicationContext, 38.0f));
                    layoutParams4.setMarginEnd(C0205M.m509c(applicationContext, 9.0f));
                    imageView.setLayoutParams(layoutParams4);
                    linearLayoutM43e2.addView(imageView);
                    LinearLayout linearLayout = new LinearLayout(applicationContext);
                    linearLayout.setOrientation(1);
                    linearLayout.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                    TextView textView3 = new TextView(applicationContext);
                    C0205M.f666j = textView3;
                    textView3.setTextColor(-1);
                    textView3.setTextSize(2, 11.0f);
                    textView3.setTypeface(Typeface.create("sans-serif-medium", 1));
                    textView3.setMaxLines(1);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    linearLayout.addView(textView3);
                    TextView textView4 = new TextView(applicationContext);
                    C0205M.f667k = textView4;
                    textView4.setTextColor(Color.parseColor("#9AA0A6"));
                    textView4.setTextSize(2, 9.0f);
                    textView4.setMaxLines(1);
                    textView4.setEllipsize(truncateAt);
                    linearLayout.addView(textView4);
                    LinearLayout linearLayout2 = new LinearLayout(applicationContext);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams5.topMargin = C0205M.m509c(applicationContext, 2.0f);
                    linearLayout2.setLayoutParams(layoutParams5);
                    SeekBar seekBar = new SeekBar(applicationContext);
                    C0205M.f668l = seekBar;
                    seekBar.setMax(1000);
                    seekBar.setSplitTrack(false);
                    int iArgb = Color.argb(38, 255, 255, 255);
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setCornerRadius(C0205M.m509c(applicationContext, 1.0f));
                    gradientDrawable3.setColor(iArgb);
                    gradientDrawable3.setSize(1, C0205M.m509c(applicationContext, 1.0f));
                    GradientDrawable gradientDrawable4 = new GradientDrawable();
                    gradientDrawable4.setCornerRadius(C0205M.m509c(applicationContext, 1.0f));
                    gradientDrawable4.setColor(i8);
                    gradientDrawable4.setSize(1, C0205M.m509c(applicationContext, 1.0f));
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable3, new ClipDrawable(gradientDrawable4, 8388611, 1)});
                    layerDrawable.setId(0, android.R.id.background);
                    layerDrawable.setId(1, android.R.id.progress);
                    layerDrawable.setLayerHeight(0, C0205M.m509c(applicationContext, 1.0f));
                    layerDrawable.setLayerHeight(1, C0205M.m509c(applicationContext, 1.0f));
                    layerDrawable.setLayerGravity(0, 16);
                    layerDrawable.setLayerGravity(1, 16);
                    seekBar.setProgressDrawable(layerDrawable);
                    GradientDrawable gradientDrawable5 = new GradientDrawable();
                    gradientDrawable5.setShape(1);
                    gradientDrawable5.setColor(i8);
                    gradientDrawable5.setSize(C0205M.m509c(applicationContext, 5.0f), C0205M.m509c(applicationContext, 5.0f));
                    seekBar.setThumb(gradientDrawable5);
                    seekBar.setThumbOffset(C0205M.m509c(applicationContext, 2.0f));
                    seekBar.setPadding(0, 0, 0, 0);
                    seekBar.setLayoutParams(new LinearLayout.LayoutParams(0, C0205M.m509c(applicationContext, 16.0f), 1.0f));
                    seekBar.setOnSeekBarChangeListener(new C0189I());
                    linearLayout2.addView(seekBar);
                    TextView textView5 = new TextView(applicationContext);
                    C0205M.f669m = textView5;
                    textView5.setTextColor(i8);
                    textView5.setTextSize(2, 7.5f);
                    textView5.setTypeface(Typeface.MONOSPACE);
                    textView5.setGravity(8388613);
                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(C0205M.m509c(applicationContext, 48.0f), -2);
                    layoutParams6.setMarginStart(C0205M.m509c(applicationContext, 4.0f));
                    textView5.setLayoutParams(layoutParams6);
                    linearLayout2.addView(textView5);
                    linearLayout.addView(linearLayout2);
                    linearLayoutM43e2.addView(linearLayout);
                    LinearLayout linearLayout3 = new LinearLayout(applicationContext);
                    linearLayout3.setOrientation(0);
                    linearLayout3.setGravity(17);
                    LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams7.setMarginStart(C0205M.m509c(applicationContext, 6.0f));
                    linearLayout3.setLayoutParams(layoutParams7);
                    ImageButton imageButtonM512f = C0205M.m512f(applicationContext, R.drawable.ic_prev, R.string.audio_screen_previous, new C0165C(0));
                    linearLayout3.addView(imageButtonM512f);
                    C0205M.f670n = imageButtonM512f;
                    ImageButton imageButtonM512f2 = C0205M.m512f(applicationContext, R.drawable.ic_audio_screen_play, R.string.audio_screen_play_pause, new C0165C(1));
                    linearLayout3.addView(imageButtonM512f2);
                    C0205M.f671o = imageButtonM512f2;
                    ImageButton imageButtonM512f3 = C0205M.m512f(applicationContext, R.drawable.ic_next, R.string.audio_screen_next, new C0165C(2));
                    linearLayout3.addView(imageButtonM512f3);
                    C0205M.f672p = imageButtonM512f3;
                    linearLayoutM43e2.addView(linearLayout3);
                    C0205M.m516j();
                    frameLayout.addView(linearLayoutM43e2);
                }
                WindowManager.LayoutParams layoutParams8 = new WindowManager.LayoutParams(-1, -1, (!z6 || tapAccessibilityService == null) ? 2038 : 2032, -1946156152, -1);
                layoutParams8.gravity = 8388659;
                if (i7 >= 30) {
                    layoutParams8.layoutInDisplayCutoutMode = 3;
                } else if (i7 >= 28) {
                    layoutParams8.layoutInDisplayCutoutMode = 1;
                }
                try {
                    WindowManager windowManager = C0205M.f660d;
                    if (windowManager != null) {
                        windowManager.addView(frameLayout, layoutParams8);
                    }
                    C0205M.f661e = frameLayout;
                    C0205M.f662f = false;
                    C0205M.m517k();
                    Handler handler = C0205M.f658b;
                    RunnableC0193J runnableC0193J = C0205M.f681y;
                    handler.removeCallbacks(runnableC0193J);
                    RunnableC0193J runnableC0193J2 = C0205M.f682z;
                    handler.removeCallbacks(runnableC0193J2);
                    if (z4) {
                        handler.post(runnableC0193J);
                    }
                    if (z5) {
                        handler.post(runnableC0193J2);
                    }
                    frameLayout.animate().alpha(1.0f).setDuration(220L).setInterpolator(new DecelerateInterpolator()).start();
                    return;
                } catch (Exception e2) {
                    Log.e("DroidLab.AudioScreen", "Unable to show Audio Screen", e2);
                    C0205M.m508b();
                    return;
                }
            case 1:
                if (AbstractC0225R0.m535k(context)) {
                    AbstractC0225R0.m537m(context);
                    return;
                }
                return;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ArrayList arrayList2 = AbstractC0225R0.f808b;
                if (AbstractC0225R0.m535k(context)) {
                    AbstractC0225R0.m536l(context);
                    return;
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                boolean z7 = true;
                AbstractC0225R0.f809c = true;
                int size = arrayList2.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList2.get(i9);
                    i9++;
                    C0214O0 c0214o0 = (C0214O0) obj;
                    c0214o0.f737d = z7;
                    AbstractC0225R0.m538n(c0214o0, context);
                    AbstractC0225R0.m529e(c0214o0);
                    z7 = true;
                }
                arrayList2.clear();
                return;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                if (!AbstractC0225R0.f809c) {
                    AbstractC0225R0.m536l(context);
                    return;
                } else {
                    AbstractC0225R0.f809c = false;
                    AbstractC0225R0.m537m(context);
                    return;
                }
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                ArrayList arrayList3 = AbstractC0225R0.f808b;
                AbstractC0225R0.f807a = (WindowManager) AbstractC0225R0.m534j(context).f7683i;
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("FlutterSharedPreferences", 0);
                String string = sharedPreferences2.getString("flutter.feature_config_floatpin_active_ids", "");
                if (string == null) {
                    string = "";
                }
                if (string.length() == 0) {
                    return;
                }
                for (String str2 : AbstractC0437g.m1026y0(string, new String[]{","}, 6)) {
                    if (arrayList3 == null || !arrayList3.isEmpty()) {
                        int size2 = arrayList3.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size2) {
                                Object obj2 = arrayList3.get(i10);
                                i10++;
                                if (AbstractC3284h.m5894a(((C0214O0) obj2).f734a, str2)) {
                                }
                            }
                        }
                    }
                    int iM533i = AbstractC0225R0.m533i(sharedPreferences2, "flutter.feature_config_floatpin_number_" + str2, 1);
                    String string2 = sharedPreferences2.getString("flutter.feature_config_floatpin_color_" + str2, "Amber");
                    String str3 = string2 == null ? "Amber" : string2;
                    boolean z8 = sharedPreferences2.getBoolean("flutter.feature_config_floatpin_collapsed_" + str2, false);
                    int iM533i2 = AbstractC0225R0.m533i(sharedPreferences2, AbstractC0025a.m58t("flutter.feature_config_floatpin_pos_x_", str2), AbstractC0225R0.m530f(context, 50.0f));
                    int iM533i3 = AbstractC0225R0.m533i(sharedPreferences2, AbstractC0025a.m58t("flutter.feature_config_floatpin_pos_y_", str2), AbstractC0225R0.m530f(context, 180.0f));
                    String string3 = sharedPreferences2.getString("flutter.feature_config_floatpin_text_" + str2, "");
                    String str4 = string3 == null ? "" : string3;
                    String string4 = sharedPreferences2.getString(AbstractC0025a.m58t("flutter.feature_config_floatpin_title_", str2), "FloatPin #" + iM533i);
                    if (string4 == null) {
                        string4 = AbstractC1489d.m2665o(iM533i, "FloatPin #");
                    }
                    C0214O0 c0214o1 = new C0214O0(str2, iM533i, str3, z8, iM533i2, iM533i3, str4, string4, AbstractC0225R0.m533i(sharedPreferences2, AbstractC0025a.m58t("flutter.feature_config_floatpin_width_", str2), AbstractC0225R0.m530f(context, 260.0f)), AbstractC0225R0.m533i(sharedPreferences2, AbstractC0025a.m58t("flutter.feature_config_floatpin_height_", str2), AbstractC0225R0.m530f(context, 240.0f)), sharedPreferences2.getBoolean("flutter.feature_config_floatpin_maximized_" + str2, false));
                    AbstractC0225R0.m526b(c0214o1, context);
                    arrayList3.add(c0214o1);
                }
                return;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                ArrayList arrayList4 = AbstractC0225R0.f808b;
                Object systemService2 = context.getSystemService("window");
                AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
                AbstractC0225R0.f807a = (WindowManager) systemService2;
                SharedPreferences sharedPreferences3 = context.getSharedPreferences("FlutterSharedPreferences", 0);
                String string5 = sharedPreferences3.getString("flutter.feature_config_floatpin_active_ids", "");
                if (string5 == null) {
                    string5 = "";
                }
                List<String> listM1026y0 = string5.length() == 0 ? C2357t.f8136i : AbstractC0437g.m1026y0(string5, new String[]{","}, 6);
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList4.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj3 = arrayList4.get(i11);
                    i11++;
                    if (!listM1026y0.contains(((C0214O0) obj3).f734a)) {
                        arrayList5.add(obj3);
                    }
                }
                int size4 = arrayList5.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList5.get(i12);
                    i12++;
                    C0214O0 c0214o2 = (C0214O0) obj4;
                    AbstractC0225R0.m529e(c0214o2);
                    arrayList4.remove(c0214o2);
                }
                for (String str5 : listM1026y0) {
                    if (str5.length() != 0) {
                        if (!arrayList4.isEmpty()) {
                            int size5 = arrayList4.size();
                            int i13 = 0;
                            while (true) {
                                if (i13 < size5) {
                                    Object obj5 = arrayList4.get(i13);
                                    i13++;
                                    if (AbstractC3284h.m5894a(((C0214O0) obj5).f734a, str5)) {
                                    }
                                }
                            }
                        }
                        int iM533i4 = AbstractC0225R0.m533i(sharedPreferences3, "flutter.feature_config_floatpin_number_".concat(str5), 1);
                        String string6 = sharedPreferences3.getString("flutter.feature_config_floatpin_color_".concat(str5), "Amber");
                        String str6 = string6 == null ? "Amber" : string6;
                        boolean z9 = sharedPreferences3.getBoolean("flutter.feature_config_floatpin_collapsed_".concat(str5), false);
                        int iM533i5 = AbstractC0225R0.m533i(sharedPreferences3, "flutter.feature_config_floatpin_pos_x_".concat(str5), AbstractC0225R0.m530f(context, 50.0f));
                        int iM533i6 = AbstractC0225R0.m533i(sharedPreferences3, "flutter.feature_config_floatpin_pos_y_".concat(str5), AbstractC0225R0.m530f(context, 180.0f));
                        String string7 = sharedPreferences3.getString("flutter.feature_config_floatpin_text_".concat(str5), "");
                        String str7 = string7 == null ? "" : string7;
                        String string8 = sharedPreferences3.getString("flutter.feature_config_floatpin_title_".concat(str5), "FloatPin #" + iM533i4);
                        if (string8 == null) {
                            string8 = AbstractC1489d.m2665o(iM533i4, "FloatPin #");
                        }
                        C0214O0 c0214o3 = new C0214O0(str5, iM533i4, str6, z9, iM533i5, iM533i6, str7, string8, AbstractC0225R0.m533i(sharedPreferences3, "flutter.feature_config_floatpin_width_".concat(str5), AbstractC0225R0.m530f(context, 260.0f)), AbstractC0225R0.m533i(sharedPreferences3, "flutter.feature_config_floatpin_height_".concat(str5), AbstractC0225R0.m530f(context, 240.0f)), sharedPreferences3.getBoolean("flutter.feature_config_floatpin_maximized_".concat(str5), false));
                        AbstractC0225R0.m526b(c0214o3, context);
                        arrayList4.add(c0214o3);
                    }
                }
                boolean zM535k = AbstractC0225R0.m535k(context);
                int size6 = arrayList4.size();
                int i14 = 0;
                while (i14 < size6) {
                    int i15 = i14 + 1;
                    C0214O0 c0214o4 = (C0214O0) arrayList4.get(i14);
                    C0210N0 c0210n0 = c0214o4.f745l;
                    int i16 = c0214o4.f735b;
                    String str8 = c0214o4.f734a;
                    WindowManager windowManager2 = AbstractC0225R0.f807a;
                    if (c0210n0 == null || windowManager2 == null) {
                        arrayList = arrayList4;
                    } else {
                        ViewGroup.LayoutParams layoutParams9 = c0210n0.getLayoutParams();
                        WindowManager.LayoutParams layoutParams10 = layoutParams9 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams9 : null;
                        if (layoutParams10 != null) {
                            int i17 = c0214o4.f737d ? 8 : 0;
                            arrayList = arrayList4;
                            int i18 = i17 | 288;
                            if (zM535k) {
                                i18 = i17 | 524576;
                            }
                            if (layoutParams10.flags != i18) {
                                layoutParams10.flags = i18;
                                try {
                                    windowManager2.updateViewLayout(c0210n0, layoutParams10);
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                            }
                        } else {
                            arrayList = arrayList4;
                        }
                    }
                    String string9 = sharedPreferences3.getString("flutter.feature_config_floatpin_text_" + str8, "");
                    if (string9 == null) {
                        string9 = "";
                    }
                    String string10 = sharedPreferences3.getString(AbstractC0025a.m58t("flutter.feature_config_floatpin_title_", str8), "FloatPin #" + i16);
                    if (string10 == null) {
                        string10 = AbstractC1489d.m2665o(i16, "FloatPin #");
                    }
                    c0214o4.f740g = string9;
                    AbstractC3284h.m5898e(string10, "<set-?>");
                    c0214o4.f741h = string10;
                    if (!c0214o4.f737d) {
                        EditText editText = c0214o4.f751r;
                        if (editText != null && !AbstractC3284h.m5894a(editText.getText().toString(), string9)) {
                            editText.setText(string9);
                        }
                        EditText editText2 = c0214o4.f752s;
                        if (editText2 != null && !AbstractC3284h.m5894a(editText2.getText().toString(), string10)) {
                            editText2.setText(string10);
                        }
                    }
                    i14 = i15;
                    arrayList4 = arrayList;
                    break;
                }
                return;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                AbstractC0225R0.f807a = (WindowManager) AbstractC0225R0.m534j(context).f7683i;
                SharedPreferences sharedPreferences4 = context.getSharedPreferences("FlutterSharedPreferences", 0);
                String string11 = sharedPreferences4.getString("flutter.feature_config_floatpin_active_ids", "");
                str = string11 != null ? string11 : "";
                ArrayList arrayList6 = str.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(str, new String[]{","}, 6));
                String strValueOf = String.valueOf(System.currentTimeMillis());
                arrayList6.add(strValueOf);
                sharedPreferences4.edit().putString("flutter.feature_config_floatpin_active_ids", AbstractC2349l.m4551W(arrayList6, ",", null, null, null, 62)).apply();
                int iM533i7 = AbstractC0225R0.m533i(sharedPreferences4, "flutter.feature_config_floatpin_counter", 0) + 1;
                sharedPreferences4.edit().putLong("flutter.feature_config_floatpin_counter", iM533i7).apply();
                List listM4531m0 = AbstractC2348k.m4531m0(new String[]{"Mint", "Lavender", "Sky", "Amber"});
                AbstractC3497a abstractC3497a = AbstractC3500d.f11821i;
                if (listM4531m0.isEmpty()) {
                    throw new NoSuchElementException("Collection is empty.");
                }
                String str9 = (String) listM4531m0.get(AbstractC3500d.f11821i.mo6125e(listM4531m0.size()));
                ArrayList arrayList7 = AbstractC0225R0.f808b;
                int iM530f = (AbstractC0225R0.m530f(context, 30.0f) * arrayList7.size()) % AbstractC0225R0.m530f(context, 150.0f);
                C0214O0 c0214o5 = new C0214O0(strValueOf, iM533i7, str9, false, AbstractC0225R0.m530f(context, 40.0f) + iM530f, AbstractC0225R0.m530f(context, 100.0f) + iM530f, "", AbstractC1489d.m2665o(iM533i7, "FloatPin #"), AbstractC0225R0.m530f(context, 260.0f), AbstractC0225R0.m530f(context, 240.0f), false);
                AbstractC0225R0.m538n(c0214o5, context);
                AbstractC0225R0.m526b(c0214o5, context);
                arrayList7.add(c0214o5);
                MainActivity mainActivity = MainActivity.f6823T;
                AbstractC0388i.m913L();
                return;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                ArrayList arrayList8 = AbstractC0262a1.f1032b;
                if (AbstractC0262a1.m616k(context)) {
                    AbstractC0262a1.m619n(context);
                    return;
                }
                if (arrayList8.isEmpty()) {
                    return;
                }
                boolean z10 = true;
                AbstractC0262a1.f1033c = true;
                int size7 = arrayList8.size();
                int i19 = 0;
                while (i19 < size7) {
                    Object obj6 = arrayList8.get(i19);
                    i19++;
                    C0249X0 c0249x0 = (C0249X0) obj6;
                    c0249x0.f970d = z10;
                    AbstractC0262a1.m621p(context, c0249x0);
                    AbstractC0262a1.m611f(c0249x0);
                    z10 = true;
                }
                arrayList8.clear();
                AbstractC0262a1.m618m();
                return;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                if (!AbstractC0262a1.f1033c) {
                    AbstractC0262a1.m619n(context);
                    return;
                } else {
                    AbstractC0262a1.f1033c = false;
                    AbstractC0262a1.m620o(context);
                    return;
                }
            case 9:
                if (AbstractC0262a1.m616k(context)) {
                    AbstractC0262a1.m620o(context);
                    return;
                }
                return;
            case 10:
                ArrayList arrayList9 = AbstractC0262a1.f1032b;
                C2239f c2239fM615j = AbstractC0262a1.m615j(context);
                WindowManager windowManager3 = (WindowManager) c2239fM615j.f7683i;
                ((Number) c2239fM615j.f7684j).intValue();
                AbstractC0262a1.f1031a = windowManager3;
                SharedPreferences sharedPreferences5 = context.getSharedPreferences("FlutterSharedPreferences", 0);
                String string12 = sharedPreferences5.getString("flutter.feature_config_floatweb_active_ids", "");
                str = string12 != null ? string12 : "";
                List<String> listM1026y1 = str.length() == 0 ? C2357t.f8136i : AbstractC0437g.m1026y0(str, new String[]{","}, 6);
                ArrayList arrayList10 = new ArrayList();
                int size8 = arrayList9.size();
                int i20 = 0;
                while (i20 < size8) {
                    Object obj7 = arrayList9.get(i20);
                    i20++;
                    if (!listM1026y1.contains(((C0249X0) obj7).f967a)) {
                        arrayList10.add(obj7);
                    }
                }
                int size9 = arrayList10.size();
                int i21 = 0;
                while (i21 < size9) {
                    Object obj8 = arrayList10.get(i21);
                    i21++;
                    C0249X0 c0249x1 = (C0249X0) obj8;
                    AbstractC0262a1.m611f(c0249x1);
                    arrayList9.remove(c0249x1);
                }
                for (String str10 : listM1026y1) {
                    if (!arrayList9.isEmpty()) {
                        int size10 = arrayList9.size();
                        int i22 = 0;
                        while (true) {
                            if (i22 < size10) {
                                Object obj9 = arrayList9.get(i22);
                                i22++;
                                if (AbstractC3284h.m5894a(((C0249X0) obj9).f967a, str10)) {
                                }
                            }
                        }
                    }
                    String string13 = sharedPreferences5.getString("flutter.feature_config_floatweb_url_" + str10, "https://google.com");
                    String str11 = string13 == null ? "https://google.com" : string13;
                    String string14 = sharedPreferences5.getString("flutter.feature_config_floatweb_title_" + str10, "FloatWeb");
                    String str12 = string14 == null ? "FloatWeb" : string14;
                    C0249X0 c0249x2 = new C0249X0(str10, str11, str12, sharedPreferences5.getBoolean("flutter.feature_config_floatweb_collapsed_" + str10, false), AbstractC0262a1.m613h(sharedPreferences5, AbstractC0025a.m58t("flutter.feature_config_floatweb_pos_x_", str10), AbstractC0262a1.m612g(context, 35.0f)), AbstractC0262a1.m613h(sharedPreferences5, AbstractC0025a.m58t("flutter.feature_config_floatweb_pos_y_", str10), AbstractC0262a1.m612g(context, 90.0f)), AbstractC0262a1.m613h(sharedPreferences5, AbstractC0025a.m58t("flutter.feature_config_floatweb_width_", str10), AbstractC0262a1.m612g(context, 320.0f)), AbstractC0262a1.m613h(sharedPreferences5, AbstractC0025a.m58t("flutter.feature_config_floatweb_height_", str10), AbstractC0262a1.m612g(context, 460.0f)), sharedPreferences5.getFloat("flutter.feature_config_floatweb_opacity_" + str10, 1.0f), sharedPreferences5.getBoolean("flutter.feature_config_floatweb_desktop_" + str10, false), sharedPreferences5.getBoolean("flutter.feature_config_floatweb_maximized_" + str10, false));
                    AbstractC0262a1.m607b(context, c0249x2);
                    arrayList9.add(c0249x2);
                }
                boolean zM616k = AbstractC0262a1.m616k(context);
                int size11 = arrayList9.size();
                int i23 = 0;
                while (i23 < size11) {
                    int i24 = i23 + 1;
                    C0249X0 c0249x3 = (C0249X0) arrayList9.get(i23);
                    C0245W0 c0245w0 = c0249x3.f978l;
                    if (c0245w0 != null) {
                        ViewGroup.LayoutParams layoutParams11 = c0245w0.getLayoutParams();
                        WindowManager.LayoutParams layoutParams12 = layoutParams11 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams11 : null;
                        if (layoutParams12 != null) {
                            int i25 = c0249x3.f970d ? 8 : 0;
                            int i26 = i25 | 288;
                            if (zM616k) {
                                i26 = i25 | 524576;
                            }
                            if (layoutParams12.flags != i26) {
                                layoutParams12.flags = i26;
                                try {
                                    windowManager3.updateViewLayout(c0245w0, layoutParams12);
                                } catch (Exception e5) {
                                    e5.printStackTrace();
                                }
                            }
                        }
                        if (!c0249x3.f970d) {
                            try {
                                LinearLayout linearLayoutM608c = AbstractC0262a1.m608c(context, c0249x3);
                                c0245w0.removeAllViews();
                                c0245w0.addView(linearLayoutM608c);
                            } catch (Exception e6) {
                                AbstractC0025a.m60v("Error refreshing full card view: ", e6.getMessage(), "FloatWebManager");
                            }
                        }
                        break;
                    }
                    i23 = i24;
                }
                AbstractC0262a1.m618m();
                return;
            case 11:
                ArrayList arrayList11 = AbstractC0262a1.f1032b;
                AbstractC0262a1.f1031a = (WindowManager) AbstractC0262a1.m615j(context).f7683i;
                SharedPreferences sharedPreferences6 = context.getSharedPreferences("FlutterSharedPreferences", 0);
                String string15 = sharedPreferences6.getString("flutter.feature_config_floatweb_active_ids", "");
                str = string15 != null ? string15 : "";
                if (str.length() == 0) {
                    return;
                }
                for (String str13 : AbstractC0437g.m1026y0(str, new String[]{","}, 6)) {
                    if (arrayList11 == null || !arrayList11.isEmpty()) {
                        int size12 = arrayList11.size();
                        int i27 = 0;
                        while (true) {
                            if (i27 < size12) {
                                Object obj10 = arrayList11.get(i27);
                                i27++;
                                if (AbstractC3284h.m5894a(((C0249X0) obj10).f967a, str13)) {
                                }
                            }
                        }
                    }
                    String string16 = sharedPreferences6.getString("flutter.feature_config_floatweb_url_" + str13, "https://google.com");
                    String str14 = string16 == null ? "https://google.com" : string16;
                    String string17 = sharedPreferences6.getString("flutter.feature_config_floatweb_title_" + str13, "FloatWeb");
                    String str15 = string17 == null ? "FloatWeb" : string17;
                    C0249X0 c0249x4 = new C0249X0(str13, str14, str15, sharedPreferences6.getBoolean("flutter.feature_config_floatweb_collapsed_" + str13, false), AbstractC0262a1.m613h(sharedPreferences6, AbstractC0025a.m58t("flutter.feature_config_floatweb_pos_x_", str13), AbstractC0262a1.m612g(context, 35.0f)), AbstractC0262a1.m613h(sharedPreferences6, AbstractC0025a.m58t("flutter.feature_config_floatweb_pos_y_", str13), AbstractC0262a1.m612g(context, 90.0f)), AbstractC0262a1.m613h(sharedPreferences6, AbstractC0025a.m58t("flutter.feature_config_floatweb_width_", str13), AbstractC0262a1.m612g(context, 320.0f)), AbstractC0262a1.m613h(sharedPreferences6, AbstractC0025a.m58t("flutter.feature_config_floatweb_height_", str13), AbstractC0262a1.m612g(context, 460.0f)), sharedPreferences6.getFloat("flutter.feature_config_floatweb_opacity_" + str13, 1.0f), sharedPreferences6.getBoolean("flutter.feature_config_floatweb_desktop_" + str13, false), sharedPreferences6.getBoolean("flutter.feature_config_floatweb_maximized_" + str13, false));
                    AbstractC0262a1.m607b(context, c0249x4);
                    arrayList11.add(c0249x4);
                }
                AbstractC0262a1.m618m();
                return;
            case 12:
                AppWidgetHost appWidgetHost = C0337p1.f1581a;
                if (C0337p1.m734A(context)) {
                    C0337p1.f1587g = false;
                    C0337p1.m759g();
                    return;
                } else {
                    if (C0337p1.f1587g) {
                        C0337p1.f1587g = false;
                        C0337p1.m742I(context, true);
                        return;
                    }
                    return;
                }
            case 13:
                ArrayList arrayList12 = C0337p1.f1583c;
                AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
                if (C0337p1.m734A(context)) {
                    String strM768p = C0337p1.m768p(context, "floatwidget_lockscreen_target", "all");
                    if (!strM768p.equals("all") && !AbstractC0437g.m1019r0(strM768p)) {
                        List listM739F = C0337p1.m739F(context, strM768p);
                        if (!listM739F.isEmpty()) {
                            ArrayList arrayList13 = new ArrayList(AbstractC2351n.m4598J(arrayList12));
                            int size13 = arrayList12.size();
                            int i28 = 0;
                            while (i28 < size13) {
                                Object obj11 = arrayList12.get(i28);
                                i28++;
                                arrayList13.add(((C0307j1) obj11).f1290a);
                            }
                            Set setM4562h0 = AbstractC2349l.m4562h0(arrayList13);
                            if (!listM739F.isEmpty()) {
                                Iterator it2 = listM739F.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        String str16 = (String) it2.next();
                                        if (!setM4562h0.contains(str16)) {
                                            if (!arrayList12.isEmpty()) {
                                                int size14 = arrayList12.size();
                                                int i29 = 0;
                                                while (true) {
                                                    if (i29 < size14) {
                                                        Object obj12 = arrayList12.get(i29);
                                                        i29++;
                                                        if (AbstractC3284h.m5894a(String.valueOf(((C0307j1) obj12).f1291b), str16)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (arrayList12.isEmpty()) {
                                    }
                                    it = listM739F.iterator();
                                    while (it.hasNext()) {
                                        C0337p1.m740G(context, (String) it.next(), false);
                                    }
                                }
                            } else if (arrayList12.isEmpty()) {
                                it = listM739F.iterator();
                                while (it.hasNext()) {
                                    C0337p1.m740G(context, (String) it.next(), false);
                                }
                            }
                        }
                    } else if (arrayList12.isEmpty()) {
                        C0337p1.m742I(context, false);
                    }
                    C2239f c2239fM773u = C0337p1.m773u(context);
                    WindowManager windowManager4 = (WindowManager) c2239fM773u.f7683i;
                    int iIntValue = ((Number) c2239fM773u.f7684j).intValue();
                    Iterator it3 = new ArrayList(arrayList12).iterator();
                    AbstractC3284h.m5897d(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        C0307j1 c0307j1 = (C0307j1) it3.next();
                        WindowManager.LayoutParams layoutParams13 = c0307j1.f1311v;
                        C0312k1 c0312k1 = c0307j1.f1308s;
                        if (layoutParams13 != null && c0312k1 != null) {
                            int i30 = layoutParams13.flags;
                            int i31 = i30 | 524576;
                            if (i30 != i31) {
                                layoutParams13.flags = i31;
                            }
                            if (layoutParams13.type != iIntValue) {
                                C0337p1.m761i(context, c0307j1);
                                C0337p1.m740G(context, c0307j1.f1290a, false);
                            } else {
                                try {
                                    windowManager4.updateViewLayout(c0312k1, layoutParams13);
                                    break;
                                } catch (Exception unused) {
                                }
                            }
                        }
                        FrameLayout frameLayout2 = c0307j1.f1309t;
                        if (frameLayout2 != null) {
                            frameLayout2.setAlpha(1.0f);
                        }
                        AppWidgetHostView appWidgetHostView = c0307j1.f1307r;
                        if (appWidgetHostView != null) {
                            appWidgetHostView.setAlpha(1.0f);
                        }
                        WindowManager.LayoutParams layoutParams14 = c0307j1.f1313x;
                        FrameLayout frameLayout3 = c0307j1.f1312w;
                        if (layoutParams14 != null && frameLayout3 != null) {
                            int i32 = layoutParams14.flags;
                            int i33 = i32 | 524576;
                            if (i32 != i33) {
                                layoutParams14.flags = i33;
                            }
                            try {
                                windowManager4.updateViewLayout(frameLayout3, layoutParams14);
                            } catch (Exception unused2) {
                            }
                        }
                    }
                    return;
                }
                return;
            case 14:
                m464a();
                return;
            case 15:
                m465b();
                return;
            case 16:
                m466c();
                return;
            case 17:
                m467d();
                return;
            case 18:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC0185H(context, 19));
                return;
            default:
                AbstractC3264e.m5877s(context, new ExecutorC3262c(), AbstractC3264e.f11112a, false);
                return;
        }
    }

    public /* synthetic */ RunnableC0185H(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f536i = 17;
        this.f537j = context;
    }
}
