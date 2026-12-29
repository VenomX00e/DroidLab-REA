package p080R0;

import android.accessibilityservice.AccessibilityService;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Base64;
import android.util.Log;
import android.util.Xml;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.compose.foundation.AbstractC1650a;
import androidx.compose.foundation.layout.AbstractC1656c;
import androidx.compose.foundation.layout.C1654a;
import androidx.compose.foundation.layout.FillElement;
import androidx.core.graphics.drawable.IconCompat;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import io.flutter.plugins.GeneratedPluginRegistrant;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p001A0.AbstractC0008d;
import p002A1.C0017c;
import p005B.AbstractC0025a;
import p009B3.C0043c;
import p009B3.C0044d;
import p011C0.AbstractC0070q;
import p011C0.C0065l;
import p011C0.C0067n;
import p013C2.AbstractC0100a;
import p013C2.C0112g;
import p018D2.C0291g0;
import p018D2.C0321m0;
import p019D3.AbstractC0388i;
import p020E.AbstractC0403l;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p028F2.C0477F;
import p028F2.C0482H0;
import p028F2.C0494T;
import p028F2.C0497W;
import p028F2.C0501a;
import p028F2.C0503b;
import p028F2.C0509e;
import p028F2.C0511f;
import p028F2.C0539t;
import p028F2.C0551z;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0724h0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.InterfaceC0740p0;
import p045J0.C0908d;
import p045J0.C0915k;
import p045J0.C0916l;
import p045J0.C0917m;
import p050K0.AbstractC0967b;
import p050K0.InterfaceC0966a;
import p056L2.EnumC1030c;
import p067O0.AbstractC1121a;
import p074P2.C1234c;
import p079R.C1306x;
import p084S0.AbstractC1319a;
import p084S0.C1321c;
import p084S0.C1322d;
import p084S0.C1323e;
import p084S0.InterfaceC1320b;
import p087T.AbstractC1365m;
import p087T.C1353a;
import p087T.C1354b;
import p087T.C1356d;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p098W0.AbstractC1432e;
import p102X0.C1456e;
import p104Y0.C1480b;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p107Z.AbstractC1504a;
import p107Z.C1508e;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1551J;
import p112a0.C1574r;
import p112a0.C1582z;
import p132e1.AbstractC2037l;
import p132e1.AbstractC2038m;
import p132e1.AbstractC2039n;
import p132e1.ActionModeCallbackC2040o;
import p146h2.C2148g;
import p150i1.C2195e;
import p150i1.C2199g;
import p150i1.C2207k;
import p152i3.C2239f;
import p152i3.C2244k;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2362y;
import p159k1.C2412i;
import p161k3.C2443b;
import p162l.C2505s;
import p163l0.AbstractC2517d;
import p167m.C2528a;
import p175n3.EnumC2577a;
import p176o.C2598g;
import p177o0.InterfaceC2658x;
import p179o3.AbstractC2666c;
import p183p2.AbstractC2686a;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.InterfaceC2773g;
import p192r1.AbstractC2999h;
import p192r1.C2992a;
import p192r1.C2993b;
import p192r1.C2998g;
import p211v3.InterfaceC3204c;
import p212w.AbstractC3220g;
import p212w.AbstractC3225l;
import p212w.AbstractC3230q;
import p212w.C3232s;
import p216w3.AbstractC3284h;
import p216w3.C3295s;
import p223y0.C3382A;
import p226y3.AbstractC3457a;
import p228z0.AbstractC3488x;
import p228z0.C3486v;
import p231z3.AbstractC3500d;
import p231z3.C3501e;

