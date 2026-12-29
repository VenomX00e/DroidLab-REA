package p019D3;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.compose.animation.AbstractC1648a;
import androidx.compose.foundation.AbstractC1650a;
import androidx.compose.foundation.layout.AbstractC1656c;
import androidx.compose.foundation.layout.C1654a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p116ui.graphics.AbstractC1661a;
import androidx.core.graphics.drawable.IconCompat;
import androidx.datastore.preferences.protobuf.C1703g;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.play_billing.AbstractC1896N;
import com.google.android.gms.internal.play_billing.AbstractC1967p0;
import com.google.android.gms.internal.play_billing.C1964o0;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.ambient.AppBubbleHostActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.ServiceConfigurationError;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p000A.AbstractC0004e;
import p000A.C0003d;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p011C0.AbstractC0070q;
import p011C0.C0065l;
import p011C0.C0072s;
import p013C2.AbstractC0100a;
import p013C2.RunnableC0075A;
import p018D2.C0162B0;
import p018D2.C0165C;
import p018D2.C0344r;
import p019D3.AbstractC0388i;
import p020E.AbstractC0401j;
import p020E.AbstractC0403l;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p027F1.C0465h;
import p028F2.AbstractC0475E;
import p028F2.AbstractC0476E0;
import p028F2.AbstractC0481H;
import p028F2.AbstractC0484I0;
import p028F2.AbstractC0487L;
import p028F2.AbstractC0505c;
import p028F2.AbstractC0538s0;
import p028F2.C0467A;
import p028F2.C0473D;
import p028F2.C0480G0;
import p028F2.C0482H0;
import p028F2.C0483I;
import p028F2.C0488M;
import p028F2.C0493S;
import p028F2.C0497W;
import p028F2.C0499Y;
import p028F2.C0500Z;
import p028F2.C0503b;
import p028F2.C0507d;
import p028F2.C0510e0;
import p028F2.C0514g0;
import p028F2.C0516h0;
import p028F2.C0518i0;
import p028F2.C0522k0;
import p028F2.C0526m0;
import p028F2.C0528n0;
import p028F2.C0533q;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0724h0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.InterfaceC0717e0;
import p035H.InterfaceC0740p0;
import p040I0.InterfaceC0829j;
import p041I1.C0846n;
import p041I1.InterfaceC0845m;
import p043I3.C0870Q;
import p045J0.C0911g;
import p045J0.C0916l;
import p045J0.C0917m;
import p045J0.InterfaceC0906b;
import p053K3.C0983c;
import p059M1.C1076a;
import p071P.AbstractC1197g;
import p072P0.AbstractC1214j;
import p072P0.C1203F;
import p072P0.C1213i;
import p072P0.C1215k;
import p072P0.C1221q;
import p072P0.C1222r;
import p074P2.C1234c;
import p075Q.AbstractC1256m;
import p075Q.AbstractC1258o;
import p075Q.C1244a;
import p075Q.C1245b;
import p075Q.InterfaceC1254k;
import p075Q.InterfaceC1257n;
import p079R.C1284b;
import p080R0.AbstractC1312d;
import p080R0.C1310b;
import p087T.AbstractC1365m;
import p087T.C1353a;
import p087T.C1355c;
import p087T.C1356d;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p090T2.C1395b;
import p103Y.C1476r;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;
import p106Y2.C1497l;
import p107Z.C1506c;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1563g;
import p112a0.C1565i;
import p112a0.C1574r;
import p113a1.AbstractC1594L;
import p113a1.C1591I;
import p113a1.C1592J;
import p113a1.C1593K;
import p113a1.C1603V;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p133e3.C2055a;
import p142g3.InterfaceC2134b;
import p151i2.C2226d;
import p151i2.C2232j;
import p152i3.C2239f;
import p152i3.C2242i;
import p152i3.C2244k;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2351n;
import p156j3.AbstractC2360w;
import p156j3.AbstractC2362y;
import p158k0.AbstractC2399r;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p167m.C2528a;
import p171m3.InterfaceC2542c;
import p177o0.InterfaceC2658x;
import p183p2.AbstractC2686a;
import p185q.AbstractC2690B;
import p185q.C2695G;
import p185q.C2696H;
import p185q.C2697I;
import p185q.C2707T;
import p185q.C2709V;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.InterfaceC2773g;
import p189q3.AbstractC2822a;
import p190r.AbstractC2854d;
import p190r.AbstractC2860g;
import p190r.AbstractC2881q0;
import p190r.C2852c;
import p191r0.AbstractC2915M;
import p194r3.AbstractC3006a;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p212w.AbstractC3210A;
import p212w.AbstractC3220g;
import p212w.AbstractC3225l;
import p212w.AbstractC3230q;
import p212w.C3211B;
import p212w.C3215b;
import p212w.C3216c;
import p212w.C3219f;
import p212w.C3232s;
import p212w.InterfaceC3212C;
import p216w3.AbstractC3284h;
import p220x2.C3337b;
import p222y.AbstractC3353I;
import p222y.C3352H;
import p222y.C3359d;
import p223y0.AbstractC3406v;
import p223y0.C3405u;
import p226y3.AbstractC3457a;
import p231z3.C3501e;

