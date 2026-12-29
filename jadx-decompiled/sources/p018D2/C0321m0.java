package p018D2;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.lightsourcelabs.droidlab.ambient.EdgeLightingActivity;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0443m;
import p060M2.AbstractC1082f;
import p060M2.InterfaceC1078b;
import p071P.C1192b;
import p093U1.C1415e;
import p095V1.InterfaceC1421b;
import p105Y1.C1483b;
import p109Z1.C1513c;
import p114a2.InterfaceC1636d;
import p120b2.InterfaceC1844c;
import p147h3.InterfaceC2156a;
import p156j3.AbstractC2362y;
import p191r0.C2941a0;
import p216w3.AbstractC3284h;
import p223y0.C3395k;
import p223y0.InterfaceC3396l;
import p226y3.AbstractC3457a;
import p228z0.C3474j;

/* JADX INFO: renamed from: D2.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0321m0 implements InterfaceC1421b, InterfaceC3396l {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1419i;

    /* JADX INFO: renamed from: j */
    public final Object f1420j;

    /* JADX INFO: renamed from: k */
    public Object f1421k;

    /* JADX INFO: renamed from: l */
    public Object f1422l;

    /* JADX INFO: renamed from: m */
    public Object f1423m;

    /* JADX INFO: renamed from: n */
    public Object f1424n;

    public C0321m0(ContextWrapper contextWrapper) {
        this.f1419i = 0;
        AbstractC3284h.m5898e(contextWrapper, "context");
        this.f1420j = contextWrapper;
        this.f1424n = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: f */
    public static Float m691f(SharedPreferences sharedPreferences, String str) {
        Float fM1030X;
        Object obj = sharedPreferences.getAll().get(str);
        if (obj != null) {
            if (obj instanceof Number) {
                fM1030X = Float.valueOf(((Number) obj).floatValue());
            } else {
                fM1030X = obj instanceof String ? AbstractC0443m.m1030X(AbstractC0437g.m1021t0((String) obj, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) : null;
            }
            if (fM1030X != null) {
                return Float.valueOf(AbstractC3457a.m6058o(fM1030X.floatValue(), 0.0f, 120.0f));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static void m692h(final C0321m0 c0321m0, final String str, final String str2, String str3, String str4, String str5, boolean z4, Boolean bool, final Integer num, Float f, Boolean bool2, Float f4, int i4) {
        if ((i4 & 4) != 0) {
            str3 = null;
        }
        if ((i4 & 8) != 0) {
            str4 = null;
        }
        if ((i4 & 16) != 0) {
            str5 = null;
        }
        if ((i4 & 32) != 0) {
            z4 = false;
        }
        if ((i4 & 64) != 0) {
            bool = null;
        }
        if ((i4 & 256) != 0) {
            f = null;
        }
        if ((i4 & 512) != 0) {
            bool2 = null;
        }
        if ((i4 & 1024) != 0) {
            f4 = null;
        }
        final String str6 = str4;
        final Boolean bool3 = bool;
        final Boolean bool4 = bool2;
        final String str7 = str3;
        final Float f5 = f;
        final boolean z5 = z4;
        final String str8 = str5;
        final Float f6 = f4;
        Runnable runnable = new Runnable() { // from class: D2.k0
            /* JADX WARN: Code duplicated, block: B:104:0x0286 A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:3:0x001a, B:6:0x0029, B:14:0x003b, B:20:0x004a, B:24:0x0059, B:26:0x006e, B:29:0x0083, B:31:0x009e, B:37:0x00bb, B:41:0x00da, B:48:0x0102, B:54:0x0116, B:102:0x0245, B:104:0x0286, B:105:0x028f, B:109:0x02a0, B:101:0x0232, B:61:0x0150, B:63:0x0156, B:65:0x015c, B:67:0x0162, B:68:0x0165, B:70:0x018f, B:71:0x0192, B:73:0x019a, B:79:0x01de, B:81:0x01e6, B:82:0x01e9, B:84:0x01ed, B:88:0x01f8, B:89:0x0203, B:74:0x01ce, B:76:0x01d4, B:78:0x01db, B:43:0x00e1, B:45:0x00f8, B:38:0x00c0, B:30:0x0095, B:21:0x004f, B:106:0x029b, B:92:0x020e, B:94:0x0214, B:96:0x021a, B:99:0x0220), top: B:117:0x001a, inners: #0, #1 }] */
            @Override // java.lang.Runnable
            public final void run() {
                Float fM691f;
                boolean zBooleanValue;
                float fFloatValue;
                long j4;
                long j5;
                Float f7;
                PowerManager powerManager;
                String str9;
                String str10;
                Intent intent;
                PowerManager.WakeLock wakeLock;
                View c0331o0;
                final C0321m0 c0321m1 = this.f1325i;
                Context context = (Context) c0321m1.f1420j;
                String str11 = str6;
                String str12 = str8;
                try {
                    Handler handler = (Handler) c0321m1.f1424n;
                    SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
                    String string = str;
                    String str13 = (string == null && (string = sharedPreferences.getString("flutter.feature_config_edge_lighting_color", "Neon Dream")) == null) ? "Neon Dream" : string;
                    String string2 = str2;
                    String str14 = (string2 == null && (string2 = sharedPreferences.getString("flutter.feature_config_edge_lighting_style", "Pulse")) == null) ? "Pulse" : string2;
                    Boolean bool5 = bool3;
                    boolean zBooleanValue2 = bool5 != null ? bool5.booleanValue() : sharedPreferences.getBoolean("flutter.feature_config_edge_lighting_show_app_info", true);
                    Integer num2 = num;
                    int iM6059p = num2 != null ? AbstractC3457a.m6059p(num2.intValue(), 1, 4) : 1;
                    String str15 = "flutter.edge_lighting_profile_" + iM6059p + "_corner_radius";
                    Float f8 = f5;
                    if (f8 != null) {
                        fM691f = Float.valueOf(AbstractC3457a.m6058o(f8.floatValue(), 0.0f, 120.0f));
                    } else {
                        AbstractC3284h.m5895b(sharedPreferences);
                        fM691f = C0321m0.m691f(sharedPreferences, str15);
                    }
                    String string3 = sharedPreferences.getString("flutter.edge_lighting_profile_" + iM6059p + "_app_info_position", "center");
                    String str16 = string3 != null ? string3 : "center";
                    Boolean bool6 = bool4;
                    if (bool6 != null) {
                        zBooleanValue = bool6.booleanValue();
                    } else {
                        zBooleanValue = sharedPreferences.getBoolean("flutter.edge_lighting_profile_" + iM6059p + "_custom_timeout_enabled", false);
                    }
                    Float f9 = f6;
                    if (f9 != null) {
                        fFloatValue = f9.floatValue();
                    } else {
                        Float fM691f2 = C0321m0.m691f(sharedPreferences, "flutter.edge_lighting_profile_" + iM6059p + "_screen_timeout_seconds");
                        fFloatValue = fM691f2 != null ? fM691f2.floatValue() : 10.0f;
                    }
                    try {
                        try {
                            if (zBooleanValue) {
                                j4 = 3500;
                                j5 = (long) (fFloatValue * 1000.0f);
                                if (j5 >= 3500) {
                                    f7 = fM691f;
                                    Object systemService = context.getSystemService("keyguard");
                                    String str17 = str16;
                                    AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
                                    KeyguardManager keyguardManager = (KeyguardManager) systemService;
                                    Object systemService2 = context.getSystemService("power");
                                    AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                                    powerManager = (PowerManager) systemService2;
                                    int i5 = Build.VERSION.SDK_INT;
                                    boolean zIsInteractive = powerManager.isInteractive();
                                    boolean zIsKeyguardLocked = keyguardManager.isKeyguardLocked();
                                    float f10 = fFloatValue;
                                    str9 = str7;
                                    if (!zIsKeyguardLocked || !zIsInteractive || z5) {
                                        str10 = str9;
                                        wakeLock = (PowerManager.WakeLock) c0321m1.f1423m;
                                        if (wakeLock != null && wakeLock.isHeld()) {
                                            wakeLock.release();
                                        }
                                        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(805306378, "DroidLab:EdgeLightingWakeLock");
                                        wakeLockNewWakeLock.acquire(j5 + 2000);
                                        c0321m1.f1423m = wakeLockNewWakeLock;
                                        Log.d("DroidLab.EdgeLighting", "Device is locked/off. Launching translucent lockscreen Activity over keyguard.");
                                        intent = new Intent(context, (Class<?>) EdgeLightingActivity.class);
                                        intent.putExtra("PRESET", str13);
                                        intent.putExtra("STYLE", str14);
                                        intent.putExtra("PACKAGE_NAME", str10);
                                        intent.putExtra("TITLE", str11);
                                        intent.putExtra("TEXT", str12);
                                        intent.putExtra("SHOW_APP_INFO", zBooleanValue2);
                                        intent.putExtra("PROFILE_ID", iM6059p);
                                        intent.putExtra("CUSTOM_TIMEOUT_ENABLED", zBooleanValue);
                                        intent.putExtra("SCREEN_TIMEOUT_SECONDS", f10);
                                        if (f7 != null) {
                                            intent.putExtra("CORNER_RADIUS_DP", f7.floatValue());
                                        }
                                        intent.putExtra("APP_INFO_POSITION", str17);
                                        intent.addFlags(881197056);
                                        context.startActivity(intent);
                                        return;
                                    }
                                    if (!Settings.canDrawOverlays(context)) {
                                        Log.w("DroidLab.EdgeLighting", "SYSTEM_ALERT_WINDOW permission not granted. Skipping Edge Lighting overlay.");
                                        return;
                                    }
                                    if (((View) c0321m1.f1422l) != null) {
                                        c0321m1.m698g();
                                    }
                                    Object systemService3 = context.getSystemService("window");
                                    AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.view.WindowManager");
                                    c0321m1.f1421k = (WindowManager) systemService3;
                                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 525208, -3);
                                    layoutParams.gravity = 8388659;
                                    if (i5 >= 28) {
                                        layoutParams.layoutInDisplayCutoutMode = 1;
                                    }
                                    InterfaceC1078b interfaceC1078bM1963c = AbstractC1082f.m1963c(str13);
                                    if (interfaceC1078bM1963c != null) {
                                        C0296h0 c0296h0 = new C0296h0(context);
                                        Context context2 = c0296h0.getContext();
                                        AbstractC3284h.m5897d(context2, "getContext(...)");
                                        C2941a0 c2941a0 = new C2941a0(context2);
                                        c2941a0.setContent(new C1192b(1608173107, true, new C0301i0(sharedPreferences, str9, c2941a0, f7, interfaceC1078bM1963c, 1)));
                                        c0296h0.addView(c2941a0, new FrameLayout.LayoutParams(-1, -1));
                                        c0331o0 = c0296h0;
                                    } else {
                                        c0331o0 = new C0331o0(context, str13, str14, f7 != null ? f7.floatValue() : 32.0f);
                                    }
                                    c0321m1.f1422l = c0331o0;
                                    WindowManager windowManager = (WindowManager) c0321m1.f1421k;
                                    if (windowManager != null) {
                                        windowManager.addView(c0331o0, layoutParams);
                                    }
                                    if (c0331o0 instanceof C0331o0) {
                                        ((C0331o0) c0331o0).m700b();
                                    }
                                    if (zBooleanValue && j5 > j4) {
                                        final int i6 = 0;
                                        handler.postDelayed(new Runnable() { // from class: D2.l0
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (i6) {
                                                    case 0:
                                                        try {
                                                            View view = (View) c0321m1.f1422l;
                                                            if (view != null) {
                                                                view.setVisibility(8);
                                                            }
                                                        } catch (Exception unused) {
                                                            return;
                                                        }
                                                        break;
                                                    default:
                                                        c0321m1.m698g();
                                                        break;
                                                }
                                            }
                                        }, j4);
                                    }
                                    final int i7 = 1;
                                    handler.postDelayed(new Runnable() { // from class: D2.l0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i7) {
                                                case 0:
                                                    try {
                                                        View view = (View) c0321m1.f1422l;
                                                        if (view != null) {
                                                            view.setVisibility(8);
                                                        }
                                                    } catch (Exception unused) {
                                                        return;
                                                    }
                                                    break;
                                                default:
                                                    c0321m1.m698g();
                                                    break;
                                            }
                                        }
                                    }, j5);
                                    return;
                                }
                                AbstractC0025a.m54p("Failed to show Edge Lighting overlay: ", e.getMessage(), "DroidLab.EdgeLighting", e);
                            }
                            j4 = 3500;
                            wakeLock = (PowerManager.WakeLock) c0321m1.f1423m;
                            if (wakeLock != null) {
                                wakeLock.release();
                            }
                            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(805306378, "DroidLab:EdgeLightingWakeLock");
                            wakeLockNewWakeLock2.acquire(j5 + 2000);
                            c0321m1.f1423m = wakeLockNewWakeLock2;
                        } catch (Exception e2) {
                            Log.e("DroidLab.EdgeLighting", "Failed to acquire wake lock for edge lighting: " + e2.getMessage());
                        }
                        context.startActivity(intent);
                        return;
                    } catch (Exception e4) {
                        Log.e("DroidLab.EdgeLighting", "Failed to launch EdgeLightingActivity: " + e4.getMessage());
                        return;
                    }
                    j5 = j4;
                    f7 = fM691f;
                    Object systemService4 = context.getSystemService("keyguard");
                    String str18 = str16;
                    AbstractC3284h.m5896c(systemService4, "null cannot be cast to non-null type android.app.KeyguardManager");
                    KeyguardManager keyguardManager2 = (KeyguardManager) systemService4;
                    Object systemService5 = context.getSystemService("power");
                    AbstractC3284h.m5896c(systemService5, "null cannot be cast to non-null type android.os.PowerManager");
                    powerManager = (PowerManager) systemService5;
                    int i8 = Build.VERSION.SDK_INT;
                    boolean zIsInteractive2 = powerManager.isInteractive();
                    boolean zIsKeyguardLocked2 = keyguardManager2.isKeyguardLocked();
                    float f11 = fFloatValue;
                    str9 = str7;
                    str10 = !zIsKeyguardLocked2 ? str9 : str9;
                    Log.d("DroidLab.EdgeLighting", "Device is locked/off. Launching translucent lockscreen Activity over keyguard.");
                    intent = new Intent(context, (Class<?>) EdgeLightingActivity.class);
                    intent.putExtra("PRESET", str13);
                    intent.putExtra("STYLE", str14);
                    intent.putExtra("PACKAGE_NAME", str10);
                    intent.putExtra("TITLE", str11);
                    intent.putExtra("TEXT", str12);
                    intent.putExtra("SHOW_APP_INFO", zBooleanValue2);
                    intent.putExtra("PROFILE_ID", iM6059p);
                    intent.putExtra("CUSTOM_TIMEOUT_ENABLED", zBooleanValue);
                    intent.putExtra("SCREEN_TIMEOUT_SECONDS", f11);
                    if (f7 != null) {
                        intent.putExtra("CORNER_RADIUS_DP", f7.floatValue());
                    }
                    intent.putExtra("APP_INFO_POSITION", str18);
                    intent.addFlags(881197056);
                } catch (Exception e5) {
                    AbstractC0025a.m54p("Failed to show Edge Lighting overlay: ", e5.getMessage(), "DroidLab.EdgeLighting", e5);
                }
            }
        };
        if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
            runnable.run();
        } else {
            ((Handler) c0321m0.f1424n).post(runnable);
        }
    }

    @Override // p223y0.InterfaceC3396l
    /* JADX INFO: renamed from: a */
    public boolean mo693a() {
        ArrayList arrayList = (ArrayList) this.f1424n;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((C3395k) arrayList.get(i4)).f11484a.mo693a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i3.d, java.lang.Object] */
    @Override // p223y0.InterfaceC3396l
    /* JADX INFO: renamed from: b */
    public float mo694b() {
        return ((Number) this.f1423m.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: c */
    public float m695c(int i4, boolean z4) {
        Layout layout = (Layout) this.f1420j;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i4));
        if (i4 > lineEnd) {
            i4 = lineEnd;
        }
        return z4 ? layout.getPrimaryHorizontal(i4) : layout.getSecondaryHorizontal(i4);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0183  */
    /* JADX WARN: Code duplicated, block: B:90:0x0189  */
    /* JADX WARN: Code duplicated, block: B:91:0x018c  */
    /* JADX INFO: renamed from: d */
    public float m696d(int i4, boolean z4, boolean z5) {
        int lineForOffset;
        int i5;
        int i6;
        boolean z6;
        Bidi bidi;
        char[] cArr;
        boolean z7;
        int iM697e = i4;
        ArrayList arrayList = (ArrayList) this.f1421k;
        Layout layout = (Layout) this.f1420j;
        if (!z5) {
            return m695c(i4, z4);
        }
        if (iM697e <= 0) {
            lineForOffset = 0;
        } else {
            if (iM697e >= layout.getText().length()) {
                lineForOffset = layout.getLineCount();
            } else {
                lineForOffset = layout.getLineForOffset(iM697e);
                int lineStart = layout.getLineStart(lineForOffset);
                int lineEnd = layout.getLineEnd(lineForOffset);
                if (lineStart == iM697e || lineEnd == iM697e) {
                    if (lineStart == iM697e) {
                        if (z5) {
                        }
                    } else if (!z5) {
                        lineForOffset++;
                    }
                }
            }
            lineForOffset--;
        }
        int lineStart2 = layout.getLineStart(lineForOffset);
        int lineEnd2 = layout.getLineEnd(lineForOffset);
        if (iM697e != lineStart2 && iM697e != lineEnd2) {
            return m695c(i4, z4);
        }
        if (iM697e == 0 || iM697e == layout.getText().length()) {
            return m695c(i4, z4);
        }
        Integer numValueOf = Integer.valueOf(iM697e);
        int size = arrayList.size();
        AbstractC3284h.m5898e(arrayList, "<this>");
        int size2 = arrayList.size();
        if (size < 0) {
            throw new IllegalArgumentException(AbstractC0025a.m46h(size, "fromIndex (0) is greater than toIndex (", ")."));
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
        }
        int i7 = size - 1;
        int i8 = 0;
        while (true) {
            if (i8 > i7) {
                i5 = -(i8 + 1);
                break;
            }
            i5 = (i8 + i7) >>> 1;
            int iM4633d = AbstractC2362y.m4633d((Comparable) arrayList.get(i5), numValueOf);
            if (iM4633d >= 0) {
                if (iM4633d <= 0) {
                    break;
                }
                i7 = i5 - 1;
            } else {
                i8 = i5 + 1;
            }
        }
        int i9 = i5 < 0 ? -(i5 + 1) : i5 + 1;
        if (z5 && i9 > 0) {
            int i10 = i9 - 1;
            if (iM697e == ((Number) arrayList.get(i10)).intValue()) {
                i9 = i10;
            }
        }
        boolean z8 = layout.getParagraphDirection(layout.getLineForOffset(i9 == 0 ? 0 : ((Number) arrayList.get(i9 + (-1))).intValue())) == -1;
        int iM697e2 = m697e(lineEnd2, lineStart2);
        int iIntValue = i9 == 0 ? 0 : ((Number) arrayList.get(i9 - 1)).intValue();
        int i11 = lineStart2 - iIntValue;
        int i12 = iM697e2 - iIntValue;
        ArrayList arrayList2 = (ArrayList) this.f1422l;
        boolean[] zArr = (boolean[]) this.f1423m;
        if (zArr[i9]) {
            bidi = (Bidi) arrayList2.get(i9);
            i6 = -1;
        } else {
            int iIntValue2 = i9 == 0 ? 0 : ((Number) arrayList.get(i9 - 1)).intValue();
            int iIntValue3 = ((Number) arrayList.get(i9)).intValue();
            int i13 = iIntValue3 - iIntValue2;
            char[] cArr2 = (char[]) this.f1424n;
            if (cArr2 == null || cArr2.length < i13) {
                cArr2 = new char[i13];
            }
            TextUtils.getChars(layout.getText(), iIntValue2, iIntValue3, cArr2, 0);
            if (Bidi.requiresBidi(cArr2, 0, i13)) {
                i6 = -1;
                Bidi bidi2 = new Bidi(cArr2, 0, null, 0, i13, layout.getParagraphDirection(layout.getLineForOffset(i9 == 0 ? 0 : ((Number) arrayList.get(i9 + (-1))).intValue())) == -1 ? 1 : 0);
                z6 = true;
                if (bidi2.getRunCount() != 1) {
                    bidi = bidi2;
                }
                arrayList2.set(i9, bidi);
                zArr[i9] = z6;
                if (bidi != null) {
                    cArr = (char[]) this.f1424n;
                    if (cArr2 == cArr) {
                        cArr2 = null;
                    } else {
                        cArr2 = cArr;
                    }
                }
                this.f1424n = cArr2;
            } else {
                i6 = -1;
                z6 = true;
            }
            bidi = null;
            arrayList2.set(i9, bidi);
            zArr[i9] = z6;
            if (bidi != null) {
                cArr = (char[]) this.f1424n;
                if (cArr2 == cArr) {
                    cArr2 = null;
                } else {
                    cArr2 = cArr;
                }
            }
            this.f1424n = cArr2;
        }
        Bidi bidiCreateLineBidi = bidi != null ? bidi.createLineBidi(i11, i12) : null;
        if (bidiCreateLineBidi == null) {
            z7 = true;
        } else {
            if (bidiCreateLineBidi.getRunCount() != 1) {
                int runCount = bidiCreateLineBidi.getRunCount();
                C3474j[] c3474jArr = new C3474j[runCount];
                for (int i14 = 0; i14 < runCount; i14++) {
                    c3474jArr[i14] = new C3474j(bidiCreateLineBidi.getRunStart(i14) + lineStart2, bidiCreateLineBidi.getRunLimit(i14) + lineStart2, bidiCreateLineBidi.getRunLevel(i14) % 2 == 1);
                }
                int runCount2 = bidiCreateLineBidi.getRunCount();
                byte[] bArr = new byte[runCount2];
                for (int i15 = 0; i15 < runCount2; i15++) {
                    bArr[i15] = (byte) bidiCreateLineBidi.getRunLevel(i15);
                }
                Bidi.reorderVisually(bArr, 0, c3474jArr, 0, runCount);
                if (iM697e == lineStart2) {
                    int i16 = 0;
                    while (true) {
                        if (i16 >= runCount) {
                            i16 = i6;
                            break;
                        }
                        if (c3474jArr[i16].f11762a == iM697e) {
                            break;
                        }
                        i16++;
                    }
                    boolean z9 = (z4 || z8 == c3474jArr[i16].f11764c) ? !z8 : z8;
                    if (i16 == 0 && z9) {
                        return layout.getLineLeft(lineForOffset);
                    }
                    int i17 = lineForOffset;
                    if (i16 != runCount - 1 || z9) {
                        return z9 ? layout.getPrimaryHorizontal(c3474jArr[i16 - 1].f11762a) : layout.getPrimaryHorizontal(c3474jArr[i16 + 1].f11762a);
                    }
                    return layout.getLineRight(i17);
                }
                int i18 = lineForOffset;
                if (iM697e > iM697e2) {
                    iM697e = m697e(iM697e, lineStart2);
                }
                int i19 = 0;
                while (true) {
                    if (i19 >= runCount) {
                        i19 = i6;
                        break;
                    }
                    if (c3474jArr[i19].f11763b == iM697e) {
                        break;
                    }
                    i19++;
                }
                boolean z10 = (z4 || z8 == c3474jArr[i19].f11764c) ? z8 : !z8;
                if (i19 == 0 && z10) {
                    return layout.getLineLeft(i18);
                }
                if (i19 != runCount - 1 || z10) {
                    return z10 ? layout.getPrimaryHorizontal(c3474jArr[i19 - 1].f11763b) : layout.getPrimaryHorizontal(c3474jArr[i19 + 1].f11763b);
                }
                return layout.getLineRight(i18);
            }
            z7 = true;
        }
        int i20 = lineForOffset;
        boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart2);
        if (z4 || z8 == zIsRtlCharAt) {
            z8 = !z8 ? z7 : false;
        }
        if (iM697e == lineStart2) {
            z7 = z8;
        } else if (z8) {
            z7 = false;
        }
        return z7 ? layout.getLineLeft(i20) : layout.getLineRight(i20);
    }

    /* JADX INFO: renamed from: e */
    public int m697e(int i4, int i5) {
        while (i4 > i5) {
            char cCharAt = ((Layout) this.f1420j).getText().charAt(i4 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((AbstractC3284h.m5900g(cCharAt, 8192) < 0 || AbstractC3284h.m5900g(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i4;
            }
            i4--;
        }
        return i4;
    }

    /* JADX INFO: renamed from: g */
    public void m698g() {
        WindowManager windowManager;
        ((Handler) this.f1424n).removeCallbacksAndMessages(null);
        try {
            View view = (View) this.f1422l;
            if (view != null && (windowManager = (WindowManager) this.f1421k) != null) {
                windowManager.removeView(view);
            }
        } catch (Exception e2) {
            Log.e("DroidLab.EdgeLighting", "Failed to remove overlay: " + e2.getMessage());
        } finally {
            this.f1422l = null;
        }
    }

    @Override // p147h3.InterfaceC2156a
    public Object get() {
        return new C1483b((Executor) ((InterfaceC2156a) this.f1420j).get(), (C1415e) ((InterfaceC2156a) this.f1421k).get(), (C1513c) ((C0039g) this.f1422l).get(), (InterfaceC1636d) ((InterfaceC2156a) this.f1423m).get(), (InterfaceC1844c) ((InterfaceC2156a) this.f1424n).get());
    }

    public String toString() {
        switch (this.f1419i) {
            case 1:
                List list = (List) this.f1423m;
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f1420j) + ", mProviderPackage: " + ((String) this.f1421k) + ", mQuery: " + ((String) this.f1422l) + ", mCertificates:");
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sb.append(" [");
                    List list2 = (List) list.get(i4);
                    for (int i5 = 0; i5 < list2.size(); i5++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i5), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                }
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C0321m0(InterfaceC2156a interfaceC2156a, InterfaceC2156a interfaceC2156a2, C0039g c0039g, InterfaceC2156a interfaceC2156a3, InterfaceC2156a interfaceC2156a4) {
        this.f1419i = 2;
        this.f1420j = interfaceC2156a;
        this.f1421k = interfaceC2156a2;
        this.f1422l = c0039g;
        this.f1423m = interfaceC2156a3;
        this.f1424n = interfaceC2156a4;
    }

    public C0321m0(Layout layout) {
        this.f1419i = 4;
        this.f1420j = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iM1016o0 = AbstractC0437g.m1016o0(((Layout) this.f1420j).getText(), '\n', length, 4);
            length = iM1016o0 < 0 ? ((Layout) this.f1420j).getText().length() : iM1016o0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.f1420j).getText().length());
        this.f1421k = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            arrayList2.add(null);
        }
        this.f1422l = arrayList2;
        this.f1423m = new boolean[((ArrayList) this.f1421k).size()];
        ((ArrayList) this.f1421k).size();
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public C0321m0(p223y0.C3387c r38, p223y0.C3382A r39, java.util.List r40, p045J0.InterfaceC0906b r41, p011C0.InterfaceC0057d r42) {
        /*
            Method dump skipped, instruction units count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p018D2.C0321m0.<init>(y0.c, y0.A, java.util.List, J0.b, C0.d):void");
    }

    public C0321m0(String str, String str2, String str3, List list) {
        this.f1419i = 1;
        str.getClass();
        this.f1420j = str;
        str2.getClass();
        this.f1421k = str2;
        this.f1422l = str3;
        list.getClass();
        this.f1423m = list;
        this.f1424n = str + "-" + str2 + "-" + str3;
    }
}
