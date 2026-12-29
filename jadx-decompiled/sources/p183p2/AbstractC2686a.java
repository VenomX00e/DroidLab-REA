package p183p2;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.compose.foundation.AbstractC1650a;
import androidx.compose.foundation.layout.AbstractC1656c;
import androidx.compose.foundation.layout.C1654a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p116ui.graphics.AbstractC1661a;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.internal.play_billing.C1874E1;
import com.google.android.gms.internal.play_billing.C1877F1;
import com.google.android.gms.internal.play_billing.C1908T0;
import com.lightsourcelabs.droidlab.SidetapNotificationListener;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import com.lightsourcelabs.droidlab.kineticglass.KineticGlassWallpaperService;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.ObjectInputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.json.JSONArray;
import org.json.JSONObject;
import p002A1.C0017c;
import p003A2.C0020c;
import p005B.AbstractC0025a;
import p007B1.AbstractC0032a;
import p008B2.C0039g;
import p011C0.AbstractC0070q;
import p011C0.C0065l;
import p018D2.C0231S2;
import p019D3.AbstractC0388i;
import p020E.AbstractC0403l;
import p023E2.C0421n;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p028F2.C0482H0;
import p028F2.C0497W;
import p028F2.C0501a;
import p028F2.C0503b;
import p028F2.C0509e;
import p028F2.C0530o0;
import p028F2.C0541u;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0724h0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.InterfaceC0706a1;
import p035H.InterfaceC0740p0;
import p063N0.AbstractFutureC1107g;
import p063N0.C1103c;
import p063N0.C1106f;
import p068O1.C1137a;
import p068O1.C1144h;
import p068O1.C1152p;
import p072P0.AbstractC1199B;
import p072P0.C1200C;
import p076Q0.AbstractC1261c;
import p080R0.AbstractC1312d;
import p086S2.C1352d;
import p087T.AbstractC1365m;
import p087T.C1353a;
import p087T.C1356d;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p097W.C1427d;
import p098W0.ExecutorC1431d;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;
import p107Z.C1506c;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1565i;
import p112a0.C1574r;
import p112a0.C1582z;
import p112a0.InterfaceC1552K;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p133e3.C2042B;
import p133e3.C2047G;
import p133e3.C2066l;
import p133e3.C2073s;
import p133e3.C2076v;
import p133e3.EnumC2045E;
import p133e3.EnumC2072r;
import p152i3.C2243j;
import p152i3.C2244k;
import p152i3.C2245l;
import p152i3.C2246m;
import p152i3.C2247n;
import p152i3.InterfaceC2237d;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2351n;
import p156j3.AbstractC2362y;
import p156j3.C2357t;
import p156j3.C2359v;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p167m.C2528a;
import p177o0.InterfaceC2658x;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2739D;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.C2793q;
import p186q0.InterfaceC2773g;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p212w.AbstractC3220g;
import p212w.AbstractC3225l;
import p212w.AbstractC3230q;
import p212w.C3232s;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;
import p231z3.AbstractC3500d;
import p231z3.C3501e;