/* JADX INFO: renamed from: D3.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0388i {
    /* JADX INFO: renamed from: A */
    public static final int m902A(int i4, int i5) {
        return (i4 >> i5) & 31;
    }

    /* JADX INFO: renamed from: B */
    public static final int m903B(int i4, int i5) {
        return (i4 >> i5) & 31;
    }

    /* JADX INFO: renamed from: C */
    public static C0386g m904C(InterfaceC3206e interfaceC3206e) {
        C0386g c0386g = new C0386g();
        c0386g.f1910k = AbstractC2350m.m4580i(c0386g, c0386g, interfaceC3206e);
        return c0386g;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00da  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00da, please report this as an issue */
    /* JADX INFO: renamed from: D */
    public static boolean m905D(Context context, String str, boolean z4, boolean z5) {
        String strFlattenToString;
        int intrinsicWidth;
        Bitmap bitmap;
        ComponentName componentNameUnflattenFromString;
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(str, "target");
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30) {
            Toast.makeText(context, "Floating Apps require Android 11 or higher", 0).show();
            return false;
        }
        Object systemService = context.getSystemService("notification");
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        if (notificationManager != null) {
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("droidlab_app_bubbles");
            if (notificationChannel == null) {
                NotificationChannel notificationChannel2 = new NotificationChannel("droidlab_app_bubbles", "App Bubbles", 4);
                notificationChannel2.setDescription("Floating bubble windows for multitasking applications");
                notificationChannel2.enableVibration(false);
                notificationChannel2.setVibrationPattern(new long[]{0});
                notificationChannel2.setSound(null, null);
                if (i4 >= 30) {
                    notificationChannel2.setAllowBubbles(true);
                }
                notificationManager.createNotificationChannel(notificationChannel2);
            } else {
                notificationChannel.enableVibration(false);
                notificationChannel.setVibrationPattern(new long[]{0});
                notificationChannel.setSound(null, null);
                if (i4 >= 30 && !notificationChannel.canBubble()) {
                    notificationChannel.setAllowBubbles(true);
                }
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
        PackageManager packageManager = context.getPackageManager();
        String string = AbstractC0437g.m1008E0(str).toString();
        if (!AbstractC0437g.m1009h0(str, "/", false) || (componentNameUnflattenFromString = ComponentName.unflattenFromString(str)) == null) {
            strFlattenToString = null;
        } else {
            string = componentNameUnflattenFromString.getPackageName();
            AbstractC3284h.m5897d(string, "getPackageName(...)");
            strFlattenToString = componentNameUnflattenFromString.flattenToString();
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(string, 0);
            AbstractC3284h.m5895b(applicationInfo);
            String string2 = packageManager.getApplicationLabel(applicationInfo).toString();
            Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo);
            AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
            if (applicationIcon instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) applicationIcon;
                if (bitmapDrawable.getBitmap() != null) {
                    bitmap = bitmapDrawable.getBitmap();
                    AbstractC3284h.m5897d(bitmap, "getBitmap(...)");
                } else {
                    if (applicationIcon.getIntrinsicWidth() > 0) {
                        intrinsicWidth = applicationIcon.getIntrinsicWidth();
                    } else {
                        intrinsicWidth = 96;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, applicationIcon.getIntrinsicHeight() > 0 ? applicationIcon.getIntrinsicHeight() : 96, Bitmap.Config.ARGB_8888);
                    AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    applicationIcon.draw(canvas);
                    bitmap = bitmapCreateBitmap;
                }
            } else {
                if (applicationIcon.getIntrinsicWidth() > 0) {
                    intrinsicWidth = applicationIcon.getIntrinsicWidth();
                } else {
                    intrinsicWidth = 96;
                }
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(intrinsicWidth, applicationIcon.getIntrinsicHeight() > 0 ? applicationIcon.getIntrinsicHeight() : 96, Bitmap.Config.ARGB_8888);
                AbstractC3284h.m5897d(bitmapCreateBitmap2, "createBitmap(...)");
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                applicationIcon.setBounds(0, 0, canvas2.getWidth(), canvas2.getHeight());
                applicationIcon.draw(canvas2);
                bitmap = bitmapCreateBitmap2;
            }
            IconCompat iconCompat = new IconCompat(1);
            iconCompat.f5849b = bitmap;
            String strConcat = "bubble_".concat(AbstractC0444n.m1034b0(string, '.', '_'));
            Intent intent = new Intent(context, (Class<?>) AppBubbleHostActivity.class);
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.fromParts("droidlab-bubble", ((Object) string) + "-" + System.currentTimeMillis(), null));
            intent.setFlags(536870912);
            if (strFlattenToString != null) {
                intent.putExtra("host_target_component", strFlattenToString);
            }
            intent.putExtra("host_target_package", string);
            C1203F c1203f = new C1203F();
            c1203f.f4455a = string2;
            c1203f.f4456b = iconCompat;
            c1203f.f4457c = null;
            c1203f.f4458d = null;
            c1203f.f4459e = false;
            c1203f.f4460f = true;
            C1310b c1310b = new C1310b();
            c1310b.f4750a = context;
            c1310b.f4751b = strConcat;
            c1310b.f4753d = string2;
            c1310b.f4754e = string2;
            c1310b.f4755f = iconCompat;
            c1310b.f4752c = new Intent[]{intent};
            c1310b.f4756g = new C1203F[]{c1203f};
            c1310b.f4757h = true;
            if (TextUtils.isEmpty(string2)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            Intent[] intentArr = c1310b.f4752c;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            try {
                AbstractC1312d.m2361G(context, c1310b);
            } catch (Exception e2) {
                AbstractC0025a.m53o("Failed to push dynamic shortcut: ", e2.getMessage(), "AppBubbleManager");
            }
            PendingIntent activity = PendingIntent.getActivity(context, string.hashCode() & 65535, intent, 167772160);
            Log.d("AppBubbleManager", "Posting bubble for " + ((Object) string) + ": autoExpand=" + z4 + ", suppressNotification=" + z5);
            if (activity == null) {
                throw new NullPointerException("Bubble requires non-null pending intent");
            }
            int iMax = Math.max(600, 0);
            int i5 = z5 ? (z4 ? 1 : 0) | 2 : (z4 ? 1 : 0) & (-3);
            C1213i c1213i = new C1213i();
            c1213i.f4471a = activity;
            c1213i.f4472b = iconCompat;
            c1213i.f4473c = iMax;
            c1213i.f4474d = i5;
            boolean z6 = context.getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_config_floating_apps_lockscreen", false) || context.getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_config_floating_apps_lockscreen", false);
            C1215k c1215k = new C1215k(context, "droidlab_app_bubbles");
            Notification notification = c1215k.f4493s;
            notification.icon = R.mipmap.launcher_icon;
            c1215k.f4492r = c1213i;
            c1215k.f4490p = strConcat;
            c1215k.f4477c.add(c1203f);
            C1222r c1222r = new C1222r(c1203f);
            c1222r.f4503e = string2;
            C1221q c1221q = new C1221q(AbstractC0025a.m58t("Floating window for ", string2), System.currentTimeMillis(), c1203f);
            ArrayList arrayList = c1222r.f4500b;
            arrayList.add(c1221q);
            if (arrayList.size() > 25) {
                arrayList.remove(0);
            }
            c1215k.m2176d(c1222r);
            c1215k.f4479e = C1215k.m2173b(string2);
            c1215k.f4480f = C1215k.m2173b("Open " + string2 + " in floating window");
            c1215k.f4481g = activity;
            c1215k.f4486l = "msg";
            c1215k.m2175c(16, true);
            c1215k.m2175c(8, false);
            c1215k.f4494t = true;
            notification.vibrate = null;
            notification.sound = null;
            notification.audioStreamType = -1;
            notification.audioAttributes = AbstractC1214j.m2168a(AbstractC1214j.m2172e(AbstractC1214j.m2170c(AbstractC1214j.m2169b(), 4), 5));
            if (z6) {
                c1215k.f4488n = 1;
            }
            Notification notificationM2174a = c1215k.m2174a();
            AbstractC3284h.m5897d(notificationM2174a, "build(...)");
            Object systemService2 = context.getSystemService("notification");
            NotificationManager notificationManager2 = systemService2 instanceof NotificationManager ? (NotificationManager) systemService2 : null;
            if (notificationManager2 == null) {
                return false;
            }
            int iHashCode = string.hashCode() & Integer.MAX_VALUE;
            notificationManager2.cancel(iHashCode);
            notificationManager2.notify(iHashCode, notificationM2174a);
            return true;
        } catch (Exception e4) {
            Log.e("AppBubbleManager", "Cannot find package " + ((Object) string) + ": " + e4.getMessage());
            StringBuilder sb = new StringBuilder("App not found: ");
            sb.append((Object) string);
            Toast.makeText(context, sb.toString(), 0).show();
            return false;
        }
    }

    /* JADX INFO: renamed from: E */
    public static boolean m906E(Context context, boolean z4, boolean z5) {
        AbstractC3284h.m5898e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("FlutterSharedPreferences", 0);
        String string = sharedPreferences.getString("feature_config_floating_apps_presets", null);
        if (string == null && (string = sharedPreferences2.getString("flutter.feature_config_floating_apps_presets", null)) == null && (string = sharedPreferences.getString("floating_apps_presets", null)) == null) {
            string = sharedPreferences2.getString("flutter.floating_apps_presets", null);
        }
        if (string != null && string.length() != 0) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                if (jSONArray.length() > 0) {
                    String strOptString = jSONArray.getJSONObject(0).optString("id");
                    AbstractC3284h.m5895b(strOptString);
                    if (strOptString.length() > 0) {
                        return m908G(context, "preset:".concat(strOptString), z4, z5);
                    }
                }
            } catch (Exception e2) {
                AbstractC0025a.m60v("Failed to launch first preset: ", e2.getMessage(), "AppBubbleManager");
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m907F(Context context, ArrayList arrayList, boolean z4, boolean z5) {
        AbstractC3284h.m5898e(context, "context");
        if (arrayList.isEmpty()) {
            return false;
        }
        Object systemService = context.getSystemService("notification");
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            String strM1006C0 = (String) obj;
            if (AbstractC0437g.m1009h0(strM1006C0, "/", false)) {
                strM1006C0 = AbstractC0437g.m1006C0(strM1006C0, "/");
            }
            int iHashCode = strM1006C0.hashCode() & Integer.MAX_VALUE;
            if (notificationManager != null) {
                notificationManager.cancel(iHashCode);
            }
        }
        int size2 = arrayList.size();
        boolean z6 = false;
        int i5 = 0;
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList.get(i6);
            i6++;
            int i7 = i5 + 1;
            if (i5 < 0) {
                AbstractC2350m.m4568F();
                throw null;
            }
            if (m905D(context, (String) obj2, z4 && i5 == 0, z5)) {
                z6 = true;
            }
            i5 = i7;
        }
        return z6;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m908G(Context context, String str, boolean z4, boolean z5) {
        JSONArray jSONArrayOptJSONArray;
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(str, "target");
        String string = AbstractC0437g.m1008E0(str).toString();
        if (string.length() != 0) {
            AbstractC1312d.m2360F(context);
            if (AbstractC0444n.m1036d0(string, "preset:", false)) {
                String strSubstring = string.substring(7);
                AbstractC3284h.m5897d(strSubstring, "substring(...)");
                String string2 = AbstractC0437g.m1008E0(strSubstring).toString();
                SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("FlutterSharedPreferences", 0);
                String string3 = sharedPreferences.getString("feature_config_floating_apps_presets", null);
                if (string3 == null && (string3 = sharedPreferences2.getString("flutter.feature_config_floating_apps_presets", null)) == null && (string3 = sharedPreferences.getString("floating_apps_presets", null)) == null) {
                    string3 = sharedPreferences2.getString("flutter.floating_apps_presets", null);
                }
                if (string3 != null && string3.length() != 0) {
                    try {
                        JSONArray jSONArray = new JSONArray(string3);
                        int length = jSONArray.length();
                        for (int i4 = 0; i4 < length; i4++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i4);
                            if (AbstractC3284h.m5894a(jSONObject.optString("id"), string2) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("packages")) != null && jSONArrayOptJSONArray.length() > 0) {
                                ArrayList arrayList = new ArrayList();
                                int length2 = jSONArrayOptJSONArray.length();
                                for (int i5 = 0; i5 < length2; i5++) {
                                    String string4 = jSONArrayOptJSONArray.getString(i5);
                                    AbstractC3284h.m5897d(string4, "getString(...)");
                                    String string5 = AbstractC0437g.m1008E0(string4).toString();
                                    if (string5.length() > 0) {
                                        arrayList.add(string5);
                                    }
                                }
                                return m907F(context, arrayList, z4, z5);
                            }
                        }
                    } catch (Exception e2) {
                        AbstractC0025a.m60v("Error parsing presets JSON: ", e2.getMessage(), "AppBubbleManager");
                        return false;
                    }
                }
            } else {
                if (!AbstractC0444n.m1036d0(string, "apps:", false) && !AbstractC0444n.m1036d0(string, "app:", false) && !AbstractC0437g.m1009h0(string, ",", false)) {
                    return m905D(context, string, z4, z5);
                }
                if (AbstractC0444n.m1036d0(string, "apps:", false)) {
                    String strSubstring2 = string.substring(5);
                    AbstractC3284h.m5897d(strSubstring2, "substring(...)");
                    string = AbstractC0437g.m1008E0(strSubstring2).toString();
                } else if (AbstractC0444n.m1036d0(string, "app:", false)) {
                    String strSubstring3 = string.substring(4);
                    AbstractC3284h.m5897d(strSubstring3, "substring(...)");
                    string = AbstractC0437g.m1008E0(strSubstring3).toString();
                }
                List listM1026y0 = AbstractC0437g.m1026y0(string, new String[]{","}, 6);
                ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
                Iterator it = listM1026y0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(AbstractC0437g.m1008E0((String) it.next()).toString());
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    if (((String) obj).length() > 0) {
                        arrayList3.add(obj);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    return m907F(context, arrayList3, z4, z5);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    public static final C3405u m909H(C3405u c3405u, C3405u c3405u2) {
        if (c3405u == null) {
            return c3405u2;
        }
        if (c3405u2 == null) {
            return c3405u;
        }
        InterfaceC0829j interfaceC0829j = c3405u2.f11567a;
        return AbstractC3406v.m5968a(c3405u, interfaceC0829j.mo1615b(), interfaceC0829j.mo1616c(), interfaceC0829j.mo1614a(), c3405u2.f11568b, c3405u2.f11569c, c3405u2.f11570d, c3405u2.f11571e, c3405u2.f11572f, c3405u2.f11573g, c3405u2.f11574h, c3405u2.f11575i, c3405u2.f11576j, c3405u2.f11577k, c3405u2.f11578l, c3405u2.f11579m, c3405u2.f11580n, c3405u2.f11581o);
    }

    /* JADX INFO: renamed from: I */
    public static final String m910I(Calendar calendar) {
        AbstractC3284h.m5898e(calendar, "<this>");
        return String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(12))}, 1));
    }

    /* JADX INFO: renamed from: J */
    public static final long m911J(float f, long j4) {
        return (Float.isNaN(f) || f >= 1.0f) ? j4 : C1574r.m2986b(C1574r.m2988d(j4) * f, j4);
    }

    /* JADX INFO: renamed from: K */
    public static void m912K() {
        MainActivity mainActivity = MainActivity.f6823T;
        if (mainActivity == null) {
            return;
        }
        mainActivity.runOnUiThread(new RunnableC0075A(mainActivity, 1));
    }

    /* JADX INFO: renamed from: L */
    public static void m913L() {
        MainActivity mainActivity = MainActivity.f6823T;
        if (mainActivity == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new RunnableC0075A(mainActivity, 2));
    }

    /* JADX INFO: renamed from: M */
    public static C0465h m914M(String str) {
        String strGroup;
        if (str == null || AbstractC0437g.m1019r0(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
        if (!matcher.matches() || (strGroup = matcher.group(1)) == null) {
            return null;
        }
        int i4 = Integer.parseInt(strGroup);
        String strGroup2 = matcher.group(2);
        if (strGroup2 == null) {
            return null;
        }
        int i5 = Integer.parseInt(strGroup2);
        String strGroup3 = matcher.group(3);
        if (strGroup3 == null) {
            return null;
        }
        int i6 = Integer.parseInt(strGroup3);
        String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
        AbstractC3284h.m5897d(strGroup4, "description");
        return new C0465h(i4, i5, i6, strGroup4);
    }

    /* JADX INFO: renamed from: N */
    public static void m915N(ContextWrapper contextWrapper, String str) {
        Vibrator defaultVibrator;
        AbstractC3284h.m5898e(contextWrapper, "context");
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                Object systemService = contextWrapper.getSystemService("vibrator_manager");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                defaultVibrator = AbstractC0100a.m187b(systemService).getDefaultVibrator();
            } else {
                Object systemService2 = contextWrapper.getSystemService("vibrator");
                AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                defaultVibrator = (Vibrator) systemService2;
            }
            AbstractC3284h.m5895b(defaultVibrator);
            if (defaultVibrator.hasVibrator()) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1584963600) {
                    if (iHashCode != -1084757876) {
                        if (iHashCode == -1032452404 && str.equals("Heavy Buzz")) {
                            defaultVibrator.vibrate(VibrationEffect.createOneShot(120L, -1));
                            return;
                        }
                    } else if (str.equals("Subtle Wave")) {
                        defaultVibrator.vibrate(VibrationEffect.createOneShot(35L, 100));
                        return;
                    }
                } else if (str.equals("Double Crisp Click")) {
                    defaultVibrator.vibrate(VibrationEffect.createWaveform(new long[]{0, 30, 60, 30}, new int[]{0, 200, 0, 200}, -1));
                    return;
                }
                defaultVibrator.vibrate(VibrationEffect.createWaveform(new long[]{0, 50, 80, 50}, new int[]{0, 255, 0, 255}, -1));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O */
    public static final Object m916O(Object[] objArr, InterfaceC1257n interfaceC1257n, InterfaceC3202a interfaceC3202a, C0741q c0741q, int i4, int i5) {
        Object[] objArr2;
        Object obj;
        Object objMo2250b;
        if ((i5 & 2) != 0) {
            interfaceC1257n = AbstractC1258o.f4595a;
        }
        InterfaceC1257n interfaceC1257n2 = interfaceC1257n;
        int i6 = c0741q.f2999P;
        AbstractC3457a.m6056m(36);
        String string = Integer.toString(i6, 36);
        AbstractC3284h.m5897d(string, "toString(this, checkRadix(radix))");
        AbstractC3284h.m5896c(interfaceC1257n2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        InterfaceC1254k interfaceC1254k = (InterfaceC1254k) c0741q.m1470l(AbstractC1256m.f4594a);
        Object objM1438J = c0741q.m1438J();
        Object obj2 = C0733m.f2959a;
        if (objM1438J == obj2) {
            Object objMo154a = (interfaceC1254k == null || (objMo2250b = interfaceC1254k.mo2250b(string)) == null) ? null : interfaceC1257n2.mo154a(objMo2250b);
            if (objMo154a == null) {
                objMo154a = interfaceC3202a.mo135a();
            }
            objArr2 = objArr;
            Object c1245b = new C1245b(interfaceC1257n2, interfaceC1254k, string, objMo154a, objArr2);
            c0741q.m1457b0(c1245b);
            objM1438J = c1245b;
        } else {
            objArr2 = objArr;
        }
        C1245b c1245b2 = (C1245b) objM1438J;
        Object objMo135a = Arrays.equals(objArr2, c1245b2.f4564m) ? c1245b2.f4563l : null;
        if (objMo135a == null) {
            objMo135a = interfaceC3202a.mo135a();
        }
        boolean zM1467i = c0741q.m1467i(c1245b2) | c0741q.m1467i(interfaceC1257n2) | c0741q.m1467i(interfaceC1254k) | c0741q.m1465g(string) | c0741q.m1467i(objMo135a) | c0741q.m1467i(objArr2);
        Object objM1438J2 = c0741q.m1438J();
        if (zM1467i || objM1438J2 == obj2) {
            Object[] objArr3 = objArr2;
            obj = objMo135a;
            Object c1244a = new C1244a(c1245b2, interfaceC1257n2, interfaceC1254k, string, obj, objArr3);
            c0741q.m1457b0(c1244a);
            objM1438J2 = c1244a;
        } else {
            obj = objMo135a;
        }
        C0713d.m1386f((InterfaceC3202a) objM1438J2, c0741q);
        return obj;
    }

    /* JADX INFO: renamed from: P */
    public static void m917P(MainActivity mainActivity, C1497l c1497l) {
        AbstractC3284h.m5898e(mainActivity, "activity");
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33 && AbstractC2686a.m5197l(mainActivity, "android.permission.POST_NOTIFICATIONS") != 0) {
            mainActivity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 103);
            c1497l.m2709d(Boolean.TRUE);
            return;
        }
        if (i4 < 30) {
            c1497l.m2709d(Boolean.FALSE);
            return;
        }
        try {
            try {
                Intent intent = new Intent("android.settings.APP_NOTIFICATION_BUBBLE_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", mainActivity.getPackageName());
                intent.addFlags(268435456);
                mainActivity.startActivity(intent);
                c1497l.m2709d(Boolean.TRUE);
            } catch (Exception unused) {
                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent2.setData(Uri.parse("package:" + mainActivity.getPackageName()));
                intent2.addFlags(268435456);
                mainActivity.startActivity(intent2);
                c1497l.m2709d(Boolean.TRUE);
            }
        } catch (Exception unused2) {
            Intent intent3 = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent3.putExtra("android.provider.extra.APP_PACKAGE", mainActivity.getPackageName());
            intent3.addFlags(268435456);
            mainActivity.startActivity(intent3);
            c1497l.m2709d(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static final void m918Q(Spannable spannable, long j4, int i4, int i5) {
        if (j4 != 16) {
            spannable.setSpan(new ForegroundColorSpan(AbstractC1570n.m2977r(j4)), i4, i5, 33);
        }
    }

    /* JADX INFO: renamed from: R */
    public static final void m919R(Spannable spannable, long j4, InterfaceC0906b interfaceC0906b, int i4, int i5) {
        long jM1723b = C0916l.m1723b(j4);
        if (C0917m.m1726a(jM1723b, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(AbstractC3457a.m6021P(interfaceC0906b.mo1704Z(j4)), false), i4, i5, 33);
        } else if (C0917m.m1726a(jM1723b, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(C0916l.m1724c(j4)), i4, i5, 33);
        }
    }

    /* JADX INFO: renamed from: S */
    public static void m920S(Status status, Object obj, C3337b c3337b) {
        if (status.f6468i <= 0) {
            c3337b.m5928a(obj);
            return;
        }
        Object c2232j = status.f6470k != null ? new C2232j(status) : new C2226d(status);
        C1395b c1395b = c3337b.f11266a;
        c1395b.getClass();
        synchronized (c1395b.f4991b) {
            c1395b.m2466e();
            c1395b.f4990a = true;
            c1395b.f4994e = c2232j;
        }
        ((C1476r) c1395b.f4992c).m2611g(c1395b);
    }

    /* JADX INFO: renamed from: T */
    public static final String m921T(Calendar calendar) {
        AbstractC3284h.m5898e(calendar, "<this>");
        return String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(13))}, 1));
    }

    /* JADX INFO: renamed from: U */
    public static final void m922U(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX INFO: renamed from: V */
    public static Bitmap m923V(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (64 == bitmapDrawable.getBitmap().getWidth() && 64 == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), 64, 64, true);
            }
            throw new IllegalArgumentException("bitmap is null");
        }
        Rect bounds = drawable.getBounds();
        int i4 = bounds.left;
        int i5 = bounds.top;
        int i6 = bounds.right;
        int i7 = bounds.bottom;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(64, 64, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, 64, 64);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i4, i5, i6, i7);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: W */
    public static final String m924W(float f) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        if (Float.isInfinite(f)) {
            return f < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f4 = f * fPow;
        int i4 = (int) f4;
        if (f4 - i4 >= 0.5f) {
            i4++;
        }
        float f5 = i4 / fPow;
        return iMax > 0 ? String.valueOf(f5) : String.valueOf((int) f5);
    }

    /* JADX INFO: renamed from: X */
    public static String m925X(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String string;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            length = objArr.length;
            if (i5 >= length) {
                break;
            }
            Object obj = objArr[i5];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e2) {
                    String strM59u = AbstractC0025a.m59u(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM59u), (Throwable) e2);
                    string = "<" + strM59u + " threw " + e2.getClass().getName() + ">";
                }
            }
            objArr[i5] = string;
            i5++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i6 = 0;
        while (true) {
            length2 = objArr.length;
            if (i4 >= length2 || (iIndexOf = str.indexOf("%s", i6)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i6, iIndexOf);
            sb.append(objArr[i4]);
            i4++;
            i6 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i6, str.length());
        if (i4 < length2) {
            sb.append(" [");
            sb.append(objArr[i4]);
            for (int i7 = i4 + 1; i7 < objArr.length; i7++) {
                sb.append(", ");
                sb.append(objArr[i7]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: Y */
    public static /* synthetic */ boolean m926Y(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AbstractC1896N abstractC1896N, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(abstractC1896N, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(abstractC1896N) != obj && atomicReferenceFieldUpdater.get(abstractC1896N) != obj) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Z */
    public static AbstractC1967p0 m927Z() {
        String str;
        ClassLoader classLoader = AbstractC0388i.class.getClassLoader();
        if (AbstractC1967p0.class.equals(AbstractC1967p0.class)) {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!AbstractC1967p0.class.getPackage().equals(AbstractC0388i.class.getPackage())) {
                throw new IllegalArgumentException(AbstractC1967p0.class.getName());
            }
            str = AbstractC1967p0.class.getPackage().getName() + ".BlazeGenerated" + AbstractC1967p0.class.getSimpleName() + "Loader";
        }
        try {
            try {
                try {
                    AbstractC1489d.m2671u(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
                    throw null;
                } catch (IllegalAccessException e2) {
                    throw new IllegalStateException(e2);
                } catch (InvocationTargetException e4) {
                    throw new IllegalStateException(e4);
                }
            } catch (InstantiationException e5) {
                throw new IllegalStateException(e5);
            } catch (NoSuchMethodException e6) {
                throw new IllegalStateException(e6);
            }
        } catch (ClassNotFoundException unused) {
            try {
                Iterator it = Arrays.asList(new AbstractC0388i[0]).iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    try {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    } catch (ServiceConfigurationError e7) {
                        Logger.getLogger(C1964o0.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(AbstractC1967p0.class.getSimpleName()), (Throwable) e7);
                    }
                }
                if (arrayList.size() == 1) {
                    return (AbstractC1967p0) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (AbstractC1967p0) AbstractC1967p0.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e8) {
                    throw new IllegalStateException(e8);
                } catch (NoSuchMethodException e9) {
                    throw new IllegalStateException(e9);
                } catch (InvocationTargetException e10) {
                    throw new IllegalStateException(e10);
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m928a(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        C2239f c2239f;
        String strM46h;
        InterfaceC1364l interfaceC1364l2;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        Calendar calendar = c0497w2.f2324a;
        c0741q2.m1447T(963253847);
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
            float fFloatValue = ((Number) AbstractC3457a.m6018M(c0741q2).getValue()).floatValue() % 19.0f;
            if (fFloatValue < 4.0f) {
                c2239f = new C2239f(Float.valueOf((float) Math.sin((fFloatValue / 4.0f) * 1.5708f)), "breathe in");
            } else {
                c2239f = fFloatValue < 11.0f ? new C2239f(Float.valueOf(1.0f), "hold") : new C2239f(Float.valueOf(1.0f - ((float) Math.sin((((fFloatValue - 4.0f) - 7.0f) / 8.0f) * 1.5708f))), "breathe out");
            }
            final float fFloatValue2 = ((Number) c2239f.f7683i).floatValue();
            String str = (String) c2239f.f7684j;
            long jM2962b = AbstractC1570n.m2962b(4278585868L);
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
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, C2771f.f9530e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, C2771f.f9528c);
            boolean zM1460d = c0741q2.m1460d(fFloatValue2);
            Object objM1438J = c0741q2.m1438J();
            if (zM1460d || objM1438J == C0733m.f2959a) {
                objM1438J = new InterfaceC3204c() { // from class: F2.j
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) {
                        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                        AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                        long jM5193e = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) / 2.0f, C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.56f);
                        float fM2674x = AbstractC1489d.m2674x(fFloatValue2, 0.11f, 0.11f, C1509f.m2737b(interfaceC1850d.mo3767c()));
                        float f = 2.4f * fM2674x;
                        InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.35f, AbstractC1570n.m2962b(4281193663L))), new C1574r(C1574r.m2986b(0.12f, AbstractC1570n.m2962b(4279137424L))), new C1574r(C1574r.f5402f)}), jM5193e, f, 8), f, jM5193e, 0.0f, 120);
                        float f4 = (-fM2674x) * 0.25f;
                        InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.85f, AbstractC1570n.m2962b(4291820286L))), new C1574r(C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4281193663L)))}), C1506c.m2726h(jM5193e, AbstractC2686a.m5193e(f4, f4)), fM2674x * 1.5f, 8), fM2674x, jM5193e, 0.0f, 120);
                        long j4 = C1574r.f5399c;
                        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.1f, j4), C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.11f, jM5193e, new C1853g(1.5f, 30), 104);
                        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.1f, j4), C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.22f, jM5193e, new C1853g(1.5f, 30), 104);
                        return C2246m.f7694a;
                    }
                };
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
            long jM2390v = AbstractC1312d.m2390v(16);
            long jM2390v2 = AbstractC1312d.m2390v(5);
            long jM2986b = C1574r.m2986b(0.45f, AbstractC1570n.m2962b(4291820286L));
            C1356d c1356d = C1353a.f4884p;
            C1654a c1654a = C1654a.f5786a;
            AbstractC0403l.m958a(str, AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 0.0f, 0.0f, 52, 7), jM2986b, jM2390v, null, null, null, jM2390v2, 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130928);
            String strM59u = AbstractC0025a.m59u(m954z(calendar, c0497w2.f2325b), ":", m910I(calendar));
            long jM2390v3 = AbstractC1312d.m2390v(56);
            C0065l c0065l = C0065l.f177k;
            long jM2986b2 = C1574r.m2986b(0.9f, AbstractC1570n.m2962b(4293590527L));
            C1356d c1356d2 = C1353a.f4878j;
            AbstractC0403l.m958a(strM59u, AbstractC1656c.m3286g(c1654a.mo3279a(c1356d2), 0.0f, 36, 0.0f, 13), jM2986b2, jM2390v3, null, c0065l, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131024);
            String strM949u = m949u(calendar);
            C0482H0 c0482h0 = c0497w2.f2327d;
            if (c0482h0 == null || (strM46h = AbstractC0025a.m46h(c0482h0.f2253a, "  Â·  ", "Â°")) == null) {
                strM46h = "";
            }
            AbstractC0403l.m958a(strM949u.concat(strM46h), AbstractC1656c.m3286g(c1654a.mo3279a(c1356d2), 0.0f, 104, 0.0f, 13), C1574r.m2986b(0.4f, AbstractC1570n.m2962b(4293590527L)), AbstractC1312d.m2390v(13), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131056);
            c0497w2 = c0497w;
            c0741q2 = c0741q;
            AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), 0L, c0741q2, i6 & 14, 4);
            c0741q2.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w2, interfaceC1364l2, i4, 4);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static boolean m929a0(byte b4) {
        return b4 > -65;
    }

    /* JADX INFO: renamed from: b */
    public static final void m930b(final int i4, final C0497W c0497w, C0741q c0741q, final int i5) {
        int i6;
        c0741q.m1447T(-584573275);
        if ((i5 & 6) == 0) {
            i6 = (c0741q.m1462e(i4) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0741q.m1467i(c0497w) ? 32 : 16;
        }
        if ((i6 & 19) != 18 || !c0741q.m1429A()) {
            switch (i4) {
                case 0:
                    c0741q.m1446S(865800949);
                    AbstractC3457a.m6032a(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 1:
                    c0741q.m1446S(865801912);
                    AbstractC1541a.m2828h(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    c0741q.m1446S(865802964);
                    AbstractC0487L.m1074a(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    c0741q.m1446S(865803896);
                    AbstractC0484I0.m1073a(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    c0741q.m1446S(865804948);
                    AbstractC3457a.m6044g(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    c0741q.m1446S(865805877);
                    AbstractC1541a.m2829i(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    c0741q.m1446S(865806839);
                    AbstractC0538s0.m1080a(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    c0741q.m1446S(865807858);
                    AbstractC0475E.m1054a(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    c0741q.m1446S(865808727);
                    AbstractC2686a.m5189a(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 9:
                    c0741q.m1446S(865809750);
                    AbstractC1312d.m2373a(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 10:
                    c0741q.m1446S(865810773);
                    AbstractC1541a.m2821c(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 11:
                    c0741q.m1446S(865811765);
                    m928a(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 12:
                    c0741q.m1446S(865812758);
                    AbstractC2686a.m5190b(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 13:
                    c0741q.m1446S(865813782);
                    AbstractC1312d.m2375c(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 14:
                    c0741q.m1446S(865814804);
                    AbstractC2686a.m5191c(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 15:
                    c0741q.m1446S(865815768);
                    AbstractC3457a.m6038d(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 16:
                    c0741q.m1446S(865816854);
                    AbstractC1312d.m2376d(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 17:
                    c0741q.m1446S(865817875);
                    m935g(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 18:
                    c0741q.m1446S(865818803);
                    AbstractC1541a.m2830j(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 19:
                    c0741q.m1446S(865819736);
                    AbstractC2686a.m5194f(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 20:
                    c0741q.m1446S(865820819);
                    AbstractC3457a.m6048i(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 21:
                    c0741q.m1446S(865821752);
                    AbstractC1312d.m2377e(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                case 22:
                    c0741q.m1446S(865822840);
                    AbstractC0476E0.m1058d(c0497w, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
                default:
                    c0741q.m1446S(865823989);
                    AbstractC1541a.m2832l(c0497w, null, c0741q, (i6 >> 3) & 14);
                    c0741q.m1476r(false);
                    break;
            }
        } else {
            c0741q.m1442O();
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new InterfaceC3206e() { // from class: F2.d0
                @Override // p211v3.InterfaceC3206e
                /* JADX INFO: renamed from: f */
                public final Object mo63f(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM1379Q = C0713d.m1379Q(i5 | 1);
                    AbstractC0388i.m930b(i4, c0497w, (C0741q) obj, iM1379Q);
                    return C2246m.f7694a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0431  */
    /* JADX WARN: Code duplicated, block: B:104:0x0455  */
    /* JADX WARN: Code duplicated, block: B:105:0x0459  */
    /* JADX WARN: Code duplicated, block: B:110:0x0474  */
    /* JADX WARN: Code duplicated, block: B:113:0x049d  */
    /* JADX WARN: Code duplicated, block: B:116:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:117:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:122:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:29:0x0114  */
    /* JADX WARN: Code duplicated, block: B:30:0x0118  */
    /* JADX WARN: Code duplicated, block: B:35:0x0133  */
    /* JADX WARN: Code duplicated, block: B:38:0x013c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0172  */
    /* JADX WARN: Code duplicated, block: B:43:0x0209  */
    /* JADX WARN: Code duplicated, block: B:45:0x020f  */
    /* JADX WARN: Code duplicated, block: B:50:0x022d  */
    /* JADX WARN: Code duplicated, block: B:56:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:58:0x02be  */
    /* JADX WARN: Code duplicated, block: B:63:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:69:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x0300  */
    /* JADX WARN: Code duplicated, block: B:74:0x0310  */
    /* JADX WARN: Code duplicated, block: B:77:0x038c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0390  */
    /* JADX WARN: Code duplicated, block: B:83:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:89:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:92:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:93:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:98:0x040c  */
    /* JADX INFO: renamed from: c */
    public static final void m931c(C0483I c0483i, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        C3216c c3216c;
        C2769e c2769e;
        int i5;
        int i6;
        C2769e c2769e2;
        C1355c c1355c;
        int i7;
        C2769e c2769e3;
        C2769e c2769e4;
        C2769e c2769e5;
        C2781k c2781k;
        int i8;
        C2769e c2769e6;
        C2769e c2769e7;
        int i9;
        C2769e c2769e8;
        long j4;
        final float fM6058o;
        boolean zM1460d;
        Object objM1438J;
        C0702Z c0702z;
        C2769e c2769e9;
        int i10;
        C2769e c2769e10;
        Object objM1438J2;
        int i11;
        Object objM1438J3;
        int i12;
        Object objM1438J4;
        int i13;
        C0741q c0741q2 = c0741q;
        Bitmap bitmap = c0483i.f2260d;
        C1356d c1356d = C1353a.f4881m;
        c0741q2.m1447T(1806178273);
        if (((i4 | (c0741q2.m1467i(c0483i) ? 4 : 2) | (c0741q2.m1465g(interfaceC1364l) ? 32 : 16)) & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
        } else {
            float f = 16;
            InterfaceC1364l interfaceC1364lM5198m = AbstractC2686a.m5198m(AbstractC1656c.m3285f(AbstractC1656c.m3290k(interfaceC1364l, 350), f, 0.0f, 2), AbstractC0004e.m3b(f));
            long jM2962b = AbstractC1570n.m2962b(3859944215L);
            C1485d c1485d = AbstractC1570n.f5392a;
            long j5 = C1574r.f5399c;
            float f4 = 10;
            InterfaceC1364l interfaceC1364lM3284e = AbstractC1656c.m3284e(AbstractC2360w.m4605d(AbstractC1650a.m3276b(interfaceC1364lM5198m, jM2962b, c1485d), 1, C1574r.m2986b(0.08f, j5), AbstractC0004e.m3b(f)), 14, f4);
            C1355c c1355c2 = C1353a.f4887s;
            C3216c c3216c2 = AbstractC3220g.f10938a;
            C3211B c3211bM5813a = AbstractC3210A.m5813a(c3216c2, c1355c2, c0741q2, 48);
            int i14 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3284e);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k2 = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k2);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e11 = C2771f.f9530e;
            C0713d.m1376N(c0741q2, c3211bM5813a, c2769e11);
            C2769e c2769e12 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e12);
            C2769e c2769e13 = C2771f.f9531f;
            if (c0741q2.f2998O) {
                c3216c = c3216c2;
            } else {
                c3216c = c3216c2;
                if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i14))) {
                }
                c2769e = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e);
                C1361i c1361i = C1361i.f4901a;
                float f5 = 8;
                InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(AbstractC2686a.m5198m(AbstractC1656c.m3287h(c1361i, 38), AbstractC0004e.m3b(f5)), C1574r.m2986b(0.05f, j5), c1485d);
                InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
                i5 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k2);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e11);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e12);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i5))) {
                    AbstractC1489d.m2670t(i5, c0741q2, i5, c2769e13);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e);
                if (bitmap != null) {
                    c0741q2.m1446S(539453160);
                    i6 = 10;
                    AbstractC2517d.m4911d(new C1563g(bitmap), "Artwork", AbstractC1656c.f5790b, null, c0741q2, 25008, 232);
                    c0741q2.m1476r(false);
                    i7 = 0;
                    c2769e2 = c2769e11;
                    c2769e3 = c2769e;
                    c2769e4 = c2769e12;
                    c2769e5 = c2769e13;
                    c2781k = c2781k2;
                    c1355c = c1355c2;
                } else {
                    i6 = 10;
                    c0741q2.m1446S(539773049);
                    c2769e2 = c2769e11;
                    c1355c = c1355c2;
                    i7 = 0;
                    c2769e3 = c2769e;
                    c2769e4 = c2769e12;
                    c2769e5 = c2769e13;
                    c2781k = c2781k2;
                    AbstractC0403l.m958a("🎵", C1654a.f5786a.mo3279a(c1356d), 0L, AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3078, 0, 131060);
                    c0741q2 = c0741q;
                    c0741q2.m1476r(false);
                }
                c0741q2.m1476r(true);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f4));
                InterfaceC1364l interfaceC1364lM5819a = InterfaceC3212C.m5819a();
                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, i7);
                i8 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM5819a);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C2769e c2769e14 = c2769e2;
                C0713d.m1376N(c0741q2, c3232sM5831a, c2769e14);
                C2769e c2769e15 = c2769e4;
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e15);
                if (c0741q2.f2998O && AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                    c2769e6 = c2769e5;
                } else {
                    c2769e6 = c2769e5;
                    AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e6);
                }
                C2769e c2769e16 = c2769e3;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e16);
                c2769e7 = c2769e6;
                AbstractC0403l.m958a(c0483i.f2258b, null, j5, AbstractC1312d.m2390v(12), null, C0065l.f182p, null, 0L, 0L, 2, false, 1, 0, null, c0741q, 200064, 3120, 120786);
                AbstractC0403l.m958a(c0483i.f2259c, null, AbstractC1570n.m2962b(4288323750L), AbstractC1312d.m2390v(i6), null, null, null, 0L, 0L, 2, false, 1, 0, null, c0741q, 3456, 3120, 120818);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 4));
                C1355c c1355c3 = c1355c;
                C3211B c3211bM5813a2 = AbstractC3210A.m5813a(c3216c, c1355c3, c0741q, 48);
                i9 = c0741q.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q.m1472n();
                InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q, c1361i);
                c0741q.m1449V();
                if (c0741q.f2998O) {
                    c0741q.m1471m(c2781k);
                } else {
                    c0741q.m1463e0();
                }
                C0713d.m1376N(c0741q, c3211bM5813a2, c2769e14);
                C0713d.m1376N(c0741q, interfaceC0740p0M1472n4, c2769e15);
                if (c0741q.f2998O && AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i9))) {
                    c2769e8 = c2769e7;
                } else {
                    c2769e8 = c2769e7;
                    AbstractC1489d.m2670t(i9, c0741q, i9, c2769e8);
                }
                C0713d.m1376N(c0741q, interfaceC1364lM2429b4, c2769e16);
                j4 = c0483i.f2262f;
                if (j4 > 0) {
                    fM6058o = AbstractC3457a.m6058o(c0483i.f2261e / j4, 0.0f, 1.0f);
                } else {
                    fM6058o = 0.0f;
                }
                zM1460d = c0741q.m1460d(fM6058o);
                objM1438J = c0741q.m1438J();
                c0702z = C0733m.f2959a;
                if (zM1460d || objM1438J == c0702z) {
                    objM1438J = new InterfaceC3202a() { // from class: F2.X
                        @Override // p211v3.InterfaceC3202a
                        /* JADX INFO: renamed from: a */
                        public final Object mo135a() {
                            return Float.valueOf(fM6058o);
                        }
                    };
                    c0741q.m1457b0(objM1438J);
                }
                c2769e9 = c2769e8;
                AbstractC0401j.m956a((InterfaceC3202a) objM1438J, AbstractC2686a.m5198m(AbstractC1656c.m3281b(InterfaceC3212C.m5819a(), 3), AbstractC0004e.m3b(2)), AbstractC1570n.m2962b(4289578751L), C1574r.m2986b(0.15f, j5), 0, 0.0f, null, c0741q, 3456);
                c0741q2 = c0741q;
                c0741q2.m1476r(true);
                c0741q2.m1476r(true);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f4));
                C3211B c3211bM5813a3 = AbstractC3210A.m5813a(new C3215b(f5, true, C3219f.f10937j), c1355c3, c0741q2, 54);
                i10 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n5 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b5 = AbstractC1365m.m2429b(c0741q2, c1361i);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a3, c2769e14);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n5, c2769e15);
                if (c0741q2.f2998O && AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i10))) {
                    c2769e10 = c2769e9;
                } else {
                    c2769e10 = c2769e9;
                    AbstractC1489d.m2670t(i10, c0741q2, i10, c2769e10);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b5, c2769e16);
                float f6 = 24;
                InterfaceC1364l interfaceC1364lM3287h = AbstractC1656c.m3287h(c1361i, f6);
                objM1438J2 = c0741q2.m1438J();
                if (objM1438J2 == c0702z) {
                    objM1438J2 = new C0165C(5);
                    c0741q2.m1457b0(objM1438J2);
                }
                InterfaceC1364l interfaceC1364lM4936e = C2528a.m4936e(interfaceC1364lM3287h, (InterfaceC3202a) objM1438J2);
                InterfaceC2658x interfaceC2658xM5830e2 = AbstractC3225l.m5830e(c1356d);
                i11 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n6 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b6 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4936e);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, interfaceC2658xM5830e2, c2769e14);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n6, c2769e15);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i11))) {
                    AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e10);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b6, c2769e16);
                float f7 = 13;
                m934f(AbstractC1570n.m2962b(4289578751L), AbstractC1656c.m3287h(c1361i, f7), c0741q2, 54);
                c0741q2.m1476r(true);
                InterfaceC1364l interfaceC1364lM3287h2 = AbstractC1656c.m3287h(c1361i, 28);
                objM1438J3 = c0741q2.m1438J();
                if (objM1438J3 == c0702z) {
                    objM1438J3 = new C0165C(6);
                    c0741q2.m1457b0(objM1438J3);
                }
                InterfaceC1364l interfaceC1364lM4936e2 = C2528a.m4936e(interfaceC1364lM3287h2, (InterfaceC3202a) objM1438J3);
                InterfaceC2658x interfaceC2658xM5830e3 = AbstractC3225l.m5830e(c1356d);
                i12 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n7 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b7 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4936e2);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, interfaceC2658xM5830e3, c2769e14);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n7, c2769e15);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i12))) {
                    AbstractC1489d.m2670t(i12, c0741q2, i12, c2769e10);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b7, c2769e16);
                m933e(c0483i.f2257a, AbstractC1570n.m2962b(4289578751L), AbstractC1656c.m3287h(c1361i, 15), c0741q2, 432);
                c0741q2.m1476r(true);
                InterfaceC1364l interfaceC1364lM3287h3 = AbstractC1656c.m3287h(c1361i, f6);
                objM1438J4 = c0741q2.m1438J();
                if (objM1438J4 == c0702z) {
                    objM1438J4 = new C0165C(7);
                    c0741q2.m1457b0(objM1438J4);
                }
                InterfaceC1364l interfaceC1364lM4936e3 = C2528a.m4936e(interfaceC1364lM3287h3, (InterfaceC3202a) objM1438J4);
                InterfaceC2658x interfaceC2658xM5830e4 = AbstractC3225l.m5830e(c1356d);
                i13 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n8 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b8 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4936e3);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, interfaceC2658xM5830e4, c2769e14);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n8, c2769e15);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i13))) {
                    AbstractC1489d.m2670t(i13, c0741q2, i13, c2769e10);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b8, c2769e16);
                m932d(AbstractC1570n.m2962b(4289578751L), AbstractC1656c.m3287h(c1361i, f7), c0741q2, 54);
                c0741q2.m1476r(true);
                c0741q2.m1476r(true);
                c0741q2.m1476r(true);
            }
            AbstractC1489d.m2670t(i14, c0741q2, i14, c2769e13);
            c2769e = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e);
            C1361i c1361i2 = C1361i.f4901a;
            float f8 = 8;
            InterfaceC1364l interfaceC1364lM3276b2 = AbstractC1650a.m3276b(AbstractC2686a.m5198m(AbstractC1656c.m3287h(c1361i2, 38), AbstractC0004e.m3b(f8)), C1574r.m2986b(0.05f, j5), c1485d);
            InterfaceC2658x interfaceC2658xM5830e5 = AbstractC3225l.m5830e(C1353a.f4877i);
            i5 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n9 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b9 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b2);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k2);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e5, c2769e11);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n9, c2769e12);
            if (c0741q2.f2998O) {
                AbstractC1489d.m2670t(i5, c0741q2, i5, c2769e13);
            } else {
                AbstractC1489d.m2670t(i5, c0741q2, i5, c2769e13);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b9, c2769e);
            if (bitmap != null) {
                c0741q2.m1446S(539453160);
                i6 = 10;
                AbstractC2517d.m4911d(new C1563g(bitmap), "Artwork", AbstractC1656c.f5790b, null, c0741q2, 25008, 232);
                c0741q2.m1476r(false);
                i7 = 0;
                c2769e2 = c2769e11;
                c2769e3 = c2769e;
                c2769e4 = c2769e12;
                c2769e5 = c2769e13;
                c2781k = c2781k2;
                c1355c = c1355c2;
            } else {
                i6 = 10;
                c0741q2.m1446S(539773049);
                c2769e2 = c2769e11;
                c1355c = c1355c2;
                i7 = 0;
                c2769e3 = c2769e;
                c2769e4 = c2769e12;
                c2769e5 = c2769e13;
                c2781k = c2781k2;
                AbstractC0403l.m958a("🎵", C1654a.f5786a.mo3279a(c1356d), 0L, AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3078, 0, 131060);
                c0741q2 = c0741q;
                c0741q2.m1476r(false);
            }
            c0741q2.m1476r(true);
            AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f4));
            InterfaceC1364l interfaceC1364lM5819a2 = InterfaceC3212C.m5819a();
            C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, i7);
            i8 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n10 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b10 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM5819a2);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e17 = c2769e2;
            C0713d.m1376N(c0741q2, c3232sM5831a2, c2769e17);
            C2769e c2769e18 = c2769e4;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n10, c2769e18);
            if (c0741q2.f2998O) {
                c2769e6 = c2769e5;
                AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e6);
            } else {
                c2769e6 = c2769e5;
                AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e6);
            }
            C2769e c2769e19 = c2769e3;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b10, c2769e19);
            c2769e7 = c2769e6;
            AbstractC0403l.m958a(c0483i.f2258b, null, j5, AbstractC1312d.m2390v(12), null, C0065l.f182p, null, 0L, 0L, 2, false, 1, 0, null, c0741q, 200064, 3120, 120786);
            AbstractC0403l.m958a(c0483i.f2259c, null, AbstractC1570n.m2962b(4288323750L), AbstractC1312d.m2390v(i6), null, null, null, 0L, 0L, 2, false, 1, 0, null, c0741q, 3456, 3120, 120818);
            AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i2, 4));
            C1355c c1355c4 = c1355c;
            C3211B c3211bM5813a4 = AbstractC3210A.m5813a(c3216c, c1355c4, c0741q, 48);
            i9 = c0741q.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n11 = c0741q.m1472n();
            InterfaceC1364l interfaceC1364lM2429b11 = AbstractC1365m.m2429b(c0741q, c1361i2);
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C0713d.m1376N(c0741q, c3211bM5813a4, c2769e17);
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n11, c2769e18);
            if (c0741q.f2998O) {
                c2769e8 = c2769e7;
                AbstractC1489d.m2670t(i9, c0741q, i9, c2769e8);
            } else {
                c2769e8 = c2769e7;
                AbstractC1489d.m2670t(i9, c0741q, i9, c2769e8);
            }
            C0713d.m1376N(c0741q, interfaceC1364lM2429b11, c2769e19);
            j4 = c0483i.f2262f;
            if (j4 > 0) {
                fM6058o = AbstractC3457a.m6058o(c0483i.f2261e / j4, 0.0f, 1.0f);
            } else {
                fM6058o = 0.0f;
            }
            zM1460d = c0741q.m1460d(fM6058o);
            objM1438J = c0741q.m1438J();
            c0702z = C0733m.f2959a;
            if (zM1460d) {
                objM1438J = new InterfaceC3202a() { // from class: F2.X
                    @Override // p211v3.InterfaceC3202a
                    /* JADX INFO: renamed from: a */
                    public final Object mo135a() {
                        return Float.valueOf(fM6058o);
                    }
                };
                c0741q.m1457b0(objM1438J);
            } else {
                objM1438J = new InterfaceC3202a() { // from class: F2.X
                    @Override // p211v3.InterfaceC3202a
                    /* JADX INFO: renamed from: a */
                    public final Object mo135a() {
                        return Float.valueOf(fM6058o);
                    }
                };
                c0741q.m1457b0(objM1438J);
            }
            c2769e9 = c2769e8;
            AbstractC0401j.m956a((InterfaceC3202a) objM1438J, AbstractC2686a.m5198m(AbstractC1656c.m3281b(InterfaceC3212C.m5819a(), 3), AbstractC0004e.m3b(2)), AbstractC1570n.m2962b(4289578751L), C1574r.m2986b(0.15f, j5), 0, 0.0f, null, c0741q, 3456);
            c0741q2 = c0741q;
            c0741q2.m1476r(true);
            c0741q2.m1476r(true);
            AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f4));
            C3211B c3211bM5813a5 = AbstractC3210A.m5813a(new C3215b(f8, true, C3219f.f10937j), c1355c4, c0741q2, 54);
            i10 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n12 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b12 = AbstractC1365m.m2429b(c0741q2, c1361i2);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3211bM5813a5, c2769e17);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n12, c2769e18);
            if (c0741q2.f2998O) {
                c2769e10 = c2769e9;
                AbstractC1489d.m2670t(i10, c0741q2, i10, c2769e10);
            } else {
                c2769e10 = c2769e9;
                AbstractC1489d.m2670t(i10, c0741q2, i10, c2769e10);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b12, c2769e19);
            float f9 = 24;
            InterfaceC1364l interfaceC1364lM3287h4 = AbstractC1656c.m3287h(c1361i2, f9);
            objM1438J2 = c0741q2.m1438J();
            if (objM1438J2 == c0702z) {
                objM1438J2 = new C0165C(5);
                c0741q2.m1457b0(objM1438J2);
            }
            InterfaceC1364l interfaceC1364lM4936e4 = C2528a.m4936e(interfaceC1364lM3287h4, (InterfaceC3202a) objM1438J2);
            InterfaceC2658x interfaceC2658xM5830e6 = AbstractC3225l.m5830e(c1356d);
            i11 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n13 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b13 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4936e4);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e6, c2769e17);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n13, c2769e18);
            if (c0741q2.f2998O) {
                AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e10);
            } else {
                AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e10);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b13, c2769e19);
            float f10 = 13;
            m934f(AbstractC1570n.m2962b(4289578751L), AbstractC1656c.m3287h(c1361i2, f10), c0741q2, 54);
            c0741q2.m1476r(true);
            InterfaceC1364l interfaceC1364lM3287h5 = AbstractC1656c.m3287h(c1361i2, 28);
            objM1438J3 = c0741q2.m1438J();
            if (objM1438J3 == c0702z) {
                objM1438J3 = new C0165C(6);
                c0741q2.m1457b0(objM1438J3);
            }
            InterfaceC1364l interfaceC1364lM4936e5 = C2528a.m4936e(interfaceC1364lM3287h5, (InterfaceC3202a) objM1438J3);
            InterfaceC2658x interfaceC2658xM5830e7 = AbstractC3225l.m5830e(c1356d);
            i12 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n14 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b14 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4936e5);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e7, c2769e17);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n14, c2769e18);
            if (c0741q2.f2998O) {
                AbstractC1489d.m2670t(i12, c0741q2, i12, c2769e10);
            } else {
                AbstractC1489d.m2670t(i12, c0741q2, i12, c2769e10);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b14, c2769e19);
            m933e(c0483i.f2257a, AbstractC1570n.m2962b(4289578751L), AbstractC1656c.m3287h(c1361i2, 15), c0741q2, 432);
            c0741q2.m1476r(true);
            InterfaceC1364l interfaceC1364lM3287h6 = AbstractC1656c.m3287h(c1361i2, f9);
            objM1438J4 = c0741q2.m1438J();
            if (objM1438J4 == c0702z) {
                objM1438J4 = new C0165C(7);
                c0741q2.m1457b0(objM1438J4);
            }
            InterfaceC1364l interfaceC1364lM4936e6 = C2528a.m4936e(interfaceC1364lM3287h6, (InterfaceC3202a) objM1438J4);
            InterfaceC2658x interfaceC2658xM5830e8 = AbstractC3225l.m5830e(c1356d);
            i13 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n15 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b15 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4936e6);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e8, c2769e17);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n15, c2769e18);
            if (c0741q2.f2998O) {
                AbstractC1489d.m2670t(i13, c0741q2, i13, c2769e10);
            } else {
                AbstractC1489d.m2670t(i13, c0741q2, i13, c2769e10);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b15, c2769e19);
            m932d(AbstractC1570n.m2962b(4289578751L), AbstractC1656c.m3287h(c1361i2, f10), c0741q2, 54);
            c0741q2.m1476r(true);
            c0741q2.m1476r(true);
            c0741q2.m1476r(true);
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0162B0(i4, 2, c0483i, interfaceC1364l);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m932d(long j4, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        c0741q.m1447T(-1317780956);
        if ((i4 & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            Object objM1438J = c0741q.m1438J();
            if (objM1438J == C0733m.f2959a) {
                objM1438J = new C0499Y(j4, 1);
                c0741q.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(interfaceC1364l, (InterfaceC3204c) objM1438J, c0741q, 6);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0500Z(j4, interfaceC1364l, i4, 1);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m933e(final boolean z4, final long j4, final InterfaceC1364l interfaceC1364l, C0741q c0741q, final int i4) {
        c0741q.m1447T(-510758525);
        int i5 = (c0741q.m1466h(z4) ? 4 : 2) | i4;
        if ((i5 & 147) == 146 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            boolean z5 = (i5 & 14) == 4;
            Object objM1438J = c0741q.m1438J();
            if (z5 || objM1438J == C0733m.f2959a) {
                objM1438J = new InterfaceC3204c() { // from class: F2.a0
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) {
                        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                        AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                        float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
                        float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c());
                        boolean z6 = z4;
                        long j5 = j4;
                        if (z6) {
                            float f = fM2739d * 0.3f;
                            InterfaceC1850d.m3757B(interfaceC1850d, j5, AbstractC2686a.m5193e(0.0f, 0.0f), AbstractC1541a.m2831k(f, fM2737b), null, 120);
                            InterfaceC1850d.m3757B(interfaceC1850d, j5, AbstractC2686a.m5193e(f + f, 0.0f), AbstractC1541a.m2831k(f, fM2737b), null, 120);
                        } else {
                            C1565i c1565iM2964d = AbstractC1570n.m2964d();
                            c1565iM2964d.m2954f(0.0f, 0.0f);
                            c1565iM2964d.m2953e(fM2739d, fM2737b / 2.0f);
                            c1565iM2964d.m2953e(0.0f, fM2737b);
                            c1565iM2964d.m2951c();
                            InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d, j5, null, 60);
                        }
                        return C2246m.f7694a;
                    }
                };
                c0741q.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(interfaceC1364l, (InterfaceC3204c) objM1438J, c0741q, 6);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new InterfaceC3206e(z4, j4, interfaceC1364l, i4) { // from class: F2.b0

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ boolean f2346i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ long f2347j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC1364l f2348k;

                @Override // p211v3.InterfaceC3206e
                /* JADX INFO: renamed from: f */
                public final Object mo63f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM1379Q = C0713d.m1379Q(433);
                    AbstractC0388i.m933e(this.f2346i, this.f2347j, this.f2348k, (C0741q) obj, iM1379Q);
                    return C2246m.f7694a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m934f(long j4, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        c0741q.m1447T(1388677476);
        if ((i4 & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            Object objM1438J = c0741q.m1438J();
            if (objM1438J == C0733m.f2959a) {
                objM1438J = new C0499Y(j4, 0);
                c0741q.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(interfaceC1364l, (InterfaceC3204c) objM1438J, c0741q, 6);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0500Z(j4, interfaceC1364l, i4, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:76:0x020f  */
    /* JADX WARN: Code duplicated, block: B:83:0x02a7  */
    /* JADX INFO: renamed from: g */
    public static final void m935g(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        String str;
        String str2;
        boolean zM1467i;
        Object objM1438J;
        int i5;
        C0482H0 c0482h0;
        String strM46h;
        InterfaceC1364l interfaceC1364l2;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        Calendar calendar = c0497w2.f2324a;
        c0741q2.m1447T(-981012971);
        int i6 = ((i4 & 6) == 0 ? i4 | (c0741q2.m1467i(c0497w2) ? 4 : 2) : i4) | 48;
        if ((i6 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC1364l2 = interfaceC1364l;
        } else {
            final float timeInMillis = (float) ((((((calendar.getTimeInMillis() - 947182440000L) / 8.64E7d) % 29.530588853d) + 29.530588853d) % 29.530588853d) / 29.530588853d);
            Object objM1438J2 = c0741q2.m1438J();
            float f = 0.6f;
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J2 == c0702z) {
                C3501e c3501eM4914g = AbstractC2517d.m4914g(9);
                ArrayList arrayList = new ArrayList(70);
                int i7 = 0;
                while (i7 < 70) {
                    arrayList.add(new C2244k(Float.valueOf(c3501eM4914g.mo6123c()), Float.valueOf(c3501eM4914g.mo6123c()), Float.valueOf((c3501eM4914g.mo6123c() * f) + 0.2f)));
                    i7++;
                    f = 0.6f;
                }
                c0741q2.m1457b0(arrayList);
                objM1438J2 = arrayList;
            }
            final List list = (List) objM1438J2;
            Object objM1438J3 = c0741q2.m1438J();
            if (objM1438J3 == c0702z) {
                C3501e c3501eM4914g2 = AbstractC2517d.m4914g(3);
                ArrayList arrayList2 = new ArrayList(9);
                for (int i8 = 0; i8 < 9; i8++) {
                    arrayList2.add(new C2244k(Float.valueOf((c3501eM4914g2.mo6123c() * 2.0f) - 1.0f), Float.valueOf((c3501eM4914g2.mo6123c() * 2.0f) - 1.0f), Float.valueOf((c3501eM4914g2.mo6123c() * 0.14f) + 0.05f)));
                }
                c0741q2.m1457b0(arrayList2);
                objM1438J3 = arrayList2;
            }
            final List list2 = (List) objM1438J3;
            if (timeInMillis < 0.03f || timeInMillis > 0.97f) {
                str = "New moon";
            } else if (timeInMillis < 0.22f) {
                str = "Waxing crescent";
            } else if (timeInMillis < 0.28f) {
                str = "First quarter";
            } else if (timeInMillis < 0.47f) {
                str = "Waxing gibbous";
            } else if (timeInMillis < 0.53f) {
                str = "Full moon";
            } else if (timeInMillis < 0.72f) {
                str = "Waning gibbous";
            } else {
                str = timeInMillis < 0.78f ? "Last quarter" : "Waning crescent";
            }
            long jM2962b = AbstractC1570n.m2962b(4278387464L);
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, jM2962b, c1485d);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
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
            C2769e c2769e = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e);
            C2769e c2769e2 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e2);
            C2769e c2769e3 = C2771f.f9531f;
            if (c0741q2.f2998O) {
                str2 = str;
            } else {
                str2 = str;
                if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i9))) {
                }
                C2769e c2769e4 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e4);
                zM1467i = c0741q2.m1467i(list) | c0741q2.m1460d(timeInMillis) | c0741q2.m1467i(list2);
                objM1438J = c0741q2.m1438J();
                if (zM1467i || objM1438J == c0702z) {
                    objM1438J = new InterfaceC3204c() { // from class: F2.J
                        @Override // p211v3.InterfaceC3204c
                        /* JADX INFO: renamed from: h */
                        public final Object mo64h(Object obj) throws Throwable {
                            long j4;
                            List<C2244k> list3 = list2;
                            InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                            AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                            for (C2244k c2244k : list) {
                                InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(c2244k.f7692k.floatValue(), C1574r.f5399c), 1.4f, AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) * c2244k.f7690i.floatValue(), C1509f.m2737b(interfaceC1850d.mo3767c()) * c2244k.f7691j.floatValue()), null, 120);
                            }
                            long jM5193e = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) * 0.68f, C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.44f);
                            float fM2737b = 0.27f * C1509f.m2737b(interfaceC1850d.mo3767c());
                            InterfaceC1850d.m3756A(interfaceC1850d, AbstractC1570n.m2962b(4279967792L), fM2737b, jM5193e, null, 120);
                            float f4 = timeInMillis;
                            float fCos = (1.0f - ((float) Math.cos(6.28318f * f4))) / 2.0f;
                            boolean z4 = f4 < 0.5f;
                            C1565i c1565iM2964d = AbstractC1570n.m2964d();
                            float fM2722d = C1506c.m2722d(jM5193e) - fM2737b;
                            float fM2723e = C1506c.m2723e(jM5193e) - fM2737b;
                            float fM2722d2 = C1506c.m2722d(jM5193e) + fM2737b;
                            float fM2723e2 = C1506c.m2723e(jM5193e) + fM2737b;
                            if (c1565iM2964d.f5385b == null) {
                                c1565iM2964d.f5385b = new RectF();
                            }
                            RectF rectF = c1565iM2964d.f5385b;
                            AbstractC3284h.m5895b(rectF);
                            rectF.set(fM2722d, fM2723e, fM2722d2, fM2723e2);
                            Path path = c1565iM2964d.f5384a;
                            RectF rectF2 = c1565iM2964d.f5385b;
                            AbstractC3284h.m5895b(rectF2);
                            path.addOval(rectF2, AbstractC1570n.m2966f(1));
                            C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                            long jM88F = c0039gMo3754y.m88F();
                            c0039gMo3754y.m87E().mo2940l();
                            try {
                                ((C0039g) ((C1496k) c0039gMo3754y.f98j).f5212j).m87E().mo2935f(c1565iM2964d);
                                float f5 = (-fM2737b) * 0.2f;
                                j4 = jM88F;
                                try {
                                    InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4294110940L)), new C1574r(AbstractC1570n.m2962b(4292399804L))}), C1506c.m2726h(jM5193e, AbstractC2686a.m5193e(f5, f5)), 1.4f * fM2737b, 8), fM2737b, jM5193e, 0.0f, 120);
                                    float f6 = fM2737b;
                                    for (C2244k c2244k2 : list3) {
                                        float fFloatValue = c2244k2.f7690i.floatValue();
                                        float fFloatValue2 = c2244k2.f7691j.floatValue();
                                        float fFloatValue3 = c2244k2.f7692k.floatValue();
                                        if ((fFloatValue2 * fFloatValue2) + (Math.abs(fFloatValue) * Math.abs(fFloatValue)) < 0.72f) {
                                            InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.6f, AbstractC1570n.m2962b(4290359962L)), fFloatValue3 * f6, AbstractC2686a.m5193e(AbstractC0025a.m39a(f6, fFloatValue, 0.8f, C1506c.m2722d(jM5193e)), (fFloatValue2 * f6 * 0.8f) + C1506c.m2723e(jM5193e)), null, 120);
                                            f6 = f6;
                                        }
                                    }
                                    float f7 = f6;
                                    float f8 = f7 * 2.0f * fCos;
                                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.96f, AbstractC1570n.m2962b(4278387464L)), 1.01f * f7, AbstractC2686a.m5193e(z4 ? C1506c.m2722d(jM5193e) - f8 : C1506c.m2722d(jM5193e) + f8, C1506c.m2723e(jM5193e)), null, 120);
                                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.5f, AbstractC1570n.m2962b(4279967792L)), f7, jM5193e, null, 120);
                                    c0039gMo3754y.m87E().mo2939k();
                                    c0039gMo3754y.m101T(j4);
                                    long j5 = C1574r.f5402f;
                                    float f9 = f7 * 1.8f;
                                    InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(j5), new C1574r(C1574r.m2986b((fCos + 0.3f) * 0.06f, AbstractC1570n.m2962b(4294110940L))), new C1574r(j5)}), jM5193e, f9, 8), f9, jM5193e, 0.0f, 120);
                                    return C2246m.f7694a;
                                } catch (Throwable th) {
                                    th = th;
                                    c0039gMo3754y.m87E().mo2939k();
                                    c0039gMo3754y.m101T(j4);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j4 = jM88F;
                            }
                        }
                    };
                    c0741q2.m1457b0(objM1438J);
                }
                AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
                C1356d c1356d = C1353a.f4880l;
                C1654a c1654a = C1654a.f5786a;
                InterfaceC1364l interfaceC1364lM3286g = AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 48, 0.0f, 0.0f, 14);
                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, 0);
                i5 = c0741q2.f2999P;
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
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i5))) {
                    AbstractC1489d.m2670t(i5, c0741q2, i5, c2769e3);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e4);
                String str3 = str2;
                AbstractC0403l.m958a(AbstractC0025a.m59u(m954z(calendar, c0497w2.f2325b), ":", m910I(calendar)), null, AbstractC1570n.m2962b(4294110940L), AbstractC1312d.m2390v(92), null, C0065l.f178l, AbstractC0070q.f191b, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 130962);
                AbstractC0403l.m958a(m950v(calendar), null, C1574r.m2986b(0.6f, AbstractC1570n.m2962b(4294110940L)), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                c0497w2 = c0497w;
                c0482h0 = c0497w2.f2327d;
                if (c0482h0 != null || (strM46h = AbstractC0025a.m46h(c0482h0.f2253a, "  Â·  ", "Â°")) == null) {
                    strM46h = "";
                }
                AbstractC0403l.m958a(str3.concat(strM46h), null, C1574r.m2986b(0.4f, AbstractC1570n.m2962b(4294110940L)), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                c0741q2 = c0741q;
                c0741q2.m1476r(true);
                AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), AbstractC1570n.m2962b(4294110940L), c0741q2, (i6 & 14) | 384, 0);
                c0741q2.m1476r(true);
                interfaceC1364l2 = C1361i.f4901a;
            }
            AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e3);
            C2769e c2769e5 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e5);
            zM1467i = c0741q2.m1467i(list) | c0741q2.m1460d(timeInMillis) | c0741q2.m1467i(list2);
            objM1438J = c0741q2.m1438J();
            if (zM1467i) {
                objM1438J = new InterfaceC3204c() { // from class: F2.J
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) throws Throwable {
                        long j4;
                        List<C2244k> list3 = list2;
                        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                        AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                        for (C2244k c2244k : list) {
                            InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(c2244k.f7692k.floatValue(), C1574r.f5399c), 1.4f, AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) * c2244k.f7690i.floatValue(), C1509f.m2737b(interfaceC1850d.mo3767c()) * c2244k.f7691j.floatValue()), null, 120);
                        }
                        long jM5193e = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) * 0.68f, C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.44f);
                        float fM2737b = 0.27f * C1509f.m2737b(interfaceC1850d.mo3767c());
                        InterfaceC1850d.m3756A(interfaceC1850d, AbstractC1570n.m2962b(4279967792L), fM2737b, jM5193e, null, 120);
                        float f4 = timeInMillis;
                        float fCos = (1.0f - ((float) Math.cos(6.28318f * f4))) / 2.0f;
                        boolean z4 = f4 < 0.5f;
                        C1565i c1565iM2964d = AbstractC1570n.m2964d();
                        float fM2722d = C1506c.m2722d(jM5193e) - fM2737b;
                        float fM2723e = C1506c.m2723e(jM5193e) - fM2737b;
                        float fM2722d2 = C1506c.m2722d(jM5193e) + fM2737b;
                        float fM2723e2 = C1506c.m2723e(jM5193e) + fM2737b;
                        if (c1565iM2964d.f5385b == null) {
                            c1565iM2964d.f5385b = new RectF();
                        }
                        RectF rectF = c1565iM2964d.f5385b;
                        AbstractC3284h.m5895b(rectF);
                        rectF.set(fM2722d, fM2723e, fM2722d2, fM2723e2);
                        Path path = c1565iM2964d.f5384a;
                        RectF rectF2 = c1565iM2964d.f5385b;
                        AbstractC3284h.m5895b(rectF2);
                        path.addOval(rectF2, AbstractC1570n.m2966f(1));
                        C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                        long jM88F = c0039gMo3754y.m88F();
                        c0039gMo3754y.m87E().mo2940l();
                        try {
                            ((C0039g) ((C1496k) c0039gMo3754y.f98j).f5212j).m87E().mo2935f(c1565iM2964d);
                            float f5 = (-fM2737b) * 0.2f;
                            j4 = jM88F;
                            try {
                                InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4294110940L)), new C1574r(AbstractC1570n.m2962b(4292399804L))}), C1506c.m2726h(jM5193e, AbstractC2686a.m5193e(f5, f5)), 1.4f * fM2737b, 8), fM2737b, jM5193e, 0.0f, 120);
                                float f6 = fM2737b;
                                for (C2244k c2244k2 : list3) {
                                    float fFloatValue = c2244k2.f7690i.floatValue();
                                    float fFloatValue2 = c2244k2.f7691j.floatValue();
                                    float fFloatValue3 = c2244k2.f7692k.floatValue();
                                    if ((fFloatValue2 * fFloatValue2) + (Math.abs(fFloatValue) * Math.abs(fFloatValue)) < 0.72f) {
                                        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.6f, AbstractC1570n.m2962b(4290359962L)), fFloatValue3 * f6, AbstractC2686a.m5193e(AbstractC0025a.m39a(f6, fFloatValue, 0.8f, C1506c.m2722d(jM5193e)), (fFloatValue2 * f6 * 0.8f) + C1506c.m2723e(jM5193e)), null, 120);
                                        f6 = f6;
                                    }
                                }
                                float f7 = f6;
                                float f8 = f7 * 2.0f * fCos;
                                InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.96f, AbstractC1570n.m2962b(4278387464L)), 1.01f * f7, AbstractC2686a.m5193e(z4 ? C1506c.m2722d(jM5193e) - f8 : C1506c.m2722d(jM5193e) + f8, C1506c.m2723e(jM5193e)), null, 120);
                                InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.5f, AbstractC1570n.m2962b(4279967792L)), f7, jM5193e, null, 120);
                                c0039gMo3754y.m87E().mo2939k();
                                c0039gMo3754y.m101T(j4);
                                long j5 = C1574r.f5402f;
                                float f9 = f7 * 1.8f;
                                InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(j5), new C1574r(C1574r.m2986b((fCos + 0.3f) * 0.06f, AbstractC1570n.m2962b(4294110940L))), new C1574r(j5)}), jM5193e, f9, 8), f9, jM5193e, 0.0f, 120);
                                return C2246m.f7694a;
                            } catch (Throwable th) {
                                th = th;
                                c0039gMo3754y.m87E().mo2939k();
                                c0039gMo3754y.m101T(j4);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j4 = jM88F;
                        }
                    }
                };
                c0741q2.m1457b0(objM1438J);
            } else {
                objM1438J = new InterfaceC3204c() { // from class: F2.J
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) throws Throwable {
                        long j4;
                        List<C2244k> list3 = list2;
                        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                        AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                        for (C2244k c2244k : list) {
                            InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(c2244k.f7692k.floatValue(), C1574r.f5399c), 1.4f, AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) * c2244k.f7690i.floatValue(), C1509f.m2737b(interfaceC1850d.mo3767c()) * c2244k.f7691j.floatValue()), null, 120);
                        }
                        long jM5193e = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) * 0.68f, C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.44f);
                        float fM2737b = 0.27f * C1509f.m2737b(interfaceC1850d.mo3767c());
                        InterfaceC1850d.m3756A(interfaceC1850d, AbstractC1570n.m2962b(4279967792L), fM2737b, jM5193e, null, 120);
                        float f4 = timeInMillis;
                        float fCos = (1.0f - ((float) Math.cos(6.28318f * f4))) / 2.0f;
                        boolean z4 = f4 < 0.5f;
                        C1565i c1565iM2964d = AbstractC1570n.m2964d();
                        float fM2722d = C1506c.m2722d(jM5193e) - fM2737b;
                        float fM2723e = C1506c.m2723e(jM5193e) - fM2737b;
                        float fM2722d2 = C1506c.m2722d(jM5193e) + fM2737b;
                        float fM2723e2 = C1506c.m2723e(jM5193e) + fM2737b;
                        if (c1565iM2964d.f5385b == null) {
                            c1565iM2964d.f5385b = new RectF();
                        }
                        RectF rectF = c1565iM2964d.f5385b;
                        AbstractC3284h.m5895b(rectF);
                        rectF.set(fM2722d, fM2723e, fM2722d2, fM2723e2);
                        Path path = c1565iM2964d.f5384a;
                        RectF rectF2 = c1565iM2964d.f5385b;
                        AbstractC3284h.m5895b(rectF2);
                        path.addOval(rectF2, AbstractC1570n.m2966f(1));
                        C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                        long jM88F = c0039gMo3754y.m88F();
                        c0039gMo3754y.m87E().mo2940l();
                        try {
                            ((C0039g) ((C1496k) c0039gMo3754y.f98j).f5212j).m87E().mo2935f(c1565iM2964d);
                            float f5 = (-fM2737b) * 0.2f;
                            j4 = jM88F;
                            try {
                                InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4294110940L)), new C1574r(AbstractC1570n.m2962b(4292399804L))}), C1506c.m2726h(jM5193e, AbstractC2686a.m5193e(f5, f5)), 1.4f * fM2737b, 8), fM2737b, jM5193e, 0.0f, 120);
                                float f6 = fM2737b;
                                for (C2244k c2244k2 : list3) {
                                    float fFloatValue = c2244k2.f7690i.floatValue();
                                    float fFloatValue2 = c2244k2.f7691j.floatValue();
                                    float fFloatValue3 = c2244k2.f7692k.floatValue();
                                    if ((fFloatValue2 * fFloatValue2) + (Math.abs(fFloatValue) * Math.abs(fFloatValue)) < 0.72f) {
                                        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.6f, AbstractC1570n.m2962b(4290359962L)), fFloatValue3 * f6, AbstractC2686a.m5193e(AbstractC0025a.m39a(f6, fFloatValue, 0.8f, C1506c.m2722d(jM5193e)), (fFloatValue2 * f6 * 0.8f) + C1506c.m2723e(jM5193e)), null, 120);
                                        f6 = f6;
                                    }
                                }
                                float f7 = f6;
                                float f8 = f7 * 2.0f * fCos;
                                InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.96f, AbstractC1570n.m2962b(4278387464L)), 1.01f * f7, AbstractC2686a.m5193e(z4 ? C1506c.m2722d(jM5193e) - f8 : C1506c.m2722d(jM5193e) + f8, C1506c.m2723e(jM5193e)), null, 120);
                                InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.5f, AbstractC1570n.m2962b(4279967792L)), f7, jM5193e, null, 120);
                                c0039gMo3754y.m87E().mo2939k();
                                c0039gMo3754y.m101T(j4);
                                long j5 = C1574r.f5402f;
                                float f9 = f7 * 1.8f;
                                InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(j5), new C1574r(C1574r.m2986b((fCos + 0.3f) * 0.06f, AbstractC1570n.m2962b(4294110940L))), new C1574r(j5)}), jM5193e, f9, 8), f9, jM5193e, 0.0f, 120);
                                return C2246m.f7694a;
                            } catch (Throwable th) {
                                th = th;
                                c0039gMo3754y.m87E().mo2939k();
                                c0039gMo3754y.m101T(j4);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j4 = jM88F;
                        }
                    }
                };
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
            C1356d c1356d2 = C1353a.f4880l;
            C1654a c1654a2 = C1654a.f5786a;
            InterfaceC1364l interfaceC1364lM3286g2 = AbstractC1656c.m3286g(c1654a2.mo3279a(c1356d2), 48, 0.0f, 0.0f, 14);
            C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, 0);
            i5 = c0741q2.f2999P;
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
            if (c0741q2.f2998O) {
                AbstractC1489d.m2670t(i5, c0741q2, i5, c2769e3);
            } else {
                AbstractC1489d.m2670t(i5, c0741q2, i5, c2769e3);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e5);
            String str4 = str2;
            AbstractC0403l.m958a(AbstractC0025a.m59u(m954z(calendar, c0497w2.f2325b), ":", m910I(calendar)), null, AbstractC1570n.m2962b(4294110940L), AbstractC1312d.m2390v(92), null, C0065l.f178l, AbstractC0070q.f191b, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 130962);
            AbstractC0403l.m958a(m950v(calendar), null, C1574r.m2986b(0.6f, AbstractC1570n.m2962b(4294110940L)), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
            c0497w2 = c0497w;
            c0482h0 = c0497w2.f2327d;
            if (c0482h0 != null) {
                strM46h = "";
            } else {
                strM46h = "";
            }
            AbstractC0403l.m958a(str4.concat(strM46h), null, C1574r.m2986b(0.4f, AbstractC1570n.m2962b(4294110940L)), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
            c0741q2 = c0741q;
            c0741q2.m1476r(true);
            AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(c1654a2.mo3279a(C1353a.f4879k), 24), AbstractC1570n.m2962b(4294110940L), c0741q2, (i6 & 14) | 384, 0);
            c0741q2.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w2, interfaceC1364l2, i4, 13);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m936h(List list, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        C0741q c0741q2 = c0741q;
        C0702Z c0702z = C0702Z.f2914n;
        long jM5192d = AbstractC2686a.m5192d(1, 1);
        c0741q2.m1447T(1315984405);
        if ((((c0741q2.m1467i(list) ? 4 : 2) | i4 | (c0741q2.m1465g(interfaceC1364l) ? 32 : 16)) & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
        } else {
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
            int i5 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364l);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e = C2771f.f9530e;
            C0713d.m1376N(c0741q2, c3232sM5831a, c2769e);
            C2769e c2769e2 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e2);
            C2769e c2769e3 = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i5))) {
                AbstractC1489d.m2670t(i5, c0741q2, i5, c2769e3);
            }
            C2769e c2769e4 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e4);
            InterfaceC0717e0 interfaceC0717e0M1400t = C0713d.m1400t(C0493S.f2312g, c0741q2);
            Object objM1438J = c0741q2.m1438J();
            C0702Z c0702z2 = C0733m.f2959a;
            if (objM1438J == c0702z2) {
                objM1438J = C0713d.m1369G(null, c0702z);
                c0741q2.m1457b0(objM1438J);
            }
            InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) objM1438J;
            Object objM1438J2 = c0741q2.m1438J();
            if (objM1438J2 == c0702z2) {
                objM1438J2 = C0713d.m1369G(null, c0702z);
                c0741q2.m1457b0(objM1438J2);
            }
            InterfaceC0717e0 interfaceC0717e1 = (InterfaceC0717e0) objM1438J2;
            C0488M c0488m = (C0488M) interfaceC0717e0M1400t.getValue();
            boolean zM1465g = c0741q2.m1465g(interfaceC0717e0M1400t);
            Object objM1438J3 = c0741q2.m1438J();
            if (zM1465g || objM1438J3 == c0702z2) {
                objM1438J3 = new C0514g0(interfaceC0717e0M1400t, interfaceC0717e0, null);
                c0741q2.m1457b0(objM1438J3);
            }
            C0713d.m1384d(c0741q2, c0488m, (InterfaceC3206e) objM1438J3);
            if (((C0488M) interfaceC0717e0.getValue()) != null) {
                interfaceC0717e1.setValue((C0488M) interfaceC0717e0.getValue());
            }
            boolean z4 = ((C0488M) interfaceC0717e0.getValue()) != null;
            C2695G c2695gM5213a = AbstractC2690B.m5213a(null, 3);
            Object objM1438J4 = c0741q2.m1438J();
            if (objM1438J4 == c0702z2) {
                objM1438J4 = new C0344r(7);
                c0741q2.m1457b0(objM1438J4);
            }
            Object obj = AbstractC2881q0.f9859a;
            boolean z5 = z4;
            C2695G c2695gM5216a = c2695gM5213a.m5216a(new C2695G(new C2709V((C2697I) null, new C2707T(new C1284b((InterfaceC3204c) objM1438J4, 1), AbstractC2854d.m5486m(1, new C0911g(jM5192d))), (AbstractC2350m) null, (AbstractC2360w) null, (LinkedHashMap) null, 61)));
            C2696H c2696hM5214b = AbstractC2690B.m5214b(null, 3);
            Object objM1438J5 = c0741q2.m1438J();
            int i6 = 8;
            if (objM1438J5 == c0702z2) {
                objM1438J5 = new C0344r(i6);
                c0741q2.m1457b0(objM1438J5);
            }
            AbstractC1648a.m3271b(z5, null, c2695gM5216a, c2696hM5214b.m5217a(new C2696H(new C2709V((C2697I) null, new C2707T(new C1284b((InterfaceC3204c) objM1438J5, 2), AbstractC2854d.m5486m(1, new C0911g(jM5192d))), (AbstractC2350m) null, (AbstractC2360w) null, (LinkedHashMap) null, 61))), null, AbstractC1197g.m2143b(-852968057, new C0510e0(0, interfaceC0717e1), c0741q2), c0741q, 1600518);
            c0741q2 = c0741q;
            C1361i c1361i = C1361i.f4901a;
            AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, 8));
            C3211B c3211bM5813a = AbstractC3210A.m5813a(AbstractC3220g.f10938a, C1353a.f4886r, c0741q2, 0);
            int i7 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, c1361i);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3211bM5813a, c2769e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e2);
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e3);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e4);
            c0741q2.m1446S(-577590637);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (hashSet.add(((C0488M) obj2).f2294b)) {
                    arrayList.add(obj2);
                }
            }
            for (C0488M c0488m2 : AbstractC2349l.m4558d0(8, arrayList)) {
                Bitmap bitmap = c0488m2.f2299g;
                if (bitmap == null) {
                    c0741q2.m1446S(-1421698161);
                    c0741q2.m1476r(false);
                } else {
                    c0741q2.m1446S(-1421698160);
                    AbstractC2517d.m4911d(new C1563g(bitmap), c0488m2.f2295c, m943o(AbstractC1656c.m3287h(AbstractC1656c.m3285f(c1361i, 5, 0.0f, 2), 18), 0.8f), null, c0741q2, 384, 248);
                    c0741q2.m1476r(false);
                }
            }
            c0741q2.m1476r(false);
            c0741q2.m1476r(true);
            c0741q2.m1476r(true);
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0162B0(i4, 3, list, interfaceC1364l);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m937i(final int i4, final boolean z4, final InterfaceC1364l interfaceC1364l, C0741q c0741q, final int i5) {
        c0741q.m1447T(398422545);
        if ((((c0741q.m1462e(i4) ? 4 : 2) | i5 | (c0741q.m1466h(z4) ? 32 : 16) | (c0741q.m1465g(interfaceC1364l) ? 256 : 128)) & 147) == 146 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            InterfaceC1364l interfaceC1364lM943o = m943o(interfaceC1364l, ((Number) AbstractC2860g.m5489a(z4 ? 1.0f : 0.0f, AbstractC2854d.m5487n(500, 6, null), "dots", null, c0741q, 3120, 20).getValue()).floatValue());
            C3211B c3211bM5813a = AbstractC3210A.m5813a(AbstractC3220g.f10938a, C1353a.f4886r, c0741q, 0);
            int i6 = c0741q.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q, interfaceC1364lM943o);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C0713d.m1376N(c0741q, c3211bM5813a, C2771f.f9530e);
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i6))) {
                AbstractC1489d.m2670t(i6, c0741q, i6, c2769e);
            }
            C0713d.m1376N(c0741q, interfaceC1364lM2429b, C2771f.f9528c);
            c0741q.m1446S(1125033104);
            int i7 = 0;
            while (i7 < 24) {
                AbstractC3225l.m5826a(AbstractC1650a.m3276b(AbstractC1656c.m3287h(AbstractC1656c.m3285f(C1361i.f4901a, 4, 0.0f, 2), 6), i7 == i4 ? C1574r.f5399c : C1574r.m2986b(0.3f, C1574r.f5399c), AbstractC0004e.f6a), c0741q, 0);
                i7++;
            }
            c0741q.m1476r(false);
            c0741q.m1476r(true);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new InterfaceC3206e(i4, z4, interfaceC1364l, i5) { // from class: F2.f0

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f2371i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f2372j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC1364l f2373k;

                @Override // p211v3.InterfaceC3206e
                /* JADX INFO: renamed from: f */
                public final Object mo63f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM1379Q = C0713d.m1379Q(1);
                    AbstractC0388i.m937i(this.f2371i, this.f2372j, this.f2373k, (C0741q) obj, iM1379Q);
                    return C2246m.f7694a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02de  */
    /* JADX WARN: Code duplicated, block: B:105:0x032a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0335  */
    /* JADX WARN: Code duplicated, block: B:108:0x034b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0350  */
    /* JADX WARN: Code duplicated, block: B:114:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:116:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:118:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:123:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:129:0x0451  */
    /* JADX WARN: Code duplicated, block: B:130:0x0455  */
    /* JADX WARN: Code duplicated, block: B:135:0x0472  */
    /* JADX WARN: Code duplicated, block: B:138:0x0499  */
    /* JADX WARN: Code duplicated, block: B:139:0x049d  */
    /* JADX WARN: Code duplicated, block: B:144:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:147:0x058f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0597  */
    /* JADX WARN: Code duplicated, block: B:154:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:160:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:161:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:166:0x0600  */
    /* JADX WARN: Code duplicated, block: B:169:0x0649  */
    /* JADX WARN: Code duplicated, block: B:93:0x029b  */
    /* JADX WARN: Code duplicated, block: B:96:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:97:0x02c3  */
    /* JADX INFO: renamed from: j */
    public static final void m938j(final boolean z4, C0741q c0741q, final int i4) {
        InterfaceC2542c interfaceC2542c;
        C0724h0 c0724h0;
        C2769e c2769e;
        boolean zM1467i;
        Object objM1438J;
        int i5;
        C0483I c0483i;
        C1654a c1654a;
        int i6;
        float f;
        C1356d c1356d;
        boolean z5;
        boolean z6;
        int i7;
        C2781k c2781k;
        C2769e c2769e2;
        int i8;
        int i9;
        C2781k c2781k2;
        C2769e c2769e3;
        int i10;
        C2781k c2781k3;
        C2769e c2769e4;
        int i11;
        C0741q c0741q2 = c0741q;
        C1356d c1356d2 = C1353a.f4884p;
        c0741q2.m1447T(610305311);
        int i12 = 4;
        int i13 = i4 | (c0741q2.m1466h(z4) ? 4 : 2);
        if ((i13 & 3) == 2 && c0741q2.m1429A()) {
            c0741q2.m1442O();
        } else {
            Context context = (Context) c0741q2.m1470l(AbstractC2915M.f9990b);
            Object objM1438J2 = c0741q2.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J2 == c0702z) {
                objM1438J2 = C0713d.m1369G(Calendar.getInstance(), C0702Z.f2914n);
                c0741q2.m1457b0(objM1438J2);
            }
            InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) objM1438J2;
            Object objM1438J3 = c0741q2.m1438J();
            if (objM1438J3 == c0702z) {
                objM1438J3 = new C0467A(interfaceC0717e0, null);
                c0741q2.m1457b0(objM1438J3);
            }
            C0713d.m1384d(c0741q2, 1000L, (InterfaceC3206e) objM1438J3);
            Object value = interfaceC0717e0.getValue();
            AbstractC3284h.m5897d(value, "<get-value>(...)");
            Calendar calendar = (Calendar) value;
            Object objM1438J4 = c0741q2.m1438J();
            if (objM1438J4 == c0702z) {
                objM1438J4 = Boolean.valueOf(DateFormat.is24HourFormat(context));
                c0741q2.m1457b0(objM1438J4);
            }
            boolean zBooleanValue = ((Boolean) objM1438J4).booleanValue();
            InterfaceC0717e0 interfaceC0717e0M1400t = C0713d.m1400t(AbstractC0505c.f2350b, c0741q2);
            C0870Q c0870q = C0480G0.f2243a;
            InterfaceC0717e0 interfaceC0717e0M1400t2 = C0713d.m1400t(C0480G0.f2244b, c0741q2);
            C0983c c0983c = C0493S.f2306a;
            InterfaceC0717e0 interfaceC0717e0M1400t3 = C0713d.m1400t(C0493S.f2311f, c0741q2);
            InterfaceC0717e0 interfaceC0717e0M1400t4 = C0713d.m1400t(AbstractC0481H.f2247b, c0741q2);
            C0497W c0497w = new C0497W(calendar, zBooleanValue, (C0507d) interfaceC0717e0M1400t.getValue(), (C0482H0) interfaceC0717e0M1400t2.getValue(), ((List) interfaceC0717e0M1400t3.getValue()).size(), ((Configuration) c0741q2.m1470l(AbstractC2915M.f9989a)).orientation == 1);
            Integer numValueOf = Integer.valueOf(((C0507d) interfaceC0717e0M1400t.getValue()).f2353a);
            int i14 = i13 & 14;
            boolean zM1465g = (i14 == 4) | c0741q2.m1465g(interfaceC0717e0M1400t) | c0741q2.m1467i(context);
            Object objM1438J5 = c0741q2.m1438J();
            if (zM1465g || objM1438J5 == c0702z) {
                objM1438J5 = new C0516h0(z4, context, interfaceC0717e0M1400t, null);
                c0741q2.m1457b0(objM1438J5);
            }
            C0713d.m1384d(c0741q2, numValueOf, (InterfaceC3206e) objM1438J5);
            Object objM1438J6 = c0741q2.m1438J();
            if (objM1438J6 == c0702z) {
                int i15 = Calendar.getInstance().get(11);
                objM1438J6 = C0713d.m1367E((i15 >= 22 || i15 < 6) ? 0.45f : 0.08f);
                c0741q2.m1457b0(objM1438J6);
            }
            C0724h0 c0724h1 = (C0724h0) objM1438J6;
            SharedPreferences sharedPreferences = AbstractC1312d.f4761c;
            if (sharedPreferences == null) {
                AbstractC3284h.m5903j("sp");
                throw null;
            }
            int iM6059p = AbstractC3457a.m6059p(sharedPreferences.getInt("last_face", 0), 0, 23);
            Object objM1438J7 = c0741q2.m1438J();
            if (objM1438J7 == c0702z) {
                objM1438J7 = new C0165C(i12);
                c0741q2.m1457b0(objM1438J7);
            }
            InterfaceC3202a interfaceC3202a = (InterfaceC3202a) objM1438J7;
            float f4 = AbstractC3353I.f11323a;
            Object[] objArr = new Object[0];
            C0072s c0072s = C3359d.f11337H;
            boolean zM1462e = c0741q2.m1462e(iM6059p) | c0741q2.m1460d(0.0f);
            Object objM1438J8 = c0741q2.m1438J();
            if (zM1462e || objM1438J8 == c0702z) {
                objM1438J8 = new C3352H(iM6059p, interfaceC3202a);
                c0741q2.m1457b0(objM1438J8);
            }
            C3359d c3359d = (C3359d) m916O(objArr, c0072s, (InterfaceC3202a) objM1438J8, c0741q2, 0, 4);
            c3359d.f11338G.setValue(interfaceC3202a);
            Integer numValueOf2 = Integer.valueOf(c3359d.m5938g());
            boolean zM1465g2 = c0741q2.m1465g(c3359d);
            Object objM1438J9 = c0741q2.m1438J();
            if (zM1465g2 || objM1438J9 == c0702z) {
                objM1438J9 = new C0518i0(c3359d, null);
                c0741q2.m1457b0(objM1438J9);
            }
            C0713d.m1384d(c0741q2, numValueOf2, (InterfaceC3206e) objM1438J9);
            Object objM1438J10 = c0741q2.m1438J();
            if (objM1438J10 == c0702z) {
                objM1438J10 = AbstractC2854d.m5474a();
                c0741q2.m1457b0(objM1438J10);
            }
            C2852c c2852c = (C2852c) objM1438J10;
            Object objM1438J11 = c0741q2.m1438J();
            if (objM1438J11 == c0702z) {
                objM1438J11 = AbstractC2854d.m5474a();
                c0741q2.m1457b0(objM1438J11);
            }
            C2852c c2852c2 = (C2852c) objM1438J11;
            boolean zM1467i2 = c0741q2.m1467i(c2852c) | c0741q2.m1467i(c2852c2);
            Object objM1438J12 = c0741q2.m1438J();
            if (zM1467i2 || objM1438J12 == c0702z) {
                objM1438J12 = new C0522k0(c2852c2, c2852c, null);
                c0741q2.m1457b0(objM1438J12);
            }
            C2246m c2246m = C2246m.f7694a;
            C0713d.m1384d(c0741q2, c2246m, (InterfaceC3206e) objM1438J12);
            int i16 = C1574r.f5404h;
            long j4 = C1574r.f5398b;
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, j4, c1485d);
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean zM1467i3 = (i14 == 4) | c0741q2.m1467i(context);
            Object objM1438J13 = c0741q2.m1438J();
            if (zM1467i3 || objM1438J13 == c0702z) {
                interfaceC2542c = null;
                objM1438J13 = new C0526m0(z4, context, null);
                c0741q2.m1457b0(objM1438J13);
            } else {
                interfaceC2542c = null;
            }
            InterfaceC1364l interfaceC1364lM4717a = AbstractC2399r.m4717a(interfaceC1364lM3276b, boolValueOf, (InterfaceC3206e) objM1438J13);
            Object objM1438J14 = c0741q2.m1438J();
            if (objM1438J14 == c0702z) {
                objM1438J14 = new C0528n0(c0724h1, interfaceC2542c);
                c0741q2.m1457b0(objM1438J14);
            }
            InterfaceC1364l interfaceC1364lM4717a2 = AbstractC2399r.m4717a(interfaceC1364lM4717a, c2246m, (InterfaceC3206e) objM1438J14);
            C1356d c1356d3 = C1353a.f4877i;
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d3);
            int i17 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4717a2);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k4 = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k4);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e5 = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e5);
            C2769e c2769e6 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e6);
            C2769e c2769e7 = C2771f.f9531f;
            if (c0741q2.f2998O) {
                c0724h0 = c0724h1;
            } else {
                c0724h0 = c0724h1;
                if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i17))) {
                }
                c2769e = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e);
                zM1467i = c0741q2.m1467i(c2852c) | c0741q2.m1467i(c2852c2);
                objM1438J = c0741q2.m1438J();
                if (zM1467i || objM1438J == c0702z) {
                    objM1438J = new C0533q(c2852c, 1, c2852c2);
                    c0741q2.m1457b0(objM1438J);
                }
                InterfaceC1364l interfaceC1364lM3282c = AbstractC1656c.m3282c(fillElement, (InterfaceC3204c) objM1438J);
                InterfaceC2658x interfaceC2658xM5830e2 = AbstractC3225l.m5830e(c1356d3);
                i5 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3282c);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k4);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, interfaceC2658xM5830e2, c2769e5);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e6);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i5))) {
                    AbstractC1489d.m2670t(i5, c0741q2, i5, c2769e7);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e);
                C0724h0 c0724h2 = c0724h0;
                AbstractC2360w.m4602a(c3359d, fillElement, null, null, 0.0f, null, null, false, null, null, AbstractC1197g.m2143b(-585668047, new C0473D(c0497w, 1), c0741q2), c0741q, 48);
                c0741q2 = c0741q;
                c0483i = (C0483I) interfaceC0717e0M1400t4.getValue();
                c1654a = C1654a.f5786a;
                if (c0483i == null) {
                    c0741q2.m1446S(-1456341875);
                    c0741q2.m1476r(false);
                    f = 0.0f;
                } else {
                    c0741q2.m1446S(-1456341874);
                    InterfaceC1364l interfaceC1364lMo3279a = c1654a.mo3279a(c1356d2);
                    if (((List) interfaceC0717e0M1400t3.getValue()).isEmpty()) {
                        i6 = 24;
                    } else {
                        i6 = 84;
                    }
                    f = 0.0f;
                    m931c(c0483i, AbstractC1656c.m3286g(interfaceC1364lMo3279a, 0.0f, 0.0f, i6, 7), c0741q2, 0);
                    c0741q2.m1476r(false);
                }
                m936h((List) interfaceC0717e0M1400t3.getValue(), AbstractC1656c.m3286g(c1654a.mo3279a(c1356d2), f, f, 14, 7), c0741q2, 0);
                c0741q2.m1476r(true);
                AbstractC3225l.m5826a(AbstractC1650a.m3276b(fillElement, C1574r.m2986b(c0724h2.m1410g(), j4), c1485d), c0741q2, 0);
                int iM5938g = c3359d.m5938g();
                boolean zM2241g = c3359d.f11297j.m2241g();
                c1356d = C1353a.f4878j;
                m937i(iM5938g, zM2241g, AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 0.0f, 12, 0.0f, 13), c0741q2, 0);
                if (z4) {
                    c0741q2.m1446S(1993391968);
                    InterfaceC1364l interfaceC1364lM3286g = AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 0.0f, 36, 0.0f, 13);
                    C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
                    i7 = c0741q2.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g);
                    c0741q2.m1449V();
                    if (c0741q2.f2998O) {
                        c2781k = c2781k4;
                        c0741q2.m1471m(c2781k);
                    } else {
                        c2781k = c2781k4;
                        c0741q2.m1463e0();
                    }
                    C0713d.m1376N(c0741q2, c3232sM5831a, c2769e5);
                    C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e6);
                    if (c0741q2.f2998O && AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                        c2769e2 = c2769e7;
                    } else {
                        c2769e2 = c2769e7;
                        AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e2);
                    }
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e);
                    long jM2986b = C1574r.m2986b(0.6f, j4);
                    C0003d c0003dM2a = AbstractC0004e.m2a();
                    C1361i c1361i = C1361i.f4901a;
                    InterfaceC1364l interfaceC1364lM3276b2 = AbstractC1650a.m3276b(c1361i, jM2986b, c0003dM2a);
                    float f5 = (float) 0.5d;
                    long j5 = C1574r.f5399c;
                    float f6 = 16;
                    float f7 = 8;
                    InterfaceC1364l interfaceC1364lM3284e = AbstractC1656c.m3284e(AbstractC2360w.m4605d(interfaceC1364lM3276b2, f5, C1574r.m2986b(0.25f, j5), AbstractC0004e.m2a()), f6, f7);
                    InterfaceC2658x interfaceC2658xM5830e3 = AbstractC3225l.m5830e(c1356d3);
                    i8 = c0741q2.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q2.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3284e);
                    c0741q2.m1449V();
                    if (c0741q2.f2998O) {
                        c0741q2.m1471m(c2781k);
                    } else {
                        c0741q2.m1463e0();
                    }
                    C0713d.m1376N(c0741q2, interfaceC2658xM5830e3, c2769e5);
                    C0713d.m1376N(c0741q2, interfaceC0740p0M1472n4, c2769e6);
                    if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                        AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e2);
                    }
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b4, c2769e);
                    C1355c c1355c = C1353a.f4887s;
                    C3216c c3216c = AbstractC3220g.f10938a;
                    C3211B c3211bM5813a = AbstractC3210A.m5813a(c3216c, c1355c, c0741q2, 48);
                    i9 = c0741q2.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n5 = c0741q2.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b5 = AbstractC1365m.m2429b(c0741q2, c1361i);
                    c0741q2.m1449V();
                    if (c0741q2.f2998O) {
                        c0741q2.m1471m(c2781k);
                    } else {
                        c0741q2.m1463e0();
                    }
                    C0713d.m1376N(c0741q2, c3211bM5813a, c2769e5);
                    C0713d.m1376N(c0741q2, interfaceC0740p0M1472n5, c2769e6);
                    if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i9))) {
                        AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e2);
                    }
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b5, c2769e);
                    long jM2986b2 = C1574r.m2986b(0.9f, j5);
                    long jM2390v = AbstractC1312d.m2390v(12);
                    C0065l c0065l = C0065l.f181o;
                    float f8 = (float) 0.2d;
                    c2781k2 = c2781k;
                    c2769e3 = c2769e2;
                    z6 = true;
                    AbstractC0403l.m958a("◀   Swipe left/right to change the nightstand mode type   ▶", null, jM2986b2, jM2390v, null, c0065l, null, AbstractC1312d.m2357C(f8, 4294967296L), 0L, 0, false, 0, 0, null, c0741q, 12782982, 0, 130898);
                    c0741q.m1476r(true);
                    c0741q.m1476r(true);
                    AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, f7));
                    InterfaceC1364l interfaceC1364lM3284e2 = AbstractC1656c.m3284e(AbstractC2360w.m4605d(AbstractC1650a.m3276b(c1361i, C1574r.m2986b(0.6f, j4), AbstractC0004e.m2a()), f5, C1574r.m2986b(0.25f, j5), AbstractC0004e.m2a()), f6, f7);
                    InterfaceC2658x interfaceC2658xM5830e4 = AbstractC3225l.m5830e(c1356d3);
                    i10 = c0741q.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n6 = c0741q.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b6 = AbstractC1365m.m2429b(c0741q, interfaceC1364lM3284e2);
                    c0741q.m1449V();
                    if (c0741q.f2998O) {
                        c2781k3 = c2781k2;
                        c0741q.m1471m(c2781k3);
                    } else {
                        c2781k3 = c2781k2;
                        c0741q.m1463e0();
                    }
                    C0713d.m1376N(c0741q, interfaceC2658xM5830e4, c2769e5);
                    C0713d.m1376N(c0741q, interfaceC0740p0M1472n6, c2769e6);
                    if (c0741q.f2998O && AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i10))) {
                        c2769e4 = c2769e3;
                    } else {
                        c2769e4 = c2769e3;
                        AbstractC1489d.m2670t(i10, c0741q, i10, c2769e4);
                    }
                    C0713d.m1376N(c0741q, interfaceC1364lM2429b6, c2769e);
                    C3211B c3211bM5813a2 = AbstractC3210A.m5813a(c3216c, c1355c, c0741q, 48);
                    i11 = c0741q.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n7 = c0741q.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b7 = AbstractC1365m.m2429b(c0741q, c1361i);
                    c0741q.m1449V();
                    if (c0741q.f2998O) {
                        c0741q.m1471m(c2781k3);
                    } else {
                        c0741q.m1463e0();
                    }
                    C0713d.m1376N(c0741q, c3211bM5813a2, c2769e5);
                    C0713d.m1376N(c0741q, interfaceC0740p0M1472n7, c2769e6);
                    if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i11))) {
                        AbstractC1489d.m2670t(i11, c0741q, i11, c2769e4);
                    }
                    C0713d.m1376N(c0741q, interfaceC1364lM2429b7, c2769e);
                    AbstractC0403l.m958a("▲   Swipe up/down to adjust brightness   ▼", null, C1574r.m2986b(0.9f, j5), AbstractC1312d.m2390v(12), null, c0065l, null, AbstractC1312d.m2357C(f8, 4294967296L), 0L, 0, false, 0, 0, null, c0741q, 12782982, 0, 130898);
                    c0741q2 = c0741q;
                    c0741q2.m1476r(true);
                    c0741q2.m1476r(true);
                    c0741q2.m1476r(true);
                    z5 = false;
                } else {
                    z5 = false;
                    z6 = true;
                    c0741q2.m1446S(1985898121);
                }
                c0741q2.m1476r(z5);
                c0741q2.m1476r(z6);
            }
            AbstractC1489d.m2670t(i17, c0741q2, i17, c2769e7);
            c2769e = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e);
            zM1467i = c0741q2.m1467i(c2852c) | c0741q2.m1467i(c2852c2);
            objM1438J = c0741q2.m1438J();
            if (zM1467i) {
                objM1438J = new C0533q(c2852c, 1, c2852c2);
                c0741q2.m1457b0(objM1438J);
            } else {
                objM1438J = new C0533q(c2852c, 1, c2852c2);
                c0741q2.m1457b0(objM1438J);
            }
            InterfaceC1364l interfaceC1364lM3282c2 = AbstractC1656c.m3282c(fillElement, (InterfaceC3204c) objM1438J);
            InterfaceC2658x interfaceC2658xM5830e5 = AbstractC3225l.m5830e(c1356d3);
            i5 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n8 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b8 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3282c2);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k4);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e5, c2769e5);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n8, c2769e6);
            if (c0741q2.f2998O) {
                AbstractC1489d.m2670t(i5, c0741q2, i5, c2769e7);
            } else {
                AbstractC1489d.m2670t(i5, c0741q2, i5, c2769e7);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b8, c2769e);
            C0724h0 c0724h3 = c0724h0;
            AbstractC2360w.m4602a(c3359d, fillElement, null, null, 0.0f, null, null, false, null, null, AbstractC1197g.m2143b(-585668047, new C0473D(c0497w, 1), c0741q2), c0741q, 48);
            c0741q2 = c0741q;
            c0483i = (C0483I) interfaceC0717e0M1400t4.getValue();
            c1654a = C1654a.f5786a;
            if (c0483i == null) {
                c0741q2.m1446S(-1456341875);
                c0741q2.m1476r(false);
                f = 0.0f;
            } else {
                c0741q2.m1446S(-1456341874);
                InterfaceC1364l interfaceC1364lMo3279a2 = c1654a.mo3279a(c1356d2);
                if (((List) interfaceC0717e0M1400t3.getValue()).isEmpty()) {
                    i6 = 84;
                } else {
                    i6 = 24;
                }
                f = 0.0f;
                m931c(c0483i, AbstractC1656c.m3286g(interfaceC1364lMo3279a2, 0.0f, 0.0f, i6, 7), c0741q2, 0);
                c0741q2.m1476r(false);
            }
            m936h((List) interfaceC0717e0M1400t3.getValue(), AbstractC1656c.m3286g(c1654a.mo3279a(c1356d2), f, f, 14, 7), c0741q2, 0);
            c0741q2.m1476r(true);
            AbstractC3225l.m5826a(AbstractC1650a.m3276b(fillElement, C1574r.m2986b(c0724h3.m1410g(), j4), c1485d), c0741q2, 0);
            int iM5938g2 = c3359d.m5938g();
            boolean zM2241g2 = c3359d.f11297j.m2241g();
            c1356d = C1353a.f4878j;
            m937i(iM5938g2, zM2241g2, AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 0.0f, 12, 0.0f, 13), c0741q2, 0);
            if (z4) {
                c0741q2.m1446S(1993391968);
                InterfaceC1364l interfaceC1364lM3286g2 = AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 0.0f, 36, 0.0f, 13);
                C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
                i7 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n9 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b9 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g2);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c2781k = c2781k4;
                    c0741q2.m1471m(c2781k);
                } else {
                    c2781k = c2781k4;
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3232sM5831a2, c2769e5);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n9, c2769e6);
                if (c0741q2.f2998O) {
                    c2769e2 = c2769e7;
                    AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e2);
                } else {
                    c2769e2 = c2769e7;
                    AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e2);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b9, c2769e);
                long jM2986b3 = C1574r.m2986b(0.6f, j4);
                C0003d c0003dM2a2 = AbstractC0004e.m2a();
                C1361i c1361i2 = C1361i.f4901a;
                InterfaceC1364l interfaceC1364lM3276b3 = AbstractC1650a.m3276b(c1361i2, jM2986b3, c0003dM2a2);
                float f9 = (float) 0.5d;
                long j6 = C1574r.f5399c;
                float f10 = 16;
                float f11 = 8;
                InterfaceC1364l interfaceC1364lM3284e3 = AbstractC1656c.m3284e(AbstractC2360w.m4605d(interfaceC1364lM3276b3, f9, C1574r.m2986b(0.25f, j6), AbstractC0004e.m2a()), f10, f11);
                InterfaceC2658x interfaceC2658xM5830e6 = AbstractC3225l.m5830e(c1356d3);
                i8 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n10 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b10 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3284e3);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, interfaceC2658xM5830e6, c2769e5);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n10, c2769e6);
                if (c0741q2.f2998O) {
                    AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e2);
                } else {
                    AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e2);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b10, c2769e);
                C1355c c1355c2 = C1353a.f4887s;
                C3216c c3216c2 = AbstractC3220g.f10938a;
                C3211B c3211bM5813a3 = AbstractC3210A.m5813a(c3216c2, c1355c2, c0741q2, 48);
                i9 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n11 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b11 = AbstractC1365m.m2429b(c0741q2, c1361i2);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a3, c2769e5);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n11, c2769e6);
                if (c0741q2.f2998O) {
                    AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e2);
                } else {
                    AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e2);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b11, c2769e);
                long jM2986b4 = C1574r.m2986b(0.9f, j6);
                long jM2390v2 = AbstractC1312d.m2390v(12);
                C0065l c0065l2 = C0065l.f181o;
                float f12 = (float) 0.2d;
                c2781k2 = c2781k;
                c2769e3 = c2769e2;
                z6 = true;
                AbstractC0403l.m958a("◀   Swipe left/right to change the nightstand mode type   ▶", null, jM2986b4, jM2390v2, null, c0065l2, null, AbstractC1312d.m2357C(f12, 4294967296L), 0L, 0, false, 0, 0, null, c0741q, 12782982, 0, 130898);
                c0741q.m1476r(true);
                c0741q.m1476r(true);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i2, f11));
                InterfaceC1364l interfaceC1364lM3284e4 = AbstractC1656c.m3284e(AbstractC2360w.m4605d(AbstractC1650a.m3276b(c1361i2, C1574r.m2986b(0.6f, j4), AbstractC0004e.m2a()), f9, C1574r.m2986b(0.25f, j6), AbstractC0004e.m2a()), f10, f11);
                InterfaceC2658x interfaceC2658xM5830e7 = AbstractC3225l.m5830e(c1356d3);
                i10 = c0741q.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n12 = c0741q.m1472n();
                InterfaceC1364l interfaceC1364lM2429b12 = AbstractC1365m.m2429b(c0741q, interfaceC1364lM3284e4);
                c0741q.m1449V();
                if (c0741q.f2998O) {
                    c2781k3 = c2781k2;
                    c0741q.m1471m(c2781k3);
                } else {
                    c2781k3 = c2781k2;
                    c0741q.m1463e0();
                }
                C0713d.m1376N(c0741q, interfaceC2658xM5830e7, c2769e5);
                C0713d.m1376N(c0741q, interfaceC0740p0M1472n12, c2769e6);
                if (c0741q.f2998O) {
                    c2769e4 = c2769e3;
                    AbstractC1489d.m2670t(i10, c0741q, i10, c2769e4);
                } else {
                    c2769e4 = c2769e3;
                    AbstractC1489d.m2670t(i10, c0741q, i10, c2769e4);
                }
                C0713d.m1376N(c0741q, interfaceC1364lM2429b12, c2769e);
                C3211B c3211bM5813a4 = AbstractC3210A.m5813a(c3216c2, c1355c2, c0741q, 48);
                i11 = c0741q.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n13 = c0741q.m1472n();
                InterfaceC1364l interfaceC1364lM2429b13 = AbstractC1365m.m2429b(c0741q, c1361i2);
                c0741q.m1449V();
                if (c0741q.f2998O) {
                    c0741q.m1471m(c2781k3);
                } else {
                    c0741q.m1463e0();
                }
                C0713d.m1376N(c0741q, c3211bM5813a4, c2769e5);
                C0713d.m1376N(c0741q, interfaceC0740p0M1472n13, c2769e6);
                if (c0741q.f2998O) {
                    AbstractC1489d.m2670t(i11, c0741q, i11, c2769e4);
                } else {
                    AbstractC1489d.m2670t(i11, c0741q, i11, c2769e4);
                }
                C0713d.m1376N(c0741q, interfaceC1364lM2429b13, c2769e);
                AbstractC0403l.m958a("▲   Swipe up/down to adjust brightness   ▼", null, C1574r.m2986b(0.9f, j6), AbstractC1312d.m2390v(12), null, c0065l2, null, AbstractC1312d.m2357C(f12, 4294967296L), 0L, 0, false, 0, 0, null, c0741q, 12782982, 0, 130898);
                c0741q2 = c0741q;
                c0741q2.m1476r(true);
                c0741q2.m1476r(true);
                c0741q2.m1476r(true);
                z5 = false;
            } else {
                z5 = false;
                z6 = true;
                c0741q2.m1446S(1985898121);
            }
            c0741q2.m1476r(z5);
            c0741q2.m1476r(z6);
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new InterfaceC3206e(i4, z4) { // from class: F2.c0

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ boolean f2352i;

                {
                    this.f2352i = z4;
                }

                @Override // p211v3.InterfaceC3206e
                /* JADX INFO: renamed from: f */
                public final Object mo63f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM1379Q = C0713d.m1379Q(1);
                    AbstractC0388i.m938j(this.f2352i, (C0741q) obj, iM1379Q);
                    return C2246m.f7694a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: k */
    public static final Object[] m939k(Object[] objArr, int i4, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        AbstractC2348k.m4535q0(objArr, objArr2, 0, i4, 6);
        AbstractC2348k.m4533o0(objArr, objArr2, i4 + 2, i4, objArr.length);
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        return objArr2;
    }

    /* JADX INFO: renamed from: l */
    public static final Object[] m940l(int i4, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        AbstractC2348k.m4535q0(objArr, objArr2, 0, i4, 6);
        AbstractC2348k.m4533o0(objArr, objArr2, i4, i4 + 2, objArr.length);
        return objArr2;
    }

    /* JADX INFO: renamed from: m */
    public static final Object[] m941m(int i4, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC2348k.m4535q0(objArr, objArr2, 0, i4, 6);
        AbstractC2348k.m4533o0(objArr, objArr2, i4, i4 + 1, objArr.length);
        return objArr2;
    }

    /* JADX INFO: renamed from: n */
    public static void m942n(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        AbstractC3284h.m5898e(th, "<this>");
        AbstractC3284h.m5898e(th2, "exception");
        if (th != th2) {
            Integer num = AbstractC3006a.f10331a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = AbstractC2822a.f9625a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static final InterfaceC1364l m943o(InterfaceC1364l interfaceC1364l, float f) {
        return f == 1.0f ? interfaceC1364l : AbstractC1661a.m3298b(interfaceC1364l, 0.0f, 0.0f, f, null, 126971);
    }

    /* JADX INFO: renamed from: p */
    public static Bitmap m944p(Bitmap bitmap, int i4) {
        if (bitmap != null) {
            switch (i4) {
                case 1:
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Matrix matrix = new Matrix();
                    if (i4 == 2 || i4 == 7) {
                        matrix.setScale(-1.0f, 1.0f, width / 2.0f, height / 2.0f);
                    } else {
                        if (i4 != 4 && i4 != 5) {
                            return bitmap;
                        }
                        matrix.setScale(1.0f, -1.0f, width / 2.0f, height / 2.0f);
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                    if (bitmapCreateBitmap != bitmap) {
                        bitmap.recycle();
                    }
                    return bitmapCreateBitmap;
                default:
                    Log.e("ImageUtils", "Unknown EXIF orientation: " + i4);
                    return bitmap;
            }
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: q */
    public static void m945q(Context context, InterfaceC2134b interfaceC2134b) throws Exception {
        Rect rect;
        AbstractC1594L c1592j;
        C1603V c1603vMo3012b;
        Activity activityM953y = m953y(context);
        if (activityM953y != null) {
            InterfaceC0845m.f3287a.getClass();
            int i4 = C0846n.f3288b;
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 30) {
                rect = ((WindowManager) activityM953y.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
                AbstractC3284h.m5897d(rect, "wm.maximumWindowMetrics.bounds");
            } else {
                Object systemService = activityM953y.getSystemService("window");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                AbstractC3284h.m5897d(defaultDisplay, "display");
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i5 < 30) {
                if (i5 >= 30) {
                    c1592j = new C1593K();
                } else {
                    c1592j = i5 >= 29 ? new C1592J() : new C1591I();
                }
                c1603vMo3012b = c1592j.mo3012b();
                AbstractC3284h.m5897d(c1603vMo3012b, "{\n            WindowInse…ilder().build()\n        }");
            } else {
                if (i5 < 30) {
                    throw new Exception("Incompatible SDK version");
                }
                c1603vMo3012b = C1076a.f3989a.m1948a(activityM953y);
            }
            int i6 = rect.left;
            int i7 = rect.top;
            int i8 = rect.right;
            int i9 = rect.bottom;
            if (i6 > i8) {
                throw new IllegalArgumentException(AbstractC0025a.m45g(i6, i8, "Left must be less than or equal to right, left: ", ", right: ").toString());
            }
            if (i7 > i9) {
                throw new IllegalArgumentException(AbstractC0025a.m45g(i7, i9, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
            }
            AbstractC3284h.m5898e(c1603vMo3012b, "_windowInsetsCompat");
            ((C1234c) interfaceC2134b).f4510a.updateDisplayMetrics(0, new Rect(i6, i7, i8, i9).width(), new Rect(i6, i7, i8, i9).height(), context.getResources().getDisplayMetrics().density);
        }
    }

    /* JADX INFO: renamed from: r */
    public static final int m946r(float f) {
        return Math.round((float) Math.ceil(f));
    }

    /* JADX INFO: renamed from: s */
    public static void m947s(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m948t(InterfaceC3204c interfaceC3204c, C2055a c2055a) {
        interfaceC3204c.mo64h(new C2242i(AbstractC3457a.m6062s(c2055a)));
    }

    /* JADX INFO: renamed from: u */
    public static final String m949u(Calendar calendar) {
        AbstractC3284h.m5898e(calendar, "<this>");
        String str = new SimpleDateFormat("EEE, MMM d", Locale.getDefault()).format(calendar.getTime());
        AbstractC3284h.m5897d(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: v */
    public static final String m950v(Calendar calendar) {
        String str = new SimpleDateFormat("EEEE, MMMM d", Locale.getDefault()).format(calendar.getTime());
        AbstractC3284h.m5897d(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: w */
    public static String m951w(C1703g c1703g) {
        StringBuilder sb = new StringBuilder(c1703g.size());
        for (int i4 = 0; i4 < c1703g.size(); i4++) {
            byte bMo3424b = c1703g.mo3424b(i4);
            if (bMo3424b == 34) {
                sb.append("\\\"");
            } else if (bMo3424b == 39) {
                sb.append("\\'");
            } else if (bMo3424b != 92) {
                switch (bMo3424b) {
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo3424b < 32 || bMo3424b > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo3424b >>> 6) & 3) + 48));
                            sb.append((char) (((bMo3424b >>> 3) & 7) + 48));
                            sb.append((char) ((bMo3424b & 7) + 48));
                        } else {
                            sb.append((char) bMo3424b);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: x */
    public static final String m952x(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    /* JADX INFO: renamed from: y */
    public static Activity m953y(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m953y(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static final String m954z(Calendar calendar, boolean z4) {
        int i4;
        AbstractC3284h.m5898e(calendar, "<this>");
        if (z4) {
            i4 = calendar.get(11);
        } else {
            i4 = calendar.get(10);
            if (i4 == 0) {
                i4 = 12;
            }
        }
        return String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1));
    }
}
