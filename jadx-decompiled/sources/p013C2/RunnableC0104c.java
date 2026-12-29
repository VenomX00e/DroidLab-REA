package p013C2;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.appwidget.AppWidgetHost;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.hardware.camera2.CameraManager;
import android.os.Trace;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.C1742F;
import androidx.lifecycle.C1785y;
import androidx.lifecycle.EnumC1774n;
import com.lightsourcelabs.droidlab.DroidLabTileService;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import com.lightsourcelabs.droidlab.kineticglass.KineticGlassWallpaperService;
import io.flutter.plugin.platform.C2277i;
import java.nio.MappedByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p003A2.C0020c;
import p005B.AbstractC0025a;
import p018D2.C0158A0;
import p018D2.C0175E1;
import p018D2.C0187H1;
import p018D2.C0195J1;
import p018D2.C0203L1;
import p018D2.C0230S1;
import p018D2.C0248X;
import p018D2.C0307j1;
import p018D2.C0337p1;
import p018D2.C0343q2;
import p018D2.ViewOnTouchListenerC0211N1;
import p023E2.C0409b;
import p023E2.C0411d;
import p023E2.C0417j;
import p023E2.C0419l;
import p023E2.C0424q;
import p023E2.C0429v;
import p023E2.EnumC0408a;
import p023E2.EnumC0430w;
import p033G2.C0634c;
import p042I2.C0847a;
import p047J2.C0926g;
import p068O1.CallableC1156t;
import p078Q2.C1274h;
import p080R0.AbstractC1312d;
import p088T0.AbstractC1373g;
import p090T2.C1397d;
import p094V.ViewOnAttachStateChangeListenerC1419c;
import p098W0.AbstractC1435h;
import p102X0.C1456e;
import p109Z1.C1521k;
import p111a.AbstractC1541a;
import p114a2.C1641i;
import p117b.ViewTreeObserverOnDrawListenerC1795i;
import p152i3.C2246m;
import p155j2.C2316a;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2362y;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p173n1.C2569n;
import p176o.C2610s;
import p191r0.C2893B;
import p191r0.C2974r;
import p191r0.C2985w0;
import p191r0.C2987x0;
import p211v3.InterfaceC3202a;
import p213w0.C3248i;
import p213w0.C3252m;
import p213w0.C3255p;
import p213w0.C3259t;
import p216w3.AbstractC3284h;
import p223y0.C3387c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C2.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0104c implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f295i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f296j;

    public /* synthetic */ RunnableC0104c(int i4, Object obj) {
        this.f295i = i4;
        this.f296j = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AccessibilityNodeInfo root;
        AccessibilityNodeInfo accessibilityNodeInfoFindFocus;
        boolean zPerformAction;
        AccessibilityNodeInfo accessibilityNodeInfoFindFocus2;
        boolean zPerformAction2;
        C0187H1 c0187h1;
        TapAccessibilityService tapAccessibilityService;
        boolean zIsEmpty;
        long j4;
        long j5;
        char c2;
        long[] jArr;
        C2610s c2610s;
        C2610s c2610s2;
        int i4;
        long j6;
        int i5;
        int i6 = 8;
        char c4 = 2;
        final int i7 = 1;
        int i8 = 0;
        switch (this.f295i) {
            case 0:
                Toast.makeText(((C0112g) this.f296j).f328a, "CalmScreen is not installed", 0).show();
                return;
            case 1:
                CameraManager cameraManager = (CameraManager) this.f296j;
                try {
                    boolean z4 = false;
                    String str = cameraManager.getCameraIdList()[0];
                    int i9 = 1;
                    while (i9 < 7) {
                        cameraManager.setTorchMode(str, true);
                        Thread.sleep(150L);
                        cameraManager.setTorchMode(str, z4);
                        Thread.sleep(150L);
                        i9++;
                        z4 = false;
                    }
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                DroidLabTileService droidLabTileService = (DroidLabTileService) this.f296j;
                int i10 = DroidLabTileService.f6734i;
                droidLabTileService.m4087a();
                return;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ((C0115h0) this.f296j).m331c();
                return;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                TextToSpeech textToSpeech = (TextToSpeech) this.f296j;
                TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                try {
                    textToSpeech.stop();
                    textToSpeech.shutdown();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                LinearLayout linearLayout = (LinearLayout) this.f296j;
                TapAccessibilityService tapAccessibilityService3 = TapAccessibilityService.f6868F;
                if (tapAccessibilityService3 != null) {
                    AccessibilityNodeInfo accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService3);
                    try {
                        if (accessibilityNodeInfoM2366L != null) {
                            try {
                                accessibilityNodeInfoFindFocus2 = accessibilityNodeInfoM2366L.findFocus(1);
                                break;
                            } catch (Throwable unused2) {
                                accessibilityNodeInfoFindFocus2 = null;
                            }
                            if (accessibilityNodeInfoFindFocus2 != null) {
                                try {
                                    zPerformAction2 = accessibilityNodeInfoFindFocus2.performAction(32768);
                                } catch (Throwable unused3) {
                                    zPerformAction2 = false;
                                }
                                try {
                                    accessibilityNodeInfoFindFocus2.recycle();
                                    break;
                                } catch (Throwable unused4) {
                                }
                                break;
                            } else {
                                zPerformAction2 = false;
                            }
                            try {
                                accessibilityNodeInfoM2366L.recycle();
                                break;
                            } catch (Throwable unused5) {
                            }
                            if (!zPerformAction2) {
                            }
                            Toast.makeText(linearLayout.getContext(), R.string.clipboard_pasted, 0).show();
                            return;
                        }
                        List<AccessibilityWindowInfo> windows = tapAccessibilityService3.getWindows();
                        if (windows != null) {
                            Iterator<AccessibilityWindowInfo> it = windows.iterator();
                            while (it.hasNext()) {
                                try {
                                    root = it.next().getRoot();
                                } catch (Throwable unused6) {
                                    root = null;
                                }
                                if (root != null) {
                                    try {
                                        accessibilityNodeInfoFindFocus = root.findFocus(1);
                                    } catch (Throwable unused7) {
                                        accessibilityNodeInfoFindFocus = null;
                                    }
                                    if (accessibilityNodeInfoFindFocus == null) {
                                        zPerformAction = false;
                                    } else {
                                        try {
                                            zPerformAction = accessibilityNodeInfoFindFocus.performAction(32768);
                                        } catch (Throwable unused8) {
                                            zPerformAction = false;
                                        }
                                        try {
                                            accessibilityNodeInfoFindFocus.recycle();
                                            break;
                                        } catch (Throwable unused9) {
                                        }
                                    }
                                    try {
                                        root.recycle();
                                        break;
                                    } catch (Throwable unused10) {
                                    }
                                    if (zPerformAction) {
                                        Toast.makeText(linearLayout.getContext(), R.string.clipboard_pasted, 0).show();
                                        return;
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    } catch (Throwable unused11) {
                    }
                }
                Toast.makeText(linearLayout.getContext(), R.string.clipboard_copied, 0).show();
                return;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                ((View) this.f296j).setVisibility(8);
                return;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                C0307j1 c0307j1 = (C0307j1) this.f296j;
                AppWidgetHost appWidgetHost = C0337p1.f1581a;
                C0337p1.m763k(c0307j1);
                return;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C0203L1 c0203l1 = (C0203L1) this.f296j;
                c0203l1.m506r();
                C0195J1 c0195j1 = c0203l1.f650e;
                if (c0195j1 == null || (c0187h1 = c0203l1.f651f) == null) {
                    return;
                }
                c0195j1.m473a(c0187h1, c0203l1.m500i("notification_ticker_style", "material_ambient"), c0203l1.m500i("notification_ticker_bg_mode", "solid"), c0203l1.m500i("notification_ticker_solid_bg_color", "midnight_black"), AbstractC3457a.m6058o(c0203l1.m498g("notification_ticker_container_width", 0.7f), 0.55f, 1.0f), AbstractC3457a.m6058o(c0203l1.m498g("notification_ticker_speed", 1.0f), 0.3f, 2.5f), AbstractC3457a.m6059p(c0203l1.m499h(1, "notification_ticker_loops"), 1, 3), c0203l1.m500i("notification_ticker_privacy_mode", "full"), c0203l1.m497f("notification_ticker_show_app_icon", true), c0203l1.m500i("notification_ticker_color_mode", "ice_blue"), c0203l1.m499h(-5388545, "notification_ticker_custom_color"), AbstractC3457a.m6058o(c0203l1.m498g("notification_ticker_font_size", 12.0f), 10.0f, 18.0f), AbstractC3457a.m6058o(c0203l1.m498g("notification_ticker_position_offset", 32.0f), 0.0f, 48.0f), c0203l1.m496e(), c0203l1.f652g, new C0175E1(c0203l1, 1));
                c0195j1.m480h();
                return;
            case 9:
                ((C0195J1) this.f296j).m479g();
                return;
            case 10:
                final C0230S1 c0230s1 = (C0230S1) this.f296j;
                if (!c0230s1.f846u || c0230s1.f845t || c0230s1.f843r) {
                    return;
                }
                c0230s1.m556j(30L, 255);
                if (c0230s1.f845t) {
                    return;
                }
                c0230s1.f845t = true;
                c0230s1.f849x.post(c0230s1.f825C);
                if (c0230s1.f829d == null && (tapAccessibilityService = TapAccessibilityService.f6868F) != null) {
                    Object systemService = tapAccessibilityService.getSystemService("window");
                    AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    c0230s1.f827b = (WindowManager) systemService;
                    try {
                        LinearLayout linearLayout2 = new LinearLayout(tapAccessibilityService);
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(17);
                        int iM551d = c0230s1.m551d(8.0f);
                        linearLayout2.setPadding(iM551d, iM551d, iM551d, iM551d);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(Color.argb(195, 20, 20, 20));
                        gradientDrawable.setCornerRadius(c0230s1.m551d(24.0f));
                        linearLayout2.setBackground(gradientDrawable);
                        linearLayout2.setElevation(c0230s1.m551d(8.0f));
                        final int i11 = 0;
                        FrameLayout frameLayoutM549b = c0230s1.m549b(tapAccessibilityService, "-", new InterfaceC3202a() { // from class: D2.Q1
                            @Override // p211v3.InterfaceC3202a
                            /* JADX INFO: renamed from: a */
                            public final Object mo135a() {
                                switch (i11) {
                                    case 0:
                                        c0230s1.m548a(false);
                                        break;
                                    default:
                                        c0230s1.m548a(true);
                                        break;
                                }
                                return C2246m.f7694a;
                            }
                        });
                        TextView textView = new TextView(tapAccessibilityService);
                        textView.setText(String.format("%.2fx", Arrays.copyOf(new Object[]{Float.valueOf(c0230s1.f839n)}, 1)));
                        textView.setTextColor(-1);
                        textView.setTextSize(2, 14.0f);
                        textView.setGravity(17);
                        textView.setPadding(c0230s1.m551d(16.0f), 0, c0230s1.m551d(16.0f), 0);
                        textView.setTypeface(Typeface.create("sans-serif-bold", 0));
                        FrameLayout frameLayoutM549b2 = c0230s1.m549b(tapAccessibilityService, "+", new InterfaceC3202a() { // from class: D2.Q1
                            @Override // p211v3.InterfaceC3202a
                            /* JADX INFO: renamed from: a */
                            public final Object mo135a() {
                                switch (i7) {
                                    case 0:
                                        c0230s1.m548a(false);
                                        break;
                                    default:
                                        c0230s1.m548a(true);
                                        break;
                                }
                                return C2246m.f7694a;
                            }
                        });
                        linearLayout2.addView(frameLayoutM549b);
                        linearLayout2.addView(textView);
                        linearLayout2.addView(frameLayoutM549b2);
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2032, 262184, -3);
                        layoutParams.gravity = 81;
                        layoutParams.x = 0;
                        layoutParams.y = c0230s1.m551d(80.0f);
                        linearLayout2.setOnTouchListener(new ViewOnTouchListenerC0211N1(c0230s1));
                        WindowManager windowManager = c0230s1.f827b;
                        if (windowManager != null) {
                            windowManager.addView(linearLayout2, layoutParams);
                        }
                        c0230s1.f829d = linearLayout2;
                    } catch (Exception e4) {
                        AbstractC0025a.m60v("Failed to display speed panel: ", e4.getMessage(), "ScrollAssistManager");
                    }
                    break;
                }
                c0230s1.m557k();
                return;
            case 11:
                C0343q2 c0343q2 = (C0343q2) this.f296j;
                if (c0343q2.f1670d != null) {
                    c0343q2.m823v();
                    return;
                }
                return;
            case 12:
                C0248X c0248x = (C0248X) this.f296j;
                if (c0248x != null) {
                    c0248x.m605a(0);
                    return;
                }
                return;
            case 13:
                C0409b c0409b = (C0409b) this.f296j;
                if (c0409b.f1984i == EnumC0408a.f1971j) {
                    c0409b.f1984i = EnumC0408a.f1974m;
                    C0020c c0020c = c0409b.f1976a;
                    float fM961a = c0409b.m961a(c0409b.f1985j, c0409b.f1986k);
                    C0411d c0411d = (C0411d) c0020c.f43j;
                    int iIntValue = C0411d.m962a(c0411d, fM961a).intValue();
                    c0411d.f2000i.m21i(c0411d.f2004m.f2068g);
                    ((C0429v) c0411d.f2017z.get(iIntValue)).m1000a(1.0f, 0.0f);
                    C0020c c0020c2 = c0411d.f2001j;
                    EnumC0430w enumC0430w = (EnumC0430w) c0411d.f2005n.get(iIntValue);
                    C0419l c0419l = (C0419l) c0020c2.f43j;
                    C0424q c0424q = c0419l.f2050b;
                    AbstractC3284h.m5898e(enumC0430w, "parameter");
                    EnumC0430w enumC0430w2 = EnumC0430w.f2117i;
                    if (enumC0430w == enumC0430w2) {
                        c0424q.m997e(enumC0430w);
                        if (c0424q.f2089c.getValue() == enumC0430w2) {
                            float[] fArr = c0424q.f2088b;
                            if (fArr.length == 0) {
                                throw new NoSuchElementException();
                            }
                            float f = fArr[0];
                            int length = fArr.length - 1;
                            if (length != 0) {
                                float fAbs = Math.abs(f - c0424q.f2093g);
                                if (1 <= length) {
                                    while (true) {
                                        float f4 = fArr[i7];
                                        float fAbs2 = Math.abs(f4 - c0424q.f2093g);
                                        if (Float.compare(fAbs, fAbs2) > 0) {
                                            f = f4;
                                            fAbs = fAbs2;
                                        }
                                        if (i7 != length) {
                                            i7++;
                                        }
                                    }
                                }
                            }
                            c0424q.f2093g = f;
                            c0424q.m995b();
                            c0424q.m996d();
                        }
                        C0411d c0411d2 = c0419l.f2055g;
                        if (c0411d2 != null) {
                            c0411d2.setActiveParameter((EnumC0430w) c0424q.f2090d.getValue());
                        }
                    } else {
                        c0424q.m997e(enumC0430w);
                        C0411d c0411d3 = c0419l.f2055g;
                        if (c0411d3 != null) {
                            c0411d3.setActiveParameter((EnumC0430w) c0424q.f2090d.getValue());
                        }
                    }
                    c0419l.m991h();
                    return;
                }
                return;
            case 14:
                ((C0158A0) this.f296j).mo135a();
                return;
            case 15:
                ConcurrentHashMap concurrentHashMap = ((C0634c) this.f296j).f2640c;
                try {
                    concurrentHashMap.put("crt_power_down", C0634c.m1230b());
                    concurrentHashMap.put("mechanical_click", C0634c.m1232d());
                    concurrentHashMap.put("digital_shutdown", C0634c.m1231c());
                    concurrentHashMap.put("camera_shutter", C0634c.m1229a());
                    concurrentHashMap.put("vhs_power_down", C0634c.m1234f());
                    concurrentHashMap.put("scifi_shutdown", C0634c.m1233e());
                    return;
                } catch (Exception e5) {
                    AbstractC0025a.m60v("Failed pregenerating audio buffers: ", e5.getMessage(), "FxAudioHapticHelper");
                    return;
                }
            case 16:
                KineticGlassWallpaperService kineticGlassWallpaperService = (KineticGlassWallpaperService) this.f296j;
                if (C0847a.m1625a(kineticGlassWallpaperService) || C0847a.m1626b(kineticGlassWallpaperService)) {
                    return;
                }
                try {
                    WallpaperManager wallpaperManager = WallpaperManager.getInstance(kineticGlassWallpaperService);
                    WallpaperInfo wallpaperInfo = wallpaperManager.getWallpaperInfo();
                    if (AbstractC3284h.m5894a(wallpaperInfo != null ? wallpaperInfo.getPackageName() : null, kineticGlassWallpaperService.getPackageName()) && AbstractC3284h.m5894a(wallpaperInfo.getServiceName(), KineticGlassWallpaperService.class.getName())) {
                        wallpaperManager.clear(1);
                        return;
                    }
                    return;
                } catch (Exception unused12) {
                    return;
                }
            case 17:
                ((C0926g) this.f296j).getClass();
                Log.d("DroidLab.ProximityReader", "Notification readout window expired. Triggering sensor refresh.");
                GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
                if (gestureDetectionService != null) {
                    gestureDetectionService.f6758J0.post(new RunnableC0130q(gestureDetectionService, i7));
                    return;
                }
                return;
            case 18:
                C1274h c1274h = (C1274h) this.f296j;
                ExecutorService executorService = c1274h.f4625a;
                ConcurrentLinkedQueue concurrentLinkedQueue = c1274h.f4626b;
                AtomicBoolean atomicBoolean = c1274h.f4627c;
                if (atomicBoolean.compareAndSet(false, true)) {
                    int i12 = 18;
                    try {
                        Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                        if (runnable != null) {
                            runnable.run();
                        }
                        if (zIsEmpty) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        atomicBoolean.set(false);
                        if (!concurrentLinkedQueue.isEmpty()) {
                            executorService.execute(new RunnableC0104c(i12, c1274h));
                        }
                    }
                    break;
                }
                return;
            case 19:
                ((C1397d) ((CallableC1156t) this.f296j).f4318c).f5001e.prefetchDefaultFontManager();
                return;
            case 20:
                ViewOnAttachStateChangeListenerC1419c viewOnAttachStateChangeListenerC1419c = (ViewOnAttachStateChangeListenerC1419c) this.f296j;
                boolean zM2516g = viewOnAttachStateChangeListenerC1419c.m2516g();
                C2610s c2610s3 = viewOnAttachStateChangeListenerC1419c.f5042v;
                C2974r c2974r = viewOnAttachStateChangeListenerC1419c.f5029i;
                if (zM2516g) {
                    c2974r.m5673s(true);
                    viewOnAttachStateChangeListenerC1419c.m2520k(c2974r.getSemanticsOwner().m5852a(), viewOnAttachStateChangeListenerC1419c.f5043w);
                    viewOnAttachStateChangeListenerC1419c.m2518i(c2974r.getSemanticsOwner().m5852a(), viewOnAttachStateChangeListenerC1419c.f5043w);
                    C2610s c2610sM2515f = viewOnAttachStateChangeListenerC1419c.m2515f();
                    int[] iArr = c2610sM2515f.f8939b;
                    long[] jArr2 = c2610sM2515f.f8938a;
                    int length2 = jArr2.length - 2;
                    long j7 = 255;
                    if (length2 >= 0) {
                        int i13 = 0;
                        j5 = 128;
                        while (true) {
                            long j8 = jArr2[i13];
                            char c5 = c4;
                            c2 = 7;
                            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                int i15 = i8;
                                while (i15 < i14) {
                                    if ((j8 & j7) < 128) {
                                        j6 = j7;
                                        int i16 = iArr[(i13 << 3) + i15];
                                        C2985w0 c2985w0 = (C2985w0) c2610s3.m5044e(i16);
                                        C2987x0 c2987x0 = (C2987x0) c2610sM2515f.m5044e(i16);
                                        C3252m c3252m = c2987x0 != null ? c2987x0.f10286a : null;
                                        if (c3252m == null) {
                                            AbstractC2350m.m4567E("no value for specified key");
                                            throw null;
                                        }
                                        i5 = i6;
                                        int i17 = c3252m.f11042g;
                                        C3248i c3248i = c3252m.f11039d;
                                        c2610s2 = c2610sM2515f;
                                        LinkedHashMap linkedHashMap = c3248i.f11031i;
                                        if (c2985w0 == null) {
                                            Iterator it2 = c3248i.iterator();
                                            while (it2.hasNext()) {
                                                Object key = ((Map.Entry) it2.next()).getKey();
                                                int i18 = i15;
                                                C3259t c3259t = C3255p.f11081t;
                                                if (AbstractC3284h.m5894a(key, c3259t)) {
                                                    Object obj = linkedHashMap.get(c3259t);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    viewOnAttachStateChangeListenerC1419c.m2519j(i17, String.valueOf(list != null ? (C3387c) AbstractC2349l.m4548T(list) : null));
                                                }
                                                i15 = i18;
                                            }
                                            i4 = i15;
                                        } else {
                                            i4 = i15;
                                            Iterator it3 = c3248i.iterator();
                                            while (it3.hasNext()) {
                                                C3259t c3259t2 = (C3259t) ((Map.Entry) it3.next()).getKey();
                                                Iterator it4 = it3;
                                                C3259t c3259t3 = C3255p.f11081t;
                                                if (AbstractC3284h.m5894a(c3259t2, c3259t3)) {
                                                    Object obj2 = c2985w0.f10280a.f11031i.get(c3259t3);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list2 = (List) obj2;
                                                    C3387c c3387c = list2 != null ? (C3387c) AbstractC2349l.m4548T(list2) : null;
                                                    Object obj3 = linkedHashMap.get(c3259t3);
                                                    if (obj3 == null) {
                                                        obj3 = null;
                                                    }
                                                    List list3 = (List) obj3;
                                                    C3387c c3387c2 = list3 != null ? (C3387c) AbstractC2349l.m4548T(list3) : null;
                                                    if (!AbstractC3284h.m5894a(c3387c, c3387c2)) {
                                                        viewOnAttachStateChangeListenerC1419c.m2519j(i17, String.valueOf(c3387c2));
                                                    }
                                                }
                                                it3 = it4;
                                            }
                                        }
                                    } else {
                                        c2610s2 = c2610sM2515f;
                                        i4 = i15;
                                        j6 = j7;
                                        i5 = i6;
                                    }
                                    j8 >>= i5;
                                    i15 = i4 + 1;
                                    i6 = i5;
                                    j7 = j6;
                                    c2610sM2515f = c2610s2;
                                }
                                c2610s = c2610sM2515f;
                                j4 = j7;
                                if (i14 == i6) {
                                }
                            } else {
                                c2610s = c2610sM2515f;
                                j4 = j7;
                            }
                            if (i13 != length2) {
                                i13++;
                                c4 = c5;
                                j7 = j4;
                                c2610sM2515f = c2610s;
                                i6 = 8;
                                i8 = 0;
                            }
                        }
                    } else {
                        j4 = 255;
                        j5 = 128;
                        c2 = 7;
                    }
                    c2610s3.m5040a();
                    C2610s c2610sM2515f2 = viewOnAttachStateChangeListenerC1419c.m2515f();
                    int[] iArr2 = c2610sM2515f2.f8939b;
                    Object[] objArr = c2610sM2515f2.f8940c;
                    long[] jArr3 = c2610sM2515f2.f8938a;
                    int length3 = jArr3.length - 2;
                    if (length3 >= 0) {
                        int i19 = 0;
                        while (true) {
                            long j9 = jArr3[i19];
                            if ((((~j9) << c2) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i20 = 8 - ((~(i19 - length3)) >>> 31);
                                int i21 = 0;
                                while (i21 < i20) {
                                    if ((j9 & j4) < j5) {
                                        int i22 = (i19 << 3) + i21;
                                        c2610s3.m5047h(iArr2[i22], new C2985w0(((C2987x0) objArr[i22]).f10286a, viewOnAttachStateChangeListenerC1419c.m2515f()));
                                    }
                                    j9 >>= 8;
                                    i21++;
                                    jArr3 = jArr3;
                                }
                                jArr = jArr3;
                                if (i20 == 8) {
                                }
                            } else {
                                jArr = jArr3;
                            }
                            if (i19 != length3) {
                                i19++;
                                jArr3 = jArr;
                            }
                        }
                    }
                    viewOnAttachStateChangeListenerC1419c.f5043w = new C2985w0(c2974r.getSemanticsOwner().m5852a(), viewOnAttachStateChangeListenerC1419c.m2515f());
                    viewOnAttachStateChangeListenerC1419c.f5044x = false;
                    return;
                }
                return;
            case 21:
                C1521k c1521k = (C1521k) this.f296j;
                ((C1641i) c1521k.f5309d).m3209f(new C0090P(9, c1521k));
                return;
            case 22:
                C1742F c1742f = (C1742F) this.f296j;
                C1785y c1785y = c1742f.f6070n;
                if (c1742f.f6066j == 0) {
                    c1742f.f6067k = true;
                    c1785y.m3602e(EnumC1774n.ON_PAUSE);
                }
                if (c1742f.f6065i == 0 && c1742f.f6067k) {
                    c1785y.m3602e(EnumC1774n.ON_STOP);
                    c1742f.f6068l = true;
                    return;
                }
                return;
            case 23:
                ViewTreeObserverOnDrawListenerC1795i viewTreeObserverOnDrawListenerC1795i = (ViewTreeObserverOnDrawListenerC1795i) this.f296j;
                AbstractC3284h.m5898e(viewTreeObserverOnDrawListenerC1795i, "this$0");
                Runnable runnable2 = viewTreeObserverOnDrawListenerC1795i.f6266j;
                if (runnable2 != null) {
                    runnable2.run();
                    viewTreeObserverOnDrawListenerC1795i.f6266j = null;
                    return;
                }
                return;
            case 24:
                ((C2277i) this.f296j).m4434d(false);
                return;
            case 25:
                C2569n c2569n = (C2569n) this.f296j;
                synchronized (c2569n.f8823d) {
                    try {
                        if (c2569n.f8827h == null) {
                            return;
                        }
                        try {
                            C1456e c1456eM4969c = c2569n.m4969c();
                            int i23 = c1456eM4969c.f5110e;
                            if (i23 == 2) {
                                synchronized (c2569n.f8823d) {
                                }
                            }
                            if (i23 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i23 + ")");
                            }
                            try {
                                int i24 = AbstractC1435h.f5056a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                C2316a c2316a = c2569n.f8822c;
                                Context context = c2569n.f8820a;
                                c2316a.getClass();
                                Typeface typefaceMo2398l = AbstractC1373g.f4925a.mo2398l(context, new C1456e[]{c1456eM4969c}, 0);
                                MappedByteBuffer mappedByteBufferM2808N = AbstractC1541a.m2808N(c2569n.f8820a, c1456eM4969c.f5106a);
                                if (mappedByteBufferM2808N == null || typefaceMo2398l == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    C0417j c0417j = new C0417j(typefaceMo2398l, AbstractC2517d.m4925r(mappedByteBufferM2808N));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (c2569n.f8823d) {
                                        try {
                                            AbstractC2362y abstractC2362y = c2569n.f8827h;
                                            if (abstractC2362y != null) {
                                                abstractC2362y.mo4643m(c0417j);
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                        break;
                                    }
                                    c2569n.m4968b();
                                    return;
                                } catch (Throwable th2) {
                                    int i25 = AbstractC1435h.f5056a;
                                    Trace.endSection();
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                int i26 = AbstractC1435h.f5056a;
                                Trace.endSection();
                                throw th3;
                            }
                            break;
                        } catch (Throwable th4) {
                            synchronized (c2569n.f8823d) {
                                try {
                                    AbstractC2362y abstractC2362y2 = c2569n.f8827h;
                                    if (abstractC2362y2 != null) {
                                        abstractC2362y2.mo4642l(th4);
                                    }
                                    c2569n.m4968b();
                                    return;
                                } catch (Throwable th5) {
                                    throw th5;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 26:
                C2974r c2974r2 = (C2974r) this.f296j;
                c2974r2.f10254z0 = false;
                MotionEvent motionEvent = c2974r2.f10242t0;
                AbstractC3284h.m5895b(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
                }
                c2974r2.m5664F(motionEvent);
                return;
            default:
                C2893B c2893b = (C2893B) this.f296j;
                Trace.beginSection("measureAndLayout");
                try {
                    c2893b.f9896d.m5673s(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        c2893b.m5539i();
                        Trace.endSection();
                        c2893b.f9892J = false;
                        return;
                    } catch (Throwable th7) {
                        Trace.endSection();
                        throw th7;
                    }
                } catch (Throwable th8) {
                    Trace.endSection();
                    throw th8;
                }
        }
    }
}
