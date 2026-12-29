package p069O2;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.provider.Settings;
import android.text.Selection;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textservice.SpellCheckerInfo;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.TextServicesManager;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.C2248a;
import io.flutter.embedding.engine.renderer.C2254g;
import io.flutter.embedding.engine.renderer.C2255h;
import io.flutter.plugin.editing.C2261c;
import io.flutter.plugin.editing.C2264f;
import io.flutter.plugin.editing.C2268j;
import io.flutter.plugin.editing.SpellCheckerSessionSpellCheckerSessionListenerC2265g;
import io.flutter.plugin.platform.AbstractC2274f;
import io.flutter.plugin.platform.C2276h;
import io.flutter.plugin.platform.C2277i;
import io.flutter.view.C2294i;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import p003A2.C0020c;
import p008B2.C0039g;
import p011C0.C0072s;
import p019D3.AbstractC0388i;
import p023E2.C0417j;
import p027F1.C0459b;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p029F3.C0569Q;
import p029F3.C0614s;
import p029F3.InterfaceC0574W;
import p032G1.C0631b;
import p034G3.C0651d;
import p038H3.EnumC0768a;
import p041I1.C0834b;
import p041I1.C0835c;
import p041I1.C0839g;
import p041I1.C0841i;
import p041I1.C0842j;
import p041I1.C0843k;
import p041I1.InterfaceC0840h;
import p043I3.C0875c;
import p043I3.InterfaceC0879g;
import p048J3.AbstractC0940c;
import p053K3.AbstractC0994n;
import p061M3.C1090e;
import p068O1.C1146j;
import p074P2.C1234c;
import p106Y2.C1499n;
import p106Y2.C1500o;
import p106Y2.C1501p;
import p106Y2.C1502q;
import p106Y2.C1503r;
import p110Z2.C1522a;
import p110Z2.C1530i;
import p110Z2.InterfaceC1528g;
import p111a.AbstractC1541a;
import p115a3.C1644a;
import p121b3.InterfaceC1845a;
import p171m3.C2548i;
import p183p2.AbstractC2686a;
import p190r.AbstractC2864i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: O2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1176m extends FrameLayout implements InterfaceC1845a, InterfaceC1185v {

    /* JADX INFO: renamed from: A */
    public final C2254g f4377A;

    /* JADX INFO: renamed from: B */
    public final C0020c f4378B;

    /* JADX INFO: renamed from: C */
    public final C1173j f4379C;

    /* JADX INFO: renamed from: D */
    public final C1174k f4380D;

    /* JADX INFO: renamed from: E */
    public final C1167d f4381E;

    /* JADX INFO: renamed from: F */
    public C0841i f4382F;

    /* JADX INFO: renamed from: G */
    public int f4383G;

    /* JADX INFO: renamed from: H */
    public int f4384H;

    /* JADX INFO: renamed from: I */
    public C1178o f4385I;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f4386i;

    /* JADX INFO: renamed from: j */
    public final boolean f4387j;

    /* JADX INFO: renamed from: k */
    public C1170g f4388k;

    /* JADX INFO: renamed from: l */
    public View f4389l;

    /* JADX INFO: renamed from: m */
    public View f4390m;

    /* JADX INFO: renamed from: n */
    public final HashSet f4391n;

    /* JADX INFO: renamed from: o */
    public boolean f4392o;

    /* JADX INFO: renamed from: p */
    public C1234c f4393p;

    /* JADX INFO: renamed from: q */
    public final HashSet f4394q;

    /* JADX INFO: renamed from: r */
    public C1522a f4395r;

    /* JADX INFO: renamed from: s */
    public C2268j f4396s;

    /* JADX INFO: renamed from: t */
    public SpellCheckerSessionSpellCheckerSessionListenerC2265g f4397t;

    /* JADX INFO: renamed from: u */
    public C1644a f4398u;

    /* JADX INFO: renamed from: v */
    public C0039g f4399v;

    /* JADX INFO: renamed from: w */
    public C1164a f4400w;

    /* JADX INFO: renamed from: x */
    public C2294i f4401x;

    /* JADX INFO: renamed from: y */
    public TextServicesManager f4402y;

    /* JADX INFO: renamed from: z */
    public C0020c f4403z;

    public C1176m(AbstractActivityC1166c abstractActivityC1166c, C1172i c1172i) {
        super(abstractActivityC1166c, null);
        this.f4386i = new AtomicBoolean(true);
        this.f4387j = false;
        this.f4391n = new HashSet();
        this.f4394q = new HashSet();
        this.f4377A = new C2254g();
        this.f4378B = new C0020c(12, this);
        this.f4379C = new C1173j(this, new Handler(Looper.getMainLooper()), 0);
        this.f4380D = new C1174k(this);
        this.f4381E = new C1167d(1, this);
        this.f4385I = new C1178o();
        this.f4389l = c1172i;
        addView(c1172i);
        this.f4387j = AbstractC1541a.m2807M(getContext());
        setFocusable(true);
        setFocusableInTouchMode(true);
        setImportantForAutofill(1);
    }

    /* JADX WARN: Type inference failed for: r0v38, types: [android.view.View, io.flutter.embedding.engine.renderer.k] */
    /* JADX INFO: renamed from: a */
    public final void m2120a() {
        Objects.toString(this.f4393p);
        if (m2121b()) {
            Iterator it = this.f4394q.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            getContext().getContentResolver().unregisterContentObserver(this.f4379C);
            C2277i c2277i = this.f4393p.f4528s;
            SparseArray sparseArray = c2277i.f7834s;
            SparseArray sparseArray2 = c2277i.f7835t;
            SparseArray sparseArray3 = c2277i.f7837v;
            for (int i4 = 0; i4 < sparseArray3.size(); i4++) {
                c2277i.f7826k.removeView((AbstractC2274f) sparseArray3.valueAt(i4));
            }
            for (int i5 = 0; i5 < sparseArray2.size(); i5++) {
                if (sparseArray2.valueAt(i5) != null) {
                    throw new ClassCastException();
                }
                c2277i.f7826k.removeView(null);
            }
            c2277i.m4433b();
            SparseArray sparseArray4 = c2277i.f7836u;
            if (c2277i.f7826k == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            } else {
                for (int i6 = 0; i6 < sparseArray4.size(); i6++) {
                    c2277i.f7826k.removeView((View) sparseArray4.valueAt(i6));
                }
                sparseArray4.clear();
            }
            c2277i.f7826k = null;
            c2277i.f7839x = false;
            if (sparseArray.size() > 0) {
                sparseArray.valueAt(0).getClass();
                throw new ClassCastException();
            }
            C2276h c2276h = this.f4393p.f4529t;
            SparseArray sparseArray5 = c2276h.f7814o;
            SparseArray sparseArray6 = c2276h.f7815p;
            for (int i7 = 0; i7 < sparseArray6.size(); i7++) {
                if (sparseArray6.valueAt(i7) != null) {
                    throw new ClassCastException();
                }
                c2276h.f7810k.removeView(null);
            }
            Surface surface = c2276h.f7818s;
            if (surface != null) {
                surface.release();
                c2276h.f7818s = null;
                c2276h.f7819t = null;
            }
            c2276h.f7810k = null;
            if (sparseArray5.size() > 0) {
                sparseArray5.valueAt(0).getClass();
                throw new ClassCastException();
            }
            this.f4393p.f4528s.mo2760n();
            this.f4393p.f4529t.mo2760n();
            C2294i c2294i = this.f4401x;
            c2294i.f7962t = true;
            c2294i.f7947e.mo2760n();
            c2294i.f7960r = null;
            AccessibilityManager accessibilityManager = c2294i.f7945c;
            accessibilityManager.removeAccessibilityStateChangeListener(c2294i.f7963u);
            accessibilityManager.removeTouchExplorationStateChangeListener(c2294i.f7964v);
            c2294i.f7948f.unregisterContentObserver(c2294i.f7965w);
            C0039g c0039g = c2294i.f7944b;
            c0039g.f100l = null;
            ((FlutterJNI) c0039g.f99k).setAccessibilityDelegate(null);
            this.f4401x = null;
            this.f4396s.f7784b.restartInput(this);
            this.f4396s.m4427b();
            int size = ((HashSet) this.f4399v.f99k).size();
            if (size > 0) {
                Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + size + " unhandled redispatch event(s).");
            }
            SpellCheckerSessionSpellCheckerSessionListenerC2265g spellCheckerSessionSpellCheckerSessionListenerC2265g = this.f4397t;
            if (spellCheckerSessionSpellCheckerSessionListenerC2265g != null) {
                spellCheckerSessionSpellCheckerSessionListenerC2265g.f7770a.f5212j = null;
                SpellCheckerSession spellCheckerSession = spellCheckerSessionSpellCheckerSessionListenerC2265g.f7772c;
                if (spellCheckerSession != null) {
                    spellCheckerSession.close();
                }
            }
            C1522a c1522a = this.f4395r;
            if (c1522a != null) {
                ((C0020c) c1522a.f5313k).f43j = null;
            }
            C2255h c2255h = this.f4393p.f4511b;
            this.f4392o = false;
            c2255h.f7735a.removeIsDisplayingFlutterUiListener(this.f4381E);
            FlutterJNI flutterJNI = c2255h.f7735a;
            if (this.f4387j) {
                flutterJNI.removeResizingFlutterUiListener(this.f4380D);
            }
            c2255h.m4411c();
            flutterJNI.setSemanticsEnabled(false);
            View view = this.f4390m;
            if (view != null && this.f4389l == this.f4388k) {
                this.f4389l = view;
            }
            this.f4389l.mo2113a();
            C1170g c1170g = this.f4388k;
            if (c1170g != null) {
                c1170g.f4358i.close();
                removeView(this.f4388k);
                this.f4388k = null;
            }
            this.f4390m = null;
            this.f4393p = null;
        }
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        C0417j c0417j;
        C0417j c0417j2;
        C2268j c2268j = this.f4396s;
        C1501p c1501p = c2268j.f7788f;
        if (c1501p == null || c2268j.f7789g == null || (c0417j = c1501p.f5236j) == null) {
            return;
        }
        HashMap map = new HashMap();
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            C1501p c1501p2 = (C1501p) c2268j.f7789g.get(sparseArray.keyAt(i4));
            if (c1501p2 != null && (c0417j2 = c1501p2.f5236j) != null) {
                String str = (String) c0417j2.f2043i;
                String string = ((AutofillValue) sparseArray.valueAt(i4)).getTextValue().toString();
                C1503r c1503r = new C1503r(string, string.length(), string.length(), -1, -1);
                if (str.equals((String) c0417j.f2043i)) {
                    c2268j.f7790h.m4422f(c1503r);
                } else {
                    map.put(str, c1503r);
                }
            }
        }
        C0072s c0072s = c2268j.f7786d;
        int i5 = c2268j.f7787e.f4271c;
        c0072s.getClass();
        map.size();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            C1503r c1503r2 = (C1503r) entry.getValue();
            map2.put((String) entry.getKey(), C0072s.m148k(c1503r2.f5243a, c1503r2.f5244b, c1503r2.f5245c, -1, -1));
        }
        ((C1530i) c0072s.f200j).m2770a("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i5), map2), null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.k] */
    /* JADX INFO: renamed from: b */
    public final boolean m2121b() {
        C1234c c1234c = this.f4393p;
        return c1234c != null && c1234c.f4511b == this.f4389l.getAttachedRenderer();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX INFO: renamed from: c */
    public final void m2122c() {
        boolean z4;
        String str;
        boolean z5;
        char c2 = (getResources().getConfiguration().uiMode & 48) == 32 ? (char) 2 : (char) 1;
        TextServicesManager textServicesManager = this.f4402y;
        if (textServicesManager == null) {
            z4 = false;
        } else {
            if (Build.VERSION.SDK_INT >= 31) {
                Iterator it = textServicesManager.getEnabledSpellCheckerInfos().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z5 = false;
                        break;
                    } else if (((SpellCheckerInfo) it.next()).getPackageName().equals("com.google.android.inputmethod.latin")) {
                        z5 = true;
                        break;
                    }
                }
                if (!this.f4402y.isSpellCheckerEnabled() || !z5) {
                    z4 = false;
                }
            }
            z4 = true;
        }
        C1500o c1500o = this.f4393p.f4524o;
        c1500o.getClass();
        C0417j c0417j = c1500o.f5226b;
        HashMap map = new HashMap();
        map.put("textScaleFactor", Float.valueOf(getResources().getConfiguration().fontScale));
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        map.put("nativeSpellCheckServiceDefined", Boolean.valueOf(z4));
        map.put("brieflyShowPassword", Boolean.valueOf(Settings.System.getInt(getContext().getContentResolver(), "show_password", 1) == 1));
        map.put("alwaysUse24HourFormat", Boolean.valueOf(DateFormat.is24HourFormat(getContext())));
        if (c2 == 1) {
            str = "light";
        } else {
            if (c2 != 2) {
                throw null;
            }
            str = "dark";
        }
        map.put("platformBrightness", str);
        Objects.toString(map.get("textScaleFactor"));
        Objects.toString(map.get("alwaysUse24HourFormat"));
        Objects.toString(map.get("platformBrightness"));
        if (Build.VERSION.SDK_INT < 34 || displayMetrics == null) {
            c0417j.m982n(map, null);
            return;
        }
        C1499n c1499n = new C1499n(displayMetrics);
        C0039g c0039g = c1500o.f5225a;
        ((ConcurrentLinkedQueue) c0039g.f98j).add(c1499n);
        C1499n c1499n2 = (C1499n) c0039g.f100l;
        c0039g.f100l = c1499n;
        C0072s c0072s = c1499n2 != null ? new C0072s(27, c0039g, c1499n2, false) : null;
        map.put("configurationId", Integer.valueOf(c1499n.f5223a));
        c0417j.m982n(map, c0072s);
    }

    @Override // android.view.View
    public final boolean checkInputConnectionProxy(View view) {
        C1234c c1234c = this.f4393p;
        if (c1234c == null) {
            return super.checkInputConnectionProxy(view);
        }
        HashMap map = c1234c.f4528s.f7833r;
        if (view == null || !map.containsKey(view.getContext())) {
            return false;
        }
        View view2 = (View) map.get(view.getContext());
        if (view2 == view) {
            return true;
        }
        return view2.checkInputConnectionProxy(view);
    }

    /* JADX INFO: renamed from: d */
    public final void m2123d() {
        if (!m2121b()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        C2254g c2254g = this.f4377A;
        c2254g.f7713a = f;
        c2254g.f7732t = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        C2255h c2255h = this.f4393p.f4511b;
        c2255h.getClass();
        int i4 = c2254g.f7714b;
        ArrayList arrayList = c2254g.f7734v;
        ArrayList arrayList2 = c2254g.f7733u;
        if (i4 == 0) {
            int i5 = c2254g.f7716d;
            int i6 = c2254g.f7717e;
            if (i5 <= 0 && i6 <= 0) {
                return;
            }
        } else {
            int i7 = c2254g.f7715c;
            if (i7 == 0) {
                int i8 = c2254g.f7718f;
                int i9 = c2254g.f7719g;
                if (i8 <= 0 && i9 <= 0) {
                    return;
                }
            } else if (i4 <= 0 || i7 <= 0 || c2254g.f7713a <= 0.0f) {
                return;
            }
        }
        arrayList2.size();
        arrayList.size();
        int size = arrayList.size() + arrayList2.size();
        int[] iArr = new int[size * 4];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            C2248a c2248a = (C2248a) arrayList2.get(i10);
            int i11 = i10 * 4;
            Rect rect = c2248a.f7700a;
            iArr[i11] = rect.left;
            iArr[i11 + 1] = rect.top;
            iArr[i11 + 2] = rect.right;
            iArr[i11 + 3] = rect.bottom;
            iArr2[i10] = AbstractC2864i.m5506d(c2248a.f7701b);
            iArr3[i10] = AbstractC2864i.m5506d(c2248a.f7702c);
        }
        int size2 = arrayList2.size() * 4;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            C2248a c2248a2 = (C2248a) arrayList.get(i12);
            int i13 = (i12 * 4) + size2;
            Rect rect2 = c2248a2.f7700a;
            iArr[i13] = rect2.left;
            iArr[i13 + 1] = rect2.top;
            iArr[i13 + 2] = rect2.right;
            iArr[i13 + 3] = rect2.bottom;
            iArr2[arrayList2.size() + i12] = AbstractC2864i.m5506d(c2248a2.f7701b);
            iArr3[arrayList2.size() + i12] = AbstractC2864i.m5506d(c2248a2.f7702c);
        }
        c2255h.f7735a.setViewportMetrics(c2254g.f7713a, c2254g.f7714b, c2254g.f7715c, c2254g.f7720h, c2254g.f7721i, c2254g.f7722j, c2254g.f7723k, c2254g.f7724l, c2254g.f7725m, c2254g.f7726n, c2254g.f7727o, c2254g.f7728p, c2254g.f7729q, c2254g.f7730r, c2254g.f7731s, c2254g.f7732t, iArr, iArr2, iArr3, c2254g.f7716d, c2254g.f7717e, c2254g.f7718f, c2254g.f7719g);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (m2121b() && this.f4399v.m89G(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        C2294i c2294i = this.f4401x;
        if (c2294i == null || !c2294i.f7945c.isEnabled()) {
            return null;
        }
        return this.f4401x;
    }

    public C1234c getAttachedFlutterEngine() {
        return this.f4393p;
    }

    public InterfaceC1528g getBinaryMessenger() {
        return this.f4393p.f4512c;
    }

    public C1170g getCurrentImageSurface() {
        return this.f4388k;
    }

    public C2254g getViewportMetrics() {
        return this.f4377A;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0135  */
    /* JADX WARN: Code duplicated, block: B:55:0x0186  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a3  */
    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        char c2;
        double d3;
        int systemWindowInsetLeft;
        int systemWindowInsetBottom;
        Window window;
        DisplayCutout displayCutout;
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        int i4 = Build.VERSION.SDK_INT;
        C2254g c2254g = this.f4377A;
        if (i4 == 29) {
            Insets systemGestureInsets = windowInsets.getSystemGestureInsets();
            c2254g.f7728p = systemGestureInsets.top;
            c2254g.f7729q = systemGestureInsets.right;
            c2254g.f7730r = systemGestureInsets.bottom;
            c2254g.f7731s = systemGestureInsets.left;
        }
        boolean z4 = (getWindowSystemUiVisibility() & 4) == 0;
        boolean z5 = (getWindowSystemUiVisibility() & 2) == 0;
        if (i4 >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
            c2254g.f7720h = insets.top;
            c2254g.f7721i = insets.right;
            c2254g.f7722j = insets.bottom;
            c2254g.f7723k = insets.left;
            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.ime());
            c2254g.f7724l = insets2.top;
            c2254g.f7725m = insets2.right;
            c2254g.f7726n = insets2.bottom;
            c2254g.f7727o = insets2.left;
            Insets insets3 = windowInsets.getInsets(WindowInsets.Type.systemGestures());
            c2254g.f7728p = insets3.top;
            c2254g.f7729q = insets3.right;
            c2254g.f7730r = insets3.bottom;
            c2254g.f7731s = insets3.left;
            DisplayCutout displayCutout2 = windowInsets.getDisplayCutout();
            if (displayCutout2 != null) {
                Insets waterfallInsets = displayCutout2.getWaterfallInsets();
                c2254g.f7720h = Math.max(Math.max(c2254g.f7720h, waterfallInsets.top), displayCutout2.getSafeInsetTop());
                c2254g.f7721i = Math.max(Math.max(c2254g.f7721i, waterfallInsets.right), displayCutout2.getSafeInsetRight());
                c2254g.f7722j = Math.max(Math.max(c2254g.f7722j, waterfallInsets.bottom), displayCutout2.getSafeInsetBottom());
                c2254g.f7723k = Math.max(Math.max(c2254g.f7723k, waterfallInsets.left), displayCutout2.getSafeInsetLeft());
            }
        } else {
            if (z5) {
                c2 = 1;
            } else {
                Context context = getContext();
                if (context.getResources().getConfiguration().orientation != 2) {
                    c2 = 1;
                } else {
                    int rotation = ((DisplayManager) context.getSystemService("display")).getDisplay(0).getRotation();
                    if (rotation == 1) {
                        c2 = 3;
                    } else if (rotation == 3) {
                        c2 = 2;
                    } else if (rotation == 0 || rotation == 2) {
                        c2 = 4;
                    } else {
                        c2 = 1;
                    }
                }
            }
            c2254g.f7720h = z4 ? windowInsets.getSystemWindowInsetTop() : 0;
            c2254g.f7721i = (c2 == 3 || c2 == 4) ? 0 : windowInsets.getSystemWindowInsetRight();
            if (z5) {
                d3 = 0.18d;
                int systemWindowInsetBottom2 = ((((double) windowInsets.getSystemWindowInsetBottom()) > (((double) getRootView().getHeight()) * 0.18d) ? 1 : (((double) windowInsets.getSystemWindowInsetBottom()) == (((double) getRootView().getHeight()) * 0.18d) ? 0 : -1)) < 0 ? 0 : windowInsets.getSystemWindowInsetBottom()) == 0 ? windowInsets.getSystemWindowInsetBottom() : 0;
                c2254g.f7722j = systemWindowInsetBottom2;
                if (c2 != 2 || c2 == 4) {
                    systemWindowInsetLeft = 0;
                } else {
                    systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
                }
                c2254g.f7723k = systemWindowInsetLeft;
                c2254g.f7724l = 0;
                c2254g.f7725m = 0;
                if (windowInsets.getSystemWindowInsetBottom() < ((double) getRootView().getHeight()) * d3) {
                    systemWindowInsetBottom = 0;
                } else {
                    systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                }
                c2254g.f7726n = systemWindowInsetBottom;
                c2254g.f7727o = 0;
            } else {
                d3 = 0.18d;
            }
            c2254g.f7722j = systemWindowInsetBottom2;
            if (c2 != 2) {
                systemWindowInsetLeft = 0;
            } else {
                systemWindowInsetLeft = 0;
            }
            c2254g.f7723k = systemWindowInsetLeft;
            c2254g.f7724l = 0;
            c2254g.f7725m = 0;
            if (windowInsets.getSystemWindowInsetBottom() < ((double) getRootView().getHeight()) * d3) {
                systemWindowInsetBottom = 0;
            } else {
                systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
            }
            c2254g.f7726n = systemWindowInsetBottom;
            c2254g.f7727o = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (i4 >= 28 && (displayCutout = windowInsets.getDisplayCutout()) != null) {
            for (Rect rect : displayCutout.getBoundingRects()) {
                rect.toString();
                arrayList.add(new C2248a(rect, 4, 1));
            }
        }
        ArrayList arrayList2 = c2254g.f7734v;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (Build.VERSION.SDK_INT >= 35) {
            C1178o c1178o = this.f4385I;
            Context context2 = getContext();
            c1178o.getClass();
            Activity activityM953y = AbstractC0388i.m953y(context2);
            WindowInsets rootWindowInsets = null;
            if (activityM953y != null && (window = activityM953y.getWindow()) != null) {
                rootWindowInsets = window.getDecorView().getRootWindowInsets();
            }
            List boundingRects = rootWindowInsets == null ? Collections.EMPTY_LIST : rootWindowInsets.getBoundingRects(WindowInsets.Type.captionBar());
            int iMax = c2254g.f7720h;
            Iterator it = boundingRects.iterator();
            while (it.hasNext()) {
                iMax = Math.max(iMax, ((Rect) it.next()).bottom);
            }
            c2254g.f7720h = iMax;
        }
        m2123d();
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C0020c c0020c;
        super.onAttachedToWindow();
        try {
            C0839g c0839g = InterfaceC0840h.f3277c;
            Context context = getContext();
            c0839g.getClass();
            c0020c = new C0020c(13, new C0072s(C0839g.m1622a(context)));
        } catch (NoClassDefFoundError unused) {
            c0020c = null;
        }
        this.f4403z = c0020c;
        Activity activityM953y = AbstractC0388i.m953y(getContext());
        C0020c c0020c2 = this.f4403z;
        if (c0020c2 == null || activityM953y == null) {
            return;
        }
        this.f4382F = new C0841i(1, this);
        Executor executorM5208w = AbstractC2686a.m5208w(getContext());
        C0841i c0841i = this.f4382F;
        C0072s c0072s = (C0072s) c0020c2.f43j;
        AbstractC3284h.m5898e(executorM5208w, "executor");
        AbstractC3284h.m5898e(c0841i, "consumer");
        C0072s c0072s2 = (C0072s) c0072s.f201k;
        C0834b c0834b = (C0834b) c0072s.f200j;
        c0834b.getClass();
        C0842j c0842j = new C0842j(c0834b, activityM953y, null);
        EnumC0768a enumC0768a = EnumC0768a.f3119i;
        C2548i c2548i = C2548i.f8781i;
        C0875c c0875c = new C0875c(c0842j, c2548i, -2, enumC0768a);
        C1090e c1090e = AbstractC0557E.f2515a;
        C0651d c0651d = AbstractC0994n.f3799a;
        if (c0651d.mo1163s(C0614s.f2590j) != null) {
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + c0651d).toString());
        }
        InterfaceC0879g interfaceC0879gM1759a = c0875c;
        if (!c0651d.equals(c2548i)) {
            interfaceC0879gM1759a = AbstractC0940c.m1759a(c0875c, c0651d, 0, null, 6);
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) c0072s2.f201k;
        AbstractC3284h.m5898e(interfaceC0879gM1759a, "flow");
        ReentrantLock reentrantLock = (ReentrantLock) c0072s2.f200j;
        reentrantLock.lock();
        try {
            if (linkedHashMap.get(c0841i) == null) {
                linkedHashMap.put(c0841i, AbstractC0624y.m1215r(AbstractC0624y.m1199b(new C0569Q(executorM5208w)), null, new C0631b(interfaceC0879gM1759a, c0841i, null), 3));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Exception {
        super.onConfigurationChanged(configuration);
        if (this.f4393p != null) {
            this.f4398u.m3212b(configuration);
            m2122c();
            AbstractC0388i.m945q(getContext(), this.f4393p);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0059 A[PHI: r8
      0x0059: PHI (r8v9 int) = (r8v4 int), (r8v12 int) binds: [B:73:0x00b4, B:31:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00b9  */
    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i4;
        int i5;
        if (!m2121b()) {
            return super.onCreateInputConnection(editorInfo);
        }
        C2268j c2268j = this.f4396s;
        C0039g c0039g = this.f4399v;
        C1146j c1146j = c2268j.f7787e;
        int i6 = c1146j.f4270b;
        if (i6 == 1) {
            c2268j.f7792j = null;
            return null;
        }
        int i7 = 4;
        if (i6 == 4) {
            return null;
        }
        if (i6 == 3) {
            if (c2268j.f7798p) {
                return c2268j.f7792j;
            }
            c2268j.f7793k.mo2759l(c1146j.f4271c);
            throw null;
        }
        C1501p c1501p = c2268j.f7788f;
        C1502q c1502q = c1501p.f5233g;
        boolean z4 = c1501p.f5227a;
        boolean z5 = c1501p.f5228b;
        boolean z6 = c1501p.f5229c;
        boolean z7 = c1501p.f5230d;
        int i8 = c1501p.f5232f;
        int i9 = c1502q.f5240a;
        if (i9 != 2) {
            if (i9 == 5) {
                i7 = c1502q.f5241b ? 4098 : 2;
                if (c1502q.f5242c) {
                    i7 |= 8192;
                }
            } else if (i9 == 6) {
                i7 = 3;
            } else if (i9 == 11) {
                i7 = 0;
            } else {
                if (i9 == 7) {
                    i4 = 131073;
                } else if (i9 == 8 || i9 == 13) {
                    i4 = 33;
                } else if (i9 == 9 || i9 == 12) {
                    i4 = 17;
                } else if (i9 == 10) {
                    i4 = 145;
                } else if (i9 == 3) {
                    i4 = 97;
                } else {
                    i4 = i9 == 4 ? 113 : 1;
                }
                if (z4) {
                    i5 = 524416;
                } else {
                    if (z5) {
                        i4 |= 32768;
                    }
                    if (z6) {
                        i7 = i4;
                        if (i8 == 1) {
                            i7 |= 4096;
                        } else if (i8 == 2) {
                            i7 |= 8192;
                        } else if (i8 == 3) {
                            i7 |= 16384;
                        }
                    } else {
                        i5 = 524432;
                    }
                }
                i4 |= i5;
                i7 = i4;
                if (i8 == 1) {
                    i7 |= 4096;
                } else if (i8 == 2) {
                    i7 |= 8192;
                } else if (i8 == 3) {
                    i7 |= 16384;
                }
            }
        }
        editorInfo.inputType = i7;
        editorInfo.imeOptions = 33554432;
        int i10 = Build.VERSION.SDK_INT;
        if (!z7) {
            editorInfo.imeOptions = 50331648;
        }
        int iIntValue = c1501p.f5234h.intValue();
        C1501p c1501p2 = c2268j.f7788f;
        String str = c1501p2.f5235i;
        if (str != null) {
            editorInfo.actionLabel = str;
            editorInfo.actionId = iIntValue;
        }
        editorInfo.imeOptions = iIntValue | editorInfo.imeOptions;
        if (c1501p2.f5239m != null) {
            editorInfo.hintLocales = new LocaleList(c2268j.f7788f.f5239m);
        }
        String[] strArr = c2268j.f7788f.f5237k;
        if (strArr != null) {
            editorInfo.contentMimeTypes = strArr;
        }
        if (i10 >= 34) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
        }
        C2261c c2261c = new C2261c(this, c2268j.f7787e.f4271c, c2268j.f7786d, c0039g, c2268j.f7790h, editorInfo);
        C2264f c2264f = c2268j.f7790h;
        c2264f.getClass();
        editorInfo.initialSelStart = Selection.getSelectionStart(c2264f);
        C2264f c2264f2 = c2268j.f7790h;
        c2264f2.getClass();
        editorInfo.initialSelEnd = Selection.getSelectionEnd(c2264f2);
        c2268j.f7792j = c2261c;
        return c2261c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0841i c0841i;
        C0020c c0020c = this.f4403z;
        if (c0020c != null && (c0841i = this.f4382F) != null) {
            C0072s c0072s = (C0072s) ((C0072s) c0020c.f43j).f201k;
            LinkedHashMap linkedHashMap = (LinkedHashMap) c0072s.f201k;
            ReentrantLock reentrantLock = (ReentrantLock) c0072s.f200j;
            reentrantLock.lock();
            try {
                InterfaceC0574W interfaceC0574W = (InterfaceC0574W) linkedHashMap.get(c0841i);
                if (interfaceC0574W != null) {
                    interfaceC0574W.mo1112a(null);
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        this.f4382F = null;
        this.f4403z = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (m2121b()) {
            C1164a c1164a = this.f4400w;
            Context context = getContext();
            c1164a.getClass();
            boolean zIsFromSource = motionEvent.isFromSource(2);
            boolean z4 = motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8;
            if (zIsFromSource && z4) {
                int iM2093b = C1164a.m2093b(motionEvent.getActionMasked());
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
                byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                c1164a.m2094a(motionEvent, motionEvent.getActionIndex(), iM2093b, 0, C1164a.f4335e, byteBufferAllocateDirect, context);
                if (byteBufferAllocateDirect.position() % 288 != 0) {
                    throw new AssertionError("Packet position is not on field boundary.");
                }
                c1164a.f4336a.f7735a.dispatchPointerDataPacket(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return !m2121b() ? super.onHoverEvent(motionEvent) : this.f4401x.m4469e(motionEvent, false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        this.f4383G = View.MeasureSpec.getMode(i4);
        this.f4384H = View.MeasureSpec.getMode(i5);
        super.onMeasure(i4, i5);
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i4) {
        Rect rect;
        super.onProvideAutofillVirtualStructure(viewStructure, i4);
        C2268j c2268j = this.f4396s;
        if (c2268j.f7789g != null) {
            String str = (String) c2268j.f7788f.f5236j.f2043i;
            AutofillId autofillId = viewStructure.getAutofillId();
            for (int i5 = 0; i5 < c2268j.f7789g.size(); i5++) {
                int iKeyAt = c2268j.f7789g.keyAt(i5);
                C0417j c0417j = ((C1501p) c2268j.f7789g.valueAt(i5)).f5236j;
                if (c0417j != null) {
                    viewStructure.addChildCount(1);
                    ViewStructure viewStructureNewChild = viewStructure.newChild(i5);
                    viewStructureNewChild.setAutofillId(autofillId, iKeyAt);
                    String[] strArr = (String[]) c0417j.f2044j;
                    if (strArr.length > 0) {
                        viewStructureNewChild.setAutofillHints(strArr);
                    }
                    viewStructureNewChild.setAutofillType(1);
                    viewStructureNewChild.setVisibility(0);
                    String str2 = (String) c0417j.f2046l;
                    if (str2 != null) {
                        viewStructureNewChild.setHint(str2);
                    }
                    if (str.hashCode() != iKeyAt || (rect = c2268j.f7795m) == null) {
                        viewStructureNewChild.setDimens(0, 0, 0, 0, 1, 1);
                        viewStructureNewChild.setAutofillValue(AutofillValue.forText(((C1503r) c0417j.f2045k).f5243a));
                    } else {
                        viewStructureNewChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), c2268j.f7795m.height());
                        viewStructureNewChild.setAutofillValue(AutofillValue.forText(c2268j.f7790h));
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        super.onSizeChanged(i4, i5, i6, i7);
        C2254g c2254g = this.f4377A;
        c2254g.f7714b = i4;
        c2254g.f7715c = i5;
        boolean z4 = this.f4387j;
        if (z4 && this.f4384H == 0) {
            c2254g.f7718f = 0;
            c2254g.f7719g = 8192;
        } else {
            c2254g.f7718f = i5;
            c2254g.f7719g = i5;
        }
        if (z4 && this.f4383G == 0) {
            c2254g.f7716d = 0;
            c2254g.f7717e = 8192;
        } else {
            c2254g.f7716d = i4;
            c2254g.f7717e = i4;
        }
        if (this.f4386i.compareAndSet(false, true)) {
            return;
        }
        m2123d();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ByteBuffer byteBuffer;
        if (!m2121b()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        C1164a c1164a = this.f4400w;
        Matrix matrix = C1164a.f4335e;
        c1164a.getClass();
        int actionMasked = motionEvent.getActionMasked();
        int iM2093b = C1164a.m2093b(motionEvent.getActionMasked());
        char c2 = 5;
        boolean z4 = actionMasked == 0 || actionMasked == 5;
        boolean z5 = !z4 && (actionMasked == 1 || actionMasked == 6);
        int toolType = motionEvent.getToolType(motionEvent.getActionIndex());
        if (toolType == 1) {
            c2 = 0;
        } else if (toolType == 2) {
            c2 = 2;
        } else if (toolType == 3) {
            c2 = 1;
        } else if (toolType == 4) {
            c2 = 3;
        }
        int i4 = (z5 && c2 == 0) ? 1 : 0;
        int pointerCount = motionEvent.getPointerCount();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((pointerCount + i4) * 288);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        if (z4) {
            byteBuffer = byteBufferAllocateDirect;
            c1164a.m2094a(motionEvent, motionEvent.getActionIndex(), iM2093b, 0, matrix, byteBuffer, null);
        } else {
            byteBuffer = byteBufferAllocateDirect;
            if (z5) {
                for (int i5 = 0; i5 < pointerCount; i5++) {
                    if (i5 != motionEvent.getActionIndex() && motionEvent.getToolType(i5) == 1) {
                        c1164a.m2094a(motionEvent, i5, 5, 1, matrix, byteBuffer, null);
                    }
                }
                c1164a.m2094a(motionEvent, motionEvent.getActionIndex(), iM2093b, 0, matrix, byteBuffer, null);
                if (i4 != 0) {
                    c1164a.m2094a(motionEvent, motionEvent.getActionIndex(), 2, 0, matrix, byteBuffer, null);
                }
            } else {
                for (int i6 = 0; i6 < pointerCount; i6++) {
                    c1164a.m2094a(motionEvent, i6, iM2093b, (pointerCount << 8) | 2, matrix, byteBuffer, null);
                }
            }
        }
        if (byteBuffer.position() % 288 != 0) {
            throw new AssertionError("Packet position is not on field boundary");
        }
        c1164a.f4336a.f7735a.dispatchPointerDataPacket(byteBuffer, byteBuffer.position());
        return true;
    }

    public void setDelegate(C1178o c1178o) {
        this.f4385I = c1178o;
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    public void setWindowInfoListenerDisplayFeatures(C0843k c0843k) {
        C0834b c0834b = C0834b.f3258l;
        ?? r9 = c0843k.f3284a;
        ArrayList arrayList = new ArrayList();
        for (C0835c c0835c : r9) {
            c0835c.f3265a.m1050a().toString();
            C0459b c0459b = c0835c.f3265a;
            int i4 = 2;
            int i5 = ((c0459b.f2175c - c0459b.f2173a == 0 || c0459b.f2176d - c0459b.f2174b == 0) ? C0834b.f3257k : c0834b) == c0834b ? 3 : 2;
            C0834b c0834b2 = c0835c.f3267c;
            if (c0834b2 != C0834b.f3259m) {
                i4 = c0834b2 == C0834b.f3260n ? 3 : 1;
            }
            arrayList.add(new C2248a(c0459b.m1050a(), i5, i4));
        }
        ArrayList arrayList2 = this.f4377A.f7733u;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        m2123d();
    }
}
