package p011C0;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1862A1;
import com.google.android.gms.internal.play_billing.C1932d1;
import com.google.android.gms.internal.play_billing.C1935e1;
import com.google.android.gms.internal.play_billing.C1938f1;
import com.google.android.gms.internal.play_billing.C1941g1;
import com.google.android.gms.internal.play_billing.C1950j1;
import com.google.android.gms.internal.play_billing.C1959m1;
import com.google.android.gms.internal.play_billing.C1962n1;
import com.google.android.gms.internal.play_billing.C1977s1;
import com.google.android.gms.internal.play_billing.C1983u1;
import com.google.android.gms.internal.play_billing.C1986v1;
import com.google.android.gms.internal.play_billing.C1989w1;
import com.google.android.gms.internal.play_billing.C1998z1;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p003A2.C0020c;
import p005B.AbstractC0025a;
import p006B0.C0030b;
import p008B2.C0039g;
import p013C2.C0090P;
import p013C2.C0128o;
import p013C2.RunnableC0131r;
import p013C2.RunnableC0136w;
import p018D2.C0180F2;
import p018D2.C0240V;
import p018D2.C0244W;
import p023E2.C0413f;
import p023E2.C0416i;
import p023E2.C0417j;
import p024E3.C0435e;
import p033G2.C0641j;
import p041I1.C0834b;
import p041I1.InterfaceC0840h;
import p043I3.C0877e;
import p043I3.C0886n;
import p043I3.C0888p;
import p043I3.C0889q;
import p043I3.InterfaceC0879g;
import p043I3.InterfaceC0880h;
import p048J3.C0938a;
import p048J3.C0957t;
import p054L.C1008e;
import p068O1.C1154r;
import p068O1.InterfaceC1130I;
import p069O2.C1182s;
import p069O2.InterfaceC1184u;
import p075Q.C1245b;
import p075Q.InterfaceC1257n;
import p077Q1.C1265b;
import p078Q2.C1268b;
import p081R1.C1313a;
import p089T1.C1385i;
import p089T1.C1393q;
import p093U1.C1414d;
import p093U1.C1415e;
import p095V1.InterfaceC1421b;
import p102X0.C1454c;
import p106Y2.AbstractC1489d;
import p106Y2.C1487b;
import p106Y2.C1491f;
import p106Y2.C1496k;
import p106Y2.C1497l;
import p106Y2.C1499n;
import p106Y2.EnumC1492g;
import p110Z2.C1522a;
import p110Z2.C1530i;
import p110Z2.C1533l;
import p110Z2.C1539r;
import p110Z2.InterfaceC1525d;
import p110Z2.InterfaceC1535n;
import p146h2.C2148g;
import p150i1.C2210n;
import p150i1.C2211o;
import p152i3.C2246m;
import p159k1.C2412i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p183p2.AbstractC2686a;
import p190r.AbstractC2864i;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C0.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0072s implements InterfaceC0840h, InterfaceC0879g, InterfaceC1130I, InterfaceC1184u, InterfaceC1257n, InterfaceC1421b, InterfaceC1535n, InterfaceC1525d {

    /* JADX INFO: renamed from: l */
    public static C0072s f198l;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f199i;

    /* JADX INFO: renamed from: j */
    public Object f200j;

    /* JADX INFO: renamed from: k */
    public Object f201k;

    public /* synthetic */ C0072s(int i4, Object obj, Object obj2, boolean z4) {
        this.f199i = i4;
        this.f200j = obj2;
        this.f201k = obj;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0081 A[RETURN] */
    /* JADX INFO: renamed from: e */
    public static int m144e(C0072s c0072s, JSONArray jSONArray) throws JSONException, NoSuchFieldException {
        int i4;
        String str;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            String string = jSONArray.getString(i7);
            int[] iArrM5507e = AbstractC2864i.m5507e(4);
            int length = iArrM5507e.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    throw new NoSuchFieldException(AbstractC0025a.m58t("No such DeviceOrientation: ", string));
                }
                i4 = iArrM5507e[i8];
                if (i4 == 1) {
                    str = "DeviceOrientation.portraitUp";
                } else if (i4 == 2) {
                    str = "DeviceOrientation.portraitDown";
                } else if (i4 == 3) {
                    str = "DeviceOrientation.landscapeLeft";
                } else {
                    if (i4 != 4) {
                        throw null;
                    }
                    str = "DeviceOrientation.landscapeRight";
                }
                if (str.equals(string)) {
                    break;
                }
                i8++;
            }
            int iM5506d = AbstractC2864i.m5506d(i4);
            if (iM5506d == 0) {
                i5 |= 1;
            } else if (iM5506d == 1) {
                i5 |= 4;
            } else if (iM5506d == 2) {
                i5 |= 2;
            } else if (iM5506d == 3) {
                i5 |= 8;
            }
            if (i6 == 0) {
                i6 = i5;
            }
        }
        if (i5 == 0) {
            return -1;
        }
        switch (i5) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return 0;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
            case 9:
            case 12:
            case 13:
            case 14:
                if (i6 == 2) {
                    return 0;
                }
                if (i6 != 4) {
                    if (i6 != 8) {
                        return 1;
                    }
                    return 8;
                }
                return 9;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return 9;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return 12;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return 8;
            case 10:
                return 11;
            case 11:
                return 2;
            case 15:
                return 13;
            default:
                return 1;
        }
    }

    /* JADX INFO: renamed from: g */
    public static ArrayList m145g(C0072s c0072s, JSONArray jSONArray) throws JSONException, NoSuchFieldException {
        EnumC1492g enumC1492g;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            String string = jSONArray.getString(i4);
            EnumC1492g[] enumC1492gArrValues = EnumC1492g.values();
            int length = enumC1492gArrValues.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    throw new NoSuchFieldException(AbstractC0025a.m58t("No such SystemUiOverlay: ", string));
                }
                enumC1492g = enumC1492gArrValues[i5];
                if (enumC1492g.f5191i.equals(string)) {
                    break;
                }
                i5++;
            }
            int iOrdinal = enumC1492g.ordinal();
            if (iOrdinal == 0) {
                arrayList.add(EnumC1492g.f5188j);
            } else if (iOrdinal == 1) {
                arrayList.add(EnumC1492g.f5189k);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static int m146h(C0072s c0072s, String str) throws NoSuchFieldException {
        String str2;
        for (int i4 : AbstractC2864i.m5507e(4)) {
            if (i4 == 1) {
                str2 = "SystemUiMode.leanBack";
            } else if (i4 == 2) {
                str2 = "SystemUiMode.immersive";
            } else if (i4 == 3) {
                str2 = "SystemUiMode.immersiveSticky";
            } else {
                if (i4 != 4) {
                    throw null;
                }
                str2 = "SystemUiMode.edgeToEdge";
            }
            if (str2.equals(str)) {
                int iM5506d = AbstractC2864i.m5506d(i4);
                if (iM5506d == 0) {
                    return 1;
                }
                if (iM5506d != 1) {
                    return iM5506d != 2 ? 4 : 3;
                }
                return 2;
            }
        }
        throw new NoSuchFieldException(AbstractC0025a.m58t("No such SystemUiMode: ", str));
    }

    /* JADX INFO: renamed from: i */
    public static C1491f m147i(C0072s c0072s, JSONObject jSONObject) {
        return new C1491f(!jSONObject.isNull("statusBarColor") ? Integer.valueOf(jSONObject.getInt("statusBarColor")) : null, !jSONObject.isNull("statusBarIconBrightness") ? AbstractC1489d.m2651a(jSONObject.getString("statusBarIconBrightness")) : 0, !jSONObject.isNull("systemStatusBarContrastEnforced") ? Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced")) : null, !jSONObject.isNull("systemNavigationBarColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarColor")) : null, jSONObject.isNull("systemNavigationBarIconBrightness") ? 0 : AbstractC1489d.m2651a(jSONObject.getString("systemNavigationBarIconBrightness")), !jSONObject.isNull("systemNavigationBarDividerColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor")) : null, jSONObject.isNull("systemNavigationBarContrastEnforced") ? null : Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced")));
    }

    /* JADX INFO: renamed from: k */
    public static HashMap m148k(String str, int i4, int i5, int i6, int i7) {
        HashMap map = new HashMap();
        map.put("text", str);
        map.put("selectionBase", Integer.valueOf(i4));
        map.put("selectionExtent", Integer.valueOf(i5));
        map.put("composingBase", Integer.valueOf(i6));
        map.put("composingExtent", Integer.valueOf(i7));
        return map;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m149r(C0072s c0072s, float f, float f4) {
        c0072s.getClass();
        Path path = new Path();
        path.moveTo(f, f4);
        GestureDescription gestureDescriptionBuild = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 60L)).build();
        AbstractC3284h.m5897d(gestureDescriptionBuild, "build(...)");
        return c0072s.m158l(gestureDescriptionBuild, null);
    }

    /* JADX INFO: renamed from: A */
    public void m150A(C1998z1 c1998z1) {
        try {
            C0641j c0641j = (C0641j) this.f201k;
            C1986v1 c1986v1M4081t = C1989w1.m4081t();
            c1986v1M4081t.m4061d((C1962n1) this.f200j);
            c1986v1M4081t.m4047c();
            C1989w1.m4079r((C1989w1) c1986v1M4081t.f6719j, c1998z1);
            c0641j.m1241b((C1989w1) c1986v1M4081t.m4045a());
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m151B(C1862A1 c1862a1) {
        if (c1862a1 == null) {
            return;
        }
        try {
            C1986v1 c1986v1M4081t = C1989w1.m4081t();
            c1986v1M4081t.m4061d((C1962n1) this.f200j);
            c1986v1M4081t.m4047c();
            C1989w1.m4080s((C1989w1) c1986v1M4081t.f6719j, c1862a1);
            ((C0641j) this.f201k).m1241b((C1989w1) c1986v1M4081t.m4045a());
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m152C(C1935e1 c1935e1, C1962n1 c1962n1) {
        if (c1935e1 == null) {
            return;
        }
        try {
            C1986v1 c1986v1M4081t = C1989w1.m4081t();
            c1986v1M4081t.m4061d(c1962n1);
            c1986v1M4081t.m4047c();
            C1989w1.m4075n((C1989w1) c1986v1M4081t.f6719j, c1935e1);
            ((C0641j) this.f201k).m1241b((C1989w1) c1986v1M4081t.m4045a());
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: D */
    public void m153D(C1941g1 c1941g1, C1962n1 c1962n1) {
        if (c1941g1 == null) {
            return;
        }
        try {
            C1986v1 c1986v1M4081t = C1989w1.m4081t();
            c1986v1M4081t.m4061d(c1962n1);
            c1986v1M4081t.m4047c();
            C1989w1.m4076o((C1989w1) c1986v1M4081t.f6719j, c1941g1);
            ((C0641j) this.f201k).m1241b((C1989w1) c1986v1M4081t.m4045a());
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // p075Q.InterfaceC1257n
    /* JADX INFO: renamed from: a */
    public Object mo154a(Object obj) {
        return ((InterfaceC3204c) this.f201k).mo64h(obj);
    }

    @Override // p075Q.InterfaceC1257n
    /* JADX INFO: renamed from: b */
    public Object mo155b(C1245b c1245b, Object obj) {
        return ((InterfaceC3206e) this.f200j).mo63f(c1245b, obj);
    }

    @Override // p069O2.InterfaceC1184u
    /* JADX INFO: renamed from: c */
    public void mo156c(KeyEvent keyEvent, C0641j c0641j) {
        int action = keyEvent.getAction();
        if (action != 0 && action != 1) {
            c0641j.m1240a(false);
            return;
        }
        Character chM458a = ((C0180F2) this.f201k).m458a(keyEvent.getUnicodeChar());
        boolean z4 = action != 0;
        C1487b c1487b = (C1487b) this.f200j;
        C0090P c0090p = new C0090P(2, c0641j);
        C0417j c0417j = c1487b.f5174a;
        HashMap map = new HashMap();
        map.put("type", z4 ? "keyup" : "keydown");
        map.put("keymap", "android");
        map.put("flags", Integer.valueOf(keyEvent.getFlags()));
        map.put("plainCodePoint", Integer.valueOf(keyEvent.getUnicodeChar(0)));
        map.put("codePoint", Integer.valueOf(keyEvent.getUnicodeChar()));
        map.put("keyCode", Integer.valueOf(keyEvent.getKeyCode()));
        map.put("scanCode", Integer.valueOf(keyEvent.getScanCode()));
        map.put("metaState", Integer.valueOf(keyEvent.getMetaState()));
        map.put("character", chM458a.toString());
        map.put("source", Integer.valueOf(keyEvent.getSource()));
        map.put("deviceId", Integer.valueOf(keyEvent.getDeviceId()));
        map.put("repeatCount", Integer.valueOf(keyEvent.getRepeatCount()));
        c0417j.m982n(map, new C0090P(5, c0090p));
    }

    @Override // p110Z2.InterfaceC1525d
    /* JADX INFO: renamed from: d */
    public void mo157d(Object obj) {
        C0039g c0039g = (C0039g) this.f201k;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) c0039g.f98j;
        C1499n c1499n = (C1499n) this.f200j;
        concurrentLinkedQueue.remove(c1499n);
        if (((ConcurrentLinkedQueue) c0039g.f98j).isEmpty()) {
            return;
        }
        Log.e("SettingsChannel", "The queue becomes empty after removing config generation " + c1499n.f5223a);
    }

    @Override // p110Z2.InterfaceC1535n
    /* JADX INFO: renamed from: f */
    public void mo18f(C1522a c1522a, C1497l c1497l) {
        C0020c c0020c = (C0020c) this.f201k;
        if (((C0039g) c0020c.f43j) == null) {
            c1497l.m2709d((Map) this.f200j);
            return;
        }
        String str = (String) c1522a.f5312j;
        str.getClass();
        if (!str.equals("getKeyboardState")) {
            c1497l.m2708b();
            return;
        }
        try {
            this.f200j = Collections.unmodifiableMap(((C1182s) ((InterfaceC1184u[]) ((C0039g) c0020c.f43j).f98j)[0]).f4418j);
        } catch (IllegalStateException e2) {
            c1497l.m2707a("error", e2.getMessage(), null);
        }
        c1497l.m2709d((Map) this.f200j);
    }

    @Override // p147h3.InterfaceC2156a
    public Object get() {
        return new C1415e((Context) ((C1008e) this.f200j).f3818i, (C1414d) ((C0020c) this.f201k).get());
    }

    /* JADX INFO: renamed from: l */
    public boolean m158l(GestureDescription gestureDescription, C0128o c0128o) {
        boolean zDispatchGesture;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f201k;
        if (!atomicBoolean.compareAndSet(false, true)) {
            if (c0128o != null) {
                c0128o.mo64h(Boolean.FALSE);
            }
            return false;
        }
        try {
            zDispatchGesture = ((AccessibilityService) this.f200j).dispatchGesture(gestureDescription, new C0413f(this, c0128o), null);
        } catch (Throwable th) {
            Log.w("GestureDispatcher", "dispatchGesture threw", th);
            th.getMessage();
            zDispatchGesture = false;
        }
        if (!zDispatchGesture) {
            atomicBoolean.set(false);
        }
        return zDispatchGesture;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX INFO: renamed from: m */
    public CctBackendFactory m159m(String str) {
        Bundle bundle;
        Map map;
        Object obj;
        if (((Map) this.f201k) == null) {
            Context context = (Context) this.f200j;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.f201k = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.f201k = map;
        }
        String str4 = (String) ((Map) this.f201k).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e2) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e2);
            return null;
        } catch (IllegalAccessException e4) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e4);
            return null;
        } catch (InstantiationException e5) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e5);
            return null;
        } catch (NoSuchMethodException e6) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e6);
            return null;
        } catch (InvocationTargetException e7) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public List m160n() {
        if (((C0435e) this.f201k) == null) {
            this.f201k = new C0435e(this);
        }
        C0435e c0435e = (C0435e) this.f201k;
        AbstractC3284h.m5895b(c0435e);
        return c0435e;
    }

    /* JADX INFO: renamed from: o */
    public void m161o(C1454c c1454c) {
        Handler handler = (Handler) this.f201k;
        C0020c c0020c = (C0020c) this.f200j;
        int i4 = c1454c.f5101b;
        if (i4 != 0) {
            handler.post(new RunnableC0136w(c0020c, i4));
        } else {
            handler.post(new RunnableC0131r(c0020c, 17, c1454c.f5100a));
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean m162p(C0416i c0416i) {
        AccessibilityNodeInfo accessibilityNodeInfo = c0416i.f2040a;
        Rect rect = c0416i.f2041b;
        if (accessibilityNodeInfo.performAction(16)) {
            return true;
        }
        C0072s c0072s = ((C0244W) this.f200j).f932f;
        if (c0072s != null) {
            return m149r(c0072s, rect.exactCenterX(), rect.exactCenterY());
        }
        AbstractC3284h.m5903j("dispatcher");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v6, types: [o3.i, v3.e] */
    @Override // p043I3.InterfaceC0879g
    /* JADX INFO: renamed from: q */
    public Object mo27q(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) {
        C0886n c0886n;
        Throwable th;
        C0957t c0957t;
        C0072s c0072s;
        InterfaceC0880h interfaceC0880h2;
        InterfaceC0879g interfaceC0879g;
        C0889q c0889q;
        C0877e c0877e;
        switch (this.f199i) {
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                if (interfaceC2542c instanceof C0886n) {
                    c0886n = (C0886n) interfaceC2542c;
                    int i4 = c0886n.f3458m;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0886n.f3458m = i4 - Integer.MIN_VALUE;
                    } else {
                        c0886n = new C0886n(this, interfaceC2542c);
                    }
                } else {
                    c0886n = new C0886n(this, interfaceC2542c);
                }
                Object obj = c0886n.f3457l;
                int i5 = c0886n.f3458m;
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (i5 == 0) {
                    AbstractC3457a.m6026U(obj);
                    InterfaceC2547h interfaceC2547h = c0886n.f9069j;
                    AbstractC3284h.m5895b(interfaceC2547h);
                    C0957t c0957t2 = new C0957t(interfaceC0880h, interfaceC2547h);
                    try {
                        C2210n c2210n = (C2210n) this.f200j;
                        c0886n.f3460o = this;
                        c0886n.f3461p = interfaceC0880h;
                        c0886n.f3462q = c0957t2;
                        c0886n.f3458m = 1;
                        if (c2210n.mo63f(c0957t2, c0886n) == enumC2577a) {
                            return enumC2577a;
                        }
                        c0072s = this;
                        interfaceC0880h2 = interfaceC0880h;
                        c0957t = c0957t2;
                        c0957t.mo5125o();
                        interfaceC0879g = (InterfaceC0879g) c0072s.f201k;
                        c0886n.f3460o = null;
                        c0886n.f3461p = null;
                        c0886n.f3462q = null;
                        c0886n.f3458m = 2;
                        if (interfaceC0879g.mo27q(interfaceC0880h2, c0886n) == enumC2577a) {
                            return enumC2577a;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c0957t = c0957t2;
                        c0957t.mo5125o();
                        throw th;
                    }
                } else if (i5 == 1) {
                    c0957t = c0886n.f3462q;
                    interfaceC0880h2 = c0886n.f3461p;
                    c0072s = c0886n.f3460o;
                    try {
                        AbstractC3457a.m6026U(obj);
                        c0957t.mo5125o();
                        interfaceC0879g = (InterfaceC0879g) c0072s.f201k;
                        c0886n.f3460o = null;
                        c0886n.f3461p = null;
                        c0886n.f3462q = null;
                        c0886n.f3458m = 2;
                        if (interfaceC0879g.mo27q(interfaceC0880h2, c0886n) == enumC2577a) {
                            return enumC2577a;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        c0957t.mo5125o();
                        throw th;
                    }
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj);
                }
                return C2246m.f7694a;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                Object objMo27q = ((InterfaceC0879g) this.f200j).mo27q(new C0888p(new C3291o(), interfaceC0880h, (InterfaceC3206e) this.f201k), interfaceC2542c);
                return objMo27q == EnumC2577a.f8847i ? objMo27q : C2246m.f7694a;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                if (interfaceC2542c instanceof C0889q) {
                    c0889q = (C0889q) interfaceC2542c;
                    int i6 = c0889q.f3473m;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c0889q.f3473m = i6 - Integer.MIN_VALUE;
                    } else {
                        c0889q = new C0889q(this, interfaceC2542c);
                    }
                } else {
                    c0889q = new C0889q(this, interfaceC2542c);
                }
                Object obj2 = c0889q.f3472l;
                int i7 = c0889q.f3473m;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0877e = c0889q.f3475o;
                    try {
                        AbstractC3457a.m6026U(obj2);
                    } catch (C0938a e2) {
                        e = e2;
                        if (e.f3654i != c0877e) {
                            throw e;
                        }
                    }
                    break;
                } else {
                    AbstractC3457a.m6026U(obj2);
                    C0072s c0072s2 = (C0072s) this.f200j;
                    C0877e c0877e2 = new C0877e((C2211o) this.f201k, interfaceC0880h);
                    try {
                        c0889q.f3475o = c0877e2;
                        c0889q.f3473m = 1;
                        Object objMo27q2 = c0072s2.mo27q(c0877e2, c0889q);
                        EnumC2577a enumC2577a2 = EnumC2577a.f8847i;
                        if (objMo27q2 == enumC2577a2) {
                            return enumC2577a2;
                        }
                    } catch (C0938a e4) {
                        e = e4;
                        c0877e = c0877e2;
                        if (e.f3654i != c0877e) {
                            throw e;
                        }
                    }
                }
                return C2246m.f7694a;
            default:
                Object objMo27q3 = ((InterfaceC0879g) this.f200j).mo27q(new C0877e(interfaceC0880h, (C0240V) this.f201k, 3), interfaceC2542c);
                return objMo27q3 == EnumC2577a.f8847i ? objMo27q3 : C2246m.f7694a;
        }
    }

    /* JADX INFO: renamed from: s */
    public Rect m163s() {
        List<AccessibilityWindowInfo> windows;
        TapAccessibilityService tapAccessibilityService = (TapAccessibilityService) this.f201k;
        String str = ((C0244W) this.f200j).f933g;
        Object obj = null;
        if (str == null) {
            return null;
        }
        try {
            windows = tapAccessibilityService.getWindows();
        } catch (Throwable unused) {
            windows = null;
        }
        if (windows != null) {
            for (Object obj2 : windows) {
                AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) obj2;
                if (accessibilityWindowInfo.getType() == 1) {
                    if (AbstractC3284h.m5894a((String) tapAccessibilityService.f6883p.get(Integer.valueOf(accessibilityWindowInfo.getId())), str) || accessibilityWindowInfo.isFocused()) {
                        obj = obj2;
                        break;
                    }
                }
            }
            AccessibilityWindowInfo accessibilityWindowInfo2 = (AccessibilityWindowInfo) obj;
            if (accessibilityWindowInfo2 != null) {
                Rect rect = new Rect();
                accessibilityWindowInfo2.getBoundsInScreen(rect);
                int iMin = (int) (Math.min(rect.width(), rect.height()) * 0.12f);
                rect.inset(iMin, iMin);
                return rect;
            }
        }
        return AbstractC2686a.m5183O(tapAccessibilityService);
    }

    /* JADX INFO: renamed from: t */
    public void m164t(C1935e1 c1935e1) {
        try {
            m152C(c1935e1, (C1962n1) this.f200j);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m165u(C1935e1 c1935e1, int i4) {
        try {
            C1959m1 c1959m1 = (C1959m1) ((C1962n1) this.f200j).m4057g();
            c1959m1.m4047c();
            C1962n1.m4006p((C1962n1) c1959m1.f6719j, i4);
            this.f200j = (C1962n1) c1959m1.m4045a();
            m164t(c1935e1);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m166v(C1935e1 c1935e1, int i4, long j4) {
        try {
            C1959m1 c1959m1 = (C1959m1) ((C1962n1) this.f200j).m4057g();
            c1959m1.m4047c();
            C1962n1.m4006p((C1962n1) c1959m1.f6719j, i4);
            C1962n1 c1962n1 = (C1962n1) c1959m1.m4045a();
            this.f200j = c1962n1;
            if (j4 != 0) {
                C1959m1 c1959m2 = (C1959m1) c1962n1.m4057g();
                c1959m2.m4047c();
                C1962n1.m4008r((C1962n1) c1959m2.f6719j, j4);
                c1962n1 = (C1962n1) c1959m2.m4045a();
            }
            m152C(c1935e1, c1962n1);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m167w(C1935e1 c1935e1, long j4, boolean z4) {
        C1962n1 c1962n1;
        try {
            C1932d1 c1932d1 = (C1932d1) c1935e1.m4057g();
            C1977s1 c1977s1 = (C1977s1) c1935e1.m3975o().m4057g();
            c1977s1.m4047c();
            C1983u1.m4048n((C1983u1) c1977s1.f6719j, z4);
            c1932d1.m4047c();
            C1935e1.m3971s((C1935e1) c1932d1.f6719j, (C1983u1) c1977s1.m4045a());
            C1935e1 c1935e2 = (C1935e1) c1932d1.m4045a();
            if (j4 == 0) {
                c1962n1 = (C1962n1) this.f200j;
            } else {
                C1959m1 c1959m1 = (C1959m1) ((C1962n1) this.f200j).m4057g();
                c1959m1.m4047c();
                C1962n1.m4008r((C1962n1) c1959m1.f6719j, j4);
                c1962n1 = (C1962n1) c1959m1.m4045a();
            }
            m152C(c1935e2, c1962n1);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: x */
    public void m168x(C1935e1 c1935e1, int i4, long j4, boolean z4) {
        C1962n1 c1962n1;
        try {
            C1959m1 c1959m1 = (C1959m1) ((C1962n1) this.f200j).m4057g();
            c1959m1.m4047c();
            C1962n1.m4006p((C1962n1) c1959m1.f6719j, i4);
            this.f200j = (C1962n1) c1959m1.m4045a();
            C1932d1 c1932d1 = (C1932d1) c1935e1.m4057g();
            C1977s1 c1977s1 = (C1977s1) c1935e1.m3975o().m4057g();
            c1977s1.m4047c();
            C1983u1.m4048n((C1983u1) c1977s1.f6719j, z4);
            c1932d1.m4047c();
            C1935e1.m3971s((C1935e1) c1932d1.f6719j, (C1983u1) c1977s1.m4045a());
            C1935e1 c1935e2 = (C1935e1) c1932d1.m4045a();
            if (j4 == 0) {
                c1962n1 = (C1962n1) this.f200j;
            } else {
                C1959m1 c1959m2 = (C1959m1) ((C1962n1) this.f200j).m4057g();
                c1959m2.m4047c();
                C1962n1.m4008r((C1962n1) c1959m2.f6719j, j4);
                c1962n1 = (C1962n1) c1959m2.m4045a();
            }
            m152C(c1935e2, c1962n1);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m169y(C1941g1 c1941g1, long j4, boolean z4) {
        C1962n1 c1962n1;
        try {
            C1938f1 c1938f1 = (C1938f1) c1941g1.m4057g();
            C1977s1 c1977s1 = (C1977s1) c1941g1.m3985n().m4057g();
            c1977s1.m4047c();
            C1983u1.m4048n((C1983u1) c1977s1.f6719j, z4);
            c1938f1.m4047c();
            C1941g1.m3981q((C1941g1) c1938f1.f6719j, (C1983u1) c1977s1.m4045a());
            C1941g1 c1941g2 = (C1941g1) c1938f1.m4045a();
            if (j4 == 0) {
                c1962n1 = (C1962n1) this.f200j;
            } else {
                C1959m1 c1959m1 = (C1959m1) ((C1962n1) this.f200j).m4057g();
                c1959m1.m4047c();
                C1962n1.m4008r((C1962n1) c1959m1.f6719j, j4);
                c1962n1 = (C1962n1) c1959m1.m4045a();
            }
            m153D(c1941g2, c1962n1);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m170z(C1950j1 c1950j1) {
        try {
            C1986v1 c1986v1M4081t = C1989w1.m4081t();
            c1986v1M4081t.m4061d((C1962n1) this.f200j);
            c1986v1M4081t.m4047c();
            C1989w1.m4077p((C1989w1) c1986v1M4081t.f6719j, c1950j1);
            ((C0641j) this.f201k).m1241b((C1989w1) c1986v1M4081t.m4045a());
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    public /* synthetic */ C0072s(int i4, boolean z4) {
        this.f199i = i4;
    }

    public /* synthetic */ C0072s(Object obj, int i4, Object obj2) {
        this.f199i = i4;
        this.f200j = obj;
        this.f201k = obj2;
    }

    public C0072s(Context context, C1962n1 c1962n1) {
        this.f199i = 14;
        C0641j c0641j = new C0641j();
        try {
            C1393q.m2458b(context);
            C0039g c0039gM2459c = C1393q.m2457a().m2459c(C1313a.f4765e);
            C1265b c1265b = new C1265b("proto");
            C2148g c2148g = new C2148g(19);
            Set set = (Set) c0039gM2459c.f98j;
            if (set.contains(c1265b)) {
                c0641j.f2672j = new C0039g((C1385i) c0039gM2459c.f99k, c1265b, c2148g, (C1393q) c0039gM2459c.f100l);
                this.f201k = c0641j;
                this.f200j = c1962n1;
                return;
            }
            throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c1265b, set));
        } catch (Throwable unused) {
            c0641j.f2671i = true;
        }
    }

    public C0072s(String str) {
        this.f199i = 13;
        JSONObject jSONObject = new JSONObject(str);
        this.f200j = jSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("products");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new C1154r(jSONObjectOptJSONObject));
                }
            }
        }
        this.f201k = arrayList;
    }

    public C0072s(TapAccessibilityService tapAccessibilityService) {
        this.f199i = 2;
        AbstractC3284h.m5898e(tapAccessibilityService, "service");
        this.f200j = tapAccessibilityService;
        this.f201k = new AtomicBoolean(false);
    }

    public C0072s(C1487b c1487b) {
        this.f199i = 16;
        this.f201k = new C0180F2();
        this.f200j = c1487b;
    }

    public C0072s(C0020c c0020c) {
        this.f199i = 23;
        this.f201k = c0020c;
        this.f200j = new HashMap();
    }

    public C0072s(C0834b c0834b) {
        this.f199i = 5;
        C0072s c0072s = new C0072s(4);
        this.f200j = c0834b;
        this.f201k = c0072s;
    }

    public C0072s(C1268b c1268b, int i4) {
        this.f199i = i4;
        switch (i4) {
            case 25:
                C0020c c0020c = new C0020c(26, this);
                C1530i c1530i = new C1530i(c1268b, "flutter/platform", C1533l.f5325a);
                this.f200j = c1530i;
                c1530i.m2772c(c0020c);
                break;
            case 28:
                C1496k c1496k = new C1496k(9, this);
                C1530i c1530i2 = new C1530i(c1268b, "flutter/textinput", C1533l.f5325a);
                this.f200j = c1530i2;
                c1530i2.m2772c(c1496k);
                break;
            default:
                C0020c c0020c2 = new C0020c(23, this);
                C1530i c1530i3 = new C1530i(c1268b, "flutter/localization", C1533l.f5325a);
                this.f200j = c1530i3;
                c1530i3.m2772c(c0020c2);
                break;
        }
    }

    public C0072s(C1268b c1268b, PackageManager packageManager) {
        this.f199i = 26;
        C1496k c1496k = new C1496k(1, this);
        this.f200j = packageManager;
        new C1530i(c1268b, "flutter/processtext", C1539r.f5329a).m2772c(c1496k);
    }

    public C0072s(Context context) {
        this.f199i = 20;
        this.f201k = null;
        this.f200j = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0072s(InterfaceC0879g interfaceC0879g, InterfaceC3206e interfaceC3206e) {
        this.f199i = 7;
        this.f200j = interfaceC0879g;
        this.f201k = (AbstractC2672i) interfaceC3206e;
    }

    public C0072s(int i4) {
        this.f199i = i4;
        switch (i4) {
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                this.f200j = new ReentrantLock();
                this.f201k = new LinkedHashMap();
                break;
            case 17:
                this.f200j = new LongSparseArray();
                this.f201k = new PriorityQueue();
                break;
            default:
                this.f200j = new C2148g(13);
                this.f201k = new C0030b();
                break;
        }
    }

    public C0072s(Matcher matcher, CharSequence charSequence) {
        this.f199i = 3;
        AbstractC3284h.m5898e(charSequence, "input");
        this.f200j = matcher;
    }
}
