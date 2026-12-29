package p003A2;

import android.accessibilityservice.GestureDescription;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import android.util.Size;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.DecelerateInterpolator;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.C2272d;
import io.flutter.plugin.platform.C2276h;
import io.flutter.plugin.platform.ViewOnSystemUiVisibilityChangeListenerC2271c;
import io.flutter.view.C2288c;
import io.flutter.view.C2294i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p003A2.C0020c;
import p008B2.C0039g;
import p011C0.C0072s;
import p013C2.AbstractC0100a;
import p018D2.C0244W;
import p018D2.C0305j;
import p018D2.RunnableC0334o3;
import p023E2.AbstractC0423p;
import p023E2.C0411d;
import p023E2.C0419l;
import p023E2.C0424q;
import p023E2.EnumC0430w;
import p026F0.C0453h;
import p026F0.C0457l;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p035H.InterfaceC0706a1;
import p043I3.C0873a;
import p043I3.InterfaceC0879g;
import p043I3.InterfaceC0880h;
import p048J3.C0957t;
import p054L.C1008e;
import p068O1.C1143g;
import p069O2.AbstractActivityC1166c;
import p069O2.InterfaceC1168e;
import p074P2.C1240i;
import p074P2.C1241j;
import p078Q2.C1268b;
import p078Q2.C1275i;
import p086S2.C1352d;
import p093U1.C1414d;
import p095V1.InterfaceC1421b;
import p104Y0.AbstractC1479a;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p106Y2.C1493h;
import p106Y2.C1494i;
import p106Y2.C1496k;
import p106Y2.C1497l;
import p106Y2.EnumC1490e;
import p106Y2.InterfaceC1495j;
import p110Z2.C1522a;
import p110Z2.C1530i;
import p110Z2.C1533l;
import p110Z2.C1539r;
import p110Z2.InterfaceC1524c;
import p110Z2.InterfaceC1526e;
import p110Z2.InterfaceC1527f;
import p110Z2.InterfaceC1528g;
import p110Z2.InterfaceC1535n;
import p117b.InterfaceC1806t;
import p146h2.C2148g;
import p152i3.C2246m;
import p159k1.C2412i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p173n1.C2564i;
import p175n3.EnumC2577a;
import p176o.AbstractC2588G;
import p176o.C2582A;
import p176o.C2585D;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3292p;
import p224y1.C3422L;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: A2.c */
/* JADX INFO: loaded from: classes.dex */
public class C0020c implements InterfaceC0879g, InterfaceC1528g, InterfaceC1421b, InterfaceC1524c, InterfaceC1535n {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f42i;

    /* JADX INFO: renamed from: j */
    public Object f43j;