/* JADX INFO: renamed from: p2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2686a {

    /* JADX INFO: renamed from: a */
    public static Context f9143a;

    /* JADX INFO: renamed from: b */
    public static Boolean f9144b;

    /* JADX INFO: renamed from: c */
    public static long f9145c;

    /* JADX INFO: renamed from: d */
    public static Method f9146d;

    /* JADX INFO: renamed from: e */
    public static Method f9147e;

    /* JADX INFO: renamed from: f */
    public static Method f9148f;

    /* JADX INFO: renamed from: A */
    public static boolean m5171A(Context context, boolean z4, boolean z5) {
        AbstractC3284h.m5898e(context, "context");
        File fileM5184P = m5184P(context, z4, z5);
        return fileM5184P.isFile() && fileM5184P.length() > 0;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m5172B(ContextWrapper contextWrapper) {
        AbstractC3284h.m5898e(contextWrapper, "context");
        WallpaperInfo wallpaperInfo = WallpaperManager.getInstance(contextWrapper).getWallpaperInfo();
        return wallpaperInfo != null && AbstractC3284h.m5894a(wallpaperInfo.getPackageName(), contextWrapper.getPackageName()) && AbstractC3284h.m5894a(wallpaperInfo.getServiceName(), KineticGlassWallpaperService.class.getName());
    }

    /* JADX INFO: renamed from: C */
    public static boolean m5173C() {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC0032a.m75c();
        }
        try {
            if (f9146d == null) {
                f9145c = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f9146d = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f9146d.invoke(null, Long.valueOf(f9145c))).booleanValue();
        } catch (Exception e2) {
            m5211z("isTagEnabled", e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: D */
    public static final boolean m5174D(long j4) {
        long j5 = (j4 & 9187343241974906880L) ^ 9187343241974906880L;
        return (((~j5) & (j5 - 4294967297L)) & (-9223372034707292160L)) == 0;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m5175E(byte b4) {
        return b4 > -65;
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m5176F(String str) {
        AbstractC3284h.m5898e(str, "pkg");
        if (str.equals("com.android.systemui") || str.equals("android")) {
            return true;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        return AbstractC0437g.m1009h0(lowerCase, "inputmethod", false) || AbstractC0437g.m1009h0(lowerCase, "keyboard", false) || AbstractC0437g.m1009h0(lowerCase, ".ime", false) || AbstractC0437g.m1009h0(lowerCase, "latin", false);
    }

    /* JADX INFO: renamed from: G */
    public static final boolean m5177G(long j4) {
        return (j4 & 9223372034707292159L) == 9205357640488583168L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H */
    public static InterfaceC2237d m5178H(InterfaceC3202a interfaceC3202a) {
        C2247n c2247n = new C2247n();
        c2247n.f7695i = (AbstractC3285i) interfaceC3202a;
        c2247n.f7696j = C2245l.f7693a;
        return c2247n;
    }

    /* JADX INFO: renamed from: I */
    public static C2243j m5179I(InterfaceC3202a interfaceC3202a) {
        AbstractC3284h.m5898e(interfaceC3202a, "initializer");
        return new C2243j(interfaceC3202a);
    }

    /* JADX INFO: renamed from: L */
    public static void m5180L(C1352d c1352d, MediaExtractor mediaExtractor) {
        try {
            int trackCount = mediaExtractor.getTrackCount();
            for (int i4 = 0; i4 < trackCount; i4++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i4);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("image/")) {
                    int integer = trackFormat.containsKey("rotation-degrees") ? trackFormat.getInteger("rotation-degrees") : 0;
                    int i5 = c1352d.f4876g;
                    int i6 = c1352d.f4875f;
                    if (integer != 90 && integer != 270) {
                        i6 = i5;
                        i5 = i6;
                    }
                    c1352d.f4871b = i5;
                    c1352d.f4870a = i6;
                    c1352d.f4872c = integer;
                    return;
                }
            }
        } catch (Exception e2) {
            Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e2);
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m5181M() {
        SidetapNotificationListener sidetapNotificationListener = SidetapNotificationListener.f6865k;
        if (sidetapNotificationListener == null) {
            return;
        }
        C0231S2 c0231s2M4366t = C0231S2.f852q.m4366t(sidetapNotificationListener);
        c0231s2M4366t.m575q();
        try {
            StatusBarNotification[] activeNotifications = sidetapNotificationListener.getActiveNotifications();
            if (activeNotifications != null) {
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    AbstractC3284h.m5895b(statusBarNotification);
                    c0231s2M4366t.m568i(statusBarNotification);
                }
            }
        } catch (Exception e2) {
            AbstractC0025a.m53o("Failed to retrieve active notifications: ", e2.getMessage(), "DroidLab.NotificationListener");
        }
    }

    /* JADX INFO: renamed from: N */
    public static final void m5182N(TapAccessibilityService tapAccessibilityService, String str) {
        if (str == null || str.length() == 0 || str.equals(tapAccessibilityService.getPackageName()) || m5176F(str)) {
            return;
        }
        tapAccessibilityService.getSharedPreferences("droidlab_prefs", 0).edit().putString("last_non_system_foreground_package", str).apply();
    }

    /* JADX INFO: renamed from: O */
    public static Rect m5183O(Context context) {
        AbstractC3284h.m5898e(context, "context");
        Object systemService = context.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT < 30) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            DisplayCutout cutout = defaultDisplay.getCutout();
            return new Rect(cutout != null ? cutout.getSafeInsetLeft() : 0, cutout != null ? cutout.getSafeInsetTop() : 0, point.x - (cutout != null ? cutout.getSafeInsetRight() : 0), point.y - (cutout != null ? cutout.getSafeInsetBottom() : 0));
        }
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        AbstractC3284h.m5897d(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        Rect rect = new Rect(0, 0, currentWindowMetrics.getBounds().width(), currentWindowMetrics.getBounds().height());
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.displayCutout());
        AbstractC3284h.m5897d(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        return new Rect(insetsIgnoringVisibility.left + rect.left, insetsIgnoringVisibility.top + rect.top, rect.right - insetsIgnoringVisibility.right, rect.bottom - insetsIgnoringVisibility.bottom);
    }

    /* JADX INFO: renamed from: P */
    public static File m5184P(Context context, boolean z4, boolean z5) {
        AbstractC3284h.m5898e(context, "context");
        File file = new File(context.getFilesDir(), z4 ? "nightstand_wallpaper_portrait.jpg" : "nightstand_wallpaper_landscape.jpg");
        if (z5 && (!file.isFile() || file.length() <= 0)) {
            File file2 = new File(context.getFilesDir(), "nightstand_wallpaper.jpg");
            if (file2.isFile() && file2.length() > 0) {
                return file2;
            }
            File file3 = new File(context.getFilesDir(), z4 ? "nightstand_wallpaper_landscape.jpg" : "nightstand_wallpaper_portrait.jpg");
            if (file3.isFile() && file3.length() > 0) {
                return file3;
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: Q */
    public static final ArrayList m5185Q(List list) {
        String str;
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2047G c2047g = (C2047G) it.next();
            AbstractC3284h.m5898e(c2047g, "platformProduct");
            C1137a c1137a = new C1137a();
            c1137a.f4211a = c2047g.f7096a;
            int iOrdinal = c2047g.f7097b.ordinal();
            if (iOrdinal == 0) {
                str = "inapp";
            } else {
                if (iOrdinal != 1) {
                    throw new C0017c();
                }
                str = "subs";
            }
            c1137a.f4212b = str;
            if ("first_party".equals(str)) {
                throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
            }
            if (c1137a.f4211a == null) {
                throw new IllegalArgumentException("Product id must be provided.");
            }
            if (c1137a.f4212b == null) {
                throw new IllegalArgumentException("Product type must be provided.");
            }
            arrayList.add(new C1152p(c1137a));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: R */
    public static String m5186R(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    /* JADX INFO: renamed from: S */
    public static Object m5187S(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        try {
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(m5187S(it.next()));
                }
                return jSONArray;
            }
            if (obj.getClass().isArray()) {
                JSONArray jSONArray2 = new JSONArray();
                int length = Array.getLength(obj);
                for (int i4 = 0; i4 < length; i4++) {
                    jSONArray2.put(m5187S(Array.get(obj, i4)));
                }
                return jSONArray2;
            }
            if (obj instanceof Map) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    jSONObject.put((String) entry.getKey(), m5187S(entry.getValue()));
                }
                return jSONObject;
            }
            if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) {
                return obj;
            }
            if (obj.getClass().getPackage().getName().startsWith("java.")) {
                return obj.toString();
            }
            return null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: V */
    public static /* synthetic */ boolean m5188V(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C1877F1 c1877f1, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c1877f1, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(c1877f1) != obj && atomicReferenceFieldUpdater.get(c1877f1) != obj) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0227  */
    /* JADX WARN: Code duplicated, block: B:54:0x022b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0246  */
    /* JADX WARN: Code duplicated, block: B:62:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x02c6  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x02a5, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static final void m5189a(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        float f;
        Calendar calendar;
        boolean zM1465g;
        Object objM1438J;
        int i5;
        C0482H0 c0482h0;
        String str;
        InterfaceC1364l interfaceC1364l2;
        C0741q c0741q2;
        C0741q c0741q3 = c0741q;
        Calendar calendar2 = c0497w.f2324a;
        c0741q3.m1447T(1725914881);
        int i6 = ((i4 & 6) == 0 ? i4 | (c0741q3.m1467i(c0497w) ? 4 : 2) : i4) | 48;
        if ((i6 & 19) == 18 && c0741q3.m1429A()) {
            c0741q3.m1442O();
            interfaceC1364l2 = interfaceC1364l;
            c0741q2 = c0741q3;
        } else {
            C0724h0 c0724h0M6018M = AbstractC3457a.m6018M(c0741q3);
            Object objM1438J2 = c0741q3.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J2 == c0702z) {
                objM1438J2 = AbstractC2517d.m4914g(77);
                c0741q3.m1457b0(objM1438J2);
            }
            AbstractC3500d abstractC3500d = (AbstractC3500d) objM1438J2;
            Object objM1438J3 = c0741q3.m1438J();
            if (objM1438J3 == c0702z) {
                f = 30.0f;
                List listM4531m0 = AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4294937180L)), new C1574r(AbstractC1570n.m2962b(4284274368L)), new C1574r(AbstractC1570n.m2962b(4294099278L)), new C1574r(AbstractC1570n.m2962b(4288325631L)), new C1574r(AbstractC1570n.m2962b(4293815451L))});
                ArrayList arrayList = new ArrayList(6);
                for (int i7 = 0; i7 < 6; i7++) {
                    arrayList.add(new C0541u((abstractC3500d.mo6123c() * 0.55f) + 0.22f, (abstractC3500d.mo6123c() * 34.0f) + 28.0f, (abstractC3500d.mo6123c() * 22.0f) + 30.0f, ((C1574r) listM4531m0.get(i7 % listM4531m0.size())).f5405a, i7 % 2 == 0, abstractC3500d.mo6123c() * 3000.0f));
                }
                c0741q3.m1457b0(arrayList);
                objM1438J3 = arrayList;
            } else {
                f = 30.0f;
            }
            List list = (List) objM1438J3;
            Object objM1438J4 = c0741q3.m1438J();
            Object obj = objM1438J4;
            if (objM1438J4 == c0702z) {
                ArrayList arrayList2 = new ArrayList(10);
                int i8 = 0;
                for (int i9 = 10; i8 < i9; i9 = 10) {
                    arrayList2.add(new C2244k(Float.valueOf(abstractC3500d.mo6123c()), Float.valueOf((abstractC3500d.mo6123c() * 50.0f) + f), Float.valueOf(abstractC3500d.mo6123c() * 2000.0f)));
                    i8++;
                }
                c0741q3.m1457b0(arrayList2);
                obj = arrayList2;
            }
            List list2 = (List) obj;
            C1582z c1582zM2642m = C1485d.m2642m(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4278397242L)), new C1574r(AbstractC1570n.m2962b(4278327073L)), new C1574r(AbstractC1570n.m2962b(4278258962L))}), 0.0f, 0.0f, 14);
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3275a = AbstractC1650a.m3275a(fillElement, c1582zM2642m, null, 6);
            C1356d c1356d = C1353a.f4877i;
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d);
            int i10 = c0741q3.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q3.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q3, interfaceC1364lM3275a);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q3.m1449V();
            if (c0741q3.f2998O) {
                c0741q3.m1471m(c2781k);
            } else {
                c0741q3.m1463e0();
            }
            C2769e c2769e = C2771f.f9530e;
            C0713d.m1376N(c0741q3, interfaceC2658xM5830e, c2769e);
            C2769e c2769e2 = C2771f.f9529d;
            C0713d.m1376N(c0741q3, interfaceC0740p0M1472n, c2769e2);
            C2769e c2769e3 = C2771f.f9531f;
            if (c0741q3.f2998O) {
                calendar = calendar2;
            } else {
                calendar = calendar2;
                if (!AbstractC3284h.m5894a(c0741q3.m1438J(), Integer.valueOf(i10))) {
                }
                C2769e c2769e4 = C2771f.f9528c;
                C0713d.m1376N(c0741q3, interfaceC1364lM2429b, c2769e4);
                zM1465g = c0741q3.m1465g(c0724h0M6018M) | c0741q3.m1467i(list) | c0741q3.m1467i(list2);
                objM1438J = c0741q3.m1438J();
                if (zM1465g || objM1438J == c0702z) {
                    objM1438J = new C0501a(list, list2, c0724h0M6018M, 0);
                    c0741q3.m1457b0(objM1438J);
                }
                AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q3, 6);
                C1654a c1654a = C1654a.f5786a;
                InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(c1654a.mo3279a(c1356d), 28);
                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q3, 0);
                i5 = c0741q3.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q3.m1472n();
                InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q3, interfaceC1364lM3283d);
                c0741q3.m1449V();
                if (c0741q3.f2998O) {
                    c0741q3.m1471m(c2781k);
                } else {
                    c0741q3.m1463e0();
                }
                C0713d.m1376N(c0741q3, c3232sM5831a, c2769e);
                C0713d.m1376N(c0741q3, interfaceC0740p0M1472n2, c2769e2);
                if (c0741q3.f2998O || !AbstractC3284h.m5894a(c0741q3.m1438J(), Integer.valueOf(i5))) {
                    AbstractC1489d.m2670t(i5, c0741q3, i5, c2769e3);
                }
                C0713d.m1376N(c0741q3, interfaceC1364lM2429b2, c2769e4);
                Calendar calendar3 = calendar;
                AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar3, c0497w.f2325b), ":", AbstractC0388i.m910I(calendar3)), null, AbstractC1570n.m2962b(4292867839L), AbstractC1312d.m2390v(68), null, C0065l.f178l, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
                String strM949u = AbstractC0388i.m949u(calendar);
                c0482h0 = c0497w.f2327d;
                if (c0482h0 != null) {
                    str = "  Â·  " + c0482h0.f2255c + " " + c0482h0.f2253a + "Â°";
                    if (str == null) {
                        str = "";
                    }
                } else {
                    str = "";
                }
                AbstractC0403l.m958a(strM949u.concat(str), null, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4292867839L)), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                C0741q c0741q4 = c0741q;
                c0741q4.m1476r(true);
                AbstractC3457a.m6034b(c0497w, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), AbstractC1570n.m2962b(4292867839L), c0741q4, (i6 & 14) | 384, 0);
                c0741q4.m1476r(true);
                interfaceC1364l2 = C1361i.f4901a;
                c0741q2 = c0741q4;
            }
            AbstractC1489d.m2670t(i10, c0741q3, i10, c2769e3);
            C2769e c2769e5 = C2771f.f9528c;
            C0713d.m1376N(c0741q3, interfaceC1364lM2429b, c2769e5);
            zM1465g = c0741q3.m1465g(c0724h0M6018M) | c0741q3.m1467i(list) | c0741q3.m1467i(list2);
            objM1438J = c0741q3.m1438J();
            if (zM1465g) {
                objM1438J = new C0501a(list, list2, c0724h0M6018M, 0);
                c0741q3.m1457b0(objM1438J);
            } else {
                objM1438J = new C0501a(list, list2, c0724h0M6018M, 0);
                c0741q3.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q3, 6);
            C1654a c1654a2 = C1654a.f5786a;
            InterfaceC1364l interfaceC1364lM3283d2 = AbstractC1656c.m3283d(c1654a2.mo3279a(c1356d), 28);
            C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q3, 0);
            i5 = c0741q3.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q3.m1472n();
            InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q3, interfaceC1364lM3283d2);
            c0741q3.m1449V();
            if (c0741q3.f2998O) {
                c0741q3.m1471m(c2781k);
            } else {
                c0741q3.m1463e0();
            }
            C0713d.m1376N(c0741q3, c3232sM5831a2, c2769e);
            C0713d.m1376N(c0741q3, interfaceC0740p0M1472n3, c2769e2);
            if (c0741q3.f2998O) {
                AbstractC1489d.m2670t(i5, c0741q3, i5, c2769e3);
            } else {
                AbstractC1489d.m2670t(i5, c0741q3, i5, c2769e3);
            }
            C0713d.m1376N(c0741q3, interfaceC1364lM2429b3, c2769e5);
            Calendar calendar4 = calendar;
            AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar4, c0497w.f2325b), ":", AbstractC0388i.m910I(calendar4)), null, AbstractC1570n.m2962b(4292867839L), AbstractC1312d.m2390v(68), null, C0065l.f178l, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
            String strM949u2 = AbstractC0388i.m949u(calendar);
            c0482h0 = c0497w.f2327d;
            if (c0482h0 != null) {
                str = "  Â·  " + c0482h0.f2255c + " " + c0482h0.f2253a + "Â°";
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            AbstractC0403l.m958a(strM949u2.concat(str), null, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4292867839L)), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
            C0741q c0741q5 = c0741q;
            c0741q5.m1476r(true);
            AbstractC3457a.m6034b(c0497w, AbstractC1656c.m3283d(c1654a2.mo3279a(C1353a.f4879k), 24), AbstractC1570n.m2962b(4292867839L), c0741q5, (i6 & 14) | 384, 0);
            c0741q5.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
            c0741q2 = c0741q5;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w, interfaceC1364l2, i4, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5190b(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        String strM46h;
        InterfaceC1364l interfaceC1364l2;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        Calendar calendar = c0497w2.f2324a;
        c0741q2.m1447T(1327231169);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1467i(c0497w2) ? 4 : 2);
        } else {
            i5 = i4;
        }
        int i6 = i5 | 48;
        if ((i6 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC1364l2 = interfaceC1364l;
        } else {
            final C0724h0 c0724h0M6018M = AbstractC3457a.m6018M(c0741q2);
            final float fLongValue = (((((((((Number) AbstractC3457a.m6019N(c0741q2).getValue()).longValue() % 1000) / 1000.0f) + calendar.get(13)) / 60.0f) + calendar.get(12)) / 60.0f) * 360.0f) - 90.0f;
            final float f = ((((calendar.get(12) / 60.0f) + (calendar.get(11) % 12)) / 12.0f) * 360.0f) - 90.0f;
            long j4 = C1574r.f5398b;
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, j4, c1485d);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
            int i7 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, C2771f.f9530e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, C2771f.f9528c);
            boolean zM1465g = c0741q2.m1465g(c0724h0M6018M) | c0741q2.m1460d(fLongValue) | c0741q2.m1460d(f);
            Object objM1438J = c0741q2.m1438J();
            if (zM1465g || objM1438J == C0733m.f2959a) {
                objM1438J = new InterfaceC3204c() { // from class: F2.l
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) throws Throwable {
                        long j5;
                        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                        AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                        long jM5193e = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) / 2.0f, C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.46f);
                        float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.24f;
                        InterfaceC0706a1 interfaceC0706a1 = c0724h0M6018M;
                        float fM2674x = AbstractC1489d.m2674x((float) Math.sin(((Number) interfaceC0706a1.getValue()).floatValue() * 0.35f), 0.015f, 1.0f, fM2737b);
                        long j6 = C1574r.f5399c;
                        float f4 = 2.1f * fM2674x;
                        InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.55f, j6)), new C1574r(C1574r.m2986b(0.1f, j6)), new C1574r(C1574r.f5402f)}), jM5193e, f4, 8), f4, jM5193e, 0.0f, 120);
                        long j7 = jM5193e;
                        float fFloatValue = ((Number) interfaceC0706a1.getValue()).floatValue() * 0.4f;
                        C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                        long jM88F = c0039gMo3754y.m88F();
                        c0039gMo3754y.m87E().mo2940l();
                        try {
                            ((C1496k) c0039gMo3754y.f98j).m2687A(fFloatValue, j7);
                            int i8 = 0;
                            while (i8 < 12) {
                                double radians = (float) Math.toRadians(i8 * 30.0f);
                                long j8 = j7;
                                float f5 = 1.9f * fM2674x;
                                int i9 = i8;
                                j5 = jM88F;
                                interfaceC1850d = interfaceC1850d;
                                try {
                                    interfaceC1850d.mo3746N(C1574r.m2986b(0.05f, C1574r.f5399c), AbstractC2686a.m5193e((((float) Math.cos(radians)) * fM2674x) + C1506c.m2722d(j7), (((float) Math.sin(radians)) * fM2674x) + C1506c.m2723e(j8)), AbstractC2686a.m5193e((((float) Math.cos(radians)) * f5) + C1506c.m2722d(j8), (f5 * ((float) Math.sin(radians))) + C1506c.m2723e(j8)), 10.0f, (496 & 16) != 0 ? 0 : 0);
                                    i8 = i9 + 1;
                                    jM88F = j5;
                                    j7 = j8;
                                } catch (Throwable th) {
                                    th = th;
                                    c0039gMo3754y.m87E().mo2939k();
                                    c0039gMo3754y.m101T(j5);
                                    throw th;
                                }
                            }
                            long j9 = j7;
                            c0039gMo3754y.m87E().mo2939k();
                            c0039gMo3754y.m101T(jM88F);
                            float f6 = fM2674x * 1.04f;
                            float f7 = 2.08f * fM2674x;
                            interfaceC1850d.mo3744J(C1574r.m2986b(0.85f, AbstractC1570n.m2962b(4294957478L)), fLongValue - 13.0f, 26.0f, AbstractC2686a.m5193e(C1506c.m2722d(j9) - f6, C1506c.m2723e(j9) - f6), AbstractC1541a.m2831k(f7, f7), new C1853g(9.0f, 30));
                            double radians2 = (float) Math.toRadians(f);
                            long jM5193e2 = AbstractC2686a.m5193e((((float) Math.cos(radians2)) * f6) + C1506c.m2722d(j9), (f6 * ((float) Math.sin(radians2))) + C1506c.m2723e(j9));
                            long j10 = C1574r.f5399c;
                            InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(j10), new C1574r(C1574r.m2986b(0.3f, j10)), new C1574r(C1574r.f5402f)}), jM5193e2, 26.0f, 8), 26.0f, jM5193e2, 0.0f, 120);
                            InterfaceC1850d.m3756A(interfaceC1850d, j10, 4.0f, jM5193e2, null, 120);
                            InterfaceC1850d.m3756A(interfaceC1850d, C1574r.f5398b, fM2674x, j9, null, 120);
                            return C2246m.f7694a;
                        } catch (Throwable th2) {
                            th = th2;
                            j5 = jM88F;
                        }
                    }
                };
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
            String strM954z = AbstractC0388i.m954z(calendar, c0497w2.f2325b);
            String strM910I = AbstractC0388i.m910I(calendar);
            String strM949u = AbstractC0388i.m949u(calendar);
            C0482H0 c0482h0 = c0497w2.f2327d;
            if (c0482h0 == null || (strM46h = AbstractC0025a.m46h(c0482h0.f2253a, "   Â·   ", "Â°")) == null) {
                strM46h = "";
            }
            String str = strM954z + ":" + strM910I + "   Â·   " + strM949u + strM46h;
            long jM2390v = AbstractC1312d.m2390v(15);
            C0065l c0065l = C0065l.f178l;
            long jM2390v2 = AbstractC1312d.m2390v(2);
            long jM2986b = C1574r.m2986b(0.4f, C1574r.f5399c);
            C1356d c1356d = C1353a.f4884p;
            C1654a c1654a = C1654a.f5786a;
            AbstractC0403l.m958a(str, AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 0.0f, 0.0f, 40, 7), jM2986b, jM2390v, null, c0065l, null, jM2390v2, 0L, 0, false, 0, 0, null, c0741q, 12782976, 0, 130896);
            c0497w2 = c0497w;
            c0741q2 = c0741q;
            AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), 0L, c0741q2, i6 & 14, 4);
            c0741q2.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w2, interfaceC1364l2, i4, 5);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5191c(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        InterfaceC1364l interfaceC1364l2;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        Calendar calendar = c0497w2.f2324a;
        c0741q2.m1447T(-547276895);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1467i(c0497w2) ? 4 : 2);
        } else {
            i5 = i4;
        }
        int i6 = i5 | 48;
        if ((i6 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC1364l2 = interfaceC1364l;
        } else {
            float fLongValue = ((((Number) AbstractC3457a.m6019N(c0741q2).getValue()).longValue() % 1000) / 1000.0f) + calendar.get(13);
            float f = (fLongValue / 60.0f) + calendar.get(12);
            float f4 = (f / 60.0f) + calendar.get(11);
            long jM2962b = AbstractC1570n.m2962b(4279504906L);
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, jM2962b, c1485d);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
            int i7 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e);
            C2769e c2769e2 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e2);
            C2769e c2769e3 = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e3);
            }
            C2769e c2769e4 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e4);
            boolean zM1460d = c0741q2.m1460d(f4) | c0741q2.m1460d(f) | c0741q2.m1460d(fLongValue);
            Object objM1438J = c0741q2.m1438J();
            if (zM1460d || objM1438J == C0733m.f2959a) {
                objM1438J = new C0509e(f4, f, fLongValue, 1);
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
            C1356d c1356d = C1353a.f4880l;
            C1654a c1654a = C1654a.f5786a;
            InterfaceC1364l interfaceC1364lM3286g = AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 48, 0.0f, 0.0f, 14);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, 0);
            int i8 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3232sM5831a, c2769e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e2);
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e3);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e4);
            AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w2.f2325b), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4293447578L), AbstractC1312d.m2390v(88), null, C0065l.f180n, AbstractC0070q.f191b, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 130962);
            String upperCase = AbstractC0388i.m949u(calendar).toUpperCase(Locale.ROOT);
            AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
            AbstractC0403l.m958a(upperCase, null, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4293447578L)), AbstractC1312d.m2390v(14), null, null, null, AbstractC1312d.m2390v(4), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130930);
            c0741q2 = c0741q;
            C0482H0 c0482h0 = c0497w2.f2327d;
            if (c0482h0 == null) {
                c0741q2.m1446S(961708959);
                c0741q2.m1476r(false);
            } else {
                c0741q2.m1446S(961708960);
                AbstractC0403l.m958a(c0482h0.f2253a + "Â° " + c0482h0.f2254b, null, C1574r.m2986b(0.4f, AbstractC1570n.m2962b(4293447578L)), AbstractC1312d.m2390v(13), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                c0741q2 = c0741q;
                c0741q2.m1476r(false);
            }
            c0741q2.m1476r(true);
            c0497w2 = c0497w;
            AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), AbstractC1570n.m2962b(4293447578L), c0741q2, (i6 & 14) | 384, 0);
            c0741q2.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w2, interfaceC1364l2, i4, 8);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final long m5192d(int i4, int i5) {
        return (((long) i5) & 4294967295L) | (((long) i4) << 32);
    }

    /* JADX INFO: renamed from: e */
    public static final long m5193e(float f, float f4) {
        return (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x01f6  */
    /* JADX INFO: renamed from: f */
    public static final void m5194f(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        String str;
        InterfaceC1364l interfaceC1364l2;
        C0741q c0741q2 = c0741q;
        Calendar calendar = c0497w.f2324a;
        c0741q2.m1447T(1066921761);
        int i5 = ((i4 & 6) == 0 ? i4 | (c0741q2.m1467i(c0497w) ? 4 : 2) : i4) | 48;
        if ((i5 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC1364l2 = interfaceC1364l;
        } else {
            C0724h0 c0724h0M6018M = AbstractC3457a.m6018M(c0741q2);
            Object objM1438J = c0741q2.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                C3501e c3501eM4914g = AbstractC2517d.m4914g(42);
                ArrayList arrayList = new ArrayList(110);
                for (int i6 = 0; i6 < 110; i6++) {
                    arrayList.add(new C0530o0((c3501eM4914g.mo6123c() * 0.95f) + 0.08f, c3501eM4914g.mo6123c() * 360.0f, (c3501eM4914g.mo6123c() * 2.2f) + 1.0f, (c3501eM4914g.mo6123c() * 0.7f) + 0.25f));
                }
                c0741q2.m1457b0(arrayList);
                objM1438J = arrayList;
            }
            List list = (List) objM1438J;
            float fFloatValue = (((Number) c0724h0M6018M.getValue()).floatValue() * 0.004f) + (((calendar.get(12) + (calendar.get(11) * 60)) / 1440.0f) * 360.0f);
            long jM2962b = AbstractC1570n.m2962b(4278322185L);
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, jM2962b, c1485d);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
            int i7 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e);
            C2769e c2769e2 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e2);
            C2769e c2769e3 = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e3);
            }
            C2769e c2769e4 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e4);
            boolean zM1467i = c0741q2.m1467i(list) | c0741q2.m1460d(fFloatValue);
            Object objM1438J2 = c0741q2.m1438J();
            if (zM1467i || objM1438J2 == c0702z) {
                objM1438J2 = new C0421n(list, fFloatValue, 1);
                c0741q2.m1457b0(objM1438J2);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J2, c0741q2, 6);
            C1356d c1356d = C1353a.f4883o;
            C1654a c1654a = C1654a.f5786a;
            InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(c1654a.mo3279a(c1356d), 28);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, 0);
            int i8 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3232sM5831a, c2769e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e2);
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e3);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e4);
            AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w.f2325b), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4293587199L), AbstractC1312d.m2390v(62), null, C0065l.f177k, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
            String strM949u = AbstractC0388i.m949u(calendar);
            C0482H0 c0482h0 = c0497w.f2327d;
            if (c0482h0 != null) {
                str = "  Â·  " + c0482h0.f2255c + " " + c0482h0.f2253a + "Â°";
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            AbstractC0403l.m958a(strM949u.concat(str), null, C1574r.m2986b(0.5f, AbstractC1570n.m2962b(4293587199L)), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
            c0741q2 = c0741q;
            c0741q2.m1476r(true);
            AbstractC3457a.m6034b(c0497w, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), 0L, c0741q2, i5 & 14, 4);
            c0741q2.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w, interfaceC1364l2, i4, 17);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m5195g(C1427d c1427d, long j4) {
        if (!c1427d.f4902i.f4914u) {
            return false;
        }
        C2793q c2793q = (C2793q) AbstractC2739D.m5296t(c1427d).f9309C.f3043c;
        if (!c2793q.f9562P.f4914u) {
            return false;
        }
        long j5 = c2793q.f8987k;
        long jM5378P0 = c2793q.m5378P0(0L);
        float fM2722d = C1506c.m2722d(jM5378P0);
        float fM2723e = C1506c.m2723e(jM5378P0);
        float f = ((int) (j5 >> 32)) + fM2722d;
        float f4 = ((int) (j5 & 4294967295L)) + fM2723e;
        float fM2722d2 = C1506c.m2722d(j4);
        if (fM2722d > fM2722d2 || fM2722d2 > f) {
            return false;
        }
        float fM2723e2 = C1506c.m2723e(j4);
        return fM2723e <= fM2723e2 && fM2723e2 <= f4;
    }

    /* JADX INFO: renamed from: k */
    public static void m5196k(int i4, int i5, int i6) {
        if (i4 >= 0 && i5 <= i6) {
            if (i4 > i5) {
                throw new IllegalArgumentException(AbstractC0025a.m45g(i4, i5, "fromIndex: ", " > toIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i4 + ", toIndex: " + i5 + ", size: " + i6);
    }

    /* JADX INFO: renamed from: l */
    public static int m5197l(Context context, String str) {
        if (str == null) {
            throw new NullPointerException("permission must be non-null");
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return AbstractC1199B.m2147a(new C1200C(context).f4454a) ? 0 : -1;
    }

    /* JADX INFO: renamed from: m */
    public static final InterfaceC1364l m5198m(InterfaceC1364l interfaceC1364l, InterfaceC1552K interfaceC1552K) {
        return AbstractC1661a.m3298b(interfaceC1364l, 0.0f, 0.0f, 0.0f, interfaceC1552K, 124927);
    }

    /* JADX INFO: renamed from: n */
    public static final InterfaceC1364l m5199n(InterfaceC1364l interfaceC1364l) {
        return AbstractC1661a.m3298b(interfaceC1364l, 0.0f, 0.0f, 0.0f, null, 126975);
    }

    /* JADX INFO: renamed from: o */
    public static float m5200o(Context context, float f) {
        AbstractC3284h.m5898e(context, "context");
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: p */
    public static String m5201p(String str, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = list.get(i5);
            i4++;
            if (i4 > 1) {
                sb.append((CharSequence) str);
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    /* JADX INFO: renamed from: q */
    public static final C2073s m5202q(C1144h c1144h) {
        EnumC2072r enumC2072r;
        AbstractC3284h.m5898e(c1144h, "billingResult");
        int i4 = c1144h.f4265a;
        if (i4 != 12) {
            enumC2072r = EnumC2072r.f7179s;
            switch (i4) {
                case -2:
                    enumC2072r = EnumC2072r.f7171k;
                    break;
                case -1:
                    enumC2072r = EnumC2072r.f7172l;
                    break;
                case 0:
                    enumC2072r = EnumC2072r.f7173m;
                    break;
                case 1:
                    enumC2072r = EnumC2072r.f7174n;
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    enumC2072r = EnumC2072r.f7175o;
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    enumC2072r = EnumC2072r.f7176p;
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    enumC2072r = EnumC2072r.f7177q;
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    enumC2072r = EnumC2072r.f7178r;
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    enumC2072r = EnumC2072r.f7180t;
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    enumC2072r = EnumC2072r.f7181u;
                    break;
            }
        } else {
            enumC2072r = EnumC2072r.f7182v;
        }
        String str = c1144h.f4267c;
        AbstractC3284h.m5897d(str, "getDebugMessage(...)");
        return new C2073s(enumC2072r, str, c1144h.f4266b);
    }

    /* JADX INFO: renamed from: r */
    public static final List m5203r(List list) {
        C1137a c1137a;
        C2076v c2076v;
        JSONArray jSONArrayOptJSONArray;
        if (list == null) {
            return C2357t.f8136i;
        }
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            AbstractC3284h.m5898e(purchase, "purchase");
            JSONObject jSONObject = purchase.f6447c;
            String strOptString = jSONObject.optString("obfuscatedAccountId");
            String strOptString2 = jSONObject.optString("obfuscatedProfileId");
            if (strOptString == null && strOptString2 == null) {
                c1137a = null;
            } else {
                c1137a = new C1137a();
                c1137a.f4211a = strOptString;
                c1137a.f4212b = strOptString2;
            }
            C2066l c2066l = c1137a != null ? new C2066l(c1137a.f4211a, c1137a.f4212b) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pendingPurchaseUpdate");
            C0020c c0020c = jSONObjectOptJSONObject == null ? null : new C0020c(11, jSONObjectOptJSONObject);
            if (c0020c != null) {
                JSONObject jSONObject2 = (JSONObject) c0020c.f43j;
                ArrayList arrayList2 = new ArrayList();
                if (jSONObject2.has("productIds") && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("productIds")) != null) {
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                        arrayList2.add(jSONArrayOptJSONArray.optString(i4));
                    }
                }
                String strOptString3 = jSONObject2.optString("purchaseToken");
                AbstractC3284h.m5897d(strOptString3, "getPurchaseToken(...)");
                c2076v = new C2076v(strOptString3, arrayList2);
            } else {
                c2076v = null;
            }
            String strOptString4 = jSONObject.optString("orderId");
            String str = TextUtils.isEmpty(strOptString4) ? null : strOptString4;
            String strOptString5 = jSONObject.optString("packageName");
            AbstractC3284h.m5897d(strOptString5, "getPackageName(...)");
            long jOptLong = jSONObject.optLong("purchaseTime");
            String strOptString6 = jSONObject.optString("token", jSONObject.optString("purchaseToken"));
            AbstractC3284h.m5897d(strOptString6, "getPurchaseToken(...)");
            String str2 = purchase.f6446b;
            AbstractC3284h.m5897d(str2, "getSignature(...)");
            ArrayList arrayList3 = new ArrayList();
            if (jSONObject.has("productIds")) {
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("productIds");
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                        arrayList3.add(jSONArrayOptJSONArray2.optString(i5));
                    }
                }
            } else if (jSONObject.has("productId")) {
                arrayList3.add(jSONObject.optString("productId"));
            }
            boolean zOptBoolean = jSONObject.optBoolean("autoRenewing");
            String str3 = purchase.f6445a;
            AbstractC3284h.m5897d(str3, "getOriginalJson(...)");
            String strOptString7 = jSONObject.optString("developerPayload");
            AbstractC3284h.m5897d(strOptString7, "getDeveloperPayload(...)");
            boolean zOptBoolean2 = jSONObject.optBoolean("acknowledged", true);
            Iterator it2 = it;
            long jOptInt = jSONObject.optInt("quantity", 1);
            char c2 = jSONObject.optInt("purchaseState", 1) != 4 ? (char) 1 : (char) 2;
            EnumC2045E enumC2045E = EnumC2045E.f7089k;
            if (c2 != 0) {
                if (c2 == 1) {
                    enumC2045E = EnumC2045E.f7090l;
                } else if (c2 == 2) {
                    enumC2045E = EnumC2045E.f7091m;
                }
            }
            arrayList.add(new C2042B(str, strOptString5, jOptLong, strOptString6, str2, arrayList3, zOptBoolean, str3, strOptString7, zOptBoolean2, jOptInt, enumC2045E, c2066l, c2076v));
            it = it2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    public static final void m5204s(float f, float f4, float f5, int i4, long j4, InterfaceC1850d interfaceC1850d) {
        double d3;
        C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
        long jM88F = c0039gMo3754y.m88F();
        c0039gMo3754y.m87E().mo2940l();
        try {
            C1496k c1496k = (C1496k) c0039gMo3754y.f98j;
            c1496k.m2690D(C1506c.m2722d(j4), C1506c.m2723e(j4));
            c1496k.m2687A(f4, 0L);
            float f6 = 0.14f * f;
            C1565i c1565iM2964d = AbstractC1570n.m2964d();
            int i5 = i4 * 2;
            double d4 = 3.141592653589793d;
            if (i5 >= 0) {
                int i6 = 0;
                while (true) {
                    d3 = d4;
                    double d5 = (float) ((((double) i6) * d4) / ((double) i4));
                    float f7 = i6 % 2 == 0 ? f + f6 : f;
                    float fCos = ((float) Math.cos(d5)) * f7;
                    float fSin = ((float) Math.sin(d5)) * f7;
                    if (i6 == 0) {
                        c1565iM2964d.m2954f(fCos, fSin);
                    } else {
                        c1565iM2964d.m2953e(fCos, fSin);
                    }
                    if (i6 == i5) {
                        break;
                    }
                    i6++;
                    d4 = d3;
                }
            } else {
                d3 = 3.141592653589793d;
            }
            c1565iM2964d.m2951c();
            float f8 = (-f) * 0.3f;
            InterfaceC1850d.m3762l0(interfaceC1850d, c1565iM2964d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(f5, AbstractC1570n.m2962b(4292453441L))), new C1574r(C1574r.m2986b(f5, AbstractC1570n.m2962b(4286205714L)))}), m5193e(f8, f8), f * 2.0f, 8), null, 60);
            InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d, AbstractC1570n.m2962b(4282001936L), new C1853g(2.0f, 30), 52);
            InterfaceC1850d.m3756A(interfaceC1850d, AbstractC1570n.m2962b(4279504906L), f * 0.55f, 0L, null, 120);
            for (int i7 = 0; i7 < 5; i7++) {
                double d6 = (float) ((((double) (i7 * 2)) * d3) / ((double) 5));
                interfaceC1850d.mo3746N(C1574r.m2986b(0.9f * f5, AbstractC1570n.m2962b(4292453441L)), 0L, m5193e(((float) Math.cos(d6)) * f * 0.55f, ((float) Math.sin(d6)) * f * 0.55f), f * 0.09f, (496 & 16) != 0 ? 0 : 0);
            }
            InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(f5, AbstractC1570n.m2962b(4292453441L)), f * 0.12f, 0L, null, 120);
            InterfaceC1850d.m3756A(interfaceC1850d, AbstractC1570n.m2962b(4282001936L), f * 0.05f, 0L, null, 120);
        } finally {
            c0039gMo3754y.m87E().mo2939k();
            c0039gMo3754y.m101T(jM88F);
        }
    }

    /* JADX INFO: renamed from: t */
    public static final int m5205t(C0065l c0065l, int i4) {
        boolean z4 = AbstractC3284h.m5900g(c0065l.f185i, C0065l.f176j.f185i) >= 0;
        boolean z5 = i4 == 1;
        if (z5 && z4) {
            return 3;
        }
        if (z4) {
            return 1;
        }
        return z5 ? 2 : 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0068, code lost:
    
        if (r6.equals("aurora_borealis") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00fd, code lost:
    
        if (r6.equals("aurora") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0176, code lost:
    
        return p156j3.AbstractC2348k.m4531m0(new p112a0.C1574r[]{new p112a0.C1574r(p112a0.AbstractC1570n.m2962b(4278252286L)), new p112a0.C1574r(p112a0.AbstractC1570n.m2962b(4283411710L)), new p112a0.C1574r(p112a0.AbstractC1570n.m2962b(4278255495L)), new p112a0.C1574r(p112a0.AbstractC1570n.m2962b(4278252286L))});
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List m5206u(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        String strM1035c0 = AbstractC0444n.m1035c0(lowerCase, " ", "_");
        switch (strM1035c0.hashCode()) {
            case -1406381216:
                break;
            case -1264076821:
                if (strM1035c0.equals("deep_ocean")) {
                    return AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4278211284L)), new C1574r(AbstractC1570n.m2962b(4282606839L)), new C1574r(AbstractC1570n.m2962b(4285510140L)), new C1574r(AbstractC1570n.m2962b(4278211284L))});
                }
                return AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4294901887L)), new C1574r(AbstractC1570n.m2962b(4286513407L)), new C1574r(AbstractC1570n.m2962b(4278251775L)), new C1574r(AbstractC1570n.m2962b(4294901887L))});
            case -298327088:
                if (strM1035c0.equals("solar_flare")) {
                    return AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4294918508L)), new C1574r(AbstractC1570n.m2962b(4294921003L)), new C1574r(AbstractC1570n.m2962b(4294937600L)), new C1574r(AbstractC1570n.m2962b(4294918508L))});
                }
                return AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4294901887L)), new C1574r(AbstractC1570n.m2962b(4286513407L)), new C1574r(AbstractC1570n.m2962b(4278251775L)), new C1574r(AbstractC1570n.m2962b(4294901887L))});
            case 842858452:
                break;
            case 1657903487:
                if (strM1035c0.equals("electric_forest")) {
                    return AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4279343502L)), new C1574r(AbstractC1570n.m2962b(4281921405L)), new C1574r(AbstractC1570n.m2962b(4289265528L)), new C1574r(AbstractC1570n.m2962b(4279343502L))});
                }
                return AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4294901887L)), new C1574r(AbstractC1570n.m2962b(4286513407L)), new C1574r(AbstractC1570n.m2962b(4278251775L)), new C1574r(AbstractC1570n.m2962b(4294901887L))});
            default:
                return AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4294901887L)), new C1574r(AbstractC1570n.m2962b(4286513407L)), new C1574r(AbstractC1570n.m2962b(4278251775L)), new C1574r(AbstractC1570n.m2962b(4294901887L))});
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0254  */
    /* JADX WARN: Code duplicated, block: B:88:0x0174  */
    /* JADX INFO: renamed from: v */
    public static final String m5207v(Context context) {
        String str;
        Object next;
        String[] strArr;
        boolean z4;
        boolean z5;
        boolean z6;
        AbstractC3284h.m5898e(context, "context");
        Object systemService = context.getSystemService("usagestats");
        String str2 = null;
        UsageStatsManager usageStatsManager = systemService instanceof UsageStatsManager ? (UsageStatsManager) systemService : null;
        boolean z7 = true;
        if (usageStatsManager != null) {
            int i4 = Build.VERSION.SDK_INT;
            Object systemService2 = context.getSystemService("appops");
            AppOpsManager appOpsManager = systemService2 instanceof AppOpsManager ? (AppOpsManager) systemService2 : null;
            if (appOpsManager == null) {
                z6 = false;
            } else if ((i4 >= 29 ? appOpsManager.unsafeCheckOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName()) : appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName())) == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j4 = 60000;
                try {
                    UsageEvents usageEventsQueryEvents = usageStatsManager.queryEvents(jCurrentTimeMillis - j4, j4 + jCurrentTimeMillis);
                    UsageEvents.Event event = new UsageEvents.Event();
                    String str3 = null;
                    while (usageEventsQueryEvents.hasNextEvent()) {
                        usageEventsQueryEvents.getNextEvent(event);
                        if (event.getEventType() == 1) {
                            String packageName = event.getPackageName();
                            if (!(packageName == null || packageName.length() == 0) && !AbstractC3284h.m5894a(packageName, context.getPackageName()) && !m5176F(packageName)) {
                                str3 = packageName;
                            }
                        }
                    }
                    if (!(str3 == null || str3.length() == 0)) {
                        Log.d("SideTap.ForegroundDetector", "[UsageEvents.ACTIVITY_RESUMED] Detected foreground app: " + str3);
                        return str3;
                    }
                } catch (Exception e2) {
                    Log.d("SideTap.ForegroundDetector", "[UsageEvents] queryEvents failed: " + e2.getMessage());
                }
                try {
                    List<UsageStats> listQueryUsageStats = usageStatsManager.queryUsageStats(0, jCurrentTimeMillis - 86400000, jCurrentTimeMillis);
                    if (!(listQueryUsageStats == null || listQueryUsageStats.isEmpty())) {
                        UsageStats usageStats = null;
                        for (UsageStats usageStats2 : listQueryUsageStats) {
                            String packageName2 = usageStats2.getPackageName();
                            if (!(packageName2 == null || packageName2.length() == 0) && !AbstractC3284h.m5894a(packageName2, context.getPackageName()) && !m5176F(packageName2) && (usageStats == null || usageStats2.getLastTimeUsed() > usageStats.getLastTimeUsed())) {
                                usageStats = usageStats2;
                            }
                        }
                        if (usageStats != null && usageStats.getLastTimeUsed() > 0) {
                            Log.d("SideTap.ForegroundDetector", "[queryUsageStats.24h] Detected foreground app: " + usageStats.getPackageName());
                            return usageStats.getPackageName();
                        }
                    }
                } catch (Exception e4) {
                    Log.d("SideTap.ForegroundDetector", "[queryUsageStats] failed: " + e4.getMessage());
                }
            } else {
                Log.d("SideTap.ForegroundDetector", "Usage Access is not granted or UsageStatsManager is unavailable");
            }
        } else {
            Log.d("SideTap.ForegroundDetector", "Usage Access is not granted or UsageStatsManager is unavailable");
        }
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null) {
            String strM4171y = tapAccessibilityService.m4171y();
            if (!(strM4171y == null || strM4171y.length() == 0) && !AbstractC3284h.m5894a(strM4171y, context.getPackageName()) && !m5176F(strM4171y)) {
                Log.d("SideTap.ForegroundDetector", "[Accessibility.foregroundAppPackage] Detected foreground app: ".concat(strM4171y));
                return strM4171y;
            }
            String str4 = tapAccessibilityService.f6881n;
            if (!(str4 == null || str4.length() == 0) && !AbstractC3284h.m5894a(str4, context.getPackageName()) && !m5176F(str4)) {
                Log.d("SideTap.ForegroundDetector", "[Accessibility.currentPackageName] Detected foreground app: ".concat(str4));
                return str4;
            }
        } else {
            Log.d("SideTap.ForegroundDetector", "TapAccessibilityService.instance is null");
        }
        try {
            Object systemService3 = context.getSystemService("activity");
            ActivityManager activityManager = systemService3 instanceof ActivityManager ? (ActivityManager) systemService3 : null;
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
            if (!(runningAppProcesses == null || runningAppProcesses.isEmpty())) {
                Iterator<T> it = runningAppProcesses.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                    if (runningAppProcessInfo.importance != 100) {
                        z4 = false;
                    } else {
                        String[] strArr2 = runningAppProcessInfo.pkgList;
                        if (strArr2 != null) {
                            z5 = strArr2.length == 0;
                        }
                        if (z5) {
                            z4 = false;
                        } else {
                            AbstractC3284h.m5897d(strArr2, "pkgList");
                            if (AbstractC3284h.m5894a(strArr2.length == 0 ? null : strArr2[0], context.getPackageName())) {
                                z4 = false;
                            } else {
                                String[] strArr3 = runningAppProcessInfo.pkgList;
                                AbstractC3284h.m5897d(strArr3, "pkgList");
                                String str5 = strArr3.length == 0 ? null : strArr3[0];
                                if (str5 == null) {
                                    str5 = "";
                                }
                                if (m5176F(str5)) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                            }
                        }
                    }
                } while (!z4);
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 = (ActivityManager.RunningAppProcessInfo) next;
                String str6 = (runningAppProcessInfo2 == null || (strArr = runningAppProcessInfo2.pkgList) == null || strArr.length == 0) ? null : strArr[0];
                if (str6 != null && str6.length() != 0) {
                    z7 = false;
                }
                if (!z7) {
                    Log.d("SideTap.ForegroundDetector", "[ActivityManager.runningAppProcesses] Detected foreground app: " + str6);
                    return str6;
                }
            }
        } catch (Exception e5) {
            Log.d("SideTap.ForegroundDetector", "[ActivityManager] failed: " + e5.getMessage());
        }
        if (tapAccessibilityService == null || (str = tapAccessibilityService.f6881n) == null) {
            String string = context.getSharedPreferences("droidlab_prefs", 0).getString("last_non_system_foreground_package", null);
            if (string != null && !string.equals(context.getPackageName()) && !m5176F(string)) {
                str2 = string;
            }
            str = str2;
        }
        Log.d("SideTap.ForegroundDetector", "All detectors finished without finding non-system foreground app, returning fallback: " + str);
        return str;
    }

    /* JADX INFO: renamed from: w */
    public static Executor m5208w(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? AbstractC1261c.m2258a(context) : new ExecutorC1431d(new Handler(context.getMainLooper()), 0);
    }

    /* JADX INFO: renamed from: x */
    public static final Set m5209x(SharedPreferences sharedPreferences, String str) {
        C2359v c2359v = C2359v.f8138i;
        AbstractC3284h.m5898e(sharedPreferences, "prefs");
        AbstractC3284h.m5898e(str, "key");
        try {
            Object obj = sharedPreferences.getAll().get(str);
            if (obj != null) {
                if (obj instanceof Set) {
                    Set set = obj instanceof Set ? (Set) obj : null;
                    if (set == null) {
                        set = c2359v;
                    }
                    if (!set.isEmpty()) {
                        Log.d("ComposeHelpers", "getSafeFlutterStringSet(" + str + ") [Set] -> " + set);
                    }
                    return set;
                }
                if (obj instanceof List) {
                    List list = obj instanceof List ? (List) obj : null;
                    Set setM4562h0 = list != null ? AbstractC2349l.m4562h0(list) : c2359v;
                    if (!setM4562h0.isEmpty()) {
                        Log.d("ComposeHelpers", "getSafeFlutterStringSet(" + str + ") [List] -> " + setM4562h0);
                    }
                    return setM4562h0;
                }
                if (obj instanceof String) {
                    int i4 = 0;
                    if (AbstractC0444n.m1036d0((String) obj, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false)) {
                        String strSubstring = ((String) obj).substring(40);
                        AbstractC3284h.m5897d(strSubstring, "substring(...)");
                        if (AbstractC0444n.m1036d0(strSubstring, "!", false)) {
                            strSubstring = strSubstring.substring(1);
                            AbstractC3284h.m5897d(strSubstring, "substring(...)");
                        }
                        try {
                            ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(Base64.decode(strSubstring, 0)));
                            try {
                                Object object = objectInputStream.readObject();
                                List list2 = object instanceof List ? (List) object : null;
                                if (list2 != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : list2) {
                                        if (obj2 instanceof String) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    Set setM4562h1 = AbstractC2349l.m4562h0(arrayList);
                                    if (!setM4562h1.isEmpty()) {
                                        Log.d("ComposeHelpers", "getSafeFlutterStringSet(" + str + ") [Base64] -> " + setM4562h1);
                                    }
                                    objectInputStream.close();
                                    return setM4562h1;
                                }
                                objectInputStream.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    C2528a.m4937f(objectInputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Exception e2) {
                            Log.e("ComposeHelpers", "Failed to deserialize base64 list for " + str + ", falling back to string parsing", e2);
                        }
                        Log.e("ComposeHelpers", "Failed to deserialize base64 list for " + str + ", falling back to string parsing", e2);
                    }
                    boolean zM1036d0 = AbstractC0444n.m1036d0((String) obj, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false);
                    Object obj3 = obj;
                    if (zM1036d0) {
                        String strSubstring2 = ((String) obj).substring(41);
                        AbstractC3284h.m5897d(strSubstring2, "substring(...)");
                        obj3 = strSubstring2;
                    }
                    boolean zM1036d1 = AbstractC0444n.m1036d0((String) obj3, "[", false);
                    Object obj4 = obj3;
                    if (zM1036d1) {
                        boolean zEndsWith = ((String) obj3).endsWith("]");
                        obj4 = obj3;
                        if (zEndsWith) {
                            String strSubstring3 = ((String) obj3).substring(1, ((String) obj3).length() - 1);
                            AbstractC3284h.m5897d(strSubstring3, "substring(...)");
                            obj4 = strSubstring3;
                        }
                    }
                    if (AbstractC0437g.m1008E0((String) obj4).toString().length() != 0) {
                        List listM1026y0 = AbstractC0437g.m1026y0((CharSequence) obj4, new String[]{","}, 6);
                        ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
                        Iterator it = listM1026y0.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(AbstractC0437g.m1023v0(AbstractC0437g.m1023v0(AbstractC0437g.m1008E0((String) it.next()).toString(), "\""), "'"));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size = arrayList2.size();
                        while (i4 < size) {
                            Object obj5 = arrayList2.get(i4);
                            i4++;
                            if (((String) obj5).length() > 0) {
                                arrayList3.add(obj5);
                            }
                        }
                        Set setM4562h2 = AbstractC2349l.m4562h0(arrayList3);
                        if (!setM4562h2.isEmpty()) {
                            Log.d("ComposeHelpers", "getSafeFlutterStringSet(" + str + ") [StringSplit] -> " + setM4562h2);
                        }
                        return setM4562h2;
                    }
                }
            }
            return c2359v;
        } catch (Exception e4) {
            Log.e("ComposeHelpers", "Error parsing string set ".concat(str), e4);
            return c2359v;
        }
    }

    /* JADX INFO: renamed from: y */
    public static final int m5210y(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: z */
    public static void m5211z(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    /* JADX INFO: renamed from: J */
    public abstract void mo1989J(C1106f c1106f, C1106f c1106f2);

    /* JADX INFO: renamed from: K */
    public abstract void mo1990K(C1106f c1106f, Thread thread);

    /* JADX INFO: renamed from: T */
    public abstract long mo3996T();

    /* JADX INFO: renamed from: U */
    public abstract void mo3816U(C1874E1 c1874e1, C1874E1 c1874e2);

    /* JADX INFO: renamed from: W */
    public abstract void mo3817W(C1874E1 c1874e1, Thread thread);

    /* JADX INFO: renamed from: X */
    public abstract boolean mo3818X(C1877F1 c1877f1, C1908T0 c1908t0, C1908T0 c1908t1);

    /* JADX INFO: renamed from: Y */
    public abstract boolean mo3819Y(C1877F1 c1877f1, Object obj, Object obj2);

    /* JADX INFO: renamed from: Z */
    public abstract boolean mo3820Z(C1877F1 c1877f1, C1874E1 c1874e1, C1874E1 c1874e2);

    /* JADX INFO: renamed from: h */
    public abstract boolean mo1991h(AbstractFutureC1107g abstractFutureC1107g, C1103c c1103c);

    /* JADX INFO: renamed from: i */
    public abstract boolean mo1992i(AbstractFutureC1107g abstractFutureC1107g, Object obj, Object obj2);

    /* JADX INFO: renamed from: j */
    public abstract boolean mo1993j(AbstractFutureC1107g abstractFutureC1107g, C1106f c1106f, C1106f c1106f2);
}
