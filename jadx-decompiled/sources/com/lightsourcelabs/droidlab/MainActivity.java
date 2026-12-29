package com.lightsourcelabs.droidlab;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.ambient.StandByActivity;
import com.lightsourcelabs.droidlab.kineticglass.KineticGlassWallpaperService;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p005B.AbstractC0025a;
import p009B3.C0044d;
import p013C2.C0089O;
import p013C2.C0090P;
import p013C2.C0091Q;
import p013C2.C0105c0;
import p013C2.C0110f;
import p013C2.C0112g;
import p013C2.RunnableC0075A;
import p013C2.RunnableC0077C;
import p013C2.RunnableC0079E;
import p013C2.RunnableC0080F;
import p013C2.RunnableC0083I;
import p013C2.RunnableC0088N;
import p013C2.RunnableC0108e;
import p018D2.AbstractC0196J2;
import p018D2.AbstractC0225R0;
import p018D2.AbstractC0262a1;
import p018D2.AbstractC0363v2;
import p018D2.AbstractC0370x1;
import p018D2.C0171D1;
import p018D2.C0203L1;
import p018D2.C0205M;
import p018D2.C0230S1;
import p018D2.C0231S2;
import p018D2.C0244W;
import p018D2.C0246W1;
import p018D2.C0260a;
import p018D2.C0279d3;
import p018D2.C0281e0;
import p018D2.C0291g0;
import p018D2.C0321m0;
import p018D2.C0337p1;
import p018D2.C0339p3;
import p018D2.C0340q;
import p018D2.C0343q2;
import p018D2.C0346r1;
import p018D2.C0357u0;
import p018D2.C0376z;
import p018D2.C0377z0;
import p018D2.ComponentCallbacks2C0314k3;
import p018D2.RunnableC0177F;
import p018D2.RunnableC0215O1;
import p018D2.RunnableC0235T2;
import p018D2.RunnableC0356u;
import p019D3.AbstractC0388i;
import p024E3.AbstractC0431a;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0438h;
import p024E3.AbstractC0444n;
import p033G2.C0646o;
import p033G2.RunnableC0642k;
import p042I2.C0847a;
import p056L2.AbstractC1033f;
import p069O2.AbstractActivityC1166c;
import p080R0.AbstractC1312d;
import p089T1.ExecutorC1392p;
import p090T2.C1395b;
import p103Y.C1476r;
import p106Y2.C1497l;
import p110Z2.C1522a;
import p110Z2.C1529h;
import p110Z2.C1530i;
import p111a.AbstractC1541a;
import p141g2.C2129a;
import p141g2.C2132d;
import p146h2.C2148g;
import p151i2.C2227e;
import p151i2.InterfaceC2224b;
import p152i3.C2239f;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p156j3.C2357t;
import p156j3.C2358u;
import p159k1.C2412i;
import p167m.C2528a;
import p183p2.AbstractC2686a;
import p193r2.C3000a;
import p203t3.AbstractC3159b;
import p216w3.AbstractC3284h;
import p220x2.AbstractC3338c;
import p220x2.C3339d;
import p226y3.AbstractC3457a;
import p231z3.AbstractC3497a;
import p231z3.AbstractC3500d;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends AbstractActivityC1166c {

    /* JADX INFO: renamed from: T */
    public static MainActivity f6823T;

    /* JADX INFO: renamed from: U */
    public static boolean f6824U;

    /* JADX INFO: renamed from: V */
    public static boolean f6825V;

    /* JADX INFO: renamed from: W */
    public static String f6826W;

    /* JADX INFO: renamed from: X */
    public static boolean f6827X;

    /* JADX INFO: renamed from: Y */
    public static String f6828Y;

    /* JADX INFO: renamed from: Z */
    public static int f6829Z;

    /* JADX INFO: renamed from: B */
    public C1497l f6831B;

    /* JADX INFO: renamed from: D */
    public C1497l f6833D;

    /* JADX INFO: renamed from: E */
    public C1497l f6834E;

    /* JADX INFO: renamed from: F */
    public boolean f6835F;

    /* JADX INFO: renamed from: O */
    public C1497l f6844O;

    /* JADX INFO: renamed from: P */
    public int f6845P;

    /* JADX INFO: renamed from: p */
    public volatile List f6851p;

    /* JADX INFO: renamed from: t */
    public C1529h f6855t;

    /* JADX INFO: renamed from: u */
    public C1529h f6856u;

    /* JADX INFO: renamed from: v */
    public C1497l f6857v;

    /* JADX INFO: renamed from: w */
    public C1530i f6858w;

    /* JADX INFO: renamed from: x */
    public C1497l f6859x;

    /* JADX INFO: renamed from: y */
    public C1497l f6860y;

    /* JADX INFO: renamed from: z */
    public C1497l f6861z;

    /* JADX INFO: renamed from: n */
    public final ExecutorService f6849n = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: o */
    public final LruCache f6850o = new LruCache(250);

    /* JADX INFO: renamed from: q */
    public final String f6852q = "com.lightsourcelabs.droidlab/control";

    /* JADX INFO: renamed from: r */
    public final String f6853r = "com.lightsourcelabs.droidlab/sensor_stream";

    /* JADX INFO: renamed from: s */
    public final String f6854s = "com.lightsourcelabs.droidlab/tap_events";

    /* JADX INFO: renamed from: A */
    public int f6830A = 1;

    /* JADX INFO: renamed from: C */
    public int f6832C = 1;

    /* JADX INFO: renamed from: G */
    public final int f6836G = 1002;

    /* JADX INFO: renamed from: H */
    public final int f6837H = 1003;

    /* JADX INFO: renamed from: I */
    public final int f6838I = 1004;

    /* JADX INFO: renamed from: J */
    public final int f6839J = 1005;

    /* JADX INFO: renamed from: K */
    public final int f6840K = 1006;

    /* JADX INFO: renamed from: L */
    public final int f6841L = 1007;

    /* JADX INFO: renamed from: M */
    public final int f6842M = 1008;

    /* JADX INFO: renamed from: N */
    public final int f6843N = 1009;

    /* JADX INFO: renamed from: Q */
    public String f6846Q = "";

    /* JADX INFO: renamed from: R */
    public String f6847R = "";

    /* JADX INFO: renamed from: S */
    public String f6848S = "";

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:1122:0x1baf  */
    /* JADX WARN: Code duplicated, block: B:1123:0x1bb2  */
    /* JADX WARN: Code duplicated, block: B:1861:0x2ac0  */
    /* JADX WARN: Code duplicated, block: B:33:0x0146  */
    /* JADX WARN: Code duplicated, block: B:576:0x0e43  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX INFO: renamed from: k */
    public static final void m4120k(final MainActivity mainActivity, C1522a c1522a, final C1497l c1497l) {
        boolean z4;
        String str;
        String str2;
        String str3;
        boolean zM801m;
        C0340q c0340q;
        Long lValueOf;
        boolean zCanWrite;
        C0171D1 c0171d1M4101g;
        C0340q c0340q2;
        MainActivity mainActivity2;
        AppWidgetHost appWidgetHost;
        String str4;
        boolean zM826y;
        boolean z5;
        C0340q c0340q3;
        int i4;
        C1497l c1497l2;
        Iterator it;
        String str5;
        String str6;
        C0340q c0340q4;
        boolean z6;
        long jCurrentTimeMillis;
        C2148g c2148g = C0203L1.f644j;
        C2358u c2358u = C2358u.f8137i;
        AbstractC3284h.m5898e(c1522a, "call");
        String str7 = (String) c1522a.f5312j;
        if (str7 != null) {
            String str8 = "feature_";
            String str9 = "feature_config_";
            switch (str7.hashCode()) {
                case -2083282955:
                    if (str7.equals("launchBrowser")) {
                        String str10 = (String) c1522a.m2747A("url");
                        if (str10 == null) {
                            c1497l.m2707a("MISSING_ARGUMENT", "url is required", null);
                            return;
                        }
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str10));
                            intent.addFlags(268435456);
                            mainActivity.startActivity(intent);
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e2) {
                            c1497l.m2707a("BROWSER_FAILED", e2.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case -2060334365:
                    if (str7.equals("openPlayStore")) {
                        String str11 = (String) c1522a.m2747A("package");
                        if (str11 == null) {
                            str11 = "com.lightsourcelabs.calmscreen";
                        }
                        try {
                            try {
                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=".concat(str11)));
                                intent2.addFlags(268435456);
                                mainActivity.startActivity(intent2);
                                c1497l.m2709d(Boolean.TRUE);
                                return;
                            } catch (Exception e4) {
                                c1497l.m2707a("ERROR", "Failed to open Play Store: " + e4.getMessage(), null);
                                return;
                            }
                        } catch (ActivityNotFoundException unused) {
                            Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=".concat(str11)));
                            intent3.addFlags(268435456);
                            mainActivity.startActivity(intent3);
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        }
                    }
                    break;
                case -2055879871:
                    if (str7.equals("getNightstandWallpaperPreviewImage")) {
                        Boolean bool = (Boolean) c1522a.m2747A("isPortrait");
                        final File fileM5184P = AbstractC2686a.m5184P(mainActivity, bool != null ? bool.booleanValue() : false, true);
                        if (!fileM5184P.isFile()) {
                            c1497l.m2709d(null);
                            return;
                        } else {
                            final int i5 = 3;
                            mainActivity.f6849n.execute(new Runnable() { // from class: C2.M
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i6 = i5;
                                    final int i7 = 4;
                                    final C1497l c1497l3 = c1497l;
                                    MainActivity mainActivity3 = mainActivity;
                                    File file = fileM5184P;
                                    switch (i6) {
                                        case 0:
                                            MainActivity mainActivity4 = MainActivity.f6823T;
                                            final int i8 = 0;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file), i8));
                                            } catch (Exception e5) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i9 = i8;
                                                        Exception exc = e5;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i9) {
                                                            case 0:
                                                                MainActivity mainActivity5 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity6 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity7 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity8 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case 1:
                                            MainActivity mainActivity5 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file), 6));
                                            } catch (Exception e6) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i9 = i7;
                                                        Exception exc = e6;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i9) {
                                                            case 0:
                                                                MainActivity mainActivity6 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity7 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity8 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                            final int i9 = 1;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file), i9));
                                            } catch (Exception e7) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i10 = i9;
                                                        Exception exc = e7;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i10) {
                                                            case 0:
                                                                MainActivity mainActivity7 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity8 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file), 5));
                                            } catch (Exception e8) {
                                                final int i10 = 3;
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i11 = i10;
                                                        Exception exc = e8;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i11) {
                                                            case 0:
                                                                MainActivity mainActivity8 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        default:
                                            MainActivity mainActivity8 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file), i7));
                                            } catch (Exception e9) {
                                                final int i11 = 2;
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i12 = i11;
                                                        Exception exc = e9;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i12) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    }
                    break;
                case -1986434796:
                    if (str7.equals("isServiceRunning")) {
                        c1497l.m2709d(Boolean.valueOf(mainActivity.m4129t()));
                        return;
                    }
                    break;
                case -1971837123:
                    if (str7.equals("getDeviceManufacturer")) {
                        c1497l.m2709d(Build.MANUFACTURER);
                        return;
                    }
                    break;
                case -1967545044:
                    if (str7.equals("getFloatWidgetStates")) {
                        AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
                        c1497l.m2709d(C0337p1.m772t(mainActivity));
                        return;
                    }
                    break;
                case -1936880468:
                    if (str7.equals("pickSideDeckBackgroundImage")) {
                        if (mainActivity.f6861z != null) {
                            c1497l.m2707a("PICK_IN_PROGRESS", "An image picker is already open.", null);
                            return;
                        }
                        mainActivity.f6861z = c1497l;
                        Integer num = (Integer) c1522a.m2747A("profileId");
                        mainActivity.f6830A = num != null ? num.intValue() : 1;
                        try {
                            Intent intent4 = new Intent("android.intent.action.OPEN_DOCUMENT");
                            intent4.addCategory("android.intent.category.OPENABLE");
                            intent4.setType("image/*");
                            intent4.addFlags(65);
                            mainActivity.startActivityForResult(intent4, mainActivity.f6838I);
                            return;
                        } catch (Exception e5) {
                            mainActivity.f6861z = null;
                            c1497l.m2707a("IMAGE_PICKER_FAILED", e5.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case -1798732718:
                    if (str7.equals("restoreFloatWidget")) {
                        String str12 = (String) c1522a.m2747A("widgetId");
                        String str13 = str12 == null ? "" : str12;
                        AppWidgetHost appWidgetHost3 = C0337p1.f1581a;
                        C0337p1.m744K(mainActivity, str13);
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -1796117143:
                    if (str7.equals("checkBubblesAllowed")) {
                        AbstractC3284h.m5898e(mainActivity, "context");
                        int i6 = Build.VERSION.SDK_INT;
                        if (i6 < 30) {
                            z4 = false;
                        } else {
                            Object systemService = mainActivity.getSystemService("notification");
                            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                            if (notificationManager != null && ((i6 < 33 || AbstractC2686a.m5197l(mainActivity, "android.permission.POST_NOTIFICATIONS") == 0) && notificationManager.areBubblesAllowed())) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        c1497l.m2709d(Boolean.valueOf(z4));
                        return;
                    }
                    break;
                case -1776544943:
                    if (str7.equals("copyClipboardEntry")) {
                        String str14 = (String) c1522a.m2747A("text");
                        String str15 = str14 == null ? "" : str14;
                        Object obj = C0291g0.f1161p;
                        C2148g.m4355j(mainActivity, str15);
                        Toast.makeText(mainActivity, R.string.clipboard_copied, 0).show();
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -1776137312:
                    if (str7.equals("syncStudioRoutines")) {
                        String str16 = (String) c1522a.m2747A("routinesJson");
                        mainActivity.getSharedPreferences("droidlab_prefs", 0).edit().putString("droidlab_studio_routines", str16 == null ? "" : str16).apply();
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -1724634776:
                    if (str7.equals("removeActionOrbBackgroundImage")) {
                        Integer num2 = (Integer) c1522a.m2747A("profileId");
                        c1497l.m2709d(Boolean.valueOf(AbstractC1541a.m2810P(mainActivity, num2 != null ? num2.intValue() : 1)));
                        return;
                    }
                    break;
                case -1707861426:
                    if (str7.equals("getShortcutApps")) {
                        final int i7 = 3;
                        mainActivity.f6849n.execute(new Runnable(mainActivity) { // from class: C2.J

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ MainActivity f235j;

                            {
                                this.f235j = mainActivity;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte[] byteArray;
                                String str17;
                                String string;
                                String str18;
                                String str19;
                                String string2;
                                Object obj2;
                                PackageManager packageManager;
                                int i8 = i7;
                                final C1497l c1497l3 = c1497l;
                                MainActivity mainActivity3 = this.f235j;
                                int i9 = 0;
                                switch (i8) {
                                    case 0:
                                        MainActivity mainActivity4 = MainActivity.f6823T;
                                        try {
                                            final List listM4123n = mainActivity3.m4123n();
                                            final int i10 = 1;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.W
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i11 = i10;
                                                    List list = listM4123n;
                                                    C1497l c1497l4 = c1497l3;
                                                    switch (i11) {
                                                        case 0:
                                                            MainActivity mainActivity5 = MainActivity.f6823T;
                                                            c1497l4.m2709d(list);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                                            c1497l4.m2709d(list);
                                                            break;
                                                    }
                                                }
                                            });
                                        } catch (Throwable th) {
                                            Log.e("DroidLab.MainActivity", "Failed in getInstalledApps", th);
                                            final int i11 = 1;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.X
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i12 = i11;
                                                    C2357t c2357t = C2357t.f8136i;
                                                    C1497l c1497l4 = c1497l3;
                                                    switch (i12) {
                                                        case 0:
                                                            MainActivity mainActivity5 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        break;
                                    case 1:
                                        MainActivity mainActivity5 = MainActivity.f6823T;
                                        try {
                                            mainActivity3.runOnUiThread(new RunnableC0094U(c1497l3, mainActivity3.m4122m(), 2));
                                        } catch (Throwable th2) {
                                            Log.e("DroidLab.MainActivity", "Failed in getAudioDevices", th2);
                                            final int i12 = 0;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.X
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i13 = i12;
                                                    C2357t c2357t = C2357t.f8136i;
                                                    C1497l c1497l4 = c1497l3;
                                                    switch (i13) {
                                                        case 0:
                                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        break;
                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                        MainActivity mainActivity6 = MainActivity.f6823T;
                                        Context context = C0346r1.f1742d.m4369x(mainActivity3).f1745a;
                                        PackageManager packageManager2 = context.getPackageManager();
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        for (Intent intent5 : C0346r1.f1744f) {
                                            try {
                                                List<ResolveInfo> listQueryIntentActivities = packageManager2.queryIntentActivities(intent5, 128);
                                                AbstractC3284h.m5897d(listQueryIntentActivities, "queryIntentActivities(...)");
                                                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                                                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                                                    if (activityInfo != null && (str17 = activityInfo.packageName) != null && !str17.equals(context.getPackageName())) {
                                                        try {
                                                            string = resolveInfo.loadLabel(packageManager2).toString();
                                                        } catch (Exception unused2) {
                                                            string = str17;
                                                        }
                                                        if (linkedHashMap.containsKey(str17)) {
                                                            continue;
                                                        } else {
                                                            linkedHashMap.put(str17, string);
                                                        }
                                                    }
                                                }
                                            } catch (Exception e6) {
                                                Log.w("DroidLab.IconPack", "Error querying intent: " + intent5.getAction(), e6);
                                            }
                                            break;
                                        }
                                        ArrayList arrayList = new ArrayList();
                                        for (Map.Entry entry : AbstractC2349l.m4557c0(linkedHashMap.entrySet(), new C0281e0(1))) {
                                            String str20 = (String) entry.getKey();
                                            String str21 = (String) entry.getValue();
                                            try {
                                                Drawable applicationIcon = context.getPackageManager().getApplicationIcon(str20);
                                                AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
                                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
                                                AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
                                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                                if (applicationIcon instanceof AdaptiveIconDrawable) {
                                                    Drawable background = ((AdaptiveIconDrawable) applicationIcon).getBackground();
                                                    if (background != null) {
                                                        background.setBounds(0, 0, 96, 96);
                                                        background.draw(canvas);
                                                    }
                                                    Drawable foreground = ((AdaptiveIconDrawable) applicationIcon).getForeground();
                                                    if (foreground != null) {
                                                        foreground.setBounds(0, 0, 96, 96);
                                                        foreground.draw(canvas);
                                                    }
                                                } else {
                                                    applicationIcon.setBounds(0, 0, 96, 96);
                                                    applicationIcon.draw(canvas);
                                                }
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                                byteArray = byteArrayOutputStream.toByteArray();
                                            } catch (Exception unused3) {
                                                byteArray = null;
                                            }
                                            LinkedHashMap linkedHashMapM4615n = AbstractC2360w.m4615n(new C2239f("packageName", str20), new C2239f("name", str21));
                                            if (byteArray != null) {
                                                linkedHashMapM4615n.put("icon", byteArray);
                                            }
                                            arrayList.add(linkedHashMapM4615n);
                                        }
                                        mainActivity3.runOnUiThread(new RunnableC0094U(c1497l3, arrayList, 0));
                                        break;
                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                        MainActivity mainActivity7 = MainActivity.f6823T;
                                        mainActivity3.getClass();
                                        ArrayList arrayList2 = new ArrayList();
                                        try {
                                            PackageManager packageManager3 = mainActivity3.getPackageManager();
                                            List<ResolveInfo> listQueryIntentActivities2 = packageManager3.queryIntentActivities(new Intent("android.intent.action.CREATE_SHORTCUT"), 0);
                                            AbstractC3284h.m5897d(listQueryIntentActivities2, "queryIntentActivities(...)");
                                            for (ResolveInfo resolveInfo2 : listQueryIntentActivities2) {
                                                ActivityInfo activityInfo2 = resolveInfo2.activityInfo;
                                                if (activityInfo2 != null && (str18 = activityInfo2.packageName) != null && (str19 = activityInfo2.name) != null) {
                                                    try {
                                                        string2 = resolveInfo2.loadLabel(packageManager3).toString();
                                                    } catch (Throwable unused4) {
                                                        string2 = resolveInfo2.activityInfo.loadLabel(packageManager3).toString();
                                                    }
                                                    arrayList2.add(AbstractC2360w.m4614m(new C2239f("name", string2), new C2239f("package", str18), new C2239f("class", str19)));
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            Log.e("DroidLab.MainActivity", "Failed to query shortcut apps", th3);
                                        }
                                        final List listM4557c0 = AbstractC2349l.m4557c0(arrayList2, new C0110f(3));
                                        final int i13 = 0;
                                        mainActivity3.runOnUiThread(new Runnable() { // from class: C2.W
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i14 = i13;
                                                List list = listM4557c0;
                                                C1497l c1497l4 = c1497l3;
                                                switch (i14) {
                                                    case 0:
                                                        MainActivity mainActivity8 = MainActivity.f6823T;
                                                        c1497l4.m2709d(list);
                                                        break;
                                                    default:
                                                        MainActivity mainActivity9 = MainActivity.f6823T;
                                                        c1497l4.m2709d(list);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        MainActivity mainActivity8 = MainActivity.f6823T;
                                        AppWidgetHost appWidgetHost4 = C0337p1.f1581a;
                                        AbstractC3284h.m5898e(mainActivity3, "context");
                                        List<AppWidgetProviderInfo> installedProviders = AppWidgetManager.getInstance(mainActivity3).getInstalledProviders();
                                        if (installedProviders == null) {
                                            obj2 = C2357t.f8136i;
                                        } else {
                                            PackageManager packageManager4 = mainActivity3.getPackageManager();
                                            ArrayList arrayList3 = new ArrayList();
                                            for (AppWidgetProviderInfo appWidgetProviderInfo : installedProviders) {
                                                try {
                                                    String packageName = appWidgetProviderInfo.provider.getPackageName();
                                                    AbstractC3284h.m5897d(packageName, "getPackageName(...)");
                                                    String className = appWidgetProviderInfo.provider.getClassName();
                                                    AbstractC3284h.m5897d(className, "getClassName(...)");
                                                    String strLoadLabel = appWidgetProviderInfo.loadLabel(packageManager4);
                                                    if (strLoadLabel == null) {
                                                        strLoadLabel = packageName;
                                                    }
                                                    ApplicationInfo applicationInfo = packageManager4.getApplicationInfo(packageName, i9);
                                                    AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
                                                    packageManager = packageManager4;
                                                    try {
                                                        arrayList3.add(AbstractC2360w.m4614m(new C2239f("packageName", packageName), new C2239f("providerPackage", packageName), new C2239f("className", className), new C2239f("providerClass", className), new C2239f("label", strLoadLabel.toString()), new C2239f("appName", packageManager4.getApplicationLabel(applicationInfo).toString()), new C2239f("minWidthDp", Integer.valueOf(appWidgetProviderInfo.minWidth)), new C2239f("minHeightDp", Integer.valueOf(appWidgetProviderInfo.minHeight)), new C2239f("hasConfigureActivity", Boolean.valueOf(appWidgetProviderInfo.configure != null ? 1 : i9))));
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        Log.w("FloatWidgetManager", "Skipping provider " + appWidgetProviderInfo.provider + ": " + e.getMessage());
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    packageManager = packageManager4;
                                                }
                                                packageManager4 = packageManager;
                                                i9 = 0;
                                            }
                                            obj2 = arrayList3;
                                        }
                                        mainActivity3.runOnUiThread(new RunnableC0095V(c1497l3, 0, obj2));
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    break;
                case -1707635627:
                    if (str7.equals("getShortcutIcon")) {
                        String str17 = (String) c1522a.m2747A("package");
                        String str18 = str17 == null ? "" : str17;
                        String str19 = (String) c1522a.m2747A("class");
                        mainActivity.f6849n.execute(new RunnableC0088N(mainActivity, str18, str19 == null ? "" : str19, c1497l, 0));
                        return;
                    }
                    break;
                case -1705306695:
                    if (str7.equals("getBlockstoreTrialTime")) {
                        C3000a c3000a = new C3000a(mainActivity, C3000a.f10322i, InterfaceC2224b.f7667a, C2227e.f7669b);
                        new ArrayList();
                        C1395b c1395bM5698c = c3000a.m5698c(new C2129a(AbstractC2350m.m4591t("com.lightsourcelabs.droidlab.trial_start_time"), false));
                        int i8 = 1;
                        C0090P c0090p = new C0090P(i8, new C0089O(c1497l, i8));
                        c1395bM5698c.getClass();
                        ExecutorC1392p executorC1392p = AbstractC3338c.f11267a;
                        ((C1476r) c1395bM5698c.f4992c).m2610f(new C3339d(executorC1392p, c0090p));
                        c1395bM5698c.m2467f();
                        ((C1476r) c1395bM5698c.f4992c).m2610f(new C3339d(executorC1392p, new C0091Q(c1497l, 1)));
                        c1395bM5698c.m2467f();
                        return;
                    }
                    break;
                case -1698748809:
                    if (str7.equals("getSideDeckBackgroundPreviewImage")) {
                        Integer num3 = (Integer) c1522a.m2747A("profileId");
                        int iIntValue = num3 != null ? num3.intValue() : 1;
                        AbstractC3284h.m5898e(mainActivity, "context");
                        final File file = new File(mainActivity.getFilesDir(), iIntValue <= 1 ? "side_deck_background.jpg" : AbstractC0025a.m46h(iIntValue, "side_deck_background_profile_", ".jpg"));
                        if (!file.isFile()) {
                            c1497l.m2709d(null);
                            return;
                        } else {
                            final int i9 = 2;
                            mainActivity.f6849n.execute(new Runnable() { // from class: C2.M
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10 = i9;
                                    final int i11 = 4;
                                    final C1497l c1497l3 = c1497l;
                                    MainActivity mainActivity3 = mainActivity;
                                    File file2 = file;
                                    switch (i10) {
                                        case 0:
                                            MainActivity mainActivity4 = MainActivity.f6823T;
                                            final int i12 = 0;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file2), i12));
                                            } catch (Exception e6) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i13 = i12;
                                                        Exception exc = e6;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i13) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case 1:
                                            MainActivity mainActivity5 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file2), 6));
                                            } catch (Exception e7) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i13 = i11;
                                                        Exception exc = e7;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i13) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                            final int i13 = 1;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file2), i13));
                                            } catch (Exception e8) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i14 = i13;
                                                        Exception exc = e8;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i14) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file2), 5));
                                            } catch (Exception e9) {
                                                final int i14 = 3;
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i15 = i14;
                                                        Exception exc = e9;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i15) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        default:
                                            MainActivity mainActivity8 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file2), i11));
                                            } catch (Exception e10) {
                                                final int i15 = 2;
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i16 = i15;
                                                        Exception exc = e10;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i16) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    }
                    break;
                case -1599099627:
                    if (str7.equals("deleteFloatWidget")) {
                        String str20 = (String) c1522a.m2747A("widgetId");
                        String str21 = str20 == null ? "" : str20;
                        AppWidgetHost appWidgetHost4 = C0337p1.f1581a;
                        C0337p1.m758f(mainActivity, str21);
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -1469669864:
                    if (str7.equals("stopSideDeckBackgroundPreview")) {
                        C0343q2 c0343q2 = C0343q2.f1666w;
                        if (c0343q2 != null && c0343q2.f1673g) {
                            c0343q2.f1673g = false;
                            c0343q2.f1687u = null;
                            c0343q2.f1674h = null;
                            c0343q2.f1675i = null;
                            c0343q2.f1676j = null;
                            c0343q2.m810b(true);
                            c0343q2.m819r();
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -1394770763:
                    if (str7.equals("sendSupportEmail")) {
                        Boolean bool2 = (Boolean) c1522a.m2747A("isBug");
                        boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
                        Boolean bool3 = (Boolean) c1522a.m2747A("isPriority");
                        boolean zBooleanValue2 = bool3 != null ? bool3.booleanValue() : false;
                        String str22 = (String) c1522a.m2747A("subject");
                        try {
                            if (str22 != null) {
                                str = str22 + " " + Build.MANUFACTURER + " " + Build.MODEL + " (Android " + Build.VERSION.RELEASE + ")";
                            } else if (zBooleanValue2) {
                                str = "[DroidLab Priority Support] " + Build.MANUFACTURER + " " + Build.MODEL + " (Android " + Build.VERSION.RELEASE + ")";
                            } else if (zBooleanValue) {
                                str = "[DroidLab Bug Report] " + Build.MANUFACTURER + " " + Build.MODEL + " (Android " + Build.VERSION.RELEASE + ")";
                            } else {
                                str = "[DroidLab Feedback] " + Build.MANUFACTURER + " " + Build.MODEL + " (Android " + Build.VERSION.RELEASE + ")";
                            }
                            try {
                                str2 = mainActivity.getPackageManager().getPackageInfo(mainActivity.getPackageName(), 0).versionName;
                                break;
                            } catch (Exception unused2) {
                                str2 = "Unknown";
                            }
                            if (zBooleanValue2) {
                                C0044d c0044d = new C0044d();
                                AbstractC3497a abstractC3497a = AbstractC3500d.f11821i;
                                str3 = "Priority Support Ticket Token: DL-SUPPORT-" + AbstractC3457a.m6016K(c0044d) + "\n";
                            } else {
                                str3 = "";
                            }
                            String strM1028V = AbstractC0438h.m1028V("\n                            " + str3 + "\n                            \n                            ---\n                            Device Details (Do not modify):\n                            Manufacturer: " + Build.MANUFACTURER + "\n                            Model: " + Build.MODEL + "\n                            Product: " + Build.PRODUCT + "\n                            Hardware: " + Build.HARDWARE + "\n                            Android Version: " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\n                            App Version: " + str2 + "\n                        ");
                            Intent intent5 = new Intent("android.intent.action.SENDTO");
                            intent5.setData(Uri.parse("mailto:"));
                            intent5.putExtra("android.intent.extra.EMAIL", new String[]{"lightsourcelabs.dev@zohomail.com"});
                            intent5.putExtra("android.intent.extra.SUBJECT", str);
                            intent5.putExtra("android.intent.extra.TEXT", strM1028V);
                            intent5.addFlags(268435456);
                            mainActivity.startActivity(intent5);
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e6) {
                            c1497l.m2707a("EMAIL_FAILED", e6.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case -1317138730:
                    if (str7.equals("dismissFloatWidget")) {
                        String str23 = (String) c1522a.m2747A("widgetId");
                        String str24 = str23 == null ? "" : str23;
                        AppWidgetHost appWidgetHost5 = C0337p1.f1581a;
                        C0337p1.m760h(mainActivity, str24);
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -1277798504:
                    if (str7.equals("refreshNotificationTickerPreview")) {
                        try {
                            c2148g.m4365s(mainActivity).m503n((Map) c1522a.m2747A("configs"));
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e7) {
                            c1497l.m2707a("NOTIFICATION_TICKER_REFRESH_FAILED", e7.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case -1190007727:
                    if (str7.equals("applyKineticGlassWallpaper")) {
                        if (!C0847a.m1626b(mainActivity)) {
                            c1497l.m2707a("PREMIUM_REQUIRED", "Kinetic Glass requires DroidLab Pro after the trial ends.", null);
                            return;
                        }
                        File file2 = new File(mainActivity.getFilesDir(), "kinetic_glass_source.jpg");
                        if (!(file2.isFile() && file2.length() > 0)) {
                            c1497l.m2707a("NO_WALLPAPER_IMAGE", "Choose a wallpaper image first.", null);
                            return;
                        }
                        try {
                            try {
                                Intent intent6 = new Intent("android.service.wallpaper.CHANGE_LIVE_WALLPAPER");
                                intent6.putExtra("android.service.wallpaper.extra.LIVE_WALLPAPER_COMPONENT", new ComponentName(mainActivity, (Class<?>) KineticGlassWallpaperService.class));
                                mainActivity.startActivity(intent6);
                                c1497l.m2709d(Boolean.TRUE);
                                return;
                            } catch (Exception e8) {
                                c1497l.m2707a("WALLPAPER_PREVIEW_FAILED", e8.getMessage(), null);
                                return;
                            }
                        } catch (Exception unused3) {
                            mainActivity.startActivity(new Intent("android.service.wallpaper.LIVE_WALLPAPER_CHOOSER"));
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        }
                    }
                    break;
                case -1149078863:
                    if (str7.equals("showTaskbar")) {
                        C0279d3 c0279d3 = C0279d3.f1096w;
                        if (c0279d3 == null) {
                            C0112g c0112g = new C0112g(mainActivity);
                            C0279d3 c0279d4 = C0279d3.f1096w;
                            if (c0279d4 == null) {
                                c0279d4 = new C0279d3(mainActivity, c0112g);
                                C0279d3.f1096w = c0279d4;
                            }
                            c0279d3 = c0279d4;
                        }
                        c0279d3.m639J();
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -936005805:
                    if (str7.equals("refreshFloatWeb")) {
                        AbstractC0262a1.m619n(mainActivity);
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -929563582:
                    if (str7.equals("getScreenTextNodes")) {
                        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                        if (tapAccessibilityService != null) {
                            c1497l.m2709d(tapAccessibilityService.m4172z());
                            return;
                        } else {
                            c1497l.m2707a("ACCESSIBILITY_SERVICE_NOT_RUNNING", "Accessibility service is not active", null);
                            return;
                        }
                    }
                    break;
                case -898146996:
                    if (str7.equals("configureShortcut")) {
                        String str25 = (String) c1522a.m2747A("package");
                        if (str25 == null) {
                            str25 = "";
                        }
                        String str26 = (String) c1522a.m2747A("class");
                        mainActivity.m4124o(str25, str26 == null ? "" : str26, c1497l);
                        return;
                    }
                    break;
                case -842664654:
                    if (str7.equals("getInstalledAppWidgets")) {
                        final int i10 = 4;
                        mainActivity.f6849n.execute(new Runnable(mainActivity) { // from class: C2.J

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ MainActivity f235j;

                            {
                                this.f235j = mainActivity;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte[] byteArray;
                                String str110;
                                String string;
                                String str111;
                                String str112;
                                String string2;
                                Object obj2;
                                PackageManager packageManager;
                                int i11 = i10;
                                final C1497l c1497l3 = c1497l;
                                MainActivity mainActivity3 = this.f235j;
                                int i12 = 0;
                                switch (i11) {
                                    case 0:
                                        MainActivity mainActivity4 = MainActivity.f6823T;
                                        try {
                                            final List listM4123n = mainActivity3.m4123n();
                                            final int i13 = 1;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.W
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i14 = i13;
                                                    List list = listM4123n;
                                                    C1497l c1497l4 = c1497l3;
                                                    switch (i14) {
                                                        case 0:
                                                            MainActivity mainActivity8 = MainActivity.f6823T;
                                                            c1497l4.m2709d(list);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity9 = MainActivity.f6823T;
                                                            c1497l4.m2709d(list);
                                                            break;
                                                    }
                                                }
                                            });
                                        } catch (Throwable th) {
                                            Log.e("DroidLab.MainActivity", "Failed in getInstalledApps", th);
                                            final int i14 = 1;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.X
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i15 = i14;
                                                    C2357t c2357t = C2357t.f8136i;
                                                    C1497l c1497l4 = c1497l3;
                                                    switch (i15) {
                                                        case 0:
                                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        break;
                                    case 1:
                                        MainActivity mainActivity5 = MainActivity.f6823T;
                                        try {
                                            mainActivity3.runOnUiThread(new RunnableC0094U(c1497l3, mainActivity3.m4122m(), 2));
                                        } catch (Throwable th2) {
                                            Log.e("DroidLab.MainActivity", "Failed in getAudioDevices", th2);
                                            final int i15 = 0;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.X
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i16 = i15;
                                                    C2357t c2357t = C2357t.f8136i;
                                                    C1497l c1497l4 = c1497l3;
                                                    switch (i16) {
                                                        case 0:
                                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        break;
                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                        MainActivity mainActivity6 = MainActivity.f6823T;
                                        Context context = C0346r1.f1742d.m4369x(mainActivity3).f1745a;
                                        PackageManager packageManager2 = context.getPackageManager();
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        for (Intent intent7 : C0346r1.f1744f) {
                                            try {
                                                List<ResolveInfo> listQueryIntentActivities = packageManager2.queryIntentActivities(intent7, 128);
                                                AbstractC3284h.m5897d(listQueryIntentActivities, "queryIntentActivities(...)");
                                                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                                                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                                                    if (activityInfo != null && (str110 = activityInfo.packageName) != null && !str110.equals(context.getPackageName())) {
                                                        try {
                                                            string = resolveInfo.loadLabel(packageManager2).toString();
                                                        } catch (Exception unused4) {
                                                            string = str110;
                                                        }
                                                        if (linkedHashMap.containsKey(str110)) {
                                                            continue;
                                                        } else {
                                                            linkedHashMap.put(str110, string);
                                                        }
                                                    }
                                                }
                                            } catch (Exception e9) {
                                                Log.w("DroidLab.IconPack", "Error querying intent: " + intent7.getAction(), e9);
                                            }
                                            break;
                                        }
                                        ArrayList arrayList = new ArrayList();
                                        for (Map.Entry entry : AbstractC2349l.m4557c0(linkedHashMap.entrySet(), new C0281e0(1))) {
                                            String str27 = (String) entry.getKey();
                                            String str28 = (String) entry.getValue();
                                            try {
                                                Drawable applicationIcon = context.getPackageManager().getApplicationIcon(str27);
                                                AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
                                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
                                                AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
                                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                                if (applicationIcon instanceof AdaptiveIconDrawable) {
                                                    Drawable background = ((AdaptiveIconDrawable) applicationIcon).getBackground();
                                                    if (background != null) {
                                                        background.setBounds(0, 0, 96, 96);
                                                        background.draw(canvas);
                                                    }
                                                    Drawable foreground = ((AdaptiveIconDrawable) applicationIcon).getForeground();
                                                    if (foreground != null) {
                                                        foreground.setBounds(0, 0, 96, 96);
                                                        foreground.draw(canvas);
                                                    }
                                                } else {
                                                    applicationIcon.setBounds(0, 0, 96, 96);
                                                    applicationIcon.draw(canvas);
                                                }
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                                byteArray = byteArrayOutputStream.toByteArray();
                                            } catch (Exception unused5) {
                                                byteArray = null;
                                            }
                                            LinkedHashMap linkedHashMapM4615n = AbstractC2360w.m4615n(new C2239f("packageName", str27), new C2239f("name", str28));
                                            if (byteArray != null) {
                                                linkedHashMapM4615n.put("icon", byteArray);
                                            }
                                            arrayList.add(linkedHashMapM4615n);
                                        }
                                        mainActivity3.runOnUiThread(new RunnableC0094U(c1497l3, arrayList, 0));
                                        break;
                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                        MainActivity mainActivity7 = MainActivity.f6823T;
                                        mainActivity3.getClass();
                                        ArrayList arrayList2 = new ArrayList();
                                        try {
                                            PackageManager packageManager3 = mainActivity3.getPackageManager();
                                            List<ResolveInfo> listQueryIntentActivities2 = packageManager3.queryIntentActivities(new Intent("android.intent.action.CREATE_SHORTCUT"), 0);
                                            AbstractC3284h.m5897d(listQueryIntentActivities2, "queryIntentActivities(...)");
                                            for (ResolveInfo resolveInfo2 : listQueryIntentActivities2) {
                                                ActivityInfo activityInfo2 = resolveInfo2.activityInfo;
                                                if (activityInfo2 != null && (str111 = activityInfo2.packageName) != null && (str112 = activityInfo2.name) != null) {
                                                    try {
                                                        string2 = resolveInfo2.loadLabel(packageManager3).toString();
                                                    } catch (Throwable unused6) {
                                                        string2 = resolveInfo2.activityInfo.loadLabel(packageManager3).toString();
                                                    }
                                                    arrayList2.add(AbstractC2360w.m4614m(new C2239f("name", string2), new C2239f("package", str111), new C2239f("class", str112)));
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            Log.e("DroidLab.MainActivity", "Failed to query shortcut apps", th3);
                                        }
                                        final List listM4557c0 = AbstractC2349l.m4557c0(arrayList2, new C0110f(3));
                                        final int i16 = 0;
                                        mainActivity3.runOnUiThread(new Runnable() { // from class: C2.W
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i17 = i16;
                                                List list = listM4557c0;
                                                C1497l c1497l4 = c1497l3;
                                                switch (i17) {
                                                    case 0:
                                                        MainActivity mainActivity8 = MainActivity.f6823T;
                                                        c1497l4.m2709d(list);
                                                        break;
                                                    default:
                                                        MainActivity mainActivity9 = MainActivity.f6823T;
                                                        c1497l4.m2709d(list);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        MainActivity mainActivity8 = MainActivity.f6823T;
                                        AppWidgetHost appWidgetHost6 = C0337p1.f1581a;
                                        AbstractC3284h.m5898e(mainActivity3, "context");
                                        List<AppWidgetProviderInfo> installedProviders = AppWidgetManager.getInstance(mainActivity3).getInstalledProviders();
                                        if (installedProviders == null) {
                                            obj2 = C2357t.f8136i;
                                        } else {
                                            PackageManager packageManager4 = mainActivity3.getPackageManager();
                                            ArrayList arrayList3 = new ArrayList();
                                            for (AppWidgetProviderInfo appWidgetProviderInfo : installedProviders) {
                                                try {
                                                    String packageName = appWidgetProviderInfo.provider.getPackageName();
                                                    AbstractC3284h.m5897d(packageName, "getPackageName(...)");
                                                    String className = appWidgetProviderInfo.provider.getClassName();
                                                    AbstractC3284h.m5897d(className, "getClassName(...)");
                                                    String strLoadLabel = appWidgetProviderInfo.loadLabel(packageManager4);
                                                    if (strLoadLabel == null) {
                                                        strLoadLabel = packageName;
                                                    }
                                                    ApplicationInfo applicationInfo = packageManager4.getApplicationInfo(packageName, i12);
                                                    AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
                                                    packageManager = packageManager4;
                                                    try {
                                                        arrayList3.add(AbstractC2360w.m4614m(new C2239f("packageName", packageName), new C2239f("providerPackage", packageName), new C2239f("className", className), new C2239f("providerClass", className), new C2239f("label", strLoadLabel.toString()), new C2239f("appName", packageManager4.getApplicationLabel(applicationInfo).toString()), new C2239f("minWidthDp", Integer.valueOf(appWidgetProviderInfo.minWidth)), new C2239f("minHeightDp", Integer.valueOf(appWidgetProviderInfo.minHeight)), new C2239f("hasConfigureActivity", Boolean.valueOf(appWidgetProviderInfo.configure != null ? 1 : i12))));
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        Log.w("FloatWidgetManager", "Skipping provider " + appWidgetProviderInfo.provider + ": " + e.getMessage());
                                                    }
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    packageManager = packageManager4;
                                                }
                                                packageManager4 = packageManager;
                                                i12 = 0;
                                            }
                                            obj2 = arrayList3;
                                        }
                                        mainActivity3.runOnUiThread(new RunnableC0095V(c1497l3, 0, obj2));
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    break;
                case -742083105:
                    if (str7.equals("setSideSenseHighlight")) {
                        Boolean bool4 = (Boolean) c1522a.m2747A("highlight");
                        boolean zBooleanValue3 = bool4 != null ? bool4.booleanValue() : false;
                        C0246W1 c0246w1 = C0246W1.f946l;
                        if (c0246w1 != null) {
                            c0246w1.f949c = zBooleanValue3;
                            c0246w1.m604m();
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -717984888:
                    if (str7.equals("triggerScreenOffFxLock")) {
                        try {
                            C0646o.m1244h(C0646o.f2688m.m4371z(mainActivity));
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e9) {
                            c1497l.m2707a("SCREEN_OFF_FX_LOCK_FAILED", e9.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case -675127954:
                    if (str7.equals("launchApp")) {
                        String str27 = (String) c1522a.m2747A("package");
                        if (str27 == null) {
                            c1497l.m2707a("MISSING_ARGUMENT", "package is required", null);
                            return;
                        }
                        try {
                            Intent launchIntentForPackage = mainActivity.getPackageManager().getLaunchIntentForPackage(str27);
                            if (launchIntentForPackage != null) {
                                launchIntentForPackage.addFlags(268435456);
                                mainActivity.startActivity(launchIntentForPackage);
                                c1497l.m2709d(Boolean.TRUE);
                            } else {
                                c1497l.m2707a("APP_NOT_LAUNCHABLE", "Launch intent not found for ".concat(str27), null);
                            }
                            return;
                        } catch (Exception e10) {
                            c1497l.m2707a("LAUNCH_FAILED", e10.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case -476133196:
                    if (str7.equals("getActionOrbBackgroundPreviewImage")) {
                        Integer num4 = (Integer) c1522a.m2747A("profileId");
                        int iIntValue2 = num4 != null ? num4.intValue() : 1;
                        AbstractC3284h.m5898e(mainActivity, "context");
                        final File file3 = new File(mainActivity.getFilesDir(), iIntValue2 <= 1 ? "action_orb_background.jpg" : AbstractC0025a.m46h(iIntValue2, "action_orb_background_profile_", ".jpg"));
                        if (!file3.isFile()) {
                            c1497l.m2709d(null);
                            return;
                        } else {
                            final int i11 = 0;
                            mainActivity.f6849n.execute(new Runnable() { // from class: C2.M
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i12 = i11;
                                    final int i13 = 4;
                                    final C1497l c1497l3 = c1497l;
                                    MainActivity mainActivity3 = mainActivity;
                                    File file4 = file3;
                                    switch (i12) {
                                        case 0:
                                            MainActivity mainActivity4 = MainActivity.f6823T;
                                            final int i14 = 0;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file4), i14));
                                            } catch (Exception e11) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i16 = i14;
                                                        Exception exc = e11;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i16) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case 1:
                                            MainActivity mainActivity5 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file4), 6));
                                            } catch (Exception e12) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i16 = i13;
                                                        Exception exc = e12;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i16) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                            final int i15 = 1;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file4), i15));
                                            } catch (Exception e13) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i16 = i15;
                                                        Exception exc = e13;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i16) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file4), 5));
                                            } catch (Exception e14) {
                                                final int i16 = 3;
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i17 = i16;
                                                        Exception exc = e14;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i17) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        default:
                                            MainActivity mainActivity8 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file4), i13));
                                            } catch (Exception e15) {
                                                final int i17 = 2;
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i18 = i17;
                                                        Exception exc = e15;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i18) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    }
                    break;
                case -431827432:
                    if (str7.equals("clearUnpinnedClipboard")) {
                        Object obj2 = C0291g0.f1161p;
                        c1497l.m2709d(Boolean.valueOf(C2148g.m4353g(mainActivity)));
                        return;
                    }
                    break;
                case -329164646:
                    if (str7.equals("updateActionOrbBackgroundPreview")) {
                        boolean z7 = GestureDetectionService.f6735O0;
                        GestureDetectionService gestureDetectionServiceM2803I = AbstractC1541a.m2803I();
                        if (gestureDetectionServiceM2803I == null || (c0340q = gestureDetectionServiceM2803I.f6743C) == null) {
                            zM801m = false;
                        } else {
                            Number number = (Number) c1522a.m2747A("positionX");
                            float fFloatValue = number != null ? number.floatValue() : 0.0f;
                            Number number2 = (Number) c1522a.m2747A("positionY");
                            float fFloatValue2 = number2 != null ? number2.floatValue() : 0.0f;
                            Number number3 = (Number) c1522a.m2747A("zoom");
                            float fFloatValue3 = number3 != null ? number3.floatValue() : 1.0f;
                            Number number4 = (Number) c1522a.m2747A("scrim");
                            float fFloatValue4 = number4 != null ? number4.floatValue() : 24.0f;
                            String str28 = (String) c1522a.m2747A("elementBg");
                            String str29 = (String) c1522a.m2747A("contentColor");
                            String str30 = (String) c1522a.m2747A("effect");
                            Number number5 = (Number) c1522a.m2747A("effectIntensity");
                            zM801m = c0340q.m801m(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, str28, str29, str30, number5 != null ? Float.valueOf(number5.floatValue()) : null);
                        }
                        c1497l.m2709d(Boolean.valueOf(zM801m));
                        return;
                    }
                    break;
                case -298486771:
                    if (str7.equals("getMagicTokenPreviews")) {
                        boolean z8 = C0112g.f323c;
                        c1497l.m2709d(AbstractC1312d.m2388t(mainActivity));
                        return;
                    }
                    break;
                case -288714271:
                    if (str7.equals("removeKineticGlassDockImage")) {
                        AbstractC3284h.m5898e(mainActivity, "context");
                        File file4 = new File(mainActivity.getFilesDir(), "kinetic_glass_dock.jpg");
                        c1497l.m2709d(Boolean.valueOf(!file4.exists() || file4.delete()));
                        return;
                    }
                    break;
                case -236497162:
                    if (str7.equals("getSideDeckBackgroundStatus")) {
                        Integer num5 = (Integer) c1522a.m2747A("profileId");
                        c1497l.m2709d(AbstractC2360w.m4613l(AbstractC1312d.m2370S("hasImage", Boolean.valueOf(AbstractC1541a.m2806L(mainActivity, num5 != null ? num5.intValue() : 1)))));
                        return;
                    }
                    break;
                case -220334756:
                    if (str7.equals("hideTaskbarPreview")) {
                        C0279d3 c0279d5 = C0279d3.f1096w;
                        if (c0279d5 != null) {
                            c0279d5.m659v();
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -216232520:
                    if (str7.equals("startSideDeckBackgroundPreview")) {
                        Integer num6 = (Integer) c1522a.m2747A("profileId");
                        int iIntValue3 = num6 != null ? num6.intValue() : 1;
                        C0343q2 c0343q3 = C0343q2.f1666w;
                        c1497l.m2709d(Boolean.valueOf(c0343q3 != null ? c0343q3.m824w(iIntValue3) : false));
                        return;
                    }
                    break;
                case -182709844:
                    if (str7.equals("getKineticGlassPreviewImage")) {
                        AbstractC3284h.m5898e(mainActivity, "context");
                        final File file5 = new File(mainActivity.getFilesDir(), "kinetic_glass_source.jpg");
                        if (!file5.isFile()) {
                            c1497l.m2709d(null);
                            return;
                        } else {
                            final int i12 = 4;
                            mainActivity.f6849n.execute(new Runnable() { // from class: C2.M
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i13 = i12;
                                    final int i14 = 4;
                                    final C1497l c1497l3 = c1497l;
                                    MainActivity mainActivity3 = mainActivity;
                                    File file6 = file5;
                                    switch (i13) {
                                        case 0:
                                            MainActivity mainActivity4 = MainActivity.f6823T;
                                            final int i15 = 0;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file6), i15));
                                            } catch (Exception e11) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i18 = i15;
                                                        Exception exc = e11;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i18) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case 1:
                                            MainActivity mainActivity5 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file6), 6));
                                            } catch (Exception e12) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i18 = i14;
                                                        Exception exc = e12;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i18) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                            final int i16 = 1;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file6), i16));
                                            } catch (Exception e13) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i18 = i16;
                                                        Exception exc = e13;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i18) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file6), 5));
                                            } catch (Exception e14) {
                                                final int i17 = 3;
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i18 = i17;
                                                        Exception exc = e14;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i18) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        default:
                                            MainActivity mainActivity8 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l3, AbstractC3159b.m5800t(file6), i14));
                                            } catch (Exception e15) {
                                                final int i18 = 2;
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i19 = i18;
                                                        Exception exc = e15;
                                                        C1497l c1497l4 = c1497l3;
                                                        switch (i19) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l4.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l4.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l4.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l4.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    }
                    break;
                case -144710078:
                    if (str7.equals("minimizeFloatWidget")) {
                        String str31 = (String) c1522a.m2747A("widgetId");
                        AppWidgetHost appWidgetHost6 = C0337p1.f1581a;
                        C0337p1.m735B(mainActivity, str31);
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -135340444:
                    if (str7.equals("pickKineticGlassDockImage")) {
                        if (mainActivity.f6833D != null) {
                            c1497l.m2707a("PICK_IN_PROGRESS", "An image picker is already open.", null);
                            return;
                        }
                        mainActivity.f6833D = c1497l;
                        try {
                            Intent intent7 = new Intent("android.intent.action.OPEN_DOCUMENT");
                            intent7.addCategory("android.intent.category.OPENABLE");
                            intent7.setType("image/*");
                            intent7.addFlags(65);
                            mainActivity.startActivityForResult(intent7, mainActivity.f6840K);
                            return;
                        } catch (Exception e11) {
                            mainActivity.f6833D = null;
                            c1497l.m2707a("IMAGE_PICKER_FAILED", e11.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case -107251187:
                    if (str7.equals("launchFloatWidget")) {
                        String str32 = (String) c1522a.m2747A("widgetId");
                        if (str32 == null || str32.length() == 0) {
                            C0337p1.m742I(mainActivity, false);
                        } else if (AbstractC0444n.m1036d0(str32, "preset:", false) || AbstractC0437g.m1009h0(str32, ",", false)) {
                            AppWidgetHost appWidgetHost7 = C0337p1.f1581a;
                            C0337p1.m750Q(mainActivity, str32);
                        } else {
                            C0337p1.m740G(mainActivity, str32, false);
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -94520008:
                    if (str7.equals("triggerStandByMode")) {
                        try {
                            Intent intent8 = new Intent(mainActivity, (Class<?>) StandByActivity.class);
                            intent8.addFlags(872415232);
                            intent8.putExtra("is_preview", true);
                            mainActivity.startActivity(intent8);
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e12) {
                            c1497l.m2707a("STANDBY_FAILED", e12.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case -94349785:
                    if (str7.equals("previewStatusProgress")) {
                        try {
                            C0231S2.f852q.m4366t(mainActivity).m570l();
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e13) {
                            c1497l.m2707a("STATUS_PROGRESS_PREVIEW_FAILED", e13.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case -89827605:
                    if (str7.equals("launchFloatingApps")) {
                        String str33 = (String) c1522a.m2747A("target");
                        String str34 = str33 == null ? "" : str33;
                        Boolean bool5 = (Boolean) c1522a.m2747A("autoExpand");
                        boolean zBooleanValue4 = bool5 != null ? bool5.booleanValue() : false;
                        Boolean bool6 = (Boolean) c1522a.m2747A("suppressNotification");
                        c1497l.m2709d(Boolean.valueOf(AbstractC0388i.m908G(mainActivity, str34, zBooleanValue4, bool6 != null ? bool6.booleanValue() : true)));
                        return;
                    }
                    break;
                case -86328216:
                    if (str7.equals("getPendingTrialExpiredTrigger")) {
                        SharedPreferences sharedPreferences = mainActivity.getSharedPreferences("droidlab_prefs", 0);
                        if (!sharedPreferences.getBoolean("show_trial_expired_dialog", false)) {
                            c1497l.m2709d(null);
                            return;
                        }
                        String string = sharedPreferences.getString("blocked_feature", "");
                        String string2 = sharedPreferences.getString("blocked_action", "");
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.remove("show_trial_expired_dialog");
                        editorEdit.remove("blocked_feature");
                        editorEdit.remove("blocked_action");
                        editorEdit.apply();
                        c1497l.m2709d(AbstractC2360w.m4614m(AbstractC1312d.m2370S("blockedFeature", string), AbstractC1312d.m2370S("blockedAction", string2)));
                        return;
                    }
                    break;
                case -84569313:
                    if (str7.equals("hasProximitySensor")) {
                        Object systemService2 = mainActivity.getSystemService("sensor");
                        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.hardware.SensorManager");
                        c1497l.m2709d(Boolean.valueOf(((SensorManager) systemService2).getDefaultSensor(8) != null));
                        return;
                    }
                    break;
                case -47780242:
                    if (str7.equals("executeRoutineActions")) {
                        String str35 = (String) c1522a.m2747A("actionsJson");
                        String str36 = str35 == null ? "" : str35;
                        if (str36.length() > 0) {
                            C0112g.m256n(new C0112g(mainActivity), str36);
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case -6435858:
                    if (str7.equals("resolveMagicText")) {
                        String str37 = (String) c1522a.m2747A("text");
                        String str38 = str37 == null ? "" : str37;
                        boolean z9 = C0112g.f323c;
                        String strM2365K = AbstractC1312d.m2365K(mainActivity, str38);
                        if (strM2365K != null) {
                            str38 = strM2365K;
                        }
                        c1497l.m2709d(str38);
                        return;
                    }
                    break;
                case 106225837:
                    if (str7.equals("previewScreenOffFx")) {
                        try {
                            String str39 = (String) c1522a.m2747A("effectId");
                            if (str39 == null) {
                                str39 = "classic_crt";
                            }
                            String str40 = str39;
                            Number number6 = (Number) c1522a.m2747A("durationMs");
                            long jLongValue = number6 != null ? number6.longValue() : 350L;
                            String str41 = (String) c1522a.m2747A("sound");
                            if (str41 == null) {
                                str41 = "crt_power_down";
                            }
                            String str42 = str41;
                            String str43 = (String) c1522a.m2747A("haptic");
                            if (str43 == null) {
                                str43 = "subtle";
                            }
                            String str44 = str43;
                            String str45 = (String) c1522a.m2747A("focusPoint");
                            if (str45 == null) {
                                str45 = "center";
                            }
                            String str46 = str45;
                            Map map = (Map) c1522a.m2747A("customParams");
                            C0646o.f2688m.m4371z(mainActivity).m1249f(str40, jLongValue, str42, str44, str46, map == null ? c2358u : map);
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e14) {
                            c1497l.m2707a("SCREEN_OFF_FX_PREVIEW_FAILED", e14.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 156926924:
                    if (str7.equals("toggleFloatWidget")) {
                        String str47 = (String) c1522a.m2747A("widgetId");
                        AppWidgetHost appWidgetHost8 = C0337p1.f1581a;
                        C0337p1.m750Q(mainActivity, str47);
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 174786826:
                    if (str7.equals("dismissAllFloatWidgets")) {
                        AppWidgetHost appWidgetHost9 = C0337p1.f1581a;
                        C0337p1.m759g();
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 187518002:
                    if (str7.equals("saveBlockstoreTrialTime")) {
                        Number number7 = (Number) c1522a.m2747A("time");
                        long jLongValue2 = number7 != null ? number7.longValue() : 0L;
                        C3000a c3000a2 = new C3000a(mainActivity, C3000a.f10322i, InterfaceC2224b.f7667a, C2227e.f7669b);
                        byte[] bytes = String.valueOf(jLongValue2).getBytes(AbstractC0431a.f2122a);
                        AbstractC3284h.m5897d(bytes, "getBytes(...)");
                        if (TextUtils.isEmpty("com.lightsourcelabs.droidlab.trial_start_time")) {
                            throw new IllegalArgumentException("key cannot be null or empty");
                        }
                        int i13 = 0;
                        C1395b c1395bM5699d = c3000a2.m5699d(new C2132d(bytes, false, "com.lightsourcelabs.droidlab.trial_start_time"));
                        C0090P c0090p2 = new C0090P(i13, new C0089O(c1497l, i13));
                        c1395bM5699d.getClass();
                        ExecutorC1392p executorC1392p2 = AbstractC3338c.f11267a;
                        ((C1476r) c1395bM5699d.f4992c).m2610f(new C3339d(executorC1392p2, c0090p2));
                        c1395bM5699d.m2467f();
                        ((C1476r) c1395bM5699d.f4992c).m2610f(new C3339d(executorC1392p2, new C0091Q(c1497l, 0)));
                        c1395bM5699d.m2467f();
                        return;
                    }
                    break;
                case 241152002:
                    if (str7.equals("dismissFloatWeb")) {
                        AbstractC0262a1.m609d();
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 242576900:
                    if (str7.equals("getAppIcon")) {
                        String str48 = (String) c1522a.m2747A("package");
                        final String str49 = str48 == null ? "" : str48;
                        final String str50 = (String) c1522a.m2747A("iconPack");
                        final String strM59u = ((str50 == null || str50.length() == 0) || AbstractC3284h.m5894a(str50, "default")) ? str49 : AbstractC0025a.m59u(str50, ":", str49);
                        byte[] bArr = (byte[]) mainActivity.f6850o.get(strM59u);
                        if (bArr != null) {
                            c1497l.m2709d(bArr);
                            return;
                        } else {
                            mainActivity.f6849n.execute(new Runnable() { // from class: C2.K
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MainActivity mainActivity3 = MainActivity.f6823T;
                                    MainActivity mainActivity4 = this.f237i;
                                    byte[] bArrM4121l = mainActivity4.m4121l(str49, str50);
                                    if (bArrM4121l != null) {
                                        mainActivity4.f6850o.put(strM59u, bArrM4121l);
                                    }
                                    mainActivity4.runOnUiThread(new RunnableC0092S(c1497l, bArrM4121l, 3));
                                }
                            });
                            return;
                        }
                    }
                    break;
                case 251834772:
                    if (str7.equals("getClipboardHistory")) {
                        Object obj3 = C0291g0.f1161p;
                        C2148g.m4350d(mainActivity);
                        c1497l.m2709d(C2148g.m4363u(mainActivity));
                        return;
                    }
                    break;
                case 276922147:
                    if (str7.equals("clearIconPackCache")) {
                        C0346r1.f1742d.m4369x(mainActivity).m836a();
                        AbstractC1033f.m1895a();
                        mainActivity.f6850o.evictAll();
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 340866571:
                    if (str7.equals("executeAction")) {
                        String str51 = (String) c1522a.m2747A("actionId");
                        String str52 = str51 == null ? "" : str51;
                        String str53 = (String) c1522a.m2747A("extraData");
                        if (str52.length() > 0) {
                            new C0112g(mainActivity).m300j(str52, str53, true);
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 364617475:
                    if (str7.equals("pickNightstandWallpaper")) {
                        if (mainActivity.f6834E != null) {
                            c1497l.m2707a("PICK_IN_PROGRESS", "An image picker is already open.", null);
                            return;
                        }
                        Boolean bool7 = (Boolean) c1522a.m2747A("isPortrait");
                        mainActivity.f6835F = bool7 != null ? bool7.booleanValue() : false;
                        mainActivity.f6834E = c1497l;
                        try {
                            Intent intent9 = new Intent("android.intent.action.OPEN_DOCUMENT");
                            intent9.addCategory("android.intent.category.OPENABLE");
                            intent9.setType("image/*");
                            intent9.addFlags(65);
                            mainActivity.startActivityForResult(intent9, mainActivity.f6841L);
                            return;
                        } catch (Exception e15) {
                            mainActivity.f6834E = null;
                            c1497l.m2707a("IMAGE_PICKER_FAILED", e15.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 447194839:
                    if (str7.equals("pickKineticGlassImage")) {
                        if (mainActivity.f6860y != null) {
                            c1497l.m2707a("PICK_IN_PROGRESS", "An image picker is already open.", null);
                            return;
                        }
                        mainActivity.f6860y = c1497l;
                        try {
                            Intent intent10 = new Intent("android.intent.action.OPEN_DOCUMENT");
                            intent10.addCategory("android.intent.category.OPENABLE");
                            intent10.setType("image/*");
                            intent10.addFlags(65);
                            mainActivity.startActivityForResult(intent10, mainActivity.f6837H);
                            return;
                        } catch (Exception e16) {
                            mainActivity.f6860y = null;
                            c1497l.m2707a("IMAGE_PICKER_FAILED", e16.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 468750188:
                    if (str7.equals("getAppBuildNumber")) {
                        try {
                            PackageInfo packageInfo = mainActivity.getPackageManager().getPackageInfo(mainActivity.getPackageName(), 0);
                            lValueOf = Long.valueOf(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
                            break;
                        } catch (Exception e17) {
                            AbstractC0025a.m54p("Failed to read app build number: ", e17.getMessage(), "DroidLab.MainActivity", e17);
                            lValueOf = null;
                        }
                        c1497l.m2709d(lValueOf);
                        return;
                    }
                    break;
                case 473081671:
                    if (str7.equals("setStatusProgressPreview")) {
                        try {
                            Boolean bool8 = (Boolean) c1522a.m2747A("active");
                            boolean zBooleanValue5 = bool8 != null ? bool8.booleanValue() : false;
                            C0231S2 c0231s2M4366t = C0231S2.f852q.m4366t(mainActivity);
                            c0231s2M4366t.f856b.post(new RunnableC0215O1(c0231s2M4366t, zBooleanValue5, 1));
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e18) {
                            c1497l.m2707a("STATUS_PROGRESS_SET_PREVIEW_FAILED", e18.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 558119123:
                    if (str7.equals("openPlayStoreSubscriptions")) {
                        try {
                            try {
                                Intent intent11 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/account/subscriptions?package=" + mainActivity.getPackageName()));
                                intent11.addFlags(268435456);
                                mainActivity.startActivity(intent11);
                                c1497l.m2709d(Boolean.TRUE);
                                return;
                            } catch (Exception unused4) {
                                Intent intent12 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/account/subscriptions"));
                                intent12.addFlags(268435456);
                                mainActivity.startActivity(intent12);
                                c1497l.m2709d(Boolean.TRUE);
                                return;
                            }
                        } catch (Exception e19) {
                            c1497l.m2707a("OPEN_SUBSCRIPTIONS_FAILED", e19.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 587846176:
                    if (str7.equals("testVibration")) {
                        String str54 = (String) c1522a.m2747A("pattern");
                        if (str54 == null) {
                            str54 = "Default Pulse";
                        }
                        AbstractC0388i.m915N(mainActivity, str54);
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 677170851:
                    if (str7.equals("minimizeApp")) {
                        mainActivity.moveTaskToBack(true);
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 686218487:
                    if (str7.equals("checkPermission")) {
                        String str55 = (String) c1522a.m2747A("permission");
                        String str56 = str55 == null ? "" : str55;
                        switch (str56.hashCode()) {
                            case -1882128253:
                                if (str56.equals("write_settings")) {
                                    zCanWrite = Settings.System.canWrite(mainActivity);
                                } else {
                                    zCanWrite = false;
                                }
                                break;
                            case -1367751899:
                                if (str56.equals("camera") && AbstractC2686a.m5197l(mainActivity, "android.permission.CAMERA") == 0) {
                                    zCanWrite = true;
                                } else {
                                    zCanWrite = false;
                                }
                                break;
                            case -1091877496:
                                if (str56.equals("notification_listener")) {
                                    zCanWrite = mainActivity.m4128s();
                                } else {
                                    zCanWrite = false;
                                }
                                break;
                            case -1091287984:
                                if (str56.equals("overlay")) {
                                    zCanWrite = Settings.canDrawOverlays(mainActivity);
                                } else {
                                    zCanWrite = false;
                                }
                                break;
                            case -707913088:
                                if (str56.equals("phone_state") && AbstractC2686a.m5197l(mainActivity, "android.permission.READ_PHONE_STATE") == 0) {
                                    zCanWrite = true;
                                } else {
                                    zCanWrite = false;
                                }
                                break;
                            case -699058361:
                                if (str56.equals("ignore_battery_optimizations")) {
                                    Object systemService3 = mainActivity.getSystemService("power");
                                    AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.os.PowerManager");
                                    zCanWrite = ((PowerManager) systemService3).isIgnoringBatteryOptimizations(mainActivity.getPackageName());
                                } else {
                                    zCanWrite = false;
                                }
                                break;
                            case -567451565:
                                if (str56.equals("contacts")) {
                                    boolean z10 = AbstractC2686a.m5197l(mainActivity, "android.permission.READ_CONTACTS") == 0;
                                    boolean z11 = AbstractC2686a.m5197l(mainActivity, "android.permission.CALL_PHONE") == 0;
                                    if (z10 && z11) {
                                        zCanWrite = true;
                                        break;
                                    }
                                }
                                zCanWrite = false;
                                break;
                            case -336366743:
                                if (!str56.equals("schedule_exact_alarm")) {
                                    zCanWrite = false;
                                } else if (Build.VERSION.SDK_INT >= 31) {
                                    Object systemService4 = mainActivity.getSystemService("alarm");
                                    AbstractC3284h.m5896c(systemService4, "null cannot be cast to non-null type android.app.AlarmManager");
                                    zCanWrite = ((AlarmManager) systemService4).canScheduleExactAlarms();
                                } else {
                                    zCanWrite = true;
                                }
                                break;
                            case -213139122:
                                if (str56.equals("accessibility")) {
                                    zCanWrite = mainActivity.m4126q();
                                } else {
                                    zCanWrite = false;
                                }
                                break;
                            case 99610:
                                if (str56.equals("dnd")) {
                                    Object systemService5 = mainActivity.getSystemService("notification");
                                    AbstractC3284h.m5896c(systemService5, "null cannot be cast to non-null type android.app.NotificationManager");
                                    zCanWrite = ((NotificationManager) systemService5).isNotificationPolicyAccessGranted();
                                } else {
                                    zCanWrite = false;
                                }
                                break;
                            case 224189799:
                                if (str56.equals("bubbles")) {
                                    AbstractC3284h.m5898e(mainActivity, "context");
                                    int i14 = Build.VERSION.SDK_INT;
                                    if (i14 >= 30) {
                                        Object systemService6 = mainActivity.getSystemService("notification");
                                        NotificationManager notificationManager2 = systemService6 instanceof NotificationManager ? (NotificationManager) systemService6 : null;
                                        if (notificationManager2 != null && ((i14 < 33 || AbstractC2686a.m5197l(mainActivity, "android.permission.POST_NOTIFICATIONS") == 0) && notificationManager2.areBubblesAllowed())) {
                                            zCanWrite = true;
                                        }
                                    }
                                }
                                zCanWrite = false;
                                break;
                            case 579954569:
                                if (str56.equals("post_notifications") && (Build.VERSION.SDK_INT < 33 || AbstractC2686a.m5197l(mainActivity, "android.permission.POST_NOTIFICATIONS") == 0)) {
                                    zCanWrite = true;
                                } else {
                                    zCanWrite = false;
                                }
                                break;
                            case 1250371713:
                                if (str56.equals("usage_stats")) {
                                    int i15 = Build.VERSION.SDK_INT;
                                    Object systemService7 = mainActivity.getSystemService("appops");
                                    AbstractC3284h.m5896c(systemService7, "null cannot be cast to non-null type android.app.AppOpsManager");
                                    AppOpsManager appOpsManager = (AppOpsManager) systemService7;
                                    if ((i15 >= 29 ? appOpsManager.unsafeCheckOpNoThrow("android:get_usage_stats", Process.myUid(), mainActivity.getPackageName()) : appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), mainActivity.getPackageName())) == 0) {
                                        zCanWrite = true;
                                    }
                                }
                                zCanWrite = false;
                                break;
                            case 1563242527:
                                if (!str56.equals("full_screen_intent")) {
                                    zCanWrite = false;
                                } else if (Build.VERSION.SDK_INT >= 34) {
                                    Object systemService8 = mainActivity.getSystemService("notification");
                                    AbstractC3284h.m5896c(systemService8, "null cannot be cast to non-null type android.app.NotificationManager");
                                    zCanWrite = ((NotificationManager) systemService8).canUseFullScreenIntent();
                                } else {
                                    zCanWrite = true;
                                }
                                break;
                            case 1968882350:
                                if (str56.equals("bluetooth") && (Build.VERSION.SDK_INT < 31 || AbstractC2686a.m5197l(mainActivity, "android.permission.BLUETOOTH_CONNECT") == 0)) {
                                    zCanWrite = true;
                                } else {
                                    zCanWrite = false;
                                }
                                break;
                            default:
                                zCanWrite = false;
                                break;
                        }
                        c1497l.m2709d(Boolean.valueOf(zCanWrite));
                        return;
                    }
                    break;
                case 699379795:
                    if (str7.equals("stopService")) {
                        Log.d("DroidLab.MainActivity", "stopService called");
                        mainActivity.getSharedPreferences("droidlab_prefs", 0).edit().putBoolean("service_active", false).apply();
                        SharedPreferences.Editor editorEdit2 = mainActivity.getSharedPreferences("FlutterSharedPreferences", 0).edit();
                        editorEdit2.putBoolean("flutter.service_active", false);
                        editorEdit2.putBoolean("flutter.master_active", false);
                        editorEdit2.apply();
                        try {
                            C0231S2.f852q.m4366t(mainActivity).m561a(false);
                            c2148g.m4365s(mainActivity).m493a(false);
                            C0246W1 c0246w2 = C0246W1.f946l;
                            if (c0246w2 != null) {
                                c0246w2.m602j();
                            }
                            C0343q2 c0343q4 = C0343q2.f1666w;
                            if (c0343q4 != null) {
                                c0343q4.m816m();
                            }
                            boolean z12 = GestureDetectionService.f6735O0;
                            GestureDetectionService gestureDetectionServiceM2803I2 = AbstractC1541a.m2803I();
                            if ((gestureDetectionServiceM2803I2 != null && (c0171d1M4101g = gestureDetectionServiceM2803I2.m4101g()) != null) || (c0171d1M4101g = C0171D1.f468x) != null) {
                                c0171d1M4101g.m455f();
                            }
                            ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = ComponentCallbacks2C0314k3.f1355U;
                            if (componentCallbacks2C0314k3 != null) {
                                componentCallbacks2C0314k3.m679b(true);
                            }
                            GestureDetectionService gestureDetectionServiceM2803I3 = AbstractC1541a.m2803I();
                            if ((gestureDetectionServiceM2803I3 != null && (c0340q2 = gestureDetectionServiceM2803I3.f6743C) != null) || (c0340q2 = C0340q.f1649o) != null) {
                                c0340q2.m791c();
                            }
                            C0230S1 c0230s1 = C0230S1.f822D;
                            if (c0230s1 != null) {
                                c0230s1.m550c();
                            }
                            C0244W.f925i.m4368w(mainActivity).m590e();
                            AppWidgetHost appWidgetHost10 = C0337p1.f1581a;
                            C0337p1.m759g();
                            AbstractC0262a1.m609d();
                            WindowManager windowManager = AbstractC0225R0.f807a;
                            new Handler(Looper.getMainLooper()).post(new RunnableC0083I(3));
                            AbstractC0196J2.m482a();
                            AbstractC0363v2.m852b();
                            AbstractC0370x1.m867a();
                            int i16 = C0205M.f657a;
                            C0205M.f658b.post(new RunnableC0177F(true));
                            C0376z c0376zM4367v = C0376z.f1869r.m4367v(mainActivity);
                            c0376zM4367v.f1872b.post(new RunnableC0356u(c0376zM4367v, 3));
                            C0357u0 c0357u0 = C0357u0.f1786p;
                            if (c0357u0 != null) {
                                c0357u0.m841a();
                            }
                            C0279d3 c0279d6 = C0279d3.f1096w;
                            if (c0279d6 != null) {
                                c0279d6.m656s();
                            }
                            break;
                        } catch (Exception e20) {
                            AbstractC0025a.m54p("Error clearing overlays during stopService: ", e20.getMessage(), "DroidLab.MainActivity", e20);
                        }
                        Intent intent13 = new Intent(mainActivity, (Class<?>) GestureDetectionService.class);
                        intent13.setAction("ACTION_STOP");
                        mainActivity.startService(intent13);
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 704122304:
                    if (str7.equals("removeNightstandWallpaper")) {
                        Boolean bool9 = (Boolean) c1522a.m2747A("isPortrait");
                        boolean zBooleanValue6 = bool9 != null ? bool9.booleanValue() : false;
                        AbstractC3284h.m5898e(mainActivity, "context");
                        File file6 = new File(mainActivity.getFilesDir(), zBooleanValue6 ? "nightstand_wallpaper_portrait.jpg" : "nightstand_wallpaper_landscape.jpg");
                        File file7 = new File(mainActivity.getFilesDir(), "nightstand_wallpaper.jpg");
                        boolean z13 = !file6.exists() || file6.delete();
                        c1497l.m2709d(Boolean.valueOf(file7.exists() ? file7.delete() || z13 : z13));
                        return;
                    }
                    break;
                case 704949277:
                    if (str7.equals("getInstalledIconPacks")) {
                        final int i17 = 2;
                        mainActivity.f6849n.execute(new Runnable(mainActivity) { // from class: C2.J

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ MainActivity f235j;

                            {
                                this.f235j = mainActivity;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte[] byteArray;
                                String str110;
                                String string3;
                                String str111;
                                String str112;
                                String string4;
                                Object obj4;
                                PackageManager packageManager;
                                int i18 = i17;
                                final C1497l c1497l3 = c1497l;
                                MainActivity mainActivity3 = this.f235j;
                                int i19 = 0;
                                switch (i18) {
                                    case 0:
                                        MainActivity mainActivity4 = MainActivity.f6823T;
                                        try {
                                            final List listM4123n = mainActivity3.m4123n();
                                            final int i110 = 1;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.W
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i111 = i110;
                                                    List list = listM4123n;
                                                    C1497l c1497l4 = c1497l3;
                                                    switch (i111) {
                                                        case 0:
                                                            MainActivity mainActivity8 = MainActivity.f6823T;
                                                            c1497l4.m2709d(list);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity9 = MainActivity.f6823T;
                                                            c1497l4.m2709d(list);
                                                            break;
                                                    }
                                                }
                                            });
                                        } catch (Throwable th) {
                                            Log.e("DroidLab.MainActivity", "Failed in getInstalledApps", th);
                                            final int i111 = 1;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.X
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i112 = i111;
                                                    C2357t c2357t = C2357t.f8136i;
                                                    C1497l c1497l4 = c1497l3;
                                                    switch (i112) {
                                                        case 0:
                                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        break;
                                    case 1:
                                        MainActivity mainActivity5 = MainActivity.f6823T;
                                        try {
                                            mainActivity3.runOnUiThread(new RunnableC0094U(c1497l3, mainActivity3.m4122m(), 2));
                                        } catch (Throwable th2) {
                                            Log.e("DroidLab.MainActivity", "Failed in getAudioDevices", th2);
                                            final int i112 = 0;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.X
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i113 = i112;
                                                    C2357t c2357t = C2357t.f8136i;
                                                    C1497l c1497l4 = c1497l3;
                                                    switch (i113) {
                                                        case 0:
                                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                                            c1497l4.m2709d(c2357t);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        break;
                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                        MainActivity mainActivity6 = MainActivity.f6823T;
                                        Context context = C0346r1.f1742d.m4369x(mainActivity3).f1745a;
                                        PackageManager packageManager2 = context.getPackageManager();
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        for (Intent intent14 : C0346r1.f1744f) {
                                            try {
                                                List<ResolveInfo> listQueryIntentActivities = packageManager2.queryIntentActivities(intent14, 128);
                                                AbstractC3284h.m5897d(listQueryIntentActivities, "queryIntentActivities(...)");
                                                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                                                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                                                    if (activityInfo != null && (str110 = activityInfo.packageName) != null && !str110.equals(context.getPackageName())) {
                                                        try {
                                                            string3 = resolveInfo.loadLabel(packageManager2).toString();
                                                        } catch (Exception unused5) {
                                                            string3 = str110;
                                                        }
                                                        if (linkedHashMap.containsKey(str110)) {
                                                            continue;
                                                        } else {
                                                            linkedHashMap.put(str110, string3);
                                                        }
                                                    }
                                                }
                                            } catch (Exception e21) {
                                                Log.w("DroidLab.IconPack", "Error querying intent: " + intent14.getAction(), e21);
                                            }
                                            break;
                                        }
                                        ArrayList arrayList = new ArrayList();
                                        for (Map.Entry entry : AbstractC2349l.m4557c0(linkedHashMap.entrySet(), new C0281e0(1))) {
                                            String str210 = (String) entry.getKey();
                                            String str211 = (String) entry.getValue();
                                            try {
                                                Drawable applicationIcon = context.getPackageManager().getApplicationIcon(str210);
                                                AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
                                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
                                                AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
                                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                                if (applicationIcon instanceof AdaptiveIconDrawable) {
                                                    Drawable background = ((AdaptiveIconDrawable) applicationIcon).getBackground();
                                                    if (background != null) {
                                                        background.setBounds(0, 0, 96, 96);
                                                        background.draw(canvas);
                                                    }
                                                    Drawable foreground = ((AdaptiveIconDrawable) applicationIcon).getForeground();
                                                    if (foreground != null) {
                                                        foreground.setBounds(0, 0, 96, 96);
                                                        foreground.draw(canvas);
                                                    }
                                                } else {
                                                    applicationIcon.setBounds(0, 0, 96, 96);
                                                    applicationIcon.draw(canvas);
                                                }
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                                byteArray = byteArrayOutputStream.toByteArray();
                                            } catch (Exception unused6) {
                                                byteArray = null;
                                            }
                                            LinkedHashMap linkedHashMapM4615n = AbstractC2360w.m4615n(new C2239f("packageName", str210), new C2239f("name", str211));
                                            if (byteArray != null) {
                                                linkedHashMapM4615n.put("icon", byteArray);
                                            }
                                            arrayList.add(linkedHashMapM4615n);
                                        }
                                        mainActivity3.runOnUiThread(new RunnableC0094U(c1497l3, arrayList, 0));
                                        break;
                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                        MainActivity mainActivity7 = MainActivity.f6823T;
                                        mainActivity3.getClass();
                                        ArrayList arrayList2 = new ArrayList();
                                        try {
                                            PackageManager packageManager3 = mainActivity3.getPackageManager();
                                            List<ResolveInfo> listQueryIntentActivities2 = packageManager3.queryIntentActivities(new Intent("android.intent.action.CREATE_SHORTCUT"), 0);
                                            AbstractC3284h.m5897d(listQueryIntentActivities2, "queryIntentActivities(...)");
                                            for (ResolveInfo resolveInfo2 : listQueryIntentActivities2) {
                                                ActivityInfo activityInfo2 = resolveInfo2.activityInfo;
                                                if (activityInfo2 != null && (str111 = activityInfo2.packageName) != null && (str112 = activityInfo2.name) != null) {
                                                    try {
                                                        string4 = resolveInfo2.loadLabel(packageManager3).toString();
                                                    } catch (Throwable unused7) {
                                                        string4 = resolveInfo2.activityInfo.loadLabel(packageManager3).toString();
                                                    }
                                                    arrayList2.add(AbstractC2360w.m4614m(new C2239f("name", string4), new C2239f("package", str111), new C2239f("class", str112)));
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            Log.e("DroidLab.MainActivity", "Failed to query shortcut apps", th3);
                                        }
                                        final List listM4557c0 = AbstractC2349l.m4557c0(arrayList2, new C0110f(3));
                                        final int i113 = 0;
                                        mainActivity3.runOnUiThread(new Runnable() { // from class: C2.W
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i114 = i113;
                                                List list = listM4557c0;
                                                C1497l c1497l4 = c1497l3;
                                                switch (i114) {
                                                    case 0:
                                                        MainActivity mainActivity8 = MainActivity.f6823T;
                                                        c1497l4.m2709d(list);
                                                        break;
                                                    default:
                                                        MainActivity mainActivity9 = MainActivity.f6823T;
                                                        c1497l4.m2709d(list);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        MainActivity mainActivity8 = MainActivity.f6823T;
                                        AppWidgetHost appWidgetHost11 = C0337p1.f1581a;
                                        AbstractC3284h.m5898e(mainActivity3, "context");
                                        List<AppWidgetProviderInfo> installedProviders = AppWidgetManager.getInstance(mainActivity3).getInstalledProviders();
                                        if (installedProviders == null) {
                                            obj4 = C2357t.f8136i;
                                        } else {
                                            PackageManager packageManager4 = mainActivity3.getPackageManager();
                                            ArrayList arrayList3 = new ArrayList();
                                            for (AppWidgetProviderInfo appWidgetProviderInfo : installedProviders) {
                                                try {
                                                    String packageName = appWidgetProviderInfo.provider.getPackageName();
                                                    AbstractC3284h.m5897d(packageName, "getPackageName(...)");
                                                    String className = appWidgetProviderInfo.provider.getClassName();
                                                    AbstractC3284h.m5897d(className, "getClassName(...)");
                                                    String strLoadLabel = appWidgetProviderInfo.loadLabel(packageManager4);
                                                    if (strLoadLabel == null) {
                                                        strLoadLabel = packageName;
                                                    }
                                                    ApplicationInfo applicationInfo = packageManager4.getApplicationInfo(packageName, i19);
                                                    AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
                                                    packageManager = packageManager4;
                                                    try {
                                                        arrayList3.add(AbstractC2360w.m4614m(new C2239f("packageName", packageName), new C2239f("providerPackage", packageName), new C2239f("className", className), new C2239f("providerClass", className), new C2239f("label", strLoadLabel.toString()), new C2239f("appName", packageManager4.getApplicationLabel(applicationInfo).toString()), new C2239f("minWidthDp", Integer.valueOf(appWidgetProviderInfo.minWidth)), new C2239f("minHeightDp", Integer.valueOf(appWidgetProviderInfo.minHeight)), new C2239f("hasConfigureActivity", Boolean.valueOf(appWidgetProviderInfo.configure != null ? 1 : i19))));
                                                    } catch (Exception e110) {
                                                        e = e110;
                                                        Log.w("FloatWidgetManager", "Skipping provider " + appWidgetProviderInfo.provider + ": " + e.getMessage());
                                                    }
                                                } catch (Exception e111) {
                                                    e = e111;
                                                    packageManager = packageManager4;
                                                }
                                                packageManager4 = packageManager;
                                                i19 = 0;
                                            }
                                            obj4 = arrayList3;
                                        }
                                        mainActivity3.runOnUiThread(new RunnableC0095V(c1497l3, 0, obj4));
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    break;
                case 725865082:
                    if (str7.equals("toggleTaskbar")) {
                        C0279d3 c0279d7 = C0279d3.f1096w;
                        if (c0279d7 != null) {
                            c0279d7.f1100d.post(new RunnableC0235T2(c0279d7, 8));
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 746581438:
                    if (str7.equals("requestPermission")) {
                        String str57 = (String) c1522a.m2747A("permission");
                        String str58 = str57 == null ? "" : str57;
                        try {
                            switch (str58.hashCode()) {
                                case -1882128253:
                                    if (str58.equals("write_settings")) {
                                        Intent intent14 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS", Uri.parse("package:" + mainActivity.getPackageName()));
                                        intent14.addFlags(268435456);
                                        mainActivity.startActivity(intent14);
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                    c1497l.m2709d(Boolean.FALSE);
                                    return;
                                case -1367751899:
                                    if (!str58.equals("camera")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    if (AbstractC2686a.m5197l(mainActivity, "android.permission.CAMERA") == 0) {
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                    C1497l c1497l3 = mainActivity.f6857v;
                                    if (c1497l3 != null) {
                                        c1497l3.m2709d(Boolean.FALSE);
                                    }
                                    mainActivity.f6857v = c1497l;
                                    mainActivity.requestPermissions(new String[]{"android.permission.CAMERA"}, 101);
                                    return;
                                case -1091877496:
                                    if (!str58.equals("notification_listener")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    Intent intent15 = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                                    intent15.addFlags(268435456);
                                    mainActivity.startActivity(intent15);
                                    c1497l.m2709d(Boolean.TRUE);
                                    return;
                                case -1091287984:
                                    if (!str58.equals("overlay")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    Intent intent16 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + mainActivity.getPackageName()));
                                    intent16.addFlags(268435456);
                                    mainActivity.startActivity(intent16);
                                    c1497l.m2709d(Boolean.TRUE);
                                    return;
                                case -707913088:
                                    if (!str58.equals("phone_state")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    if (AbstractC2686a.m5197l(mainActivity, "android.permission.READ_PHONE_STATE") == 0) {
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                    C1497l c1497l4 = mainActivity.f6857v;
                                    if (c1497l4 != null) {
                                        c1497l4.m2709d(Boolean.FALSE);
                                    }
                                    mainActivity.f6857v = c1497l;
                                    mainActivity.requestPermissions(new String[]{"android.permission.READ_PHONE_STATE"}, 105);
                                    return;
                                case -699058361:
                                    if (!str58.equals("ignore_battery_optimizations")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    Intent intent17 = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
                                    intent17.addFlags(268435456);
                                    try {
                                        mainActivity.startActivity(intent17);
                                        break;
                                    } catch (Exception unused5) {
                                        Intent intent18 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                        intent18.setData(Uri.parse("package:" + mainActivity.getPackageName()));
                                        intent18.addFlags(268435456);
                                        try {
                                            mainActivity.startActivity(intent18);
                                            break;
                                        } catch (Exception unused6) {
                                        }
                                    }
                                    c1497l.m2709d(Boolean.TRUE);
                                    return;
                                case -567451565:
                                    if (!str58.equals("contacts")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    boolean z14 = AbstractC2686a.m5197l(mainActivity, "android.permission.READ_CONTACTS") == 0;
                                    boolean z15 = AbstractC2686a.m5197l(mainActivity, "android.permission.CALL_PHONE") == 0;
                                    if (z14 && z15) {
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                    C1497l c1497l5 = mainActivity.f6857v;
                                    if (c1497l5 != null) {
                                        c1497l5.m2709d(Boolean.FALSE);
                                    }
                                    mainActivity.f6857v = c1497l;
                                    mainActivity.requestPermissions(new String[]{"android.permission.READ_CONTACTS", "android.permission.CALL_PHONE"}, 108);
                                    return;
                                case -336366743:
                                    if (!str58.equals("schedule_exact_alarm")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    if (Build.VERSION.SDK_INT < 31) {
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                    Object systemService9 = mainActivity.getSystemService("alarm");
                                    AbstractC3284h.m5896c(systemService9, "null cannot be cast to non-null type android.app.AlarmManager");
                                    if (((AlarmManager) systemService9).canScheduleExactAlarms()) {
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                    try {
                                        Intent intent19 = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:" + mainActivity.getPackageName()));
                                        intent19.addFlags(268435456);
                                        mainActivity.startActivity(intent19);
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    } catch (Exception unused7) {
                                        Intent intent20 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                        intent20.setData(Uri.parse("package:" + mainActivity.getPackageName()));
                                        intent20.addFlags(268435456);
                                        mainActivity.startActivity(intent20);
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                case -213139122:
                                    if (!str58.equals("accessibility")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    Intent intent21 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                    intent21.addFlags(268435456);
                                    mainActivity.startActivity(intent21);
                                    c1497l.m2709d(Boolean.TRUE);
                                    return;
                                case 99610:
                                    if (!str58.equals("dnd")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    Intent intent22 = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
                                    intent22.addFlags(268435456);
                                    mainActivity.startActivity(intent22);
                                    c1497l.m2709d(Boolean.TRUE);
                                    return;
                                case 224189799:
                                    if (str58.equals("bubbles")) {
                                        AbstractC0388i.m917P(mainActivity, c1497l);
                                        return;
                                    } else {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                case 579954569:
                                    if (!str58.equals("post_notifications")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    if (Build.VERSION.SDK_INT < 33) {
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                    if (AbstractC2686a.m5197l(mainActivity, "android.permission.POST_NOTIFICATIONS") == 0) {
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                    C1497l c1497l6 = mainActivity.f6857v;
                                    if (c1497l6 != null) {
                                        c1497l6.m2709d(Boolean.FALSE);
                                    }
                                    mainActivity.f6857v = c1497l;
                                    mainActivity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 103);
                                    return;
                                case 1231505537:
                                    if (!str58.equals("app_settings")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    Intent intent23 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                    intent23.setData(Uri.parse("package:" + mainActivity.getPackageName()));
                                    intent23.addFlags(268435456);
                                    mainActivity.startActivity(intent23);
                                    c1497l.m2709d(Boolean.TRUE);
                                    return;
                                case 1250371713:
                                    if (!str58.equals("usage_stats")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    Intent intent24 = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
                                    intent24.addFlags(268435456);
                                    mainActivity.startActivity(intent24);
                                    c1497l.m2709d(Boolean.TRUE);
                                    return;
                                case 1400616655:
                                    if (!str58.equals("autostart_settings")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    } else {
                                        mainActivity.m4131v();
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                case 1563242527:
                                    if (!str58.equals("full_screen_intent")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    if (Build.VERSION.SDK_INT >= 34) {
                                        try {
                                            try {
                                                Intent intent25 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT", Uri.parse("package:" + mainActivity.getPackageName()));
                                                intent25.addFlags(268435456);
                                                mainActivity.startActivity(intent25);
                                            } catch (Exception unused8) {
                                                Intent intent26 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                intent26.setData(Uri.parse("package:" + mainActivity.getPackageName()));
                                                intent26.addFlags(268435456);
                                                mainActivity.startActivity(intent26);
                                            }
                                        } catch (Exception unused9) {
                                            Intent intent27 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                                            intent27.addFlags(268435456);
                                            mainActivity.startActivity(intent27);
                                        }
                                        break;
                                    }
                                    c1497l.m2709d(Boolean.TRUE);
                                    return;
                                case 1968882350:
                                    if (!str58.equals("bluetooth")) {
                                        c1497l.m2709d(Boolean.FALSE);
                                        return;
                                    }
                                    if (Build.VERSION.SDK_INT < 31) {
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                    if (AbstractC2686a.m5197l(mainActivity, "android.permission.BLUETOOTH_CONNECT") == 0) {
                                        c1497l.m2709d(Boolean.TRUE);
                                        return;
                                    }
                                    C1497l c1497l7 = mainActivity.f6857v;
                                    if (c1497l7 != null) {
                                        c1497l7.m2709d(Boolean.FALSE);
                                    }
                                    mainActivity.f6857v = c1497l;
                                    mainActivity.requestPermissions(new String[]{"android.permission.BLUETOOTH_CONNECT"}, 104);
                                    return;
                                default:
                                    c1497l.m2709d(Boolean.FALSE);
                                    return;
                            }
                        } catch (Exception e21) {
                            c1497l.m2707a("REQUEST_FAILED", e21.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 754699894:
                    if (str7.equals("openContact")) {
                        String str59 = (String) c1522a.m2747A("id");
                        if (str59 == null) {
                            str59 = "";
                        }
                        String str60 = (String) c1522a.m2747A("lookupKey");
                        String str61 = str60 == null ? "" : str60;
                        try {
                            Uri uriWithAppendedId = (str61.length() <= 0 || str59.length() <= 0) ? str59.length() > 0 ? ContentUris.withAppendedId(ContactsContract.Contacts.CONTENT_URI, Long.parseLong(str59)) : null : ContactsContract.Contacts.getLookupUri(Long.parseLong(str59), str61);
                            if (uriWithAppendedId == null) {
                                c1497l.m2707a("INVALID_CONTACT", "Contact URI build failed", null);
                                return;
                            }
                            Intent intent28 = new Intent("android.intent.action.VIEW", uriWithAppendedId);
                            intent28.addFlags(268435456);
                            mainActivity.startActivity(intent28);
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e22) {
                            c1497l.m2707a("OPEN_CONTACT_FAILED", e22.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 978035875:
                    if (str7.equals("isAppInstalled")) {
                        String str62 = (String) c1522a.m2747A("package");
                        c1497l.m2709d(Boolean.valueOf(mainActivity.m4127r(str62 == null ? "" : str62)));
                        return;
                    }
                    break;
                case 983435553:
                    if (str7.equals("rateApp")) {
                        try {
                            String packageName = mainActivity.getPackageName();
                            Intent intent29 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName));
                            intent29.addFlags(268435456);
                            if (intent29.resolveActivity(mainActivity.getPackageManager()) != null) {
                                mainActivity.startActivity(intent29);
                            } else {
                                Intent intent30 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName));
                                intent30.addFlags(268435456);
                                mainActivity.startActivity(intent30);
                            }
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e23) {
                            c1497l.m2707a("RATE_APP_FAILED", e23.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 986229491:
                    if (str7.equals("getActionOrbBackgroundStatus")) {
                        Integer num7 = (Integer) c1522a.m2747A("profileId");
                        int iIntValue4 = num7 != null ? num7.intValue() : 1;
                        AbstractC3284h.m5898e(mainActivity, "context");
                        File file8 = new File(mainActivity.getFilesDir(), iIntValue4 <= 1 ? "action_orb_background.jpg" : AbstractC0025a.m46h(iIntValue4, "action_orb_background_profile_", ".jpg"));
                        c1497l.m2709d(AbstractC2360w.m4613l(AbstractC1312d.m2370S("hasImage", Boolean.valueOf(file8.isFile() && file8.length() > 0))));
                        return;
                    }
                    break;
                case 994727145:
                    if (str7.equals("removeSideDeckBackgroundImage")) {
                        Integer num8 = (Integer) c1522a.m2747A("profileId");
                        c1497l.m2709d(Boolean.valueOf(AbstractC1541a.m2811Q(mainActivity, num8 != null ? num8.intValue() : 1)));
                        return;
                    }
                    break;
                case 1078375801:
                    if (str7.equals("bindAndConfigureAppWidget")) {
                        String str63 = (String) c1522a.m2747A("packageName");
                        if (str63 == null) {
                            str63 = "";
                        }
                        String str64 = (String) c1522a.m2747A("className");
                        String str65 = str64 == null ? "" : str64;
                        String str66 = (String) c1522a.m2747A("label");
                        if (str66 == null) {
                            str66 = str63;
                        }
                        AppWidgetHost appWidgetHost11 = C0337p1.f1581a;
                        AppWidgetHost appWidgetHostM775w = C0337p1.m775w(mainActivity);
                        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(mainActivity);
                        AppWidgetProviderInfo appWidgetProviderInfoM764l = C0337p1.m764l(mainActivity, str63, str65);
                        if (appWidgetProviderInfoM764l == null) {
                            c1497l.m2707a("PROVIDER_NOT_FOUND", "Widget provider info not found for " + str63 + "/" + str65, null);
                            return;
                        }
                        int iAllocateAppWidgetId = appWidgetHostM775w.allocateAppWidgetId();
                        ComponentName componentName = new ComponentName(str63, str65);
                        if (!appWidgetManager.bindAppWidgetIdIfAllowed(iAllocateAppWidgetId, componentName)) {
                            mainActivity.f6844O = c1497l;
                            mainActivity.f6845P = iAllocateAppWidgetId;
                            mainActivity.f6846Q = str63;
                            mainActivity.f6847R = str65;
                            mainActivity.f6848S = str66;
                            Intent intent31 = new Intent("android.appwidget.action.APPWIDGET_BIND");
                            intent31.putExtra("appWidgetId", iAllocateAppWidgetId);
                            intent31.putExtra("appWidgetProvider", componentName);
                            mainActivity.startActivityForResult(intent31, mainActivity.f6842M);
                            return;
                        }
                        if (appWidgetProviderInfoM764l.configure == null) {
                            String string3 = UUID.randomUUID().toString();
                            AbstractC3284h.m5897d(string3, "toString(...)");
                            c1497l.m2709d(AbstractC2360w.m4614m(AbstractC1312d.m2370S("success", Boolean.TRUE), AbstractC1312d.m2370S("id", string3), AbstractC1312d.m2370S("appWidgetId", Integer.valueOf(iAllocateAppWidgetId)), AbstractC1312d.m2370S("providerPackage", str63), AbstractC1312d.m2370S("packageName", str63), AbstractC1312d.m2370S("providerClass", str65), AbstractC1312d.m2370S("className", str65), AbstractC1312d.m2370S("label", str66)));
                            return;
                        }
                        mainActivity.f6844O = c1497l;
                        mainActivity.f6845P = iAllocateAppWidgetId;
                        mainActivity.f6846Q = str63;
                        mainActivity.f6847R = str65;
                        mainActivity.f6848S = str66;
                        try {
                            appWidgetHost = appWidgetHostM775w;
                            try {
                                appWidgetHost.startAppWidgetConfigureActivityForResult(mainActivity, iAllocateAppWidgetId, 0, mainActivity.f6843N, null);
                                return;
                            } catch (Exception e24) {
                                e = e24;
                                mainActivity2 = mainActivity;
                                mainActivity2.f6844O = null;
                                try {
                                    appWidgetHost.deleteAppWidgetId(iAllocateAppWidgetId);
                                    break;
                                } catch (Exception unused10) {
                                }
                                c1497l.m2707a("CONFIG_LAUNCH_FAILED", "Could not launch widget configuration: " + e.getMessage(), null);
                                return;
                            }
                        } catch (Exception e25) {
                            e = e25;
                            mainActivity2 = mainActivity;
                            appWidgetHost = appWidgetHostM775w;
                        }
                    }
                    break;
                case 1087286879:
                    if (str7.equals("updateVolumeKeySettings")) {
                        Boolean bool10 = (Boolean) c1522a.m2747A("enabled");
                        boolean zBooleanValue7 = bool10 != null ? bool10.booleanValue() : false;
                        String str67 = (String) c1522a.m2747A("upSingleAction");
                        if (str67 == null) {
                            str67 = "DEFAULT_VOLUME";
                        }
                        String str68 = (String) c1522a.m2747A("upSingleExtra");
                        Boolean bool11 = (Boolean) c1522a.m2747A("upSinglePassThrough");
                        boolean zBooleanValue8 = bool11 != null ? bool11.booleanValue() : false;
                        String str69 = (String) c1522a.m2747A("upDoubleAction");
                        if (str69 == null) {
                            str69 = "NONE";
                        }
                        String str70 = (String) c1522a.m2747A("upDoubleExtra");
                        Boolean bool12 = (Boolean) c1522a.m2747A("upDoublePassThrough");
                        boolean zBooleanValue9 = bool12 != null ? bool12.booleanValue() : false;
                        String str71 = (String) c1522a.m2747A("upTripleAction");
                        if (str71 == null) {
                            str71 = "NONE";
                        }
                        String str72 = (String) c1522a.m2747A("upTripleExtra");
                        Boolean bool13 = (Boolean) c1522a.m2747A("upTriplePassThrough");
                        boolean zBooleanValue10 = bool13 != null ? bool13.booleanValue() : false;
                        String str73 = (String) c1522a.m2747A("upLongAction");
                        if (str73 == null) {
                            str73 = "NONE";
                            str4 = str73;
                        } else {
                            str4 = "NONE";
                        }
                        String str74 = (String) c1522a.m2747A("upLongExtra");
                        Boolean bool14 = (Boolean) c1522a.m2747A("upLongPassThrough");
                        boolean zBooleanValue11 = bool14 != null ? bool14.booleanValue() : false;
                        String str75 = (String) c1522a.m2747A("downSingleAction");
                        if (str75 == null) {
                            str75 = "DEFAULT_VOLUME";
                        }
                        String str76 = str75;
                        String str77 = (String) c1522a.m2747A("downSingleExtra");
                        Boolean bool15 = (Boolean) c1522a.m2747A("downSinglePassThrough");
                        boolean zBooleanValue12 = bool15 != null ? bool15.booleanValue() : false;
                        String str78 = (String) c1522a.m2747A("downDoubleAction");
                        String str79 = str78 == null ? str4 : str78;
                        String str80 = (String) c1522a.m2747A("downDoubleExtra");
                        Boolean bool16 = (Boolean) c1522a.m2747A("downDoublePassThrough");
                        boolean zBooleanValue13 = bool16 != null ? bool16.booleanValue() : false;
                        String str81 = (String) c1522a.m2747A("downTripleAction");
                        String str82 = str81 == null ? str4 : str81;
                        String str83 = (String) c1522a.m2747A("downTripleExtra");
                        Boolean bool17 = (Boolean) c1522a.m2747A("downTriplePassThrough");
                        boolean zBooleanValue14 = bool17 != null ? bool17.booleanValue() : false;
                        String str84 = (String) c1522a.m2747A("downLongAction");
                        String str85 = str84 == null ? str4 : str84;
                        String str86 = (String) c1522a.m2747A("downLongExtra");
                        Boolean bool18 = (Boolean) c1522a.m2747A("downLongPassThrough");
                        boolean zBooleanValue15 = bool18 != null ? bool18.booleanValue() : false;
                        String str87 = (String) c1522a.m2747A("bothAction");
                        if (str87 != null) {
                            str4 = str87;
                        }
                        String str88 = (String) c1522a.m2747A("bothExtra");
                        Boolean bool19 = (Boolean) c1522a.m2747A("bothPassThrough");
                        boolean zBooleanValue16 = bool19 != null ? bool19.booleanValue() : false;
                        Boolean bool20 = (Boolean) c1522a.m2747A("passThrough");
                        boolean zBooleanValue17 = bool20 != null ? bool20.booleanValue() : false;
                        Number number8 = (Number) c1522a.m2747A("holdDurationMs");
                        long jLongValue3 = number8 != null ? number8.longValue() : 500L;
                        Boolean bool21 = (Boolean) c1522a.m2747A("hapticsEnabled");
                        boolean zBooleanValue18 = bool21 != null ? bool21.booleanValue() : true;
                        Boolean bool22 = (Boolean) c1522a.m2747A("disableDuringCalls");
                        boolean zBooleanValue19 = bool22 != null ? bool22.booleanValue() : false;
                        String str89 = str73;
                        Boolean bool23 = (Boolean) c1522a.m2747A("disableDuringMedia");
                        boolean zBooleanValue20 = bool23 != null ? bool23.booleanValue() : false;
                        SharedPreferences.Editor editorEdit3 = mainActivity.getSharedPreferences("droidlab_prefs", 0).edit();
                        editorEdit3.putBoolean("feature_volume_keys", zBooleanValue7);
                        editorEdit3.putBoolean("vol_keys_passthrough_enabled", zBooleanValue17);
                        editorEdit3.putBoolean("vol_keys_disable_during_calls", zBooleanValue19);
                        editorEdit3.putBoolean("vol_keys_disable_during_media", zBooleanValue20);
                        editorEdit3.putString("vol_keys_up_single_action", str67);
                        editorEdit3.putString("vol_keys_up_single_extra", str68);
                        editorEdit3.putBoolean("vol_keys_up_single_passthrough", zBooleanValue8);
                        editorEdit3.putString("vol_keys_up_double_action", str69);
                        editorEdit3.putString("vol_keys_up_double_extra", str70);
                        editorEdit3.putBoolean("vol_keys_up_double_passthrough", zBooleanValue9);
                        editorEdit3.putString("vol_keys_up_triple_action", str71);
                        editorEdit3.putString("vol_keys_up_triple_extra", str72);
                        editorEdit3.putBoolean("vol_keys_up_triple_passthrough", zBooleanValue10);
                        editorEdit3.putString("vol_keys_up_long_action", str89);
                        editorEdit3.putString("vol_keys_up_long_extra", str74);
                        editorEdit3.putBoolean("vol_keys_up_long_passthrough", zBooleanValue11);
                        editorEdit3.putString("vol_keys_down_single_action", str76);
                        editorEdit3.putString("vol_keys_down_single_extra", str77);
                        editorEdit3.putBoolean("vol_keys_down_single_passthrough", zBooleanValue12);
                        editorEdit3.putString("vol_keys_down_double_action", str79);
                        editorEdit3.putString("vol_keys_down_double_extra", str80);
                        editorEdit3.putBoolean("vol_keys_down_double_passthrough", zBooleanValue13);
                        editorEdit3.putString("vol_keys_down_triple_action", str82);
                        editorEdit3.putString("vol_keys_down_triple_extra", str83);
                        editorEdit3.putBoolean("vol_keys_down_triple_passthrough", zBooleanValue14);
                        editorEdit3.putString("vol_keys_down_long_action", str85);
                        editorEdit3.putString("vol_keys_down_long_extra", str86);
                        editorEdit3.putBoolean("vol_keys_down_long_passthrough", zBooleanValue15);
                        editorEdit3.putString("vol_keys_both_action", str4);
                        editorEdit3.putString("vol_keys_both_extra", str88);
                        editorEdit3.putBoolean("vol_keys_both_passthrough", zBooleanValue16);
                        editorEdit3.putLong("vol_keys_hold_duration_ms", jLongValue3);
                        editorEdit3.putBoolean("vol_keys_haptics_enabled", zBooleanValue18);
                        editorEdit3.apply();
                        C0339p3.f1592d0.m4370y(mainActivity).m783e();
                        TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                        if (tapAccessibilityService2 != null) {
                            tapAccessibilityService2.m4168i();
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1096944433:
                    if (str7.equals("updateSideDeckBackgroundPreview")) {
                        C0343q2 c0343q5 = C0343q2.f1666w;
                        if (c0343q5 != null) {
                            Number number9 = (Number) c1522a.m2747A("positionX");
                            float fFloatValue5 = number9 != null ? number9.floatValue() : 0.0f;
                            Number number10 = (Number) c1522a.m2747A("positionY");
                            float fFloatValue6 = number10 != null ? number10.floatValue() : 0.0f;
                            Number number11 = (Number) c1522a.m2747A("zoom");
                            float fFloatValue7 = number11 != null ? number11.floatValue() : 1.0f;
                            Number number12 = (Number) c1522a.m2747A("scrim");
                            float fFloatValue8 = number12 != null ? number12.floatValue() : 32.0f;
                            String str90 = (String) c1522a.m2747A("elementBg");
                            String str91 = (String) c1522a.m2747A("contentColor");
                            String str92 = (String) c1522a.m2747A("effect");
                            Number number13 = (Number) c1522a.m2747A("effectIntensity");
                            zM826y = c0343q5.m826y(fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue8, str90, str91, str92, number13 != null ? Float.valueOf(number13.floatValue()) : null);
                        } else {
                            zM826y = false;
                        }
                        c1497l.m2709d(Boolean.valueOf(zM826y));
                        return;
                    }
                    break;
                case 1119364715:
                    if (str7.equals("openPlayStoreSearch")) {
                        try {
                            String str93 = (String) c1522a.m2747A("query");
                            if (str93 == null) {
                                str93 = "icon pack";
                            }
                            Intent intent32 = new Intent("android.intent.action.VIEW", Uri.parse("market://search?q=" + Uri.encode(str93) + "&c=apps"));
                            intent32.addFlags(268435456);
                            if (intent32.resolveActivity(mainActivity.getPackageManager()) != null) {
                                mainActivity.startActivity(intent32);
                            } else {
                                Intent intent33 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/search?q=" + Uri.encode(str93) + "&c=apps"));
                                intent33.addFlags(268435456);
                                mainActivity.startActivity(intent33);
                            }
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e26) {
                            c1497l.m2707a("PLAY_STORE_SEARCH_FAILED", e26.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 1129456625:
                    if (str7.equals("setNotificationTickerPreview")) {
                        try {
                            Boolean bool24 = (Boolean) c1522a.m2747A("active");
                            c2148g.m4365s(mainActivity).m504o(bool24 != null ? bool24.booleanValue() : false, (Map) c1522a.m2747A("configs"));
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e27) {
                            c1497l.m2707a("NOTIFICATION_TICKER_SET_PREVIEW_FAILED", e27.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 1204873179:
                    if (str7.equals("getInitialRoute")) {
                        String str94 = f6826W;
                        if (str94 == null) {
                            c1497l.m2709d(null);
                            return;
                        } else {
                            c1497l.m2709d(AbstractC2360w.m4614m(AbstractC1312d.m2370S("route", str94), AbstractC1312d.m2370S("launchedFromBackground", Boolean.valueOf(f6827X))));
                            f6826W = null;
                            return;
                        }
                    }
                    break;
                case 1247084661:
                    if (str7.equals("triggerTestNotification")) {
                        final String str95 = (String) c1522a.m2747A("preset");
                        final String str96 = (String) c1522a.m2747A("style");
                        Integer num9 = (Integer) c1522a.m2747A("delayMs");
                        final int iIntValue5 = num9 != null ? num9.intValue() : 5000;
                        final Integer num10 = (Integer) c1522a.m2747A("profileId");
                        final Double d3 = (Double) c1522a.m2747A("cornerRadius");
                        final Boolean bool25 = (Boolean) c1522a.m2747A("customTimeoutEnabled");
                        final Double d4 = (Double) c1522a.m2747A("screenTimeoutSeconds");
                        Log.d("DroidLab:EdgeLighting", "[MainActivity] triggerTestNotification received: customTimeoutEnabled=" + bool25 + ", screenTimeoutSeconds=" + d4 + ", delayMs=" + iIntValue5);
                        try {
                            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: C2.L
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MainActivity mainActivity3 = MainActivity.f6823T;
                                    MainActivity mainActivity4 = this.f242i;
                                    Object systemService10 = mainActivity4.getSystemService("notification");
                                    AbstractC3284h.m5896c(systemService10, "null cannot be cast to non-null type android.app.NotificationManager");
                                    NotificationManager notificationManager3 = (NotificationManager) systemService10;
                                    NotificationChannel notificationChannel = new NotificationChannel("sidetap_test_channel", "Test Notifications", 4);
                                    notificationChannel.setDescription("Used to verify Edge Lighting lockscreen glows");
                                    notificationChannel.enableVibration(true);
                                    notificationManager3.createNotificationChannel(notificationChannel);
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("is_test_notification", true);
                                    bundle.putString("preset", str95);
                                    bundle.putString("style", str96);
                                    Integer num11 = num10;
                                    if (num11 != null) {
                                        bundle.putInt("profile_id", num11.intValue());
                                    }
                                    Double d5 = d3;
                                    if (d5 != null) {
                                        bundle.putDouble("corner_radius", d5.doubleValue());
                                    }
                                    Boolean bool26 = bool25;
                                    if (bool26 != null) {
                                        bundle.putBoolean("custom_timeout_enabled", bool26.booleanValue());
                                    }
                                    Double d6 = d4;
                                    if (d6 != null) {
                                        bundle.putDouble("screen_timeout_seconds", d6.doubleValue());
                                    }
                                    Log.d("DroidLab:EdgeLighting", "[MainActivity] Posting test notification 777 after " + iIntValue5 + "ms delay...");
                                    Intent intent34 = new Intent(mainActivity4, (Class<?>) MainActivity.class);
                                    intent34.addFlags(805306368);
                                    PendingIntent activity = PendingIntent.getActivity(mainActivity4, 777, intent34, 201326592);
                                    Notification notificationBuild = new Notification.Builder(mainActivity4, "sidetap_test_channel").setContentTitle("Test Notification").setContentText("Testing Edge Lighting lockscreen glow...").setSmallIcon(R.drawable.ic_stat_logo).setContentIntent(activity).setFullScreenIntent(activity, true).setPriority(2).setDefaults(-1).addExtras(bundle).setAutoCancel(true).build();
                                    AbstractC3284h.m5897d(notificationBuild, "build(...)");
                                    notificationManager3.notify(777, notificationBuild);
                                }
                            }, iIntValue5);
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e28) {
                            c1497l.m2707a("TEST_NOTIF_FAILED", e28.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 1296168061:
                    if (str7.equals("togglePinClipboardEntry")) {
                        String str97 = (String) c1522a.m2747A("id");
                        String str98 = str97 == null ? "" : str97;
                        if (str98.length() > 0) {
                            Object obj4 = C0291g0.f1161p;
                            if (C2148g.m4344K(mainActivity, str98)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        } else {
                            z5 = false;
                        }
                        c1497l.m2709d(Boolean.valueOf(z5));
                        return;
                    }
                    break;
                case 1332141505:
                    if (str7.equals("triggerEdgeLighting")) {
                        String str99 = (String) c1522a.m2747A("preset");
                        String str100 = (String) c1522a.m2747A("style");
                        Integer num11 = (Integer) c1522a.m2747A("profileId");
                        Double d5 = (Double) c1522a.m2747A("cornerRadius");
                        Float fValueOf = d5 != null ? Float.valueOf((float) d5.doubleValue()) : null;
                        Boolean bool26 = (Boolean) c1522a.m2747A("customTimeoutEnabled");
                        Double d6 = (Double) c1522a.m2747A("screenTimeoutSeconds");
                        try {
                            C0321m0.m692h(new C0321m0(mainActivity), str99, str100, null, null, null, false, null, num11, fValueOf, bool26, d6 != null ? Float.valueOf((float) d6.doubleValue()) : null, 124);
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e29) {
                            c1497l.m2707a("EDGE_LIGHT_FAILED", e29.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 1346465945:
                    if (str7.equals("executeStudioRoutine")) {
                        String str101 = (String) c1522a.m2747A("routineId");
                        String str102 = str101 == null ? "" : str101;
                        if (str102.length() > 0) {
                            new C0112g(mainActivity).m307o(str102, true);
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1408545690:
                    if (str7.equals("launchAppBubble")) {
                        String str103 = (String) c1522a.m2747A("package");
                        String str104 = str103 == null ? "" : str103;
                        Boolean bool27 = (Boolean) c1522a.m2747A("autoExpand");
                        boolean zBooleanValue21 = bool27 != null ? bool27.booleanValue() : false;
                        Boolean bool28 = (Boolean) c1522a.m2747A("suppressNotification");
                        boolean zBooleanValue22 = bool28 != null ? bool28.booleanValue() : true;
                        if (str104.length() > 0) {
                            c1497l.m2709d(Boolean.valueOf(AbstractC0388i.m905D(mainActivity, str104, zBooleanValue21, zBooleanValue22)));
                            return;
                        } else {
                            c1497l.m2709d(Boolean.FALSE);
                            return;
                        }
                    }
                    break;
                case 1410082189:
                    if (str7.equals("refreshFloatPinNotes")) {
                        AbstractC0225R0.m536l(mainActivity);
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1438275361:
                    if (str7.equals("getKineticGlassDockImageStatus")) {
                        AbstractC3284h.m5898e(mainActivity, "context");
                        File file9 = new File(mainActivity.getFilesDir(), "kinetic_glass_dock.jpg");
                        c1497l.m2709d(AbstractC2360w.m4613l(AbstractC1312d.m2370S("hasImage", Boolean.valueOf(file9.isFile() && file9.length() > 0))));
                        return;
                    }
                    break;
                case 1468655659:
                    if (str7.equals("launchFloatWeb")) {
                        AbstractC0262a1.m622q(mainActivity, (String) c1522a.m2747A("url"));
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1488689477:
                    if (str7.equals("syncStudioTrial")) {
                        Number number14 = (Number) c1522a.m2747A("trialStartMs");
                        long jLongValue4 = number14 != null ? number14.longValue() : 0L;
                        Boolean bool29 = (Boolean) c1522a.m2747A("isStudioTrialActive");
                        mainActivity.getSharedPreferences("droidlab_prefs", 0).edit().putLong("droidlab_studio_trial_start", jLongValue4).putBoolean("droidlab_studio_trial_active", bool29 != null ? bool29.booleanValue() : false).apply();
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1527699081:
                    if (str7.equals("testFlashNotification")) {
                        String str105 = (String) c1522a.m2747A("effect");
                        if (str105 == null) {
                            str105 = "blink";
                        }
                        try {
                            C0377z0.m888b(mainActivity, str105, false);
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e30) {
                            c1497l.m2707a("TEST_FLASH_FAILED", e30.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 1552518911:
                    if (str7.equals("getKineticGlassDockPreviewImage")) {
                        AbstractC3284h.m5898e(mainActivity, "context");
                        final File file10 = new File(mainActivity.getFilesDir(), "kinetic_glass_dock.jpg");
                        if (!file10.isFile()) {
                            c1497l.m2709d(null);
                            return;
                        } else {
                            final int i18 = 1;
                            mainActivity.f6849n.execute(new Runnable() { // from class: C2.M
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i19 = i18;
                                    final int i110 = 4;
                                    final C1497l c1497l8 = c1497l;
                                    MainActivity mainActivity3 = mainActivity;
                                    File file11 = file10;
                                    switch (i19) {
                                        case 0:
                                            MainActivity mainActivity4 = MainActivity.f6823T;
                                            final int i111 = 0;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l8, AbstractC3159b.m5800t(file11), i111));
                                            } catch (Exception e110) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i112 = i111;
                                                        Exception exc = e110;
                                                        C1497l c1497l9 = c1497l8;
                                                        switch (i112) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l9.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l9.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l9.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l9.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l9.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case 1:
                                            MainActivity mainActivity5 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l8, AbstractC3159b.m5800t(file11), 6));
                                            } catch (Exception e111) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i112 = i110;
                                                        Exception exc = e111;
                                                        C1497l c1497l9 = c1497l8;
                                                        switch (i112) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l9.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l9.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l9.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l9.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l9.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                            final int i112 = 1;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l8, AbstractC3159b.m5800t(file11), i112));
                                            } catch (Exception e112) {
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i113 = i112;
                                                        Exception exc = e112;
                                                        C1497l c1497l9 = c1497l8;
                                                        switch (i113) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l9.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l9.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l9.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l9.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l9.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l8, AbstractC3159b.m5800t(file11), 5));
                                            } catch (Exception e113) {
                                                final int i113 = 3;
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i114 = i113;
                                                        Exception exc = e113;
                                                        C1497l c1497l9 = c1497l8;
                                                        switch (i114) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l9.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l9.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l9.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l9.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l9.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            break;
                                        default:
                                            MainActivity mainActivity8 = MainActivity.f6823T;
                                            try {
                                                mainActivity3.runOnUiThread(new RunnableC0092S(c1497l8, AbstractC3159b.m5800t(file11), i110));
                                            } catch (Exception e114) {
                                                final int i114 = 2;
                                                mainActivity3.runOnUiThread(new Runnable() { // from class: C2.T
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int i115 = i114;
                                                        Exception exc = e114;
                                                        C1497l c1497l9 = c1497l8;
                                                        switch (i115) {
                                                            case 0:
                                                                MainActivity mainActivity9 = MainActivity.f6823T;
                                                                c1497l9.m2707a("ACTION_ORB_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case 1:
                                                                MainActivity mainActivity10 = MainActivity.f6823T;
                                                                c1497l9.m2707a("SIDE_DECK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                MainActivity mainActivity11 = MainActivity.f6823T;
                                                                c1497l9.m2707a("KINETIC_GLASS_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                MainActivity mainActivity12 = MainActivity.f6823T;
                                                                c1497l9.m2707a("NIGHTSTAND_WALLPAPER_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                            default:
                                                                MainActivity mainActivity13 = MainActivity.f6823T;
                                                                c1497l9.m2707a("KINETIC_DOCK_PREVIEW_FAILED", exc.getMessage(), null);
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    }
                    break;
                case 1574818624:
                    if (str7.equals("getNightstandWallpaperStatus")) {
                        Boolean bool30 = (Boolean) c1522a.m2747A("isPortrait");
                        boolean zBooleanValue23 = bool30 != null ? bool30.booleanValue() : false;
                        c1497l.m2709d(AbstractC2360w.m4614m(AbstractC1312d.m2370S("hasImage", Boolean.valueOf(AbstractC2686a.m5171A(mainActivity, zBooleanValue23, false))), AbstractC1312d.m2370S("hasAnyImage", Boolean.valueOf(AbstractC2686a.m5171A(mainActivity, zBooleanValue23, true)))));
                        return;
                    }
                    break;
                case 1588986395:
                    if (str7.equals("searchContacts")) {
                        String str106 = (String) c1522a.m2747A("query");
                        mainActivity.f6849n.execute(new RunnableC0108e(mainActivity, str106 == null ? "" : str106, c1497l, 2));
                        return;
                    }
                    break;
                case 1599954589:
                    if (str7.equals("getAudioDevices")) {
                        final int i19 = 1;
                        mainActivity.f6849n.execute(new Runnable(mainActivity) { // from class: C2.J

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ MainActivity f235j;

                            {
                                this.f235j = mainActivity;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte[] byteArray;
                                String str110;
                                String string4;
                                String str111;
                                String str112;
                                String string5;
                                Object obj5;
                                PackageManager packageManager;
                                int i110 = i19;
                                final C1497l c1497l8 = c1497l;
                                MainActivity mainActivity3 = this.f235j;
                                int i111 = 0;
                                switch (i110) {
                                    case 0:
                                        MainActivity mainActivity4 = MainActivity.f6823T;
                                        try {
                                            final List listM4123n = mainActivity3.m4123n();
                                            final int i112 = 1;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.W
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i114 = i112;
                                                    List list = listM4123n;
                                                    C1497l c1497l9 = c1497l8;
                                                    switch (i114) {
                                                        case 0:
                                                            MainActivity mainActivity8 = MainActivity.f6823T;
                                                            c1497l9.m2709d(list);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity9 = MainActivity.f6823T;
                                                            c1497l9.m2709d(list);
                                                            break;
                                                    }
                                                }
                                            });
                                        } catch (Throwable th) {
                                            Log.e("DroidLab.MainActivity", "Failed in getInstalledApps", th);
                                            final int i113 = 1;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.X
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i114 = i113;
                                                    C2357t c2357t = C2357t.f8136i;
                                                    C1497l c1497l9 = c1497l8;
                                                    switch (i114) {
                                                        case 0:
                                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                                            c1497l9.m2709d(c2357t);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                                            c1497l9.m2709d(c2357t);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        break;
                                    case 1:
                                        MainActivity mainActivity5 = MainActivity.f6823T;
                                        try {
                                            mainActivity3.runOnUiThread(new RunnableC0094U(c1497l8, mainActivity3.m4122m(), 2));
                                        } catch (Throwable th2) {
                                            Log.e("DroidLab.MainActivity", "Failed in getAudioDevices", th2);
                                            final int i114 = 0;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.X
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i115 = i114;
                                                    C2357t c2357t = C2357t.f8136i;
                                                    C1497l c1497l9 = c1497l8;
                                                    switch (i115) {
                                                        case 0:
                                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                                            c1497l9.m2709d(c2357t);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                                            c1497l9.m2709d(c2357t);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        break;
                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                        MainActivity mainActivity6 = MainActivity.f6823T;
                                        Context context = C0346r1.f1742d.m4369x(mainActivity3).f1745a;
                                        PackageManager packageManager2 = context.getPackageManager();
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        for (Intent intent110 : C0346r1.f1744f) {
                                            try {
                                                List<ResolveInfo> listQueryIntentActivities = packageManager2.queryIntentActivities(intent110, 128);
                                                AbstractC3284h.m5897d(listQueryIntentActivities, "queryIntentActivities(...)");
                                                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                                                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                                                    if (activityInfo != null && (str110 = activityInfo.packageName) != null && !str110.equals(context.getPackageName())) {
                                                        try {
                                                            string4 = resolveInfo.loadLabel(packageManager2).toString();
                                                        } catch (Exception unused11) {
                                                            string4 = str110;
                                                        }
                                                        if (linkedHashMap.containsKey(str110)) {
                                                            continue;
                                                        } else {
                                                            linkedHashMap.put(str110, string4);
                                                        }
                                                    }
                                                }
                                            } catch (Exception e210) {
                                                Log.w("DroidLab.IconPack", "Error querying intent: " + intent110.getAction(), e210);
                                            }
                                            break;
                                        }
                                        ArrayList arrayList = new ArrayList();
                                        for (Map.Entry entry : AbstractC2349l.m4557c0(linkedHashMap.entrySet(), new C0281e0(1))) {
                                            String str210 = (String) entry.getKey();
                                            String str211 = (String) entry.getValue();
                                            try {
                                                Drawable applicationIcon = context.getPackageManager().getApplicationIcon(str210);
                                                AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
                                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
                                                AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
                                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                                if (applicationIcon instanceof AdaptiveIconDrawable) {
                                                    Drawable background = ((AdaptiveIconDrawable) applicationIcon).getBackground();
                                                    if (background != null) {
                                                        background.setBounds(0, 0, 96, 96);
                                                        background.draw(canvas);
                                                    }
                                                    Drawable foreground = ((AdaptiveIconDrawable) applicationIcon).getForeground();
                                                    if (foreground != null) {
                                                        foreground.setBounds(0, 0, 96, 96);
                                                        foreground.draw(canvas);
                                                    }
                                                } else {
                                                    applicationIcon.setBounds(0, 0, 96, 96);
                                                    applicationIcon.draw(canvas);
                                                }
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                                byteArray = byteArrayOutputStream.toByteArray();
                                            } catch (Exception unused12) {
                                                byteArray = null;
                                            }
                                            LinkedHashMap linkedHashMapM4615n = AbstractC2360w.m4615n(new C2239f("packageName", str210), new C2239f("name", str211));
                                            if (byteArray != null) {
                                                linkedHashMapM4615n.put("icon", byteArray);
                                            }
                                            arrayList.add(linkedHashMapM4615n);
                                        }
                                        mainActivity3.runOnUiThread(new RunnableC0094U(c1497l8, arrayList, 0));
                                        break;
                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                        MainActivity mainActivity7 = MainActivity.f6823T;
                                        mainActivity3.getClass();
                                        ArrayList arrayList2 = new ArrayList();
                                        try {
                                            PackageManager packageManager3 = mainActivity3.getPackageManager();
                                            List<ResolveInfo> listQueryIntentActivities2 = packageManager3.queryIntentActivities(new Intent("android.intent.action.CREATE_SHORTCUT"), 0);
                                            AbstractC3284h.m5897d(listQueryIntentActivities2, "queryIntentActivities(...)");
                                            for (ResolveInfo resolveInfo2 : listQueryIntentActivities2) {
                                                ActivityInfo activityInfo2 = resolveInfo2.activityInfo;
                                                if (activityInfo2 != null && (str111 = activityInfo2.packageName) != null && (str112 = activityInfo2.name) != null) {
                                                    try {
                                                        string5 = resolveInfo2.loadLabel(packageManager3).toString();
                                                    } catch (Throwable unused13) {
                                                        string5 = resolveInfo2.activityInfo.loadLabel(packageManager3).toString();
                                                    }
                                                    arrayList2.add(AbstractC2360w.m4614m(new C2239f("name", string5), new C2239f("package", str111), new C2239f("class", str112)));
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            Log.e("DroidLab.MainActivity", "Failed to query shortcut apps", th3);
                                        }
                                        final List listM4557c0 = AbstractC2349l.m4557c0(arrayList2, new C0110f(3));
                                        final int i115 = 0;
                                        mainActivity3.runOnUiThread(new Runnable() { // from class: C2.W
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i116 = i115;
                                                List list = listM4557c0;
                                                C1497l c1497l9 = c1497l8;
                                                switch (i116) {
                                                    case 0:
                                                        MainActivity mainActivity8 = MainActivity.f6823T;
                                                        c1497l9.m2709d(list);
                                                        break;
                                                    default:
                                                        MainActivity mainActivity9 = MainActivity.f6823T;
                                                        c1497l9.m2709d(list);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        MainActivity mainActivity8 = MainActivity.f6823T;
                                        AppWidgetHost appWidgetHost12 = C0337p1.f1581a;
                                        AbstractC3284h.m5898e(mainActivity3, "context");
                                        List<AppWidgetProviderInfo> installedProviders = AppWidgetManager.getInstance(mainActivity3).getInstalledProviders();
                                        if (installedProviders == null) {
                                            obj5 = C2357t.f8136i;
                                        } else {
                                            PackageManager packageManager4 = mainActivity3.getPackageManager();
                                            ArrayList arrayList3 = new ArrayList();
                                            for (AppWidgetProviderInfo appWidgetProviderInfo : installedProviders) {
                                                try {
                                                    String packageName2 = appWidgetProviderInfo.provider.getPackageName();
                                                    AbstractC3284h.m5897d(packageName2, "getPackageName(...)");
                                                    String className = appWidgetProviderInfo.provider.getClassName();
                                                    AbstractC3284h.m5897d(className, "getClassName(...)");
                                                    String strLoadLabel = appWidgetProviderInfo.loadLabel(packageManager4);
                                                    if (strLoadLabel == null) {
                                                        strLoadLabel = packageName2;
                                                    }
                                                    ApplicationInfo applicationInfo = packageManager4.getApplicationInfo(packageName2, i111);
                                                    AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
                                                    packageManager = packageManager4;
                                                    try {
                                                        arrayList3.add(AbstractC2360w.m4614m(new C2239f("packageName", packageName2), new C2239f("providerPackage", packageName2), new C2239f("className", className), new C2239f("providerClass", className), new C2239f("label", strLoadLabel.toString()), new C2239f("appName", packageManager4.getApplicationLabel(applicationInfo).toString()), new C2239f("minWidthDp", Integer.valueOf(appWidgetProviderInfo.minWidth)), new C2239f("minHeightDp", Integer.valueOf(appWidgetProviderInfo.minHeight)), new C2239f("hasConfigureActivity", Boolean.valueOf(appWidgetProviderInfo.configure != null ? 1 : i111))));
                                                    } catch (Exception e110) {
                                                        e = e110;
                                                        Log.w("FloatWidgetManager", "Skipping provider " + appWidgetProviderInfo.provider + ": " + e.getMessage());
                                                    }
                                                } catch (Exception e111) {
                                                    e = e111;
                                                    packageManager = packageManager4;
                                                }
                                                packageManager4 = packageManager;
                                                i111 = 0;
                                            }
                                            obj5 = arrayList3;
                                        }
                                        mainActivity3.runOnUiThread(new RunnableC0095V(c1497l8, 0, obj5));
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    break;
                case 1632036708:
                    if (str7.equals("disposeActionPulse")) {
                        C0376z c0376zM4367v2 = C0376z.f1869r.m4367v(mainActivity);
                        c0376zM4367v2.f1872b.post(new RunnableC0356u(c0376zM4367v2, 3));
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1649282539:
                    if (str7.equals("getKineticGlassStatus")) {
                        AbstractC3284h.m5898e(mainActivity, "context");
                        File file11 = new File(mainActivity.getFilesDir(), "kinetic_glass_source.jpg");
                        C2239f c2239fM2370S = AbstractC1312d.m2370S("hasImage", Boolean.valueOf(file11.isFile() && file11.length() > 0));
                        String[] strArr = KineticGlassWallpaperService.f6905i;
                        c1497l.m2709d(AbstractC2360w.m4614m(c2239fM2370S, AbstractC1312d.m2370S("isActive", Boolean.valueOf(AbstractC2686a.m5172B(mainActivity)))));
                        return;
                    }
                    break;
                case 1710170771:
                    if (str7.equals("stopActionOrbBackgroundPreview")) {
                        boolean z16 = GestureDetectionService.f6735O0;
                        GestureDetectionService gestureDetectionServiceM2803I4 = AbstractC1541a.m2803I();
                        if (gestureDetectionServiceM2803I4 != null && (c0340q3 = gestureDetectionServiceM2803I4.f6743C) != null) {
                            c0340q3.m800l();
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1734424091:
                    if (str7.equals("previewActionPulse")) {
                        String str107 = (String) c1522a.m2747A("actionId");
                        if (str107 == null) {
                            str107 = "TOGGLE_FLASHLIGHT";
                        }
                        C0376z.f1869r.m4367v(mainActivity).m883o(str107, (String) c1522a.m2747A("extraData"), (String) c1522a.m2747A("style"));
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1834580723:
                    if (str7.equals("setNightstandLastFace")) {
                        Integer num12 = (Integer) c1522a.m2747A("lastFace");
                        int iIntValue6 = num12 != null ? num12.intValue() : 22;
                        AbstractC3284h.m5898e(mainActivity, "ctx");
                        if (AbstractC1312d.f4761c == null) {
                            i4 = 0;
                            SharedPreferences sharedPreferences2 = mainActivity.getApplicationContext().getSharedPreferences("nightstand", 0);
                            AbstractC3284h.m5897d(sharedPreferences2, "getSharedPreferences(...)");
                            AbstractC1312d.f4761c = sharedPreferences2;
                        } else {
                            i4 = 0;
                        }
                        if (AbstractC1312d.f4762d == null) {
                            SharedPreferences sharedPreferences3 = mainActivity.getApplicationContext().getSharedPreferences("droidlab_prefs", i4);
                            AbstractC3284h.m5897d(sharedPreferences3, "getSharedPreferences(...)");
                            AbstractC1312d.f4762d = sharedPreferences3;
                        }
                        SharedPreferences sharedPreferences4 = AbstractC1312d.f4761c;
                        if (sharedPreferences4 == null) {
                            AbstractC3284h.m5903j("sp");
                            throw null;
                        }
                        sharedPreferences4.edit().putInt("last_face", iIntValue6).apply();
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1844404967:
                    if (str7.equals("flutterReady")) {
                        f6825V = true;
                        String str108 = f6828Y;
                        if (str108 != null) {
                            HashMap map2 = new HashMap();
                            map2.put("feature", str108);
                            int i20 = f6829Z;
                            if (i20 != 0) {
                                map2.put("appWidgetId", Integer.valueOf(i20));
                            }
                            C1530i c1530i = mainActivity.f6858w;
                            if (c1530i != null) {
                                c1530i.m2771b(map2);
                            }
                            f6828Y = null;
                            f6829Z = 0;
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1849706483:
                    String str109 = "DroidLab.MainActivity";
                    if (str7.equals("startService")) {
                        Double d7 = (Double) c1522a.m2747A("sensitivity");
                        float fDoubleValue = d7 != null ? (float) d7.doubleValue() : 50.0f;
                        String str110 = (String) c1522a.m2747A("action");
                        if (str110 == null) {
                            str110 = "TOGGLE_FLASHLIGHT";
                        }
                        String str111 = (String) c1522a.m2747A("actionExtra");
                        Boolean bool31 = (Boolean) c1522a.m2747A("pocketDetection");
                        boolean zBooleanValue24 = bool31 != null ? bool31.booleanValue() : true;
                        Double d8 = (Double) c1522a.m2747A("calibratedIntensity");
                        float fDoubleValue2 = d8 != null ? (float) d8.doubleValue() : 5.0f;
                        Double d9 = (Double) c1522a.m2747A("calibratedInterval");
                        float fDoubleValue3 = d9 != null ? (float) d9.doubleValue() : 280.0f;
                        Double d10 = (Double) c1522a.m2747A("calibratedMinGyro");
                        float f = fDoubleValue3;
                        float fDoubleValue4 = d10 != null ? (float) d10.doubleValue() : 0.15f;
                        Double d11 = (Double) c1522a.m2747A("calibratedMaxGyro");
                        float f4 = fDoubleValue4;
                        float fDoubleValue5 = d11 != null ? (float) d11.doubleValue() : 6.0f;
                        Number number15 = (Number) c1522a.m2747A("calibratedMaxPeakWidth");
                        long jLongValue5 = number15 != null ? number15.longValue() : 75L;
                        Map map3 = (Map) c1522a.m2747A("enabledFeatures");
                        if (map3 == null) {
                            map3 = c2358u;
                        }
                        Map map4 = (Map) c1522a.m2747A("featureConfigs");
                        if (map4 == null) {
                            map4 = c2358u;
                        }
                        float f5 = fDoubleValue5;
                        Boolean bool32 = (Boolean) c1522a.m2747A("isTrialExpired");
                        boolean zBooleanValue25 = bool32 != null ? bool32.booleanValue() : false;
                        float f6 = fDoubleValue2;
                        Number number16 = (Number) c1522a.m2747A("trialStartTimeMs");
                        String str112 = str110;
                        long jLongValue6 = number16 != null ? number16.longValue() : 0L;
                        Log.d(str109, "startService called: enabledFeatures=" + map3);
                        SharedPreferences sharedPreferences5 = mainActivity.getSharedPreferences("droidlab_prefs", 0);
                        SharedPreferences sharedPreferences6 = mainActivity.getSharedPreferences("FlutterSharedPreferences", 0);
                        SharedPreferences.Editor editorEdit4 = sharedPreferences5.edit();
                        editorEdit4.putBoolean("service_active", true);
                        editorEdit4.putBoolean("is_trial_expired", zBooleanValue25);
                        editorEdit4.putLong("trial_start_time", jLongValue6);
                        Iterator it2 = map3.entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            Iterator it3 = it2;
                            String str113 = (String) entry.getKey();
                            boolean zBooleanValue26 = ((Boolean) entry.getValue()).booleanValue();
                            Map map5 = map3;
                            if (AbstractC3284h.m5894a(str113, "action_pulse")) {
                                Object obj5 = map4.get("action_pulse_pill_enabled");
                                Boolean bool33 = obj5 instanceof Boolean ? (Boolean) obj5 : null;
                                boolean zBooleanValue27 = bool33 != null ? bool33.booleanValue() : sharedPreferences5.getBoolean("feature_config_action_pulse_pill_enabled", true);
                                Object obj6 = map4.get("action_pulse_wavy_overlay_enabled");
                                boolean z17 = zBooleanValue27;
                                Boolean bool34 = obj6 instanceof Boolean ? (Boolean) obj6 : null;
                                editorEdit4.putBoolean(AbstractC0025a.m58t(str8, str113), zBooleanValue26 && (z17 || (bool34 != null ? bool34.booleanValue() : sharedPreferences5.getBoolean("feature_config_action_pulse_wavy_overlay_enabled", true))));
                            } else {
                                editorEdit4.putBoolean(str8 + str113, zBooleanValue26);
                            }
                            map3 = map5;
                            it2 = it3;
                            str109 = str109;
                        }
                        String str114 = str109;
                        Map map6 = map3;
                        for (Map.Entry entry2 : map4.entrySet()) {
                            String str115 = (String) entry2.getKey();
                            Object value = entry2.getValue();
                            if (value instanceof Boolean) {
                                editorEdit4.putBoolean(AbstractC0025a.m58t(str9, str115), ((Boolean) value).booleanValue());
                            } else if (value instanceof Float) {
                                editorEdit4.putFloat(AbstractC0025a.m58t(str9, str115), ((Number) value).floatValue());
                            } else if (value instanceof Double) {
                                editorEdit4.putFloat(AbstractC0025a.m58t(str9, str115), (float) ((Number) value).doubleValue());
                            } else if (value instanceof Integer) {
                                editorEdit4.putInt(AbstractC0025a.m58t(str9, str115), ((Number) value).intValue());
                            } else if (value instanceof Long) {
                                editorEdit4.putLong(AbstractC0025a.m58t(str9, str115), ((Number) value).longValue());
                            } else if (value instanceof Number) {
                                editorEdit4.putFloat(AbstractC0025a.m58t(str9, str115), ((Number) value).floatValue());
                            } else if (value instanceof String) {
                                editorEdit4.putString(AbstractC0025a.m58t(str9, str115), (String) value);
                            } else if (value instanceof List) {
                                editorEdit4.putString(str9 + str115, AbstractC2349l.m4551W(AbstractC2349l.m4545Q((Iterable) value), ",", null, null, null, 62));
                            }
                        }
                        editorEdit4.apply();
                        SharedPreferences.Editor editorEdit5 = sharedPreferences6.edit();
                        editorEdit5.putBoolean("flutter.service_active", true);
                        editorEdit5.putBoolean("flutter.master_active", true);
                        editorEdit5.apply();
                        Intent intent34 = new Intent(mainActivity, (Class<?>) GestureDetectionService.class);
                        intent34.setAction("ACTION_START");
                        intent34.putExtra("SENSITIVITY", fDoubleValue);
                        intent34.putExtra("ACTION", str112);
                        intent34.putExtra("ACTION_EXTRA", str111);
                        intent34.putExtra("POCKET_DETECTION", zBooleanValue24);
                        intent34.putExtra("CALIBRATED_INTENSITY", f6);
                        intent34.putExtra("CALIBRATED_INTERVAL", f);
                        intent34.putExtra("CALIBRATED_MIN_GYRO", f4);
                        intent34.putExtra("CALIBRATED_MAX_GYRO", f5);
                        intent34.putExtra("CALIBRATED_MAX_PEAK_WIDTH", jLongValue5);
                        intent34.putExtra("IS_TRIAL_EXPIRED", zBooleanValue25);
                        intent34.putExtra("TRIAL_START_TIME", jLongValue6);
                        Bundle bundle = new Bundle();
                        for (Map.Entry entry3 : map6.entrySet()) {
                            bundle.putBoolean((String) entry3.getKey(), ((Boolean) entry3.getValue()).booleanValue());
                        }
                        intent34.putExtra("ENABLED_FEATURES", bundle);
                        Bundle bundle2 = new Bundle();
                        for (Map.Entry entry4 : map4.entrySet()) {
                            String str116 = (String) entry4.getKey();
                            Object value2 = entry4.getValue();
                            if (value2 instanceof Boolean) {
                                bundle2.putBoolean(str116, ((Boolean) value2).booleanValue());
                            } else if (value2 instanceof Number) {
                                bundle2.putFloat(str116, ((Number) value2).floatValue());
                            } else if (value2 instanceof String) {
                                bundle2.putString(str116, (String) value2);
                            } else if (value2 instanceof List) {
                                bundle2.putString(str116, AbstractC2349l.m4551W(AbstractC2349l.m4545Q((Iterable) value2), ",", null, null, null, 62));
                            }
                        }
                        intent34.putExtra("FEATURE_CONFIGS", bundle2);
                        try {
                            Log.d(str114, "Starting service via startService channel method...");
                            mainActivity.startForegroundService(intent34);
                            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0083I(0), 350L);
                            c1497l2 = c1497l;
                            try {
                                c1497l2.m2709d(Boolean.TRUE);
                                return;
                            } catch (Exception e31) {
                                e = e31;
                                Log.e(str114, "Failed to start service: " + e.getMessage(), e);
                                c1497l2.m2707a("SERVICE_START_FAILED", e.getMessage(), null);
                                return;
                            }
                        } catch (Exception e32) {
                            e = e32;
                            c1497l2 = c1497l;
                        }
                    }
                    break;
                case 1880144557:
                    if (str7.equals("updateConfiguration")) {
                        Double d12 = (Double) c1522a.m2747A("sensitivity");
                        float fDoubleValue6 = d12 != null ? (float) d12.doubleValue() : 50.0f;
                        String str117 = (String) c1522a.m2747A("action");
                        if (str117 == null) {
                            str117 = "TOGGLE_FLASHLIGHT";
                        }
                        String str118 = (String) c1522a.m2747A("actionExtra");
                        Boolean bool35 = (Boolean) c1522a.m2747A("pocketDetection");
                        boolean zBooleanValue28 = bool35 != null ? bool35.booleanValue() : true;
                        Double d13 = (Double) c1522a.m2747A("calibratedIntensity");
                        float fDoubleValue7 = d13 != null ? (float) d13.doubleValue() : 5.0f;
                        Double d14 = (Double) c1522a.m2747A("calibratedInterval");
                        float fDoubleValue8 = d14 != null ? (float) d14.doubleValue() : 280.0f;
                        Double d15 = (Double) c1522a.m2747A("calibratedMinGyro");
                        float fDoubleValue9 = d15 != null ? (float) d15.doubleValue() : 0.15f;
                        Double d16 = (Double) c1522a.m2747A("calibratedMaxGyro");
                        float fDoubleValue10 = d16 != null ? (float) d16.doubleValue() : 6.0f;
                        Number number17 = (Number) c1522a.m2747A("calibratedMaxPeakWidth");
                        long jLongValue7 = number17 != null ? number17.longValue() : 75L;
                        Map map7 = (Map) c1522a.m2747A("enabledFeatures");
                        if (map7 == null) {
                            map7 = c2358u;
                        }
                        Map map8 = (Map) c1522a.m2747A("featureConfigs");
                        if (map8 == null) {
                            map8 = c2358u;
                        }
                        Boolean bool36 = (Boolean) c1522a.m2747A("isTrialExpired");
                        boolean zBooleanValue29 = bool36 != null ? bool36.booleanValue() : false;
                        Number number18 = (Number) c1522a.m2747A("trialStartTimeMs");
                        long j4 = jLongValue7;
                        long jLongValue8 = number18 != null ? number18.longValue() : 0L;
                        Log.d("DroidLab.MainActivity", "updateConfiguration called: enabledFeatures=" + map7);
                        Map map9 = map7;
                        SharedPreferences sharedPreferences7 = mainActivity.getSharedPreferences("droidlab_prefs", 0);
                        SharedPreferences.Editor editorEdit6 = sharedPreferences7.edit();
                        editorEdit6.putBoolean("is_trial_expired", zBooleanValue29);
                        editorEdit6.putLong("trial_start_time", jLongValue8);
                        Iterator it4 = map9.entrySet().iterator();
                        while (it4.hasNext()) {
                            Map.Entry entry5 = (Map.Entry) it4.next();
                            Iterator it5 = it4;
                            String str119 = (String) entry5.getKey();
                            long j5 = jLongValue8;
                            boolean zBooleanValue30 = ((Boolean) entry5.getValue()).booleanValue();
                            if (AbstractC3284h.m5894a(str119, "action_pulse")) {
                                Object obj7 = map8.get("action_pulse_pill_enabled");
                                Boolean bool37 = obj7 instanceof Boolean ? (Boolean) obj7 : null;
                                boolean zBooleanValue31 = bool37 != null ? bool37.booleanValue() : sharedPreferences7.getBoolean("feature_config_action_pulse_pill_enabled", true);
                                Object obj8 = map8.get("action_pulse_wavy_overlay_enabled");
                                boolean z18 = zBooleanValue31;
                                Boolean bool38 = obj8 instanceof Boolean ? (Boolean) obj8 : null;
                                str6 = str8;
                                editorEdit6.putBoolean(AbstractC0025a.m58t(str6, str119), zBooleanValue30 && (z18 || (bool38 != null ? bool38.booleanValue() : sharedPreferences7.getBoolean("feature_config_action_pulse_wavy_overlay_enabled", true))));
                            } else {
                                str6 = str8;
                                editorEdit6.putBoolean(str6 + str119, zBooleanValue30);
                            }
                            it4 = it5;
                            str8 = str6;
                            zBooleanValue29 = zBooleanValue29;
                            jLongValue8 = j5;
                        }
                        long j6 = jLongValue8;
                        boolean z19 = zBooleanValue29;
                        Iterator it6 = map8.entrySet().iterator();
                        while (it6.hasNext()) {
                            Map.Entry entry6 = (Map.Entry) it6.next();
                            String str120 = (String) entry6.getKey();
                            Object value3 = entry6.getValue();
                            if (value3 instanceof Boolean) {
                                str5 = str9;
                                editorEdit6.putBoolean(AbstractC0025a.m58t(str5, str120), ((Boolean) value3).booleanValue());
                                it = it6;
                            } else {
                                it = it6;
                                str5 = str9;
                                if (value3 instanceof Float) {
                                    editorEdit6.putFloat(AbstractC0025a.m58t(str5, str120), ((Number) value3).floatValue());
                                } else if (value3 instanceof Double) {
                                    editorEdit6.putFloat(AbstractC0025a.m58t(str5, str120), (float) ((Number) value3).doubleValue());
                                } else if (value3 instanceof Integer) {
                                    editorEdit6.putInt(AbstractC0025a.m58t(str5, str120), ((Number) value3).intValue());
                                } else if (value3 instanceof Long) {
                                    editorEdit6.putLong(AbstractC0025a.m58t(str5, str120), ((Number) value3).longValue());
                                } else if (value3 instanceof Number) {
                                    editorEdit6.putFloat(AbstractC0025a.m58t(str5, str120), ((Number) value3).floatValue());
                                } else if (value3 instanceof String) {
                                    editorEdit6.putString(AbstractC0025a.m58t(str5, str120), (String) value3);
                                } else if (value3 instanceof List) {
                                    editorEdit6.putString(str5 + str120, AbstractC2349l.m4551W(AbstractC2349l.m4545Q((Iterable) value3), ",", null, null, null, 62));
                                }
                            }
                            it6 = it;
                            str9 = str5;
                        }
                        editorEdit6.apply();
                        Intent intent35 = new Intent(mainActivity, (Class<?>) GestureDetectionService.class);
                        intent35.setAction("ACTION_START");
                        intent35.putExtra("SENSITIVITY", fDoubleValue6);
                        intent35.putExtra("ACTION", str117);
                        intent35.putExtra("ACTION_EXTRA", str118);
                        intent35.putExtra("POCKET_DETECTION", zBooleanValue28);
                        intent35.putExtra("CALIBRATED_INTENSITY", fDoubleValue7);
                        intent35.putExtra("CALIBRATED_INTERVAL", fDoubleValue8);
                        intent35.putExtra("CALIBRATED_MIN_GYRO", fDoubleValue9);
                        intent35.putExtra("CALIBRATED_MAX_GYRO", fDoubleValue10);
                        intent35.putExtra("CALIBRATED_MAX_PEAK_WIDTH", j4);
                        intent35.putExtra("IS_TRIAL_EXPIRED", z19);
                        intent35.putExtra("TRIAL_START_TIME", j6);
                        Bundle bundle3 = new Bundle();
                        for (Map.Entry entry7 : map9.entrySet()) {
                            bundle3.putBoolean((String) entry7.getKey(), ((Boolean) entry7.getValue()).booleanValue());
                        }
                        intent35.putExtra("ENABLED_FEATURES", bundle3);
                        Bundle bundle4 = new Bundle();
                        for (Map.Entry entry8 : map8.entrySet()) {
                            String str121 = (String) entry8.getKey();
                            Object value4 = entry8.getValue();
                            if (value4 instanceof Boolean) {
                                bundle4.putBoolean(str121, ((Boolean) value4).booleanValue());
                            } else if (value4 instanceof Number) {
                                bundle4.putFloat(str121, ((Number) value4).floatValue());
                            } else if (value4 instanceof String) {
                                bundle4.putString(str121, (String) value4);
                            } else if (value4 instanceof List) {
                                bundle4.putString(str121, AbstractC2349l.m4551W(AbstractC2349l.m4545Q((Iterable) value4), ",", null, null, null, 62));
                            }
                        }
                        intent35.putExtra("FEATURE_CONFIGS", bundle4);
                        boolean z20 = sharedPreferences7.getBoolean("service_active", false);
                        Log.d("DroidLab.MainActivity", "updateConfiguration: isServiceActive=" + z20 + ", isServiceRunning=" + mainActivity.m4129t());
                        if (z20 || mainActivity.m4129t()) {
                            try {
                                Log.d("DroidLab.MainActivity", "Sending configuration update intent to service...");
                                mainActivity.startForegroundService(intent35);
                            } catch (Exception e33) {
                                AbstractC0025a.m54p("Failed to update configuration: ", e33.getMessage(), "DroidLab.MainActivity", e33);
                            }
                            break;
                        }
                        C0231S2.f852q.m4366t(mainActivity).m572n();
                        SidetapNotificationListener sidetapNotificationListener = SidetapNotificationListener.f6865k;
                        AbstractC2686a.m5181M();
                        AppWidgetHost appWidgetHost12 = C0337p1.f1581a;
                        C0337p1.m755c(mainActivity);
                        C0279d3 c0279d8 = C0279d3.f1096w;
                        if (c0279d8 != null) {
                            c0279d8.m632C();
                        }
                        c1497l.m2709d(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1884809733:
                    if (str7.equals("pickActionOrbBackgroundImage")) {
                        if (mainActivity.f6831B != null) {
                            c1497l.m2707a("PICK_IN_PROGRESS", "An image picker is already open.", null);
                            return;
                        }
                        mainActivity.f6831B = c1497l;
                        Integer num13 = (Integer) c1522a.m2747A("profileId");
                        mainActivity.f6832C = num13 != null ? num13.intValue() : 1;
                        try {
                            Intent intent36 = new Intent("android.intent.action.OPEN_DOCUMENT");
                            intent36.addCategory("android.intent.category.OPENABLE");
                            intent36.setType("image/*");
                            intent36.addFlags(65);
                            mainActivity.startActivityForResult(intent36, mainActivity.f6839J);
                            return;
                        } catch (Exception e34) {
                            mainActivity.f6831B = null;
                            c1497l.m2707a("IMAGE_PICKER_FAILED", e34.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 1912022771:
                    if (str7.equals("startActionOrbBackgroundPreview")) {
                        Integer num14 = (Integer) c1522a.m2747A("profileId");
                        int iIntValue7 = num14 != null ? num14.intValue() : 1;
                        boolean z21 = GestureDetectionService.f6735O0;
                        GestureDetectionService gestureDetectionServiceM2803I5 = AbstractC1541a.m2803I();
                        c1497l.m2709d(Boolean.valueOf((gestureDetectionServiceM2803I5 == null || (c0340q4 = gestureDetectionServiceM2803I5.f6743C) == null) ? false : c0340q4.m799k(iIntValue7)));
                        return;
                    }
                    break;
                case 1978826457:
                    if (str7.equals("dialNumber")) {
                        String str122 = (String) c1522a.m2747A("number");
                        String str123 = str122 == null ? "" : str122;
                        try {
                            try {
                                Intent intent37 = new Intent(AbstractC2686a.m5197l(mainActivity, "android.permission.CALL_PHONE") == 0 ? "android.intent.action.CALL" : "android.intent.action.DIAL", Uri.parse("tel:".concat(str123)));
                                intent37.addFlags(268435456);
                                mainActivity.startActivity(intent37);
                                c1497l.m2709d(Boolean.TRUE);
                                return;
                            } catch (Exception unused11) {
                                Intent intent38 = new Intent("android.intent.action.DIAL", Uri.parse("tel:".concat(str123)));
                                intent38.addFlags(268435456);
                                mainActivity.startActivity(intent38);
                                c1497l.m2709d(Boolean.TRUE);
                                return;
                            }
                        } catch (Exception e35) {
                            c1497l.m2707a("DIAL_FAILED", e35.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 1979902129:
                    if (str7.equals("sendSms")) {
                        String str124 = (String) c1522a.m2747A("number");
                        try {
                            Intent intent39 = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:".concat(str124 == null ? "" : str124)));
                            intent39.addFlags(268435456);
                            mainActivity.startActivity(intent39);
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e36) {
                            c1497l.m2707a("SMS_FAILED", e36.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 2004739414:
                    if (str7.equals("getInstalledApps")) {
                        final int i21 = 0;
                        mainActivity.f6849n.execute(new Runnable(mainActivity) { // from class: C2.J

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ MainActivity f235j;

                            {
                                this.f235j = mainActivity;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte[] byteArray;
                                String str1110;
                                String string4;
                                String str1111;
                                String str1112;
                                String string5;
                                Object obj9;
                                PackageManager packageManager;
                                int i110 = i21;
                                final C1497l c1497l8 = c1497l;
                                MainActivity mainActivity3 = this.f235j;
                                int i111 = 0;
                                switch (i110) {
                                    case 0:
                                        MainActivity mainActivity4 = MainActivity.f6823T;
                                        try {
                                            final List listM4123n = mainActivity3.m4123n();
                                            final int i112 = 1;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.W
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i116 = i112;
                                                    List list = listM4123n;
                                                    C1497l c1497l9 = c1497l8;
                                                    switch (i116) {
                                                        case 0:
                                                            MainActivity mainActivity8 = MainActivity.f6823T;
                                                            c1497l9.m2709d(list);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity9 = MainActivity.f6823T;
                                                            c1497l9.m2709d(list);
                                                            break;
                                                    }
                                                }
                                            });
                                        } catch (Throwable th) {
                                            Log.e("DroidLab.MainActivity", "Failed in getInstalledApps", th);
                                            final int i113 = 1;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.X
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i115 = i113;
                                                    C2357t c2357t = C2357t.f8136i;
                                                    C1497l c1497l9 = c1497l8;
                                                    switch (i115) {
                                                        case 0:
                                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                                            c1497l9.m2709d(c2357t);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                                            c1497l9.m2709d(c2357t);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        break;
                                    case 1:
                                        MainActivity mainActivity5 = MainActivity.f6823T;
                                        try {
                                            mainActivity3.runOnUiThread(new RunnableC0094U(c1497l8, mainActivity3.m4122m(), 2));
                                        } catch (Throwable th2) {
                                            Log.e("DroidLab.MainActivity", "Failed in getAudioDevices", th2);
                                            final int i114 = 0;
                                            mainActivity3.runOnUiThread(new Runnable() { // from class: C2.X
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i115 = i114;
                                                    C2357t c2357t = C2357t.f8136i;
                                                    C1497l c1497l9 = c1497l8;
                                                    switch (i115) {
                                                        case 0:
                                                            MainActivity mainActivity6 = MainActivity.f6823T;
                                                            c1497l9.m2709d(c2357t);
                                                            break;
                                                        default:
                                                            MainActivity mainActivity7 = MainActivity.f6823T;
                                                            c1497l9.m2709d(c2357t);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        break;
                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                        MainActivity mainActivity6 = MainActivity.f6823T;
                                        Context context = C0346r1.f1742d.m4369x(mainActivity3).f1745a;
                                        PackageManager packageManager2 = context.getPackageManager();
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        for (Intent intent110 : C0346r1.f1744f) {
                                            try {
                                                List<ResolveInfo> listQueryIntentActivities = packageManager2.queryIntentActivities(intent110, 128);
                                                AbstractC3284h.m5897d(listQueryIntentActivities, "queryIntentActivities(...)");
                                                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                                                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                                                    if (activityInfo != null && (str1110 = activityInfo.packageName) != null && !str1110.equals(context.getPackageName())) {
                                                        try {
                                                            string4 = resolveInfo.loadLabel(packageManager2).toString();
                                                        } catch (Exception unused12) {
                                                            string4 = str1110;
                                                        }
                                                        if (linkedHashMap.containsKey(str1110)) {
                                                            continue;
                                                        } else {
                                                            linkedHashMap.put(str1110, string4);
                                                        }
                                                    }
                                                }
                                            } catch (Exception e210) {
                                                Log.w("DroidLab.IconPack", "Error querying intent: " + intent110.getAction(), e210);
                                            }
                                            break;
                                        }
                                        ArrayList arrayList = new ArrayList();
                                        for (Map.Entry entry9 : AbstractC2349l.m4557c0(linkedHashMap.entrySet(), new C0281e0(1))) {
                                            String str210 = (String) entry9.getKey();
                                            String str211 = (String) entry9.getValue();
                                            try {
                                                Drawable applicationIcon = context.getPackageManager().getApplicationIcon(str210);
                                                AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
                                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
                                                AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
                                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                                if (applicationIcon instanceof AdaptiveIconDrawable) {
                                                    Drawable background = ((AdaptiveIconDrawable) applicationIcon).getBackground();
                                                    if (background != null) {
                                                        background.setBounds(0, 0, 96, 96);
                                                        background.draw(canvas);
                                                    }
                                                    Drawable foreground = ((AdaptiveIconDrawable) applicationIcon).getForeground();
                                                    if (foreground != null) {
                                                        foreground.setBounds(0, 0, 96, 96);
                                                        foreground.draw(canvas);
                                                    }
                                                } else {
                                                    applicationIcon.setBounds(0, 0, 96, 96);
                                                    applicationIcon.draw(canvas);
                                                }
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                                byteArray = byteArrayOutputStream.toByteArray();
                                            } catch (Exception unused13) {
                                                byteArray = null;
                                            }
                                            LinkedHashMap linkedHashMapM4615n = AbstractC2360w.m4615n(new C2239f("packageName", str210), new C2239f("name", str211));
                                            if (byteArray != null) {
                                                linkedHashMapM4615n.put("icon", byteArray);
                                            }
                                            arrayList.add(linkedHashMapM4615n);
                                        }
                                        mainActivity3.runOnUiThread(new RunnableC0094U(c1497l8, arrayList, 0));
                                        break;
                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                        MainActivity mainActivity7 = MainActivity.f6823T;
                                        mainActivity3.getClass();
                                        ArrayList arrayList2 = new ArrayList();
                                        try {
                                            PackageManager packageManager3 = mainActivity3.getPackageManager();
                                            List<ResolveInfo> listQueryIntentActivities2 = packageManager3.queryIntentActivities(new Intent("android.intent.action.CREATE_SHORTCUT"), 0);
                                            AbstractC3284h.m5897d(listQueryIntentActivities2, "queryIntentActivities(...)");
                                            for (ResolveInfo resolveInfo2 : listQueryIntentActivities2) {
                                                ActivityInfo activityInfo2 = resolveInfo2.activityInfo;
                                                if (activityInfo2 != null && (str1111 = activityInfo2.packageName) != null && (str1112 = activityInfo2.name) != null) {
                                                    try {
                                                        string5 = resolveInfo2.loadLabel(packageManager3).toString();
                                                    } catch (Throwable unused14) {
                                                        string5 = resolveInfo2.activityInfo.loadLabel(packageManager3).toString();
                                                    }
                                                    arrayList2.add(AbstractC2360w.m4614m(new C2239f("name", string5), new C2239f("package", str1111), new C2239f("class", str1112)));
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            Log.e("DroidLab.MainActivity", "Failed to query shortcut apps", th3);
                                        }
                                        final List listM4557c0 = AbstractC2349l.m4557c0(arrayList2, new C0110f(3));
                                        final int i115 = 0;
                                        mainActivity3.runOnUiThread(new Runnable() { // from class: C2.W
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i116 = i115;
                                                List list = listM4557c0;
                                                C1497l c1497l9 = c1497l8;
                                                switch (i116) {
                                                    case 0:
                                                        MainActivity mainActivity8 = MainActivity.f6823T;
                                                        c1497l9.m2709d(list);
                                                        break;
                                                    default:
                                                        MainActivity mainActivity9 = MainActivity.f6823T;
                                                        c1497l9.m2709d(list);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        MainActivity mainActivity8 = MainActivity.f6823T;
                                        AppWidgetHost appWidgetHost13 = C0337p1.f1581a;
                                        AbstractC3284h.m5898e(mainActivity3, "context");
                                        List<AppWidgetProviderInfo> installedProviders = AppWidgetManager.getInstance(mainActivity3).getInstalledProviders();
                                        if (installedProviders == null) {
                                            obj9 = C2357t.f8136i;
                                        } else {
                                            PackageManager packageManager4 = mainActivity3.getPackageManager();
                                            ArrayList arrayList3 = new ArrayList();
                                            for (AppWidgetProviderInfo appWidgetProviderInfo : installedProviders) {
                                                try {
                                                    String packageName2 = appWidgetProviderInfo.provider.getPackageName();
                                                    AbstractC3284h.m5897d(packageName2, "getPackageName(...)");
                                                    String className = appWidgetProviderInfo.provider.getClassName();
                                                    AbstractC3284h.m5897d(className, "getClassName(...)");
                                                    String strLoadLabel = appWidgetProviderInfo.loadLabel(packageManager4);
                                                    if (strLoadLabel == null) {
                                                        strLoadLabel = packageName2;
                                                    }
                                                    ApplicationInfo applicationInfo = packageManager4.getApplicationInfo(packageName2, i111);
                                                    AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
                                                    packageManager = packageManager4;
                                                    try {
                                                        arrayList3.add(AbstractC2360w.m4614m(new C2239f("packageName", packageName2), new C2239f("providerPackage", packageName2), new C2239f("className", className), new C2239f("providerClass", className), new C2239f("label", strLoadLabel.toString()), new C2239f("appName", packageManager4.getApplicationLabel(applicationInfo).toString()), new C2239f("minWidthDp", Integer.valueOf(appWidgetProviderInfo.minWidth)), new C2239f("minHeightDp", Integer.valueOf(appWidgetProviderInfo.minHeight)), new C2239f("hasConfigureActivity", Boolean.valueOf(appWidgetProviderInfo.configure != null ? 1 : i111))));
                                                    } catch (Exception e110) {
                                                        e = e110;
                                                        Log.w("FloatWidgetManager", "Skipping provider " + appWidgetProviderInfo.provider + ": " + e.getMessage());
                                                    }
                                                } catch (Exception e111) {
                                                    e = e111;
                                                    packageManager = packageManager4;
                                                }
                                                packageManager4 = packageManager;
                                                i111 = 0;
                                            }
                                            obj9 = arrayList3;
                                        }
                                        mainActivity3.runOnUiThread(new RunnableC0095V(c1497l8, 0, obj9));
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    break;
                case 2033046279:
                    if (str7.equals("deleteClipboardEntry")) {
                        String str125 = (String) c1522a.m2747A("id");
                        String str126 = str125 == null ? "" : str125;
                        if (str126.length() > 0) {
                            Object obj9 = C0291g0.f1161p;
                            if (C2148g.m4360p(mainActivity, str126)) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        } else {
                            z6 = false;
                        }
                        c1497l.m2709d(Boolean.valueOf(z6));
                        return;
                    }
                    break;
                case 2084656558:
                    if (str7.equals("getFirstInstallTime")) {
                        try {
                            jCurrentTimeMillis = mainActivity.getPackageManager().getPackageInfo(mainActivity.getPackageName(), 0).firstInstallTime;
                            break;
                        } catch (Exception unused12) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        c1497l.m2709d(Long.valueOf(jCurrentTimeMillis));
                        return;
                    }
                    break;
                case 2125496765:
                    if (str7.equals("previewNotificationTicker")) {
                        try {
                            c2148g.m4365s(mainActivity).m502m();
                            c1497l.m2709d(Boolean.TRUE);
                            return;
                        } catch (Exception e37) {
                            c1497l.m2707a("NOTIFICATION_TICKER_PREVIEW_FAILED", e37.getMessage(), null);
                            return;
                        }
                    }
                    break;
            }
        }
        c1497l.m2708b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        try {
            return super.dispatchGenericMotionEvent(motionEvent);
        } catch (Throwable th) {
            AbstractC0025a.m53o("Caught exception in dispatchGenericMotionEvent: ", th.getMessage(), "MainActivity");
            return false;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Throwable th) {
            AbstractC0025a.m53o("Caught exception in dispatchTouchEvent: ", th.getMessage(), "MainActivity");
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    public final byte[] m4121l(String str, String str2) {
        Drawable applicationIcon;
        List<LauncherActivityInfo> activityList;
        try {
            PackageManager packageManager = getPackageManager();
            boolean zM1009h0 = AbstractC0437g.m1009h0(str, "#user_", false);
            String strM1006C0 = zM1009h0 ? AbstractC0437g.m1006C0(str, "#user_") : str;
            Long lM1039g0 = zM1009h0 ? AbstractC0444n.m1039g0(AbstractC0437g.m1004A0(str, "#user_")) : null;
            if (str2 == null || str2.length() == 0 || str2.equals("default")) {
                applicationIcon = null;
            } else {
                try {
                    applicationIcon = C0346r1.f1742d.m4369x(this).m838c(strM1006C0, str2);
                } catch (Throwable th) {
                    Log.w("DroidLab.MainActivity", "Failed to get icon from icon pack " + str2 + " for " + str, th);
                    applicationIcon = null;
                }
            }
            if (applicationIcon == null && zM1009h0 && lM1039g0 != null) {
                try {
                    Object systemService = getSystemService("user");
                    UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
                    UserHandle userForSerialNumber = userManager != null ? userManager.getUserForSerialNumber(lM1039g0.longValue()) : null;
                    Object systemService2 = getSystemService("launcherapps");
                    LauncherApps launcherApps = systemService2 instanceof LauncherApps ? (LauncherApps) systemService2 : null;
                    if (userForSerialNumber != null && launcherApps != null && (activityList = launcherApps.getActivityList(strM1006C0, userForSerialNumber)) != null && !activityList.isEmpty()) {
                        applicationIcon = packageManager.getUserBadgedIcon(activityList.get(0).getIcon(0), userForSerialNumber);
                    }
                } catch (Throwable th2) {
                    Log.w("DroidLab.MainActivity", "Failed to get badged icon for ".concat(str), th2);
                }
            }
            if (applicationIcon == null) {
                applicationIcon = packageManager.getApplicationIcon(strM1006C0);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
            AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (applicationIcon instanceof AdaptiveIconDrawable) {
                Drawable background = ((AdaptiveIconDrawable) applicationIcon).getBackground();
                if (background != null) {
                    background.setBounds(0, 0, 96, 96);
                    background.draw(canvas);
                }
                Drawable foreground = ((AdaptiveIconDrawable) applicationIcon).getForeground();
                if (foreground != null) {
                    foreground.setBounds(0, 0, 96, 96);
                    foreground.draw(canvas);
                }
            } else {
                applicationIcon.setBounds(0, 0, 96, 96);
                applicationIcon.draw(canvas);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            bitmapCreateBitmap.recycle();
            return byteArray;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x029b A[PHI: r1
      0x029b: PHI (r1v12 java.util.HashSet) = (r1v40 java.util.HashSet), (r1v41 java.util.HashSet) binds: [B:158:0x0299, B:152:0x0281] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:168:0x02b8 A[Catch: Exception -> 0x02cb, TryCatch #0 {Exception -> 0x02cb, blocks: (B:166:0x02ac, B:168:0x02b8, B:170:0x02bc), top: B:210:0x02ac }] */
    /* JADX WARN: Code duplicated, block: B:169:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:175:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:178:0x02db A[Catch: Exception -> 0x01da, TryCatch #4 {Exception -> 0x01da, blocks: (B:102:0x01c5, B:104:0x01cb, B:110:0x01df, B:112:0x01e7, B:115:0x01ed, B:118:0x01f5, B:121:0x01fd, B:122:0x0201, B:124:0x0207, B:126:0x0213, B:128:0x021d, B:131:0x0229, B:133:0x022f, B:136:0x023b, B:138:0x0241, B:141:0x0248, B:145:0x026c, B:149:0x0275, B:151:0x027b, B:155:0x0286, B:157:0x028c, B:176:0x02d3, B:178:0x02db, B:180:0x02e1, B:182:0x02e6, B:185:0x02f3, B:187:0x02f9, B:189:0x0314, B:191:0x031a, B:193:0x0320, B:195:0x0328, B:199:0x0338, B:144:0x0252), top: B:218:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x02e1 A[Catch: Exception -> 0x01da, TryCatch #4 {Exception -> 0x01da, blocks: (B:102:0x01c5, B:104:0x01cb, B:110:0x01df, B:112:0x01e7, B:115:0x01ed, B:118:0x01f5, B:121:0x01fd, B:122:0x0201, B:124:0x0207, B:126:0x0213, B:128:0x021d, B:131:0x0229, B:133:0x022f, B:136:0x023b, B:138:0x0241, B:141:0x0248, B:145:0x026c, B:149:0x0275, B:151:0x027b, B:155:0x0286, B:157:0x028c, B:176:0x02d3, B:178:0x02db, B:180:0x02e1, B:182:0x02e6, B:185:0x02f3, B:187:0x02f9, B:189:0x0314, B:191:0x031a, B:193:0x0320, B:195:0x0328, B:199:0x0338, B:144:0x0252), top: B:218:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x02e6 A[Catch: Exception -> 0x01da, TryCatch #4 {Exception -> 0x01da, blocks: (B:102:0x01c5, B:104:0x01cb, B:110:0x01df, B:112:0x01e7, B:115:0x01ed, B:118:0x01f5, B:121:0x01fd, B:122:0x0201, B:124:0x0207, B:126:0x0213, B:128:0x021d, B:131:0x0229, B:133:0x022f, B:136:0x023b, B:138:0x0241, B:141:0x0248, B:145:0x026c, B:149:0x0275, B:151:0x027b, B:155:0x0286, B:157:0x028c, B:176:0x02d3, B:178:0x02db, B:180:0x02e1, B:182:0x02e6, B:185:0x02f3, B:187:0x02f9, B:189:0x0314, B:191:0x031a, B:193:0x0320, B:195:0x0328, B:199:0x0338, B:144:0x0252), top: B:218:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x02f3 A[Catch: Exception -> 0x01da, TryCatch #4 {Exception -> 0x01da, blocks: (B:102:0x01c5, B:104:0x01cb, B:110:0x01df, B:112:0x01e7, B:115:0x01ed, B:118:0x01f5, B:121:0x01fd, B:122:0x0201, B:124:0x0207, B:126:0x0213, B:128:0x021d, B:131:0x0229, B:133:0x022f, B:136:0x023b, B:138:0x0241, B:141:0x0248, B:145:0x026c, B:149:0x0275, B:151:0x027b, B:155:0x0286, B:157:0x028c, B:176:0x02d3, B:178:0x02db, B:180:0x02e1, B:182:0x02e6, B:185:0x02f3, B:187:0x02f9, B:189:0x0314, B:191:0x031a, B:193:0x0320, B:195:0x0328, B:199:0x0338, B:144:0x0252), top: B:218:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x02f9 A[Catch: Exception -> 0x01da, TryCatch #4 {Exception -> 0x01da, blocks: (B:102:0x01c5, B:104:0x01cb, B:110:0x01df, B:112:0x01e7, B:115:0x01ed, B:118:0x01f5, B:121:0x01fd, B:122:0x0201, B:124:0x0207, B:126:0x0213, B:128:0x021d, B:131:0x0229, B:133:0x022f, B:136:0x023b, B:138:0x0241, B:141:0x0248, B:145:0x026c, B:149:0x0275, B:151:0x027b, B:155:0x0286, B:157:0x028c, B:176:0x02d3, B:178:0x02db, B:180:0x02e1, B:182:0x02e6, B:185:0x02f3, B:187:0x02f9, B:189:0x0314, B:191:0x031a, B:193:0x0320, B:195:0x0328, B:199:0x0338, B:144:0x0252), top: B:218:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0312  */
    /* JADX WARN: Code duplicated, block: B:191:0x031a A[Catch: Exception -> 0x01da, TryCatch #4 {Exception -> 0x01da, blocks: (B:102:0x01c5, B:104:0x01cb, B:110:0x01df, B:112:0x01e7, B:115:0x01ed, B:118:0x01f5, B:121:0x01fd, B:122:0x0201, B:124:0x0207, B:126:0x0213, B:128:0x021d, B:131:0x0229, B:133:0x022f, B:136:0x023b, B:138:0x0241, B:141:0x0248, B:145:0x026c, B:149:0x0275, B:151:0x027b, B:155:0x0286, B:157:0x028c, B:176:0x02d3, B:178:0x02db, B:180:0x02e1, B:182:0x02e6, B:185:0x02f3, B:187:0x02f9, B:189:0x0314, B:191:0x031a, B:193:0x0320, B:195:0x0328, B:199:0x0338, B:144:0x0252), top: B:218:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0328 A[Catch: Exception -> 0x01da, TryCatch #4 {Exception -> 0x01da, blocks: (B:102:0x01c5, B:104:0x01cb, B:110:0x01df, B:112:0x01e7, B:115:0x01ed, B:118:0x01f5, B:121:0x01fd, B:122:0x0201, B:124:0x0207, B:126:0x0213, B:128:0x021d, B:131:0x0229, B:133:0x022f, B:136:0x023b, B:138:0x0241, B:141:0x0248, B:145:0x026c, B:149:0x0275, B:151:0x027b, B:155:0x0286, B:157:0x028c, B:176:0x02d3, B:178:0x02db, B:180:0x02e1, B:182:0x02e6, B:185:0x02f3, B:187:0x02f9, B:189:0x0314, B:191:0x031a, B:193:0x0320, B:195:0x0328, B:199:0x0338, B:144:0x0252), top: B:218:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0333  */
    /* JADX WARN: Code duplicated, block: B:198:0x0337  */
    /* JADX WARN: Code duplicated, block: B:214:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x02a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x011d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0137 A[Catch: Exception -> 0x0114, TryCatch #8 {Exception -> 0x0114, blocks: (B:69:0x0109, B:75:0x0121, B:77:0x0127, B:79:0x012d, B:83:0x0155, B:90:0x0167, B:80:0x0137, B:82:0x013d), top: B:226:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x013d A[Catch: Exception -> 0x0114, TryCatch #8 {Exception -> 0x0114, blocks: (B:69:0x0109, B:75:0x0121, B:77:0x0127, B:79:0x012d, B:83:0x0155, B:90:0x0167, B:80:0x0137, B:82:0x013d), top: B:226:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x015e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0162  */
    /* JADX WARN: Code duplicated, block: B:89:0x0165  */
    /* JADX WARN: Code duplicated, block: B:96:0x018d  */
    /* JADX WARN: Instruction removed from duplicated block: B:187:0x02f9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x013d, please report this as an issue */
    /* JADX INFO: renamed from: m */
    public final ArrayList m4122m() {
        String str;
        String str2;
        HashSet hashSet;
        boolean z4;
        boolean z5;
        String str3;
        String upperCase;
        String string;
        String str4;
        HashSet hashSet2;
        boolean zM5894a;
        String str5;
        Object objInvoke;
        Boolean bool;
        Map map;
        String str6;
        Map map2;
        boolean zM5894a2;
        String string2;
        String string3;
        String string4;
        String str7;
        String upperCase2;
        String str8;
        String address;
        String string5;
        String str9 = "bluetooth";
        String str10 = "toUpperCase(...)";
        String str11 = "type";
        String str12 = "";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        try {
            Object systemService = getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                AudioDeviceInfo[] devices = audioManager.getDevices(2);
                AbstractC3284h.m5895b(devices);
                int length = devices.length;
                int i4 = 0;
                z4 = false;
                z5 = false;
                while (i4 < length) {
                    try {
                        AudioDeviceInfo audioDeviceInfo = devices[i4];
                        int i5 = i4;
                        int type = audioDeviceInfo.getType();
                        CharSequence productName = audioDeviceInfo.getProductName();
                        if (productName == null || (string5 = productName.toString()) == null || (string3 = AbstractC0437g.m1008E0(string5).toString()) == null) {
                            string3 = str12;
                            str2 = string3;
                        } else {
                            str2 = str12;
                        }
                        try {
                            int i6 = length;
                            if (Build.VERSION.SDK_INT < 28 || (address = audioDeviceInfo.getAddress()) == null || (string4 = AbstractC0437g.m1008E0(address).toString()) == null) {
                                string4 = str2;
                            }
                            if (type == 3 || type == 4) {
                                str = str9;
                                str11 = str11;
                                hashSet = hashSet4;
                                z4 = true;
                            } else {
                                str = str9;
                                if (type == 7 || type == 8) {
                                    try {
                                        if (string4.length() > 0 && !string4.equals("00:00:00:00:00:00")) {
                                            String upperCase3 = string4.toUpperCase(Locale.ROOT);
                                            AbstractC3284h.m5897d(upperCase3, "toUpperCase(...)");
                                            hashSet4.add(upperCase3);
                                        }
                                        if (string3.length() > 0) {
                                            try {
                                                hashSet = hashSet4;
                                                str7 = string3;
                                                try {
                                                    String lowerCase = str7.toLowerCase(Locale.ROOT);
                                                    AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                                                    hashSet3.add(lowerCase);
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    str11 = str11;
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                hashSet = hashSet4;
                                            }
                                        } else {
                                            hashSet = hashSet4;
                                            str7 = string3;
                                        }
                                        if (string4.length() <= 0 && !string4.equals("00:00:00:00:00:00")) {
                                            upperCase2 = string4.toUpperCase(Locale.ROOT);
                                            AbstractC3284h.m5897d(upperCase2, "toUpperCase(...)");
                                        } else if (str7.length() > 0) {
                                            String lowerCase2 = str7.toLowerCase(Locale.ROOT);
                                            AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                                            upperCase2 = "name:" + lowerCase2;
                                        } else {
                                            str11 = str11;
                                        }
                                        if (str7.length() <= 0) {
                                            str7 = upperCase2;
                                        }
                                        if (type == 23) {
                                            str8 = "hearing_aid";
                                        } else {
                                            str8 = str;
                                        }
                                        str11 = str11;
                                        try {
                                            linkedHashMap.put(upperCase2, AbstractC2360w.m4615n(new C2239f("id", upperCase2), new C2239f("name", str7), new C2239f(str11, str8), new C2239f("connected", Boolean.TRUE)));
                                        } catch (Exception e5) {
                                            e = e5;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        hashSet = hashSet4;
                                    }
                                } else if (type == 11 || type == 12 || type == 22) {
                                    str11 = str11;
                                    hashSet = hashSet4;
                                    z5 = true;
                                } else if (type == 23 || type == 26 || type == 27) {
                                    if (string4.length() > 0) {
                                        String upperCase4 = string4.toUpperCase(Locale.ROOT);
                                        AbstractC3284h.m5897d(upperCase4, "toUpperCase(...)");
                                        hashSet4.add(upperCase4);
                                    }
                                    if (string3.length() > 0) {
                                        hashSet = hashSet4;
                                        str7 = string3;
                                        String lowerCase3 = str7.toLowerCase(Locale.ROOT);
                                        AbstractC3284h.m5897d(lowerCase3, "toLowerCase(...)");
                                        hashSet3.add(lowerCase3);
                                    } else {
                                        hashSet = hashSet4;
                                        str7 = string3;
                                    }
                                    if (string4.length() <= 0) {
                                        if (str7.length() > 0) {
                                            String lowerCase4 = str7.toLowerCase(Locale.ROOT);
                                            AbstractC3284h.m5897d(lowerCase4, "toLowerCase(...)");
                                            upperCase2 = "name:" + lowerCase4;
                                            if (str7.length() <= 0) {
                                                str7 = upperCase2;
                                            }
                                            if (type == 23) {
                                                str8 = "hearing_aid";
                                            } else {
                                                str8 = str;
                                            }
                                            str11 = str11;
                                            linkedHashMap.put(upperCase2, AbstractC2360w.m4615n(new C2239f("id", upperCase2), new C2239f("name", str7), new C2239f(str11, str8), new C2239f("connected", Boolean.TRUE)));
                                        } else {
                                            str11 = str11;
                                        }
                                    } else if (str7.length() > 0) {
                                        String lowerCase5 = str7.toLowerCase(Locale.ROOT);
                                        AbstractC3284h.m5897d(lowerCase5, "toLowerCase(...)");
                                        upperCase2 = "name:" + lowerCase5;
                                        if (str7.length() <= 0) {
                                            str7 = upperCase2;
                                        }
                                        if (type == 23) {
                                            str8 = "hearing_aid";
                                        } else {
                                            str8 = str;
                                        }
                                        str11 = str11;
                                        linkedHashMap.put(upperCase2, AbstractC2360w.m4615n(new C2239f("id", upperCase2), new C2239f("name", str7), new C2239f(str11, str8), new C2239f("connected", Boolean.TRUE)));
                                    } else {
                                        str11 = str11;
                                    }
                                } else {
                                    str11 = str11;
                                    hashSet = hashSet4;
                                }
                                AbstractC0025a.m53o("Error querying AudioManager devices: ", e.getMessage(), "DroidLab.MainActivity");
                            }
                            i4 = i5 + 1;
                            str9 = str;
                            str11 = str11;
                            str12 = str2;
                            length = i6;
                            hashSet4 = hashSet;
                        } catch (Exception e7) {
                            e = e7;
                            str = str9;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        str = str9;
                        str2 = str12;
                    }
                }
                str = str9;
                str11 = str11;
                str2 = str12;
                hashSet = hashSet4;
            } else {
                str = "bluetooth";
                str11 = "type";
                str2 = "";
                hashSet = hashSet4;
                z4 = false;
                z5 = false;
            }
        } catch (Exception e9) {
            e = e9;
            str = "bluetooth";
            str11 = "type";
            str2 = "";
            hashSet = hashSet4;
            z4 = false;
            z5 = false;
        }
        try {
            if (Build.VERSION.SDK_INT < 31 || AbstractC2686a.m5197l(this, "android.permission.BLUETOOTH_CONNECT") == 0) {
                String str13 = str;
                Object systemService2 = getSystemService(str13);
                BluetoothManager bluetoothManager = systemService2 instanceof BluetoothManager ? (BluetoothManager) systemService2 : null;
                BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
                Set<BluetoothDevice> bondedDevices = adapter != null ? adapter.getBondedDevices() : null;
                if (bondedDevices != null) {
                    Iterator<BluetoothDevice> it = bondedDevices.iterator();
                    while (it.hasNext()) {
                        BluetoothDevice next = it.next();
                        String address2 = next.getAddress();
                        if (address2 == null || (string2 = AbstractC0437g.m1008E0(address2).toString()) == null) {
                            upperCase = str2;
                        } else {
                            upperCase = string2.toUpperCase(Locale.ROOT);
                            AbstractC3284h.m5897d(upperCase, str10);
                        }
                        try {
                            String name = next.getName();
                            if (name == null || (string = AbstractC0437g.m1008E0(name).toString()) == null) {
                                string = str2;
                            }
                        } catch (SecurityException unused) {
                        }
                        if (upperCase.length() != 0 || string.length() != 0) {
                            if (upperCase.length() > 0) {
                                str4 = upperCase;
                            } else {
                                String lowerCase6 = string.toLowerCase(Locale.ROOT);
                                AbstractC3284h.m5897d(lowerCase6, "toLowerCase(...)");
                                str4 = "name:" + lowerCase6;
                            }
                            String str14 = string.length() > 0 ? string : upperCase;
                            if (upperCase.length() > 0) {
                                hashSet2 = hashSet;
                                if (hashSet2.contains(upperCase)) {
                                    zM5894a = true;
                                }
                                if (zM5894a) {
                                    hashSet = hashSet2;
                                    str5 = str10;
                                } else {
                                    try {
                                        hashSet = hashSet2;
                                        str5 = str10;
                                        try {
                                            objInvoke = next.getClass().getMethod("isConnected", null).invoke(next, null);
                                            if (objInvoke instanceof Boolean) {
                                                bool = (Boolean) objInvoke;
                                            } else {
                                                bool = null;
                                            }
                                            zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                                        } catch (Exception unused2) {
                                            zM5894a = false;
                                        }
                                    } catch (Exception unused3) {
                                        hashSet = hashSet2;
                                        str5 = str10;
                                    }
                                }
                                map = (Map) linkedHashMap.get(str4);
                                if (map != null) {
                                    if (string.length() > 0) {
                                        map.put("name", string);
                                    }
                                    if (zM5894a) {
                                        map.put("connected", Boolean.TRUE);
                                    }
                                } else {
                                    if (string.length() > 0) {
                                        String lowerCase7 = string.toLowerCase(Locale.ROOT);
                                        AbstractC3284h.m5897d(lowerCase7, "toLowerCase(...)");
                                        str6 = "name:" + lowerCase7;
                                    } else {
                                        str6 = str2;
                                    }
                                    if (str6.length() > 0 && linkedHashMap.containsKey(str6)) {
                                        map2 = (Map) linkedHashMap.remove(str6);
                                        if (map2 != null) {
                                            zM5894a2 = AbstractC3284h.m5894a(map2.get("connected"), Boolean.TRUE);
                                        } else {
                                            zM5894a2 = false;
                                        }
                                        if (zM5894a2) {
                                            zM5894a = true;
                                        }
                                    }
                                    C2239f c2239f = new C2239f("id", str4);
                                    C2239f c2239f2 = new C2239f("name", str14);
                                    str3 = str11;
                                    try {
                                        linkedHashMap.put(str4, AbstractC2360w.m4615n(c2239f, c2239f2, new C2239f(str3, str13), new C2239f("connected", Boolean.valueOf(zM5894a))));
                                        str11 = str3;
                                    } catch (Exception e10) {
                                        e = e10;
                                        AbstractC0025a.m53o("Error querying bonded Bluetooth devices: ", e.getMessage(), "DroidLab.MainActivity");
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(AbstractC2360w.m4614m(new C2239f("id", "wired_headset"), new C2239f("name", "Wired Headphones"), new C2239f(str3, "wired"), new C2239f("connected", Boolean.valueOf(z4))));
                                        arrayList.add(AbstractC2360w.m4614m(new C2239f("id", "usb_audio"), new C2239f("name", "USB Audio"), new C2239f(str3, "usb"), new C2239f("connected", Boolean.valueOf(z5))));
                                        Collection collectionValues = linkedHashMap.values();
                                        AbstractC3284h.m5897d(collectionValues, "<get-values>(...)");
                                        arrayList.addAll(AbstractC2349l.m4557c0(collectionValues, new C0105c0(new C0110f(1), 0)));
                                        return arrayList;
                                    }
                                }
                                it = it;
                                str10 = str5;
                            } else {
                                hashSet2 = hashSet;
                            }
                            if (string.length() > 0) {
                                String lowerCase8 = string.toLowerCase(Locale.ROOT);
                                AbstractC3284h.m5897d(lowerCase8, "toLowerCase(...)");
                                if (hashSet3.contains(lowerCase8)) {
                                    zM5894a = true;
                                }
                                if (zM5894a) {
                                    hashSet = hashSet2;
                                    str5 = str10;
                                    objInvoke = next.getClass().getMethod("isConnected", null).invoke(next, null);
                                    if (objInvoke instanceof Boolean) {
                                        bool = (Boolean) objInvoke;
                                    } else {
                                        bool = null;
                                    }
                                    zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                                } else {
                                    hashSet = hashSet2;
                                    str5 = str10;
                                }
                                map = (Map) linkedHashMap.get(str4);
                                if (map != null) {
                                    if (string.length() > 0) {
                                        map.put("name", string);
                                    }
                                    if (zM5894a) {
                                        map.put("connected", Boolean.TRUE);
                                    }
                                } else {
                                    if (string.length() > 0) {
                                        String lowerCase9 = string.toLowerCase(Locale.ROOT);
                                        AbstractC3284h.m5897d(lowerCase9, "toLowerCase(...)");
                                        str6 = "name:" + lowerCase9;
                                    } else {
                                        str6 = str2;
                                    }
                                    if (str6.length() > 0) {
                                        map2 = (Map) linkedHashMap.remove(str6);
                                        if (map2 != null) {
                                            zM5894a2 = AbstractC3284h.m5894a(map2.get("connected"), Boolean.TRUE);
                                        } else {
                                            zM5894a2 = false;
                                        }
                                        if (zM5894a2) {
                                            zM5894a = true;
                                        }
                                    }
                                    C2239f c2239f3 = new C2239f("id", str4);
                                    C2239f c2239f4 = new C2239f("name", str14);
                                    str3 = str11;
                                    linkedHashMap.put(str4, AbstractC2360w.m4615n(c2239f3, c2239f4, new C2239f(str3, str13), new C2239f("connected", Boolean.valueOf(zM5894a))));
                                    str11 = str3;
                                }
                                it = it;
                                str10 = str5;
                            }
                            zM5894a = false;
                            if (zM5894a) {
                                hashSet = hashSet2;
                                str5 = str10;
                                objInvoke = next.getClass().getMethod("isConnected", null).invoke(next, null);
                                if (objInvoke instanceof Boolean) {
                                    bool = (Boolean) objInvoke;
                                } else {
                                    bool = null;
                                }
                                zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                            } else {
                                hashSet = hashSet2;
                                str5 = str10;
                            }
                            map = (Map) linkedHashMap.get(str4);
                            if (map != null) {
                                if (string.length() > 0) {
                                    map.put("name", string);
                                }
                                if (zM5894a) {
                                    map.put("connected", Boolean.TRUE);
                                }
                            } else {
                                if (string.length() > 0) {
                                    String lowerCase10 = string.toLowerCase(Locale.ROOT);
                                    AbstractC3284h.m5897d(lowerCase10, "toLowerCase(...)");
                                    str6 = "name:" + lowerCase10;
                                } else {
                                    str6 = str2;
                                }
                                if (str6.length() > 0) {
                                    map2 = (Map) linkedHashMap.remove(str6);
                                    if (map2 != null) {
                                        zM5894a2 = AbstractC3284h.m5894a(map2.get("connected"), Boolean.TRUE);
                                    } else {
                                        zM5894a2 = false;
                                    }
                                    if (zM5894a2) {
                                        zM5894a = true;
                                    }
                                }
                                C2239f c2239f5 = new C2239f("id", str4);
                                C2239f c2239f6 = new C2239f("name", str14);
                                str3 = str11;
                                linkedHashMap.put(str4, AbstractC2360w.m4615n(c2239f5, c2239f6, new C2239f(str3, str13), new C2239f("connected", Boolean.valueOf(zM5894a))));
                                str11 = str3;
                            }
                            it = it;
                            str10 = str5;
                        }
                    }
                }
            }
            str3 = str11;
        } catch (Exception e11) {
            e = e11;
            str3 = str11;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(AbstractC2360w.m4614m(new C2239f("id", "wired_headset"), new C2239f("name", "Wired Headphones"), new C2239f(str3, "wired"), new C2239f("connected", Boolean.valueOf(z4))));
        arrayList2.add(AbstractC2360w.m4614m(new C2239f("id", "usb_audio"), new C2239f("name", "USB Audio"), new C2239f(str3, "usb"), new C2239f("connected", Boolean.valueOf(z5))));
        Collection collectionValues2 = linkedHashMap.values();
        AbstractC3284h.m5897d(collectionValues2, "<get-values>(...)");
        arrayList2.addAll(AbstractC2349l.m4557c0(collectionValues2, new C0105c0(new C0110f(1), 0)));
        return arrayList2;
    }

    /* JADX INFO: renamed from: n */
    public final List m4123n() {
        List<ApplicationInfo> installedApplications;
        String string;
        String str;
        String string2;
        String str2;
        String string3;
        List<UserHandle> userProfiles;
        List<UserHandle> profiles;
        List list = this.f6851p;
        if (list != null && !list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Object systemService = getSystemService("launcherapps");
            LauncherApps launcherApps = systemService instanceof LauncherApps ? (LauncherApps) systemService : null;
            Object systemService2 = getSystemService("user");
            UserManager userManager = systemService2 instanceof UserManager ? (UserManager) systemService2 : null;
            UserHandle userHandleMyUserHandle = Process.myUserHandle();
            long serialNumberForUser = userManager != null ? userManager.getSerialNumberForUser(userHandleMyUserHandle) : 0L;
            ArrayList arrayList2 = new ArrayList();
            if (launcherApps != null && (profiles = launcherApps.getProfiles()) != null) {
                arrayList2.addAll(profiles);
            }
            if (userManager != null && (userProfiles = userManager.getUserProfiles()) != null) {
                for (UserHandle userHandle : userProfiles) {
                    if (!arrayList2.contains(userHandle)) {
                        AbstractC3284h.m5895b(userHandle);
                        arrayList2.add(userHandle);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                AbstractC3284h.m5895b(userHandleMyUserHandle);
                arrayList2.add(userHandleMyUserHandle);
            }
            if (launcherApps != null) {
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    i4++;
                    UserHandle userHandle2 = (UserHandle) arrayList2.get(i4);
                    boolean zM5894a = AbstractC3284h.m5894a(userHandle2, userHandleMyUserHandle);
                    long serialNumberForUser2 = userManager != null ? userManager.getSerialNumberForUser(userHandle2) : 0L;
                    size = size;
                    try {
                        Iterator<LauncherActivityInfo> it = launcherApps.getActivityList(null, userHandle2).iterator();
                        while (it.hasNext()) {
                            LauncherActivityInfo next = it.next();
                            boolean z4 = zM5894a;
                            String str3 = next.getApplicationInfo().packageName;
                            try {
                                CharSequence label = next.getLabel();
                                if (label == null || (string3 = label.toString()) == null) {
                                    string3 = str3;
                                }
                                str2 = string3;
                            } catch (Throwable unused) {
                                str2 = str3;
                            }
                            if (!z4) {
                                str3 = str3 + "#user_" + serialNumberForUser2;
                            }
                            try {
                                long j4 = serialNumberForUser2;
                                arrayList.add(AbstractC2360w.m4614m(new C2239f("name", str2), new C2239f("package", str3), new C2239f("isDual", Boolean.valueOf(!z4)), new C2239f("userSerial", String.valueOf(j4))));
                                it = it;
                                zM5894a = z4;
                                launcherApps = launcherApps;
                                serialNumberForUser2 = j4;
                            } catch (Throwable th) {
                                th = th;
                                Log.w("DroidLab.MainActivity", "Failed querying launcher activities for profile " + userHandle2, th);
                                launcherApps = launcherApps;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        launcherApps = launcherApps;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                PackageManager packageManager = getPackageManager();
                Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                intent.addCategory("android.intent.category.LAUNCHER");
                List<ResolveInfo> listQueryIntentActivities = Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(intent, 0);
                AbstractC3284h.m5895b(listQueryIntentActivities);
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    if (activityInfo != null && (str = activityInfo.packageName) != null) {
                        try {
                            string2 = resolveInfo.loadLabel(packageManager).toString();
                        } catch (Throwable unused2) {
                            string2 = str;
                        }
                        arrayList.add(AbstractC2360w.m4614m(new C2239f("name", string2), new C2239f("package", str), new C2239f("isDual", Boolean.FALSE), new C2239f("userSerial", String.valueOf(serialNumberForUser))));
                    }
                }
                if (arrayList.isEmpty()) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        installedApplications = packageManager.getInstalledApplications(PackageManager.ApplicationInfoFlags.of(128L));
                        AbstractC3284h.m5895b(installedApplications);
                    } else {
                        installedApplications = packageManager.getInstalledApplications(128);
                        AbstractC3284h.m5895b(installedApplications);
                    }
                    for (ApplicationInfo applicationInfo : installedApplications) {
                        String str4 = applicationInfo.packageName;
                        if (str4 != null && packageManager.getLaunchIntentForPackage(str4) != null) {
                            try {
                                string = applicationInfo.loadLabel(packageManager).toString();
                            } catch (Throwable unused3) {
                                string = str4;
                            }
                            arrayList.add(AbstractC2360w.m4614m(new C2239f("name", string), new C2239f("package", str4), new C2239f("isDual", Boolean.FALSE), new C2239f("userSerial", String.valueOf(serialNumberForUser))));
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            Log.e("DroidLab.MainActivity", "Failed to query installed apps", th3);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList.get(i5);
            i5++;
            Object obj2 = ((Map) obj).get("package");
            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
            if (hashSet.add((String) obj2)) {
                arrayList3.add(obj);
            }
        }
        List listM4557c0 = AbstractC2349l.m4557c0(arrayList3, new C0110f(2));
        if (!listM4557c0.isEmpty()) {
            this.f6851p = listM4557c0;
        }
        return listM4557c0;
    }

    /* JADX INFO: renamed from: o */
    public final void m4124o(String str, String str2, C1497l c1497l) {
        this.f6859x = c1497l;
        try {
            Intent intent = new Intent("android.intent.action.CREATE_SHORTCUT");
            intent.setClassName(str, str2);
            startActivityForResult(intent, this.f6836G);
        } catch (Exception e2) {
            Log.e("DroidLab.MainActivity", "Failed to launch shortcut creator: " + e2.getMessage(), e2);
            c1497l.m2707a("ERROR", "Failed to open shortcut creator: " + e2.getMessage(), null);
            this.f6859x = null;
        }
    }

    @Override // p069O2.AbstractActivityC1166c, android.app.Activity
    public final void onActivityResult(int i4, int i5, Intent intent) {
        C1497l c1497l;
        int i6;
        final Uri data;
        final MainActivity mainActivity = this;
        super.onActivityResult(i4, i5, intent);
        int i7 = mainActivity.f6839J;
        ExecutorService executorService = mainActivity.f6849n;
        final int i8 = 1;
        if (i4 == i7) {
            C1497l c1497l2 = mainActivity.f6831B;
            if (c1497l2 == null) {
                return;
            }
            mainActivity.f6831B = null;
            int i9 = mainActivity.f6832C;
            data = intent != null ? intent.getData() : null;
            if (i5 != -1 || data == null) {
                c1497l2.m2709d(Boolean.FALSE);
                return;
            } else {
                try {
                    mainActivity.getContentResolver().takePersistableUriPermission(data, 1);
                } catch (SecurityException unused) {
                }
                executorService.execute(new RunnableC0077C(i9, 0, mainActivity, data, c1497l2));
                return;
            }
        }
        if (i4 == mainActivity.f6840K) {
            final C1497l c1497l3 = mainActivity.f6833D;
            if (c1497l3 == null) {
                return;
            }
            mainActivity.f6833D = null;
            data = intent != null ? intent.getData() : null;
            if (i5 != -1 || data == null) {
                c1497l3.m2709d(Boolean.FALSE);
                return;
            }
            try {
                mainActivity.getContentResolver().takePersistableUriPermission(data, 1);
            } catch (SecurityException unused2) {
            }
            final int i10 = 0;
            executorService.execute(new Runnable(mainActivity) { // from class: C2.D

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ MainActivity f214j;

                {
                    this.f214j = mainActivity;
                }

                /* JADX WARN: Code duplicated, block: B:134:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:158:0x016f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:160:0x0063 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:161:0x0165 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:21:0x0061 A[LOOP:0: B:19:0x0054->B:21:0x0061, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:87:0x0163 A[LOOP:1: B:85:0x0156->B:87:0x0163, LOOP_END] */
                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap bitmapCreateScaledBitmap;
                    int i11;
                    int i12;
                    InputStream inputStreamOpenInputStream;
                    Bitmap bitmapCreateScaledBitmap2;
                    int i13;
                    int i14;
                    InputStream inputStreamOpenInputStream2;
                    int i15 = i10;
                    Bitmap bitmapDecodeBitmap = null;
                    boolean z4 = true;
                    C1497l c1497l4 = c1497l3;
                    Uri uri = data;
                    MainActivity mainActivity2 = this.f214j;
                    int i16 = 0;
                    switch (i15) {
                        case 0:
                            MainActivity mainActivity3 = MainActivity.f6823T;
                            try {
                                if (Build.VERSION.SDK_INT >= 28) {
                                    bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(mainActivity2.getContentResolver(), uri), new C0260a(3));
                                } else {
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inJustDecodeBounds = true;
                                    InputStream inputStreamOpenInputStream3 = mainActivity2.getContentResolver().openInputStream(uri);
                                    if (inputStreamOpenInputStream3 != null) {
                                        try {
                                            BitmapFactory.decodeStream(inputStreamOpenInputStream3, null, options);
                                            inputStreamOpenInputStream3.close();
                                            i11 = 1;
                                            while (true) {
                                                i12 = i11 * 2;
                                                if (Math.max(options.outWidth, options.outHeight) / i12 >= 2048) {
                                                    i11 = i12;
                                                } else {
                                                    inputStreamOpenInputStream = mainActivity2.getContentResolver().openInputStream(uri);
                                                    if (inputStreamOpenInputStream != null) {
                                                        try {
                                                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                                                            options2.inSampleSize = i11;
                                                            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options2);
                                                            inputStreamOpenInputStream.close();
                                                            bitmapDecodeBitmap = bitmapDecodeStream;
                                                        } catch (Throwable th) {
                                                            try {
                                                                throw th;
                                                            } catch (Throwable th2) {
                                                                C2528a.m4937f(inputStreamOpenInputStream, th);
                                                                throw th2;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                C2528a.m4937f(inputStreamOpenInputStream3, th3);
                                                throw th4;
                                            }
                                        }
                                    } else {
                                        i11 = 1;
                                        while (true) {
                                            i12 = i11 * 2;
                                            if (Math.max(options.outWidth, options.outHeight) / i12 >= 2048) {
                                                i11 = i12;
                                            } else {
                                                inputStreamOpenInputStream = mainActivity2.getContentResolver().openInputStream(uri);
                                                if (inputStreamOpenInputStream != null) {
                                                    BitmapFactory.Options options3 = new BitmapFactory.Options();
                                                    options3.inSampleSize = i11;
                                                    Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options3);
                                                    inputStreamOpenInputStream.close();
                                                    bitmapDecodeBitmap = bitmapDecodeStream2;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            if (bitmapDecodeBitmap != null) {
                                int iMax = Math.max(bitmapDecodeBitmap.getWidth(), bitmapDecodeBitmap.getHeight());
                                if (iMax <= 2048) {
                                    bitmapCreateScaledBitmap = bitmapDecodeBitmap;
                                } else {
                                    float f = 2048 / iMax;
                                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeBitmap, (int) (bitmapDecodeBitmap.getWidth() * f), (int) (bitmapDecodeBitmap.getHeight() * f), true);
                                    AbstractC3284h.m5897d(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                                }
                                try {
                                    File file = new File(mainActivity2.getFilesDir(), "kinetic_glass_dock.jpg");
                                    File file2 = new File(mainActivity2.getCacheDir(), "kinetic_glass_dock.jpg.tmp");
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 94, fileOutputStream);
                                        fileOutputStream.close();
                                        if (!file.exists() || file.delete()) {
                                            AbstractC3159b.m5799s(file2, file);
                                            file2.delete();
                                            if (bitmapCreateScaledBitmap != bitmapDecodeBitmap) {
                                                bitmapCreateScaledBitmap.recycle();
                                            }
                                            bitmapDecodeBitmap.recycle();
                                        } else {
                                            if (bitmapCreateScaledBitmap != bitmapDecodeBitmap) {
                                                bitmapCreateScaledBitmap.recycle();
                                            }
                                            bitmapDecodeBitmap.recycle();
                                            z4 = false;
                                        }
                                    } catch (Throwable th5) {
                                        try {
                                            throw th5;
                                        } catch (Throwable th6) {
                                            C2528a.m4937f(fileOutputStream, th5);
                                            throw th6;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    if (bitmapCreateScaledBitmap != bitmapDecodeBitmap) {
                                        bitmapCreateScaledBitmap.recycle();
                                    }
                                    bitmapDecodeBitmap.recycle();
                                    throw th7;
                                }
                            } else {
                                z4 = false;
                            }
                            mainActivity2.runOnUiThread(new RunnableC0081G(z4, c1497l4, i16));
                            return;
                        default:
                            MainActivity mainActivity4 = MainActivity.f6823T;
                            try {
                                if (Build.VERSION.SDK_INT >= 28) {
                                    ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(mainActivity2.getContentResolver(), uri);
                                    AbstractC3284h.m5897d(sourceCreateSource, "createSource(...)");
                                    bitmapDecodeBitmap = ImageDecoder.decodeBitmap(sourceCreateSource, new C0260a(4));
                                } else {
                                    BitmapFactory.Options options4 = new BitmapFactory.Options();
                                    options4.inJustDecodeBounds = true;
                                    InputStream inputStreamOpenInputStream4 = mainActivity2.getContentResolver().openInputStream(uri);
                                    if (inputStreamOpenInputStream4 != null) {
                                        try {
                                            BitmapFactory.decodeStream(inputStreamOpenInputStream4, null, options4);
                                            inputStreamOpenInputStream4.close();
                                            i13 = 1;
                                            while (true) {
                                                i14 = i13 * 2;
                                                if (Math.max(options4.outWidth, options4.outHeight) / i14 >= 2048) {
                                                    i13 = i14;
                                                } else {
                                                    inputStreamOpenInputStream2 = mainActivity2.getContentResolver().openInputStream(uri);
                                                    if (inputStreamOpenInputStream2 != null) {
                                                        try {
                                                            BitmapFactory.Options options5 = new BitmapFactory.Options();
                                                            options5.inSampleSize = i13;
                                                            options5.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                                            Bitmap bitmapDecodeStream3 = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options5);
                                                            inputStreamOpenInputStream2.close();
                                                            bitmapDecodeBitmap = bitmapDecodeStream3;
                                                        } catch (Throwable th8) {
                                                            try {
                                                                throw th8;
                                                            } catch (Throwable th9) {
                                                                C2528a.m4937f(inputStreamOpenInputStream2, th8);
                                                                throw th9;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th10) {
                                            try {
                                                throw th10;
                                            } catch (Throwable th11) {
                                                C2528a.m4937f(inputStreamOpenInputStream4, th10);
                                                throw th11;
                                            }
                                        }
                                    } else {
                                        i13 = 1;
                                        while (true) {
                                            i14 = i13 * 2;
                                            if (Math.max(options4.outWidth, options4.outHeight) / i14 >= 2048) {
                                                i13 = i14;
                                            } else {
                                                inputStreamOpenInputStream2 = mainActivity2.getContentResolver().openInputStream(uri);
                                                if (inputStreamOpenInputStream2 != null) {
                                                    BitmapFactory.Options options6 = new BitmapFactory.Options();
                                                    options6.inSampleSize = i13;
                                                    options6.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                                    Bitmap bitmapDecodeStream4 = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options6);
                                                    inputStreamOpenInputStream2.close();
                                                    bitmapDecodeBitmap = bitmapDecodeStream4;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            if (bitmapDecodeBitmap != null) {
                                int iMax2 = Math.max(bitmapDecodeBitmap.getWidth(), bitmapDecodeBitmap.getHeight());
                                if (iMax2 <= 2048) {
                                    bitmapCreateScaledBitmap2 = bitmapDecodeBitmap;
                                } else {
                                    float f4 = 2048 / iMax2;
                                    int width = (int) (bitmapDecodeBitmap.getWidth() * f4);
                                    if (width < 1) {
                                        width = 1;
                                    }
                                    int height = (int) (bitmapDecodeBitmap.getHeight() * f4);
                                    if (height < 1) {
                                        height = 1;
                                    }
                                    bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeBitmap, width, height, true);
                                    AbstractC3284h.m5897d(bitmapCreateScaledBitmap2, "createScaledBitmap(...)");
                                }
                                try {
                                    File file3 = new File(mainActivity2.getFilesDir(), "kinetic_glass_source.jpg");
                                    File file4 = new File(mainActivity2.getCacheDir(), "kinetic_glass_source.jpg.tmp");
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file4);
                                    try {
                                        bitmapCreateScaledBitmap2.compress(Bitmap.CompressFormat.JPEG, 94, fileOutputStream2);
                                        fileOutputStream2.close();
                                        if (!file3.exists() || file3.delete()) {
                                            AbstractC3159b.m5799s(file4, file3);
                                            file4.delete();
                                            if (bitmapCreateScaledBitmap2 != bitmapDecodeBitmap) {
                                                bitmapCreateScaledBitmap2.recycle();
                                            }
                                            bitmapDecodeBitmap.recycle();
                                        } else {
                                            if (bitmapCreateScaledBitmap2 != bitmapDecodeBitmap) {
                                                bitmapCreateScaledBitmap2.recycle();
                                            }
                                            bitmapDecodeBitmap.recycle();
                                            z4 = false;
                                        }
                                    } catch (Throwable th12) {
                                        try {
                                            throw th12;
                                        } catch (Throwable th13) {
                                            C2528a.m4937f(fileOutputStream2, th12);
                                            throw th13;
                                        }
                                    }
                                } catch (Throwable th14) {
                                    if (bitmapCreateScaledBitmap2 != bitmapDecodeBitmap) {
                                        bitmapCreateScaledBitmap2.recycle();
                                    }
                                    bitmapDecodeBitmap.recycle();
                                    throw th14;
                                }
                            } else {
                                z4 = false;
                            }
                            mainActivity2.runOnUiThread(new RunnableC0081G(z4, c1497l4, 2));
                            return;
                    }
                }
            });
            return;
        }
        if (i4 == mainActivity.f6838I) {
            C1497l c1497l4 = mainActivity.f6861z;
            if (c1497l4 == null) {
                return;
            }
            mainActivity.f6861z = null;
            int i11 = mainActivity.f6830A;
            data = intent != null ? intent.getData() : null;
            if (i5 != -1 || data == null) {
                c1497l4.m2709d(Boolean.FALSE);
                return;
            } else {
                try {
                    mainActivity.getContentResolver().takePersistableUriPermission(data, 1);
                } catch (SecurityException unused3) {
                }
                executorService.execute(new RunnableC0077C(i11, 1, mainActivity, data, c1497l4));
                return;
            }
        }
        if (i4 == mainActivity.f6837H) {
            final C1497l c1497l5 = mainActivity.f6860y;
            if (c1497l5 == null) {
                return;
            }
            mainActivity.f6860y = null;
            data = intent != null ? intent.getData() : null;
            if (i5 != -1 || data == null) {
                c1497l5.m2709d(Boolean.FALSE);
                return;
            } else {
                try {
                    mainActivity.getContentResolver().takePersistableUriPermission(data, 1);
                } catch (SecurityException unused4) {
                }
                executorService.execute(new Runnable(mainActivity) { // from class: C2.D

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ MainActivity f214j;

                    {
                        this.f214j = mainActivity;
                    }

                    /* JADX WARN: Code duplicated, block: B:134:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:158:0x016f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:160:0x0063 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:161:0x0165 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[LOOP:0: B:19:0x0054->B:21:0x0061, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:87:0x0163 A[LOOP:1: B:85:0x0156->B:87:0x0163, LOOP_END] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap bitmapCreateScaledBitmap;
                        int i12;
                        int i13;
                        InputStream inputStreamOpenInputStream;
                        Bitmap bitmapCreateScaledBitmap2;
                        int i14;
                        int i15;
                        InputStream inputStreamOpenInputStream2;
                        int i16 = i8;
                        Bitmap bitmapDecodeBitmap = null;
                        boolean z4 = true;
                        C1497l c1497l6 = c1497l5;
                        Uri uri = data;
                        MainActivity mainActivity2 = this.f214j;
                        int i17 = 0;
                        switch (i16) {
                            case 0:
                                MainActivity mainActivity3 = MainActivity.f6823T;
                                try {
                                    if (Build.VERSION.SDK_INT >= 28) {
                                        bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(mainActivity2.getContentResolver(), uri), new C0260a(3));
                                    } else {
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        InputStream inputStreamOpenInputStream3 = mainActivity2.getContentResolver().openInputStream(uri);
                                        if (inputStreamOpenInputStream3 != null) {
                                            try {
                                                BitmapFactory.decodeStream(inputStreamOpenInputStream3, null, options);
                                                inputStreamOpenInputStream3.close();
                                                i12 = 1;
                                                while (true) {
                                                    i13 = i12 * 2;
                                                    if (Math.max(options.outWidth, options.outHeight) / i13 >= 2048) {
                                                        i12 = i13;
                                                    } else {
                                                        inputStreamOpenInputStream = mainActivity2.getContentResolver().openInputStream(uri);
                                                        if (inputStreamOpenInputStream != null) {
                                                            try {
                                                                BitmapFactory.Options options3 = new BitmapFactory.Options();
                                                                options3.inSampleSize = i12;
                                                                Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options3);
                                                                inputStreamOpenInputStream.close();
                                                                bitmapDecodeBitmap = bitmapDecodeStream2;
                                                            } catch (Throwable th) {
                                                                try {
                                                                    throw th;
                                                                } catch (Throwable th2) {
                                                                    C2528a.m4937f(inputStreamOpenInputStream, th);
                                                                    throw th2;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                try {
                                                    throw th3;
                                                } catch (Throwable th4) {
                                                    C2528a.m4937f(inputStreamOpenInputStream3, th3);
                                                    throw th4;
                                                }
                                            }
                                        } else {
                                            i12 = 1;
                                            while (true) {
                                                i13 = i12 * 2;
                                                if (Math.max(options.outWidth, options.outHeight) / i13 >= 2048) {
                                                    i12 = i13;
                                                } else {
                                                    inputStreamOpenInputStream = mainActivity2.getContentResolver().openInputStream(uri);
                                                    if (inputStreamOpenInputStream != null) {
                                                        BitmapFactory.Options options4 = new BitmapFactory.Options();
                                                        options4.inSampleSize = i12;
                                                        Bitmap bitmapDecodeStream3 = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options4);
                                                        inputStreamOpenInputStream.close();
                                                        bitmapDecodeBitmap = bitmapDecodeStream3;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception unused5) {
                                }
                                if (bitmapDecodeBitmap != null) {
                                    int iMax = Math.max(bitmapDecodeBitmap.getWidth(), bitmapDecodeBitmap.getHeight());
                                    if (iMax <= 2048) {
                                        bitmapCreateScaledBitmap = bitmapDecodeBitmap;
                                    } else {
                                        float f = 2048 / iMax;
                                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeBitmap, (int) (bitmapDecodeBitmap.getWidth() * f), (int) (bitmapDecodeBitmap.getHeight() * f), true);
                                        AbstractC3284h.m5897d(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                                    }
                                    try {
                                        File file = new File(mainActivity2.getFilesDir(), "kinetic_glass_dock.jpg");
                                        File file2 = new File(mainActivity2.getCacheDir(), "kinetic_glass_dock.jpg.tmp");
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        try {
                                            bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 94, fileOutputStream);
                                            fileOutputStream.close();
                                            if (!file.exists() || file.delete()) {
                                                AbstractC3159b.m5799s(file2, file);
                                                file2.delete();
                                                if (bitmapCreateScaledBitmap != bitmapDecodeBitmap) {
                                                    bitmapCreateScaledBitmap.recycle();
                                                }
                                                bitmapDecodeBitmap.recycle();
                                            } else {
                                                if (bitmapCreateScaledBitmap != bitmapDecodeBitmap) {
                                                    bitmapCreateScaledBitmap.recycle();
                                                }
                                                bitmapDecodeBitmap.recycle();
                                                z4 = false;
                                            }
                                        } catch (Throwable th5) {
                                            try {
                                                throw th5;
                                            } catch (Throwable th6) {
                                                C2528a.m4937f(fileOutputStream, th5);
                                                throw th6;
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        if (bitmapCreateScaledBitmap != bitmapDecodeBitmap) {
                                            bitmapCreateScaledBitmap.recycle();
                                        }
                                        bitmapDecodeBitmap.recycle();
                                        throw th7;
                                    }
                                } else {
                                    z4 = false;
                                }
                                mainActivity2.runOnUiThread(new RunnableC0081G(z4, c1497l6, i17));
                                return;
                            default:
                                MainActivity mainActivity4 = MainActivity.f6823T;
                                try {
                                    if (Build.VERSION.SDK_INT >= 28) {
                                        ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(mainActivity2.getContentResolver(), uri);
                                        AbstractC3284h.m5897d(sourceCreateSource, "createSource(...)");
                                        bitmapDecodeBitmap = ImageDecoder.decodeBitmap(sourceCreateSource, new C0260a(4));
                                    } else {
                                        BitmapFactory.Options options5 = new BitmapFactory.Options();
                                        options5.inJustDecodeBounds = true;
                                        InputStream inputStreamOpenInputStream4 = mainActivity2.getContentResolver().openInputStream(uri);
                                        if (inputStreamOpenInputStream4 != null) {
                                            try {
                                                BitmapFactory.decodeStream(inputStreamOpenInputStream4, null, options5);
                                                inputStreamOpenInputStream4.close();
                                                i14 = 1;
                                                while (true) {
                                                    i15 = i14 * 2;
                                                    if (Math.max(options5.outWidth, options5.outHeight) / i15 >= 2048) {
                                                        i14 = i15;
                                                    } else {
                                                        inputStreamOpenInputStream2 = mainActivity2.getContentResolver().openInputStream(uri);
                                                        if (inputStreamOpenInputStream2 != null) {
                                                            try {
                                                                BitmapFactory.Options options6 = new BitmapFactory.Options();
                                                                options6.inSampleSize = i14;
                                                                options6.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                                                Bitmap bitmapDecodeStream4 = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options6);
                                                                inputStreamOpenInputStream2.close();
                                                                bitmapDecodeBitmap = bitmapDecodeStream4;
                                                            } catch (Throwable th8) {
                                                                try {
                                                                    throw th8;
                                                                } catch (Throwable th9) {
                                                                    C2528a.m4937f(inputStreamOpenInputStream2, th8);
                                                                    throw th9;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th10) {
                                                try {
                                                    throw th10;
                                                } catch (Throwable th11) {
                                                    C2528a.m4937f(inputStreamOpenInputStream4, th10);
                                                    throw th11;
                                                }
                                            }
                                        } else {
                                            i14 = 1;
                                            while (true) {
                                                i15 = i14 * 2;
                                                if (Math.max(options5.outWidth, options5.outHeight) / i15 >= 2048) {
                                                    i14 = i15;
                                                } else {
                                                    inputStreamOpenInputStream2 = mainActivity2.getContentResolver().openInputStream(uri);
                                                    if (inputStreamOpenInputStream2 != null) {
                                                        BitmapFactory.Options options7 = new BitmapFactory.Options();
                                                        options7.inSampleSize = i14;
                                                        options7.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                                        Bitmap bitmapDecodeStream5 = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options7);
                                                        inputStreamOpenInputStream2.close();
                                                        bitmapDecodeBitmap = bitmapDecodeStream5;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception unused6) {
                                }
                                if (bitmapDecodeBitmap != null) {
                                    int iMax2 = Math.max(bitmapDecodeBitmap.getWidth(), bitmapDecodeBitmap.getHeight());
                                    if (iMax2 <= 2048) {
                                        bitmapCreateScaledBitmap2 = bitmapDecodeBitmap;
                                    } else {
                                        float f4 = 2048 / iMax2;
                                        int width = (int) (bitmapDecodeBitmap.getWidth() * f4);
                                        if (width < 1) {
                                            width = 1;
                                        }
                                        int height = (int) (bitmapDecodeBitmap.getHeight() * f4);
                                        if (height < 1) {
                                            height = 1;
                                        }
                                        bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeBitmap, width, height, true);
                                        AbstractC3284h.m5897d(bitmapCreateScaledBitmap2, "createScaledBitmap(...)");
                                    }
                                    try {
                                        File file3 = new File(mainActivity2.getFilesDir(), "kinetic_glass_source.jpg");
                                        File file4 = new File(mainActivity2.getCacheDir(), "kinetic_glass_source.jpg.tmp");
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file4);
                                        try {
                                            bitmapCreateScaledBitmap2.compress(Bitmap.CompressFormat.JPEG, 94, fileOutputStream2);
                                            fileOutputStream2.close();
                                            if (!file3.exists() || file3.delete()) {
                                                AbstractC3159b.m5799s(file4, file3);
                                                file4.delete();
                                                if (bitmapCreateScaledBitmap2 != bitmapDecodeBitmap) {
                                                    bitmapCreateScaledBitmap2.recycle();
                                                }
                                                bitmapDecodeBitmap.recycle();
                                            } else {
                                                if (bitmapCreateScaledBitmap2 != bitmapDecodeBitmap) {
                                                    bitmapCreateScaledBitmap2.recycle();
                                                }
                                                bitmapDecodeBitmap.recycle();
                                                z4 = false;
                                            }
                                        } catch (Throwable th12) {
                                            try {
                                                throw th12;
                                            } catch (Throwable th13) {
                                                C2528a.m4937f(fileOutputStream2, th12);
                                                throw th13;
                                            }
                                        }
                                    } catch (Throwable th14) {
                                        if (bitmapCreateScaledBitmap2 != bitmapDecodeBitmap) {
                                            bitmapCreateScaledBitmap2.recycle();
                                        }
                                        bitmapDecodeBitmap.recycle();
                                        throw th14;
                                    }
                                } else {
                                    z4 = false;
                                }
                                mainActivity2.runOnUiThread(new RunnableC0081G(z4, c1497l6, 2));
                                return;
                        }
                    }
                });
                return;
            }
        }
        if (i4 == mainActivity.f6841L) {
            C1497l c1497l6 = mainActivity.f6834E;
            if (c1497l6 == null) {
                return;
            }
            mainActivity.f6834E = null;
            Uri data2 = intent != null ? intent.getData() : null;
            if (i5 != -1 || data2 == null) {
                c1497l6.m2709d(Boolean.FALSE);
                return;
            } else {
                try {
                    mainActivity.getContentResolver().takePersistableUriPermission(data2, 1);
                } catch (SecurityException unused5) {
                }
                executorService.execute(new RunnableC0079E(mainActivity, data2, mainActivity.f6835F, c1497l6, 0));
                return;
            }
        }
        if (i4 == mainActivity.f6836G) {
            C1497l c1497l7 = mainActivity.f6859x;
            if (c1497l7 == null) {
                return;
            }
            if (i5 != -1 || intent == null) {
                c1497l7.m2709d(null);
                mainActivity.f6859x = null;
                return;
            }
            Intent intent2 = (Intent) intent.getParcelableExtra("android.intent.extra.shortcut.INTENT");
            String stringExtra = intent.getStringExtra("android.intent.extra.shortcut.NAME");
            if (stringExtra == null) {
                stringExtra = "Shortcut";
            }
            if (intent2 != null) {
                c1497l7.m2709d(AbstractC2360w.m4614m(new C2239f("name", stringExtra), new C2239f("intentUri", intent2.toUri(1))));
            } else {
                c1497l7.m2707a("ERROR", "Failed to retrieve configured shortcut intent", null);
            }
            mainActivity.f6859x = null;
        }
        if (i4 != mainActivity.f6842M) {
            if (i4 != mainActivity.f6843N || (c1497l = mainActivity.f6844O) == null) {
                return;
            }
            int i12 = mainActivity.f6845P;
            String str = mainActivity.f6846Q;
            String str2 = mainActivity.f6847R;
            String str3 = mainActivity.f6848S;
            mainActivity.f6844O = null;
            if (i5 != -1) {
                AppWidgetHost appWidgetHost = C0337p1.f1581a;
                try {
                    C0337p1.m775w(mainActivity).deleteAppWidgetId(i12);
                } catch (Exception unused6) {
                }
                c1497l.m2707a("CONFIG_CANCELLED", "Widget configuration was cancelled by user.", null);
                return;
            } else {
                String string = UUID.randomUUID().toString();
                AbstractC3284h.m5897d(string, "toString(...)");
                c1497l.m2709d(AbstractC2360w.m4614m(new C2239f("success", Boolean.TRUE), new C2239f("id", string), new C2239f("appWidgetId", Integer.valueOf(i12)), new C2239f("providerPackage", str), new C2239f("packageName", str), new C2239f("providerClass", str2), new C2239f("className", str2), new C2239f("label", str3)));
                return;
            }
        }
        C1497l c1497l8 = mainActivity.f6844O;
        if (c1497l8 == null) {
            return;
        }
        int i13 = mainActivity.f6845P;
        String str4 = mainActivity.f6846Q;
        String str5 = mainActivity.f6847R;
        String str6 = mainActivity.f6848S;
        if (i5 != -1) {
            AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
            try {
                C0337p1.m775w(mainActivity).deleteAppWidgetId(i13);
            } catch (Exception unused7) {
            }
            mainActivity.f6844O = null;
            c1497l8.m2707a("BIND_CANCELLED", "Widget binding was cancelled by user.", null);
            return;
        }
        AppWidgetHost appWidgetHost3 = C0337p1.f1581a;
        AppWidgetProviderInfo appWidgetProviderInfoM764l = C0337p1.m764l(mainActivity, str4, str5);
        if (appWidgetProviderInfoM764l == null && i13 > 0) {
            appWidgetProviderInfoM764l = AppWidgetManager.getInstance(mainActivity).getAppWidgetInfo(i13);
        }
        if ((appWidgetProviderInfoM764l != null ? appWidgetProviderInfoM764l.configure : null) == null) {
            mainActivity.f6844O = null;
            String string2 = UUID.randomUUID().toString();
            AbstractC3284h.m5897d(string2, "toString(...)");
            c1497l8.m2709d(AbstractC2360w.m4614m(new C2239f("success", Boolean.TRUE), new C2239f("id", string2), new C2239f("appWidgetId", Integer.valueOf(i13)), new C2239f("providerPackage", str4), new C2239f("packageName", str4), new C2239f("providerClass", str5), new C2239f("className", str5), new C2239f("label", str6)));
            return;
        }
        AppWidgetHost appWidgetHostM775w = C0337p1.m775w(mainActivity);
        try {
            try {
                appWidgetHostM775w.startAppWidgetConfigureActivityForResult(mainActivity, i13, 0, mainActivity.f6843N, null);
            } catch (Exception e2) {
                e = e2;
                i6 = i13;
                mainActivity = mainActivity;
                mainActivity.f6844O = null;
                try {
                    appWidgetHostM775w.deleteAppWidgetId(i6);
                } catch (Exception unused8) {
                }
                c1497l8.m2707a("CONFIG_LAUNCH_FAILED", "Could not launch widget configuration: " + e.getMessage(), null);
            }
        } catch (Exception e4) {
            e = e4;
            i6 = i13;
        }
    }

    @Override // p069O2.AbstractActivityC1166c, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f6823T = this;
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("open_route")) {
            overridePendingTransition(0, 0);
        }
        m4125p(getIntent());
    }

    @Override // p069O2.AbstractActivityC1166c, android.app.Activity
    public final void onDestroy() {
        if (AbstractC3284h.m5894a(f6823T, this)) {
            f6823T = null;
        }
        f6825V = false;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        try {
            return super.onGenericMotionEvent(motionEvent);
        } catch (Throwable th) {
            AbstractC0025a.m53o("Caught exception in onGenericMotionEvent: ", th.getMessage(), "MainActivity");
            return false;
        }
    }

    @Override // p069O2.AbstractActivityC1166c, android.app.Activity
    public final void onNewIntent(Intent intent) {
        AbstractC3284h.m5898e(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        if (intent.hasExtra("open_route")) {
            overridePendingTransition(0, 0);
        }
        m4125p(intent);
    }

    @Override // p069O2.AbstractActivityC1166c, android.app.Activity
    public final void onPause() {
        C0340q c0340q;
        super.onPause();
        boolean z4 = false;
        f6824U = false;
        C0343q2 c0343q2 = C0343q2.f1666w;
        if (c0343q2 != null && c0343q2.f1673g) {
            c0343q2.f1673g = false;
            c0343q2.f1687u = null;
            c0343q2.f1674h = null;
            c0343q2.f1675i = null;
            c0343q2.f1676j = null;
            c0343q2.m810b(true);
            c0343q2.m819r();
        }
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService != null && (c0340q = gestureDetectionService.f6743C) != null) {
            c0340q.m800l();
        }
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("open_route")) {
            overridePendingTransition(0, 0);
        }
        SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences.getBoolean("feature_config_notch_touch_visualize", false)) {
            sharedPreferences.edit().putBoolean("feature_config_notch_touch_visualize", false).apply();
            GestureDetectionService gestureDetectionService2 = GestureDetectionService.f6738R0;
            if (gestureDetectionService2 != null) {
                gestureDetectionService2.m4117x();
            }
        }
        C0231S2 c0231s2M4366t = C0231S2.f852q.m4366t(this);
        c0231s2M4366t.f856b.post(new RunnableC0215O1(c0231s2M4366t, z4, 1));
        C0646o c0646oM4371z = C0646o.f2688m.m4371z(this);
        RunnableC0642k runnableC0642k = new RunnableC0642k(c0646oM4371z, 0);
        if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
            runnableC0642k.run();
        } else {
            c0646oM4371z.f2691b.post(runnableC0642k);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    @Override // p069O2.AbstractActivityC1166c, android.app.Activity
    public final void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        boolean z4;
        AbstractC3284h.m5898e(strArr, "permissions");
        AbstractC3284h.m5898e(iArr, "grantResults");
        super.onRequestPermissionsResult(i4, strArr, iArr);
        C1497l c1497l = this.f6857v;
        if (c1497l != null) {
            if (i4 != 101 && i4 != 108) {
                switch (i4) {
                    case 103:
                    case 104:
                    case 105:
                        z4 = false;
                        if (iArr.length != 0) {
                            z4 = true;
                        }
                        c1497l.m2709d(Boolean.valueOf(z4));
                        break;
                }
            } else {
                z4 = false;
                if (iArr.length != 0 && iArr[0] == 0) {
                    z4 = true;
                }
                c1497l.m2709d(Boolean.valueOf(z4));
            }
            this.f6857v = null;
        }
    }

    @Override // p069O2.AbstractActivityC1166c, android.app.Activity
    public final void onResume() {
        super.onResume();
        f6824U = true;
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Throwable th) {
            AbstractC0025a.m53o("Caught exception in onTouchEvent: ", th.getMessage(), "MainActivity");
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m4125p(Intent intent) {
        if (intent != null) {
            if (intent.getBooleanExtra("trial_expired_trigger", false)) {
                String stringExtra = intent.getStringExtra("blocked_feature");
                String stringExtra2 = intent.getStringExtra("blocked_action");
                SharedPreferences.Editor editorEdit = getSharedPreferences("droidlab_prefs", 0).edit();
                editorEdit.remove("show_trial_expired_dialog");
                editorEdit.remove("blocked_feature");
                editorEdit.remove("blocked_action");
                editorEdit.apply();
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0080F(this, stringExtra, stringExtra2, 1), 1000L);
            }
            if (intent.hasExtra("open_feature")) {
                String stringExtra3 = intent.getStringExtra("open_feature");
                int intExtra = intent.getIntExtra("appWidgetId", 0);
                intent.removeExtra("open_feature");
                intent.removeExtra("appWidgetId");
                if (f6825V) {
                    HashMap map = new HashMap();
                    if (stringExtra3 == null) {
                        stringExtra3 = "";
                    }
                    map.put("feature", stringExtra3);
                    if (intExtra != 0) {
                        map.put("appWidgetId", Integer.valueOf(intExtra));
                    }
                    C1530i c1530i = this.f6858w;
                    if (c1530i != null) {
                        c1530i.m2770a("openFeatureDetail", map, null);
                    }
                } else {
                    f6828Y = stringExtra3;
                    f6829Z = intExtra;
                }
            }
            if (intent.hasExtra("open_route")) {
                String stringExtra4 = intent.getStringExtra("open_route");
                boolean booleanExtra = intent.getBooleanExtra("launched_from_background", false);
                intent.removeExtra("open_route");
                intent.removeExtra("launched_from_background");
                if (f6825V) {
                    C1530i c1530i2 = this.f6858w;
                    if (c1530i2 != null) {
                        c1530i2.m2770a("openRoute", AbstractC2360w.m4614m(new C2239f("route", stringExtra4), new C2239f("launchedFromBackground", Boolean.valueOf(booleanExtra))), null);
                    }
                } else {
                    f6826W = stringExtra4;
                    f6827X = booleanExtra;
                }
            }
            if (intent.getBooleanExtra("open_billing", false)) {
                intent.removeExtra("open_billing");
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0075A(this, 0), 1000L);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m4126q() {
        int i4;
        if (TapAccessibilityService.f6868F == null) {
            try {
                i4 = Settings.Secure.getInt(getContentResolver(), "accessibility_enabled");
            } catch (Exception unused) {
                i4 = 0;
            }
            if (i4 != 1) {
                return false;
            }
            Object systemService = getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            if (accessibilityManager != null) {
                Iterator<AccessibilityServiceInfo> it = accessibilityManager.getEnabledAccessibilityServiceList(-1).iterator();
                while (it.hasNext()) {
                    ServiceInfo serviceInfo = it.next().getResolveInfo().serviceInfo;
                    if (!AbstractC3284h.m5894a(serviceInfo.packageName, getPackageName()) || !AbstractC3284h.m5894a(serviceInfo.name, TapAccessibilityService.class.getName())) {
                    }
                }
            }
            ComponentName componentName = new ComponentName(this, (Class<?>) TapAccessibilityService.class);
            String string = Settings.Secure.getString(getContentResolver(), "enabled_accessibility_services");
            if (string != null) {
                String strFlattenToString = componentName.flattenToString();
                AbstractC3284h.m5897d(strFlattenToString, "flattenToString(...)");
                if (AbstractC0437g.m1009h0(string, strFlattenToString, false)) {
                    return true;
                }
                String strFlattenToShortString = componentName.flattenToShortString();
                AbstractC3284h.m5897d(strFlattenToShortString, "flattenToShortString(...)");
                if (AbstractC0437g.m1009h0(string, strFlattenToShortString, false)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m4127r(String str) {
        if (str.length() != 0) {
            try {
                getPackageManager().getPackageInfo(str, 0);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m4128s() {
        ComponentName componentName = new ComponentName(this, (Class<?>) SidetapNotificationListener.class);
        String string = Settings.Secure.getString(getContentResolver(), "enabled_notification_listeners");
        if (string != null) {
            String strFlattenToString = componentName.flattenToString();
            AbstractC3284h.m5897d(strFlattenToString, "flattenToString(...)");
            if (AbstractC0437g.m1009h0(string, strFlattenToString, false)) {
                return true;
            }
            String strFlattenToShortString = componentName.flattenToShortString();
            AbstractC3284h.m5897d(strFlattenToShortString, "flattenToShortString(...)");
            if (AbstractC0437g.m1009h0(string, strFlattenToShortString, false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m4129t() {
        Object systemService = getSystemService("activity");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        Iterator<ActivityManager.RunningServiceInfo> it = ((ActivityManager) systemService).getRunningServices(Integer.MAX_VALUE).iterator();
        while (it.hasNext()) {
            if (GestureDetectionService.class.getName().equals(it.next().service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public final void m4130u(String str, String str2) {
        SharedPreferences.Editor editorEdit = getSharedPreferences("droidlab_prefs", 0).edit();
        editorEdit.remove("show_trial_expired_dialog");
        editorEdit.remove("blocked_feature");
        editorEdit.remove("blocked_action");
        editorEdit.apply();
        runOnUiThread(new RunnableC0080F(this, str, str2, 0));
    }

    /* JADX INFO: renamed from: v */
    public final void m4131v() {
        String str = Build.MANUFACTURER;
        AbstractC3284h.m5897d(str, "MANUFACTURER");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        if (AbstractC0437g.m1009h0(lowerCase, "xiaomi", false) || AbstractC0437g.m1009h0(lowerCase, "redmi", false) || AbstractC0437g.m1009h0(lowerCase, "poco", false)) {
            Intent component = new Intent().setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity"));
            AbstractC3284h.m5897d(component, "setComponent(...)");
            arrayList.add(component);
            Intent component2 = new Intent().setComponent(new ComponentName("com.miui.securitycenter", "com.miui.securitycenter.MainActivity"));
            AbstractC3284h.m5897d(component2, "setComponent(...)");
            arrayList.add(component2);
        } else if (AbstractC0437g.m1009h0(lowerCase, "samsung", false)) {
            Intent component3 = new Intent().setComponent(new ComponentName("com.samsung.android.looper", "com.samsung.android.looper.AutoStartActivity"));
            AbstractC3284h.m5897d(component3, "setComponent(...)");
            arrayList.add(component3);
            Intent component4 = new Intent().setComponent(new ComponentName("com.samsung.android.sm_cn", "com.samsung.android.sm.ui.ram.AutoRunActivity"));
            AbstractC3284h.m5897d(component4, "setComponent(...)");
            arrayList.add(component4);
            Intent component5 = new Intent().setComponent(new ComponentName("com.samsung.android.sm", "com.samsung.android.sm.ui.dashboard.SmartManagerDashBoardActivity"));
            AbstractC3284h.m5897d(component5, "setComponent(...)");
            arrayList.add(component5);
        } else if (AbstractC0437g.m1009h0(lowerCase, "huawei", false) || AbstractC0437g.m1009h0(lowerCase, "honor", false)) {
            Intent component6 = new Intent().setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.startupmgr.ui.StartupNormalAppListActivity"));
            AbstractC3284h.m5897d(component6, "setComponent(...)");
            arrayList.add(component6);
            Intent component7 = new Intent().setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.optimize.bootstart.BootStartActivity"));
            AbstractC3284h.m5897d(component7, "setComponent(...)");
            arrayList.add(component7);
        } else if (AbstractC0437g.m1009h0(lowerCase, "oppo", false) || AbstractC0437g.m1009h0(lowerCase, "realme", false)) {
            Intent component8 = new Intent().setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity"));
            AbstractC3284h.m5897d(component8, "setComponent(...)");
            arrayList.add(component8);
            Intent component9 = new Intent().setComponent(new ComponentName("com.oppo.safe", "com.oppo.safe.permission.startup.StartupAppListActivity"));
            AbstractC3284h.m5897d(component9, "setComponent(...)");
            arrayList.add(component9);
        } else if (AbstractC0437g.m1009h0(lowerCase, "vivo", false) || AbstractC0437g.m1009h0(lowerCase, "iqoo", false)) {
            Intent component10 = new Intent().setComponent(new ComponentName("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.BgStartUpManager"));
            AbstractC3284h.m5897d(component10, "setComponent(...)");
            arrayList.add(component10);
            Intent component11 = new Intent().setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.BgStartUpManagerActivity"));
            AbstractC3284h.m5897d(component11, "setComponent(...)");
            arrayList.add(component11);
        } else if (AbstractC0437g.m1009h0(lowerCase, "oneplus", false)) {
            Intent component12 = new Intent().setComponent(new ComponentName("com.oneplus.security", "com.oneplus.security.chainlaunch.view.ChainLaunchAppListActivity"));
            AbstractC3284h.m5897d(component12, "setComponent(...)");
            arrayList.add(component12);
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + getPackageName()));
        arrayList.add(intent);
        int size = arrayList.size();
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Intent intent2 = (Intent) obj;
            try {
                intent2.addFlags(268435456);
                startActivity(intent2);
                return;
            } catch (Exception unused) {
            }
        }
    }
}
