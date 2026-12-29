package p013C2;

import android.accessibilityservice.AccessibilityService;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.appwidget.AppWidgetHost;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.hardware.camera2.CameraManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.nfc.NfcManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.CalendarContract;
import android.provider.Settings;
import android.speech.tts.TextToSpeech;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import android.widget.Toast;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.SidetapNotificationListener;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import p005B.AbstractC0025a;
import p011C0.C0072s;
import p018D2.AbstractC0196J2;
import p018D2.AbstractC0225R0;
import p018D2.AbstractC0262a1;
import p018D2.AbstractC0363v2;
import p018D2.AbstractC0370x1;
import p018D2.C0171D1;
import p018D2.C0205M;
import p018D2.C0279d3;
import p018D2.C0291g0;
import p018D2.C0337p1;
import p018D2.C0343q2;
import p018D2.C0376z;
import p018D2.ComponentCallbacks2C0314k3;
import p018D2.RunnableC0185H;
import p018D2.RunnableC0215O1;
import p018D2.RunnableC0235T2;
import p019D3.AbstractC0388i;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0443m;
import p024E3.AbstractC0444n;
import p024E3.C0435e;
import p024E3.C0436f;
import p033G2.C0646o;
import p080R0.AbstractC1312d;
import p111a.AbstractC1541a;
import p146h2.C2148g;
import p152i3.C2239f;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0112g {

    /* JADX INFO: renamed from: c */
    public static boolean f323c;

    /* JADX INFO: renamed from: d */
    public static AudioTrack f324d;

    /* JADX INFO: renamed from: e */
    public static final ConcurrentHashMap f325e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    public static volatile String f326f;

    /* JADX INFO: renamed from: g */
    public static volatile JSONArray f327g;

    /* JADX INFO: renamed from: a */
    public final Context f328a;

    /* JADX INFO: renamed from: b */
    public final Handler f329b;

    public C0112g(Context context) {
        AbstractC3284h.m5898e(context, "context");
        this.f328a = context;
        this.f329b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: I */
    public static int m250I(String str) {
        if (str != null && !AbstractC0437g.m1019r0(str)) {
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i4 = 0; i4 < length; i4++) {
                char cCharAt = str.charAt(i4);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            Integer numM1038f0 = AbstractC0444n.m1038f0(sb.toString());
            int iIntValue = numM1038f0 != null ? numM1038f0.intValue() : 10;
            if (iIntValue > 0) {
                return iIntValue;
            }
        }
        return 10;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public static boolean m251b(Context context, String str) {
        JSONArray jSONArray;
        AbstractC3284h.m5898e(str, "routineId");
        AbstractC3284h.m5898e(context, "context");
        try {
            if (!AbstractC1312d.m2393z(context)) {
                Log.d("ActionExecutor", "canExecuteRoutine(" + str + "): Studio inactive / trial expired");
                return false;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
            JSONObject jSONObject = null;
            String string = sharedPreferences.getString("flutter.droidlab_studio_routines", null);
            if (string == null || string.length() == 0) {
                string = sharedPreferences2.getString("droidlab_studio_routines", null);
            }
            if (string != null && string.length() != 0) {
                if (!string.equals(f326f) || f327g == null) {
                    JSONArray jSONArray2 = new JSONArray(string);
                    f326f = string;
                    f327g = jSONArray2;
                    jSONArray = jSONArray2;
                } else {
                    jSONArray = f327g;
                    AbstractC3284h.m5895b(jSONArray);
                }
                int length = jSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                    if (AbstractC3284h.m5894a(jSONObject2.optString("id"), str)) {
                        jSONObject = jSONObject2;
                        break;
                    }
                }
                if (jSONObject == null) {
                    Log.w("ActionExecutor", "canExecuteRoutine(" + str + "): Target routine not found");
                    return false;
                }
                if (!jSONObject.optBoolean("isEnabled", true)) {
                    Log.d("ActionExecutor", "canExecuteRoutine(" + str + "): Routine is disabled");
                    return false;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("constraints");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && !m252h(jSONArrayOptJSONArray, context)) {
                    Log.d("ActionExecutor", "canExecuteRoutine(" + str + "): Macro constraints NOT met");
                    return false;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("actions");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() != 0) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i5 = 0; i5 < length2; i5++) {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i5);
                        String strOptString = jSONObject3.optString("actionId");
                        AbstractC3284h.m5895b(strOptString);
                        if (strOptString.length() != 0 && !strOptString.equals("DELAY")) {
                            switch (strOptString.hashCode()) {
                                case -842770017:
                                    if (strOptString.equals("END_REPEAT")) {
                                    }
                                    return true;
                                case 2131257:
                                    if (!strOptString.equals("ELSE")) {
                                        break;
                                    }
                                    return true;
                                case 36929625:
                                    if (!strOptString.equals("IF_CONDITION")) {
                                        break;
                                    }
                                    return true;
                                case 463630695:
                                    if (!strOptString.equals("STOP_ROUTINE")) {
                                        break;
                                    }
                                    return true;
                                case 707886417:
                                    if (!strOptString.equals("REPEAT_N_TIMES")) {
                                        break;
                                    }
                                    return true;
                                case 1275447284:
                                    if (!strOptString.equals("WAIT_UNTIL")) {
                                        break;
                                    }
                                    return true;
                                case 2049565473:
                                    if (!strOptString.equals("END_IF")) {
                                        break;
                                    }
                                    return true;
                            }
                            JSONArray jSONArrayOptJSONArray3 = jSONObject3.optJSONArray("constraints");
                            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() != 0 && !m252h(jSONArrayOptJSONArray3, context)) {
                            }
                            return true;
                        }
                    }
                    Log.d("ActionExecutor", "canExecuteRoutine(" + str + "): All steps failed their individual constraints");
                    return false;
                }
                Log.d("ActionExecutor", "canExecuteRoutine(" + str + "): Routine has no actions");
                return false;
            }
            Log.w("ActionExecutor", "canExecuteRoutine(" + str + "): No routines found in prefs");
            return false;
        } catch (Exception e2) {
            Log.e("ActionExecutor", "canExecuteRoutine(" + str + ") failed with error: " + e2.getMessage(), e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m252h(JSONArray jSONArray, Context context) {
        AbstractC3284h.m5898e(context, "context");
        if (jSONArray != null && jSONArray.length() != 0) {
            try {
                int length = jSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
                    if (jSONObjectOptJSONObject != null && !m253i(jSONObjectOptJSONObject, context)) {
                        return false;
                    }
                }
            } catch (Exception e2) {
                AbstractC0025a.m54p("Error evaluating constraints: ", e2.getMessage(), "ActionExecutor", e2);
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x0145 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:212:0x034a  */
    /* JADX WARN: Code duplicated, block: B:221:0x035c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x040c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:280:0x040e  */
    /* JADX WARN: Code duplicated, block: B:281:0x0410  */
    /* JADX WARN: Code duplicated, block: B:284:0x041b  */
    /* JADX WARN: Code duplicated, block: B:305:0x0451  */
    /* JADX WARN: Code duplicated, block: B:309:0x045e A[Catch: all -> 0x0483, TryCatch #1 {all -> 0x0483, blocks: (B:307:0x0454, B:309:0x045e, B:312:0x0465, B:315:0x046d, B:317:0x0473), top: B:842:0x0454 }] */
    /* JADX WARN: Code duplicated, block: B:310:0x0462  */
    /* JADX WARN: Code duplicated, block: B:312:0x0465 A[Catch: all -> 0x0483, TryCatch #1 {all -> 0x0483, blocks: (B:307:0x0454, B:309:0x045e, B:312:0x0465, B:315:0x046d, B:317:0x0473), top: B:842:0x0454 }] */
    /* JADX WARN: Code duplicated, block: B:313:0x046a  */
    /* JADX WARN: Code duplicated, block: B:321:0x0483  */
    /* JADX WARN: Code duplicated, block: B:326:0x048b  */
    /* JADX WARN: Code duplicated, block: B:338:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:340:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:341:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:344:0x04b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:346:0x04bb A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:556:0x06f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:627:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:633:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:634:0x07db  */
    /* JADX WARN: Code duplicated, block: B:649:0x07fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:651:0x0802 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:682:0x0871 A[Catch: all -> 0x0874, TryCatch #2 {all -> 0x0874, blocks: (B:680:0x0867, B:682:0x0871, B:687:0x087a, B:689:0x0880, B:691:0x0899, B:701:0x08ce, B:706:0x08d9, B:699:0x08c8, B:698:0x08c3, B:696:0x08be), top: B:844:0x0867, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:685:0x0877  */
    /* JADX WARN: Code duplicated, block: B:687:0x087a A[Catch: all -> 0x0874, TryCatch #2 {all -> 0x0874, blocks: (B:680:0x0867, B:682:0x0871, B:687:0x087a, B:689:0x0880, B:691:0x0899, B:701:0x08ce, B:706:0x08d9, B:699:0x08c8, B:698:0x08c3, B:696:0x08be), top: B:844:0x0867, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:689:0x0880 A[Catch: all -> 0x0874, TryCatch #2 {all -> 0x0874, blocks: (B:680:0x0867, B:682:0x0871, B:687:0x087a, B:689:0x0880, B:691:0x0899, B:701:0x08ce, B:706:0x08d9, B:699:0x08c8, B:698:0x08c3, B:696:0x08be), top: B:844:0x0867, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:691:0x0899 A[Catch: all -> 0x0874, TRY_LEAVE, TryCatch #2 {all -> 0x0874, blocks: (B:680:0x0867, B:682:0x0871, B:687:0x087a, B:689:0x0880, B:691:0x0899, B:701:0x08ce, B:706:0x08d9, B:699:0x08c8, B:698:0x08c3, B:696:0x08be), top: B:844:0x0867, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:693:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:694:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:699:0x08c8 A[Catch: all -> 0x0874, TryCatch #2 {all -> 0x0874, blocks: (B:680:0x0867, B:682:0x0871, B:687:0x087a, B:689:0x0880, B:691:0x0899, B:701:0x08ce, B:706:0x08d9, B:699:0x08c8, B:698:0x08c3, B:696:0x08be), top: B:844:0x0867, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:711:0x08fb A[Catch: all -> 0x0926, TryCatch #3 {all -> 0x0926, blocks: (B:709:0x08f7, B:711:0x08fb, B:714:0x0905, B:716:0x090c, B:718:0x0913), top: B:845:0x08f7 }] */
    /* JADX WARN: Code duplicated, block: B:712:0x0902  */
    /* JADX WARN: Code duplicated, block: B:714:0x0905 A[Catch: all -> 0x0926, TryCatch #3 {all -> 0x0926, blocks: (B:709:0x08f7, B:711:0x08fb, B:714:0x0905, B:716:0x090c, B:718:0x0913), top: B:845:0x08f7 }] */
    /* JADX WARN: Code duplicated, block: B:723:0x092b A[Catch: all -> 0x09b7, TRY_LEAVE, TryCatch #6 {all -> 0x09b7, blocks: (B:721:0x0927, B:723:0x092b), top: B:850:0x0927 }] */
    /* JADX WARN: Code duplicated, block: B:726:0x0930 A[Catch: all -> 0x0937, TRY_ENTER, TryCatch #5 {all -> 0x0937, blocks: (B:726:0x0930, B:730:0x093c, B:731:0x0942, B:733:0x0946, B:735:0x096e, B:739:0x097a, B:742:0x0999), top: B:849:0x092e }] */
    /* JADX WARN: Code duplicated, block: B:729:0x093a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:730:0x093c A[Catch: all -> 0x0937, TryCatch #5 {all -> 0x0937, blocks: (B:726:0x0930, B:730:0x093c, B:731:0x0942, B:733:0x0946, B:735:0x096e, B:739:0x097a, B:742:0x0999), top: B:849:0x092e }] */
    /* JADX WARN: Code duplicated, block: B:731:0x0942 A[Catch: all -> 0x0937, TryCatch #5 {all -> 0x0937, blocks: (B:726:0x0930, B:730:0x093c, B:731:0x0942, B:733:0x0946, B:735:0x096e, B:739:0x097a, B:742:0x0999), top: B:849:0x092e }] */
    /* JADX WARN: Code duplicated, block: B:733:0x0946 A[Catch: all -> 0x0937, TryCatch #5 {all -> 0x0937, blocks: (B:726:0x0930, B:730:0x093c, B:731:0x0942, B:733:0x0946, B:735:0x096e, B:739:0x097a, B:742:0x0999), top: B:849:0x092e }] */
    /* JADX WARN: Code duplicated, block: B:735:0x096e A[Catch: all -> 0x0937, TryCatch #5 {all -> 0x0937, blocks: (B:726:0x0930, B:730:0x093c, B:731:0x0942, B:733:0x0946, B:735:0x096e, B:739:0x097a, B:742:0x0999), top: B:849:0x092e }] */
    /* JADX WARN: Code duplicated, block: B:743:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:746:0x09ba  */
    /* JADX WARN: Code duplicated, block: B:750:0x09d3 A[Catch: all -> 0x09ef, TRY_LEAVE, TryCatch #7 {all -> 0x09ef, blocks: (B:748:0x09c5, B:750:0x09d3), top: B:852:0x09c5 }] */
    /* JADX WARN: Code duplicated, block: B:752:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:763:0x0a46 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:765:0x0a4a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:840:0x08be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:845:0x08f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:896:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:903:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:907:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:691:0x0899, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:750:0x09d3, please report this as an issue */
    /* JADX INFO: renamed from: i */
    public static boolean m253i(JSONObject jSONObject, Context context) {
        boolean z4;
        boolean z5;
        int i4;
        int i5;
        boolean z6;
        GestureDetectionService gestureDetectionService;
        int i6;
        float fSqrt;
        C0171D1 c0171d1;
        Integer numValueOf;
        boolean z7;
        String upperCase;
        Object systemService;
        WindowManager windowManager;
        int i7;
        int i8;
        Display defaultDisplay;
        int rotation;
        int iWidth;
        int iHeight;
        Integer numM1038f0;
        int i9;
        int intExtra;
        String strM5207v;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Object systemService2;
        BluetoothManager bluetoothManager;
        BluetoothAdapter adapter;
        int i10;
        int intExtra2;
        boolean z15;
        Integer numM1038f1;
        Integer numM1038f2;
        Integer numM1038f3;
        Integer numM1038f4;
        boolean z16;
        boolean z17;
        AbstractC3284h.m5898e(context, "context");
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("operator", "equals");
        String strOptString3 = jSONObject.optString("value");
        String strOptString4 = (!jSONObject.has("extraData") || jSONObject.isNull("extraData")) ? null : jSONObject.optString("extraData");
        if (strOptString == null) {
            return true;
        }
        switch (strOptString.hashCode()) {
            case -1901256353:
                if (!strOptString.equals("cellular_data")) {
                    return true;
                }
                Object systemService3 = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService3 instanceof ConnectivityManager ? (ConnectivityManager) systemService3 : null;
                NetworkCapabilities networkCapabilities = connectivityManager != null ? connectivityManager.getNetworkCapabilities(connectivityManager != null ? connectivityManager.getActiveNetwork() : null) : null;
                boolean z18 = networkCapabilities != null && networkCapabilities.hasTransport(0);
                AbstractC3284h.m5895b(strOptString3);
                boolean z19 = z18 == (strOptString3.length() == 0 || strOptString3.equalsIgnoreCase("CONNECTED") || strOptString3.equalsIgnoreCase("ON") || strOptString3.equalsIgnoreCase("TRUE"));
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z19;
                }
                if (z19) {
                    return false;
                }
                return true;
            case -1889025325:
                if (!strOptString.equals("media_playing")) {
                    return true;
                }
                Object systemService4 = context.getSystemService("audio");
                AudioManager audioManager = systemService4 instanceof AudioManager ? (AudioManager) systemService4 : null;
                boolean z20 = (audioManager != null && audioManager.isMusicActive()) == (AbstractC0444n.m1031Y(strOptString3, "PLAYING") || AbstractC0444n.m1031Y(strOptString3, "ON") || AbstractC0444n.m1031Y(strOptString3, "TRUE"));
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z20;
                }
                if (z20) {
                    return false;
                }
                return true;
            case -1881940865:
                if (!strOptString.equals("phone_orientation")) {
                    return true;
                }
                AbstractC3284h.m5898e(context, "context");
                try {
                    systemService = context.getSystemService("window");
                    if (systemService instanceof WindowManager) {
                        windowManager = (WindowManager) systemService;
                    } else {
                        windowManager = null;
                    }
                    if (windowManager == null) {
                        i7 = Build.VERSION.SDK_INT;
                        if (i7 >= 30) {
                            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
                            AbstractC3284h.m5897d(bounds, "getBounds(...)");
                            iWidth = bounds.width();
                            iHeight = bounds.height();
                            if (iWidth > iHeight) {
                                Log.d("ActionExecutor", "Orientation: WindowMetrics bounds w=" + iWidth + " > h=" + iHeight + " => Landscape");
                                z6 = true;
                            } else {
                                i8 = 30;
                            }
                        } else {
                            i8 = 30;
                        }
                        if (i7 >= i8) {
                            try {
                                defaultDisplay = context.getDisplay();
                            } catch (Throwable unused) {
                                defaultDisplay = windowManager.getDefaultDisplay();
                            }
                        } else {
                            defaultDisplay = windowManager.getDefaultDisplay();
                        }
                        if (defaultDisplay == null && ((rotation = defaultDisplay.getRotation()) == 1 || rotation == 3)) {
                            Log.d("ActionExecutor", "Orientation: Display rotation " + rotation + " => Landscape");
                        } else {
                            c0171d1 = C0171D1.f468x;
                            if (c0171d1 != null) {
                                numValueOf = Integer.valueOf(c0171d1.f486r);
                            } else {
                                numValueOf = null;
                            }
                            if (numValueOf == null) {
                            }
                            gestureDetectionService = GestureDetectionService.f6738R0;
                            if (gestureDetectionService != null) {
                                i6 = gestureDetectionService.f6790j0;
                                z5 = true;
                                if (i6 == 1) {
                                    Log.d("ActionExecutor", "Orientation: GestureDetectionService zone 1 => Landscape");
                                } else {
                                    if (i6 != 2) {
                                        if (gestureDetectionService.f6782d0) {
                                            float fAbs = Math.abs(gestureDetectionService.f6779a0);
                                            float fAbs2 = Math.abs(gestureDetectionService.f6780b0);
                                            float fAbs3 = Math.abs(gestureDetectionService.f6781c0);
                                            fSqrt = (float) Math.sqrt((fAbs3 * fAbs3) + (fAbs2 * fAbs2) + (fAbs * fAbs));
                                            if (fSqrt <= 6.0f) {
                                            }
                                        }
                                        return false;
                                    }
                                    Log.d("ActionExecutor", "Orientation: GestureDetectionService zone 2 => Portrait");
                                    z6 = false;
                                }
                                z6 = z5;
                            } else {
                                z5 = true;
                            }
                            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                            i4 = displayMetrics.widthPixels;
                            i5 = displayMetrics.heightPixels;
                            if (i4 > i5) {
                                Log.d("ActionExecutor", "Orientation: DisplayMetrics width " + i4 + " > height " + i5 + " => Landscape");
                                break;
                            } else if (context.getResources().getConfiguration().orientation != 2) {
                                z6 = false;
                            }
                            z6 = z5;
                        }
                        z5 = true;
                        z6 = z5;
                        break;
                    } else {
                        try {
                            c0171d1 = C0171D1.f468x;
                            if (c0171d1 != null) {
                                numValueOf = Integer.valueOf(c0171d1.f486r);
                            } else {
                                numValueOf = null;
                            }
                            if (numValueOf == null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 3)) {
                                Log.d("ActionExecutor", "Orientation: NotchTouchManager rotation " + numValueOf + " => Landscape");
                                z5 = true;
                                z6 = z5;
                            } else {
                                try {
                                    gestureDetectionService = GestureDetectionService.f6738R0;
                                    try {
                                        if (gestureDetectionService != null) {
                                            i6 = gestureDetectionService.f6790j0;
                                            z5 = true;
                                            try {
                                                if (i6 == 1) {
                                                    Log.d("ActionExecutor", "Orientation: GestureDetectionService zone 1 => Landscape");
                                                } else {
                                                    if (i6 != 2) {
                                                        if (gestureDetectionService.f6782d0) {
                                                            float fAbs4 = Math.abs(gestureDetectionService.f6779a0);
                                                            float fAbs5 = Math.abs(gestureDetectionService.f6780b0);
                                                            float fAbs6 = Math.abs(gestureDetectionService.f6781c0);
                                                            fSqrt = (float) Math.sqrt((fAbs6 * fAbs6) + (fAbs5 * fAbs5) + (fAbs4 * fAbs4));
                                                            if (fSqrt <= 6.0f && fAbs6 / fSqrt < 0.65f) {
                                                                if (fAbs4 > fAbs5) {
                                                                    Log.d("ActionExecutor", "Orientation: Sensor gravity gx=" + fAbs4 + " > gy=" + fAbs5 + " => Landscape");
                                                                } else if (fAbs5 > fAbs4) {
                                                                    Log.d("ActionExecutor", "Orientation: Sensor gravity gy=" + fAbs5 + " > gx=" + fAbs4 + " => Portrait");
                                                                }
                                                            }
                                                        }
                                                        return false;
                                                    }
                                                    Log.d("ActionExecutor", "Orientation: GestureDetectionService zone 2 => Portrait");
                                                    z6 = false;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                AbstractC0025a.m53o("Error checking sensor gravity: ", th.getMessage(), "ActionExecutor");
                                            }
                                            z6 = z5;
                                        } else {
                                            z5 = true;
                                        }
                                        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                                        i4 = displayMetrics2.widthPixels;
                                        i5 = displayMetrics2.heightPixels;
                                        if (i4 > i5) {
                                            Log.d("ActionExecutor", "Orientation: DisplayMetrics width " + i4 + " > height " + i5 + " => Landscape");
                                            break;
                                        } else if (context.getResources().getConfiguration().orientation != 2) {
                                            z6 = false;
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    z5 = true;
                                }
                                z6 = z5;
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                } catch (Throwable th3) {
                    AbstractC0025a.m53o("Error checking display rotation: ", th3.getMessage(), "ActionExecutor");
                }
                z7 = !z6;
                AbstractC3284h.m5895b(strOptString3);
                upperCase = strOptString3.toUpperCase(Locale.ROOT);
                AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
                if (!upperCase.equals("PORTRAIT") && upperCase.equals("LANDSCAPE")) {
                    z7 = z6;
                }
                Log.d("ActionExecutor", "Constraint check orientation: target=" + strOptString3 + ", isLandscape=" + z6 + ", matches=" + z7);
                if (AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z7;
                }
                if (z7) {
                    return false;
                }
                return true;
            case -1852293940:
                if (!strOptString.equals("dark_mode")) {
                    return true;
                }
                boolean z21 = ((context.getResources().getConfiguration().uiMode & 48) == 32) == (AbstractC0444n.m1031Y(strOptString3, "DARK") || AbstractC0444n.m1031Y(strOptString3, "ON") || AbstractC0444n.m1031Y(strOptString3, "TRUE"));
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z21;
                }
                if (z21) {
                    return false;
                }
                return true;
            case -1480357435:
                if (!strOptString.equals("ringer_mode")) {
                    return true;
                }
                Object systemService5 = context.getSystemService("audio");
                AudioManager audioManager2 = systemService5 instanceof AudioManager ? (AudioManager) systemService5 : null;
                int ringerMode = audioManager2 != null ? audioManager2.getRingerMode() : 2;
                AbstractC3284h.m5895b(strOptString3);
                String upperCase2 = strOptString3.toUpperCase(Locale.ROOT);
                AbstractC3284h.m5897d(upperCase2, "toUpperCase(...)");
                int iHashCode = upperCase2.hashCode();
                if (iHashCode == -1986416409) {
                    if (upperCase2.equals("NORMAL")) {
                        if (ringerMode == 2) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else if (ringerMode == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                        return z4;
                    }
                    if (!z4) {
                        return true;
                    }
                } else if (iHashCode != -1848997803) {
                    if (iHashCode == 1169293647 && upperCase2.equals("VIBRATE")) {
                        if (ringerMode == 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else if (ringerMode == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                        return z4;
                    }
                    if (!z4) {
                        return true;
                    }
                } else {
                    if (upperCase2.equals("SILENT")) {
                        if (ringerMode == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else if (ringerMode == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                        return z4;
                    }
                    if (!z4) {
                        return true;
                    }
                }
                return false;
            case -1439500848:
                if (!strOptString.equals("orientation")) {
                    return true;
                }
                AbstractC3284h.m5898e(context, "context");
                systemService = context.getSystemService("window");
                if (systemService instanceof WindowManager) {
                    windowManager = (WindowManager) systemService;
                } else {
                    windowManager = null;
                }
                if (windowManager == null) {
                    i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 30) {
                        Rect bounds2 = windowManager.getCurrentWindowMetrics().getBounds();
                        AbstractC3284h.m5897d(bounds2, "getBounds(...)");
                        iWidth = bounds2.width();
                        iHeight = bounds2.height();
                        if (iWidth > iHeight) {
                            Log.d("ActionExecutor", "Orientation: WindowMetrics bounds w=" + iWidth + " > h=" + iHeight + " => Landscape");
                            z6 = true;
                        } else {
                            i8 = 30;
                        }
                    } else {
                        i8 = 30;
                    }
                    if (i7 >= i8) {
                        defaultDisplay = context.getDisplay();
                    } else {
                        defaultDisplay = windowManager.getDefaultDisplay();
                    }
                    if (defaultDisplay == null) {
                        c0171d1 = C0171D1.f468x;
                        if (c0171d1 != null) {
                            numValueOf = Integer.valueOf(c0171d1.f486r);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf == null) {
                        }
                        gestureDetectionService = GestureDetectionService.f6738R0;
                        if (gestureDetectionService != null) {
                            i6 = gestureDetectionService.f6790j0;
                            z5 = true;
                            if (i6 == 1) {
                                Log.d("ActionExecutor", "Orientation: GestureDetectionService zone 1 => Landscape");
                            } else {
                                if (i6 != 2) {
                                    if (gestureDetectionService.f6782d0) {
                                        float fAbs7 = Math.abs(gestureDetectionService.f6779a0);
                                        float fAbs8 = Math.abs(gestureDetectionService.f6780b0);
                                        float fAbs9 = Math.abs(gestureDetectionService.f6781c0);
                                        fSqrt = (float) Math.sqrt((fAbs9 * fAbs9) + (fAbs8 * fAbs8) + (fAbs7 * fAbs7));
                                        if (fSqrt <= 6.0f) {
                                        }
                                        break;
                                    }
                                    return false;
                                }
                                Log.d("ActionExecutor", "Orientation: GestureDetectionService zone 2 => Portrait");
                                z6 = false;
                            }
                            z6 = z5;
                        } else {
                            z5 = true;
                        }
                        DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
                        i4 = displayMetrics3.widthPixels;
                        i5 = displayMetrics3.heightPixels;
                        if (i4 > i5) {
                            Log.d("ActionExecutor", "Orientation: DisplayMetrics width " + i4 + " > height " + i5 + " => Landscape");
                            break;
                        } else if (context.getResources().getConfiguration().orientation != 2) {
                            z6 = false;
                        }
                        z6 = z5;
                    } else {
                        c0171d1 = C0171D1.f468x;
                        if (c0171d1 != null) {
                            numValueOf = Integer.valueOf(c0171d1.f486r);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf == null) {
                        }
                        gestureDetectionService = GestureDetectionService.f6738R0;
                        if (gestureDetectionService != null) {
                            i6 = gestureDetectionService.f6790j0;
                            z5 = true;
                            if (i6 == 1) {
                                Log.d("ActionExecutor", "Orientation: GestureDetectionService zone 1 => Landscape");
                            } else {
                                if (i6 != 2) {
                                    if (gestureDetectionService.f6782d0) {
                                        float fAbs10 = Math.abs(gestureDetectionService.f6779a0);
                                        float fAbs11 = Math.abs(gestureDetectionService.f6780b0);
                                        float fAbs12 = Math.abs(gestureDetectionService.f6781c0);
                                        fSqrt = (float) Math.sqrt((fAbs12 * fAbs12) + (fAbs11 * fAbs11) + (fAbs10 * fAbs10));
                                        if (fSqrt <= 6.0f) {
                                        }
                                        break;
                                    }
                                    return false;
                                }
                                Log.d("ActionExecutor", "Orientation: GestureDetectionService zone 2 => Portrait");
                                z6 = false;
                            }
                            z6 = z5;
                        } else {
                            z5 = true;
                        }
                        DisplayMetrics displayMetrics4 = context.getResources().getDisplayMetrics();
                        i4 = displayMetrics4.widthPixels;
                        i5 = displayMetrics4.heightPixels;
                        if (i4 > i5) {
                            Log.d("ActionExecutor", "Orientation: DisplayMetrics width " + i4 + " > height " + i5 + " => Landscape");
                            break;
                        } else if (context.getResources().getConfiguration().orientation != 2) {
                            z6 = false;
                        }
                        z6 = z5;
                    }
                    break;
                } else {
                    c0171d1 = C0171D1.f468x;
                    if (c0171d1 != null) {
                        numValueOf = Integer.valueOf(c0171d1.f486r);
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf == null) {
                    }
                    gestureDetectionService = GestureDetectionService.f6738R0;
                    if (gestureDetectionService != null) {
                        i6 = gestureDetectionService.f6790j0;
                        z5 = true;
                        if (i6 == 1) {
                            Log.d("ActionExecutor", "Orientation: GestureDetectionService zone 1 => Landscape");
                        } else {
                            if (i6 != 2) {
                                if (gestureDetectionService.f6782d0) {
                                    float fAbs13 = Math.abs(gestureDetectionService.f6779a0);
                                    float fAbs14 = Math.abs(gestureDetectionService.f6780b0);
                                    float fAbs15 = Math.abs(gestureDetectionService.f6781c0);
                                    fSqrt = (float) Math.sqrt((fAbs15 * fAbs15) + (fAbs14 * fAbs14) + (fAbs13 * fAbs13));
                                    if (fSqrt <= 6.0f) {
                                    }
                                    break;
                                }
                                return false;
                            }
                            Log.d("ActionExecutor", "Orientation: GestureDetectionService zone 2 => Portrait");
                            z6 = false;
                        }
                        z6 = z5;
                    } else {
                        z5 = true;
                    }
                    DisplayMetrics displayMetrics5 = context.getResources().getDisplayMetrics();
                    i4 = displayMetrics5.widthPixels;
                    i5 = displayMetrics5.heightPixels;
                    if (i4 > i5) {
                        Log.d("ActionExecutor", "Orientation: DisplayMetrics width " + i4 + " > height " + i5 + " => Landscape");
                        break;
                    } else if (context.getResources().getConfiguration().orientation != 2) {
                        z6 = false;
                    }
                    z6 = z5;
                    break;
                }
                z7 = !z6;
                AbstractC3284h.m5895b(strOptString3);
                upperCase = strOptString3.toUpperCase(Locale.ROOT);
                AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
                if (!upperCase.equals("PORTRAIT")) {
                    z7 = z6;
                }
                Log.d("ActionExecutor", "Constraint check orientation: target=" + strOptString3 + ", isLandscape=" + z6 + ", matches=" + z7);
                if (AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z7;
                }
                if (z7) {
                    return true;
                }
                return false;
            case -1336023298:
                if (!strOptString.equals("screen_state")) {
                    return true;
                }
                Object systemService6 = context.getSystemService("power");
                PowerManager powerManager = systemService6 instanceof PowerManager ? (PowerManager) systemService6 : null;
                boolean zIsInteractive = powerManager != null ? powerManager.isInteractive() : true;
                if (!AbstractC0444n.m1031Y(strOptString3, "ON")) {
                    zIsInteractive = !zIsInteractive;
                }
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return zIsInteractive;
                }
                if (zIsInteractive) {
                    return false;
                }
                return true;
            case -1172151021:
                if (!strOptString.equals("device_locked")) {
                    return true;
                }
                Object systemService7 = context.getSystemService("keyguard");
                KeyguardManager keyguardManager = systemService7 instanceof KeyguardManager ? (KeyguardManager) systemService7 : null;
                boolean z22 = (keyguardManager != null && keyguardManager.isKeyguardLocked()) == (AbstractC0444n.m1031Y(strOptString3, "LOCKED") || AbstractC0444n.m1031Y(strOptString3, "ON") || AbstractC0444n.m1031Y(strOptString3, "TRUE"));
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z22;
                }
                if (z22) {
                    return false;
                }
                return true;
            case -877252910:
                if (!strOptString.equals("battery_level")) {
                    return true;
                }
                Object systemService8 = context.getSystemService("batterymanager");
                BatteryManager batteryManager = systemService8 instanceof BatteryManager ? (BatteryManager) systemService8 : null;
                int intProperty = batteryManager != null ? batteryManager.getIntProperty(4) : -1;
                int iIntValue = 100;
                if (intProperty < 0) {
                    Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                    if (intentRegisterReceiver != null) {
                        i9 = -1;
                        intExtra = intentRegisterReceiver.getIntExtra("level", -1);
                    } else {
                        i9 = -1;
                        intExtra = -1;
                    }
                    int intExtra3 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", i9) : i9;
                    if (intExtra >= 0 && intExtra3 > 0) {
                        intProperty = (int) ((intExtra * 100) / intExtra3);
                    }
                }
                if (intProperty < 0) {
                    intProperty = 50;
                }
                AbstractC3284h.m5895b(strOptString3);
                Integer numM1038f5 = AbstractC0444n.m1038f0(strOptString3);
                int iIntValue2 = numM1038f5 != null ? numM1038f5.intValue() : 50;
                if (strOptString2 != null) {
                    switch (strOptString2) {
                        case "not_equals":
                            if (intProperty != iIntValue2) {
                                return true;
                            }
                        case "greater_than":
                            if (intProperty > iIntValue2) {
                                return true;
                            }
                        case "equals":
                            if (intProperty == iIntValue2) {
                                return true;
                            }
                        case "between":
                            if (strOptString4 != null && (numM1038f0 = AbstractC0444n.m1038f0(strOptString4)) != null) {
                                iIntValue = numM1038f0.intValue();
                            }
                        case "less_than":
                            if (intProperty < iIntValue2) {
                                return true;
                            }
                        default:
                            if (intProperty >= iIntValue2) {
                                return true;
                            }
                    }
                } else if (intProperty >= iIntValue2) {
                    return true;
                }
                return false;
            case -870907421:
                if (!strOptString.equals("battery_saver")) {
                    return true;
                }
                Object systemService9 = context.getSystemService("power");
                PowerManager powerManager2 = systemService9 instanceof PowerManager ? (PowerManager) systemService9 : null;
                boolean z23 = (powerManager2 != null && powerManager2.isPowerSaveMode()) == (AbstractC0444n.m1031Y(strOptString3, "ON") || AbstractC0444n.m1031Y(strOptString3, "TRUE"));
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z23;
                }
                if (z23) {
                    return false;
                }
                return true;
            case -853731970:
                if (!strOptString.equals("vpn_connected")) {
                    return true;
                }
                Object systemService10 = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager2 = systemService10 instanceof ConnectivityManager ? (ConnectivityManager) systemService10 : null;
                NetworkCapabilities networkCapabilities2 = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(connectivityManager2 != null ? connectivityManager2.getActiveNetwork() : null) : null;
                boolean z24 = networkCapabilities2 != null && networkCapabilities2.hasTransport(4);
                AbstractC3284h.m5895b(strOptString3);
                boolean z25 = z24 == (strOptString3.length() == 0 || strOptString3.equalsIgnoreCase("CONNECTED") || strOptString3.equalsIgnoreCase("ON") || strOptString3.equalsIgnoreCase("TRUE"));
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z25;
                }
                if (z25) {
                    return false;
                }
                return true;
            case -574047963:
                if (!strOptString.equals("foreground_app")) {
                    return true;
                }
                TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                if (tapAccessibilityService == null || (strM5207v = tapAccessibilityService.m4171y()) == null) {
                    TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                    String str = tapAccessibilityService2 != null ? tapAccessibilityService2.f6881n : null;
                    strM5207v = str == null ? AbstractC2686a.m5207v(context) : str;
                }
                AbstractC3284h.m5895b(strOptString3);
                String string = AbstractC0437g.m1008E0(strOptString3).toString();
                if (AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    if (strM5207v == null || !strM5207v.equalsIgnoreCase(string)) {
                        return true;
                    }
                } else if (AbstractC3284h.m5894a(strOptString2, "contains")) {
                    if (strM5207v != null && AbstractC0437g.m1009h0(strM5207v, string, true)) {
                        return true;
                    }
                } else if (strM5207v != null && strM5207v.equalsIgnoreCase(string)) {
                    return true;
                }
                return false;
            case -535629524:
                if (!strOptString.equals("dnd_state")) {
                    return true;
                }
                Object systemService11 = context.getSystemService("notification");
                NotificationManager notificationManager = systemService11 instanceof NotificationManager ? (NotificationManager) systemService11 : null;
                int currentInterruptionFilter = notificationManager != null ? notificationManager.getCurrentInterruptionFilter() : 1;
                boolean z26 = (currentInterruptionFilter != 1 && currentInterruptionFilter != 0) == (AbstractC0444n.m1031Y(strOptString3, "ON") || AbstractC0444n.m1031Y(strOptString3, "TRUE"));
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z26;
                }
                if (z26) {
                    return false;
                }
                return true;
            case 190912112:
                if (!strOptString.equals("airplane_mode")) {
                    return true;
                }
                try {
                    z8 = Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
                } catch (Throwable unused4) {
                }
                z9 = z8 == (AbstractC0444n.m1031Y(strOptString3, "ON") || AbstractC0444n.m1031Y(strOptString3, "TRUE"));
                if (AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    if (z9) {
                        return false;
                    }
                    return true;
                }
                return z9;
            case 343715512:
                if (!strOptString.equals("bluetooth_connected")) {
                    return true;
                }
                Object systemService12 = context.getSystemService("audio");
                AudioManager audioManager3 = systemService12 instanceof AudioManager ? (AudioManager) systemService12 : null;
                try {
                    if (audioManager3 != null) {
                        z10 = true;
                        z11 = audioManager3.isBluetoothA2dpOn();
                        systemService2 = context.getSystemService("bluetooth");
                        if (systemService2 instanceof BluetoothManager) {
                            bluetoothManager = (BluetoothManager) systemService2;
                        } else {
                            bluetoothManager = null;
                        }
                        if (bluetoothManager != null) {
                            adapter = bluetoothManager.getAdapter();
                        } else {
                            adapter = null;
                        }
                        if (adapter == null && adapter.isEnabled()) {
                            int profileConnectionState = adapter.getProfileConnectionState(2);
                            int profileConnectionState2 = adapter.getProfileConnectionState(1);
                            if (profileConnectionState == 2 || profileConnectionState2 == 2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                        } else {
                            z12 = false;
                        }
                        if (!z11 || z12) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        AbstractC3284h.m5895b(strOptString3);
                        if (strOptString3.length() != 0 || strOptString3.equalsIgnoreCase("CONNECTED") || strOptString3.equalsIgnoreCase("ON") || strOptString3.equalsIgnoreCase("TRUE")) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z13 == z14) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                            if (z9) {
                                return false;
                            }
                            return true;
                        }
                        return z9;
                    }
                    z10 = true;
                    systemService2 = context.getSystemService("bluetooth");
                    if (systemService2 instanceof BluetoothManager) {
                        bluetoothManager = (BluetoothManager) systemService2;
                    } else {
                        bluetoothManager = null;
                    }
                    if (bluetoothManager != null) {
                        adapter = bluetoothManager.getAdapter();
                    } else {
                        adapter = null;
                    }
                    if (adapter == null) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                } catch (Throwable unused5) {
                }
                if (audioManager3 == null || audioManager3.isBluetoothScoOn() != z10) {
                }
                if (z11) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                AbstractC3284h.m5895b(strOptString3);
                if (strOptString3.length() != 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z13 == z14) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    if (z9) {
                        return true;
                    }
                    return false;
                }
                return z9;
            case 600781123:
                if (!strOptString.equals("charging_state")) {
                    return true;
                }
                Intent intentRegisterReceiver2 = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (intentRegisterReceiver2 != null) {
                    i10 = -1;
                    intExtra2 = intentRegisterReceiver2.getIntExtra("status", -1);
                } else {
                    i10 = -1;
                    intExtra2 = -1;
                }
                boolean z27 = intExtra2 == 2 || intExtra2 == 5;
                int intExtra4 = intentRegisterReceiver2 != null ? intentRegisterReceiver2.getIntExtra("plugged", i10) : -1;
                boolean z28 = intExtra4 == 2;
                boolean z29 = intExtra4 == 1;
                boolean z30 = intExtra4 == 4;
                AbstractC3284h.m5895b(strOptString3);
                String upperCase3 = strOptString3.toUpperCase(Locale.ROOT);
                AbstractC3284h.m5897d(upperCase3, "toUpperCase(...)");
                switch (upperCase3.hashCode()) {
                    case -2087582999:
                        upperCase3.equals("CONNECTED");
                        z30 = z27;
                        break;
                    case -2076224911:
                        upperCase3.equals("CHARGING");
                        z30 = z27;
                        break;
                    case -870314785:
                        if (!upperCase3.equals("DISCHARGING")) {
                            z30 = z27;
                        } else if (z27) {
                            z30 = true;
                        } else {
                            z30 = false;
                        }
                        break;
                    case -217417826:
                        if (!upperCase3.equals("WIRELESS")) {
                            z30 = z27;
                        }
                        break;
                    case 2082:
                        if (!upperCase3.equals("AC")) {
                            z30 = z27;
                        } else {
                            z30 = z29;
                        }
                        break;
                    case 2527:
                        upperCase3.equals("ON");
                        z30 = z27;
                        break;
                    case 78159:
                        if (!upperCase3.equals("OFF")) {
                            z30 = z27;
                        } else if (z27) {
                            z30 = false;
                        } else {
                            z30 = true;
                        }
                        break;
                    case 84324:
                        if (!upperCase3.equals("USB")) {
                            z30 = z27;
                        } else {
                            z30 = z28;
                        }
                        break;
                    case 2583950:
                        upperCase3.equals("TRUE");
                        z30 = z27;
                        break;
                    case 66658563:
                        if (!upperCase3.equals("FALSE")) {
                            z30 = z27;
                        } else if (z27) {
                            z30 = false;
                        } else {
                            z30 = true;
                        }
                        break;
                    case 935892539:
                        if (!upperCase3.equals("DISCONNECTED")) {
                            z30 = z27;
                        } else if (z27) {
                            z30 = false;
                        } else {
                            z30 = true;
                        }
                        break;
                    default:
                        z30 = z27;
                        break;
                }
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z30;
                }
                if (z30) {
                    return false;
                }
                return true;
            case 959853986:
                if (!strOptString.equals("time_window")) {
                    return true;
                }
                AbstractC3284h.m5895b(strOptString3);
                if (!AbstractC0437g.m1009h0(strOptString3, "-", false)) {
                    strOptString3 = AbstractC0025a.m59u(strOptString3, "-", strOptString4 == null ? "" : strOptString4);
                }
                AbstractC3284h.m5895b(strOptString3);
                List listM1026y0 = AbstractC0437g.m1026y0(strOptString3, new String[]{"-"}, 6);
                if (listM1026y0.size() < 2) {
                    return true;
                }
                List listM1026y1 = AbstractC0437g.m1026y0(AbstractC0437g.m1008E0((String) listM1026y0.get(0)).toString(), new String[]{":"}, 6);
                List listM1026y2 = AbstractC0437g.m1026y0(AbstractC0437g.m1008E0((String) listM1026y0.get(1)).toString(), new String[]{":"}, 6);
                String str2 = (String) AbstractC2349l.m4549U(0, listM1026y1);
                int iIntValue3 = ((str2 == null || (numM1038f4 = AbstractC0444n.m1038f0(str2)) == null) ? 0 : numM1038f4.intValue()) * 60;
                String str3 = (String) AbstractC2349l.m4549U(1, listM1026y1);
                int iIntValue4 = iIntValue3 + ((str3 == null || (numM1038f3 = AbstractC0444n.m1038f0(str3)) == null) ? 0 : numM1038f3.intValue());
                String str4 = (String) AbstractC2349l.m4549U(0, listM1026y2);
                int iIntValue5 = ((str4 == null || (numM1038f2 = AbstractC0444n.m1038f0(str4)) == null) ? 0 : numM1038f2.intValue()) * 60;
                String str5 = (String) AbstractC2349l.m4549U(1, listM1026y2);
                int iIntValue6 = iIntValue5 + ((str5 == null || (numM1038f1 = AbstractC0444n.m1038f0(str5)) == null) ? 0 : numM1038f1.intValue());
                Calendar calendar = Calendar.getInstance();
                int i11 = calendar.get(12) + (calendar.get(11) * 60);
                boolean z31 = iIntValue4 > iIntValue6 ? i11 >= iIntValue4 || i11 <= iIntValue6 : iIntValue4 <= i11 && i11 <= iIntValue6;
                if (strOptString4 == null || !AbstractC0444n.m1036d0(strOptString4, "days:", false)) {
                    z15 = true;
                } else {
                    String str6 = (String) AbstractC2360w.m4614m(new C2239f(1, "7"), new C2239f(2, "1"), new C2239f(3, "2"), new C2239f(4, "3"), new C2239f(5, "4"), new C2239f(6, "5"), new C2239f(7, "6")).get(Integer.valueOf(calendar.get(7)));
                    String str7 = str6 != null ? str6 : "";
                    List listM1026y3 = AbstractC0437g.m1026y0(AbstractC0437g.m1021t0(strOptString4, "days:"), new String[]{","}, 6);
                    if (listM1026y3.isEmpty() || listM1026y3.contains(str7)) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                boolean z32 = z31 && z15;
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z32;
                }
                if (z32) {
                    return false;
                }
                return true;
            case 1217526255:
                if (!strOptString.equals("headphones_connected")) {
                    return true;
                }
                Object systemService13 = context.getSystemService("audio");
                AudioManager audioManager4 = systemService13 instanceof AudioManager ? (AudioManager) systemService13 : null;
                AudioDeviceInfo[] devices = audioManager4 != null ? audioManager4.getDevices(2) : null;
                if (devices != null) {
                    int length = devices.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 < length) {
                            AudioDeviceInfo audioDeviceInfo = devices[i12];
                            if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 22) {
                                z16 = true;
                            } else {
                                i12++;
                            }
                        } else {
                            z16 = false;
                        }
                    }
                } else {
                    z16 = false;
                }
                AbstractC3284h.m5895b(strOptString3);
                boolean z33 = z16 == (strOptString3.length() == 0 || strOptString3.equalsIgnoreCase("CONNECTED") || strOptString3.equalsIgnoreCase("ON") || strOptString3.equalsIgnoreCase("TRUE"));
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z33;
                }
                if (!z33) {
                    return true;
                }
                return false;
            case 1931207536:
                if (!strOptString.equals("call_state")) {
                    return true;
                }
                Object systemService14 = context.getSystemService("audio");
                AudioManager audioManager5 = systemService14 instanceof AudioManager ? (AudioManager) systemService14 : null;
                boolean z34 = (audioManager5 != null && audioManager5.getMode() == 2) || (audioManager5 != null && audioManager5.getMode() == 3) || (audioManager5 != null && audioManager5.getMode() == 1);
                try {
                    Object systemService15 = context.getSystemService("phone");
                    TelephonyManager telephonyManager = systemService15 instanceof TelephonyManager ? (TelephonyManager) systemService15 : null;
                    z17 = (telephonyManager == null || AbstractC2686a.m5197l(context, "android.permission.READ_PHONE_STATE") != 0 || telephonyManager.getCallState() == 0) ? false : true;
                } catch (Throwable unused6) {
                }
                z9 = (z34 || z17) == (AbstractC0444n.m1031Y(strOptString3, "IN_CALL") || AbstractC0444n.m1031Y(strOptString3, "ON") || AbstractC0444n.m1031Y(strOptString3, "TRUE") || AbstractC0444n.m1031Y(strOptString3, "ACTIVE"));
                if (AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    if (z9) {
                        return false;
                    }
                    return true;
                }
                return z9;
            case 2032567903:
                if (!strOptString.equals("wifi_connected")) {
                    return true;
                }
                Object systemService16 = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager3 = systemService16 instanceof ConnectivityManager ? (ConnectivityManager) systemService16 : null;
                NetworkCapabilities networkCapabilities3 = connectivityManager3 != null ? connectivityManager3.getNetworkCapabilities(connectivityManager3 != null ? connectivityManager3.getActiveNetwork() : null) : null;
                boolean z35 = networkCapabilities3 != null && networkCapabilities3.hasTransport(1);
                AbstractC3284h.m5895b(strOptString3);
                boolean z36 = z35 == (strOptString3.length() == 0 || strOptString3.equalsIgnoreCase("CONNECTED") || strOptString3.equalsIgnoreCase("ON") || strOptString3.equalsIgnoreCase("TRUE"));
                if (!AbstractC3284h.m5894a(strOptString2, "not_equals")) {
                    return z36;
                }
                if (!z36) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m254k(C0112g c0112g, String str, String str2, int i4) {
        if ((i4 & 2) != 0) {
            str2 = null;
        }
        c0112g.m300j(str, str2, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:236:0x03eb A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x040e  */
    /* JADX WARN: Code duplicated, block: B:252:0x0422  */
    /* JADX WARN: Code duplicated, block: B:261:0x0443 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0447 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x0452 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:320:0x0543 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:328:0x0564  */
    /* JADX WARN: Code duplicated, block: B:335:0x0575  */
    /* JADX WARN: Code duplicated, block: B:344:0x0596 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:346:0x059a A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:349:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:350:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:417:0x06cf A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:419:0x06e1 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:425:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:428:0x06f7 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:433:0x0702  */
    /* JADX WARN: Code duplicated, block: B:436:0x070e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:442:0x071b  */
    /* JADX WARN: Code duplicated, block: B:446:0x072d A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:448:0x0734 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:450:0x073c A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:453:0x0747 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:454:0x074d A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:456:0x0756 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:457:0x075b  */
    /* JADX WARN: Code duplicated, block: B:459:0x075e A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:463:0x0767 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:465:0x0770 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:467:0x0778 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:473:0x078e A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:475:0x0796 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:499:0x07ed A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:519:0x083f A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:521:0x0843 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:525:0x0850 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:527:0x085d  */
    /* JADX WARN: Code duplicated, block: B:528:0x085e A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:531:0x0873 A[Catch: all -> 0x009b, TryCatch #5 {all -> 0x009b, blocks: (B:21:0x0088, B:24:0x0092, B:27:0x009e, B:525:0x0850, B:528:0x085e, B:30:0x00a8, B:33:0x00b2, B:34:0x00b7, B:37:0x00c1, B:38:0x00c6, B:41:0x00d0, B:42:0x00d9, B:45:0x00e3, B:46:0x00ec, B:49:0x00f6, B:52:0x0100, B:53:0x0105, B:56:0x010f, B:57:0x0114, B:60:0x011e, B:61:0x0123, B:64:0x012d, B:65:0x0132, B:68:0x013c, B:69:0x0141, B:72:0x014b, B:73:0x0150, B:76:0x015a, B:77:0x015f, B:80:0x0169, B:81:0x017c, B:84:0x0186, B:85:0x018b, B:88:0x0195, B:89:0x019a, B:92:0x01a4, B:93:0x01a9, B:96:0x01b3, B:97:0x01b8, B:101:0x01c4, B:102:0x01c9, B:105:0x01d3, B:106:0x01d8, B:109:0x01e2, B:110:0x01eb, B:417:0x06cf, B:419:0x06e1, B:421:0x06e7, B:426:0x06f1, B:428:0x06f7, B:434:0x0704, B:439:0x0714, B:443:0x071e, B:444:0x0727, B:446:0x072d, B:451:0x0741, B:453:0x0747, B:459:0x075e, B:467:0x0778, B:470:0x077f, B:472:0x0787, B:473:0x078e, B:476:0x0798, B:479:0x07a0, B:463:0x0767, B:465:0x0770, B:454:0x074d, B:456:0x0756, B:448:0x0734, B:450:0x073c, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:121:0x0214, B:122:0x0219, B:499:0x07ed, B:125:0x0223, B:128:0x022d, B:129:0x0232, B:132:0x023c, B:133:0x0246, B:136:0x0250, B:137:0x0255, B:140:0x025f, B:141:0x0264, B:144:0x026e, B:145:0x0280, B:148:0x028a, B:149:0x028f, B:152:0x0299, B:153:0x029e, B:156:0x02a8, B:157:0x02ad, B:160:0x02b7, B:161:0x02be, B:164:0x02c8, B:167:0x02d2, B:168:0x02d7, B:171:0x02e1, B:172:0x02e6, B:175:0x02f0, B:176:0x02f7, B:179:0x0301, B:180:0x0306, B:184:0x0312, B:185:0x0317, B:188:0x0321, B:189:0x0326, B:192:0x0330, B:193:0x0335, B:196:0x033f, B:198:0x034e, B:199:0x0361, B:200:0x0366, B:203:0x0370, B:204:0x0377, B:207:0x0381, B:208:0x0386, B:211:0x0390, B:212:0x0396, B:215:0x03a0, B:216:0x03a5, B:219:0x03af, B:236:0x03eb, B:238:0x03fd, B:240:0x0403, B:246:0x0410, B:248:0x0416, B:253:0x0424, B:258:0x0434, B:260:0x043a, B:261:0x0443, B:263:0x0447, B:266:0x0452, B:267:0x045a, B:222:0x03b9, B:225:0x03c3, B:226:0x03c8, B:229:0x03d2, B:232:0x03dc, B:233:0x03e1, B:268:0x0468, B:271:0x0472, B:272:0x0477, B:275:0x0481, B:276:0x0486, B:279:0x0490, B:280:0x0495, B:283:0x049f, B:284:0x04a4, B:287:0x04ae, B:288:0x04b3, B:291:0x04bd, B:292:0x04c2, B:519:0x083f, B:521:0x0843, B:295:0x04cc, B:298:0x04d6, B:299:0x04db, B:302:0x04e5, B:304:0x04f3, B:306:0x04fb, B:308:0x0503, B:309:0x0508, B:310:0x0516, B:320:0x0543, B:322:0x0555, B:324:0x055b, B:329:0x0565, B:331:0x056b, B:336:0x0577, B:341:0x0587, B:343:0x058d, B:344:0x0596, B:346:0x059a, B:347:0x05a7, B:351:0x05b4, B:313:0x0524, B:316:0x052e, B:317:0x0537, B:352:0x05bd, B:355:0x05c7, B:356:0x05d0, B:359:0x05da, B:360:0x05df, B:363:0x05e9, B:366:0x05f3, B:367:0x05fc, B:370:0x0606, B:371:0x060b, B:374:0x0615, B:375:0x061a, B:378:0x0624, B:379:0x0629, B:382:0x0633, B:383:0x063c, B:386:0x0646, B:387:0x064b, B:390:0x0655, B:391:0x065a, B:394:0x0664, B:395:0x0669, B:398:0x0673, B:399:0x0678, B:402:0x0682, B:403:0x0687, B:406:0x0691, B:407:0x0696, B:410:0x06a4, B:413:0x06ae, B:414:0x06c1, B:480:0x07a7, B:483:0x07b1, B:484:0x07b6, B:487:0x07c0, B:488:0x07c5, B:491:0x07cf, B:492:0x07d4, B:495:0x07de, B:496:0x07e3, B:500:0x07f6, B:503:0x0800, B:504:0x0807, B:507:0x0810, B:508:0x0817, B:511:0x0820, B:512:0x0825, B:515:0x082e, B:516:0x0836, B:522:0x0847, B:529:0x086b, B:532:0x0890, B:531:0x0873), top: B:557:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:565:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:531:0x0873, please report this as an issue */
    /* JADX INFO: renamed from: l */
    public static final void m255l(String str, C0112g c0112g, String str2, boolean z4, PowerManager.WakeLock wakeLock) {
        String str3;
        boolean z5;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        boolean z6;
        C0343q2 c0343q2;
        String string;
        String str4;
        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3;
        SharedPreferences sharedPreferences3;
        boolean z7;
        C0279d3 c0279d3;
        Context context;
        C0279d3 c0279d4;
        SharedPreferences sharedPreferences4;
        SharedPreferences sharedPreferences5;
        boolean z8;
        boolean z9;
        boolean z10;
        String string2;
        Context context2;
        C2148g c2148g = C0646o.f2688m;
        try {
            try {
                try {
                    String strM2365K = AbstractC1312d.m2365K(c0112g.f328a, str);
                    try {
                        try {
                            str3 = "Fatal error during action execution (";
                            try {
                                C0376z.f1869r.m4367v(c0112g.f328a).m882n(str2, strM2365K);
                            } catch (Exception e2) {
                                e = e2;
                                Log.w("ActionExecutor", "ActionPulseHud trigger error: " + e.getMessage());
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str3 = "Fatal error during action execution (";
                        } catch (Throwable th) {
                            th = th;
                            str3 = "Fatal error during action execution (";
                            try {
                                Log.e("ActionExecutor", str3 + str2 + "): " + th.getMessage(), th);
                                if (!wakeLock.isHeld()) {
                                    return;
                                }
                                wakeLock.release();
                            } catch (Throwable th2) {
                                try {
                                    if (wakeLock.isHeld()) {
                                        wakeLock.release();
                                    }
                                } catch (Exception unused) {
                                }
                                throw th2;
                            }
                        }
                        switch (str2.hashCode()) {
                            case -2100835548:
                                if (!str2.equals("QUICK_NOTE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m319x();
                                }
                                break;
                            case -2081717735:
                                if (!str2.equals("OPEN_OMNI_SEARCH")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager = AbstractC0196J2.f617a;
                                    context2 = c0112g.f328a;
                                    AbstractC3284h.m5898e(context2, "context");
                                    if (Settings.canDrawOverlays(context2)) {
                                        AbstractC0196J2.f623g.post(new RunnableC0185H(context2, 16));
                                    }
                                }
                                break;
                            case -2031188609:
                                if (!str2.equals("TOGGLE_TOUCHPAD")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    componentCallbacks2C0314k3 = ComponentCallbacks2C0314k3.f1355U;
                                    if (componentCallbacks2C0314k3 != null) {
                                        componentCallbacks2C0314k3.m687k();
                                    }
                                }
                                break;
                            case -1979405184:
                                if (!str2.equals("TRIGGER_FLOATPIN")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager2 = AbstractC0225R0.f807a;
                                    AbstractC0225R0.m540p(c0112g.f328a);
                                }
                                break;
                            case -1877875145:
                                if (!str2.equals("SWIPE_DOWN_OR_NEXT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m279U();
                                }
                                break;
                            case -1840644466:
                                if (!str2.equals("MEDIA_NEXT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m272N(87);
                                }
                                break;
                            case -1840572978:
                                if (!str2.equals("MEDIA_PREV")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m272N(88);
                                }
                                break;
                            case -1757701583:
                                if (!str2.equals("TRIGGER_MULTI_FINGER_SWIPE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager3 = AbstractC0370x1.f1845a;
                                    AbstractC0370x1.m868b(c0112g.f328a);
                                }
                                break;
                            case -1710428988:
                                if (!str2.equals("TOGGLE_HOTSPOT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m295f0();
                                }
                                break;
                            case -1703471444:
                                if (!str2.equals("CALMSCREEN_FILTER")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m304m(str);
                                }
                                break;
                            case -1658244879:
                                if (!str2.equals("TOGGLE_FLASHLIGHT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m293e0();
                                }
                                break;
                            case -1624202410:
                                if (!str2.equals("COPY_SCREEN_TEXT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m288c();
                                }
                                break;
                            case -1624137564:
                                if (!str2.equals("TRIGGER_FLOATING_APPS")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    sharedPreferences4 = c0112g.f328a.getSharedPreferences("droidlab_prefs", 0);
                                    sharedPreferences5 = c0112g.f328a.getSharedPreferences("FlutterSharedPreferences", 0);
                                    if (!sharedPreferences5.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences5.getBoolean("droidlab_is_premium", false) || sharedPreferences4.getBoolean("droidlab_is_premium", false)) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (!sharedPreferences4.getBoolean("is_trial_expired", false) || sharedPreferences5.getBoolean("flutter.is_trial_expired", false)) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    long j4 = sharedPreferences4.getLong("trial_start_time", 0L);
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (!z8 && (z9 || (j4 > 0 && jCurrentTimeMillis > j4 + 604800000))) {
                                        AbstractC1312d.m2356B(c0112g.f328a, "floating_apps", str2);
                                    } else {
                                        if (sharedPreferences5.contains("flutter.feature_config_floating_apps_auto_expand")) {
                                            z5 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_auto_expand", false);
                                        } else if (sharedPreferences4.contains("feature_config_floating_apps_auto_expand")) {
                                            z5 = sharedPreferences4.getBoolean("feature_config_floating_apps_auto_expand", false);
                                        }
                                        if (sharedPreferences5.contains("flutter.feature_config_floating_apps_suppress_notif")) {
                                            z10 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_suppress_notif", true);
                                        } else if (sharedPreferences4.contains("feature_config_floating_apps_suppress_notif")) {
                                            z10 = sharedPreferences4.getBoolean("feature_config_floating_apps_suppress_notif", true);
                                        } else {
                                            z10 = true;
                                        }
                                        if (str != null || str.length() == 0) {
                                            string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                            if (string2 == null) {
                                                string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                            }
                                        } else {
                                            string2 = str;
                                        }
                                        if (string2 == null && string2.length() != 0 && !AbstractC3284h.m5894a(string2, "all")) {
                                            AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                        } else if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10) && string2 != null && string2.length() != 0) {
                                            AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                        }
                                    }
                                }
                                break;
                            case -1617703055:
                                if (!str2.equals("LOCK_SCREEN_FX")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    C0646o c0646oM4371z = c2148g.m4371z(c0112g.f328a);
                                    c0646oM4371z.f2691b.post(new RunnableC0215O1(c0646oM4371z, z4, 3));
                                }
                                break;
                            case -1605921642:
                                if (!str2.equals("LAUNCH_APP_BUBBLE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    sharedPreferences4 = c0112g.f328a.getSharedPreferences("droidlab_prefs", 0);
                                    sharedPreferences5 = c0112g.f328a.getSharedPreferences("FlutterSharedPreferences", 0);
                                    if (sharedPreferences5.getBoolean("flutter.droidlab_is_premium", false)) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                    }
                                    if (sharedPreferences4.getBoolean("is_trial_expired", false)) {
                                        z9 = true;
                                    } else {
                                        z9 = true;
                                    }
                                    long j5 = sharedPreferences4.getLong("trial_start_time", 0L);
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    if (!z8) {
                                        if (sharedPreferences5.contains("flutter.feature_config_floating_apps_auto_expand")) {
                                            z5 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_auto_expand", false);
                                        } else if (sharedPreferences4.contains("feature_config_floating_apps_auto_expand")) {
                                            z5 = sharedPreferences4.getBoolean("feature_config_floating_apps_auto_expand", false);
                                        }
                                        if (sharedPreferences5.contains("flutter.feature_config_floating_apps_suppress_notif")) {
                                            z10 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_suppress_notif", true);
                                        } else if (sharedPreferences4.contains("feature_config_floating_apps_suppress_notif")) {
                                            z10 = sharedPreferences4.getBoolean("feature_config_floating_apps_suppress_notif", true);
                                        } else {
                                            z10 = true;
                                        }
                                        if (str != null) {
                                            string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                            if (string2 == null) {
                                                string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                            }
                                        } else {
                                            string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                            if (string2 == null) {
                                                string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                            }
                                        }
                                        if (string2 == null) {
                                            if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                                AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                            }
                                        } else if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                            AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                        }
                                    } else {
                                        if (sharedPreferences5.contains("flutter.feature_config_floating_apps_auto_expand")) {
                                            z5 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_auto_expand", false);
                                        } else if (sharedPreferences4.contains("feature_config_floating_apps_auto_expand")) {
                                            z5 = sharedPreferences4.getBoolean("feature_config_floating_apps_auto_expand", false);
                                        }
                                        if (sharedPreferences5.contains("flutter.feature_config_floating_apps_suppress_notif")) {
                                            z10 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_suppress_notif", true);
                                        } else if (sharedPreferences4.contains("feature_config_floating_apps_suppress_notif")) {
                                            z10 = sharedPreferences4.getBoolean("feature_config_floating_apps_suppress_notif", true);
                                        } else {
                                            z10 = true;
                                        }
                                        if (str != null) {
                                            string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                            if (string2 == null) {
                                                string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                            }
                                        } else {
                                            string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                            if (string2 == null) {
                                                string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                            }
                                        }
                                        if (string2 == null) {
                                            if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                                AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                            }
                                        } else if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                            AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                        }
                                    }
                                }
                                break;
                            case -1572859090:
                                if (!str2.equals("TRIGGER_BACK")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m313s0();
                                }
                                break;
                            case -1572666586:
                                if (!str2.equals("TRIGGER_HOME")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m315t0();
                                }
                                break;
                            case -1558931222:
                                if (!str2.equals("OPEN_QUICK_SETTINGS")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m266G();
                                }
                                break;
                            case -1356651095:
                                if (!str2.equals("EMERGENCY_SOS")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m296g();
                                }
                                break;
                            case -1251966967:
                                if (!str2.equals("TOGGLE_ROTATION")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m306n0();
                                }
                                break;
                            case -1233034397:
                                if (!str2.equals("TOGGLE_BLUETOOTH")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m289c0();
                                }
                                break;
                            case -1231558454:
                                if (!str2.equals("TRIGGER_FLOAT_WEB")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager4 = AbstractC0262a1.f1031a;
                                    AbstractC0262a1.m622q(c0112g.f328a, strM2365K);
                                }
                                break;
                            case -1162275248:
                                if (!str2.equals("LAUNCH_SELFIE_CAMERA")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m320y();
                                }
                                break;
                            case -1106567887:
                                if (!str2.equals("LAUNCH_CAMERA")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m317v();
                                }
                                break;
                            case -1085067351:
                                if (!str2.equals("PREV_RECENT_APP")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m283Y();
                                }
                                break;
                            case -1038388132:
                                if (!str2.equals("TRIGGER_AUDIO_SCREEN")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    int i4 = C0205M.f657a;
                                    C0205M.m518l(c0112g.f328a);
                                }
                                break;
                            case -1015619201:
                                if (!str2.equals("OPEN_SPOTLIGHT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager5 = AbstractC0196J2.f617a;
                                    context2 = c0112g.f328a;
                                    AbstractC3284h.m5898e(context2, "context");
                                    if (Settings.canDrawOverlays(context2)) {
                                        AbstractC0196J2.f623g.post(new RunnableC0185H(context2, 16));
                                    }
                                }
                                break;
                            case -1000385793:
                                if (!str2.equals("VOICE_NOTE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m261B();
                                }
                                break;
                            case -984299096:
                                if (!str2.equals("MINIMIZE_FLOAT_WIDGET")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    AppWidgetHost appWidgetHost = C0337p1.f1581a;
                                    C0337p1.m735B(c0112g.f328a, str);
                                }
                                break;
                            case -940878678:
                                if (!str2.equals("TRIGGER_SIDE_DECK")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    sharedPreferences = c0112g.f328a.getSharedPreferences("droidlab_prefs", 0);
                                    sharedPreferences2 = c0112g.f328a.getSharedPreferences("FlutterSharedPreferences", 0);
                                    if (!sharedPreferences2.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences2.getBoolean("droidlab_is_premium", false) || sharedPreferences.getBoolean("droidlab_is_premium", false)) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    z5 = !sharedPreferences.getBoolean("is_trial_expired", false) || sharedPreferences2.getBoolean("flutter.is_trial_expired", false);
                                    long j6 = sharedPreferences.getLong("trial_start_time", 0L);
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    if (!z6 && (z5 || (j6 > 0 && jCurrentTimeMillis3 > j6 + 604800000))) {
                                        AbstractC1312d.m2356B(c0112g.f328a, "smart_sidebar", str2);
                                    } else {
                                        c0343q2 = C0343q2.f1666w;
                                        if (c0343q2 == null) {
                                            Context context3 = c0112g.f328a;
                                            AbstractC3284h.m5898e(context3, "context");
                                            C0343q2 c0343q3 = new C0343q2(context3, c0112g);
                                            C0343q2.f1666w = c0343q3;
                                            c0343q2 = c0343q3;
                                        }
                                        string = sharedPreferences.getString("feature_config_smart_sidebar_position", "right");
                                        if (string == null) {
                                            str4 = "right";
                                        } else {
                                            str4 = string;
                                        }
                                        c0343q2.m818o(str4, AbstractC3284h.m5894a(str2, "TRIGGER_SIDE_DECK"));
                                    }
                                }
                                break;
                            case -898127694:
                                if (!str2.equals("TOGGLE_FLOAT_WIDGET")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
                                    C0337p1.m750Q(c0112g.f328a, str);
                                }
                                break;
                            case -726325402:
                                if (!str2.equals("TOGGLE_SIDE_DECK")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    sharedPreferences = c0112g.f328a.getSharedPreferences("droidlab_prefs", 0);
                                    sharedPreferences2 = c0112g.f328a.getSharedPreferences("FlutterSharedPreferences", 0);
                                    if (sharedPreferences2.getBoolean("flutter.droidlab_is_premium", false)) {
                                        z6 = true;
                                    } else {
                                        z6 = true;
                                    }
                                    if (sharedPreferences.getBoolean("is_trial_expired", false)) {
                                    }
                                    long j7 = sharedPreferences.getLong("trial_start_time", 0L);
                                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                                    if (!z6) {
                                        c0343q2 = C0343q2.f1666w;
                                        if (c0343q2 == null) {
                                            Context context4 = c0112g.f328a;
                                            AbstractC3284h.m5898e(context4, "context");
                                            C0343q2 c0343q4 = new C0343q2(context4, c0112g);
                                            C0343q2.f1666w = c0343q4;
                                            c0343q2 = c0343q4;
                                        }
                                        string = sharedPreferences.getString("feature_config_smart_sidebar_position", "right");
                                        if (string == null) {
                                            str4 = "right";
                                        } else {
                                            str4 = string;
                                        }
                                        c0343q2.m818o(str4, AbstractC3284h.m5894a(str2, "TRIGGER_SIDE_DECK"));
                                    } else {
                                        c0343q2 = C0343q2.f1666w;
                                        if (c0343q2 == null) {
                                            Context context5 = c0112g.f328a;
                                            AbstractC3284h.m5898e(context5, "context");
                                            C0343q2 c0343q5 = new C0343q2(context5, c0112g);
                                            C0343q2.f1666w = c0343q5;
                                            c0343q2 = c0343q5;
                                        }
                                        string = sharedPreferences.getString("feature_config_smart_sidebar_position", "right");
                                        if (string == null) {
                                            str4 = "right";
                                        } else {
                                            str4 = string;
                                        }
                                        c0343q2.m818o(str4, AbstractC3284h.m5894a(str2, "TRIGGER_SIDE_DECK"));
                                    }
                                }
                                break;
                            case -721900657:
                                if (!str2.equals("TRIGGER_CLIPBOARD")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    SharedPreferences sharedPreferences6 = c0112g.f328a.getSharedPreferences("droidlab_prefs", 0);
                                    if (sharedPreferences6.getBoolean("feature_clipboard", false) && sharedPreferences6.getBoolean("service_active", false)) {
                                        boolean z11 = GestureDetectionService.f6735O0;
                                        GestureDetectionService gestureDetectionServiceM2803I = AbstractC1541a.m2803I();
                                        if (gestureDetectionServiceM2803I != null) {
                                            gestureDetectionServiceM2803I.m4092B();
                                        }
                                    } else {
                                        Toast.makeText(c0112g.f328a, R.string.clipboard_feature_disabled, 0).show();
                                    }
                                }
                                break;
                            case -668172075:
                                if (!str2.equals("SWITCH_AUDIO_OUTPUT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m281W();
                                }
                                break;
                            case -514089029:
                                if (!str2.equals("TRIGGER_TOUCHPAD")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    componentCallbacks2C0314k3 = ComponentCallbacks2C0314k3.f1355U;
                                    if (componentCallbacks2C0314k3 != null) {
                                        componentCallbacks2C0314k3.m687k();
                                    }
                                }
                                break;
                            case -452591987:
                                if (!str2.equals("OPEN_MOST_USED_APPS")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m265F();
                                }
                                break;
                            case -438784096:
                                if (!str2.equals("TOGGLE_SILENT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m308o0();
                                }
                                break;
                            case -366076529:
                                if (!str2.equals("TOGGLE_DND")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m291d0();
                                }
                                break;
                            case -366068036:
                                if (!str2.equals("TOGGLE_MIC")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m301j0();
                                }
                                break;
                            case -366067168:
                                if (!str2.equals("TOGGLE_NFC")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m303l0();
                                }
                                break;
                            case -177475113:
                                if (!str2.equals("AI_TRANSLATE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m260A();
                                }
                                break;
                            case -141911897:
                                if (!str2.equals("TRIGGER_TASKBAR")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    SharedPreferences sharedPreferences7 = c0112g.f328a.getSharedPreferences("droidlab_prefs", 0);
                                    sharedPreferences3 = c0112g.f328a.getSharedPreferences("FlutterSharedPreferences", 0);
                                    if (!sharedPreferences3.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences3.getBoolean("droidlab_is_premium", false) || sharedPreferences7.getBoolean("droidlab_is_premium", false)) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    z5 = !sharedPreferences7.getBoolean("is_trial_expired", false) || sharedPreferences3.getBoolean("flutter.is_trial_expired", false);
                                    long j8 = sharedPreferences7.getLong("trial_start_time", 0L);
                                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                                    if (!z7 && (z5 || (j8 > 0 && jCurrentTimeMillis5 > j8 + 604800000))) {
                                        AbstractC1312d.m2356B(c0112g.f328a, "taskbar", str2);
                                    } else {
                                        c0279d3 = C0279d3.f1096w;
                                        if (c0279d3 == null) {
                                            context = c0112g.f328a;
                                            AbstractC3284h.m5898e(context, "context");
                                            c0279d4 = C0279d3.f1096w;
                                            if (c0279d4 == null) {
                                                c0279d4 = new C0279d3(context, c0112g);
                                                C0279d3.f1096w = c0279d4;
                                            }
                                            c0279d3 = c0279d4;
                                        }
                                        c0279d3.f1100d.post(new RunnableC0235T2(c0279d3, 8));
                                    }
                                }
                                break;
                            case -114980043:
                                if (!str2.equals("READ_SCREEN")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m270L();
                                }
                                break;
                            case -69301206:
                                if (!str2.equals("MULTI_FINGER_SWIPE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager6 = AbstractC0370x1.f1845a;
                                    AbstractC0370x1.m868b(c0112g.f328a);
                                }
                                break;
                            case -68272634:
                                if (!str2.equals("SWIPE_TO_TOP_OR_PREV")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m280V();
                                }
                                break;
                            case -52303261:
                                if (!str2.equals("TOGGLE_TASKBAR")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    SharedPreferences sharedPreferences8 = c0112g.f328a.getSharedPreferences("droidlab_prefs", 0);
                                    sharedPreferences3 = c0112g.f328a.getSharedPreferences("FlutterSharedPreferences", 0);
                                    if (sharedPreferences3.getBoolean("flutter.droidlab_is_premium", false)) {
                                        z7 = true;
                                    } else {
                                        z7 = true;
                                    }
                                    if (sharedPreferences8.getBoolean("is_trial_expired", false)) {
                                    }
                                    long j9 = sharedPreferences8.getLong("trial_start_time", 0L);
                                    long jCurrentTimeMillis6 = System.currentTimeMillis();
                                    if (!z7) {
                                        c0279d3 = C0279d3.f1096w;
                                        if (c0279d3 == null) {
                                            context = c0112g.f328a;
                                            AbstractC3284h.m5898e(context, "context");
                                            c0279d4 = C0279d3.f1096w;
                                            if (c0279d4 == null) {
                                                c0279d4 = new C0279d3(context, c0112g);
                                                C0279d3.f1096w = c0279d4;
                                            }
                                            c0279d3 = c0279d4;
                                        }
                                        c0279d3.f1100d.post(new RunnableC0235T2(c0279d3, 8));
                                    } else {
                                        c0279d3 = C0279d3.f1096w;
                                        if (c0279d3 == null) {
                                            context = c0112g.f328a;
                                            AbstractC3284h.m5898e(context, "context");
                                            c0279d4 = C0279d3.f1096w;
                                            if (c0279d4 == null) {
                                                c0279d4 = new C0279d3(context, c0112g);
                                                C0279d3.f1096w = c0279d4;
                                            }
                                            c0279d3 = c0279d4;
                                        }
                                        c0279d3.f1100d.post(new RunnableC0235T2(c0279d3, 8));
                                    }
                                }
                                break;
                            case -41460915:
                                if (!str2.equals("TRIGGER_SPOTLIGHT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager7 = AbstractC0196J2.f617a;
                                    context2 = c0112g.f328a;
                                    AbstractC3284h.m5898e(context2, "context");
                                    if (Settings.canDrawOverlays(context2)) {
                                        AbstractC0196J2.f623g.post(new RunnableC0185H(context2, 16));
                                    }
                                }
                                break;
                            case -4880828:
                                if (!str2.equals("TOGGLE_POWER_MENU")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m305m0();
                                }
                                break;
                            case 2511358:
                                if (!str2.equals("REDO")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m268J(true);
                                }
                                break;
                            case 2609380:
                                if (!str2.equals("UNDO")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m268J(false);
                                }
                                break;
                            case 67303276:
                                if (!str2.equals("OPEN_MAPS")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m316u("com.google.android.apps.maps");
                                }
                                break;
                            case 106487296:
                                if (!str2.equals("LOCK_SCREEN")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else if (!c0112g.f328a.getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_screen_off_fx", true)) {
                                    c0112g.m262C();
                                } else {
                                    C0646o c0646oM4371z2 = c2148g.m4371z(c0112g.f328a);
                                    c0646oM4371z2.f2691b.post(new RunnableC0215O1(c0646oM4371z2, z4, 3));
                                }
                                break;
                            case 190161534:
                                if (!str2.equals("TIMER_TRIGGER")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m277S(strM2365K);
                                }
                                break;
                            case 190946327:
                                if (!str2.equals("OPEN_CALCULATOR")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m264E();
                                }
                                break;
                            case 212073275:
                                if (!str2.equals("STUDIO_ROUTINE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else if (str != null) {
                                    c0112g.m307o(str, false);
                                }
                                break;
                            case 227102750:
                                if (!str2.equals("TAKE_SCREENSHOT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m284Z();
                                }
                                break;
                            case 241236070:
                                if (!str2.equals("MEDIA_PLAY_PAUSE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m272N(85);
                                }
                                break;
                            case 288011789:
                                if (!str2.equals("READ_CLIPBOARD")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m269K();
                                }
                                break;
                            case 335962614:
                                if (!str2.equals("TOGGLE_AUTO_BRIGHTNESS")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m287b0();
                                }
                                break;
                            case 462903711:
                                if (!str2.equals("OPEN_APP_BUBBLE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                }
                                sharedPreferences4 = c0112g.f328a.getSharedPreferences("droidlab_prefs", 0);
                                sharedPreferences5 = c0112g.f328a.getSharedPreferences("FlutterSharedPreferences", 0);
                                if (sharedPreferences5.getBoolean("flutter.droidlab_is_premium", false)) {
                                    z8 = true;
                                } else {
                                    z8 = true;
                                }
                                if (sharedPreferences4.getBoolean("is_trial_expired", false)) {
                                    z9 = true;
                                } else {
                                    z9 = true;
                                }
                                long j10 = sharedPreferences4.getLong("trial_start_time", 0L);
                                long jCurrentTimeMillis7 = System.currentTimeMillis();
                                if (!z8) {
                                    if (sharedPreferences5.contains("flutter.feature_config_floating_apps_auto_expand")) {
                                        z5 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_auto_expand", false);
                                    } else if (sharedPreferences4.contains("feature_config_floating_apps_auto_expand")) {
                                        z5 = sharedPreferences4.getBoolean("feature_config_floating_apps_auto_expand", false);
                                    }
                                    if (sharedPreferences5.contains("flutter.feature_config_floating_apps_suppress_notif")) {
                                        z10 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_suppress_notif", true);
                                    } else if (sharedPreferences4.contains("feature_config_floating_apps_suppress_notif")) {
                                        z10 = sharedPreferences4.getBoolean("feature_config_floating_apps_suppress_notif", true);
                                    } else {
                                        z10 = true;
                                    }
                                    if (str != null) {
                                        string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                        if (string2 == null) {
                                            string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                        }
                                    } else {
                                        string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                        if (string2 == null) {
                                            string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                        }
                                    }
                                    if (string2 == null) {
                                        if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                            AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                        }
                                    } else if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                        AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                    }
                                } else {
                                    if (sharedPreferences5.contains("flutter.feature_config_floating_apps_auto_expand")) {
                                        z5 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_auto_expand", false);
                                    } else if (sharedPreferences4.contains("feature_config_floating_apps_auto_expand")) {
                                        z5 = sharedPreferences4.getBoolean("feature_config_floating_apps_auto_expand", false);
                                    }
                                    if (sharedPreferences5.contains("flutter.feature_config_floating_apps_suppress_notif")) {
                                        z10 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_suppress_notif", true);
                                    } else if (sharedPreferences4.contains("feature_config_floating_apps_suppress_notif")) {
                                        z10 = sharedPreferences4.getBoolean("feature_config_floating_apps_suppress_notif", true);
                                    } else {
                                        z10 = true;
                                    }
                                    if (str != null) {
                                        string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                        if (string2 == null) {
                                            string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                        }
                                    } else {
                                        string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                        if (string2 == null) {
                                            string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                        }
                                    }
                                    if (string2 == null) {
                                        if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                            AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                        }
                                    } else if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                        AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                    }
                                }
                                break;
                            case 540106638:
                                if (!str2.equals("OPEN_WALLET")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m316u("com.google.android.apps.walletnfcrel");
                                }
                                break;
                            case 565305185:
                                if (!str2.equals("OPEN_RECENT_APPS")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m267H();
                                }
                                break;
                            case 602029253:
                                if (!str2.equals("TOGGLE_AIRPLANE_MODE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m286a0();
                                }
                                break;
                            case 616482517:
                                if (!str2.equals("OPEN_QR_SCANNER")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m318w();
                                }
                                break;
                            case 658343392:
                                if (!str2.equals("VOLUME_UP")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    Object systemService = c0112g.f328a.getSystemService("audio");
                                    AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                                    ((AudioManager) systemService).adjustStreamVolume(3, 1, 1);
                                }
                                break;
                            case 689377344:
                                if (!str2.equals("TOGGLE_LOCATION")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m297g0();
                                }
                                break;
                            case 776109644:
                                if (!str2.equals("KEEP_SCREEN_AWAKE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m314t();
                                }
                                break;
                            case 781672854:
                                if (!str2.equals("MEDIA_REWIND")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m276R(-m250I(strM2365K));
                                }
                                break;
                            case 800050478:
                                if (!str2.equals("CREATE_ALARM")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m290d();
                                }
                                break;
                            case 901442623:
                                if (!str2.equals("OPEN_MULTI_FINGER_SWIPE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager8 = AbstractC0370x1.f1845a;
                                    AbstractC0370x1.m868b(c0112g.f328a);
                                }
                                break;
                            case 909493426:
                                if (!str2.equals("TASKER_TASK")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m273O(strM2365K);
                                }
                                break;
                            case 934235881:
                                if (!str2.equals("NEXT_RECENT_APP")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m282X();
                                }
                                break;
                            case 950975958:
                                if (!str2.equals("OPEN_FLOATING_APPS")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                }
                                sharedPreferences4 = c0112g.f328a.getSharedPreferences("droidlab_prefs", 0);
                                sharedPreferences5 = c0112g.f328a.getSharedPreferences("FlutterSharedPreferences", 0);
                                if (sharedPreferences5.getBoolean("flutter.droidlab_is_premium", false)) {
                                    z8 = true;
                                } else {
                                    z8 = true;
                                }
                                if (sharedPreferences4.getBoolean("is_trial_expired", false)) {
                                    z9 = true;
                                } else {
                                    z9 = true;
                                }
                                long j11 = sharedPreferences4.getLong("trial_start_time", 0L);
                                long jCurrentTimeMillis8 = System.currentTimeMillis();
                                if (!z8) {
                                    if (sharedPreferences5.contains("flutter.feature_config_floating_apps_auto_expand")) {
                                        z5 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_auto_expand", false);
                                    } else if (sharedPreferences4.contains("feature_config_floating_apps_auto_expand")) {
                                        z5 = sharedPreferences4.getBoolean("feature_config_floating_apps_auto_expand", false);
                                    }
                                    if (sharedPreferences5.contains("flutter.feature_config_floating_apps_suppress_notif")) {
                                        z10 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_suppress_notif", true);
                                    } else if (sharedPreferences4.contains("feature_config_floating_apps_suppress_notif")) {
                                        z10 = sharedPreferences4.getBoolean("feature_config_floating_apps_suppress_notif", true);
                                    } else {
                                        z10 = true;
                                    }
                                    if (str != null) {
                                        string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                        if (string2 == null) {
                                            string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                        }
                                    } else {
                                        string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                        if (string2 == null) {
                                            string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                        }
                                    }
                                    if (string2 == null) {
                                        if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                            AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                        }
                                    } else if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                        AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                    }
                                } else {
                                    if (sharedPreferences5.contains("flutter.feature_config_floating_apps_auto_expand")) {
                                        z5 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_auto_expand", false);
                                    } else if (sharedPreferences4.contains("feature_config_floating_apps_auto_expand")) {
                                        z5 = sharedPreferences4.getBoolean("feature_config_floating_apps_auto_expand", false);
                                    }
                                    if (sharedPreferences5.contains("flutter.feature_config_floating_apps_suppress_notif")) {
                                        z10 = sharedPreferences5.getBoolean("flutter.feature_config_floating_apps_suppress_notif", true);
                                    } else if (sharedPreferences4.contains("feature_config_floating_apps_suppress_notif")) {
                                        z10 = sharedPreferences4.getBoolean("feature_config_floating_apps_suppress_notif", true);
                                    } else {
                                        z10 = true;
                                    }
                                    if (str != null) {
                                        string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                        if (string2 == null) {
                                            string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                        }
                                    } else {
                                        string2 = sharedPreferences4.getString("feature_config_floating_apps_floating_button_target", null);
                                        if (string2 == null) {
                                            string2 = sharedPreferences5.getString("flutter.feature_config_floating_apps_floating_button_target", null);
                                        }
                                    }
                                    if (string2 == null) {
                                        if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                            AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                        }
                                    } else if (!AbstractC0388i.m906E(c0112g.f328a, z5, z10)) {
                                        AbstractC0388i.m908G(c0112g.f328a, string2, z5, z10);
                                    }
                                }
                                break;
                            case 978991402:
                                if (!str2.equals("MEDIA_FORWARD")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m276R(m250I(strM2365K));
                                }
                                break;
                            case 1011192647:
                                if (!str2.equals("TOGGLE_VIBRATION")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m311q0();
                                }
                                break;
                            case 1032794997:
                                if (!str2.equals("LAUNCH_APP")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else if (strM2365K != null) {
                                    c0112g.m316u(strM2365K);
                                }
                                break;
                            case 1077240924:
                                if (!str2.equals("TOGGLE_SPLIT_SCREEN")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m309p0();
                                }
                                break;
                            case 1126473453:
                                if (!str2.equals("RECORD_VIDEO")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m271M();
                                }
                                break;
                            case 1164861628:
                                if (!str2.equals("TOGGLE_MOBILE_DATA")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m302k0();
                                }
                                break;
                            case 1270909727:
                                if (!str2.equals("CALL_CONTACT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m285a(strM2365K);
                                }
                                break;
                            case 1307302567:
                                if (!str2.equals("VOLUME_DOWN")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    Object systemService2 = c0112g.f328a.getSystemService("audio");
                                    AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
                                    ((AudioManager) systemService2).adjustStreamVolume(3, -1, 1);
                                }
                                break;
                            case 1318470916:
                                if (!str2.equals("STROBE_FLASHLIGHT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m278T();
                                }
                                break;
                            case 1334167305:
                                if (!str2.equals("OPEN_ASSISTANT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m263D();
                                }
                                break;
                            case 1368105948:
                                if (!str2.equals("CREATE_CALENDAR_EVENT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m292e();
                                }
                                break;
                            case 1494044543:
                                if (!str2.equals("TOGGLE_MEDIA_MUTE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m299i0(strM2365K);
                                }
                                break;
                            case 1537090848:
                                if (!str2.equals("TOGGLE_WIFI")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m312r0();
                                }
                                break;
                            case 1547167617:
                                if (!str2.equals("MAGNIFY")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m298h0();
                                }
                                break;
                            case 1547231058:
                                if (!str2.equals("LAUNCH_SHORTCUT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m321z(strM2365K);
                                }
                                break;
                            case 1807164558:
                                if (!str2.equals("OMNI_SEARCH")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager9 = AbstractC0196J2.f617a;
                                    context2 = c0112g.f328a;
                                    AbstractC3284h.m5898e(context2, "context");
                                    if (Settings.canDrawOverlays(context2)) {
                                        AbstractC0196J2.f623g.post(new RunnableC0185H(context2, 16));
                                    }
                                }
                                break;
                            case 1894100785:
                                if (!str2.equals("TOGGLE_OUTDOOR_MODE")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    C0109e0.f316a.m249h(c0112g.f328a);
                                }
                                break;
                            case 1917042361:
                                if (!str2.equals("TRIGGER_LIVE_TEXT")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager10 = AbstractC0363v2.f1820a;
                                    AbstractC0363v2.m857g(c0112g.f328a);
                                }
                                break;
                            case 1917104181:
                                if (!str2.equals("SHARE_LOCATION")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m274P();
                                }
                                break;
                            case 2038741987:
                                if (!str2.equals("EXPAND_NOTIFICATIONS")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    c0112g.m310q();
                                }
                                break;
                            case 2076491879:
                                if (!str2.equals("TRIGGER_OMNI_SEARCH")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager11 = AbstractC0196J2.f617a;
                                    context2 = c0112g.f328a;
                                    AbstractC3284h.m5898e(context2, "context");
                                    if (Settings.canDrawOverlays(context2)) {
                                        AbstractC0196J2.f623g.post(new RunnableC0185H(context2, 16));
                                    }
                                }
                                break;
                            case 2089250556:
                                if (!str2.equals("OPEN_FLOAT_WEB")) {
                                    Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                } else {
                                    WindowManager windowManager12 = AbstractC0262a1.f1031a;
                                    AbstractC0262a1.m622q(c0112g.f328a, strM2365K);
                                }
                                break;
                            default:
                                Toast.makeText(c0112g.f328a, "Action: " + str2 + " triggered!", 0).show();
                                break;
                        }
                        if (!wakeLock.isHeld()) {
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        Log.e("ActionExecutor", str3 + str2 + "): " + th.getMessage(), th);
                        if (!wakeLock.isHeld()) {
                            return;
                        }
                    }
                    z5 = false;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                str3 = "Fatal error during action execution (";
            }
            wakeLock.release();
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m256n(C0112g c0112g, String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return;
            }
            ConcurrentHashMap concurrentHashMap = C0115h0.f333j;
            C0115h0 c0115h0 = (C0115h0) concurrentHashMap.get("test_run");
            if (c0115h0 != null) {
                c0115h0.f342i = true;
            }
            C0115h0 c0115h1 = new C0115h0("test_run", jSONArray, c0112g.f328a, c0112g.f329b, c0112g);
            concurrentHashMap.put("test_run", c0115h1);
            c0115h1.m331c();
        } catch (Exception e2) {
            AbstractC0025a.m54p("Failed to execute routine actions: ", e2.getMessage(), "ActionExecutor", e2);
        }
    }

    /* JADX INFO: renamed from: r */
    public static boolean m258r(AccessibilityNodeInfo accessibilityNodeInfo, int i4) {
        CharSequence className;
        if (accessibilityNodeInfo.isFocused() && ((accessibilityNodeInfo.isEditable() || ((className = accessibilityNodeInfo.getClassName()) != null && AbstractC0437g.m1009h0(className, "EditText", false))) && accessibilityNodeInfo.performAction(i4))) {
            return true;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i5);
            if (child != null) {
                if (m258r(child, i4)) {
                    child.recycle();
                    return true;
                }
                child.recycle();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public static AccessibilityNodeInfo m259s(TapAccessibilityService tapAccessibilityService) {
        AccessibilityNodeInfo accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService);
        if (accessibilityNodeInfoM2366L != null) {
            AccessibilityNodeInfo accessibilityNodeInfoFindFocus = accessibilityNodeInfoM2366L.findFocus(1);
            if (accessibilityNodeInfoFindFocus != null && accessibilityNodeInfoFindFocus.isEditable()) {
                accessibilityNodeInfoM2366L.recycle();
                return accessibilityNodeInfoFindFocus;
            }
            accessibilityNodeInfoM2366L.recycle();
        }
        try {
            List<AccessibilityWindowInfo> windows = tapAccessibilityService.getWindows();
            if (windows == null) {
                return null;
            }
            Iterator<AccessibilityWindowInfo> it = windows.iterator();
            while (it.hasNext()) {
                AccessibilityNodeInfo root = it.next().getRoot();
                if (root != null) {
                    AccessibilityNodeInfo accessibilityNodeInfoFindFocus2 = root.findFocus(1);
                    if (accessibilityNodeInfoFindFocus2 != null && accessibilityNodeInfoFindFocus2.isEditable()) {
                        root.recycle();
                        return accessibilityNodeInfoFindFocus2;
                    }
                    root.recycle();
                }
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m260A() {
        Context context = TapAccessibilityService.f6868F;
        Context context2 = this.f328a;
        if (context == null) {
            context = context2;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                Intent intent = new Intent("android.intent.action.TRANSLATE");
                intent.addFlags(268435456);
                if (intent.resolveActivity(context2.getPackageManager()) != null) {
                    context.startActivity(intent);
                    return;
                }
            } catch (Exception unused) {
            }
        }
        Iterator it = AbstractC2348k.m4531m0(new String[]{"com.deepl.mobiletranslator", "com.google.android.apps.translate", "com.microsoft.translator", "com.samsung.android.app.languagepack", "com.baidu.baidutranslate", "com.youdao.dict", "com.naver.labs.papago"}).iterator();
        while (it.hasNext()) {
            Intent launchIntentForPackage = context2.getPackageManager().getLaunchIntentForPackage((String) it.next());
            if (launchIntentForPackage != null) {
                try {
                    launchIntentForPackage.addFlags(268435456);
                    context.startActivity(launchIntentForPackage);
                    return;
                } catch (Exception unused2) {
                    continue;
                }
            }
        }
        try {
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://translate.google.com"));
            intent2.addFlags(268435456);
            context.startActivity(intent2);
        } catch (Exception unused3) {
            Toast.makeText(context2, "Translator app not found", 0).show();
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m261B() {
        Context context;
        Intent launchIntentForPackage;
        Iterator it = AbstractC2350m.m4592u("com.google.android.apps.recorder", "com.sec.android.app.voicenote", "com.android.soundrecorder", "com.oneplus.soundrecorder", "com.coloros.soundrecorder", "com.vivo.soundrecorder", "com.android.bbksoundrecorder", "com.huawei.media.voicenote").iterator();
        do {
            boolean zHasNext = it.hasNext();
            context = this.f328a;
            if (!zHasNext) {
                try {
                    Intent intent = new Intent("android.provider.MediaStore.RECORD_SOUND");
                    intent.addFlags(268435456);
                    if (intent.resolveActivity(context.getPackageManager()) != null) {
                        context.startActivity(intent);
                        return;
                    } else {
                        Toast.makeText(context, "Voice recorder app not found", 0).show();
                        return;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage((String) it.next());
        } while (launchIntentForPackage == null);
        launchIntentForPackage.addFlags(268435456);
        context.startActivity(launchIntentForPackage);
    }

    /* JADX INFO: renamed from: C */
    public final void m262C() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        Context context = this.f328a;
        if (tapAccessibilityService != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                tapAccessibilityService.performGlobalAction(8);
                return;
            } else {
                Toast.makeText(context, "Screen Lock requires Android 9+", 0).show();
                return;
            }
        }
        Toast.makeText(context, "Please enable DroidLab in Accessibility Settings", 1).show();
        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: D */
    public final void m263D() {
        Context context = TapAccessibilityService.f6868F;
        Context context2 = this.f328a;
        if (context == null) {
            context = context2;
        }
        for (Intent intent : AbstractC2348k.m4531m0(new Intent[]{new Intent("android.intent.action.ASSIST"), new Intent("android.intent.action.VOICE_COMMAND")})) {
            try {
                intent.addFlags(268435456);
                if (intent.resolveActivity(context.getPackageManager()) != null) {
                    context.startActivity(intent);
                    return;
                }
                continue;
            } catch (Exception unused) {
            }
        }
        try {
            Intent launchIntentForPackage = context2.getPackageManager().getLaunchIntentForPackage("com.google.android.googlequicksearchbox");
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268435456);
                context.startActivity(launchIntentForPackage);
                return;
            }
        } catch (Exception e2) {
            Log.e("ActionExecutor", "Failed to open Google app as assistant", e2);
        }
        Toast.makeText(context, "No assistant application available", 0).show();
    }

    /* JADX INFO: renamed from: E */
    public final void m264E() {
        Iterator it = AbstractC2350m.m4592u("com.google.android.calculator", "com.sec.android.app.popupcalculator", "com.miui.calculator", "com.oneplus.calculator", "com.coloros.calculator", "com.vivo.calculator", "com.bbk.calculator", "com.vivotouch.calculator", "com.android.calculator2", "com.asus.calculator").iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Context context = this.f328a;
            if (!zHasNext) {
                Toast.makeText(context, "Calculator app not found", 0).show();
                return;
            }
            try {
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage((String) it.next());
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(268435456);
                    context.startActivity(launchIntentForPackage);
                    return;
                }
                continue;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m265F() {
        Intent launchIntentForPackage;
        Intent intent = new Intent("android.settings.DIGITAL_WELLBEING_DASHBOARD");
        Intent intent2 = new Intent("com.samsung.android.forest.intent.action.MAIN");
        Intent className = new Intent().setClassName("com.google.android.apps.wellbeing", "com.google.android.apps.wellbeing.home.TopLevelSettingsActivity");
        AbstractC3284h.m5897d(className, "setClassName(...)");
        Intent className2 = new Intent().setClassName("com.google.android.apps.wellbeing", "com.google.android.apps.wellbeing.dashboard.DashboardActivity");
        AbstractC3284h.m5897d(className2, "setClassName(...)");
        Intent className3 = new Intent().setClassName("com.samsung.android.forest", "com.samsung.android.forest.main.HomeActivity");
        AbstractC3284h.m5897d(className3, "setClassName(...)");
        Intent className4 = new Intent().setClassName("com.coloros.digitalwellbeing", "com.coloros.digitalwellbeing.home.TopLevelSettingsActivity");
        AbstractC3284h.m5897d(className4, "setClassName(...)");
        Intent className5 = new Intent().setClassName("com.oplus.screentime", "com.oplus.screentime.home.TopLevelSettingsActivity");
        AbstractC3284h.m5897d(className5, "setClassName(...)");
        Iterator it = AbstractC2348k.m4531m0(new Intent[]{intent, intent2, className, className2, className3, className4, className5, new Intent("android.settings.ACTION_SCREEN_TIME_SETTINGS")}).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Context context = this.f328a;
            if (!zHasNext) {
                try {
                    Object systemService = context.getSystemService("usagestats");
                    UsageStatsManager usageStatsManager = systemService instanceof UsageStatsManager ? (UsageStatsManager) systemService : null;
                    if (usageStatsManager != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        List<UsageStats> listQueryUsageStats = usageStatsManager.queryUsageStats(0, jCurrentTimeMillis - ((long) 86400000), jCurrentTimeMillis);
                        if (listQueryUsageStats != null && !listQueryUsageStats.isEmpty()) {
                            Iterator it2 = AbstractC2349l.m4557c0(listQueryUsageStats, new C0110f(0)).iterator();
                            while (it2.hasNext()) {
                                String packageName = ((UsageStats) it2.next()).getPackageName();
                                if (!AbstractC3284h.m5894a(packageName, context.getPackageName())) {
                                    AbstractC3284h.m5895b(packageName);
                                    if (!AbstractC0437g.m1009h0(packageName, "launcher", false) && !AbstractC0437g.m1009h0(packageName, "systemui", false) && !AbstractC0437g.m1009h0(packageName, "android", false) && (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(packageName)) != null) {
                                        launchIntentForPackage.addFlags(268435456);
                                        try {
                                            packageName = context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(packageName, 0)).toString();
                                        } catch (Exception unused) {
                                        }
                                        Toast.makeText(context, "Opening Most Used App: " + packageName, 0).show();
                                        context.startActivity(launchIntentForPackage);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                try {
                    Intent intent3 = new Intent("android.intent.action.MAIN");
                    intent3.addCategory("android.intent.category.LAUNCHER");
                    intent3.addFlags(268435456);
                    context.startActivity(intent3);
                    return;
                } catch (Exception unused2) {
                    Toast.makeText(context, "Digital Wellbeing dashboard not available on this device", 0).show();
                    return;
                }
            }
            Intent intent4 = (Intent) it.next();
            try {
                intent4.addFlags(268435456);
                if (intent4.resolveActivity(context.getPackageManager()) != null) {
                    context.startActivity(intent4);
                    return;
                }
                continue;
            } catch (Exception unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m266G() {
        Context context = this.f328a;
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null) {
            tapAccessibilityService.performGlobalAction(5);
            return;
        }
        try {
            try {
                Intent intent = new Intent("android.settings.QUICK_SETTINGS");
                intent.setFlags(268435456);
                context.startActivity(intent);
            } catch (Exception unused) {
                Class.forName("android.app.StatusBarManager").getMethod("expandSettingsPanel", null).invoke(context.getSystemService("statusbar"), null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            Toast.makeText(context, "Enable DroidLab in Accessibility Settings", 1).show();
            Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            intent2.addFlags(268435456);
            context.startActivity(intent2);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m267H() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        Context context = this.f328a;
        if (tapAccessibilityService != null) {
            if (tapAccessibilityService.performGlobalAction(3)) {
                return;
            }
            Toast.makeText(context, "Recent apps action not supported on this device", 0).show();
            return;
        }
        Toast.makeText(context, "Enable DroidLab in Accessibility Settings for Recent Apps", 1).show();
        try {
            Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x009b A[Catch: Exception -> 0x00bc, TryCatch #1 {Exception -> 0x00bc, blocks: (B:43:0x0095, B:45:0x009b, B:46:0x009f, B:48:0x00a5, B:51:0x00b2, B:53:0x00b8, B:56:0x00be), top: B:79:0x0095, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a5 A[Catch: Exception -> 0x00bc, TryCatch #1 {Exception -> 0x00bc, blocks: (B:43:0x0095, B:45:0x009b, B:46:0x009f, B:48:0x00a5, B:51:0x00b2, B:53:0x00b8, B:56:0x00be), top: B:79:0x0095, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00be A[Catch: Exception -> 0x00bc, TRY_LEAVE, TryCatch #1 {Exception -> 0x00bc, blocks: (B:43:0x0095, B:45:0x009b, B:46:0x009f, B:48:0x00a5, B:51:0x00b2, B:53:0x00b8, B:56:0x00be), top: B:79:0x0095, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5 A[EDGE_INSN: B:59:0x00c5->B:60:0x00c6 BREAK  A[LOOP:0: B:46:0x009f->B:87:0x009f]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8 A[Catch: Exception -> 0x0076, TryCatch #2 {Exception -> 0x0076, blocks: (B:30:0x0061, B:34:0x0079, B:37:0x0082, B:39:0x0088, B:41:0x008e, B:61:0x00c8, B:63:0x00ce, B:64:0x00d3, B:42:0x0092, B:58:0x00c2, B:43:0x0095, B:45:0x009b, B:46:0x009f, B:48:0x00a5, B:51:0x00b2, B:53:0x00b8, B:56:0x00be), top: B:81:0x0061, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce A[Catch: Exception -> 0x0076, TryCatch #2 {Exception -> 0x0076, blocks: (B:30:0x0061, B:34:0x0079, B:37:0x0082, B:39:0x0088, B:41:0x008e, B:61:0x00c8, B:63:0x00ce, B:64:0x00d3, B:42:0x0092, B:58:0x00c2, B:43:0x0095, B:45:0x009b, B:46:0x009f, B:48:0x00a5, B:51:0x00b2, B:53:0x00b8, B:56:0x00be), top: B:81:0x0061, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00b8 A[SYNTHETIC] */
    /* JADX INFO: renamed from: J */
    public final void m268J(boolean z4) {
        boolean zPerformAction;
        AccessibilityNodeInfo accessibilityNodeInfoFindFocus;
        List<AccessibilityWindowInfo> windows;
        Iterator<AccessibilityWindowInfo> it;
        AccessibilityNodeInfo root;
        String string;
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        Context context = this.f328a;
        if (tapAccessibilityService == null) {
            Toast.makeText(context, "Enable DroidLab in Accessibility Settings for Undo/Redo", 1).show();
            return;
        }
        C0127n0 c0127n0 = tapAccessibilityService.f6880m;
        int i4 = z4 ? android.R.id.accessibilityActionScrollLeft : android.R.id.accessibilityActionScrollUp;
        try {
            AccessibilityNodeInfo accessibilityNodeInfoM259s = m259s(tapAccessibilityService);
            if (accessibilityNodeInfoM259s != null) {
                CharSequence text = accessibilityNodeInfoM259s.getText();
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                c0127n0.f376c = true;
                C0125m0 c0125m0M364c = z4 ? c0127n0.m364c() : c0127n0.m365d(string);
                if (c0125m0M364c != null) {
                    int i5 = c0125m0M364c.f371c;
                    int i6 = c0125m0M364c.f370b;
                    Bundle bundle = new Bundle();
                    bundle.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", c0125m0M364c.f369a);
                    zPerformAction = accessibilityNodeInfoM259s.performAction(2097152, bundle);
                    if (zPerformAction && i6 >= 0 && i5 >= 0) {
                        try {
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("ACTION_ARGUMENT_SELECTION_START_INT", i6);
                            bundle2.putInt("ACTION_ARGUMENT_SELECTION_END_INT", i5);
                            accessibilityNodeInfoM259s.performAction(131072, bundle2);
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    }
                } else {
                    zPerformAction = false;
                }
                c0127n0.f376c = false;
                accessibilityNodeInfoM259s.recycle();
            } else {
                zPerformAction = false;
            }
            if (!zPerformAction) {
                AccessibilityNodeInfo accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService);
                if (accessibilityNodeInfoM2366L == null) {
                    try {
                        windows = tapAccessibilityService.getWindows();
                        if (windows == null) {
                            it = windows.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    root = it.next().getRoot();
                                    if (root != null) {
                                        accessibilityNodeInfoFindFocus = root.findFocus(1);
                                        if (accessibilityNodeInfoFindFocus != null) {
                                            root.recycle();
                                            break;
                                        }
                                        root.recycle();
                                    }
                                }
                                accessibilityNodeInfoFindFocus = null;
                                break;
                            }
                            if (accessibilityNodeInfoFindFocus != null) {
                                zPerformAction = accessibilityNodeInfoFindFocus.performAction(i4);
                                if (!zPerformAction) {
                                    zPerformAction = m258r(accessibilityNodeInfoFindFocus, i4);
                                }
                                accessibilityNodeInfoFindFocus.recycle();
                            }
                        } else {
                            accessibilityNodeInfoFindFocus = null;
                            if (accessibilityNodeInfoFindFocus != null) {
                                zPerformAction = accessibilityNodeInfoFindFocus.performAction(i4);
                                if (!zPerformAction) {
                                    zPerformAction = m258r(accessibilityNodeInfoFindFocus, i4);
                                }
                                accessibilityNodeInfoFindFocus.recycle();
                            }
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                } else {
                    accessibilityNodeInfoFindFocus = accessibilityNodeInfoM2366L.findFocus(1);
                    if (accessibilityNodeInfoFindFocus == null) {
                        accessibilityNodeInfoM2366L.recycle();
                        windows = tapAccessibilityService.getWindows();
                        if (windows == null) {
                            accessibilityNodeInfoFindFocus = null;
                            break;
                        }
                        it = windows.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                root = it.next().getRoot();
                                if (root != null) {
                                    accessibilityNodeInfoFindFocus = root.findFocus(1);
                                    if (accessibilityNodeInfoFindFocus != null) {
                                        root.recycle();
                                        break;
                                    }
                                    root.recycle();
                                }
                            }
                            accessibilityNodeInfoFindFocus = null;
                            break;
                        }
                    }
                    accessibilityNodeInfoM2366L.recycle();
                    if (accessibilityNodeInfoFindFocus != null) {
                        zPerformAction = accessibilityNodeInfoFindFocus.performAction(i4);
                        if (!zPerformAction) {
                            zPerformAction = m258r(accessibilityNodeInfoFindFocus, i4);
                        }
                        accessibilityNodeInfoFindFocus.recycle();
                    }
                }
            }
        } catch (Exception e5) {
            e = e5;
            zPerformAction = false;
        }
        if (zPerformAction) {
            Toast.makeText(context, z4 ? "Redo" : "Undo", 0).show();
        } else {
            Toast.makeText(context, z4 ? "Redo not available" : "Undo not available", 0).show();
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m269K() {
        Context context = this.f328a;
        try {
            Object systemService = context.getSystemService("clipboard");
            ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
            ClipData primaryClip = clipboardManager != null ? clipboardManager.getPrimaryClip() : null;
            if (primaryClip == null || primaryClip.getItemCount() <= 0) {
                Toast.makeText(context, "Clipboard is empty", 0).show();
                return;
            }
            String string = primaryClip.getItemAt(0).coerceToText(context).toString();
            if (AbstractC0437g.m1019r0(string)) {
                Toast.makeText(context, "Clipboard is empty", 0).show();
                return;
            }
            Toast.makeText(context, "Clipboard: ".concat(string), 0).show();
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            if (tapAccessibilityService != null) {
                tapAccessibilityService.m4158I("Clipboard content: ".concat(string));
            } else {
                Toast.makeText(context, "Enable DroidLab in Accessibility to read aloud", 0).show();
            }
        } catch (Exception unused) {
            Toast.makeText(context, "Could not access clipboard", 0).show();
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m270L() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService == null) {
            Context context = this.f328a;
            Toast.makeText(context, "Please enable DroidLab in Accessibility Settings", 1).show();
            Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
            return;
        }
        try {
            TextToSpeech textToSpeech = tapAccessibilityService.f6876i;
            if (textToSpeech != null && textToSpeech.isSpeaking()) {
                TextToSpeech textToSpeech2 = tapAccessibilityService.f6876i;
                if (textToSpeech2 != null) {
                    textToSpeech2.stop();
                    return;
                }
                return;
            }
        } catch (Throwable unused) {
        }
        StringBuilder sb = new StringBuilder();
        AccessibilityNodeInfo accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService);
        if (accessibilityNodeInfoM2366L != null) {
            TapAccessibilityService.m4142n(accessibilityNodeInfoM2366L, sb);
            try {
                accessibilityNodeInfoM2366L.recycle();
            } catch (Throwable unused2) {
            }
        }
        String string = sb.toString();
        AbstractC3284h.m5897d(string, "toString(...)");
        if (AbstractC0437g.m1008E0(string).toString().length() == 0) {
            try {
                List<AccessibilityWindowInfo> windows = tapAccessibilityService.getWindows();
                if (windows != null) {
                    Iterator<AccessibilityWindowInfo> it = windows.iterator();
                    while (it.hasNext()) {
                        AccessibilityNodeInfo root = it.next().getRoot();
                        if (root != null) {
                            TapAccessibilityService.m4142n(root, sb);
                            root.recycle();
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        String string2 = sb.toString();
        AbstractC3284h.m5897d(string2, "toString(...)");
        String string3 = AbstractC0437g.m1008E0(string2).toString();
        if (string3.length() > 0) {
            tapAccessibilityService.m4158I(string3);
        } else {
            tapAccessibilityService.m4158I("No readable text found on screen");
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m271M() {
        Context context = this.f328a;
        try {
            Intent intent = new Intent("android.media.action.VIDEO_CAMERA");
            intent.addFlags(268435456);
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
                return;
            }
        } catch (Exception unused) {
        }
        try {
            Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
            intent2.addFlags(268435456);
            if (intent2.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent2);
                return;
            }
        } catch (Exception unused2) {
        }
        Iterator it = AbstractC2350m.m4592u("com.google.android.GoogleCamera", "com.sec.android.app.camera", "com.miui.camera", "com.oneplus.camera", "com.oppo.camera", "com.coloros.camera", "com.vivo.camera", "com.huawei.camera").iterator();
        while (it.hasNext()) {
            try {
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage((String) it.next());
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(268435456);
                    context.startActivity(launchIntentForPackage);
                    return;
                }
                continue;
            } catch (Exception unused3) {
            }
        }
        m317v();
    }

    /* JADX INFO: renamed from: N */
    public final void m272N(int i4) {
        Object systemService = this.f328a.getSystemService("audio");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        audioManager.dispatchMediaKeyEvent(new KeyEvent(0, i4));
        audioManager.dispatchMediaKeyEvent(new KeyEvent(1, i4));
    }

    /* JADX INFO: renamed from: O */
    public final void m273O(String str) {
        Context context = this.f328a;
        try {
            Intent intent = new Intent("net.dinglisch.android.taskerm.ACTION_TASK");
            intent.setPackage("net.dinglisch.android.taskerm");
            intent.putExtra("task_name", str == null ? "Default" : str);
            intent.addFlags(268435456);
            context.sendBroadcast(intent);
            if (str == null) {
                str = "Default";
            }
            Toast.makeText(context, "Triggered Tasker Task: ".concat(str), 0).show();
        } catch (Exception e2) {
            AbstractC0025a.m54p("Failed to send Tasker broadcast: ", e2.getMessage(), "ActionExecutor", e2);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m274P() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", "Here is my location: https://maps.google.com/?q=my+location");
        intent.addFlags(268435456);
        Intent intentCreateChooser = Intent.createChooser(intent, "Share Location");
        intentCreateChooser.addFlags(268435456);
        this.f328a.startActivity(intentCreateChooser);
    }

    /* JADX INFO: renamed from: Q */
    public final void m275Q() {
        Context context = this.f328a;
        Toast.makeText(context, "Please enable DroidLab in Accessibility Settings", 1).show();
        try {
            Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m276R(int i4) {
        String string;
        Object next;
        SidetapNotificationListener sidetapNotificationListener = SidetapNotificationListener.f6865k;
        Context context = this.f328a;
        MediaController mediaController = null;
        if (sidetapNotificationListener != null) {
            Object systemService = context.getSystemService("media_session");
            MediaSessionManager mediaSessionManager = systemService instanceof MediaSessionManager ? (MediaSessionManager) systemService : null;
            if (mediaSessionManager != null) {
                try {
                    List<MediaController> activeSessions = mediaSessionManager.getActiveSessions(new ComponentName(context, (Class<?>) SidetapNotificationListener.class));
                    AbstractC3284h.m5897d(activeSessions, "getActiveSessions(...)");
                    if (!activeSessions.isEmpty()) {
                        Iterator<T> it = activeSessions.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            PlaybackState playbackState = ((MediaController) next).getPlaybackState();
                            if (playbackState != null && playbackState.getState() == 3) {
                                break;
                            }
                        }
                        MediaController mediaController2 = (MediaController) next;
                        mediaController = mediaController2 == null ? activeSessions.get(0) : mediaController2;
                    }
                } catch (SecurityException unused) {
                }
            }
        }
        if (mediaController == null) {
            Toast.makeText(context, "No active media playing", 0).show();
            return;
        }
        PlaybackState playbackState2 = mediaController.getPlaybackState();
        if (playbackState2 != null) {
            long position = playbackState2.getPosition();
            MediaMetadata metadata = mediaController.getMetadata();
            long j4 = metadata != null ? metadata.getLong("android.media.metadata.DURATION") : -1L;
            long j5 = (((long) i4) * 1000) + position;
            if (j5 < 0) {
                j5 = 0;
            }
            if (j4 > 0 && j5 > j4) {
                j5 = j4;
            }
            mediaController.getTransportControls().seekTo(j5);
            MediaMetadata metadata2 = mediaController.getMetadata();
            if (metadata2 == null || (string = metadata2.getString("android.media.metadata.TITLE")) == null) {
                string = "Media";
            }
            long j6 = 1000;
            long j7 = j5 / j6;
            long j8 = 60;
            String strM59u = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j7 / j8), Long.valueOf(j7 % j8)}, 2));
            if (j4 > 0) {
                long j9 = j4 / j6;
                strM59u = AbstractC0025a.m59u(strM59u, " / ", String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j9 / j8), Long.valueOf(j9 % j8)}, 2)));
            }
            this.f329b.post(new RunnableC0108e(this, string, strM59u, 0));
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m277S(String str) {
        int iIntValue;
        Integer numM1038f0;
        Context context = this.f328a;
        try {
            String string = context.getSharedPreferences("droidlab_prefs", 0).getString("feature_config_timer_duration_minutes", null);
            if (str == null || (numM1038f0 = AbstractC0444n.m1038f0(str)) == null) {
                Integer numM1038f1 = string != null ? AbstractC0444n.m1038f0(string) : null;
                iIntValue = numM1038f1 != null ? numM1038f1.intValue() : 5;
            } else {
                iIntValue = numM1038f0.intValue();
            }
            int i4 = iIntValue * 60;
            Intent intent = new Intent("android.intent.action.SET_TIMER");
            intent.putExtra("android.intent.extra.alarm.LENGTH", i4);
            intent.putExtra("android.intent.extra.alarm.MESSAGE", "DroidLab Gesture Timer");
            intent.putExtra("android.intent.extra.alarm.SKIP_UI", true);
            intent.addFlags(268435456);
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
                Toast.makeText(context, iIntValue + "-Minute Timer Started", 0).show();
                return;
            }
            List<String> listM4592u = AbstractC2350m.m4592u("com.google.android.deskclock", "com.sec.android.app.clockpackage", "com.miui.deskclock", "com.android.deskclock", "com.oneplus.deskclock", "com.coloros.alarmclock", "com.vivo.daemon.deskclock", "com.vivotouch.deskclock", "com.bbk.deskclock", "com.htc.android.worldclock");
            for (String str2 : listM4592u) {
                try {
                    Intent intent2 = new Intent("android.intent.action.SET_TIMER");
                    intent2.setPackage(str2);
                    intent2.putExtra("android.intent.extra.alarm.LENGTH", i4);
                    intent2.putExtra("android.intent.extra.alarm.MESSAGE", "DroidLab Gesture Timer");
                    intent2.putExtra("android.intent.extra.alarm.SKIP_UI", true);
                    intent2.addFlags(268435456);
                    if (intent2.resolveActivity(context.getPackageManager()) != null) {
                        context.startActivity(intent2);
                        Toast.makeText(context, iIntValue + "-Minute Timer Started", 0).show();
                        return;
                    }
                    continue;
                } catch (Exception unused) {
                }
            }
            Iterator it = listM4592u.iterator();
            while (it.hasNext()) {
                try {
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage((String) it.next());
                    if (launchIntentForPackage != null) {
                        launchIntentForPackage.addFlags(268435456);
                        context.startActivity(launchIntentForPackage);
                        Toast.makeText(context, "Opening Clock (Set " + iIntValue + "-min timer)", 0).show();
                        return;
                    }
                    continue;
                } catch (Exception unused2) {
                }
            }
            Toast.makeText(context, "Timer app not found", 0).show();
        } catch (Exception unused3) {
            Toast.makeText(context, "Timer could not be started", 0).show();
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m278T() {
        Context context = this.f328a;
        Object systemService = context.getSystemService("camera");
        CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
        if (cameraManager == null) {
            return;
        }
        new Thread(new RunnableC0104c(1, cameraManager)).start();
        Toast.makeText(context, "SOS Strobe Signal Flashed", 0).show();
    }

    /* JADX INFO: renamed from: U */
    public final void m279U() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService == null) {
            m275Q();
            return;
        }
        DisplayMetrics displayMetrics = tapAccessibilityService.getResources().getDisplayMetrics();
        float f = displayMetrics.widthPixels;
        float f4 = displayMetrics.heightPixels;
        float f5 = f / 2.0f;
        tapAccessibilityService.m4156G(f5, 0.75f * f4, f5, 0.25f * f4, 250L);
    }

    /* JADX INFO: renamed from: V */
    public final void m280V() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService == null) {
            m275Q();
            return;
        }
        DisplayMetrics displayMetrics = tapAccessibilityService.getResources().getDisplayMetrics();
        float f = displayMetrics.widthPixels;
        float f4 = displayMetrics.heightPixels;
        float f5 = f / 2.0f;
        tapAccessibilityService.m4156G(f5, 0.25f * f4, f5, 0.75f * f4, 250L);
    }

    /* JADX INFO: renamed from: W */
    public final void m281W() {
        Context context = this.f328a;
        try {
            Object systemService = context.getSystemService("audio");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            Object obj = null;
            if (f323c) {
                try {
                    AudioTrack audioTrack = f324d;
                    if (audioTrack != null) {
                        if (audioTrack.getPlayState() == 3) {
                            audioTrack.stop();
                        }
                        audioTrack.release();
                    }
                    f324d = null;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    audioManager.clearCommunicationDevice();
                }
                audioManager.setSpeakerphoneOn(false);
                audioManager.setMode(0);
                f323c = false;
            } else {
                try {
                    if (f324d == null) {
                        AudioTrack audioTrack2 = new AudioTrack(0, 8000, 4, 2, 16000, 0);
                        audioTrack2.write(new short[8000], 0, 8000);
                        audioTrack2.setLoopPoints(0, 8000, -1);
                        audioTrack2.play();
                        f324d = audioTrack2;
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                audioManager.setMode(3);
                if (Build.VERSION.SDK_INT >= 31) {
                    List availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
                    AbstractC3284h.m5897d(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
                    for (Object obj2 : availableCommunicationDevices) {
                        if (((AudioDeviceInfo) obj2).getType() == 2) {
                            obj = obj2;
                            break;
                        }
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    if (audioDeviceInfo != null) {
                        audioManager.setCommunicationDevice(audioDeviceInfo);
                    }
                }
                audioManager.setSpeakerphoneOn(true);
                f323c = true;
            }
            Toast.makeText(context, f323c ? "Speaker ON" : "Speaker OFF (Bluetooth/Earpiece)", 0).show();
        } catch (Exception e5) {
            Toast.makeText(context, "Failed to switch audio output", 0).show();
            e5.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m282X() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService == null) {
            m275Q();
            return;
        }
        DisplayMetrics displayMetrics = tapAccessibilityService.getResources().getDisplayMetrics();
        float f = displayMetrics.widthPixels;
        float f4 = displayMetrics.heightPixels - 15.0f;
        if (tapAccessibilityService.m4156G(0.85f * f, f4, f * 0.15f, f4, 100L)) {
            return;
        }
        tapAccessibilityService.performGlobalAction(3);
    }

    /* JADX INFO: renamed from: Y */
    public final void m283Y() {
        Intent launchIntentForPackage;
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService == null) {
            m275Q();
            return;
        }
        String str = tapAccessibilityService.f6882o;
        if (str != null && (launchIntentForPackage = tapAccessibilityService.getPackageManager().getLaunchIntentForPackage(str)) != null) {
            launchIntentForPackage.addFlags(268435456);
            tapAccessibilityService.startActivity(launchIntentForPackage);
            return;
        }
        DisplayMetrics displayMetrics = tapAccessibilityService.getResources().getDisplayMetrics();
        float f = displayMetrics.widthPixels;
        float f4 = displayMetrics.heightPixels - 15.0f;
        if (tapAccessibilityService.m4156G(0.15f * f, f4, f * 0.85f, f4, 100L)) {
            return;
        }
        tapAccessibilityService.performGlobalAction(3);
    }

    /* JADX INFO: renamed from: Z */
    public final void m284Z() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        Context context = this.f328a;
        if (tapAccessibilityService != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                tapAccessibilityService.performGlobalAction(9);
                return;
            } else {
                Toast.makeText(context, "Screenshot requires Android 9+", 0).show();
                return;
            }
        }
        Toast.makeText(context, "Please enable DroidLab in Accessibility Settings", 1).show();
        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: a */
    public final void m285a(String str) {
        Context context = this.f328a;
        if (str != null) {
            try {
                try {
                    if (!AbstractC0437g.m1019r0(str) && AbstractC0437g.m1009h0(str, "|", false)) {
                        str = (String) AbstractC2349l.m4552X(AbstractC0437g.m1026y0(str, new String[]{"|"}, 6));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            } catch (Exception unused) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("content://contacts/people"));
                intent.addFlags(268435456);
                context.startActivity(intent);
                return;
            }
        }
        String string = str != null ? AbstractC0437g.m1008E0(str).toString() : null;
        if (string != null && !AbstractC0437g.m1019r0(string)) {
            Intent intent2 = new Intent(AbstractC2686a.m5197l(context, "android.permission.CALL_PHONE") == 0 ? "android.intent.action.CALL" : "android.intent.action.DIAL", Uri.parse("tel:".concat(string)));
            intent2.addFlags(268435456);
            context.startActivity(intent2);
            return;
        }
        Intent intent3 = new Intent("android.intent.action.DIAL");
        intent3.addFlags(268435456);
        context.startActivity(intent3);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m286a0() {
        Context context = this.f328a;
        try {
            try {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                intent.addFlags(268435456);
                context.startActivity(intent);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (Exception unused) {
            Intent intent2 = new Intent("android.settings.WIRELESS_SETTINGS");
            intent2.addFlags(268435456);
            context.startActivity(intent2);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m287b0() {
        Context context = this.f328a;
        if (Settings.System.canWrite(context)) {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                int i4 = Settings.System.getInt(contentResolver, "screen_brightness_mode", 0) == 1 ? 0 : 1;
                Settings.System.putInt(contentResolver, "screen_brightness_mode", i4);
                Toast.makeText(context, i4 == 1 ? "Auto-Brightness ON" : "Auto-Brightness OFF", 0).show();
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        Toast.makeText(context, "Grant Write Settings permission to toggle auto-brightness", 1).show();
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS", Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: c */
    public final void m288c() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        Context context = this.f328a;
        if (tapAccessibilityService == null) {
            Toast.makeText(context, "Enable DroidLab in Accessibility Settings to copy screen text", 1).show();
            try {
                Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                intent.addFlags(268435456);
                context.startActivity(intent);
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        AccessibilityNodeInfo accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService);
        if (accessibilityNodeInfoM2366L != null) {
            TapAccessibilityService.m4142n(accessibilityNodeInfoM2366L, sb);
            try {
                accessibilityNodeInfoM2366L.recycle();
            } catch (Throwable unused) {
            }
        }
        String string = sb.toString();
        AbstractC3284h.m5897d(string, "toString(...)");
        if (AbstractC0437g.m1008E0(string).toString().length() == 0) {
            try {
                List<AccessibilityWindowInfo> windows = tapAccessibilityService.getWindows();
                if (windows != null) {
                    Iterator<AccessibilityWindowInfo> it = windows.iterator();
                    while (it.hasNext()) {
                        AccessibilityNodeInfo root = it.next().getRoot();
                        if (root != null) {
                            TapAccessibilityService.m4142n(root, sb);
                            root.recycle();
                        }
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        String string2 = sb.toString();
        AbstractC3284h.m5897d(string2, "toString(...)");
        String string3 = AbstractC0437g.m1008E0(string2).toString();
        if (string3.length() > 0) {
            try {
                Object systemService = tapAccessibilityService.getSystemService("clipboard");
                ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                ClipData clipDataNewPlainText = ClipData.newPlainText("Screen Text", string3);
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(clipDataNewPlainText);
                }
                Toast.makeText(context, "Screen text copied to clipboard!", 0).show();
                return;
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
        Toast.makeText(context, "No text found on screen to copy", 0).show();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m289c0() {
        Context context = this.f328a;
        Object systemService = context.getSystemService("bluetooth");
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        if (adapter == null) {
            Toast.makeText(context, "Bluetooth not supported", 0).show();
            return;
        }
        if (Build.VERSION.SDK_INT < 33) {
            try {
                if (adapter.isEnabled()) {
                    adapter.disable();
                    Toast.makeText(context, "Bluetooth Disabled", 0).show();
                    return;
                } else {
                    adapter.enable();
                    Toast.makeText(context, "Bluetooth Enabled", 0).show();
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (TapAccessibilityService.f6868F != null) {
            AbstractC3457a.m6017L(EnumC0121k0.f355k);
        }
        try {
            try {
                Intent intent = new Intent("android.settings.panel.action.BLUETOOTH");
                intent.addFlags(268435456);
                context.startActivity(intent);
            } catch (Exception unused) {
                Intent intent2 = new Intent("android.settings.BLUETOOTH_SETTINGS");
                intent2.addFlags(268435456);
                context.startActivity(intent2);
            }
        } catch (Exception e4) {
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            AbstractC3457a.m6017L(EnumC0121k0.f353i);
            e4.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m290d() {
        Context context = TapAccessibilityService.f6868F;
        if (context == null) {
            context = this.f328a;
        }
        Intent intent = new Intent("android.intent.action.SET_ALARM");
        intent.addFlags(268435456);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            try {
                context.startActivity(intent);
                return;
            } catch (Exception unused) {
            }
        }
        List<String> listM4531m0 = AbstractC2348k.m4531m0(new String[]{"com.google.android.deskclock", "com.sec.android.app.clockpackage", "com.miui.deskclock", "com.android.deskclock", "com.oneplus.deskclock", "com.coloros.alarmclock", "com.vivo.daemon.deskclock", "com.vivotouch.deskclock", "com.bbk.deskclock", "com.htc.android.worldclock"});
        for (String str : listM4531m0) {
            try {
                Intent intent2 = new Intent("android.intent.action.SET_ALARM");
                intent2.setPackage(str);
                intent2.addFlags(268435456);
                if (intent2.resolveActivity(context.getPackageManager()) != null) {
                    context.startActivity(intent2);
                    return;
                }
                continue;
            } catch (Exception unused2) {
            }
        }
        Iterator it = listM4531m0.iterator();
        while (it.hasNext()) {
            try {
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage((String) it.next());
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(268435456);
                    context.startActivity(launchIntentForPackage);
                    return;
                }
                continue;
            } catch (Exception unused3) {
            }
        }
        Toast.makeText(context, "Clock/Alarm app not found", 0).show();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m291d0() {
        Context context = this.f328a;
        Object systemService = context.getSystemService("notification");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (!notificationManager.isNotificationPolicyAccessGranted()) {
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            if (tapAccessibilityService != null) {
                context = tapAccessibilityService;
            }
            Toast.makeText(context, "Please grant Do Not Disturb Access", 1).show();
            Intent intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
            return;
        }
        try {
            int currentInterruptionFilter = notificationManager.getCurrentInterruptionFilter();
            if (currentInterruptionFilter == 3 || currentInterruptionFilter == 4) {
                notificationManager.setInterruptionFilter(1);
                Toast.makeText(context, "Do Not Disturb OFF", 0).show();
            } else {
                notificationManager.setInterruptionFilter(3);
                Toast.makeText(context, "Do Not Disturb ON", 0).show();
            }
        } catch (SecurityException e2) {
            AbstractC0025a.m60v("SecurityException toggling DND: ", e2.getMessage(), "ActionExecutor");
            TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
            if (tapAccessibilityService2 != null) {
                context = tapAccessibilityService2;
            }
            Toast.makeText(context, "Not allowed to change Do Not Disturb state", 1).show();
        } catch (Exception e4) {
            AbstractC0025a.m60v("Error toggling DND: ", e4.getMessage(), "ActionExecutor");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m292e() {
        Context context = TapAccessibilityService.f6868F;
        if (context == null) {
            context = this.f328a;
        }
        try {
            Intent intent = new Intent("android.intent.action.INSERT");
            intent.setData(CalendarContract.Events.CONTENT_URI);
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e2) {
            Toast.makeText(context, "Calendar app not found", 0).show();
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m293e0() {
        Object systemService = this.f328a.getSystemService("camera");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraManager cameraManager = (CameraManager) systemService;
        try {
            String str = cameraManager.getCameraIdList()[0];
            boolean z4 = !GestureDetectionService.f6735O0;
            cameraManager.setTorchMode(str, z4);
            GestureDetectionService.f6735O0 = z4;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m294f(String str, String str2) {
        int i4;
        String strOptString;
        Context context = this.f328a;
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
            String string = sharedPreferences.getString("flutter.droidlab_studio_routines", null);
            if (string == null || string.length() == 0) {
                string = sharedPreferences2.getString("droidlab_studio_routines", null);
            }
            if (string != null && string.length() != 0) {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i5 = 0; i5 < length; i5++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i5);
                    if (jSONObject.optBoolean("isEnabled", true)) {
                        String strOptString2 = jSONObject.optString("id");
                        AbstractC3284h.m5895b(strOptString2);
                        if (strOptString2.length() != 0) {
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("triggers");
                            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                                if (AbstractC3284h.m5894a(jSONObject.optString("triggerKey"), str)) {
                                    Log.d("ActionExecutor", "Dispatching studio event '" + str + "' to routine " + strOptString2);
                                    m307o(strOptString2, false);
                                    break;
                                }
                            } else {
                                int length2 = jSONArrayOptJSONArray.length();
                                for (0; i4 < length2; i4 + 1) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
                                    i4 = (AbstractC3284h.m5894a(jSONObject2.optString("key"), str) && ((strOptString = jSONObject2.optString("extraData")) == null || strOptString.length() == 0 || str2 == null || AbstractC0437g.m1009h0(str2, strOptString, true))) ? 0 : i4 + 1;
                                    Log.d("ActionExecutor", "Dispatching studio event '" + str + "' to routine " + strOptString2);
                                    m307o(strOptString2, false);
                                    break;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            Log.e("ActionExecutor", "dispatchStudioEvent failed for " + str + ": " + e2.getMessage(), e2);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m295f0() {
        for (Intent intent : AbstractC2350m.m4592u(new Intent("android.settings.TETHER_SETTINGS"), new Intent("android.settings.WIFI_AP_SETTINGS"), new Intent("android.settings.WIRELESS_SETTINGS"), new Intent("android.settings.SETTINGS"))) {
            try {
                intent.addFlags(268435456);
                this.f328a.startActivity(intent);
                return;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m296g() {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:911"));
        intent.addFlags(268435456);
        this.f328a.startActivity(intent);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m297g0() {
        Context context = this.f328a;
        if (TapAccessibilityService.f6868F != null) {
            AbstractC3457a.m6017L(EnumC0121k0.f357m);
        }
        try {
            try {
                Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                intent.addFlags(268435456);
                context.startActivity(intent);
            } catch (Exception unused) {
                Intent intent2 = new Intent("android.settings.SETTINGS");
                intent2.addFlags(268435456);
                context.startActivity(intent2);
            }
        } catch (Exception e2) {
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            AbstractC3457a.m6017L(EnumC0121k0.f353i);
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m298h0() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService == null) {
            Context context = this.f328a;
            Toast.makeText(context, "Please enable DroidLab in Accessibility Settings", 1).show();
            Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
            return;
        }
        try {
            AccessibilityService.MagnificationController magnificationController = tapAccessibilityService.getMagnificationController();
            AbstractC3284h.m5897d(magnificationController, "getMagnificationController(...)");
            if (magnificationController.getScale() > 1.0f) {
                magnificationController.reset(true);
            } else {
                magnificationController.setScale(2.5f, true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            intent2.addFlags(268435456);
            tapAccessibilityService.startActivity(intent2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0099  */
    /* JADX INFO: renamed from: i0 */
    public final void m299i0(String str) {
        int iRound;
        Float fM1030X;
        Context context = this.f328a;
        try {
            Object systemService = context.getSystemService("audio");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            int streamVolume = audioManager.getStreamVolume(3);
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("FlutterSharedPreferences", 0);
            if (streamVolume > 0) {
                sharedPreferences.edit().putInt("mute_media_saved_volume", streamVolume).apply();
                audioManager.setStreamVolume(3, 0, 1);
                Toast.makeText(context, "Media Muted", 0).show();
                return;
            }
            if (str == null && (str = sharedPreferences.getString("feature_config_mute_media_unmute_percent", null)) == null) {
                str = sharedPreferences2.getString("flutter.feature_config_mute_media_unmute_percent", null);
            }
            if (str != null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                if (lowerCase.equals("restore") || str.length() <= 0 || (fM1030X = AbstractC0443m.m1030X(str)) == null || fM1030X.floatValue() < 0.0f || fM1030X.floatValue() > 100.0f) {
                    iRound = -1;
                } else {
                    iRound = Math.round((fM1030X.floatValue() / 100.0f) * streamMaxVolume);
                }
            } else {
                iRound = -1;
            }
            if (iRound < 0 && (iRound = sharedPreferences.getInt("mute_media_saved_volume", -1)) <= 0) {
                iRound = streamMaxVolume;
            }
            audioManager.setStreamVolume(3, iRound, 1);
            Toast.makeText(context, "Media Unmuted (" + Math.round((iRound / streamMaxVolume) * 100.0f) + "%)", 0).show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m300j(final String str, final String str2, final boolean z4) {
        AbstractC3284h.m5898e(str, "actionId");
        Context context = this.f328a;
        if (!z4 && !context.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
            AbstractC0025a.m55q("Suppressed action ", str, " because master engine is inactive", "ActionExecutor");
            return;
        }
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService != null && gestureDetectionService.m4105l(null)) {
            AbstractC0025a.m55q("Suppressed action ", str, " because current app is blacklisted", "ActionExecutor");
            return;
        }
        if (str.equals("STUDIO_ROUTINE")) {
            if (!AbstractC1312d.m2393z(context)) {
                Log.d("ActionExecutor", "Studio trial expired. Blocking routine trigger.");
                AbstractC1312d.m2356B(context, "studio", "STUDIO_ROUTINE");
                return;
            } else if (str2 != null && str2.length() != 0 && !m251b(context, str2)) {
                AbstractC0025a.m55q("Studio routine ", str2, " blocked by constraints: suppressing execution and Action Glow", "ActionExecutor");
                return;
            }
        }
        Object systemService = context.getSystemService("power");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        final PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, "DroidLab::ActionExecutionWakeLock");
        try {
            wakeLockNewWakeLock.acquire(5000L);
        } catch (Exception e2) {
            AbstractC0025a.m60v("Failed to acquire action execution wake lock: ", e2.getMessage(), "ActionExecutor");
        }
        Runnable runnable = new Runnable() { // from class: C2.d
            @Override // java.lang.Runnable
            public final void run() {
                C0112g.m255l(str2, this, str, z4, wakeLockNewWakeLock);
            }
        };
        if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
            runnable.run();
        } else {
            this.f329b.post(runnable);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m301j0() {
        Context context = this.f328a;
        try {
            Object systemService = context.getSystemService("audio");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            boolean zIsMicrophoneMute = audioManager.isMicrophoneMute();
            audioManager.setMicrophoneMute(!zIsMicrophoneMute);
            Toast.makeText(context, !zIsMicrophoneMute ? "Microphone Muted" : "Microphone Unmuted", 0).show();
        } catch (Exception e2) {
            Toast.makeText(context, "Failed to toggle microphone mute", 0).show();
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m302k0() {
        if (TapAccessibilityService.f6868F != null) {
            AbstractC3457a.m6017L(EnumC0121k0.f356l);
        }
        for (Intent intent : AbstractC2348k.m4531m0(new Intent[]{new Intent("android.settings.DATA_ROAMING_SETTINGS"), new Intent("android.settings.DATA_USAGE_SETTINGS"), new Intent("android.settings.NETWORK_OPERATOR_SETTINGS"), new Intent("android.settings.WIRELESS_SETTINGS")})) {
            try {
                intent.addFlags(268435456);
                this.f328a.startActivity(intent);
                return;
            } catch (Exception unused) {
            }
        }
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        AbstractC3457a.m6017L(EnumC0121k0.f353i);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m303l0() {
        Context context = this.f328a;
        Object systemService = context.getSystemService("nfc");
        NfcManager nfcManager = systemService instanceof NfcManager ? (NfcManager) systemService : null;
        if ((nfcManager != null ? nfcManager.getDefaultAdapter() : null) == null) {
            Toast.makeText(context, "NFC is not supported on this device", 0).show();
            return;
        }
        try {
            Intent intent = new Intent("android.settings.NFC_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
            Toast.makeText(context, "Opening NFC settings", 0).show();
        } catch (Exception unused) {
            Toast.makeText(context, "Could not open NFC settings", 0).show();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX INFO: renamed from: m */
    public final void m304m(String str) {
        boolean z4;
        String str2;
        Context context = this.f328a;
        String str3 = "com.lightsourcelabs.calmscreen.debug";
        if (str == null || str.length() == 0) {
            str = "toggle";
        }
        boolean z5 = false;
        try {
            context.getPackageManager().getPackageInfo("com.lightsourcelabs.calmscreen", 0);
            z4 = true;
        } catch (Exception unused) {
            z4 = false;
        }
        try {
            context.getPackageManager().getPackageInfo("com.lightsourcelabs.calmscreen.debug", 0);
            z5 = true;
        } catch (Exception unused2) {
        }
        if (!z4 && !z5) {
            this.f329b.post(new RunnableC0104c(0, this));
            return;
        }
        if (!z5) {
            if (!z4) {
                return;
            } else {
                str3 = "com.lightsourcelabs.calmscreen";
            }
        }
        Context applicationContext = TapAccessibilityService.f6868F;
        if (applicationContext != null || (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        switch (str) {
            case "toggle":
                str2 = "com.calmscreen.ACTION_TOGGLE";
                break;
            case "off":
            case "stop":
                str2 = "com.calmscreen.ACTION_STOP";
                break;
            case "cycle":
                str2 = "com.calmscreen.ACTION_CYCLE_MODE";
                break;
            default:
                str2 = "com.calmscreen.ACTION_SET_MODE";
                break;
        }
        try {
            Intent intent = new Intent(str2);
            intent.setPackage(str3);
            if (str2.equals("com.calmscreen.ACTION_SET_MODE")) {
                intent.putExtra("mode", str);
                intent.putExtra("instant", true);
            }
            context.sendBroadcast(intent);
            Log.d("ActionExecutor", "Dispatched CalmScreen broadcast to " + str3 + " with mode: " + str);
        } catch (Exception e2) {
            AbstractC0025a.m54p("Failed to send CalmScreen broadcast: ", e2.getMessage(), "ActionExecutor", e2);
        }
        try {
            Intent intent2 = new Intent(str2);
            intent2.setPackage(str3);
            intent2.setComponent(new ComponentName(str3, "com.lightsourcelabs.calmscreen.IntegrationTrampolineActivity"));
            if (str2.equals("com.calmscreen.ACTION_SET_MODE")) {
                intent2.putExtra("mode", str);
                intent2.putExtra("instant", true);
            }
            intent2.addFlags(268500992);
            context.startActivity(intent2);
            Log.d("ActionExecutor", "Dispatched CalmScreen trampoline activity to " + str3 + " with mode: " + str);
        } catch (Exception e4) {
            AbstractC0025a.m54p("Failed to launch CalmScreen trampoline: ", e4.getMessage(), "ActionExecutor", e4);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m305m0() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        Context context = this.f328a;
        if (tapAccessibilityService != null) {
            if (tapAccessibilityService.performGlobalAction(6)) {
                return;
            }
            Toast.makeText(context, "Power menu not supported on this device", 0).show();
            return;
        }
        Toast.makeText(context, "Enable DroidLab in Accessibility Settings for Power Menu", 1).show();
        try {
            Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m306n0() {
        Context context = this.f328a;
        int i4 = 1;
        if (!Settings.System.canWrite(context)) {
            Toast.makeText(context, "Grant Write Settings permission to toggle auto-rotate", 1).show();
            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS", Uri.parse("package:" + context.getPackageName()));
            intent.addFlags(268435456);
            context.startActivity(intent);
            return;
        }
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (Settings.System.getInt(contentResolver, "accelerometer_rotation", 0) != 1) {
                i4 = 0;
            }
            Settings.System.putInt(contentResolver, "accelerometer_rotation", i4 ^ 1);
            Toast.makeText(context, i4 != 0 ? "Auto-Rotate Off" : "Auto-Rotate On", 0).show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m307o(String str, boolean z4) {
        String str2;
        Exception exc;
        long jLongValue;
        AbstractC3284h.m5898e(str, "routineId");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ConcurrentHashMap concurrentHashMap = f325e;
            Long l4 = (Long) concurrentHashMap.get(str);
            if (l4 != null) {
                try {
                    jLongValue = l4.longValue();
                } catch (Exception e2) {
                    exc = e2;
                    str2 = str;
                }
            } else {
                jLongValue = 0;
            }
            if (jCurrentTimeMillis - jLongValue < 600) {
                Log.d("ActionExecutor", "Debounced duplicate execution for studio routine ".concat(str));
                return;
            }
            concurrentHashMap.put(str, Long.valueOf(jCurrentTimeMillis));
            if (!z4) {
                str2 = "service_active";
                if (!this.f328a.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
                    Log.d("ActionExecutor", "Suppressed studio routine " + str + " because master engine is inactive");
                    return;
                }
            }
            if (!AbstractC1312d.m2393z(this.f328a)) {
                Log.d("ActionExecutor", "Studio is a premium feature and trial has expired. Skipping routine ".concat(str));
                AbstractC1312d.m2356B(this.f328a, "studio", "STUDIO_ROUTINE");
                return;
            }
            SharedPreferences sharedPreferences = this.f328a.getSharedPreferences("FlutterSharedPreferences", 0);
            SharedPreferences sharedPreferences2 = this.f328a.getSharedPreferences("droidlab_prefs", 0);
            JSONObject jSONObject = null;
            String string = sharedPreferences.getString("flutter.droidlab_studio_routines", null);
            if (string == null || string.length() == 0) {
                string = sharedPreferences2.getString("droidlab_studio_routines", null);
            }
            try {
                if (string == null || string.length() == 0) {
                    Log.w("ActionExecutor", "No studio routines found in preferences");
                    return;
                }
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                    if (AbstractC3284h.m5894a(jSONObject2.optString("id"), str)) {
                        jSONObject = jSONObject2;
                        break;
                    }
                }
                if (jSONObject == null) {
                    Log.w("ActionExecutor", "Studio routine " + str + " not found");
                    return;
                }
                if (!jSONObject.optBoolean("isEnabled", true)) {
                    Log.d("ActionExecutor", "Studio routine " + str + " is disabled, skipping");
                    return;
                }
                if (!m252h(jSONObject.optJSONArray("constraints"), this.f328a)) {
                    Log.d("ActionExecutor", "Studio routine " + str + " blocked: macro constraints not met");
                    return;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("actions");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    return;
                }
                ConcurrentHashMap concurrentHashMap2 = C0115h0.f333j;
                C0115h0 c0115h0 = (C0115h0) concurrentHashMap2.get(str);
                if (c0115h0 != null) {
                    c0115h0.f342i = true;
                }
                C0115h0 c0115h1 = new C0115h0(str, jSONArrayOptJSONArray, this.f328a, this.f329b, this);
                concurrentHashMap2.put(str, c0115h1);
                c0115h1.m331c();
                return;
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Exception e5) {
            e = e5;
            str2 = str;
        }
        exc = e;
        Log.e("ActionExecutor", "Failed to execute studio routine " + str2 + ": " + exc.getMessage(), exc);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m308o0() {
        Context context = this.f328a;
        Object systemService = context.getSystemService("notification");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        if (!((NotificationManager) systemService).isNotificationPolicyAccessGranted()) {
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            if (tapAccessibilityService != null) {
                context = tapAccessibilityService;
            }
            Toast.makeText(context, "Please grant Do Not Disturb Access", 1).show();
            Intent intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
            return;
        }
        try {
            Object systemService2 = context.getSystemService("audio");
            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService2;
            if (audioManager.getRingerMode() == 2) {
                audioManager.setRingerMode(0);
                Toast.makeText(context, "Silent Mode ON", 0).show();
            } else {
                audioManager.setRingerMode(2);
                Toast.makeText(context, "Silent Mode OFF", 0).show();
            }
        } catch (SecurityException e2) {
            AbstractC0025a.m60v("SecurityException toggling silent mode: ", e2.getMessage(), "ActionExecutor");
            TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
            if (tapAccessibilityService2 != null) {
                context = tapAccessibilityService2;
            }
            Toast.makeText(context, "Not allowed to change Do Not Disturb state", 1).show();
        } catch (Exception e4) {
            AbstractC0025a.m60v("Error toggling silent mode: ", e4.getMessage(), "ActionExecutor");
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m309p0() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        Context context = this.f328a;
        if (tapAccessibilityService != null) {
            if (tapAccessibilityService.performGlobalAction(7)) {
                return;
            }
            if (tapAccessibilityService.performGlobalAction(3)) {
                Toast.makeText(context, "Opening Recent Apps (Tap app icon for Split Screen)", 1).show();
                return;
            } else {
                Toast.makeText(context, "Split screen not supported in current app/context", 0).show();
                return;
            }
        }
        Toast.makeText(context, "Enable DroidLab in Accessibility Settings for Split Screen", 1).show();
        try {
            Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m310q() {
        Context context = this.f328a;
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null) {
            tapAccessibilityService.performGlobalAction(4);
            return;
        }
        try {
            Class.forName("android.app.StatusBarManager").getMethod("expandNotificationsPanel", null).invoke(context.getSystemService("statusbar"), null);
        } catch (Exception e2) {
            e2.printStackTrace();
            Toast.makeText(context, "Enable DroidLab in Accessibility Settings", 1).show();
            Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m311q0() {
        Context context = this.f328a;
        Object systemService = context.getSystemService("notification");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        if (!((NotificationManager) systemService).isNotificationPolicyAccessGranted()) {
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            if (tapAccessibilityService != null) {
                context = tapAccessibilityService;
            }
            Toast.makeText(context, "Please grant Do Not Disturb Access", 1).show();
            Intent intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
            return;
        }
        try {
            Object systemService2 = context.getSystemService("audio");
            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService2;
            if (audioManager.getRingerMode() == 1) {
                audioManager.setRingerMode(2);
                Toast.makeText(context, "Vibration Mode OFF", 0).show();
            } else {
                audioManager.setRingerMode(1);
                Toast.makeText(context, "Vibration Mode ON", 0).show();
            }
        } catch (SecurityException e2) {
            AbstractC0025a.m60v("SecurityException toggling vibration mode: ", e2.getMessage(), "ActionExecutor");
            TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
            if (tapAccessibilityService2 != null) {
                context = tapAccessibilityService2;
            }
            Toast.makeText(context, "Not allowed to change Do Not Disturb state", 1).show();
        } catch (Exception e4) {
            AbstractC0025a.m60v("Error toggling vibration mode: ", e4.getMessage(), "ActionExecutor");
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m312r0() {
        int i4 = Build.VERSION.SDK_INT;
        Context context = this.f328a;
        if (i4 < 29) {
            try {
                Object systemService = context.getApplicationContext().getSystemService("wifi");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                WifiManager wifiManager = (WifiManager) systemService;
                boolean zIsWifiEnabled = wifiManager.isWifiEnabled();
                wifiManager.setWifiEnabled(!zIsWifiEnabled);
                Toast.makeText(context, !zIsWifiEnabled ? "Wi-Fi Enabled" : "Wi-Fi Disabled", 0).show();
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (TapAccessibilityService.f6868F != null) {
            AbstractC3457a.m6017L(EnumC0121k0.f354j);
        }
        try {
            try {
                Intent intent = new Intent("android.settings.panel.action.WIFI");
                intent.addFlags(268435456);
                context.startActivity(intent);
            } catch (Exception e4) {
                TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                AbstractC3457a.m6017L(EnumC0121k0.f353i);
                e4.printStackTrace();
            }
        } catch (Exception unused) {
            Intent intent2 = new Intent("android.settings.WIFI_SETTINGS");
            intent2.addFlags(268435456);
            context.startActivity(intent2);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m313s0() {
        C0291g0 c0291g0;
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService != null && (c0291g0 = gestureDetectionService.f6745D) != null && c0291g0.f1178i != null) {
            c0291g0.m664b(false);
            return;
        }
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null) {
            tapAccessibilityService.performGlobalAction(1);
        } else {
            m275Q();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m314t() {
        Context context = this.f328a;
        boolean z4 = true;
        if (!Settings.System.canWrite(context)) {
            Toast.makeText(context, "Grant Write Settings permission to manage screen timeout", 1).show();
            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS", Uri.parse("package:" + context.getPackageName()));
            intent.addFlags(268435456);
            context.startActivity(intent);
            return;
        }
        try {
            ContentResolver contentResolver = context.getContentResolver();
            int i4 = 30000;
            if (Settings.System.getInt(contentResolver, "screen_off_timeout", 30000) < 1800000) {
                z4 = false;
            }
            if (!z4) {
                i4 = 1800000;
            }
            Settings.System.putInt(contentResolver, "screen_off_timeout", i4);
            Toast.makeText(context, !z4 ? "Screen Stay Awake ON (30m)" : "Screen Stay Awake OFF (30s)", 0).show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m315t0() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null) {
            tapAccessibilityService.performGlobalAction(2);
        } else {
            m275Q();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m316u(String str) {
        List<LauncherActivityInfo> activityList;
        Context context = TapAccessibilityService.f6868F;
        if (context == null) {
            context = this.f328a;
        }
        if (AbstractC0437g.m1009h0(str, "#user_", false)) {
            String strM1006C0 = AbstractC0437g.m1006C0(str, "#user_");
            Long lM1039g0 = AbstractC0444n.m1039g0(AbstractC0437g.m1004A0(str, "#user_"));
            if (lM1039g0 != null) {
                try {
                    Object systemService = context.getSystemService("user");
                    UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
                    UserHandle userForSerialNumber = userManager != null ? userManager.getUserForSerialNumber(lM1039g0.longValue()) : null;
                    Object systemService2 = context.getSystemService("launcherapps");
                    LauncherApps launcherApps = systemService2 instanceof LauncherApps ? (LauncherApps) systemService2 : null;
                    if (userForSerialNumber != null && launcherApps != null && (activityList = launcherApps.getActivityList(strM1006C0, userForSerialNumber)) != null && !activityList.isEmpty()) {
                        launcherApps.startMainActivity(activityList.get(0).getComponentName(), userForSerialNumber, null, null);
                        return;
                    }
                } catch (Throwable th) {
                    Log.e("ActionExecutor", "Failed cross-profile launch for ".concat(str), th);
                }
            }
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(strM1006C0);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268435456);
                context.startActivity(launchIntentForPackage);
                return;
            }
        }
        Intent launchIntentForPackage2 = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage2 == null) {
            Toast.makeText(context, "App not found: ".concat(str), 0).show();
        } else {
            launchIntentForPackage2.addFlags(268435456);
            context.startActivity(launchIntentForPackage2);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m317v() {
        Context context = TapAccessibilityService.f6868F;
        if (context == null) {
            context = this.f328a;
        }
        Intent intent = new Intent("android.media.action.STILL_IMAGE_CAMERA");
        intent.addFlags(268435456);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m318w() {
        Context context = TapAccessibilityService.f6868F;
        Context context2 = this.f328a;
        if (context == null) {
            context = context2;
        }
        Intent intent = new Intent("android.settings.QR_CODE_SCANNER");
        intent.addFlags(268435456);
        try {
            if (intent.resolveActivity(context2.getPackageManager()) != null) {
                context.startActivity(intent);
                return;
            }
        } catch (Exception unused) {
        }
        Intent intent2 = new Intent("com.google.zxing.client.android.SCAN");
        intent2.putExtra("SCAN_MODE", "QR_CODE_MODE");
        for (Intent intent3 : AbstractC2348k.m4531m0(new Intent[]{intent2, new Intent("android.intent.action.VIEW", Uri.parse("zxing://scan/"))})) {
            try {
                intent3.addFlags(268435456);
                if (intent3.resolveActivity(context2.getPackageManager()) != null) {
                    context.startActivity(intent3);
                    return;
                }
                continue;
            } catch (Exception unused2) {
            }
        }
        Iterator it = AbstractC2348k.m4531m0(new String[]{"com.sec.android.app.camera", "com.xiaomi.scanner", "com.huawei.scanner", "com.oppo.scanner", "com.oneplus.camera", "com.motorola.camera3", "com.google.ar.lens"}).iterator();
        while (it.hasNext()) {
            Intent launchIntentForPackage = context2.getPackageManager().getLaunchIntentForPackage((String) it.next());
            if (launchIntentForPackage != null) {
                try {
                    launchIntentForPackage.addFlags(268435456);
                    context.startActivity(launchIntentForPackage);
                    return;
                } catch (Exception unused3) {
                    continue;
                }
            }
        }
        try {
            Intent launchIntentForPackage2 = context2.getPackageManager().getLaunchIntentForPackage("com.google.android.googlequicksearchbox");
            if (launchIntentForPackage2 != null) {
                launchIntentForPackage2.addFlags(268435456);
                context.startActivity(launchIntentForPackage2);
                return;
            }
        } catch (Exception unused4) {
        }
        try {
            Intent intent4 = new Intent("android.media.action.IMAGE_CAPTURE");
            intent4.addFlags(268435456);
            if (intent4.resolveActivity(context2.getPackageManager()) != null) {
                context.startActivity(intent4);
            }
        } catch (Exception unused5) {
            Toast.makeText(context2, "QR Scanner / Camera not found", 0).show();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m319x() {
        Context context = this.f328a;
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.google.android.keep", "com.google.android.keep.activities.ShortcutResolverActivity"));
            intent.setAction("com.google.android.keep.intent.action.SHORTCUT_NEW_NOTE");
            intent.addFlags(268435456);
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
                Toast.makeText(context, "Opening New Note in Google Keep", 0).show();
                return;
            }
        } catch (Exception unused) {
        }
        try {
            Intent intent2 = new Intent("android.intent.action.CREATE_NOTE");
            intent2.addFlags(268435456);
            if (intent2.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent2);
                Toast.makeText(context, "Opening New Note", 0).show();
                return;
            }
        } catch (Exception unused2) {
        }
        for (String str : AbstractC2350m.m4592u("com.samsung.android.app.notes", "com.microsoft.office.onenote", "com.miui.notes", "com.vivo.notes", "com.bbk.notes")) {
            try {
                Intent intent3 = new Intent("android.intent.action.CREATE_NOTE");
                intent3.setPackage(str);
                intent3.addFlags(268435456);
                if (intent3.resolveActivity(context.getPackageManager()) != null) {
                    context.startActivity(intent3);
                    Toast.makeText(context, "Opening New Note", 0).show();
                    return;
                }
                continue;
            } catch (Exception unused3) {
            }
        }
        try {
            Intent intent4 = new Intent("android.intent.action.INSERT");
            intent4.setType("vnd.android.cursor.dir/note");
            intent4.addFlags(268435456);
            if (intent4.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent4);
                Toast.makeText(context, "Opening New Note", 0).show();
                return;
            }
        } catch (Exception unused4) {
        }
        try {
            Intent intent5 = new Intent("android.intent.action.SEND");
            intent5.setType("text/plain");
            intent5.putExtra("android.intent.extra.TEXT", "");
            intent5.addFlags(268435456);
            Intent intentCreateChooser = Intent.createChooser(intent5, "Create Quick Note");
            intentCreateChooser.addFlags(268435456);
            context.startActivity(intentCreateChooser);
        } catch (Exception unused5) {
            Toast.makeText(context, "Note app not found", 0).show();
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m320y() {
        Context context = TapAccessibilityService.f6868F;
        if (context == null) {
            context = this.f328a;
        }
        Intent intent = new Intent("android.media.action.STILL_IMAGE_CAMERA");
        intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
        intent.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
        intent.putExtra("use_front_camera", true);
        intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
        intent.putExtra("com.google.assistant.extra.CAMERA_FACING", "front");
        intent.putExtra("camera_facing", "front");
        intent.putExtra("facing", "front");
        intent.addFlags(268435456);
        try {
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
                return;
            }
        } catch (Exception unused) {
        }
        try {
            Intent intent2 = new Intent("android.media.action.STILL_IMAGE_CAMERA_SECURE");
            intent2.putExtra("android.intent.extras.CAMERA_FACING", 1);
            intent2.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
            intent2.putExtra("use_front_camera", true);
            intent2.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
            intent2.putExtra("com.google.assistant.extra.CAMERA_FACING", "front");
            intent2.addFlags(268435456);
            context.startActivity(intent2);
        } catch (Exception unused2) {
            m317v();
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x01af  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c0 A[Catch: Exception -> 0x01b2, TryCatch #5 {Exception -> 0x01b2, blocks: (B:68:0x01a7, B:73:0x01b4, B:75:0x01c0, B:76:0x01c7, B:78:0x01cd, B:79:0x01d4, B:81:0x01da, B:82:0x01e0, B:84:0x01e6, B:85:0x01f0, B:87:0x01f6, B:88:0x0200), top: B:119:0x01a7, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01cd A[Catch: Exception -> 0x01b2, TryCatch #5 {Exception -> 0x01b2, blocks: (B:68:0x01a7, B:73:0x01b4, B:75:0x01c0, B:76:0x01c7, B:78:0x01cd, B:79:0x01d4, B:81:0x01da, B:82:0x01e0, B:84:0x01e6, B:85:0x01f0, B:87:0x01f6, B:88:0x0200), top: B:119:0x01a7, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01da A[Catch: Exception -> 0x01b2, TryCatch #5 {Exception -> 0x01b2, blocks: (B:68:0x01a7, B:73:0x01b4, B:75:0x01c0, B:76:0x01c7, B:78:0x01cd, B:79:0x01d4, B:81:0x01da, B:82:0x01e0, B:84:0x01e6, B:85:0x01f0, B:87:0x01f6, B:88:0x0200), top: B:119:0x01a7, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01e6 A[Catch: Exception -> 0x01b2, LOOP:0: B:82:0x01e0->B:84:0x01e6, LOOP_END, TryCatch #5 {Exception -> 0x01b2, blocks: (B:68:0x01a7, B:73:0x01b4, B:75:0x01c0, B:76:0x01c7, B:78:0x01cd, B:79:0x01d4, B:81:0x01da, B:82:0x01e0, B:84:0x01e6, B:85:0x01f0, B:87:0x01f6, B:88:0x0200), top: B:119:0x01a7, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f6 A[Catch: Exception -> 0x01b2, TryCatch #5 {Exception -> 0x01b2, blocks: (B:68:0x01a7, B:73:0x01b4, B:75:0x01c0, B:76:0x01c7, B:78:0x01cd, B:79:0x01d4, B:81:0x01da, B:82:0x01e0, B:84:0x01e6, B:85:0x01f0, B:87:0x01f6, B:88:0x0200), top: B:119:0x01a7, outer: #2 }] */
    /* JADX INFO: renamed from: z */
    public final void m321z(String str) {
        String str2;
        String str3;
        Intent intent;
        String action;
        Set<String> categories;
        Iterator<T> it;
        C0072s c0072sM1003a;
        String str4;
        C0072s c0072sM1003a2;
        String str5 = str;
        Context context = this.f328a;
        if (str5 == null || str5.length() == 0) {
            Toast.makeText(context, "Shortcut not configured", 0).show();
            return;
        }
        try {
            if (AbstractC0437g.m1009h0(str5, "|", false)) {
                str5 = (String) AbstractC0437g.m1026y0(str5, new String[]{"|"}, 2).get(1);
            }
            if (AbstractC0437g.m1009h0(str5, ";data=", false) && AbstractC0444n.m1036d0(str5, "intent:", false) && (c0072sM1003a2 = C0436f.m1003a(new C0436f(";data=([^;]+);"), str5)) != null) {
                String str6 = (String) ((C0435e) c0072sM1003a2.m160n()).get(1);
                String strM1035c0 = AbstractC0444n.m1035c0(str5, ";data=" + str6 + ";", ";");
                if (AbstractC0444n.m1036d0(strM1035c0, "intent:#Intent;", false)) {
                    String strSubstring = strM1035c0.substring(7);
                    AbstractC3284h.m5897d(strSubstring, "substring(...)");
                    str2 = str6 + strSubstring;
                } else {
                    String strSubstring2 = strM1035c0.substring(7);
                    AbstractC3284h.m5897d(strSubstring2, "substring(...)");
                    str2 = str6 + strSubstring2;
                }
            } else {
                str2 = str5;
            }
            Intent uri = Intent.parseUri(str2, 1);
            uri.addFlags(268435456);
            if (uri.getData() == null && AbstractC0437g.m1009h0(str5, ";data=", false) && (c0072sM1003a = C0436f.m1003a(new C0436f(";data=([^;]+);"), str5)) != null && (str4 = (String) ((C0435e) c0072sM1003a.m160n()).get(1)) != null) {
                try {
                    uri.setData(Uri.parse(str4));
                } catch (Exception unused) {
                }
            }
            PackageManager packageManager = context.getPackageManager();
            String packageName = uri.getPackage();
            Intent intent2 = null;
            if (packageName != null) {
                str3 = packageName;
            } else {
                ComponentName component = uri.getComponent();
                if (component != null) {
                    packageName = component.getPackageName();
                    str3 = packageName;
                } else {
                    str3 = null;
                }
            }
            ComponentName component2 = uri.getComponent();
            if (component2 != null) {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(component2, 0);
                    AbstractC3284h.m5897d(activityInfo, "getActivityInfo(...)");
                    if (!activityInfo.exported) {
                        Log.d("ActionExecutor", "Component " + component2 + " is not exported, stripping component to launch safely");
                        uri.setComponent(null);
                    }
                } catch (Exception e2) {
                    Log.d("ActionExecutor", "Could not verify component " + component2 + ", stripping component: " + e2.getMessage());
                    uri.setComponent(null);
                }
            }
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            Context context2 = tapAccessibilityService != null ? tapAccessibilityService : context;
            try {
                try {
                    context2.startActivity(uri);
                } catch (ActivityNotFoundException e4) {
                    Log.w("ActionExecutor", "ActivityNotFoundException launching shortcut: " + e4.getMessage());
                    if (str3 != null) {
                        try {
                            action = uri.getAction();
                            if (action == null) {
                                action = "android.intent.action.VIEW";
                            }
                            intent = new Intent(action);
                            intent.setPackage(str3);
                            if (uri.getData() != null) {
                                intent.setData(uri.getData());
                            }
                            if (uri.getType() != null) {
                                intent.setType(uri.getType());
                            }
                            categories = uri.getCategories();
                            if (categories != null) {
                                it = categories.iterator();
                                while (it.hasNext()) {
                                    intent.addCategory((String) it.next());
                                }
                            }
                            if (uri.getExtras() != null) {
                                Bundle extras = uri.getExtras();
                                AbstractC3284h.m5895b(extras);
                                intent.putExtras(extras);
                            }
                            intent.addFlags(268435456);
                            context2.startActivity(intent);
                            return;
                        } catch (Exception e5) {
                            Log.w("ActionExecutor", "Clean Action+Data fallback failed: " + e5.getMessage());
                            try {
                                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str3);
                                if (launchIntentForPackage != null) {
                                    launchIntentForPackage.addFlags(268435456);
                                    if (uri.getData() != null) {
                                        launchIntentForPackage.setData(uri.getData());
                                    }
                                    intent2 = launchIntentForPackage;
                                }
                                if (intent2 != null) {
                                    context2.startActivity(intent2);
                                    return;
                                }
                            } catch (Exception e6) {
                                Log.w("ActionExecutor", "Package launch fallback failed: " + e6.getMessage());
                            }
                            throw new Exception("No activity could handle shortcut intent");
                        }
                    }
                    throw new Exception("No activity could handle shortcut intent");
                }
            } catch (SecurityException e7) {
                Log.w("ActionExecutor", "SecurityException launching shortcut, attempting component-free fallback: " + e7.getMessage());
                if (uri.getComponent() != null) {
                    uri.setComponent(null);
                    try {
                        context2.startActivity(uri);
                        return;
                    } catch (Exception e8) {
                        Log.w("ActionExecutor", "Component-free retry failed: " + e8.getMessage());
                        if (str3 != null) {
                            action = uri.getAction();
                            if (action == null) {
                                action = "android.intent.action.VIEW";
                            }
                            intent = new Intent(action);
                            intent.setPackage(str3);
                            if (uri.getData() != null) {
                                intent.setData(uri.getData());
                            }
                            if (uri.getType() != null) {
                                intent.setType(uri.getType());
                            }
                            categories = uri.getCategories();
                            if (categories != null) {
                                it = categories.iterator();
                                while (it.hasNext()) {
                                    intent.addCategory((String) it.next());
                                }
                            }
                            if (uri.getExtras() != null) {
                                Bundle extras2 = uri.getExtras();
                                AbstractC3284h.m5895b(extras2);
                                intent.putExtras(extras2);
                            }
                            intent.addFlags(268435456);
                            context2.startActivity(intent);
                            return;
                        }
                        throw new Exception("No activity could handle shortcut intent");
                    }
                }
                if (str3 != null) {
                    action = uri.getAction();
                    if (action == null) {
                        action = "android.intent.action.VIEW";
                    }
                    intent = new Intent(action);
                    intent.setPackage(str3);
                    if (uri.getData() != null) {
                        intent.setData(uri.getData());
                    }
                    if (uri.getType() != null) {
                        intent.setType(uri.getType());
                    }
                    categories = uri.getCategories();
                    if (categories != null) {
                        it = categories.iterator();
                        while (it.hasNext()) {
                            intent.addCategory((String) it.next());
                        }
                    }
                    if (uri.getExtras() != null) {
                        Bundle extras3 = uri.getExtras();
                        AbstractC3284h.m5895b(extras3);
                        intent.putExtras(extras3);
                    }
                    intent.addFlags(268435456);
                    context2.startActivity(intent);
                    return;
                }
                throw new Exception("No activity could handle shortcut intent");
            }
        } catch (Exception e9) {
            AbstractC0025a.m54p("Failed to launch app shortcut: ", e9.getMessage(), "ActionExecutor", e9);
            Toast.makeText(context, "Failed to launch shortcut", 0).show();
        }
    }
}