    public /* synthetic */ C0020c(int i4, Object obj) {
        this.f42i = i4;
        this.f43j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00cb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    private final void m12n(C1522a c1522a, C1497l c1497l) {
        int i4;
        EnumC1490e enumC1490eM2676a;
        ClipDescription primaryClipDescription;
        C0072s c0072s = (C0072s) this.f43j;
        if (((C1496k) c0072s.f201k) == null) {
            return;
        }
        String str = (String) c1522a.f5312j;
        Object obj = c1522a.f5313k;
        try {
            boolean zHasMimeType = false;
            switch (str) {
                case "SystemSound.play":
                    try {
                        int iM2653c = AbstractC1489d.m2653c((String) obj);
                        C2272d c2272d = (C2272d) ((C1496k) c0072s.f201k).f5212j;
                        if (iM2653c == 1) {
                            c2272d.f7803a.getWindow().getDecorView().playSoundEffect(0);
                        }
                        c1497l.m2709d(null);
                        return;
                    } catch (NoSuchFieldException e2) {
                        c1497l.m2707a("error", e2.getMessage(), null);
                        return;
                    }
                case "HapticFeedback.vibrate":
                    try {
                        ((C1496k) c0072s.f201k).m2692F(AbstractC1489d.m2652b((String) obj));
                        c1497l.m2709d(null);
                        return;
                    } catch (NoSuchFieldException e4) {
                        c1497l.m2707a("error", e4.getMessage(), null);
                        return;
                    }
                case "SystemChrome.setPreferredOrientations":
                    try {
                        ((C2272d) ((C1496k) c0072s.f201k).f5212j).f7803a.setRequestedOrientation(C0072s.m144e(c0072s, (JSONArray) obj));
                        c1497l.m2709d(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e5) {
                        c1497l.m2707a("error", e5.getMessage(), null);
                        return;
                    }
                case "SystemChrome.setApplicationSwitcherDescription":
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        int i5 = jSONObject.getInt("primaryColor");
                        if (i5 != 0) {
                            i5 |= -16777216;
                        }
                        String string = jSONObject.getString("label");
                        Activity activity = ((C2272d) ((C1496k) c0072s.f201k).f5212j).f7803a;
                        if (Build.VERSION.SDK_INT < 28) {
                            activity.setTaskDescription(new ActivityManager.TaskDescription(string, (Bitmap) null, i5));
                        } else {
                            activity.setTaskDescription(AbstractC1479a.m2614c(i5, string));
                        }
                        c1497l.m2709d(null);
                        return;
                    } catch (JSONException e6) {
                        c1497l.m2707a("error", e6.getMessage(), null);
                        return;
                    }
                case "SystemChrome.setEnabledSystemUIOverlays":
                    try {
                        ((C1496k) c0072s.f201k).m2689C(C0072s.m145g(c0072s, (JSONArray) obj));
                        c1497l.m2709d(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e7) {
                        c1497l.m2707a("error", e7.getMessage(), null);
                        return;
                    }
                case "SystemChrome.setEnabledSystemUIMode":
                    try {
                        int iM146h = C0072s.m146h(c0072s, (String) obj);
                        C2272d c2272d2 = (C2272d) ((C1496k) c0072s.f201k).f5212j;
                        if (iM146h == 1) {
                            i4 = 1798;
                        } else if (iM146h == 2) {
                            i4 = 3846;
                        } else {
                            if (iM146h != 3) {
                                if (iM146h == 4 && Build.VERSION.SDK_INT >= 29) {
                                    i4 = 1792;
                                }
                                c1497l.m2709d(null);
                                return;
                            }
                            i4 = 5894;
                        }
                        c2272d2.f7807e = i4;
                        c2272d2.m4430b();
                        c1497l.m2709d(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e8) {
                        c1497l.m2707a("error", e8.getMessage(), null);
                        return;
                    }
                case "SystemChrome.setSystemUIChangeListener":
                    C2272d c2272d3 = (C2272d) ((C1496k) c0072s.f201k).f5212j;
                    View decorView = c2272d3.f7803a.getWindow().getDecorView();
                    decorView.setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC2271c(c2272d3, decorView));
                    c1497l.m2709d(null);
                    return;
                case "SystemChrome.restoreSystemUIOverlays":
                    ((C2272d) ((C1496k) c0072s.f201k).f5212j).m4430b();
                    c1497l.m2709d(null);
                    return;
                case "SystemChrome.setSystemUIOverlayStyle":
                    try {
                        ((C2272d) ((C1496k) c0072s.f201k).f5212j).m4429a(C0072s.m147i(c0072s, (JSONObject) obj));
                        c1497l.m2709d(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e9) {
                        c1497l.m2707a("error", e9.getMessage(), null);
                        return;
                    }
                case "SystemNavigator.setFrameworkHandlesBack":
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    InterfaceC1168e interfaceC1168e = ((C2272d) ((C1496k) c0072s.f201k).f5212j).f7805c;
                    if (interfaceC1168e != null) {
                        ((AbstractActivityC1166c) interfaceC1168e).m2100g(zBooleanValue);
                    }
                    c1497l.m2709d(null);
                    return;
                case "SystemNavigator.pop":
                    Activity activity2 = ((C2272d) ((C1496k) c0072s.f201k).f5212j).f7803a;
                    if (activity2 instanceof InterfaceC1806t) {
                        ((InterfaceC1806t) activity2).mo3677a().m3687b();
                    } else {
                        activity2.finish();
                    }
                    c1497l.m2709d(null);
                    return;
                case "Clipboard.getData":
                    String str2 = (String) obj;
                    if (str2 != null) {
                        try {
                            enumC1490eM2676a = EnumC1490e.m2676a(str2);
                        } catch (NoSuchFieldException unused) {
                            c1497l.m2707a("error", "No such clipboard content format: ".concat(str2), null);
                            enumC1490eM2676a = null;
                        }
                        break;
                    } else {
                        enumC1490eM2676a = null;
                    }
                    CharSequence charSequenceM2699o = ((C1496k) c0072s.f201k).m2699o(enumC1490eM2676a);
                    if (charSequenceM2699o == null) {
                        c1497l.m2709d(null);
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("text", charSequenceM2699o);
                    c1497l.m2709d(jSONObject2);
                    return;
                case "Clipboard.setData":
                    ((ClipboardManager) ((C2272d) ((C1496k) c0072s.f201k).f5212j).f7803a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", ((JSONObject) obj).getString("text")));
                    c1497l.m2709d(null);
                    return;
                case "Clipboard.hasStrings":
                    ClipboardManager clipboardManager = (ClipboardManager) ((C2272d) ((C1496k) c0072s.f201k).f5212j).f7803a.getSystemService("clipboard");
                    if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null) {
                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("value", zHasMimeType);
                    c1497l.m2709d(jSONObject3);
                    return;
                case "Share.invoke":
                    C2272d c2272d4 = (C2272d) ((C1496k) c0072s.f201k).f5212j;
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", (String) obj);
                    c2272d4.f7803a.startActivity(Intent.createChooser(intent, null));
                    c1497l.m2709d(null);
                    return;
                default:
                    c1497l.m2708b();
                    return;
            }
        } catch (JSONException e10) {
            c1497l.m2707a("error", "JSON error: " + e10.getMessage(), null);
        }
        c1497l.m2707a("error", "JSON error: " + e10.getMessage(), null);
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: a */
    public void mo13a(String str, InterfaceC1526e interfaceC1526e, C2148g c2148g) {
        ((C1275i) this.f43j).mo13a(str, interfaceC1526e, c2148g);
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: b */
    public void mo14b(String str, InterfaceC1526e interfaceC1526e) {
        ((C1275i) this.f43j).mo13a(str, interfaceC1526e, null);
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: c */
    public void mo15c(String str, ByteBuffer byteBuffer) {
        ((C1275i) this.f43j).mo19g(str, byteBuffer, null);
    }

    @Override // p110Z2.InterfaceC1524c
    /* JADX INFO: renamed from: d */
    public void mo16d(Object obj, C3422L c3422l) throws Throwable {
        C0039g c0039g = (C0039g) this.f43j;
        if (((C2288c) c0039g.f100l) == null) {
            c3422l.mo157d(null);
            return;
        }
        HashMap map = (HashMap) obj;
        String str = (String) map.get("type");
        HashMap map2 = (HashMap) map.get("data");
        str.getClass();
        switch (str) {
            case "tooltip":
                String str2 = (String) map2.get("message");
                if (str2 != null) {
                    C2294i c2294i = (C2294i) ((C2288c) c0039g.f100l).f7852a;
                    if (Build.VERSION.SDK_INT < 28) {
                        AccessibilityEvent accessibilityEventM4468d = c2294i.m4468d(0, 32);
                        accessibilityEventM4468d.getText().add(str2);
                        c2294i.m4472h(accessibilityEventM4468d);
                    }
                    break;
                }
                break;
            case "announce":
                String str3 = (String) map2.get("message");
                if (str3 != null) {
                    C2288c c2288c = (C2288c) c0039g.f100l;
                    if (Build.VERSION.SDK_INT >= 36) {
                        c2288c.getClass();
                        Log.w("AccessibilityBridge", "Using AnnounceSemanticsEvent for accessibility is deprecated on Android. Migrate to using semantic properties for a more robust and accessible user experience.\nFlutter: If you are unsure why you are seeing this bug, it might be because you are using a widget that calls this method. See https://github.com/flutter/flutter/issues/165510 for more details.\nAndroid documentation: https://developer.android.com/reference/android/view/View#announceForAccessibility(java.lang.CharSequence)");
                    }
                    ((C2294i) c2288c.f7852a).f7943a.announceForAccessibility(str3);
                    break;
                }
                break;
            case "tap":
                Integer num = (Integer) map.get("nodeId");
                if (num != null) {
                    C2288c c2288c2 = (C2288c) c0039g.f100l;
                    ((C2294i) c2288c2.f7852a).m4471g(num.intValue(), 1);
                    break;
                }
                break;
            case "focus":
                Integer num2 = (Integer) map.get("nodeId");
                if (num2 != null) {
                    C2288c c2288c3 = (C2288c) c0039g.f100l;
                    ((C2294i) c2288c3.f7852a).m4471g(num2.intValue(), 8);
                    break;
                }
                break;
            case "longPress":
                Integer num3 = (Integer) map.get("nodeId");
                if (num3 != null) {
                    C2288c c2288c4 = (C2288c) c0039g.f100l;
                    ((C2294i) c2288c4.f7852a).m4471g(num3.intValue(), 2);
                    break;
                }
                break;
        }
        c3422l.mo157d(null);
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: e */
    public C2148g mo17e(C1533l c1533l) {
        return ((C1275i) this.f43j).mo17e(c1533l);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:91:0x029b  */
    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    @Override // p110Z2.InterfaceC1535n
    /* JADX INFO: renamed from: f */
    public void mo18f(C1522a c1522a, C1497l c1497l) {
        switch (this.f42i) {
            case 23:
                C0072s c0072s = (C0072s) this.f43j;
                if (((C1496k) c0072s.f201k) == null) {
                    return;
                }
                String str = (String) c1522a.f5312j;
                str.getClass();
                if (!str.equals("Localization.getStringResource")) {
                    c1497l.m2708b();
                    return;
                }
                JSONObject jSONObject = (JSONObject) c1522a.f5313k;
                try {
                    c1497l.m2709d(((C1496k) c0072s.f201k).m2701u(jSONObject.getString("key"), jSONObject.has("locale") ? jSONObject.getString("locale") : null));
                    return;
                } catch (JSONException e2) {
                    c1497l.m2707a("error", e2.getMessage(), null);
                    return;
                }
            case 24:
                C0020c c0020c = (C0020c) this.f43j;
                if (((C1496k) c0020c.f43j) == null) {
                    return;
                }
                String str2 = (String) c1522a.f5312j;
                try {
                    if (str2.hashCode() == -1307105544 && str2.equals("activateSystemCursor")) {
                        try {
                            ((C1496k) c0020c.f43j).m2695h((String) ((HashMap) c1522a.f5313k).get("kind"));
                            c1497l.m2709d(Boolean.TRUE);
                        } catch (Exception e4) {
                            c1497l.m2707a("error", "Error when setting cursors: " + e4.getMessage(), null);
                        }
                    }
                    return;
                } catch (Exception e5) {
                    c1497l.m2707a("error", "Unhandled error: " + e5.getMessage(), null);
                    return;
                }
            case 25:
            default:
                C0020c c0020c2 = (C0020c) this.f43j;
                if (((C1496k) c0020c2.f43j) == null) {
                    return;
                }
                String str3 = (String) c1522a.f5312j;
                Object obj = c1522a.f5313k;
                str3.getClass();
                switch (str3) {
                    case "create":
                        Map map = (Map) obj;
                        if (map.containsKey("params")) {
                            ByteBuffer.wrap((byte[]) map.get("params"));
                        }
                        try {
                            ((Integer) map.get("id")).getClass();
                            String str4 = (String) map.get("viewType");
                            ((Integer) map.get("direction")).getClass();
                            if (((C2276h) ((C1496k) c0020c2.f43j).f5212j).f7808i.f4551a.get(str4) != null) {
                                throw new ClassCastException();
                            }
                            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str4);
                        } catch (IllegalStateException e6) {
                            c1497l.m2707a("error", Log.getStackTraceString(e6), null);
                            return;
                        }
                    case "clearFocus":
                        int iIntValue = ((Integer) obj).intValue();
                        try {
                            if (((C2276h) ((C1496k) c0020c2.f43j).f5212j).f7814o.get(iIntValue) != null) {
                                throw new ClassCastException();
                            }
                            Log.e("PlatformViewsController2", "Clearing focus on an unknown view with id: " + iIntValue);
                            c1497l.m2709d(null);
                            return;
                        } catch (IllegalStateException e7) {
                            c1497l.m2707a("error", Log.getStackTraceString(e7), null);
                            return;
                        }
                    case "touch":
                        List list = (List) obj;
                        int iIntValue2 = ((Integer) list.get(0)).intValue();
                        ((Integer) list.get(3)).getClass();
                        ((Integer) list.get(4)).getClass();
                        list.get(5);
                        list.get(6);
                        ((Integer) list.get(7)).getClass();
                        ((Integer) list.get(8)).getClass();
                        ((Double) list.get(9)).getClass();
                        ((Double) list.get(10)).getClass();
                        ((Integer) list.get(11)).getClass();
                        ((Integer) list.get(12)).getClass();
                        ((Integer) list.get(13)).getClass();
                        ((Integer) list.get(14)).getClass();
                        ((Number) list.get(15)).longValue();
                        try {
                            C1496k c1496k = (C1496k) c0020c2.f43j;
                            c1496k.getClass();
                            C2276h c2276h = (C2276h) c1496k.f5212j;
                            float f = c2276h.f7809j.getResources().getDisplayMetrics().density;
                            if (c2276h.f7814o.get(iIntValue2) != null) {
                                throw new ClassCastException();
                            }
                            Log.e("PlatformViewsController2", "Sending touch to an unknown view with id: " + iIntValue2);
                            c1497l.m2709d(null);
                            return;
                        } catch (IllegalStateException e8) {
                            c1497l.m2707a("error", Log.getStackTraceString(e8), null);
                            return;
                        }
                    case "setDirection":
                        Map map2 = (Map) obj;
                        int iIntValue3 = ((Integer) map2.get("id")).intValue();
                        ((Integer) map2.get("direction")).getClass();
                        try {
                            if (((C2276h) ((C1496k) c0020c2.f43j).f5212j).f7814o.get(iIntValue3) != null) {
                                throw new ClassCastException();
                            }
                            Log.e("PlatformViewsController2", "Setting direction to an unknown view with id: " + iIntValue3);
                            c1497l.m2709d(null);
                            return;
                        } catch (IllegalStateException e9) {
                            c1497l.m2707a("error", Log.getStackTraceString(e9), null);
                            return;
                        }
                    case "isSurfaceControlEnabled":
                        FlutterJNI flutterJNI = ((C2276h) ((C1496k) c0020c2.f43j).f5212j).f7811l;
                        c1497l.m2709d(Boolean.valueOf(flutterJNI != null ? flutterJNI.IsSurfaceControlEnabled() : false));
                        return;
                    case "dispose":
                        try {
                            ((C1496k) c0020c2.f43j).mo2684r(((Integer) ((Map) obj).get("id")).intValue());
                            c1497l.m2709d(null);
                            return;
                        } catch (IllegalStateException e10) {
                            c1497l.m2707a("error", Log.getStackTraceString(e10), null);
                            return;
                        }
                    default:
                        c1497l.m2708b();
                        return;
                }
            case 26:
                m12n(c1522a, c1497l);
                return;
            case 27:
                C1496k c1496k2 = (C1496k) this.f43j;
                if (((InterfaceC1495j) c1496k2.f5212j) == null) {
                    return;
                }
                String str5 = (String) c1522a.f5312j;
                Object obj2 = c1522a.f5313k;
                str5.getClass();
                switch (str5) {
                    case "create":
                        Map map3 = (Map) obj2;
                        boolean z4 = map3.containsKey("hybrid") && ((Boolean) map3.get("hybrid")).booleanValue();
                        ByteBuffer byteBufferWrap = map3.containsKey("params") ? ByteBuffer.wrap((byte[]) map3.get("params")) : null;
                        try {
                            if (z4) {
                                ((InterfaceC1495j) c1496k2.f5212j).mo2683p(new C1143g(((Integer) map3.get("id")).intValue(), (String) map3.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map3.get("direction")).intValue(), 3, byteBufferWrap));
                                throw null;
                            }
                            ((InterfaceC1495j) c1496k2.f5212j).mo2685s(new C1143g(((Integer) map3.get("id")).intValue(), (String) map3.get("viewType"), map3.containsKey("top") ? ((Double) map3.get("top")).doubleValue() : 0.0d, map3.containsKey("left") ? ((Double) map3.get("left")).doubleValue() : 0.0d, ((Double) map3.get("width")).doubleValue(), ((Double) map3.get("height")).doubleValue(), ((Integer) map3.get("direction")).intValue(), map3.containsKey("hybridFallback") && ((Boolean) map3.get("hybridFallback")).booleanValue() ? 2 : 1, byteBufferWrap));
                            throw null;
                        } catch (IllegalStateException e11) {
                            c1497l.m2707a("error", Log.getStackTraceString(e11), null);
                            return;
                        }
                    case "offset":
                        Map map4 = (Map) obj2;
                        try {
                            ((InterfaceC1495j) c1496k2.f5212j).mo2678d(((Integer) map4.get("id")).intValue(), ((Double) map4.get("top")).doubleValue(), ((Double) map4.get("left")).doubleValue());
                            c1497l.m2709d(null);
                            return;
                        } catch (IllegalStateException e12) {
                            c1497l.m2707a("error", Log.getStackTraceString(e12), null);
                            return;
                        }
                    case "resize":
                        Map map5 = (Map) obj2;
                        try {
                            ((InterfaceC1495j) c1496k2.f5212j).mo2680g(new C1494i(((Integer) map5.get("id")).intValue(), ((Double) map5.get("width")).doubleValue(), ((Double) map5.get("height")).doubleValue()), new C1240i(c1497l));
                            return;
                        } catch (IllegalStateException e13) {
                            c1497l.m2707a("error", Log.getStackTraceString(e13), null);
                            return;
                        }
                    case "clearFocus":
                        try {
                            ((InterfaceC1495j) c1496k2.f5212j).mo2682m(((Integer) obj2).intValue());
                            c1497l.m2709d(null);
                            return;
                        } catch (IllegalStateException e14) {
                            c1497l.m2707a("error", Log.getStackTraceString(e14), null);
                            return;
                        }
                    case "synchronizeToNativeViewHierarchy":
                        try {
                            ((InterfaceC1495j) c1496k2.f5212j).mo2677b(((Boolean) obj2).booleanValue());
                            c1497l.m2709d(null);
                            return;
                        } catch (IllegalStateException e15) {
                            c1497l.m2707a("error", Log.getStackTraceString(e15), null);
                            return;
                        }
                    case "touch":
                        List list2 = (List) obj2;
                        try {
                            ((InterfaceC1495j) c1496k2.f5212j).mo2681k(new C1493h(((Integer) list2.get(0)).intValue(), (Number) list2.get(1), (Number) list2.get(2), ((Integer) list2.get(3)).intValue(), ((Integer) list2.get(4)).intValue(), list2.get(5), list2.get(6), ((Integer) list2.get(7)).intValue(), ((Integer) list2.get(8)).intValue(), (float) ((Double) list2.get(9)).doubleValue(), (float) ((Double) list2.get(10)).doubleValue(), ((Integer) list2.get(11)).intValue(), ((Integer) list2.get(12)).intValue(), ((Integer) list2.get(13)).intValue(), ((Integer) list2.get(14)).intValue(), ((Number) list2.get(15)).longValue()));
                            c1497l.m2709d(null);
                            return;
                        } catch (IllegalStateException e16) {
                            c1497l.m2707a("error", Log.getStackTraceString(e16), null);
                            return;
                        }
                    case "setDirection":
                        Map map6 = (Map) obj2;
                        try {
                            ((InterfaceC1495j) c1496k2.f5212j).mo2679e(((Integer) map6.get("id")).intValue(), ((Integer) map6.get("direction")).intValue());
                            c1497l.m2709d(null);
                            return;
                        } catch (IllegalStateException e17) {
                            c1497l.m2707a("error", Log.getStackTraceString(e17), null);
                            return;
                        }
                    case "dispose":
                        try {
                            ((InterfaceC1495j) c1496k2.f5212j).mo2684r(((Integer) ((Map) obj2).get("id")).intValue());
                            c1497l.m2709d(null);
                            return;
                        } catch (IllegalStateException e18) {
                            c1497l.m2707a("error", Log.getStackTraceString(e18), null);
                            return;
                        }
                    default:
                        c1497l.m2708b();
                        return;
                }
        }
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: g */
    public void mo19g(String str, ByteBuffer byteBuffer, InterfaceC1527f interfaceC1527f) {
        ((C1275i) this.f43j).mo19g(str, byteBuffer, interfaceC1527f);
    }

    @Override // p147h3.InterfaceC2156a
    public Object get() {
        return new C1414d((Context) ((C1008e) this.f43j).f3818i, new C1485d(14), new C1485d(13));
    }

    /* JADX INFO: renamed from: h */
    public void m20h(Object obj, Object obj2) {
        C2582A c2582a = (C2582A) this.f43j;
        int iM4979d = c2582a.m4979d(obj);
        boolean z4 = iM4979d < 0;
        Object obj3 = z4 ? null : c2582a.f8859c[iM4979d];
        if (obj3 != null) {
            if (obj3 instanceof C2585D) {
                ((C2585D) obj3).m4985a(obj2);
            } else if (obj3 != obj2) {
                C2585D c2585d = new C2585D();
                c2585d.m4985a(obj3);
                c2585d.m4985a(obj2);
                obj2 = c2585d;
            }
            obj2 = obj3;
        }
        if (!z4) {
            c2582a.f8859c[iM4979d] = obj2;
            return;
        }
        int i4 = ~iM4979d;
        c2582a.f8858b[i4] = obj;
        c2582a.f8859c[i4] = obj2;
    }

    /* JADX INFO: renamed from: i */
    public void m21i(int i4) {
        VibrationEffect vibrationEffectCreatePredefined;
        Vibrator vibrator = (Vibrator) this.f43j;
        if (i4 <= 0 || !vibrator.hasVibrator()) {
            return;
        }
        if (i4 != 1) {
            vibrationEffectCreatePredefined = i4 != 2 ? VibrationEffect.createPredefined(5) : VibrationEffect.createPredefined(0);
        } else {
            vibrationEffectCreatePredefined = VibrationEffect.createPredefined(2);
        }
        AbstractC3284h.m5895b(vibrationEffectCreatePredefined);
        vibrator.vibrate(vibrationEffectCreatePredefined);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [S2.a] */
    /* JADX INFO: renamed from: k */
    public Bitmap mo22k(ByteBuffer byteBuffer, C1352d c1352d) {
        try {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(byteBuffer), new ImageDecoder.OnHeaderDecodedListener() { // from class: S2.a
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    C0020c c0020c = this.f4867a;
                    imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
                    imageDecoder.setAllocator(1);
                    C1241j c1241j = (C1241j) c0020c.f43j;
                    if (c1241j != null) {
                        Size size = imageInfo.getSize();
                        FlutterJNI.nativeImageHeaderCallback(c1241j.f4553a, size.getWidth(), size.getHeight());
                    }
                }
            });
        } catch (IOException e2) {
            Log.e("FlutterImageDecoderImplDefault", "Failed to decode image", e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC0706a1 m23l() {
        C2564i c2564iM4963a = C2564i.m4963a();
        if (c2564iM4963a.m4964b() == 1) {
            return new C0457l(true);
        }
        C0732l0 c0732l0M1369G = C0713d.m1369G(Boolean.FALSE, C0702Z.f2914n);
        C0453h c0453h = new C0453h(c0732l0M1369G, this);
        c2564iM4963a.f8808a.writeLock().lock();
        try {
            if (c2564iM4963a.f8810c == 1 || c2564iM4963a.f8810c == 2) {
                c2564iM4963a.f8811d.post(new RunnableC0334o3(Arrays.asList(c0453h), c2564iM4963a.f8810c, null));
            } else {
                c2564iM4963a.f8809b.add(c0453h);
            }
            return c0732l0M1369G;
        } finally {
            c2564iM4963a.f8808a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: m */
    public void m24m(float f) {
        Rect rectM163s;
        C0419l c0419l = (C0419l) this.f43j;
        c0419l.f2054f.removeCallbacks(c0419l.f2059k);
        C0424q c0424q = c0419l.f2050b;
        float[] fArr = c0424q.f2088b;
        C0072s c0072s = c0424q.f2087a;
        EnumC0430w enumC0430w = (EnumC0430w) c0424q.f2089c.getValue();
        int i4 = enumC0430w == null ? -1 : AbstractC0423p.f2086a[enumC0430w.ordinal()];
        if (i4 != 3) {
            if (i4 == 4) {
                float f4 = c0424q.f2094h;
                float fM6058o = AbstractC3457a.m6058o((f * 2.0f) + f4, -2.0f, 2.0f);
                c0424q.f2094h = fM6058o;
                float f5 = fM6058o - f4;
                if (Math.abs(f5) > 0.01f && (rectM163s = c0072s.m163s()) != null) {
                    float fM6058o2 = AbstractC3457a.m6058o((f5 / 0.5f) * 0.15f, -0.6f, 0.6f);
                    C0072s c0072s2 = ((C0244W) c0072s.f200j).f932f;
                    if (c0072s2 == null) {
                        AbstractC3284h.m5903j("dispatcher");
                        throw null;
                    }
                    float fExactCenterX = rectM163s.exactCenterX();
                    float fExactCenterY = rectM163s.exactCenterY();
                    float f6 = (-((rectM163s.height() / 2.0f) - (rectM163s.height() * 0.1f))) * fM6058o2;
                    Path path = new Path();
                    path.moveTo(fExactCenterX, fExactCenterY);
                    path.lineTo(fExactCenterX, fExactCenterY + f6);
                    GestureDescription gestureDescriptionBuild = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 220L)).build();
                    AbstractC3284h.m5897d(gestureDescriptionBuild, "build(...)");
                    c0072s2.m158l(gestureDescriptionBuild, null);
                }
            } else {
                if (i4 != 5) {
                    return;
                }
                c0424q.f2098l += f;
                while (c0424q.f2098l >= 0.34f) {
                    c0424q.m998f(true);
                    c0424q.f2098l -= 0.34f;
                }
                while (c0424q.f2098l <= -0.34f) {
                    c0424q.m998f(false);
                    c0424q.f2098l += 0.34f;
                }
            }
        } else {
            if (fArr.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            float fLog = (float) Math.log(fArr[0]);
            if (fArr.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            float fLog2 = (float) Math.log(fArr[fArr.length - 1]);
            c0424q.f2093g = (float) Math.exp(AbstractC3457a.m6058o(((fLog2 - fLog) * f * 0.5f) + ((float) Math.log(c0424q.f2093g)), fLog, fLog2));
            c0424q.m995b();
        }
        c0424q.m996d();
    }

    /* JADX INFO: renamed from: o */
    public void m25o(float f, boolean z4) {
        C0411d c0411d = (C0411d) this.f43j;
        C0411d.m963b(c0411d);
        if (z4 && c0411d.f2004m.f2073l && Math.abs(f) > 900.0f) {
            ValueAnimator valueAnimator = c0411d.f1997D;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f * 0.14f);
            valueAnimatorOfFloat.setDuration(360L);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.8f));
            valueAnimatorOfFloat.addUpdateListener(new C0305j(c0411d, 2, new C3292p()));
            valueAnimatorOfFloat.start();
            c0411d.f1997D = valueAnimatorOfFloat;
        }
        ((C0419l) c0411d.f2001j.f43j).m991h();
    }

    /* JADX INFO: renamed from: p */
    public boolean m26p(Object obj, Object obj2) {
        C2582A c2582a = (C2582A) this.f43j;
        Object objM4980e = c2582a.m4980e(obj);
        if (objM4980e == null) {
            return false;
        }
        if (!(objM4980e instanceof C2585D)) {
            if (!objM4980e.equals(obj2)) {
                return false;
            }
            c2582a.m4982g(obj);
            return true;
        }
        C2585D c2585d = (C2585D) objM4980e;
        boolean zM4994j = c2585d.m4994j(obj2);
        if (zM4994j && c2585d.m4991g()) {
            c2582a.m4982g(obj);
        }
        return zM4994j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v4, types: [o3.i, v3.e] */
    @Override // p043I3.InterfaceC0879g
    /* JADX INFO: renamed from: q */
    public Object mo27q(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) throws Throwable {
        C0873a c0873a;
        Throwable th;
        C0957t c0957t;
        if (interfaceC2542c instanceof C0873a) {
            c0873a = (C0873a) interfaceC2542c;
            int i4 = c0873a.f3425o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0873a.f3425o = i4 - Integer.MIN_VALUE;
            } else {
                c0873a = new C0873a(this, interfaceC2542c);
            }
        } else {
            c0873a = new C0873a(this, interfaceC2542c);
        }
        Object obj = c0873a.f3423m;
        int i5 = c0873a.f3425o;
        C2246m c2246m = C2246m.f7694a;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0957t = c0873a.f3422l;
            try {
                AbstractC3457a.m6026U(obj);
                c0957t.mo5125o();
                return c2246m;
            } catch (Throwable th2) {
                th = th2;
                c0957t.mo5125o();
                throw th;
            }
        }
        AbstractC3457a.m6026U(obj);
        InterfaceC2547h interfaceC2547h = c0873a.f9069j;
        AbstractC3284h.m5895b(interfaceC2547h);
        C0957t c0957t2 = new C0957t(interfaceC0880h, interfaceC2547h);
        try {
            c0873a.f3422l = c0957t2;
            c0873a.f3425o = 1;
            Object objMo63f = ((AbstractC2672i) this.f43j).mo63f(c0957t2, c0873a);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo63f != enumC2577a) {
                objMo63f = c2246m;
            }
            if (objMo63f == enumC2577a) {
                return enumC2577a;
            }
            c0957t = c0957t2;
            c0957t.mo5125o();
            return c2246m;
        } catch (Throwable th3) {
            th = th3;
            c0957t = c0957t2;
            c0957t.mo5125o();
            throw th;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m28r(Object obj) {
        boolean zM4991g;
        C2582A c2582a = (C2582A) this.f43j;
        long[] jArr = c2582a.f8857a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        int i7 = (i4 << 3) + i6;
                        Object obj2 = c2582a.f8858b[i7];
                        Object obj3 = c2582a.f8859c[i7];
                        if (obj3 instanceof C2585D) {
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                            C2585D c2585d = (C2585D) obj3;
                            c2585d.m4994j(obj);
                            zM4991g = c2585d.m4991g();
                        } else {
                            zM4991g = obj3 == obj;
                        }
                        if (zM4991g) {
                            c2582a.m4983h(i7);
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    public /* synthetic */ C0020c(int i4, boolean z4) {
        this.f42i = i4;
    }

    public C0020c(TapAccessibilityService tapAccessibilityService) {
        Vibrator defaultVibrator;
        this.f42i = 3;
        AbstractC3284h.m5898e(tapAccessibilityService, "context");
        if (Build.VERSION.SDK_INT >= 31) {
            Object systemService = tapAccessibilityService.getSystemService("vibrator_manager");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
            defaultVibrator = AbstractC0100a.m187b(systemService).getDefaultVibrator();
            AbstractC3284h.m5895b(defaultVibrator);
        } else {
            Object systemService2 = tapAccessibilityService.getSystemService("vibrator");
            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
            defaultVibrator = (Vibrator) systemService2;
        }
        this.f43j = defaultVibrator;
    }

    public C0020c(int i4) {
        C2148g c2148g;
        this.f42i = i4;
        switch (i4) {
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                this.f43j = new SparseArray(10);
                break;
            case 9:
                long[] jArr = AbstractC2588G.f8884a;
                this.f43j = new C2582A();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 28) {
                    c2148g = new C2148g(4);
                } else {
                    c2148g = new C2148g(5);
                }
                this.f43j = c2148g;
                break;
        }
    }

    public C0020c(C1268b c1268b, int i4) {
        this.f42i = i4;
        switch (i4) {
            case 29:
                new C1530i(c1268b, "flutter/platform_views_2", C1539r.f5329a).m2772c(new C0020c(28, this));
                break;
            default:
                new C1530i(c1268b, "flutter/mousecursor", C1539r.f5329a).m2772c(new C0020c(24, this));
                break;
        }
    }

    public C0020c(InterfaceC1528g interfaceC1528g) {
        this.f42i = 22;
        new C1530i(interfaceC1528g, "flutter/keyboard", C1539r.f5329a).m2772c(new C0072s(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0020c(InterfaceC3206e interfaceC3206e) {
        this.f42i = 7;
        this.f43j = (AbstractC2672i) interfaceC3206e;
    }
}
