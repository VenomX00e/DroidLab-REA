package p069O2;

import android.app.Activity;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.view.textservice.TextServicesManager;
import android.window.OnBackInvokedCallback;
import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.C1785y;
import androidx.lifecycle.EnumC1774n;
import androidx.lifecycle.InterfaceC1783w;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.widget.HomescreenWidgetProvider;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.C2255h;
import io.flutter.plugin.editing.C2268j;
import io.flutter.plugin.editing.SpellCheckerSessionSpellCheckerSessionListenerC2265g;
import io.flutter.plugin.platform.AbstractC2274f;
import io.flutter.plugin.platform.AbstractC2284p;
import io.flutter.plugin.platform.C2272d;
import io.flutter.plugin.platform.C2276h;
import io.flutter.plugin.platform.C2277i;
import io.flutter.view.C2294i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p013C2.C0099Z;
import p058M0.C1066q;
import p068O1.C1134M;
import p074P2.C1234c;
import p074P2.C1235d;
import p074P2.C1237f;
import p074P2.C1238g;
import p074P2.C1239h;
import p078Q2.C1267a;
import p078Q2.C1268b;
import p079R.C1305w;
import p080R0.AbstractC1312d;
import p090T2.C1397d;
import p106Y2.C1486a;
import p106Y2.C1487b;
import p106Y2.C1488c;
import p106Y2.C1496k;
import p106Y2.C1497l;
import p106Y2.C1498m;
import p110Z2.C1522a;
import p110Z2.C1530i;
import p110Z2.InterfaceC1528g;
import p110Z2.InterfaceC1535n;
import p142g3.AbstractC2133a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: O2.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC1166c extends Activity implements InterfaceC1168e, InterfaceC1783w {

    /* JADX INFO: renamed from: m */
    public static final int f4341m = View.generateViewId();

    /* JADX INFO: renamed from: i */
    public boolean f4342i = false;

    /* JADX INFO: renamed from: j */
    public C1169f f4343j;

    /* JADX INFO: renamed from: k */
    public final C1785y f4344k;

    /* JADX INFO: renamed from: l */
    public final OnBackInvokedCallback f4345l;

    public AbstractActivityC1166c() {
        int i4 = Build.VERSION.SDK_INT;
        this.f4345l = i4 < 33 ? null : i4 >= 34 ? new C1165b(this) : new C1066q(2, this);
        this.f4344k = new C1785y(this);
    }

    /* JADX INFO: renamed from: b */
    public final String m2095b() {
        String dataString;
        if ((getApplicationInfo().flags & 2) == 0 || !"android.intent.action.RUN".equals(getIntent().getAction()) || (dataString = getIntent().getDataString()) == null) {
            return null;
        }
        return dataString;
    }

    /* JADX INFO: renamed from: c */
    public final String m2096c() {
        return getIntent().getStringExtra("cached_engine_id");
    }

    /* JADX INFO: renamed from: d */
    public final String m2097d() {
        if (getIntent().hasExtra("dart_entrypoint")) {
            return getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle bundleM2099f = m2099f();
            String string = bundleM2099f != null ? bundleM2099f.getString("io.flutter.Entrypoint") : null;
            return string != null ? string : "main";
        } catch (PackageManager.NameNotFoundException unused) {
            return "main";
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m2098e() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle bundleM2099f = m2099f();
            if (bundleM2099f != null) {
                return bundleM2099f.getString("io.flutter.InitialRoute");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final Bundle m2099f() {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    /* JADX INFO: renamed from: g */
    public final void m2100g(boolean z4) {
        if (z4 && !this.f4342i) {
            if (Build.VERSION.SDK_INT >= 33) {
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f4345l);
                this.f4342i = true;
                return;
            }
            return;
        }
        if (z4 || !this.f4342i || Build.VERSION.SDK_INT < 33) {
            return;
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f4345l);
        this.f4342i = false;
    }

    @Override // androidx.lifecycle.InterfaceC1783w
    public final AbstractC1776p getLifecycle() {
        return this.f4344k;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m2101h() {
        boolean booleanExtra = getIntent().getBooleanExtra("destroy_engine_with_activity", false);
        return (m2096c() != null || this.f4343j.f4353f) ? booleanExtra : getIntent().getBooleanExtra("destroy_engine_with_activity", true);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m2102i() {
        if (getIntent().hasExtra("enable_state_restoration")) {
            return getIntent().getBooleanExtra("enable_state_restoration", false);
        }
        return m2096c() == null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m2103j(String str) {
        C1169f c1169f = this.f4343j;
        if (c1169f == null) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after release.");
            return false;
        }
        if (c1169f.f4355h) {
            return true;
        }
        Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after detach.");
        return false;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i4, int i5, Intent intent) {
        if (m2103j("onActivityResult")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            if (c1169f.f4349b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Objects.toString(intent);
            C1134M c1134m = c1169f.f4349b.f4513d;
            if (!c1134m.m2047f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
                return;
            }
            AbstractC2133a.m4323b("FlutterEngineConnectionRegistry#onActivityResult");
            try {
                ((C1235d) c1134m.f4201g).m2242h(i4, i5, intent);
                Trace.endSection();
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (m2103j("onBackPressed")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c != null) {
                c1234c.f4518i.f5173a.m2770a("popRoute", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:181:0x0484  */
    /* JADX WARN: Code duplicated, block: B:184:0x048b  */
    /* JADX WARN: Code duplicated, block: B:191:0x0532  */
    /* JADX WARN: Code duplicated, block: B:194:0x0538  */
    /* JADX WARN: Code duplicated, block: B:196:0x053d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0593 A[LOOP:0: B:198:0x058d->B:200:0x0593, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:206:0x05ae A[LOOP:1: B:202:0x05a2->B:206:0x05ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:211:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:214:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:216:0x05d7 A[LOOP:2: B:212:0x05cb->B:216:0x05d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:221:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:223:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:225:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:231:0x0626  */
    /* JADX WARN: Code duplicated, block: B:233:0x0633  */
    /* JADX WARN: Code duplicated, block: B:235:0x0640  */
    /* JADX WARN: Code duplicated, block: B:257:0x05b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x05df A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v15, types: [android.view.View, io.flutter.embedding.engine.renderer.k] */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        byte[] byteArray;
        C2255h c2255h;
        boolean zIsEnabled;
        C2277i c2277i;
        SparseArray sparseArray;
        SparseArray sparseArray2;
        SparseArray sparseArray3;
        int i4;
        int i5;
        C2276h c2276h;
        SparseArray sparseArray4;
        SparseArray sparseArray5;
        int i6;
        Iterator it;
        boolean z4;
        int i7;
        try {
            Bundle bundleM2099f = m2099f();
            if (bundleM2099f != null && (i7 = bundleM2099f.getInt("io.flutter.embedding.android.NormalTheme", -1)) != -1) {
                setTheme(i7);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("FlutterActivity", "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme.");
        }
        super.onCreate(bundle);
        if (bundle != null) {
            m2100g(bundle.getBoolean("enableOnBackInvokedCallbackState"));
        }
        C1169f c1169f = new C1169f(this);
        this.f4343j = c1169f;
        c1169f.m2108c();
        if (c1169f.f4349b == null) {
            String strM2096c = c1169f.f4348a.m2096c();
            if (strM2096c != null) {
                if (C1239h.f4550c == null) {
                    C1239h.f4550c = new C1239h(1);
                }
                C1234c c1234c = (C1234c) C1239h.f4550c.f4551a.get(strM2096c);
                c1169f.f4349b = c1234c;
                c1169f.f4353f = true;
                if (c1234c == null) {
                    throw new IllegalStateException(AbstractC0025a.m48j("The requested cached FlutterEngine did not exist in the FlutterEngineCache: '", strM2096c, "'"));
                }
            } else {
                c1169f.f4348a.getClass();
                c1169f.f4349b = null;
                String stringExtra = c1169f.f4348a.getIntent().getStringExtra("cached_engine_group_id");
                if (stringExtra != null) {
                    if (C1239h.f4549b == null) {
                        synchronized (C1239h.class) {
                            try {
                                if (C1239h.f4549b == null) {
                                    C1239h.f4549b = new C1239h(0);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    C1238g c1238g = (C1238g) C1239h.f4549b.f4551a.get(stringExtra);
                    if (c1238g == null) {
                        throw new IllegalStateException(AbstractC0025a.m48j("The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: '", stringExtra, "'"));
                    }
                    AbstractActivityC1166c abstractActivityC1166c = c1169f.f4348a;
                    abstractActivityC1166c.getClass();
                    C1237f c1237f = new C1237f(abstractActivityC1166c);
                    c1169f.m2106a(c1237f);
                    c1169f.f4349b = c1238g.m2243a(c1237f);
                    c1169f.f4353f = false;
                } else {
                    AbstractActivityC1166c abstractActivityC1166c2 = c1169f.f4348a;
                    abstractActivityC1166c2.getClass();
                    Intent intent = c1169f.f4348a.getIntent();
                    ArrayList arrayList = new ArrayList();
                    if (intent.getBooleanExtra("trace-startup", false)) {
                        arrayList.add("--trace-startup");
                    }
                    if (intent.getBooleanExtra("start-paused", false)) {
                        arrayList.add("--start-paused");
                    }
                    int intExtra = intent.getIntExtra("vm-service-port", 0);
                    if (intExtra > 0) {
                        arrayList.add("--vm-service-port=" + Integer.toString(intExtra));
                    }
                    if (intent.getBooleanExtra("disable-service-auth-codes", false)) {
                        arrayList.add("--disable-service-auth-codes");
                    }
                    if (intent.getBooleanExtra("endless-trace-buffer", false)) {
                        arrayList.add("--endless-trace-buffer");
                    }
                    if (intent.getBooleanExtra("use-test-fonts", false)) {
                        arrayList.add("--use-test-fonts");
                    }
                    if (intent.getBooleanExtra("enable-dart-profiling", false)) {
                        arrayList.add("--enable-dart-profiling");
                    }
                    if (intent.getBooleanExtra("profile-startup", false)) {
                        arrayList.add("--profile-startup");
                    }
                    if (intent.getBooleanExtra("enable-software-rendering", false)) {
                        arrayList.add("--enable-software-rendering");
                    }
                    if (intent.getBooleanExtra("skia-deterministic-rendering", false)) {
                        arrayList.add("--skia-deterministic-rendering");
                    }
                    if (intent.getBooleanExtra("trace-skia", false)) {
                        arrayList.add("--trace-skia");
                    }
                    String stringExtra2 = intent.getStringExtra("trace-skia-allowlist");
                    if (stringExtra2 != null) {
                        arrayList.add("--trace-skia-allowlist=".concat(stringExtra2));
                    }
                    if (intent.getBooleanExtra("trace-systrace", false)) {
                        arrayList.add("--trace-systrace");
                    }
                    if (intent.hasExtra("trace-to-file")) {
                        arrayList.add("--trace-to-file=" + intent.getStringExtra("trace-to-file"));
                    }
                    if (intent.hasExtra("profile-microtasks")) {
                        arrayList.add("--profile-microtasks");
                    }
                    if (intent.hasExtra("enable-impeller")) {
                        if (intent.getBooleanExtra("enable-impeller", false)) {
                            arrayList.add("--enable-impeller=true");
                        } else {
                            arrayList.add("--enable-impeller=false");
                        }
                    }
                    if (intent.getBooleanExtra("enable-vulkan-validation", false)) {
                        arrayList.add("--enable-vulkan-validation");
                    }
                    if (intent.getBooleanExtra("dump-skp-on-shader-compilation", false)) {
                        arrayList.add("--dump-skp-on-shader-compilation");
                    }
                    if (intent.getBooleanExtra("cache-sksl", false)) {
                        arrayList.add("--cache-sksl");
                    }
                    if (intent.getBooleanExtra("purge-persistent-cache", false)) {
                        arrayList.add("--purge-persistent-cache");
                    }
                    if (intent.getBooleanExtra("verbose-logging", false)) {
                        arrayList.add("--verbose-logging");
                    }
                    if (intent.hasExtra("dart-flags")) {
                        arrayList.add("--dart-flags=" + intent.getStringExtra("dart-flags"));
                    }
                    HashSet hashSet = new HashSet(arrayList);
                    C1238g c1238g2 = new C1238g(abstractActivityC1166c2, (String[]) hashSet.toArray(new String[hashSet.size()]));
                    AbstractActivityC1166c abstractActivityC1166c3 = c1169f.f4348a;
                    abstractActivityC1166c3.getClass();
                    C1237f c1237f2 = new C1237f(abstractActivityC1166c3);
                    c1237f2.f4546e = false;
                    c1237f2.f4547f = c1169f.f4348a.m2102i();
                    c1169f.m2106a(c1237f2);
                    c1169f.f4349b = c1238g2.m2243a(c1237f2);
                    c1169f.f4353f = false;
                }
            }
        }
        c1169f.f4348a.getClass();
        C1134M c1134m = c1169f.f4349b.f4513d;
        C1785y c1785y = c1169f.f4348a.f4344k;
        c1134m.getClass();
        AbstractC2133a.m4323b("FlutterEngineConnectionRegistry#attachToActivity");
        try {
            C1169f c1169f2 = (C1169f) c1134m.f4200f;
            if (c1169f2 != null) {
                c1169f2.m2107b();
            }
            c1134m.m2046e();
            c1134m.f4200f = c1169f;
            AbstractActivityC1166c abstractActivityC1166c4 = c1169f.f4348a;
            abstractActivityC1166c4.getClass();
            c1134m.m2043b(abstractActivityC1166c4, c1785y);
            Trace.endSection();
            AbstractActivityC1166c abstractActivityC1166c5 = c1169f.f4348a;
            abstractActivityC1166c5.getClass();
            AbstractActivityC1166c abstractActivityC1166c6 = c1169f.f4348a;
            C1234c c1234c2 = c1169f.f4349b;
            abstractActivityC1166c6.getClass();
            c1169f.f4351d = new C2272d(abstractActivityC1166c6, c1234c2.f4521l, abstractActivityC1166c6);
            AbstractActivityC1166c abstractActivityC1166c7 = c1169f.f4348a;
            C1234c c1234c3 = c1169f.f4349b;
            abstractActivityC1166c7.getClass();
            int i8 = f4341m;
            C1496k c1496k = c1234c3.f4523n;
            C1305w c1305w = new C1305w();
            c1305w.f4742b = abstractActivityC1166c5;
            c1305w.f4741a = i8;
            c1305w.f4743c = c1496k;
            c1496k.f5212j = c1305w;
            c1169f.f4352e = c1305w;
            AbstractActivityC1166c abstractActivityC1166c8 = c1169f.f4348a;
            C1234c c1234c4 = c1169f.f4349b;
            final MainActivity mainActivity = (MainActivity) abstractActivityC1166c8;
            mainActivity.getClass();
            AbstractC3284h.m5898e(c1234c4, "flutterEngine");
            C1268b c1268b = c1234c4.f4512c;
            if (!mainActivity.f4343j.f4353f) {
                AbstractC1312d.m2363I(c1234c4);
            }
            MainActivity.f6823T = mainActivity;
            C1530i c1530i = new C1530i((InterfaceC1528g) c1268b.f4609m, mainActivity.f6852q);
            mainActivity.f6858w = c1530i;
            final int i9 = 0;
            c1530i.m2772c(new InterfaceC1535n() { // from class: C2.B
                @Override // p110Z2.InterfaceC1535n
                /* JADX INFO: renamed from: f */
                public final void mo18f(C1522a c1522a, C1497l c1497l) {
                    String str;
                    int i10 = i9;
                    MainActivity mainActivity2 = mainActivity;
                    switch (i10) {
                        case 0:
                            MainActivity.m4120k(mainActivity2, c1522a, c1497l);
                            break;
                        default:
                            MainActivity mainActivity3 = MainActivity.f6823T;
                            AbstractC3284h.m5898e(c1522a, "call");
                            String str2 = (String) c1522a.f5312j;
                            if (str2 != null) {
                                int iHashCode = str2.hashCode();
                                if (iHashCode == -836303763) {
                                    if (str2.equals("updateWidget")) {
                                        Integer num = (Integer) c1522a.m2747A("appWidgetId");
                                        int iIntValue = num != null ? num.intValue() : 0;
                                        String str3 = (String) c1522a.m2747A("widgetConfigJson");
                                        str = str3 != null ? str3 : "";
                                        mainActivity2.getSharedPreferences("homescreen_widgets", 0).edit().putString("w" + iIntValue, str).apply();
                                        mainActivity2.f6849n.execute(new RunnableC0082H(mainActivity2, AppWidgetManager.getInstance(mainActivity2), iIntValue));
                                        c1497l.m2709d(Boolean.TRUE);
                                    }
                                } else if (iHashCode == -828001223) {
                                    if (str2.equals("pinWidget")) {
                                        String str4 = (String) c1522a.m2747A("widgetConfigJson");
                                        str = str4 != null ? str4 : "";
                                        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(mainActivity2);
                                        ComponentName componentName = new ComponentName(mainActivity2, (Class<?>) HomescreenWidgetProvider.class);
                                        if (!appWidgetManager.isRequestPinAppWidgetSupported()) {
                                            c1497l.m2709d(Boolean.FALSE);
                                        } else {
                                            Intent intent2 = new Intent(mainActivity2, (Class<?>) HomescreenWidgetProvider.class);
                                            intent2.setAction("com.lightsourcelabs.droidlab.widget.PIN_WIDGET_SUCCESS");
                                            intent2.putExtra("pending_widget_config", str);
                                            PendingIntent broadcast = PendingIntent.getBroadcast(mainActivity2, (int) (System.currentTimeMillis() % ((long) 100000)), intent2, 167772160);
                                            c1497l.m2709d(Boolean.TRUE);
                                            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0108e(appWidgetManager, componentName, broadcast, 1), 50L);
                                        }
                                    }
                                } else if (iHashCode == -656105521 && str2.equals("deleteWidget")) {
                                    Integer num2 = (Integer) c1522a.m2747A("appWidgetId");
                                    int iIntValue2 = num2 != null ? num2.intValue() : 0;
                                    mainActivity2.getSharedPreferences("homescreen_widgets", 0).edit().remove("w" + iIntValue2).apply();
                                    c1497l.m2709d(Boolean.TRUE);
                                }
                            }
                            c1497l.m2708b();
                            break;
                    }
                }
            });
            final int i10 = 1;
            new C1530i((InterfaceC1528g) c1268b.f4609m, "com.lightsourcelabs.droidlab/homescreen_widget").m2772c(new InterfaceC1535n() { // from class: C2.B
                @Override // p110Z2.InterfaceC1535n
                /* JADX INFO: renamed from: f */
                public final void mo18f(C1522a c1522a, C1497l c1497l) {
                    String str;
                    int i11 = i10;
                    MainActivity mainActivity2 = mainActivity;
                    switch (i11) {
                        case 0:
                            MainActivity.m4120k(mainActivity2, c1522a, c1497l);
                            break;
                        default:
                            MainActivity mainActivity3 = MainActivity.f6823T;
                            AbstractC3284h.m5898e(c1522a, "call");
                            String str2 = (String) c1522a.f5312j;
                            if (str2 != null) {
                                int iHashCode = str2.hashCode();
                                if (iHashCode == -836303763) {
                                    if (str2.equals("updateWidget")) {
                                        Integer num = (Integer) c1522a.m2747A("appWidgetId");
                                        int iIntValue = num != null ? num.intValue() : 0;
                                        String str3 = (String) c1522a.m2747A("widgetConfigJson");
                                        str = str3 != null ? str3 : "";
                                        mainActivity2.getSharedPreferences("homescreen_widgets", 0).edit().putString("w" + iIntValue, str).apply();
                                        mainActivity2.f6849n.execute(new RunnableC0082H(mainActivity2, AppWidgetManager.getInstance(mainActivity2), iIntValue));
                                        c1497l.m2709d(Boolean.TRUE);
                                    }
                                } else if (iHashCode == -828001223) {
                                    if (str2.equals("pinWidget")) {
                                        String str4 = (String) c1522a.m2747A("widgetConfigJson");
                                        str = str4 != null ? str4 : "";
                                        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(mainActivity2);
                                        ComponentName componentName = new ComponentName(mainActivity2, (Class<?>) HomescreenWidgetProvider.class);
                                        if (!appWidgetManager.isRequestPinAppWidgetSupported()) {
                                            c1497l.m2709d(Boolean.FALSE);
                                        } else {
                                            Intent intent2 = new Intent(mainActivity2, (Class<?>) HomescreenWidgetProvider.class);
                                            intent2.setAction("com.lightsourcelabs.droidlab.widget.PIN_WIDGET_SUCCESS");
                                            intent2.putExtra("pending_widget_config", str);
                                            PendingIntent broadcast = PendingIntent.getBroadcast(mainActivity2, (int) (System.currentTimeMillis() % ((long) 100000)), intent2, 167772160);
                                            c1497l.m2709d(Boolean.TRUE);
                                            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0108e(appWidgetManager, componentName, broadcast, 1), 50L);
                                        }
                                    }
                                } else if (iHashCode == -656105521 && str2.equals("deleteWidget")) {
                                    Integer num2 = (Integer) c1522a.m2747A("appWidgetId");
                                    int iIntValue2 = num2 != null ? num2.intValue() : 0;
                                    mainActivity2.getSharedPreferences("homescreen_widgets", 0).edit().remove("w" + iIntValue2).apply();
                                    c1497l.m2709d(Boolean.TRUE);
                                }
                            }
                            c1497l.m2708b();
                            break;
                    }
                }
            });
            new C1530i(c1268b.f4609m, mainActivity.f6853r).m2773d(new C0099Z(mainActivity, 0));
            new C1530i(c1268b.f4609m, mainActivity.f6854s).m2773d(new C0099Z(mainActivity, 1));
            c1169f.f4355h = true;
            C1169f c1169f3 = this.f4343j;
            c1169f3.m2108c();
            if (bundle != null) {
                bundle.getBundle("plugins");
                byteArray = bundle.getByteArray("framework");
            } else {
                byteArray = null;
            }
            if (c1169f3.f4348a.m2102i()) {
                C1498m c1498m = c1169f3.f4349b.f4520k;
                c1498m.f5220e = true;
                C1497l c1497l = c1498m.f5219d;
                if (c1497l != null) {
                    c1497l.m2709d(C1498m.m2710a(byteArray));
                    c1498m.f5219d = null;
                    c1498m.f5217b = byteArray;
                } else if (c1498m.f5221f) {
                    c1498m.f5218c.m2770a("push", C1498m.m2710a(byteArray), new C1497l(c1498m, 0, byteArray));
                } else {
                    c1498m.f5217b = byteArray;
                }
            }
            c1169f3.f4348a.getClass();
            C1134M c1134m2 = c1169f3.f4349b.f4513d;
            if (c1134m2.m2047f()) {
                AbstractC2133a.m4323b("FlutterEngineConnectionRegistry#onRestoreInstanceState");
                try {
                    Iterator it2 = ((HashSet) ((C1235d) c1134m2.f4201g).f4539f).iterator();
                    if (it2.hasNext()) {
                        if (it2.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                    Trace.endSection();
                } catch (Throwable th2) {
                    try {
                        Trace.endSection();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached.");
            }
            this.f4344k.m3602e(EnumC1774n.ON_CREATE);
            if ((getIntent().hasExtra("background_mode") ? AbstractC0025a.m62x(getIntent().getStringExtra("background_mode")) : 1) == 2) {
                getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            C1169f c1169f4 = this.f4343j;
            c1169f4.m2108c();
            c1169f4.f4348a.getClass();
            AbstractActivityC1166c abstractActivityC1166c9 = c1169f4.f4348a;
            abstractActivityC1166c9.getClass();
            C1172i c1172i = new C1172i(abstractActivityC1166c9);
            AbstractActivityC1166c abstractActivityC1166c10 = c1169f4.f4348a;
            c1172i.setOpaque(((abstractActivityC1166c10.getIntent().hasExtra("background_mode") ? AbstractC0025a.m62x(abstractActivityC1166c10.getIntent().getStringExtra("background_mode")) : 1) == 1 ? (char) 1 : (char) 2) == 1);
            c1169f4.f4348a.getClass();
            AbstractActivityC1166c abstractActivityC1166c11 = c1169f4.f4348a;
            abstractActivityC1166c11.getClass();
            C1176m c1176m = new C1176m(abstractActivityC1166c11, c1172i);
            c1169f4.f4350c = c1176m;
            c1176m.f4391n.add(c1169f4.f4357j);
            c1169f4.f4348a.getClass();
            C1176m c1176m2 = c1169f4.f4350c;
            C1234c c1234c5 = c1169f4.f4349b;
            C1167d c1167d = c1176m2.f4381E;
            Objects.toString(c1234c5);
            if (!c1176m2.m2121b()) {
                c1176m2.f4393p = c1234c5;
                c2255h = c1234c5.f4511b;
                c1176m2.f4392o = c2255h.f7737c;
                c1176m2.f4389l.mo2115c(c2255h);
                c2255h.f7735a.addIsDisplayingFlutterUiListener(c1167d);
                if (c2255h.f7737c) {
                    c1167d.mo2105b();
                }
                if (c1176m2.f4387j) {
                    c2255h.f7735a.addResizingFlutterUiListener(c1176m2.f4380D);
                }
                c1176m2.f4395r = new C1522a(c1176m2, c1176m2.f4393p.f4517h);
                C1234c c1234c6 = c1176m2.f4393p;
                c1176m2.f4396s = new C2268j(c1176m2, c1234c6.f4527r, c1234c6.f4522m, c1234c6.f4528s, c1234c6.f4529t);
                try {
                    TextServicesManager textServicesManager = (TextServicesManager) c1176m2.getContext().getSystemService("textservices");
                    c1176m2.f4402y = textServicesManager;
                    c1176m2.f4397t = new SpellCheckerSessionSpellCheckerSessionListenerC2265g(textServicesManager, c1176m2.f4393p.f4525p);
                } catch (Exception unused2) {
                    Log.e("FlutterView", "TextServicesManager not supported by device, spell check disabled.");
                }
                new C1522a(c1176m2, c1176m2.f4396s.f7784b, c1176m2.f4393p.f4522m);
                c1176m2.f4398u = c1176m2.f4393p.f4514e;
                c1176m2.f4399v = new C0039g(c1176m2);
                c1176m2.f4400w = new C1164a(c1176m2.f4393p.f4511b, false);
                C2294i c2294i = new C2294i(c1176m2, c1234c5.f4515f, (AccessibilityManager) c1176m2.getContext().getSystemService("accessibility"), c1176m2.getContext().getContentResolver(), c1234c5.f4530u);
                c1176m2.f4401x = c2294i;
                c2294i.f7960r = c1176m2.f4378B;
                zIsEnabled = c2294i.f7945c.isEnabled();
                boolean zIsTouchExplorationEnabled = c1176m2.f4401x.f7945c.isTouchExplorationEnabled();
                if (c1176m2.f4393p.f4511b.f7735a.getIsSoftwareRenderingEnabled()) {
                    c1176m2.setWillNotDraw(false);
                } else {
                    if (!zIsEnabled || zIsTouchExplorationEnabled) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    c1176m2.setWillNotDraw(z4);
                }
                C1234c c1234c7 = c1176m2.f4393p;
                c1234c7.f4528s.f7831p.f7799a = c1176m2.f4401x;
                new C1164a(c1234c7.f4511b, true);
                C1234c c1234c8 = c1176m2.f4393p;
                c1234c8.f4529t.f7813n.f7799a = c1176m2.f4401x;
                new C1164a(c1234c8.f4511b, true);
                c1176m2.f4396s.f7784b.restartInput(c1176m2);
                c1176m2.m2122c();
                c1176m2.getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, c1176m2.f4379C);
                c1176m2.m2123d();
                c2277i = c1234c5.f4528s;
                sparseArray = c2277i.f7834s;
                sparseArray2 = c2277i.f7835t;
                sparseArray3 = c2277i.f7837v;
                c2277i.f7826k = c1176m2;
                for (i4 = 0; i4 < sparseArray3.size(); i4++) {
                    c2277i.f7826k.addView((AbstractC2274f) sparseArray3.valueAt(i4));
                }
                for (i5 = 0; i5 < sparseArray2.size(); i5++) {
                    if (sparseArray2.valueAt(i5) == null) {
                        throw new ClassCastException();
                    }
                    c2277i.f7826k.addView(null);
                }
                if (sparseArray.size() <= 0) {
                    sparseArray.valueAt(0).getClass();
                    throw new ClassCastException();
                }
                c2276h = c1234c5.f4529t;
                sparseArray4 = c2276h.f7814o;
                sparseArray5 = c2276h.f7815p;
                c2276h.f7810k = c1176m2;
                for (i6 = 0; i6 < sparseArray5.size(); i6++) {
                    if (sparseArray5.valueAt(i6) == null) {
                        throw new ClassCastException();
                    }
                    c2276h.f7810k.addView(null);
                }
                if (sparseArray4.size() <= 0) {
                    sparseArray4.valueAt(0).getClass();
                    throw new ClassCastException();
                }
                it = c1176m2.f4394q.iterator();
                if (!it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                if (c1176m2.f4392o) {
                    c1167d.mo2105b();
                }
            } else if (c1234c5 != c1176m2.f4393p) {
                c1176m2.m2120a();
                c1176m2.f4393p = c1234c5;
                c2255h = c1234c5.f4511b;
                c1176m2.f4392o = c2255h.f7737c;
                c1176m2.f4389l.mo2115c(c2255h);
                c2255h.f7735a.addIsDisplayingFlutterUiListener(c1167d);
                if (c2255h.f7737c) {
                    c1167d.mo2105b();
                }
                if (c1176m2.f4387j) {
                    c2255h.f7735a.addResizingFlutterUiListener(c1176m2.f4380D);
                }
                c1176m2.f4395r = new C1522a(c1176m2, c1176m2.f4393p.f4517h);
                C1234c c1234c9 = c1176m2.f4393p;
                c1176m2.f4396s = new C2268j(c1176m2, c1234c9.f4527r, c1234c9.f4522m, c1234c9.f4528s, c1234c9.f4529t);
                TextServicesManager textServicesManager2 = (TextServicesManager) c1176m2.getContext().getSystemService("textservices");
                c1176m2.f4402y = textServicesManager2;
                c1176m2.f4397t = new SpellCheckerSessionSpellCheckerSessionListenerC2265g(textServicesManager2, c1176m2.f4393p.f4525p);
                new C1522a(c1176m2, c1176m2.f4396s.f7784b, c1176m2.f4393p.f4522m);
                c1176m2.f4398u = c1176m2.f4393p.f4514e;
                c1176m2.f4399v = new C0039g(c1176m2);
                c1176m2.f4400w = new C1164a(c1176m2.f4393p.f4511b, false);
                C2294i c2294i2 = new C2294i(c1176m2, c1234c5.f4515f, (AccessibilityManager) c1176m2.getContext().getSystemService("accessibility"), c1176m2.getContext().getContentResolver(), c1234c5.f4530u);
                c1176m2.f4401x = c2294i2;
                c2294i2.f7960r = c1176m2.f4378B;
                zIsEnabled = c2294i2.f7945c.isEnabled();
                boolean zIsTouchExplorationEnabled2 = c1176m2.f4401x.f7945c.isTouchExplorationEnabled();
                if (c1176m2.f4393p.f4511b.f7735a.getIsSoftwareRenderingEnabled()) {
                    if (zIsEnabled) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    c1176m2.setWillNotDraw(z4);
                } else {
                    c1176m2.setWillNotDraw(false);
                }
                C1234c c1234c10 = c1176m2.f4393p;
                c1234c10.f4528s.f7831p.f7799a = c1176m2.f4401x;
                new C1164a(c1234c10.f4511b, true);
                C1234c c1234c11 = c1176m2.f4393p;
                c1234c11.f4529t.f7813n.f7799a = c1176m2.f4401x;
                new C1164a(c1234c11.f4511b, true);
                c1176m2.f4396s.f7784b.restartInput(c1176m2);
                c1176m2.m2122c();
                c1176m2.getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, c1176m2.f4379C);
                c1176m2.m2123d();
                c2277i = c1234c5.f4528s;
                sparseArray = c2277i.f7834s;
                sparseArray2 = c2277i.f7835t;
                sparseArray3 = c2277i.f7837v;
                c2277i.f7826k = c1176m2;
                while (i4 < sparseArray3.size()) {
                    c2277i.f7826k.addView((AbstractC2274f) sparseArray3.valueAt(i4));
                }
                while (i5 < sparseArray2.size()) {
                    if (sparseArray2.valueAt(i5) == null) {
                        throw new ClassCastException();
                    }
                    c2277i.f7826k.addView(null);
                }
                if (sparseArray.size() <= 0) {
                    sparseArray.valueAt(0).getClass();
                    throw new ClassCastException();
                }
                c2276h = c1234c5.f4529t;
                sparseArray4 = c2276h.f7814o;
                sparseArray5 = c2276h.f7815p;
                c2276h.f7810k = c1176m2;
                while (i6 < sparseArray5.size()) {
                    if (sparseArray5.valueAt(i6) == null) {
                        throw new ClassCastException();
                    }
                    c2276h.f7810k.addView(null);
                }
                if (sparseArray4.size() <= 0) {
                    sparseArray4.valueAt(0).getClass();
                    throw new ClassCastException();
                }
                it = c1176m2.f4394q.iterator();
                if (!it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                if (c1176m2.f4392o) {
                    c1167d.mo2105b();
                }
            }
            c1169f4.f4350c.setId(i8);
            setContentView(c1169f4.f4350c);
            Window window = getWindow();
            window.addFlags(Integer.MIN_VALUE);
            if (Build.VERSION.SDK_INT < 35) {
                window.setStatusBarColor(1073741824);
            }
            window.getDecorView().setSystemUiVisibility(1280);
        } catch (Throwable th4) {
            try {
                Trace.endSection();
                throw th4;
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
                throw th4;
            }
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (m2103j("onDestroy")) {
            this.f4343j.m2110e();
            this.f4343j.m2111f();
        }
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f4345l);
            this.f4342i = false;
        }
        C1169f c1169f = this.f4343j;
        if (c1169f != null) {
            c1169f.f4348a = null;
            c1169f.f4349b = null;
            c1169f.f4350c = null;
            c1169f.f4351d = null;
            c1169f.f4352e = null;
            this.f4343j = null;
        }
        this.f4344k.m3602e(EnumC1774n.ON_DESTROY);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (m2103j("onNewIntent")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            C1134M c1134m = c1234c.f4513d;
            if (c1134m.m2047f()) {
                AbstractC2133a.m4323b("FlutterEngineConnectionRegistry#onNewIntent");
                try {
                    Iterator it = ((HashSet) ((C1235d) c1134m.f4201g).f4537d).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                    Trace.endSection();
                } catch (Throwable th) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
            }
            String strM2109d = c1169f.m2109d(intent);
            if (strM2109d == null || strM2109d.isEmpty()) {
                return;
            }
            C1486a c1486a = c1169f.f4349b.f4518i;
            c1486a.getClass();
            HashMap map = new HashMap();
            map.put("location", strM2109d);
            c1486a.f5173a.m2770a("pushRouteInformation", map, null);
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        if (m2103j("onPause")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            c1169f.f4348a.getClass();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c != null) {
                C1488c c1488c = c1234c.f4516g;
                c1488c.m2650a(3, c1488c.f5177c);
            }
        }
        this.f4344k.m3602e(EnumC1774n.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        if (m2103j("onPostResume")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            if (c1169f.f4349b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            C2272d c2272d = c1169f.f4351d;
            if (c2272d != null) {
                c2272d.m4430b();
            }
            Iterator it = c1169f.f4349b.f4528s.f7832q.values().iterator();
            if (it.hasNext()) {
                ((AbstractC2284p) it.next()).getClass();
                throw null;
            }
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        if (m2103j("onRequestPermissionsResult")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            if (c1169f.f4349b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Arrays.toString(strArr);
            Arrays.toString(iArr);
            C1134M c1134m = c1169f.f4349b.f4513d;
            if (!c1134m.m2047f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
                return;
            }
            AbstractC2133a.m4323b("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
            try {
                Iterator it = ((HashSet) ((C1235d) c1134m.f4201g).f4535b).iterator();
                if (!it.hasNext()) {
                    Trace.endSection();
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f4344k.m3602e(EnumC1774n.ON_RESUME);
        if (m2103j("onResume")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            c1169f.f4349b.f4511b.m4410b();
            c1169f.f4348a.getClass();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c != null) {
                C1488c c1488c = c1234c.f4516g;
                c1488c.m2650a(2, c1488c.f5177c);
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (m2103j("onSaveInstanceState")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            if (c1169f.f4348a.m2102i()) {
                bundle.putByteArray("framework", c1169f.f4349b.f4520k.f5217b);
            }
            c1169f.f4348a.getClass();
            Bundle bundle2 = new Bundle();
            C1134M c1134m = c1169f.f4349b.f4513d;
            if (c1134m.m2047f()) {
                AbstractC2133a.m4323b("FlutterEngineConnectionRegistry#onSaveInstanceState");
                try {
                    Iterator it = ((HashSet) ((C1235d) c1134m.f4201g).f4539f).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                    Trace.endSection();
                } catch (Throwable th) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
            }
            bundle.putBundle("plugins", bundle2);
            if (c1169f.f4348a.m2096c() == null || c1169f.f4348a.m2101h()) {
                return;
            }
            bundle.putBoolean("enableOnBackInvokedCallbackState", c1169f.f4348a.f4342i);
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        String string;
        super.onStart();
        this.f4344k.m3602e(EnumC1774n.ON_START);
        if (m2103j("onStart")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            if (c1169f.f4348a.m2096c() == null && !c1169f.f4349b.f4512c.f4610n) {
                String strM2098e = c1169f.f4348a.m2098e();
                if (strM2098e == null) {
                    AbstractActivityC1166c abstractActivityC1166c = c1169f.f4348a;
                    abstractActivityC1166c.getClass();
                    strM2098e = c1169f.m2109d(abstractActivityC1166c.getIntent());
                    if (strM2098e == null) {
                        strM2098e = "/";
                    }
                }
                AbstractActivityC1166c abstractActivityC1166c2 = c1169f.f4348a;
                abstractActivityC1166c2.getClass();
                try {
                    Bundle bundleM2099f = abstractActivityC1166c2.m2099f();
                    string = bundleM2099f != null ? bundleM2099f.getString("io.flutter.EntrypointUri") : null;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                c1169f.f4348a.m2097d();
                c1169f.f4349b.f4518i.f5173a.m2770a("setInitialRoute", strM2098e, null);
                String strM2095b = c1169f.f4348a.m2095b();
                if (strM2095b == null || strM2095b.isEmpty()) {
                    strM2095b = (String) ((C1397d) C0039g.m82H().f98j).f5000d.f4992c;
                }
                c1169f.f4349b.f4512c.m2260d(string == null ? new C1267a(strM2095b, c1169f.f4348a.m2097d()) : new C1267a(strM2095b, string, c1169f.f4348a.m2097d()), (List) c1169f.f4348a.getIntent().getSerializableExtra("dart_entrypoint_args"));
            }
            Integer num = c1169f.f4356i;
            if (num != null) {
                c1169f.f4350c.setVisibility(num.intValue());
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (m2103j("onStop")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            c1169f.f4348a.getClass();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c != null) {
                C1488c c1488c = c1234c.f4516g;
                c1488c.m2650a(5, c1488c.f5177c);
            }
            c1169f.f4356i = Integer.valueOf(c1169f.f4350c.getVisibility());
            c1169f.f4350c.setVisibility(8);
            C1234c c1234c2 = c1169f.f4349b;
            if (c1234c2 != null) {
                c1234c2.f4511b.m4409a(40);
            }
        }
        this.f4344k.m3602e(EnumC1774n.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        super.onTrimMemory(i4);
        if (m2103j("onTrimMemory")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c != null) {
                if (c1169f.f4354g && i4 >= 10) {
                    FlutterJNI flutterJNI = c1234c.f4512c.f4605i;
                    if (flutterJNI.isAttached()) {
                        flutterJNI.notifyLowMemoryWarning();
                    }
                    C1487b c1487b = c1169f.f4349b.f4526q;
                    c1487b.getClass();
                    HashMap map = new HashMap(1);
                    map.put("type", "memoryPressure");
                    c1487b.f5174a.m982n(map, null);
                }
                c1169f.f4349b.f4511b.m4409a(i4);
                C2277i c2277i = c1169f.f4349b.f4528s;
                if (i4 < 40) {
                    c2277i.getClass();
                    return;
                }
                Iterator it = c2277i.f7832q.values().iterator();
                if (it.hasNext()) {
                    ((AbstractC2284p) it.next()).getClass();
                    throw null;
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        if (m2103j("onUserLeaveHint")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            C1134M c1134m = c1234c.f4513d;
            if (!c1134m.m2047f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            AbstractC2133a.m4323b("FlutterEngineConnectionRegistry#onUserLeaveHint");
            try {
                Iterator it = ((HashSet) ((C1235d) c1134m.f4201g).f4538e).iterator();
                if (!it.hasNext()) {
                    Trace.endSection();
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        if (m2103j("onWindowFocusChanged")) {
            C1169f c1169f = this.f4343j;
            c1169f.m2108c();
            c1169f.f4348a.getClass();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c != null) {
                C1488c c1488c = c1234c.f4516g;
                if (z4) {
                    c1488c.m2650a(c1488c.f5175a, true);
                } else {
                    c1488c.m2650a(c1488c.f5175a, false);
                }
            }
        }
    }
}