/* JADX INFO: renamed from: R0.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1312d {

    /* JADX INFO: renamed from: a */
    public static volatile C1311c f4759a;

    /* JADX INFO: renamed from: b */
    public static volatile ArrayList f4760b;

    /* JADX INFO: renamed from: c */
    public static SharedPreferences f4761c;

    /* JADX INFO: renamed from: d */
    public static SharedPreferences f4762d;

    public AbstractC1312d() {
        new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: A */
    public static final boolean m2355A(long j4) {
        C0917m[] c0917mArr = C0916l.f3550b;
        return (j4 & 1095216660480L) == 0;
    }

    /* JADX INFO: renamed from: B */
    public static void m2356B(Context context, String str, String str2) {
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(str2, "actionId");
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(872415232);
            launchIntentForPackage.putExtra("trial_expired_trigger", true);
            launchIntentForPackage.putExtra("blocked_feature", str);
            launchIntentForPackage.putExtra("blocked_action", str2);
        } else {
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("droidlab_prefs", 0).edit();
            editorEdit.putBoolean("show_trial_expired_dialog", true);
            editorEdit.putString("blocked_feature", str);
            editorEdit.putString("blocked_action", str2);
            editorEdit.apply();
            MainActivity mainActivity = MainActivity.f6823T;
            if (mainActivity != null) {
                mainActivity.m4130u(str, str2);
            } else {
                context.startActivity(launchIntentForPackage);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public static final long m2357C(float f, long j4) {
        long jFloatToIntBits = j4 | (((long) Float.floatToIntBits(f)) & 4294967295L);
        C0917m[] c0917mArr = C0916l.f3550b;
        return jFloatToIntBits;
    }

    /* JADX INFO: renamed from: D */
    public static InterfaceC1320b m2358D(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            m2369R(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC1121a.f4136a);
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(4);
        String string3 = typedArrayObtainAttributes.getString(5);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int integer = typedArrayObtainAttributes.getInteger(2, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(3, 500);
        String string4 = typedArrayObtainAttributes.getString(6);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlResourceParser.next() != 3) {
                m2369R(xmlResourceParser);
            }
            return new C1323e(new C0321m0(string, string2, string3, m2362H(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlResourceParser.next() != 3) {
            if (xmlResourceParser.getEventType() == 2) {
                if (xmlResourceParser.getName().equals("font")) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC1121a.f4137b);
                    int i4 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                    boolean z4 = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                    int i5 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                    String string5 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                    int i6 = typedArrayObtainAttributes2.getInt(i5, 0);
                    int i7 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                    int resourceId2 = typedArrayObtainAttributes2.getResourceId(i7, 0);
                    String string6 = typedArrayObtainAttributes2.getString(i7);
                    typedArrayObtainAttributes2.recycle();
                    while (xmlResourceParser.next() != 3) {
                        m2369R(xmlResourceParser);
                    }
                    arrayList.add(new C1322d(i4, i6, resourceId2, string6, string5, z4));
                } else {
                    m2369R(xmlResourceParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1321c((C1322d[]) arrayList.toArray(new C1322d[0]));
    }

    /* JADX INFO: renamed from: E */
    public static Path m2359E(EnumC1030c enumC1030c, float f, float f4) {
        Path path;
        AbstractC3284h.m5898e(enumC1030c, "shape");
        int i4 = 0;
        switch (enumC1030c.ordinal()) {
            case 0:
                path = new Path();
                path.addOval(new RectF(0.0f, 0.0f, 1.0f, 1.0f), Path.Direction.CW);
                break;
            case 1:
                path = new Path();
                path.addRoundRect(new RectF(0.0f, 0.0f, 1.0f, 1.0f), 0.18f, 0.18f, Path.Direction.CW);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                path = new Path();
                while (true) {
                    double d3 = (i4 / 120) * 6.2831855f;
                    float fCos = (float) Math.cos(d3);
                    float fSin = (float) Math.sin(d3);
                    double d4 = 0.4761905f;
                    float fPow = ((fCos < 0.0f ? -1.0f : 1.0f) * 0.5f * ((float) Math.pow(Math.abs(fCos), d4))) + 0.5f;
                    float fPow2 = ((fSin >= 0.0f ? 1.0f : -1.0f) * 0.5f * ((float) Math.pow(Math.abs(fSin), d4))) + 0.5f;
                    if (i4 == 0) {
                        path.moveTo(fPow, fPow2);
                    } else {
                        path.lineTo(fPow, fPow2);
                    }
                    if (i4 == 120) {
                        path.close();
                    } else {
                        i4++;
                    }
                    break;
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                path = m2385q(AbstractC2350m.m4564B(8, 0.82f, new C2992a(0.32f, 1.0f)));
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                path = m2385q(AbstractC2350m.m4564B(12, 0.9f, new C2992a(0.18f, 1.0f)));
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                path = new Path();
                while (true) {
                    float f5 = (i4 / 180) * 6.2831855f;
                    float fM2674x = AbstractC1489d.m2674x((float) Math.cos(4.0f * f5), 0.225f, 0.775f, 0.5f);
                    double d5 = f5;
                    float fCos2 = (((float) Math.cos(d5)) * fM2674x) + 0.5f;
                    float fSin2 = (fM2674x * ((float) Math.sin(d5))) + 0.5f;
                    if (i4 == 0) {
                        path.moveTo(fCos2, fSin2);
                    } else {
                        path.lineTo(fCos2, fSin2);
                    }
                    if (i4 == 180) {
                        path.close();
                    } else {
                        i4++;
                    }
                    break;
                }
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                C2992a c2992a = new C2992a(0.22f, 0.6f);
                float[] fArr = new float[12];
                int i5 = 0;
                while (i4 < 6) {
                    long jM4951t = C2528a.m4951t(AbstractC2999h.m5697c(1.0f, (AbstractC2999h.f10321b / 6) * 2 * i4), C2598g.m5017a(0.0f, 0.0f));
                    int i6 = i5 + 1;
                    fArr[i5] = C2528a.m4948q(jM4951t);
                    i5 += 2;
                    fArr[i6] = C2528a.m4949r(jM4951t);
                    i4++;
                }
                path = m2385q(AbstractC2517d.m4915h(fArr, c2992a, null));
                break;
            default:
                throw new C0017c();
        }
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(rectF, new RectF(0.0f, 0.0f, f, f4), Matrix.ScaleToFit.FILL);
        path.transform(matrix);
        return path;
    }

    /* JADX INFO: renamed from: F */
    public static void m2360F(Context context) {
        Vibrator defaultVibrator;
        AbstractC3284h.m5898e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("FlutterSharedPreferences", 0);
        String string = sharedPreferences.getString("feature_config_haptic_profile", null);
        if (string == null && (string = sharedPreferences.getString("haptic_profile", null)) == null && (string = sharedPreferences2.getString("flutter.feature_config_haptic_profile", null)) == null && (string = sharedPreferences2.getString("flutter.haptic_profile", null)) == null) {
            string = "Default Pulse";
        }
        if (string.equalsIgnoreCase("Silent")) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                Object systemService = context.getSystemService("vibrator_manager");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                defaultVibrator = AbstractC0100a.m187b(systemService).getDefaultVibrator();
            } else {
                Object systemService2 = context.getSystemService("vibrator");
                AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                defaultVibrator = (Vibrator) systemService2;
            }
            AbstractC3284h.m5895b(defaultVibrator);
            if (defaultVibrator.hasVibrator()) {
                int iHashCode = string.hashCode();
                if (iHashCode != -1584963600) {
                    if (iHashCode != -1084757876) {
                        if (iHashCode == -1032452404 && string.equals("Heavy Buzz")) {
                            defaultVibrator.vibrate(VibrationEffect.createOneShot(120L, -1));
                            return;
                        }
                    } else if (string.equals("Subtle Wave")) {
                        defaultVibrator.vibrate(VibrationEffect.createOneShot(25L, 100));
                        return;
                    }
                } else if (string.equals("Double Crisp Click")) {
                    defaultVibrator.vibrate(VibrationEffect.createWaveform(new long[]{0, 30, 60, 30}, new int[]{0, 200, 0, 200}, -1));
                    return;
                }
                defaultVibrator.vibrate(VibrationEffect.createWaveform(new long[]{0, 50, 80, 50}, new int[]{0, 255, 0, 255}, -1));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m2361G(Context context, C1310b c1310b) {
        IconCompat iconCompat;
        int i4;
        InputStream inputStreamM3308d;
        Bitmap bitmapDecodeStream;
        IconCompat iconCompat2;
        context.getClass();
        int i5 = Build.VERSION.SDK_INT;
        int maxShortcutCountPerActivity = ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getMaxShortcutCountPerActivity();
        if (maxShortcutCountPerActivity == 0) {
            return;
        }
        if (i5 <= 29 && (((i4 = (iconCompat = c1310b.f4755f).f5848a) == 6 || i4 == 4) && (inputStreamM3308d = iconCompat.m3308d(context)) != null && (bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamM3308d)) != null)) {
            if (i4 == 6) {
                iconCompat2 = new IconCompat(5);
                iconCompat2.f5849b = bitmapDecodeStream;
            } else {
                iconCompat2 = new IconCompat(1);
                iconCompat2.f5849b = bitmapDecodeStream;
            }
            c1310b.f4755f = iconCompat2;
        }
        byte b4 = -1;
        if (i5 >= 30) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).pushDynamicShortcut(c1310b.m2354a());
        } else {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            if (shortcutManager.isRateLimitingActive()) {
                return;
            }
            List<ShortcutInfo> dynamicShortcuts = shortcutManager.getDynamicShortcuts();
            if (dynamicShortcuts.size() >= maxShortcutCountPerActivity) {
                int rank = -1;
                String id = null;
                for (ShortcutInfo shortcutInfo : dynamicShortcuts) {
                    if (shortcutInfo.getRank() > rank) {
                        id = shortcutInfo.getId();
                        rank = shortcutInfo.getRank();
                    }
                }
                shortcutManager.removeDynamicShortcuts(Arrays.asList(id));
            }
            shortcutManager.addDynamicShortcuts(Arrays.asList(c1310b.m2354a()));
        }
        if (f4759a == null) {
            try {
                f4759a = (C1311c) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, AbstractC1312d.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
            } catch (Exception unused) {
            }
            if (f4759a == null) {
                f4759a = new C1311c();
            }
        }
        try {
            f4759a.getClass();
            ArrayList arrayList = new ArrayList();
            if (arrayList.size() >= maxShortcutCountPerActivity) {
                int size = arrayList.size();
                int i6 = 0;
                String str = null;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    C1310b c1310b2 = (C1310b) obj;
                    c1310b2.getClass();
                    if (b4 < 0) {
                        str = c1310b2.f4751b;
                        b4 = 0;
                    }
                }
                Arrays.asList(str);
            }
            Arrays.asList(c1310b);
            Iterator it = ((ArrayList) m2389u(context)).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                Collections.singletonList(c1310b);
                throw null;
            }
        } catch (Exception unused2) {
            Iterator it2 = ((ArrayList) m2389u(context)).iterator();
            if (it2.hasNext()) {
                if (it2.next() != null) {
                    throw new ClassCastException();
                }
                Collections.singletonList(c1310b);
                throw null;
            }
        } catch (Throwable th) {
            Iterator it3 = ((ArrayList) m2389u(context)).iterator();
            if (!it3.hasNext()) {
                m2364J(context, c1310b.f4751b);
                throw th;
            }
            if (it3.next() != null) {
                throw new ClassCastException();
            }
            Collections.singletonList(c1310b);
            throw null;
        }
        m2364J(context, c1310b.f4751b);
    }

    /* JADX INFO: renamed from: H */
    public static List m2362H(Resources resources, int i4) {
        if (i4 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i4);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (AbstractC1319a.m2406a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i5 = 0; i5 < typedArrayObtainTypedArray.length(); i5++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i5, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i4);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m2363I(C1234c c1234c) {
        try {
            GeneratedPluginRegistrant.class.getDeclaredMethod("registerWith", C1234c.class).invoke(null, c1234c);
        } catch (Exception e2) {
            Log.e("GeneratedPluginsRegister", "Tried to automatically register plugins with FlutterEngine (" + c1234c + ") but could not find or invoke the GeneratedPluginRegistrant.");
            Log.e("GeneratedPluginsRegister", "Received exception while registering", e2);
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m2364J(Context context, String str) {
        context.getClass();
        str.getClass();
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).reportShortcutUsed(str);
        Iterator it = ((ArrayList) m2389u(context)).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            Collections.singletonList(str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: K */
    public static String m2365K(Context context, String str) {
        int intProperty;
        String str2;
        String string;
        ClipData.Item itemAt;
        CharSequence text;
        String strM5207v;
        String string2;
        String strM1023v0;
        String str3;
        AbstractC3284h.m5898e(context, "context");
        if (str == null || !AbstractC0437g.m1009h0(str, "{", false)) {
            return str;
        }
        if (AbstractC0437g.m1009h0(str, "{battery_pct}", false)) {
            try {
                Object systemService = context.getSystemService("batterymanager");
                BatteryManager batteryManager = systemService instanceof BatteryManager ? (BatteryManager) systemService : null;
                intProperty = batteryManager != null ? batteryManager.getIntProperty(4) : -1;
                if (intProperty < 0) {
                    try {
                        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                        int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("level", -1) : -1;
                        int intExtra2 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1;
                        if (intExtra >= 0 && intExtra2 > 0) {
                            intProperty = (int) ((intExtra * 100) / intExtra2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
                intProperty = -1;
            }
            if (intProperty < 0) {
                intProperty = 50;
            }
            str = AbstractC0444n.m1035c0(str, "{battery_pct}", intProperty + "%");
        }
        if (AbstractC0437g.m1009h0(str, "{charging_state}", false)) {
            try {
                Intent intentRegisterReceiver2 = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                int intExtra3 = intentRegisterReceiver2 != null ? intentRegisterReceiver2.getIntExtra("status", -1) : -1;
                if (intExtra3 == 2 || intExtra3 == 5) {
                    int intExtra4 = intentRegisterReceiver2 != null ? intentRegisterReceiver2.getIntExtra("plugged", -1) : -1;
                    if (intExtra4 == 1) {
                        str2 = "AC";
                    } else if (intExtra4 != 2) {
                        str2 = intExtra4 != 4 ? "Charging" : "Wireless";
                    } else {
                        str2 = "USB";
                    }
                } else {
                    str2 = "Discharging";
                }
            } catch (Throwable unused3) {
            }
            str = AbstractC0444n.m1035c0(str, "{charging_state}", str2);
        }
        if (AbstractC0437g.m1009h0(str, "{clipboard}", false)) {
            try {
                Object obj = C0291g0.f1161p;
                Map map = (Map) AbstractC2349l.m4548T(C2148g.m4363u(context));
                Object obj2 = map != null ? map.get("text") : null;
                string = obj2 instanceof String ? (String) obj2 : null;
                if (string == null) {
                    string = "";
                }
            } catch (Throwable unused4) {
            }
            if (string.length() == 0) {
                try {
                    Object systemService2 = context.getSystemService("clipboard");
                    ClipboardManager clipboardManager = systemService2 instanceof ClipboardManager ? (ClipboardManager) systemService2 : null;
                    ClipData primaryClip = clipboardManager != null ? clipboardManager.getPrimaryClip() : null;
                    if (primaryClip != null && primaryClip.getItemCount() > 0 && ((itemAt = primaryClip.getItemAt(0)) == null || (text = itemAt.getText()) == null || (string = text.toString()) == null)) {
                        string = "";
                    }
                } catch (Throwable unused5) {
                }
            }
            str = AbstractC0444n.m1035c0(str, "{clipboard}", string);
        }
        if (AbstractC0437g.m1009h0(str, "{current_app_name}", false) || AbstractC0437g.m1009h0(str, "{current_app_pkg}", false)) {
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            if (tapAccessibilityService == null || (strM5207v = tapAccessibilityService.m4171y()) == null) {
                TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                strM5207v = tapAccessibilityService2 != null ? tapAccessibilityService2.f6881n : null;
                if (strM5207v == null && (strM5207v = AbstractC2686a.m5207v(context)) == null) {
                    strM5207v = "";
                }
            }
            if (strM5207v.length() > 0) {
                try {
                    PackageManager packageManager = context.getPackageManager();
                    ApplicationInfo applicationInfo = packageManager.getApplicationInfo(strM5207v, 0);
                    AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
                    string2 = packageManager.getApplicationLabel(applicationInfo).toString();
                } catch (Throwable unused6) {
                    string2 = strM5207v;
                }
            } else {
                string2 = "System";
            }
            str = AbstractC0444n.m1035c0(AbstractC0444n.m1035c0(str, "{current_app_pkg}", strM5207v), "{current_app_name}", string2);
        }
        if (AbstractC0437g.m1009h0(str, "{time_24}", false)) {
            String str4 = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            AbstractC3284h.m5895b(str4);
            str = AbstractC0444n.m1035c0(str, "{time_24}", str4);
        }
        if (AbstractC0437g.m1009h0(str, "{time_12}", false)) {
            String str5 = new SimpleDateFormat("h:mm a", Locale.getDefault()).format(new Date());
            AbstractC3284h.m5895b(str5);
            str = AbstractC0444n.m1035c0(str, "{time_12}", str5);
        }
        if (AbstractC0437g.m1009h0(str, "{date}", false)) {
            String str6 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
            AbstractC3284h.m5895b(str6);
            str = AbstractC0444n.m1035c0(str, "{date}", str6);
        }
        String str7 = "Disconnected";
        if (AbstractC0437g.m1009h0(str, "{wifi_ssid}", false)) {
            try {
                Object systemService3 = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService3 instanceof ConnectivityManager ? (ConnectivityManager) systemService3 : null;
                NetworkCapabilities networkCapabilities = connectivityManager != null ? connectivityManager.getNetworkCapabilities(connectivityManager != null ? connectivityManager.getActiveNetwork() : null) : null;
                if (networkCapabilities == null || !networkCapabilities.hasTransport(1)) {
                    strM1023v0 = "Disconnected";
                } else {
                    Object systemService4 = context.getApplicationContext().getSystemService("wifi");
                    WifiManager wifiManager = systemService4 instanceof WifiManager ? (WifiManager) systemService4 : null;
                    WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                    String ssid = connectionInfo != null ? connectionInfo.getSSID() : null;
                    strM1023v0 = (ssid == null || ssid.length() == 0 || ssid.equals("<unknown ssid>")) ? "Wi-Fi Connected" : AbstractC0437g.m1023v0(ssid, "\"");
                }
            } catch (Throwable unused7) {
            }
            str = AbstractC0444n.m1035c0(str, "{wifi_ssid}", strM1023v0);
        }
        if (AbstractC0437g.m1009h0(str, "{bluetooth_device}", false)) {
            try {
                Object systemService5 = context.getSystemService("audio");
                AudioManager audioManager = systemService5 instanceof AudioManager ? (AudioManager) systemService5 : null;
                if ((audioManager != null && audioManager.isBluetoothA2dpOn()) || (audioManager != null && audioManager.isBluetoothScoOn())) {
                    str7 = "Bluetooth Connected";
                }
            } catch (Throwable unused8) {
            }
            str = AbstractC0444n.m1035c0(str, "{bluetooth_device}", str7);
        }
        if (AbstractC0437g.m1009h0(str, "{ringer_mode}", false)) {
            Object systemService6 = context.getSystemService("audio");
            AudioManager audioManager2 = systemService6 instanceof AudioManager ? (AudioManager) systemService6 : null;
            Integer numValueOf = audioManager2 != null ? Integer.valueOf(audioManager2.getRingerMode()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                str3 = "Silent";
            } else {
                str3 = (numValueOf != null && numValueOf.intValue() == 1) ? "Vibrate" : "Normal";
            }
            str = AbstractC0444n.m1035c0(str, "{ringer_mode}", str3);
        }
        if (AbstractC0437g.m1009h0(str, "{device_model}", false)) {
            String str8 = Build.MODEL;
            if (str8 == null) {
                str8 = "Android";
            }
            str = AbstractC0444n.m1035c0(str, "{device_model}", str8);
        }
        if (!AbstractC0437g.m1009h0(str, "{android_version}", false)) {
            return str;
        }
        String str9 = Build.VERSION.RELEASE;
        return AbstractC0444n.m1035c0(str, "{android_version}", str9 != null ? str9 : "");
    }

    /* JADX INFO: renamed from: L */
    public static final AccessibilityNodeInfo m2366L(AccessibilityService accessibilityService) {
        if (accessibilityService != null) {
            try {
                return accessibilityService.getRootInActiveWindow();
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    public static void m2367O(TextView textView, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC2039n.m4295d(textView, i4);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i5 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i4 > Math.abs(i5)) {
            textView.setPadding(textView.getPaddingLeft(), i4 + i5, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m2368P(TextView textView, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i5 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i4 > Math.abs(i5)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i4 - i5);
        }
    }

    /* JADX INFO: renamed from: R */
    public static void m2369R(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i4 = 1;
        while (i4 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i4++;
            } else if (next == 3) {
                i4--;
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public static final C2239f m2370S(Object obj, Object obj2) {
        return new C2239f(obj, obj2);
    }

    /* JADX INFO: renamed from: T */
    public static ActionMode.Callback m2371T(ActionMode.Callback callback, TextView textView) {
        return (Build.VERSION.SDK_INT > 27 || (callback instanceof ActionModeCallbackC2040o) || callback == null) ? callback : new ActionModeCallbackC2040o(callback, textView);
    }

    /* JADX INFO: renamed from: U */
    public static void m2372U(int i4, Object[] objArr) {
        for (int i5 = 0; i5 < i4; i5++) {
            if (objArr[i5] == null) {
                throw new NullPointerException(AbstractC1489d.m2665o(i5, "at index "));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:34:0x011b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0149  */
    /* JADX WARN: Code duplicated, block: B:37:0x014d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0168  */
    /* JADX WARN: Code duplicated, block: B:44:0x0254  */
    /* JADX WARN: Code duplicated, block: B:46:0x0297  */
    /* JADX WARN: Code duplicated, block: B:47:0x029b  */
    /* JADX WARN: Code duplicated, block: B:52:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x0346  */
    /* JADX WARN: Code duplicated, block: B:57:0x0369  */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x0346, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static final void m2373a(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        C1356d c1356d;
        C2769e c2769e;
        boolean zM1460d;
        Object objM1438J;
        boolean z4;
        C1361i c1361i;
        C1654a c1654a;
        int i6;
        Locale locale;
        C0482H0 c0482h0;
        String str;
        C1361i c1361i2;
        boolean z5;
        InterfaceC1364l interfaceC1364l2;
        int i7;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        boolean z6 = c0497w2.f2325b;
        Calendar calendar = c0497w2.f2324a;
        c0741q2.m1447T(2003148161);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1467i(c0497w2) ? 4 : 2);
        } else {
            i5 = i4;
        }
        int i8 = i5 | 48;
        if ((i8 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC1364l2 = interfaceC1364l;
        } else {
            float fLongValue = (((((((Number) AbstractC3457a.m6019N(c0741q2).getValue()).longValue() % 1000) / 1000.0f) + calendar.get(13)) / 60.0f) + calendar.get(12)) / 60.0f;
            float f = ((calendar.get(11) % 12) + fLongValue) / 12.0f;
            float f4 = calendar.get(11) / 24.0f;
            long jM2962b = AbstractC1570n.m2962b(4279374354L);
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, jM2962b, c1485d);
            C1356d c1356d2 = C1353a.f4877i;
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d2);
            int i9 = c0741q2.f2999P;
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
            C2769e c2769e2 = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e2);
            C2769e c2769e3 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e3);
            C2769e c2769e4 = C2771f.f9531f;
            if (c0741q2.f2998O) {
                c1356d = c1356d2;
            } else {
                c1356d = c1356d2;
                if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i9))) {
                }
                c2769e = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e);
                zM1460d = c0741q2.m1460d(fLongValue) | c0741q2.m1460d(f) | c0741q2.m1460d(f4);
                objM1438J = c0741q2.m1438J();
                if (zM1460d || objM1438J == C0733m.f2959a) {
                    objM1438J = new C0509e(fLongValue, f, f4, 0);
                    c0741q2.m1457b0(objM1438J);
                }
                AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
                z4 = c0497w2.f2329f;
                c1361i = C1361i.f4901a;
                c1654a = C1654a.f5786a;
                if (z4) {
                    c0741q2.m1446S(-1298949922);
                    InterfaceC1364l interfaceC1364lM3286g = AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4878j), 0.0f, 48, 0.0f, 13);
                    C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
                    i7 = c0741q2.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g);
                    c0741q2.m1449V();
                    if (c0741q2.f2998O) {
                        c0741q2.m1471m(c2781k);
                    } else {
                        c0741q2.m1463e0();
                    }
                    C0713d.m1376N(c0741q2, c3232sM5831a, c2769e2);
                    C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e3);
                    if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                        AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e4);
                    }
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e);
                    String strM954z = AbstractC0388i.m954z(calendar, z6);
                    long jM2390v = m2390v(110);
                    C0065l c0065l = C0065l.f184r;
                    c1361i2 = c1361i;
                    AbstractC0403l.m958a(strM954z, null, AbstractC1570n.m2962b(4294308328L), jM2390v, null, c0065l, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
                    AbstractC0403l.m958a(AbstractC0388i.m910I(calendar), null, C1574r.m2986b(0.85f, AbstractC1570n.m2962b(4294308328L)), m2390v(110), null, c0065l, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
                    AbstractC3225l.m5826a(AbstractC1650a.m3276b(AbstractC1656c.m3281b(AbstractC1656c.m3289j(140), 8), AbstractC1570n.m2962b(4293212469L), c1485d), c0741q, 6);
                    AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i2, 14));
                    String upperCase = AbstractC0388i.m949u(calendar).toUpperCase(Locale.ROOT);
                    AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
                    AbstractC0403l.m958a(upperCase, null, C1574r.m2986b(0.6f, AbstractC1570n.m2962b(4294308328L)), m2390v(14), null, null, null, m2390v(4), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130930);
                    c0741q2 = c0741q;
                    AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i2, 20));
                    AbstractC3457a.m6034b(c0497w, null, AbstractC1570n.m2962b(4294308328L), c0741q2, (i8 & 14) | 384, 2);
                    c0741q2.m1476r(true);
                    c0741q2.m1476r(false);
                    c0497w2 = c0497w;
                    z5 = true;
                } else {
                    c0741q2.m1446S(-1297966478);
                    InterfaceC1364l interfaceC1364lM3286g2 = AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 44, 40, 0.0f, 12);
                    C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, 0);
                    i6 = c0741q2.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g2);
                    c0741q2.m1449V();
                    if (c0741q2.f2998O) {
                        c0741q2.m1471m(c2781k);
                    } else {
                        c0741q2.m1463e0();
                    }
                    C0713d.m1376N(c0741q2, c3232sM5831a2, c2769e2);
                    C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e3);
                    if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i6))) {
                        AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e4);
                    }
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e);
                    AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, z6), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4294308328L), m2390v(110), null, C0065l.f184r, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
                    AbstractC3225l.m5826a(AbstractC1650a.m3276b(AbstractC1656c.m3281b(AbstractC1656c.m3289j(120), 8), AbstractC1570n.m2962b(4293212469L), c1485d), c0741q, 6);
                    String strM949u = AbstractC0388i.m949u(calendar);
                    locale = Locale.ROOT;
                    String upperCase2 = strM949u.toUpperCase(locale);
                    AbstractC3284h.m5897d(upperCase2, "toUpperCase(...)");
                    c0482h0 = c0497w.f2327d;
                    if (c0482h0 != null) {
                        int i10 = c0482h0.f2253a;
                        String upperCase3 = c0482h0.f2254b.toUpperCase(locale);
                        AbstractC3284h.m5897d(upperCase3, "toUpperCase(...)");
                        str = "   " + i10 + "° " + upperCase3;
                        if (str == null) {
                            str = "";
                        }
                    } else {
                        str = "";
                    }
                    c1361i2 = c1361i;
                    AbstractC0403l.m958a(upperCase2.concat(str), AbstractC1656c.m3286g(c1361i, 0.0f, 12, 0.0f, 13), C1574r.m2986b(0.6f, AbstractC1570n.m2962b(4294308328L)), m2390v(14), null, null, null, m2390v(4), 0L, 0, false, 0, 0, null, c0741q, 12586416, 0, 130928);
                    c0741q2 = c0741q;
                    z5 = true;
                    c0741q2.m1476r(true);
                    c0497w2 = c0497w;
                    AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4883o), 28), AbstractC1570n.m2962b(4294308328L), c0741q2, (i8 & 14) | 384, 0);
                    c0741q2.m1476r(false);
                }
                c0741q2.m1476r(z5);
                interfaceC1364l2 = c1361i2;
            }
            AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e4);
            c2769e = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e);
            zM1460d = c0741q2.m1460d(fLongValue) | c0741q2.m1460d(f) | c0741q2.m1460d(f4);
            objM1438J = c0741q2.m1438J();
            if (zM1460d) {
                objM1438J = new C0509e(fLongValue, f, f4, 0);
                c0741q2.m1457b0(objM1438J);
            } else {
                objM1438J = new C0509e(fLongValue, f, f4, 0);
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
            z4 = c0497w2.f2329f;
            c1361i = C1361i.f4901a;
            c1654a = C1654a.f5786a;
            if (z4) {
                c0741q2.m1446S(-1298949922);
                InterfaceC1364l interfaceC1364lM3286g3 = AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4878j), 0.0f, 48, 0.0f, 13);
                C3232s c3232sM5831a3 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
                i7 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g3);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3232sM5831a3, c2769e2);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n4, c2769e3);
                if (c0741q2.f2998O) {
                    AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e4);
                } else {
                    AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e4);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b4, c2769e);
                String strM954z2 = AbstractC0388i.m954z(calendar, z6);
                long jM2390v2 = m2390v(110);
                C0065l c0065l2 = C0065l.f184r;
                c1361i2 = c1361i;
                AbstractC0403l.m958a(strM954z2, null, AbstractC1570n.m2962b(4294308328L), jM2390v2, null, c0065l2, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
                AbstractC0403l.m958a(AbstractC0388i.m910I(calendar), null, C1574r.m2986b(0.85f, AbstractC1570n.m2962b(4294308328L)), m2390v(110), null, c0065l2, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
                AbstractC3225l.m5826a(AbstractC1650a.m3276b(AbstractC1656c.m3281b(AbstractC1656c.m3289j(140), 8), AbstractC1570n.m2962b(4293212469L), c1485d), c0741q, 6);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i2, 14));
                String upperCase4 = AbstractC0388i.m949u(calendar).toUpperCase(Locale.ROOT);
                AbstractC3284h.m5897d(upperCase4, "toUpperCase(...)");
                AbstractC0403l.m958a(upperCase4, null, C1574r.m2986b(0.6f, AbstractC1570n.m2962b(4294308328L)), m2390v(14), null, null, null, m2390v(4), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130930);
                c0741q2 = c0741q;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i2, 20));
                AbstractC3457a.m6034b(c0497w, null, AbstractC1570n.m2962b(4294308328L), c0741q2, (i8 & 14) | 384, 2);
                c0741q2.m1476r(true);
                c0741q2.m1476r(false);
                c0497w2 = c0497w;
                z5 = true;
            } else {
                c0741q2.m1446S(-1297966478);
                InterfaceC1364l interfaceC1364lM3286g4 = AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 44, 40, 0.0f, 12);
                C3232s c3232sM5831a4 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, 0);
                i6 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n5 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b5 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g4);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3232sM5831a4, c2769e2);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n5, c2769e3);
                if (c0741q2.f2998O) {
                    AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e4);
                } else {
                    AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e4);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b5, c2769e);
                AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, z6), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4294308328L), m2390v(110), null, C0065l.f184r, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
                AbstractC3225l.m5826a(AbstractC1650a.m3276b(AbstractC1656c.m3281b(AbstractC1656c.m3289j(120), 8), AbstractC1570n.m2962b(4293212469L), c1485d), c0741q, 6);
                String strM949u2 = AbstractC0388i.m949u(calendar);
                locale = Locale.ROOT;
                String upperCase5 = strM949u2.toUpperCase(locale);
                AbstractC3284h.m5897d(upperCase5, "toUpperCase(...)");
                c0482h0 = c0497w.f2327d;
                if (c0482h0 != null) {
                    int i11 = c0482h0.f2253a;
                    String upperCase6 = c0482h0.f2254b.toUpperCase(locale);
                    AbstractC3284h.m5897d(upperCase6, "toUpperCase(...)");
                    str = "   " + i11 + "° " + upperCase6;
                    if (str == null) {
                        str = "";
                    }
                } else {
                    str = "";
                }
                c1361i2 = c1361i;
                AbstractC0403l.m958a(upperCase5.concat(str), AbstractC1656c.m3286g(c1361i, 0.0f, 12, 0.0f, 13), C1574r.m2986b(0.6f, AbstractC1570n.m2962b(4294308328L)), m2390v(14), null, null, null, m2390v(4), 0L, 0, false, 0, 0, null, c0741q, 12586416, 0, 130928);
                c0741q2 = c0741q;
                z5 = true;
                c0741q2.m1476r(true);
                c0497w2 = c0497w;
                AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4883o), 28), AbstractC1570n.m2962b(4294308328L), c0741q2, (i8 & 14) | 384, 0);
                c0741q2.m1476r(false);
            }
            c0741q2.m1476r(z5);
            interfaceC1364l2 = c1361i2;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w2, interfaceC1364l2, i4, 2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C0908d m2374b(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f4 = context.getResources().getDisplayMetrics().density;
        InterfaceC0966a interfaceC0966aM1766a = AbstractC0967b.m1766a(f);
        if (interfaceC0966aM1766a == null) {
            interfaceC0966aM1766a = new C0915k(f);
        }
        return new C0908d(f4, f, interfaceC0966aM1766a);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0246  */
    /* JADX INFO: renamed from: c */
    public static final void m2375c(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        C0497W c0497w2;
        String str;
        C0741q c0741q2;
        C0497W c0497w3;
        InterfaceC1364l interfaceC1364l2;
        Calendar calendar = c0497w.f2324a;
        c0741q.m1447T(1910726529);
        int i5 = ((i4 & 6) == 0 ? i4 | (c0741q.m1467i(c0497w) ? 4 : 2) : i4) | 48;
        if ((i5 & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
            c0497w3 = c0497w;
            c0741q2 = c0741q;
            interfaceC1364l2 = interfaceC1364l;
        } else {
            C0724h0 c0724h0M6018M = AbstractC3457a.m6018M(c0741q);
            Object objM1438J = c0741q.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                C3501e c3501eM4914g = AbstractC2517d.m4914g(23);
                ArrayList arrayList = new ArrayList(60);
                for (int i6 = 0; i6 < 60; i6++) {
                    arrayList.add(new C0551z((c3501eM4914g.mo6123c() * 0.88f) + 0.06f, (c3501eM4914g.mo6123c() * 0.62f) + 0.18f, c3501eM4914g.mo6123c() + 0.5f, c3501eM4914g.mo6123c() + 0.4f, (c3501eM4914g.mo6123c() * 1.4f) + 0.5f, c3501eM4914g.mo6123c() * 6.28f));
                }
                c0741q.m1457b0(arrayList);
                objM1438J = arrayList;
            }
            List list = (List) objM1438J;
            Object objM1438J2 = c0741q.m1438J();
            if (objM1438J2 == c0702z) {
                C3501e c3501eM4914g2 = AbstractC2517d.m4914g(5);
                ArrayList arrayList2 = new ArrayList(46);
                for (int i7 = 0; i7 < 46; i7++) {
                    arrayList2.add(new C0511f(c3501eM4914g2.mo6123c(), (c3501eM4914g2.mo6123c() - 0.5f) * 60.0f, (c3501eM4914g2.mo6123c() * 70.0f) + 40.0f));
                }
                c0741q.m1457b0(arrayList2);
                objM1438J2 = arrayList2;
            }
            List list2 = (List) objM1438J2;
            int i8 = calendar.get(12) + 1;
            int i9 = i8 <= 60 ? i8 : 60;
            C1582z c1582zM2642m = C1485d.m2642m(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4278454030L)), new C1574r(AbstractC1570n.m2962b(4278850576L)), new C1574r(AbstractC1570n.m2962b(4278586119L))}), 0.0f, 0.0f, 14);
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3275a = AbstractC1650a.m3275a(fillElement, c1582zM2642m, null, 6);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
            int i10 = c0741q.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q, interfaceC1364lM3275a);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C0713d.m1376N(c0741q, interfaceC2658xM5830e, C2771f.f9530e);
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i10))) {
                AbstractC1489d.m2670t(i10, c0741q, i10, c2769e);
            }
            C0713d.m1376N(c0741q, interfaceC1364lM2429b, C2771f.f9528c);
            boolean zM1467i = c0741q.m1467i(c0497w) | c0741q.m1462e(i9) | c0741q.m1467i(list) | c0741q.m1465g(c0724h0M6018M) | c0741q.m1467i(list2);
            Object objM1438J3 = c0741q.m1438J();
            if (zM1467i || objM1438J3 == c0702z) {
                c0497w2 = c0497w;
                C0539t c0539t = new C0539t(c0497w2, i9, list, list2, c0724h0M6018M);
                c0741q.m1457b0(c0539t);
                objM1438J3 = c0539t;
            } else {
                c0497w2 = c0497w;
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J3, c0741q, 6);
            String strM59u = AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w2.f2325b), ":", AbstractC0388i.m910I(calendar));
            long jM2390v = m2390v(72);
            C0065l c0065l = C0065l.f177k;
            long jM2986b = C1574r.m2986b(0.9f, AbstractC1570n.m2962b(4293587673L));
            C1356d c1356d = C1353a.f4878j;
            C1654a c1654a = C1654a.f5786a;
            AbstractC0403l.m958a(strM59u, AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 0.0f, 34, 0.0f, 13), jM2986b, jM2390v, null, c0065l, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131024);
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
            AbstractC0403l.m958a(strM949u.concat(str), AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4884p), 0.0f, 0.0f, 44, 7), C1574r.m2986b(0.45f, AbstractC1570n.m2962b(4293587673L)), m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131056);
            c0741q2 = c0741q;
            AbstractC3457a.m6034b(c0497w, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), 0L, c0741q2, i5 & 14, 4);
            c0497w3 = c0497w;
            c0741q2.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w3, interfaceC1364l2, i4, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0254  */
    /* JADX INFO: renamed from: d */
    public static final void m2376d(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        String str;
        InterfaceC1364l interfaceC1364l2;
        C0741q c0741q2;
        C0741q c0741q3 = c0741q;
        Calendar calendar = c0497w.f2324a;
        c0741q3.m1447T(-2027045727);
        int i5 = ((i4 & 6) == 0 ? i4 | (c0741q3.m1467i(c0497w) ? 4 : 2) : i4) | 48;
        if ((i5 & 19) == 18 && c0741q3.m1429A()) {
            c0741q3.m1442O();
            interfaceC1364l2 = interfaceC1364l;
            c0741q2 = c0741q3;
        } else {
            C0724h0 c0724h0M6018M = AbstractC3457a.m6018M(c0741q3);
            Object objM1438J = c0741q3.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                objM1438J = AbstractC2517d.m4914g(55);
                c0741q3.m1457b0(objM1438J);
            }
            AbstractC3500d abstractC3500d = (AbstractC3500d) objM1438J;
            Object objM1438J2 = c0741q3.m1438J();
            Object obj = objM1438J2;
            if (objM1438J2 == c0702z) {
                ArrayList arrayList = new ArrayList(9);
                for (int i6 = 0; i6 < 9; i6++) {
                    arrayList.add(new C0477F((abstractC3500d.mo6123c() * 0.88f) + 0.06f, (abstractC3500d.mo6123c() * 9.0f) + 9.0f, (abstractC3500d.mo6123c() * 18.0f) + 20.0f, abstractC3500d.mo6123c() * 5000.0f));
                }
                c0741q3.m1457b0(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            Object objM1438J3 = c0741q3.m1438J();
            Object obj2 = objM1438J3;
            if (objM1438J3 == c0702z) {
                ArrayList arrayList2 = new ArrayList(40);
                for (int i7 = 0; i7 < 40; i7++) {
                    arrayList2.add(new C2244k(Float.valueOf(abstractC3500d.mo6123c()), Float.valueOf(abstractC3500d.mo6123c() * 0.5f), Float.valueOf((abstractC3500d.mo6123c() * 0.4f) + 0.15f)));
                }
                c0741q3.m1457b0(arrayList2);
                obj2 = arrayList2;
            }
            List list2 = (List) obj2;
            C1582z c1582zM2642m = C1485d.m2642m(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4278849314L)), new C1574r(AbstractC1570n.m2962b(4279507763L)), new C1574r(AbstractC1570n.m2962b(4278849314L))}), 0.0f, 0.0f, 14);
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3275a = AbstractC1650a.m3275a(fillElement, c1582zM2642m, null, 6);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
            int i8 = c0741q3.f2999P;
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
            if (c0741q3.f2998O || !AbstractC3284h.m5894a(c0741q3.m1438J(), Integer.valueOf(i8))) {
                AbstractC1489d.m2670t(i8, c0741q3, i8, c2769e3);
            }
            C2769e c2769e4 = C2771f.f9528c;
            C0713d.m1376N(c0741q3, interfaceC1364lM2429b, c2769e4);
            boolean zM1467i = c0741q3.m1467i(list2) | c0741q3.m1467i(list) | c0741q3.m1465g(c0724h0M6018M);
            Object objM1438J4 = c0741q3.m1438J();
            if (zM1467i || objM1438J4 == c0702z) {
                objM1438J4 = new C0501a(list2, list, c0724h0M6018M, 1);
                c0741q3.m1457b0(objM1438J4);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J4, c0741q3, 6);
            C1356d c1356d = C1353a.f4878j;
            C1654a c1654a = C1654a.f5786a;
            InterfaceC1364l interfaceC1364lM3286g = AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 0.0f, 38, 0.0f, 13);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q3, 48);
            int i9 = c0741q3.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q3.m1472n();
            InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q3, interfaceC1364lM3286g);
            c0741q3.m1449V();
            if (c0741q3.f2998O) {
                c0741q3.m1471m(c2781k);
            } else {
                c0741q3.m1463e0();
            }
            C0713d.m1376N(c0741q3, c3232sM5831a, c2769e);
            C0713d.m1376N(c0741q3, interfaceC0740p0M1472n2, c2769e2);
            if (c0741q3.f2998O || !AbstractC3284h.m5894a(c0741q3.m1438J(), Integer.valueOf(i9))) {
                AbstractC1489d.m2670t(i9, c0741q3, i9, c2769e3);
            }
            C0713d.m1376N(c0741q3, interfaceC1364lM2429b2, c2769e4);
            AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w.f2325b), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4294962644L), m2390v(84), null, C0065l.f177k, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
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
            AbstractC0403l.m958a(strM949u.concat(str), null, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4294962644L)), m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
            C0741q c0741q4 = c0741q;
            c0741q4.m1476r(true);
            AbstractC3457a.m6034b(c0497w, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), AbstractC1570n.m2962b(4294962644L), c0741q4, (i5 & 14) | 384, 0);
            c0741q4.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
            c0741q2 = c0741q4;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w, interfaceC1364l2, i4, 11);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m2377e(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        C1361i c1361i;
        boolean z4;
        InterfaceC1364l interfaceC1364l2;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        C1354b c1354b = C1353a.f4890v;
        C1356d c1356d = C1353a.f4878j;
        boolean z5 = c0497w2.f2325b;
        Calendar calendar = c0497w2.f2324a;
        c0741q2.m1447T(-1232563455);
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
            C0724h0 c0724h0M6018M = AbstractC3457a.m6018M(c0741q2);
            long jM2962b = AbstractC1570n.m2962b(4279238684L);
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
            boolean zM1467i = c0741q2.m1467i(c0497w2) | c0741q2.m1465g(c0724h0M6018M);
            Object objM1438J = c0741q2.m1438J();
            if (zM1467i || objM1438J == C0733m.f2959a) {
                objM1438J = new C0494T(c0497w2, c0724h0M6018M, 1);
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
            boolean z6 = c0497w2.f2329f;
            C0067n c0067n = AbstractC0070q.f192c;
            C1361i c1361i2 = C1361i.f4901a;
            C1654a c1654a = C1654a.f5786a;
            if (z6) {
                c0741q2.m1446S(-1046048464);
                InterfaceC1364l interfaceC1364lM3286g = AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 0.0f, 40, 0.0f, 13);
                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, c1354b, c0741q2, 48);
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
                String strM954z = AbstractC0388i.m954z(calendar, z5);
                long jM2390v = m2390v(110);
                C0065l c0065l = C0065l.f183q;
                long j4 = C1574r.f5399c;
                float f = 24.0f;
                c1361i = c1361i2;
                AbstractC0403l.m958a(strM954z, null, j4, jM2390v, null, c0065l, c0067n, 0L, 0L, 0, false, 0, 0, new C3382A(new C1551J(AbstractC1570n.m2962b(4294930894L), f, 2), 16769023), c0741q, 200064, 1572864, 65426);
                AbstractC0403l.m958a(AbstractC0388i.m910I(calendar), null, j4, m2390v(110), null, c0065l, c0067n, 0L, 0L, 0, false, 0, 0, new C3382A(new C1551J(AbstractC1570n.m2962b(4278251775L), f, 2), 16769023), c0741q, 200064, 1572864, 65426);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 12));
                String upperCase = AbstractC0388i.m949u(calendar).toUpperCase(Locale.ROOT);
                AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
                AbstractC0403l.m958a(upperCase, null, AbstractC1570n.m2962b(4286446079L), m2390v(16), null, null, c0067n, m2390v(3), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130866);
                c0741q2 = c0741q;
                c0741q2.m1476r(true);
                AbstractC3457a.m6034b(c0497w, AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4884p), 0.0f, 0.0f, 32, 7), AbstractC1570n.m2962b(4294930894L), c0741q2, (i6 & 14) | 384, 0);
                c0741q2.m1476r(false);
                c0497w2 = c0497w;
                z4 = true;
            } else {
                c1361i = c1361i2;
                int i9 = 2;
                c0741q2.m1446S(-1044742310);
                InterfaceC1364l interfaceC1364lM3286g2 = AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 0.0f, 40, 0.0f, 13);
                C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, c1354b, c0741q2, 48);
                int i10 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g2);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3232sM5831a2, c2769e);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e2);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i10))) {
                    AbstractC1489d.m2670t(i10, c0741q2, i10, c2769e3);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e4);
                AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, z5), ":", AbstractC0388i.m910I(calendar)), null, C1574r.f5399c, m2390v(110), null, C0065l.f183q, c0067n, 0L, 0L, 0, false, 0, 0, new C3382A(new C1551J(AbstractC1570n.m2962b(4294930894L), 24.0f, i9), 16769023), c0741q, 200064, 1572864, 65426);
                String upperCase2 = AbstractC0388i.m949u(calendar).toUpperCase(Locale.ROOT);
                AbstractC3284h.m5897d(upperCase2, "toUpperCase(...)");
                AbstractC0403l.m958a(upperCase2, null, AbstractC1570n.m2962b(4286446079L), m2390v(16), null, null, c0067n, m2390v(3), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130866);
                c0741q2 = c0741q;
                z4 = true;
                c0741q2.m1476r(true);
                c0497w2 = c0497w;
                AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4885q), 24), AbstractC1570n.m2962b(4294930894L), c0741q2, (i6 & 14) | 384, 0);
                c0741q2.m1476r(false);
            }
            c0741q2.m1476r(z4);
            interfaceC1364l2 = c1361i;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w2, interfaceC1364l2, i4, 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0065->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: f */
    public static final Object m2378f(List list, C2207k c2207k, AbstractC2666c abstractC2666c) throws Throwable {
        C2195e c2195e;
        List list2;
        C3295s c3295s;
        Iterator it;
        Throwable th;
        InterfaceC3204c interfaceC3204c;
        if (abstractC2666c instanceof C2195e) {
            c2195e = (C2195e) abstractC2666c;
            int i4 = c2195e.f7577o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2195e.f7577o = i4 - Integer.MIN_VALUE;
            } else {
                c2195e = new C2195e(abstractC2666c);
            }
        } else {
            c2195e = new C2195e(abstractC2666c);
        }
        Object obj = c2195e.f7576n;
        int i5 = c2195e.f7577o;
        Object obj2 = EnumC2577a.f8847i;
        if (i5 != 0) {
            if (i5 == 1) {
                list2 = (List) c2195e.f7574l;
                AbstractC3457a.m6026U(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = c2195e.f7575m;
                c3295s = (C3295s) c2195e.f7574l;
                try {
                    AbstractC3457a.m6026U(obj);
                } catch (Throwable th2) {
                    Object obj3 = c3295s.f11164i;
                    if (obj3 == null) {
                        c3295s.f11164i = th2;
                    } else {
                        AbstractC0388i.m942n((Throwable) obj3, th2);
                    }
                }
            }
            while (it.hasNext()) {
                interfaceC3204c = (InterfaceC3204c) it.next();
                c2195e.f7574l = c3295s;
                c2195e.f7575m = it;
                c2195e.f7577o = 2;
                if (interfaceC3204c.mo64h(c2195e) == obj2) {
                    return obj2;
                }
            }
            th = (Throwable) c3295s.f11164i;
            if (th == null) {
                return C2246m.f7694a;
            }
            throw th;
        }
        AbstractC3457a.m6026U(obj);
        ArrayList arrayList = new ArrayList();
        C2199g c2199g = new C2199g(list, arrayList, null);
        c2195e.f7574l = arrayList;
        c2195e.f7577o = 1;
        if (c2207k.m4396a(c2199g, c2195e) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        c3295s = new C3295s();
        it = list2.iterator();
        while (it.hasNext()) {
            interfaceC3204c = (InterfaceC3204c) it.next();
            c2195e.f7574l = c3295s;
            c2195e.f7575m = it;
            c2195e.f7577o = 2;
            if (interfaceC3204c.mo64h(c2195e) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) c3295s.f11164i;
        if (th == null) {
            return C2246m.f7694a;
        }
        throw th;
    }

    /* JADX INFO: renamed from: g */
    public static final void m2379g(int i4, int i5) {
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m2380h(int i4, int i5) {
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m2381i(int i4, int i5, int i6) {
        if (i4 >= 0 && i5 <= i6) {
            if (i4 > i5) {
                throw new IllegalArgumentException(AbstractC0025a.m45g(i4, i5, "fromIndex: ", " > toIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i4 + ", toIndex: " + i5 + ", size: " + i6);
    }

    /* JADX INFO: renamed from: j */
    public static Handler m2382j(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC1432e.m2539a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e2) {
            e = e2;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e4) {
            e = e4;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e5) {
            e = e5;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* JADX INFO: renamed from: n */
    public static boolean m2383n(Object obj, Object obj2) {
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length == objArr2.length) {
                Iterable c0044d = new C0044d(0, objArr.length - 1, 1);
                if (!(c0044d instanceof Collection) || !((Collection) c0044d).isEmpty()) {
                    Iterator it = c0044d.iterator();
                    while (((C0043c) it).f112k) {
                        int iNextInt = ((C0043c) it).nextInt();
                        if (!m2383n(objArr[iNextInt], objArr2[iNextInt])) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() == list2.size()) {
                Iterable iterableM4587p = AbstractC2350m.m4587p((Collection) obj);
                if (!(iterableM4587p instanceof Collection) || !((Collection) iterableM4587p).isEmpty()) {
                    Iterator it2 = iterableM4587p.iterator();
                    while (((C0043c) it2).f112k) {
                        int iNextInt2 = ((C0043c) it2).nextInt();
                        if (!m2383n(list.get(iNextInt2), list2.get(iNextInt2))) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            return AbstractC3284h.m5894a(obj, obj2);
        }
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        if (map.size() == map2.size()) {
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!map2.containsKey(entry.getKey()) || !m2383n(entry.getValue(), map2.get(entry.getKey()))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m2384o(Context context, String str) {
        AbstractC3284h.m5898e(context, "context");
        if (str != null && !AbstractC0437g.m1019r0(str)) {
            String string = AbstractC0437g.m1008E0(str).toString();
            new C0112g(context);
            try {
                if (AbstractC0444n.m1036d0(string, "[", false)) {
                    return C0112g.m252h(new JSONArray(string), context);
                }
                if (AbstractC0444n.m1036d0(string, "{", false)) {
                    JSONObject jSONObject = new JSONObject(string);
                    if (jSONObject.has("constraints")) {
                        return C0112g.m252h(jSONObject.optJSONArray("constraints"), context);
                    }
                    if (!jSONObject.has("constraint")) {
                        return C0112g.m253i(jSONObject, context);
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("constraint");
                    if (jSONObjectOptJSONObject != null) {
                        return C0112g.m253i(jSONObjectOptJSONObject, context);
                    }
                }
            } catch (Exception e2) {
                AbstractC0025a.m60v("Error evaluating condition payload: ", e2.getMessage(), "ActionExecutor");
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static Path m2385q(C2998g c2998g) {
        Path path = new Path();
        C2443b c2443b = c2998g.f10319d;
        if (c2443b.isEmpty()) {
            return path;
        }
        path.moveTo(((C2993b) c2443b.get(0)).f10302a[0], ((C2993b) c2443b.get(0)).f10302a[1]);
        ListIterator listIterator = c2443b.listIterator(0);
        while (true) {
            C1306x c1306x = (C1306x) listIterator;
            if (!c1306x.hasNext()) {
                path.close();
                return path;
            }
            C2993b c2993b = (C2993b) c1306x.next();
            float[] fArr = c2993b.f10302a;
            path.cubicTo(fArr[2], fArr[3], fArr[4], fArr[5], c2993b.m5690a(), c2993b.m5691b());
        }
    }

    /* JADX INFO: renamed from: r */
    public static final float m2386r(Layout layout, int i4, Paint paint) {
        float lineLeft = layout.getLineLeft(i4);
        C3486v c3486v = AbstractC3488x.f11806a;
        if (layout.getEllipsisCount(i4) <= 0 || layout.getParagraphDirection(i4) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i4) + layout.getLineStart(i4)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i4);
        if ((paragraphAlignment == null ? -1 : AbstractC0008d.f11a[paragraphAlignment.ordinal()]) == 1) {
            return AbstractC1489d.m2673w(layout.getWidth(), fMeasureText, 2.0f, Math.abs(lineLeft));
        }
        return (layout.getWidth() - fMeasureText) + Math.abs(lineLeft);
    }

    /* JADX INFO: renamed from: s */
    public static final float m2387s(Layout layout, int i4, Paint paint) {
        float width;
        float width2;
        C3486v c3486v = AbstractC3488x.f11806a;
        if (layout.getEllipsisCount(i4) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i4) != -1 || layout.getWidth() >= layout.getLineRight(i4)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i4) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i4) + layout.getLineStart(i4)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i4);
        if ((paragraphAlignment != null ? AbstractC0008d.f11a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i4);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i4);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    /* JADX INFO: renamed from: t */
    public static LinkedHashMap m2388t(MainActivity mainActivity) {
        AbstractC3284h.m5898e(mainActivity, "context");
        List<String> listM4531m0 = AbstractC2348k.m4531m0(new String[]{"{battery_pct}", "{charging_state}", "{clipboard}", "{current_app_name}", "{current_app_pkg}", "{time_24}", "{time_12}", "{date}", "{wifi_ssid}", "{bluetooth_device}", "{ringer_mode}", "{device_model}", "{android_version}"});
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : listM4531m0) {
            String strM2365K = m2365K(mainActivity, str);
            if (strM2365K == null) {
                strM2365K = "";
            }
            linkedHashMap.put(str, strM2365K);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: u */
    public static List m2389u(Context context) {
        Bundle bundle;
        String string;
        if (f4760b == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
            intent.setPackage(context.getPackageName());
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 128).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                    try {
                        if (Class.forName(string, false, AbstractC1312d.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context) != null) {
                            throw new ClassCastException();
                        }
                        arrayList.add(null);
                    } catch (Exception unused) {
                        continue;
                    }
                }
            }
            if (f4760b == null) {
                f4760b = arrayList;
            }
        }
        return f4760b;
    }

    /* JADX INFO: renamed from: v */
    public static final long m2390v(int i4) {
        return m2357C(i4, 4294967296L);
    }

    /* JADX INFO: renamed from: w */
    public static C1480b m2391w(C2505s c2505s) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            return new C1480b(AbstractC2039n.m4294c(c2505s));
        }
        TextPaint textPaint = new TextPaint(c2505s.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iM4283a = AbstractC2037l.m4283a(c2505s);
        int iM4286d = AbstractC2037l.m4286d(c2505s);
        if (c2505s.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i4 < 28 || (c2505s.getInputType() & 15) != 3) {
            boolean z4 = c2505s.getLayoutDirection() == 1;
            switch (c2505s.getTextDirection()) {
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z4) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(AbstractC2039n.m4293b(AbstractC2038m.m4291a(c2505s.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new C1480b(textPaint, textDirectionHeuristic, iM4283a, iM4286d);
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m2392y(C1508e c1508e) {
        long j4 = c1508e.f5264e;
        long j5 = c1508e.f5267h;
        long j6 = c1508e.f5266g;
        long j7 = c1508e.f5265f;
        float fM2714b = AbstractC1504a.m2714b(j4);
        long j8 = c1508e.f5264e;
        return fM2714b == AbstractC1504a.m2715c(j8) && AbstractC1504a.m2714b(j8) == AbstractC1504a.m2714b(j7) && AbstractC1504a.m2714b(j8) == AbstractC1504a.m2715c(j7) && AbstractC1504a.m2714b(j8) == AbstractC1504a.m2714b(j6) && AbstractC1504a.m2714b(j8) == AbstractC1504a.m2715c(j6) && AbstractC1504a.m2714b(j8) == AbstractC1504a.m2714b(j5) && AbstractC1504a.m2714b(j8) == AbstractC1504a.m2715c(j5);
    }

    /* JADX INFO: renamed from: z */
    public static boolean m2393z(Context context) {
        AbstractC3284h.m5898e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!sharedPreferences.getBoolean("flutter.droidlab_is_premium", false) && !sharedPreferences.getBoolean("droidlab_is_premium", false) && !sharedPreferences2.getBoolean("droidlab_is_premium", false)) {
            boolean z4 = sharedPreferences2.getBoolean("is_trial_expired", false) || sharedPreferences.getBoolean("flutter.is_trial_expired", false);
            long j4 = sharedPreferences2.getLong("trial_start_time", 0L);
            boolean z5 = z4 || (j4 > 0 && jCurrentTimeMillis > j4 + 604800000);
            long j5 = sharedPreferences2.getLong("droidlab_studio_trial_start", 0L);
            if (j5 <= 0) {
                j5 = sharedPreferences.getLong("flutter.droidlab_studio_trial_start", 0L);
            }
            boolean z6 = sharedPreferences2.getBoolean("droidlab_studio_trial_active", false) || sharedPreferences.getBoolean("flutter.droidlab_studio_trial_active", false);
            boolean z7 = j5 > 0 && jCurrentTimeMillis <= j5 + 259200000;
            if ((z5 || !z6) && (!z6 || !z7)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: M */
    public abstract void mo2394M(boolean z4);

    /* JADX INFO: renamed from: N */
    public abstract void mo2395N(boolean z4);

    /* JADX INFO: renamed from: Q */
    public abstract void mo2396Q();

    /* JADX INFO: renamed from: k */
    public abstract Typeface mo2397k(Context context, C1321c c1321c, Resources resources, int i4);

    /* JADX INFO: renamed from: l */
    public abstract Typeface mo2398l(Context context, C1456e[] c1456eArr, int i4);

    /* JADX INFO: renamed from: m */
    public Typeface mo2399m(Context context, Resources resources, int i4, String str, int i5) {
        File fileM2805K = AbstractC1541a.m2805K(context);
        if (fileM2805K == null) {
            return null;
        }
        try {
            if (AbstractC1541a.m2842y(fileM2805K, resources, i4)) {
                return Typeface.createFromFile(fileM2805K.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM2805K.delete();
        }
    }

    /* JADX INFO: renamed from: p */
    public C1456e mo2400p(C1456e[] c1456eArr, int i4) {
        new C2148g(26);
        int i5 = (i4 & 1) == 0 ? 400 : 700;
        boolean z4 = (i4 & 2) != 0;
        C1456e c1456e = null;
        int i6 = Integer.MAX_VALUE;
        for (C1456e c1456e2 : c1456eArr) {
            int iAbs = (Math.abs(c1456e2.f5108c - i5) * 2) + (c1456e2.f5109d == z4 ? 0 : 1);
            if (c1456e == null || i6 > iAbs) {
                c1456e = c1456e2;
                i6 = iAbs;
            }
        }
        return c1456e;
    }

    /* JADX INFO: renamed from: x */
    public abstract void mo2401x();
}
