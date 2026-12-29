package p018D2;

import android.R;
import android.animation.ValueAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p005B.AbstractC0025a;
import p013C2.C0112g;
import p013C2.C0126n;
import p013C2.C0128o;
import p013C2.RunnableC0095V;
import p013C2.RunnableC0098Y;
import p013C2.RunnableC0104c;
import p013C2.ViewOnClickListenerC0120k;
import p019D3.AbstractC0388i;
import p023E2.C0410c;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0443m;
import p024E3.AbstractC0444n;
import p076Q0.AbstractC1259a;
import p080R0.AbstractC1312d;
import p146h2.C2148g;
import p152i3.C2239f;
import p152i3.C2243j;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2351n;
import p156j3.AbstractC2355r;
import p156j3.C2357t;
import p156j3.C2359v;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3293q;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.d3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0279d3 {

    /* JADX INFO: renamed from: w */
    public static volatile C0279d3 f1096w;

    /* JADX INFO: renamed from: a */
    public final Context f1097a;

    /* JADX INFO: renamed from: b */
    public final C0112g f1098b;

    /* JADX INFO: renamed from: c */
    public final WindowManager f1099c;

    /* JADX INFO: renamed from: d */
    public final Handler f1100d;

    /* JADX INFO: renamed from: e */
    public final List f1101e;

    /* JADX INFO: renamed from: f */
    public FrameLayout f1102f;

    /* JADX INFO: renamed from: g */
    public LinearLayout f1103g;

    /* JADX INFO: renamed from: h */
    public LinearLayout f1104h;

    /* JADX INFO: renamed from: i */
    public LinearLayout f1105i;

    /* JADX INFO: renamed from: j */
    public C0248X f1106j;

    /* JADX INFO: renamed from: k */
    public LinearLayout f1107k;

    /* JADX INFO: renamed from: l */
    public FrameLayout f1108l;

    /* JADX INFO: renamed from: m */
    public FrameLayout f1109m;

    /* JADX INFO: renamed from: n */
    public FrameLayout f1110n;

    /* JADX INFO: renamed from: o */
    public WindowManager.LayoutParams f1111o;

    /* JADX INFO: renamed from: p */
    public C0318l2 f1112p;

    /* JADX INFO: renamed from: q */
    public boolean f1113q;

    /* JADX INFO: renamed from: r */
    public boolean f1114r;

    /* JADX INFO: renamed from: s */
    public boolean f1115s;

    /* JADX INFO: renamed from: t */
    public boolean f1116t;

    /* JADX INFO: renamed from: u */
    public boolean f1117u;

    /* JADX INFO: renamed from: v */
    public final C2243j f1118v;

    public C0279d3(Context context, C0112g c0112g) {
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(c0112g, "actionExecutor");
        this.f1097a = context;
        this.f1098b = c0112g;
        Object systemService = context.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f1099c = (WindowManager) systemService;
        this.f1100d = new Handler(Looper.getMainLooper());
        this.f1101e = Collections.synchronizedList(new ArrayList());
        this.f1118v = AbstractC2686a.m5179I(new C0126n(9, this));
    }

    /* JADX WARN: Code duplicated, block: B:263:0x03ac A[RETURN] */
    /* JADX INFO: renamed from: d */
    public static Integer m624d(String str) {
        switch (str.hashCode()) {
            case -2100835548:
                return !str.equals("QUICK_NOTE") ? null : 983072;
            case -2031188609:
                if (!str.equals("TOGGLE_TOUCHPAD")) {
                    return null;
                }
                return 983171;
            case -1979405184:
                return !str.equals("TRIGGER_FLOATPIN") ? null : 983195;
            case -1877875145:
                return !str.equals("SWIPE_DOWN_OR_NEXT") ? null : 983878;
            case -1840644466:
                return !str.equals("MEDIA_NEXT") ? null : 983442;
            case -1840572978:
                return !str.equals("MEDIA_PREV") ? null : 983443;
            case -1757701583:
                return !str.equals("TRIGGER_MULTI_FINGER_SWIPE") ? null : 983550;
            case -1710428988:
                return !str.equals("TOGGLE_HOTSPOT") ? null : 983746;
            case -1703471444:
                return !str.equals("CALMSCREEN_FILTER") ? null : 58796;
            case -1658244879:
                return !str.equals("TOGGLE_FLASHLIGHT") ? null : 63343;
            case -1624202410:
                return !str.equals("COPY_SCREEN_TEXT") ? null : 63084;
            case -1624137564:
                if (!str.equals("TRIGGER_FLOATING_APPS")) {
                    return null;
                }
                return 62960;
            case -1605921642:
                if (!str.equals("LAUNCH_APP_BUBBLE")) {
                    return null;
                }
                return 62960;
            case -1572859090:
                return !str.equals("TRIGGER_BACK") ? null : 62834;
            case -1572666586:
                return !str.equals("TRIGGER_HOME") ? null : 63477;
            case -1558931222:
                return !str.equals("OPEN_QUICK_SETTINGS") ? null : 983396;
            case -1356651095:
                return !str.equals("EMERGENCY_SOS") ? null : 985079;
            case -1251966967:
                return !str.equals("TOGGLE_ROTATION") ? null : 983348;
            case -1233034397:
                return !str.equals("TOGGLE_BLUETOOTH") ? null : 62916;
            case -1231558454:
                if (!str.equals("TRIGGER_FLOAT_WEB")) {
                    return null;
                }
                return 63551;
            case -1162275248:
                return !str.equals("LAUNCH_SELFIE_CAMERA") ? null : 62989;
            case -1106567887:
                return !str.equals("LAUNCH_CAMERA") ? null : 983181;
            case -1085067351:
                return !str.equals("PREV_RECENT_APP") ? null : 983879;
            case -1038388132:
                return !str.equals("TRIGGER_AUDIO_SCREEN") ? null : 57777;
            case -1000385793:
                return !str.equals("VOICE_NOTE") ? null : 63677;
            case -984299096:
                return !str.equals("MINIMIZE_FLOAT_WIDGET") ? null : 63546;
            case -940878678:
                if (!str.equals("TRIGGER_SIDE_DECK")) {
                    return null;
                }
                return 983693;
            case -898127694:
                return !str.equals("TOGGLE_FLOAT_WIDGET") ? null : 983688;
            case -726325402:
                if (!str.equals("TOGGLE_SIDE_DECK")) {
                    return null;
                }
                return 983693;
            case -721900657:
                return !str.equals("TRIGGER_CLIPBOARD") ? null : 63087;
            case -668172075:
                if (str.equals("SWITCH_AUDIO_OUTPUT")) {
                    return 983706;
                }
                return null;
            case -514089029:
                if (!str.equals("TRIGGER_TOUCHPAD")) {
                    return null;
                }
                return 983171;
            case -452591987:
                return !str.equals("OPEN_MOST_USED_APPS") ? null : 63428;
            case -438784096:
                return !str.equals("TOGGLE_SILENT") ? null : 983705;
            case -366076529:
                return !str.equals("TOGGLE_DND") ? null : 63176;
            case -366068036:
                return !str.equals("TOGGLE_MIC") ? null : 63676;
            case -366067168:
                return !str.equals("TOGGLE_NFC") ? null : 983043;
            case -177475113:
                return !str.equals("AI_TRANSLATE") ? null : 983632;
            case -114980043:
                return !str.equals("READ_SCREEN") ? null : 983269;
            case -68272634:
                return !str.equals("SWIPE_TO_TOP_OR_PREV") ? null : 983881;
            case -41460915:
                return !str.equals("TRIGGER_SPOTLIGHT") ? null : 983357;
            case -4880828:
                return !str.equals("TOGGLE_POWER_MENU") ? null : 983224;
            case 2511358:
                return !str.equals("REDO") ? null : 983271;
            case 2609380:
                return !str.equals("UNDO") ? null : 983649;
            case 67303276:
                return !str.equals("OPEN_MAPS") ? null : 63648;
            case 106487296:
                return !str.equals("LOCK_SCREEN") ? null : 63624;
            case 190161534:
                return !str.equals("TIMER_TRIGGER") ? null : 983612;
            case 190946327:
                return !str.equals("OPEN_CALCULATOR") ? null : 62973;
            case 227102750:
                return !str.equals("TAKE_SCREENSHOT") ? null : 983351;
            case 241236070:
                return !str.equals("MEDIA_PLAY_PAUSE") ? null : 983200;
            case 288011789:
                return !str.equals("READ_CLIPBOARD") ? null : 62853;
            case 335962614:
                return !str.equals("TOGGLE_AUTO_BRIGHTNESS") ? null : 62952;
            case 462903711:
                if (!str.equals("OPEN_APP_BUBBLE")) {
                    return null;
                }
                return 62960;
            case 540106638:
                return !str.equals("OPEN_WALLET") ? null : 985132;
            case 565305185:
                return !str.equals("OPEN_RECENT_APPS") ? null : 63352;
            case 602029253:
                return !str.equals("TOGGLE_AIRPLANE_MODE") ? null : 62796;
            case 616482517:
                return !str.equals("OPEN_QR_SCANNER") ? null : 983244;
            case 658343392:
                if (str.equals("VOLUME_UP")) {
                    return 983706;
                }
                return null;
            case 689377344:
                return !str.equals("TOGGLE_LOCATION") ? null : 63620;
            case 776109644:
                return !str.equals("KEEP_SCREEN_AWAKE") ? null : 983346;
            case 781672854:
                return !str.equals("MEDIA_REWIND") ? null : 983214;
            case 800050478:
                return !str.equals("CREATE_ALARM") ? null : 62800;
            case 909493426:
                return !str.equals("TASKER_TASK") ? null : 983201;
            case 934235881:
                return !str.equals("NEXT_RECENT_APP") ? null : 983876;
            case 950975958:
                if (!str.equals("OPEN_FLOATING_APPS")) {
                    return null;
                }
                return 62960;
            case 978991402:
                return !str.equals("MEDIA_FORWARD") ? null : 983213;
            case 1011192647:
                return !str.equals("TOGGLE_VIBRATION") ? null : 59041;
            case 1032794997:
                return !str.equals("LAUNCH_APP") ? null : 983922;
            case 1077240924:
                return !str.equals("TOGGLE_SPLIT_SCREEN") ? null : 983479;
            case 1126473453:
                return !str.equals("RECORD_VIDEO") ? null : 983678;
            case 1164861628:
                return !str.equals("TOGGLE_MOBILE_DATA") ? null : 63739;
            case 1270909727:
                return !str.equals("CALL_CONTACT") ? null : 62984;
            case 1307302567:
                return !str.equals("VOLUME_DOWN") ? null : 983703;
            case 1318470916:
                return !str.equals("STROBE_FLASHLIGHT") ? null : 983713;
            case 1334167305:
                return !str.equals("OPEN_ASSISTANT") ? null : 62859;
            case 1368105948:
                return !str.equals("CREATE_CALENDAR_EVENT") ? null : 62921;
            case 1494044543:
                return !str.equals("TOGGLE_MEDIA_MUTE") ? null : 983704;
            case 1537090848:
                return !str.equals("TOGGLE_WIFI") ? null : 983743;
            case 1547167617:
                return !str.equals("MAGNIFY") ? null : 983758;
            case 1894100785:
                return !str.equals("TOGGLE_OUTDOOR_MODE") ? null : 58416;
            case 1917042361:
                return !str.equals("TRIGGER_LIVE_TEXT") ? null : 983582;
            case 1917104181:
                return !str.equals("SHARE_LOCATION") ? null : 983401;
            case 2038741987:
                return !str.equals("EXPAND_NOTIFICATIONS") ? null : 983082;
            case 2089250556:
                if (!str.equals("OPEN_FLOAT_WEB")) {
                    return null;
                }
                return 63551;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final Boolean m625k(SharedPreferences sharedPreferences, String str) {
        try {
            Object obj = sharedPreferences.getAll().get(str);
            if (obj != null) {
                if (obj instanceof Boolean) {
                    return (Boolean) obj;
                }
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (str2.equals("true")) {
                        return Boolean.TRUE;
                    }
                    if (str2.equals("false")) {
                        return Boolean.FALSE;
                    }
                    return null;
                }
                if (obj instanceof Number) {
                    return Boolean.valueOf(((Number) obj).intValue() != 0);
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final Float m626m(SharedPreferences sharedPreferences, String str) {
        try {
            Object obj = sharedPreferences.getAll().get(str);
            if (obj == null) {
                return null;
            }
            if (obj instanceof Number) {
                return Float.valueOf(((Number) obj).floatValue());
            }
            if (obj instanceof String) {
                return AbstractC0443m.m1030X((String) obj);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public static final Integer m627o(SharedPreferences sharedPreferences, String str) {
        Double dValueOf;
        try {
            Object obj = sharedPreferences.getAll().get(str);
            if (obj == null) {
                return null;
            }
            if (obj instanceof Number) {
                return Integer.valueOf(((Number) obj).intValue());
            }
            if (!(obj instanceof String)) {
                if (obj instanceof Boolean) {
                    return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                }
                return null;
            }
            Integer numM1038f0 = AbstractC0444n.m1038f0((String) obj);
            if (numM1038f0 != null) {
                return numM1038f0;
            }
            String str2 = (String) obj;
            try {
                dValueOf = AbstractC0443m.m1029W(str2) ? Double.valueOf(Double.parseDouble(str2)) : null;
            } catch (NumberFormatException unused) {
            }
            if (dValueOf != null) {
                return Integer.valueOf((int) dValueOf.doubleValue());
            }
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static final String m628q(SharedPreferences sharedPreferences, String str) {
        try {
            Object obj = sharedPreferences.getAll().get(str);
            if (obj == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: z */
    public static boolean m629z(String str, Set set) {
        if (set.isEmpty()) {
            return false;
        }
        if (set.contains(str)) {
            return true;
        }
        if (AbstractC0437g.m1009h0(str, "#user_", false)) {
            str = AbstractC0437g.m1006C0(str, "#user_");
        }
        return set.contains(str);
    }

    /* JADX INFO: renamed from: A */
    public final void m630A(String str) {
        Context context = this.f1097a;
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268435456);
                context.startActivity(launchIntentForPackage);
            }
        } catch (Throwable th) {
            Log.e("DroidLab.Taskbar", "Failed to launch " + str + ": " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: B */
    public final Drawable m631B(String str) {
        List<LauncherActivityInfo> activityList;
        String strM654p = m654p("taskbar_icon_pack", "");
        String str2 = strM654p != null ? strM654p : "";
        boolean zM1009h0 = AbstractC0437g.m1009h0(str, "#user_", false);
        String strM1006C0 = zM1009h0 ? AbstractC0437g.m1006C0(str, "#user_") : str;
        int length = str2.length();
        Context context = this.f1097a;
        if (length > 0) {
            return C0346r1.f1742d.m4369x(context).m838c(strM1006C0, str2);
        }
        if (zM1009h0) {
            try {
                Long lM1039g0 = AbstractC0444n.m1039g0(AbstractC0437g.m1004A0(str, "#user_"));
                if (lM1039g0 != null) {
                    Object systemService = context.getSystemService("user");
                    UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
                    UserHandle userForSerialNumber = userManager != null ? userManager.getUserForSerialNumber(lM1039g0.longValue()) : null;
                    Object systemService2 = context.getSystemService("launcherapps");
                    LauncherApps launcherApps = systemService2 instanceof LauncherApps ? (LauncherApps) systemService2 : null;
                    if (userForSerialNumber != null && launcherApps != null && (activityList = launcherApps.getActivityList(strM1006C0, userForSerialNumber)) != null && !activityList.isEmpty()) {
                        return context.getPackageManager().getUserBadgedIcon(activityList.get(0).getIcon(0), userForSerialNumber);
                    }
                }
            } catch (Exception unused) {
                return null;
            }
        }
        return context.getPackageManager().getApplicationIcon(strM1006C0);
    }

    /* JADX INFO: renamed from: C */
    public final void m632C() {
        if (!m662y() || !Settings.canDrawOverlays(this.f1097a)) {
            m656s();
        } else {
            this.f1100d.post(new RunnableC0235T2(this, 4));
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m633D() {
        if (this.f1102f == null) {
            if (!m661x()) {
                m656s();
                return;
            } else {
                this.f1115s = true;
                m638I();
                return;
            }
        }
        LinearLayout linearLayout = this.f1103g;
        if (linearLayout != null) {
            linearLayout.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).translationY(m645c(40.0f)).setDuration(200L).setInterpolator(new AccelerateInterpolator(1.4f)).withEndAction(new RunnableC0235T2(this, 2)).start();
        } else if (!m661x()) {
            m656s();
        } else {
            this.f1115s = true;
            m638I();
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m634E(String str) {
        boolean zM5894a;
        if (str.length() == 0 || str.equals(this.f1097a.getPackageName()) || AbstractC0437g.m1009h0(str, "launcher", false) || AbstractC0437g.m1009h0(str, "systemui", false) || AbstractC0437g.m1009h0(str, "inputmethod", false) || !m651j("taskbar_show_recents", true) || m629z(str, m646e())) {
            return;
        }
        List listM649h = m649h();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM649h) {
            if (((C0259Z2) obj).f1024a.equals("app")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(arrayList));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            arrayList2.add(((C0259Z2) obj2).f1025b);
        }
        if (AbstractC2349l.m4562h0(arrayList2).contains(str)) {
            return;
        }
        List list = this.f1101e;
        AbstractC3284h.m5897d(list, "recentPackages");
        synchronized (list) {
            try {
                List list2 = this.f1101e;
                AbstractC3284h.m5897d(list2, "recentPackages");
                String str2 = (String) AbstractC2349l.m4548T(list2);
                this.f1101e.remove(str);
                this.f1101e.add(0, str);
                while (this.f1101e.size() > 10) {
                    List list3 = this.f1101e;
                    list3.remove(list3.size() - 1);
                }
                zM5894a = AbstractC3284h.m5894a(str2, str);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM5894a || !this.f1114r || this.f1115s || this.f1117u) {
            return;
        }
        this.f1100d.post(new RunnableC0235T2(this, 0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:90:0x038a A[PHI: r22 r23 r24 r25
      0x038a: PHI (r22v5 java.util.Iterator) = (r22v0 java.util.Iterator), (r22v1 java.util.Iterator), (r22v2 java.util.Iterator), (r22v6 java.util.Iterator) binds: [B:89:0x0388, B:85:0x036f, B:62:0x0246, B:50:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x038a: PHI (r23v5 float) = (r23v0 float), (r23v1 float), (r23v2 float), (r23v6 float) binds: [B:89:0x0388, B:85:0x036f, B:62:0x0246, B:50:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x038a: PHI (r24v6 android.widget.LinearLayout) = 
      (r24v1 android.widget.LinearLayout)
      (r24v2 android.widget.LinearLayout)
      (r24v3 android.widget.LinearLayout)
      (r24v7 android.widget.LinearLayout)
     binds: [B:89:0x0388, B:85:0x036f, B:62:0x0246, B:50:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x038a: PHI (r25v9 int) = (r25v3 int), (r25v4 int), (r25v6 int), (r25v10 int) binds: [B:89:0x0388, B:85:0x036f, B:62:0x0246, B:50:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: F */
    public final void m635F(boolean z4) {
        float fM645c;
        int i4;
        int i5;
        int i6;
        int i7;
        List<String> listM4558d0;
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        int i8;
        Iterator it;
        float f;
        FrameLayout frameLayout2;
        Drawable drawableM839d;
        String str;
        LinearLayout linearLayout2 = this.f1104h;
        if (linearLayout2 == null) {
            return;
        }
        C0248X c0248x = this.f1106j;
        String strM654p = m654p("taskbar_icon_shape", "squircle");
        if (strM654p == null) {
            strM654p = "squircle";
        }
        int iM645c = m645c(AbstractC3457a.m6058o(m652l("taskbar_icon_size", 30.0f), 26.0f, 34.0f));
        switch (strM654p.hashCode()) {
            case -1360216880:
                if (strM654p.equals("circle")) {
                    fM645c = iM645c / 2.0f;
                } else {
                    fM645c = iM645c * 0.33f;
                }
                break;
            case -894674659:
                if (strM654p.equals("square")) {
                    fM645c = m645c(3.0f);
                } else {
                    fM645c = iM645c * 0.33f;
                }
                break;
            case -781498404:
                strM654p.equals("squircle");
                fM645c = iM645c * 0.33f;
                break;
            case 1774900975:
                if (strM654p.equals("rounded_square")) {
                    fM645c = iM645c * 0.2f;
                } else {
                    fM645c = iM645c * 0.33f;
                }
                break;
            default:
                fM645c = iM645c * 0.33f;
                break;
        }
        int iM6059p = AbstractC3457a.m6059p(m653n(5, "taskbar_max_items_per_page"), 3, 6);
        int iM645c2 = m645c(AbstractC3457a.m6058o(m652l("taskbar_item_spacing", 4.0f), 2.0f, 14.0f));
        int i9 = this.f1097a.getResources().getDisplayMetrics().widthPixels;
        int iM645c3 = m645c(8.0f) + m645c(1.0f) + m645c(8.0f) + iM645c;
        float f4 = iM645c;
        int i10 = (int) (0.82f * f4);
        int iM645c4 = m645c(24.0f);
        if (i10 < iM645c4) {
            i10 = iM645c4;
        }
        int iM645c5 = (i9 - m645c(24.0f)) - (m645c(24.0f) + (m645c(8.0f) + (m645c(1.0f) + (m645c(8.0f) + (iM645c3 + i10)))));
        int iM645c6 = m645c(100.0f);
        if (iM645c5 < iM645c6) {
            iM645c5 = iM645c6;
        }
        int iMin = Math.min((iM645c2 * 2) + iM645c, iM645c5 / iM6059p);
        int iMax = Math.max(m645c(1.0f), (iMin - iM645c) / 2);
        ArrayList arrayList = new ArrayList();
        Set setM646e = m646e();
        List listM649h = m649h();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM649h) {
            int i11 = iMin;
            if (((C0259Z2) obj).f1024a.equals("app")) {
                arrayList2.add(obj);
            }
            iMin = i11;
        }
        int i12 = iMin;
        ArrayList arrayList3 = new ArrayList(AbstractC2351n.m4598J(arrayList2));
        int size = arrayList2.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj2 = arrayList2.get(i13);
            i13++;
            arrayList3.add(((C0259Z2) obj2).f1025b);
        }
        Set setM4562h0 = AbstractC2349l.m4562h0(arrayList3);
        Iterator it2 = listM649h.iterator();
        while (it2.hasNext()) {
            C0259Z2 c0259z2 = (C0259Z2) it2.next();
            if (c0259z2.f1024a.equals("app") && m629z(c0259z2.f1025b, setM646e)) {
                linearLayout = linearLayout2;
                i8 = iM6059p;
                it = it2;
                f = f4;
            } else {
                String str2 = c0259z2.f1024a;
                switch (str2.hashCode()) {
                    case -1268966290:
                        linearLayout = linearLayout2;
                        i8 = iM6059p;
                        it = it2;
                        f = f4;
                        if (str2.equals("folder")) {
                            frameLayout2 = new FrameLayout(this.f1097a);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iM645c, iM645c);
                            layoutParams.setMarginStart(iMax);
                            layoutParams.setMarginEnd(iMax);
                            frameLayout2.setLayoutParams(layoutParams);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setShape(0);
                            gradientDrawable.setCornerRadius(fM645c);
                            gradientDrawable.setColor(Color.argb(35, 173, 198, 255));
                            frameLayout2.setBackground(gradientDrawable);
                            String strM654p2 = m654p("taskbar_icon_pack", "");
                            String str3 = strM654p2 != null ? strM654p2 : "";
                            if (str3.length() > 0) {
                                C2148g c2148g = C0346r1.f1742d;
                                Context context = frameLayout2.getContext();
                                AbstractC3284h.m5897d(context, "getContext(...)");
                                drawableM839d = c2148g.m4369x(context).m839d(str3);
                            } else {
                                drawableM839d = null;
                            }
                            if (drawableM839d != null) {
                                ImageView imageView = new ImageView(frameLayout2.getContext());
                                int i14 = (int) (f * 0.7f);
                                imageView.setLayoutParams(new FrameLayout.LayoutParams(i14, i14, 17));
                                imageView.setImageDrawable(drawableM839d);
                                frameLayout2.addView(imageView);
                            } else if (m648g() != null) {
                                TextView textView = new TextView(frameLayout2.getContext());
                                textView.setTypeface(m648g());
                                char[] chars = Character.toChars(63358);
                                AbstractC3284h.m5897d(chars, "toChars(...)");
                                textView.setText(new String(chars));
                                textView.setTextSize(0, f * 0.58f);
                                textView.setGravity(17);
                                textView.setTextColor(Color.parseColor("#ADC6FF"));
                                textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                frameLayout2.addView(textView);
                            } else {
                                ImageView imageView2 = new ImageView(frameLayout2.getContext());
                                int i15 = (int) (f * 0.55f);
                                imageView2.setLayoutParams(new FrameLayout.LayoutParams(i15, i15, 17));
                                AbstractC3284h.m5897d(imageView2.getContext(), "getContext(...)");
                                imageView2.setImageDrawable(new C0269b3(this));
                                imageView2.setColorFilter(Color.parseColor("#ADC6FF"));
                                frameLayout2.addView(imageView2);
                            }
                            frameLayout2.setClickable(true);
                            frameLayout2.setFocusable(true);
                            frameLayout2.setOnClickListener(new ViewOnClickListenerC0252Y(frameLayout2, this, c0259z2, 6));
                        } else {
                            frameLayout2 = m643a(c0259z2.f1025b, iM645c, iMax, fM645c);
                        }
                        break;
                    case 96801:
                        linearLayout = linearLayout2;
                        i8 = iM6059p;
                        it = it2;
                        f = f4;
                        if (str2.equals("app")) {
                            frameLayout2 = m643a(c0259z2.f1025b, iM645c, iMax, fM645c);
                        } else {
                            frameLayout2 = m643a(c0259z2.f1025b, iM645c, iMax, fM645c);
                        }
                        break;
                    case 3565976:
                        linearLayout = linearLayout2;
                        it = it2;
                        f = f4;
                        if (str2.equals("tool")) {
                            String str4 = c0259z2.f1025b;
                            String str5 = c0259z2.f1027d;
                            frameLayout2 = new FrameLayout(this.f1097a);
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iM645c, iM645c);
                            layoutParams2.setMarginStart(iMax);
                            layoutParams2.setMarginEnd(iMax);
                            frameLayout2.setLayoutParams(layoutParams2);
                            GradientDrawable gradientDrawable2 = new GradientDrawable();
                            gradientDrawable2.setShape(0);
                            gradientDrawable2.setCornerRadius(fM645c);
                            i8 = iM6059p;
                            gradientDrawable2.setColor(Color.argb(35, 173, 198, 255));
                            frameLayout2.setBackground(gradientDrawable2);
                            Context context2 = frameLayout2.getContext();
                            AbstractC3284h.m5897d(context2, "getContext(...)");
                            Drawable drawableM655r = m655r(context2, str4, str5);
                            if (drawableM655r != null) {
                                ImageView imageView3 = new ImageView(frameLayout2.getContext());
                                imageView3.setImageDrawable(drawableM655r);
                                int i16 = (int) (f * 0.58f);
                                imageView3.setLayoutParams(new FrameLayout.LayoutParams(i16, i16, 17));
                                if (!AbstractC3284h.m5894a(str4, "CALMSCREEN_FILTER") && !AbstractC3284h.m5894a(str4, "LAUNCH_APP") && !AbstractC3284h.m5894a(str4, "LAUNCH_SHORTCUT")) {
                                    imageView3.setColorFilter(Color.parseColor("#ADC6FF"));
                                }
                                frameLayout2.addView(imageView3);
                            } else {
                                Integer numM624d = m624d(str4);
                                if (numM624d != null) {
                                    char[] chars2 = Character.toChars(numM624d.intValue());
                                    AbstractC3284h.m5897d(chars2, "toChars(...)");
                                    str = new String(chars2);
                                } else {
                                    str = null;
                                }
                                if (m648g() == null || str == null) {
                                    View view = new View(frameLayout2.getContext());
                                    int i17 = (int) (f * 0.55f);
                                    view.setLayoutParams(new FrameLayout.LayoutParams(i17, i17, 17));
                                    AbstractC3284h.m5897d(view.getContext(), "getContext(...)");
                                    view.setBackground(new C0274c3(this, str4));
                                    frameLayout2.addView(view);
                                } else {
                                    TextView textView2 = new TextView(frameLayout2.getContext());
                                    textView2.setText(str);
                                    textView2.setTypeface(m648g());
                                    textView2.setTextSize(0, f * 0.58f);
                                    textView2.setGravity(17);
                                    textView2.setTextColor(Color.parseColor("#ADC6FF"));
                                    textView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                                    frameLayout2.addView(textView2);
                                }
                            }
                            frameLayout2.setClickable(true);
                            frameLayout2.setFocusable(true);
                            frameLayout2.setOnClickListener(new ViewOnClickListenerC0254Y1(frameLayout2, this, str4, str5));
                        } else {
                            i8 = iM6059p;
                            frameLayout2 = m643a(c0259z2.f1025b, iM645c, iMax, fM645c);
                        }
                        break;
                    case 951526432:
                        if (str2.equals("contact")) {
                            String str6 = c0259z2.f1025b;
                            String str7 = c0259z2.f1026c;
                            frameLayout2 = new FrameLayout(this.f1097a);
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(iM645c, iM645c);
                            layoutParams3.setMarginStart(iMax);
                            layoutParams3.setMarginEnd(iMax);
                            frameLayout2.setLayoutParams(layoutParams3);
                            GradientDrawable gradientDrawable3 = new GradientDrawable();
                            it = it2;
                            gradientDrawable3.setShape(0);
                            gradientDrawable3.setCornerRadius(fM645c);
                            linearLayout = linearLayout2;
                            f = f4;
                            gradientDrawable3.setColor(Color.argb(35, 173, 198, 255));
                            frameLayout2.setBackground(gradientDrawable3);
                            TextView textView3 = new TextView(frameLayout2.getContext());
                            textView3.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                            String upperCase = AbstractC0437g.m1007D0(1, str7.length() == 0 ? str6 : str7).toUpperCase(Locale.ROOT);
                            AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
                            textView3.setText(upperCase);
                            textView3.setTextColor(Color.parseColor("#ADC6FF"));
                            textView3.setTextSize(13.0f);
                            textView3.setTypeface(Typeface.create("sans-serif-medium", 1));
                            frameLayout2.addView(textView3);
                            frameLayout2.setClickable(true);
                            frameLayout2.setFocusable(true);
                            frameLayout2.setOnClickListener(new ViewOnClickListenerC0120k(frameLayout2, 9, str6));
                            i8 = iM6059p;
                            break;
                        }
                    default:
                        linearLayout = linearLayout2;
                        i8 = iM6059p;
                        it = it2;
                        f = f4;
                        frameLayout2 = m643a(c0259z2.f1025b, iM645c, iMax, fM645c);
                        break;
                }
                if (frameLayout2 != null) {
                    arrayList.add(frameLayout2);
                }
            }
            it2 = it;
            f4 = f;
            linearLayout2 = linearLayout;
            iM6059p = i8;
        }
        ViewGroup viewGroup = linearLayout2;
        int i18 = iM6059p;
        boolean zM651j = m651j("taskbar_show_recents", true);
        int iM6059p2 = AbstractC3457a.m6059p(m653n(3, "taskbar_recent_count"), 1, 5);
        if (zM651j) {
            List list = this.f1101e;
            AbstractC3284h.m5897d(list, "recentPackages");
            synchronized (list) {
                try {
                    if (!setM646e.isEmpty()) {
                        List list2 = this.f1101e;
                        AbstractC3284h.m5897d(list2, "recentPackages");
                        AbstractC2355r.m4601M(list2, new C0128o(this, setM646e));
                    }
                    List list3 = this.f1101e;
                    AbstractC3284h.m5897d(list3, "recentPackages");
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : list3) {
                        String str8 = (String) obj3;
                        if (!setM4562h0.contains(str8)) {
                            AbstractC3284h.m5895b(str8);
                            if (!m629z(str8, setM646e)) {
                                arrayList4.add(obj3);
                            }
                        }
                    }
                    listM4558d0 = AbstractC2349l.m4558d0(iM6059p2, arrayList4);
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (String str9 : listM4558d0) {
                AbstractC3284h.m5895b(str9);
                Drawable drawableM631B = m631B(str9);
                if (drawableM631B == null) {
                    frameLayout = null;
                } else {
                    frameLayout = new FrameLayout(this.f1097a);
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iM645c, iM645c);
                    layoutParams4.setMarginStart(iMax);
                    layoutParams4.setMarginEnd(iMax);
                    frameLayout.setLayoutParams(layoutParams4);
                    ImageView imageView4 = new ImageView(frameLayout.getContext());
                    imageView4.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    imageView4.setImageDrawable(drawableM631B);
                    imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    imageView4.setOutlineProvider(new C0264a3(fM645c, 1));
                    imageView4.setClipToOutline(true);
                    frameLayout.addView(imageView4);
                    View view2 = new View(frameLayout.getContext());
                    int iM645c7 = m645c(5.0f);
                    view2.setLayoutParams(new FrameLayout.LayoutParams(iM645c7, iM645c7, 81));
                    GradientDrawable gradientDrawable4 = new GradientDrawable();
                    gradientDrawable4.setShape(1);
                    gradientDrawable4.setColor(Color.parseColor("#ADC6FF"));
                    view2.setBackground(gradientDrawable4);
                    frameLayout.addView(view2);
                    frameLayout.setClickable(true);
                    frameLayout.setFocusable(true);
                    frameLayout.setOnClickListener(new ViewOnClickListenerC0243V2(frameLayout, this, str9, 1));
                }
                if (frameLayout != null) {
                    arrayList.add(frameLayout);
                }
            }
        }
        if (arrayList.isEmpty()) {
            viewGroup.removeAllViews();
            LinearLayout linearLayout3 = this.f1105i;
            if (linearLayout3 != null) {
                i6 = 0;
                i7 = -2;
                linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(0, -2));
            } else {
                i6 = 0;
                i7 = -2;
            }
            if (c0248x != null) {
                c0248x.setLayoutParams(new LinearLayout.LayoutParams(i6, i7));
            }
            if (c0248x != null) {
                c0248x.setPageWidth(i6);
            }
            if (c0248x != null) {
                c0248x.setTotalPages(1);
            }
            if (c0248x != null) {
                c0248x.setCurrentPage(i6);
            }
            m642M(1, i6);
            return;
        }
        if (i18 <= 0 || i18 <= 0) {
            throw new IllegalArgumentException(AbstractC0025a.m46h(i18, "size ", " must be greater than zero.").toString());
        }
        int size2 = arrayList.size();
        ArrayList arrayList5 = new ArrayList((size2 / i18) + (size2 % i18 == 0 ? 0 : 1));
        int i19 = 0;
        while (i19 >= 0 && i19 < size2) {
            int i20 = size2 - i19;
            int i21 = i18;
            if (i21 <= i20) {
                i20 = i21;
            }
            ArrayList arrayList6 = new ArrayList(i20);
            for (int i22 = 0; i22 < i20; i22++) {
                arrayList6.add(arrayList.get(i22 + i19));
            }
            arrayList5.add(arrayList6);
            i19 += i21;
            i18 = i21;
        }
        int i23 = i18;
        int size3 = arrayList5.size();
        if (size3 <= 1) {
            int size4 = arrayList.size() * i12;
            LinearLayout linearLayout4 = this.f1105i;
            if (linearLayout4 != null) {
                i5 = -2;
                linearLayout4.setLayoutParams(new LinearLayout.LayoutParams(size4, -2));
            } else {
                i5 = -2;
            }
            if (c0248x != null) {
                c0248x.setLayoutParams(new LinearLayout.LayoutParams(size4, i5));
            }
            viewGroup.removeAllViews();
            LinearLayout linearLayout5 = new LinearLayout(this.f1097a);
            linearLayout5.setOrientation(0);
            linearLayout5.setGravity(17);
            linearLayout5.setLayoutParams(new LinearLayout.LayoutParams(i5, i5));
            int size5 = arrayList.size();
            int i24 = 0;
            while (i24 < size5) {
                Object obj4 = arrayList.get(i24);
                i24++;
                linearLayout5.addView((View) obj4);
            }
            viewGroup.addView(linearLayout5);
            if (c0248x != null) {
                c0248x.setPageWidth(size4);
            }
            if (c0248x != null) {
                c0248x.setTotalPages(1);
            }
            if (c0248x != null) {
                c0248x.setCurrentPage(0);
            }
            if (c0248x != null) {
                c0248x.scrollTo(0, 0);
            }
            m642M(1, 0);
            return;
        }
        int i25 = i23 * i12;
        LinearLayout linearLayout6 = this.f1105i;
        if (linearLayout6 != null) {
            i4 = -2;
            linearLayout6.setLayoutParams(new LinearLayout.LayoutParams(i25, -2));
        } else {
            i4 = -2;
        }
        if (c0248x != null) {
            c0248x.setLayoutParams(new LinearLayout.LayoutParams(i25, i4));
        }
        int iM6059p3 = z4 ? AbstractC3457a.m6059p(c0248x != null ? c0248x.getCurrentPage() : 0, 0, size3 - 1) : 0;
        viewGroup.removeAllViews();
        int size6 = arrayList5.size();
        int i26 = 0;
        while (i26 < size6) {
            Object obj5 = arrayList5.get(i26);
            i26++;
            LinearLayout linearLayout7 = new LinearLayout(this.f1097a);
            linearLayout7.setOrientation(0);
            linearLayout7.setGravity(17);
            linearLayout7.setLayoutParams(new LinearLayout.LayoutParams(i25, -2));
            Iterator it3 = ((List) obj5).iterator();
            while (it3.hasNext()) {
                linearLayout7.addView((View) it3.next());
            }
            viewGroup.addView(linearLayout7);
        }
        if (c0248x != null) {
            c0248x.setPageWidth(i25);
        }
        if (c0248x != null) {
            c0248x.setTotalPages(size3);
        }
        if (c0248x != null) {
            c0248x.setCurrentPage(iM6059p3);
        }
        if (c0248x != null) {
            c0248x.setOnPageSelected(new C0410c(size3, 2, this));
        }
        if (z4) {
            if (c0248x != null) {
                c0248x.post(new RunnableC0098Y(c0248x, iM6059p3, i25, 1));
            }
        } else if (c0248x != null) {
            c0248x.post(new RunnableC0104c(12, c0248x));
        }
        m642M(size3, iM6059p3);
    }

    /* JADX INFO: renamed from: G */
    public final C2239f m636G() {
        Rect rect;
        int i4 = Build.VERSION.SDK_INT;
        WindowManager windowManager = this.f1099c;
        if (i4 >= 30) {
            rect = windowManager.getCurrentWindowMetrics().getBounds();
        } else {
            rect = new Rect();
            windowManager.getDefaultDisplay().getRectSize(rect);
        }
        AbstractC3284h.m5895b(rect);
        return new C2239f(Integer.valueOf(rect.width()), Integer.valueOf(rect.height()));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021c  */
    /* JADX WARN: Code duplicated, block: B:16:0x005d  */
    /* JADX INFO: renamed from: H */
    public final void m637H() {
        int i4;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        View view;
        int i5;
        int i6;
        boolean z4 = this.f1114r;
        WindowManager windowManager = this.f1099c;
        Handler handler = this.f1100d;
        int i7 = 1;
        if (z4 && (view = this.f1102f) != null) {
            WindowManager.LayoutParams layoutParams = this.f1111o;
            if (layoutParams != null) {
                if (m651j("taskbar_auto_hide_keyboard", true)) {
                    TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                    if (AbstractC3457a.m6011F()) {
                        this.f1117u = true;
                        view.setVisibility(8);
                        view.setAlpha(0.0f);
                        view.setTranslationY(m645c(40.0f));
                        handler.postDelayed(new RunnableC0235T2(this, i7), 350L);
                        i5 = 0;
                    } else {
                        i5 = 0;
                        this.f1117u = false;
                        view.animate().cancel();
                        view.setAlpha(1.0f);
                        view.setTranslationY(0.0f);
                        view.setVisibility(0);
                    }
                } else {
                    i5 = 0;
                    this.f1117u = false;
                    view.animate().cancel();
                    view.setAlpha(1.0f);
                    view.setTranslationY(0.0f);
                    view.setVisibility(0);
                }
                int iM645c = m645c(AbstractC3457a.m6058o(m652l("taskbar_bottom_offset", 24.0f), 12.0f, 80.0f));
                int iM6059p = AbstractC3457a.m6059p((int) ((AbstractC3457a.m6058o(m652l("taskbar_opacity", 95.0f), 30.0f, 100.0f) / 100.0f) * 255), i5, 255);
                int iM645c2 = m645c(AbstractC3457a.m6058o(m652l("taskbar_icon_size", 30.0f), 26.0f, 34.0f));
                float fM645c = m645c(100.0f);
                LinearLayout linearLayout = this.f1103g;
                if (linearLayout != null) {
                    linearLayout.setScaleX(1.0f);
                }
                LinearLayout linearLayout2 = this.f1103g;
                if (linearLayout2 != null) {
                    linearLayout2.setScaleY(1.0f);
                }
                LinearLayout linearLayout3 = this.f1103g;
                Drawable background = linearLayout3 != null ? linearLayout3.getBackground() : null;
                GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadius(fM645c);
                    i6 = 20;
                    gradientDrawable.setColor(Color.argb(iM6059p, 20, 21, 28));
                } else {
                    i6 = 20;
                }
                LinearLayout linearLayout4 = this.f1103g;
                if (linearLayout4 != null) {
                    linearLayout4.setElevation(iM6059p < i6 ? 0.0f : m645c(12.0f));
                }
                FrameLayout frameLayout = this.f1108l;
                if (frameLayout != null) {
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iM645c2, iM645c2);
                    layoutParams2.setMarginEnd(m645c(8.0f));
                    frameLayout.setLayoutParams(layoutParams2);
                }
                FrameLayout frameLayout2 = this.f1108l;
                View childAt = frameLayout2 != null ? frameLayout2.getChildAt(0) : null;
                TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
                if (textView != null) {
                    textView.setTextSize(0, iM645c2 * 0.62f);
                }
                FrameLayout frameLayout3 = this.f1108l;
                View childAt2 = frameLayout3 != null ? frameLayout3.getChildAt(0) : null;
                ImageView imageView = childAt2 instanceof ImageView ? (ImageView) childAt2 : null;
                if (imageView != null) {
                    int i8 = (int) (iM645c2 * 0.6f);
                    imageView.setLayoutParams(new FrameLayout.LayoutParams(i8, i8, 17));
                }
                int i9 = (int) (iM645c2 * 0.82f);
                int iM645c3 = m645c(24.0f);
                if (i9 < iM645c3) {
                    i9 = iM645c3;
                }
                FrameLayout frameLayout4 = this.f1109m;
                if (frameLayout4 != null) {
                    frameLayout4.setLayoutParams(new LinearLayout.LayoutParams(i9, i9));
                }
                layoutParams.gravity = 81;
                layoutParams.x = 0;
                layoutParams.y = iM645c;
                LinearLayout linearLayout5 = this.f1103g;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(0);
                }
                m635F(true);
                try {
                    windowManager.updateViewLayout(view, layoutParams);
                } catch (Exception e2) {
                    AbstractC0025a.m54p("Failed to update taskbar layout: ", e2.getMessage(), "DroidLab.Taskbar", e2);
                }
            }
            FrameLayout frameLayout5 = this.f1102f;
            if (frameLayout5 != null) {
                frameLayout5.setVisibility(0);
            }
            LinearLayout linearLayout6 = this.f1103g;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(0);
            }
            LinearLayout linearLayout7 = this.f1103g;
            if (linearLayout7 != null) {
                linearLayout7.setAlpha(1.0f);
            }
            LinearLayout linearLayout8 = this.f1103g;
            if (linearLayout8 != null) {
                linearLayout8.setScaleX(1.0f);
            }
            LinearLayout linearLayout9 = this.f1103g;
            if (linearLayout9 != null) {
                linearLayout9.setScaleY(1.0f);
            }
            LinearLayout linearLayout10 = this.f1103g;
            if (linearLayout10 != null) {
                linearLayout10.setTranslationY(0.0f);
                return;
            }
            return;
        }
        int iM645c4 = m645c(AbstractC3457a.m6058o(m652l("taskbar_bottom_offset", 24.0f), 12.0f, 80.0f));
        WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(-2, -2, 2038, 520, -3);
        layoutParams3.gravity = 81;
        layoutParams3.x = 0;
        layoutParams3.y = iM645c4;
        this.f1111o = layoutParams3;
        Context context = this.f1097a;
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        this.f1102f = frameLayout6;
        if (m651j("taskbar_auto_hide_keyboard", true)) {
            TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
            if (AbstractC3457a.m6011F()) {
                this.f1117u = true;
                frameLayout6.setVisibility(8);
                frameLayout6.setAlpha(0.0f);
                frameLayout6.setTranslationY(m645c(40.0f));
                handler.postDelayed(new RunnableC0235T2(this, 7), 350L);
                i4 = 0;
            } else {
                i4 = 0;
                this.f1117u = false;
                frameLayout6.setAlpha(1.0f);
                frameLayout6.setTranslationY(0.0f);
            }
        } else {
            i4 = 0;
            this.f1117u = false;
            frameLayout6.setAlpha(1.0f);
            frameLayout6.setTranslationY(0.0f);
        }
        int iM6059p2 = AbstractC3457a.m6059p((int) ((AbstractC3457a.m6058o(m652l("taskbar_opacity", 95.0f), 30.0f, 100.0f) / 100.0f) * 255), i4, 255);
        int iM645c5 = m645c(AbstractC3457a.m6058o(m652l("taskbar_icon_size", 30.0f), 26.0f, 34.0f));
        float fM645c2 = m645c(100.0f);
        LinearLayout linearLayoutM43e = AbstractC0025a.m43e(context, i4, 16);
        linearLayoutM43e.setPadding(m645c(12.0f), m645c(8.0f), m645c(12.0f), m645c(8.0f));
        linearLayoutM43e.setScaleX(1.0f);
        linearLayoutM43e.setScaleY(1.0f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(i4);
        gradientDrawable2.setCornerRadius(fM645c2);
        gradientDrawable2.setColor(Color.argb(iM6059p2, 20, 21, 28));
        linearLayoutM43e.setBackground(gradientDrawable2);
        linearLayoutM43e.setElevation(iM6059p2 < 20 ? 0.0f : m645c(12.0f));
        linearLayoutM43e.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        this.f1103g = linearLayoutM43e;
        FrameLayout frameLayout7 = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iM645c5, iM645c5);
        layoutParams4.setMarginEnd(m645c(8.0f));
        frameLayout7.setLayoutParams(layoutParams4);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(1);
        gradientDrawable3.setColor(Color.argb(25, 173, 198, 255));
        frameLayout7.setBackground(gradientDrawable3);
        char[] chars = Character.toChars(983357);
        AbstractC3284h.m5897d(chars, "toChars(...)");
        String str = new String(chars);
        if (m648g() != null) {
            TextView textView2 = new TextView(frameLayout7.getContext());
            textView2.setTypeface(m648g());
            textView2.setText(str);
            textView2.setTextSize(0, iM645c5 * 0.62f);
            textView2.setGravity(17);
            textView2.setTextColor(Color.parseColor("#ADC6FF"));
            textView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout7.addView(textView2);
        } else {
            ImageView imageView2 = new ImageView(frameLayout7.getContext());
            int i10 = (int) (iM645c5 * 0.6f);
            imageView2.setLayoutParams(new FrameLayout.LayoutParams(i10, i10, 17));
            int identifier = imageView2.getContext().getResources().getIdentifier("ic_search", "drawable", imageView2.getContext().getPackageName());
            if (identifier == 0) {
                identifier = R.drawable.ic_menu_search;
            }
            imageView2.setImageResource(identifier);
            imageView2.setColorFilter(Color.parseColor("#ADC6FF"));
            frameLayout7.addView(imageView2);
        }
        int i11 = 1;
        frameLayout7.setClickable(true);
        frameLayout7.setFocusable(true);
        frameLayout7.setOnClickListener(new ViewOnClickListenerC0239U2(frameLayout7, this, i11));
        this.f1108l = frameLayout7;
        linearLayoutM43e.addView(frameLayout7);
        View view2 = new View(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(m645c(1.0f), m645c(20.0f));
        layoutParams5.setMarginEnd(m645c(8.0f));
        view2.setLayoutParams(layoutParams5);
        view2.setBackgroundColor(Color.argb(30, 255, 255, 255));
        linearLayoutM43e.addView(view2);
        LinearLayout linearLayout11 = new LinearLayout(context);
        linearLayout11.setOrientation(1);
        linearLayout11.setGravity(1);
        this.f1105i = linearLayout11;
        AbstractC3284h.m5898e(context, "context");
        C0248X c0248x = new C0248X(context);
        c0248x.f962j = 1;
        c0248x.setHorizontalScrollBarEnabled(false);
        c0248x.setOverScrollMode(1);
        c0248x.setClipChildren(false);
        c0248x.setClipToPadding(false);
        c0248x.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f1106j = c0248x;
        LinearLayout linearLayoutM43e2 = AbstractC0025a.m43e(context, 0, 16);
        this.f1104h = linearLayoutM43e2;
        c0248x.addView(linearLayoutM43e2);
        linearLayout11.addView(c0248x);
        LinearLayout linearLayout12 = new LinearLayout(context);
        linearLayout12.setOrientation(0);
        linearLayout12.setGravity(17);
        linearLayout12.setPadding(0, m645c(3.0f), 0, 0);
        linearLayout12.setVisibility(8);
        this.f1107k = linearLayout12;
        linearLayout11.addView(linearLayout12);
        linearLayoutM43e.addView(linearLayout11);
        View view3 = new View(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(m645c(1.0f), m645c(20.0f));
        layoutParams6.setMarginStart(m645c(8.0f));
        layoutParams6.setMarginEnd(m645c(8.0f));
        view3.setLayoutParams(layoutParams6);
        view3.setBackgroundColor(Color.argb(30, 255, 255, 255));
        linearLayoutM43e.addView(view3);
        int i12 = (int) (iM645c5 * 0.82f);
        int iM645c6 = m645c(24.0f);
        if (i12 < iM645c6) {
            i12 = iM645c6;
        }
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setLayoutParams(new LinearLayout.LayoutParams(i12, i12));
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(1);
        gradientDrawable4.setColor(Color.argb(20, 255, 255, 255));
        frameLayout8.setBackground(gradientDrawable4);
        View view4 = new View(frameLayout8.getContext());
        view4.setLayoutParams(new FrameLayout.LayoutParams(m645c(14.0f), m645c(14.0f), 17));
        AbstractC3284h.m5897d(view4.getContext(), "getContext(...)");
        view4.setBackground(new C0184G2(this));
        frameLayout8.addView(view4);
        frameLayout8.setClickable(true);
        frameLayout8.setFocusable(true);
        frameLayout8.setOnClickListener(new ViewOnClickListenerC0239U2(frameLayout8, this, 2));
        this.f1109m = frameLayout8;
        linearLayoutM43e.addView(frameLayout8);
        frameLayout6.addView(linearLayoutM43e);
        m635F(false);
        try {
            windowManager.addView(frameLayout6, layoutParams3);
            this.f1114r = true;
            LinearLayout linearLayout13 = this.f1103g;
            if (linearLayout13 != null) {
                linearLayout13.setScaleX(0.5f);
            }
            LinearLayout linearLayout14 = this.f1103g;
            if (linearLayout14 != null) {
                linearLayout14.setScaleY(0.5f);
            }
            LinearLayout linearLayout15 = this.f1103g;
            if (linearLayout15 != null) {
                linearLayout15.setAlpha(0.0f);
            }
            LinearLayout linearLayout16 = this.f1103g;
            if (linearLayout16 != null && (viewPropertyAnimatorAnimate = linearLayout16.animate()) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorScaleY.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(220L)) != null && (interpolator = duration.setInterpolator(new OvershootInterpolator(1.1f))) != null) {
                interpolator.start();
            }
            Log.d("DroidLab.Taskbar", "Taskbar dock overlay successfully attached");
        } catch (Exception e4) {
            AbstractC0025a.m54p("Failed to attach taskbar overlay: ", e4.getMessage(), "DroidLab.Taskbar", e4);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m638I() {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        if (m662y()) {
            Context context = this.f1097a;
            if (Settings.canDrawOverlays(context)) {
                if (!m661x()) {
                    m658u();
                    return;
                }
                FrameLayout frameLayout = this.f1110n;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                    frameLayout.setAlpha(1.0f);
                    frameLayout.setScaleX(1.0f);
                    frameLayout.setScaleY(1.0f);
                    frameLayout.setClickable(true);
                    return;
                }
                int iM645c = m645c(55.0f);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setElevation(m645c(10.0f));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(Color.parseColor("#1C1E24"));
                gradientDrawable.setCornerRadius(m645c(24.0f));
                frameLayout2.setBackground(gradientDrawable);
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(com.lightsourcelabs.droidlab.R.drawable.ic_taskbar_pill);
                imageView.setColorFilter(Color.parseColor("#ADC6FF"));
                imageView.setPadding(m645c(13.0f), m645c(13.0f), m645c(13.0f), m645c(13.0f));
                frameLayout2.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                frameLayout2.setOnClickListener(new ViewOnClickListenerC0239U2(frameLayout2, this, 0));
                C2239f c2239fM636G = m636G();
                boolean zM651j = m651j("taskbar_floating_button_left", false);
                float fM6058o = AbstractC3457a.m6058o(m652l("taskbar_floating_button_y", 0.75f), 0.0f, 1.0f);
                int i4 = Build.VERSION.SDK_INT;
                WindowManager windowManager = this.f1099c;
                if (i4 < 30 || (dimensionPixelSize = windowManager.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars()).top) <= 0) {
                    int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
                    dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : m645c(24.0f);
                }
                if (i4 < 30 || (dimensionPixelSize2 = windowManager.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars()).bottom) <= 0) {
                    int identifier2 = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                    dimensionPixelSize2 = identifier2 > 0 ? context.getResources().getDimensionPixelSize(identifier2) : m645c(48.0f);
                }
                int iIntValue = ((Number) c2239fM636G.f7683i).intValue() - iM645c;
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                int iIntValue2 = (((Number) c2239fM636G.f7684j).intValue() - dimensionPixelSize2) - iM645c;
                int i5 = iIntValue2 < dimensionPixelSize ? dimensionPixelSize : iIntValue2;
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(iM645c, iM645c, 2038, 524552, -3);
                layoutParams.gravity = 8388659;
                layoutParams.x = zM651j ? 0 : iIntValue;
                layoutParams.y = (int) ((fM6058o * (i5 - dimensionPixelSize)) + dimensionPixelSize);
                if (i4 >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                frameLayout2.setOnTouchListener(new ViewOnTouchListenerC0266b0(new C3292p(), new C3292p(), new C3293q(), layoutParams, new C3293q(), new C3291o(), this, iIntValue, dimensionPixelSize, i5, frameLayout2, 1));
                m658u();
                try {
                    windowManager.addView(frameLayout2, layoutParams);
                    this.f1110n = frameLayout2;
                    frameLayout2.setScaleX(0.0f);
                    frameLayout2.setScaleY(0.0f);
                    frameLayout2.setAlpha(0.0f);
                    frameLayout2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(220L).setInterpolator(new OvershootInterpolator(1.2f)).start();
                    Log.d("DroidLab.Taskbar", "Taskbar minimized floating button displayed and ready for interaction.");
                    return;
                } catch (Exception e2) {
                    AbstractC0025a.m54p("Error displaying Taskbar minimized floating button: ", e2.getMessage(), "DroidLab.Taskbar", e2);
                    return;
                }
            }
        }
        m656s();
    }

    /* JADX INFO: renamed from: J */
    public final void m639J() {
        if (!m662y() || !Settings.canDrawOverlays(this.f1097a)) {
            m656s();
        } else {
            this.f1100d.post(new RunnableC0235T2(this, 9));
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m640K(FrameLayout frameLayout, WindowManager.LayoutParams layoutParams, int i4, int i5, int i6) {
        if ((layoutParams.width / 2) + layoutParams.x < ((Number) m636G().f7683i).intValue() / 2) {
            i4 = 0;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(layoutParams.x, i4);
        valueAnimatorOfInt.setDuration(180L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new C0280e(layoutParams, this, frameLayout, 4));
        valueAnimatorOfInt.start();
        float f = i6 > i5 ? (layoutParams.y - i5) / (i6 - i5) : 0.0f;
        boolean z4 = i4 == 0;
        m650i().edit().putBoolean("feature_config_taskbar_floating_button_left", z4).putFloat("feature_config_taskbar_floating_button_y", AbstractC3457a.m6058o(f, 0.0f, 1.0f)).apply();
        m647f().edit().putBoolean("flutter.feature_config_taskbar_floating_button_left", z4).putFloat("flutter.feature_config_taskbar_floating_button_y", AbstractC3457a.m6058o(f, 0.0f, 1.0f)).apply();
    }

    /* JADX INFO: renamed from: L */
    public final void m641L(boolean z4) {
        if (m651j("taskbar_auto_hide_keyboard", true)) {
            this.f1100d.post(new RunnableC0215O1(this, z4, 2));
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m642M(int i4, int i5) {
        LinearLayout linearLayout = this.f1107k;
        if (linearLayout == null) {
            return;
        }
        if (i4 <= 1) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        linearLayout.removeAllViews();
        final int i6 = 0;
        while (i6 < i4) {
            boolean z4 = i6 == i5;
            final View view = new View(this.f1097a);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(m645c(z4 ? 12.0f : 4.0f), m645c(3.0f));
            layoutParams.setMarginStart(m645c(2.0f));
            layoutParams.setMarginEnd(m645c(2.0f));
            view.setLayoutParams(layoutParams);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(m645c(2.0f));
            gradientDrawable.setColor(z4 ? Color.parseColor("#ADC6FF") : Color.argb(80, 255, 255, 255));
            view.setBackground(gradientDrawable);
            view.setClickable(true);
            view.setFocusable(true);
            view.setOnClickListener(new View.OnClickListener() { // from class: D2.X2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C0279d3 c0279d3 = this.f1001i;
                    C0248X c0248x = c0279d3.f1106j;
                    int i7 = i6;
                    if (c0248x == null || c0248x.getCurrentPage() != i7) {
                        Context context = view.getContext();
                        AbstractC3284h.m5897d(context, "getContext(...)");
                        AbstractC1312d.m2360F(context);
                        C0248X c0248x2 = c0279d3.f1106j;
                        if (c0248x2 != null) {
                            c0248x2.m605a(i7);
                        }
                    }
                }
            });
            linearLayout.addView(view);
            i6++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final FrameLayout m643a(final String str, int i4, int i5, float f) {
        Drawable drawableM631B = m631B(str);
        if (drawableM631B == null) {
            return null;
        }
        final FrameLayout frameLayout = new FrameLayout(this.f1097a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i4);
        layoutParams.setMarginStart(i5);
        layoutParams.setMarginEnd(i5);
        frameLayout.setLayoutParams(layoutParams);
        ImageView imageView = new ImageView(frameLayout.getContext());
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        imageView.setImageDrawable(drawableM631B);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setOutlineProvider(new C0264a3(f, 0));
        imageView.setClipToOutline(true);
        frameLayout.addView(imageView);
        frameLayout.setClickable(true);
        frameLayout.setFocusable(true);
        frameLayout.setOnClickListener(new ViewOnClickListenerC0243V2(frameLayout, this, str, 0));
        frameLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: D2.W2
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                String str2 = str;
                FrameLayout frameLayout2 = frameLayout;
                Context context = frameLayout2.getContext();
                AbstractC3284h.m5897d(context, "getContext(...)");
                AbstractC1312d.m2360F(context);
                try {
                    Context context2 = frameLayout2.getContext();
                    AbstractC3284h.m5897d(context2, "getContext(...)");
                    AbstractC0388i.m908G(context2, str2, false, true);
                    return true;
                } catch (Throwable unused) {
                    this.m630A(str2);
                    return true;
                }
            }
        });
        return frameLayout;
    }

    /* JADX INFO: renamed from: b */
    public final void m644b(boolean z4) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        C0318l2 c0318l2 = this.f1112p;
        if (c0318l2 == null || this.f1113q) {
            return;
        }
        WindowManager windowManager = this.f1099c;
        if (!z4) {
            try {
                windowManager.removeView(c0318l2);
            } catch (Exception unused) {
            }
            this.f1112p = null;
            this.f1113q = false;
            return;
        }
        this.f1113q = true;
        View viewFindViewWithTag = c0318l2.findViewWithTag("popover_scrim");
        View viewFindViewWithTag2 = c0318l2.findViewWithTag("popover_card");
        if (viewFindViewWithTag != null && (viewPropertyAnimatorAnimate = viewFindViewWithTag.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(150L)) != null) {
            duration.start();
        }
        if (viewFindViewWithTag2 != null) {
            viewFindViewWithTag2.animate().scaleX(0.88f).scaleY(0.88f).alpha(0.0f).setDuration(180L).withEndAction(new RunnableC0095V(this, 18, c0318l2)).start();
            return;
        }
        try {
            windowManager.removeView(c0318l2);
        } catch (Exception unused2) {
        }
        this.f1112p = null;
        this.f1113q = false;
    }

    /* JADX INFO: renamed from: c */
    public final int m645c(float f) {
        return (int) TypedValue.applyDimension(1, f, this.f1097a.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: e */
    public final Set m646e() {
        String string;
        String strM654p = m654p("taskbar_excluded_apps", "");
        if (strM654p == null || (string = AbstractC0437g.m1008E0(strM654p).toString()) == null) {
            string = "";
        }
        if (string.length() == 0 || string.equals("[]")) {
            return C2359v.f8138i;
        }
        HashSet hashSet = new HashSet();
        if (AbstractC0444n.m1036d0(string, "[", false)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    String strOptString = jSONArray.optString(i4, "");
                    AbstractC3284h.m5897d(strOptString, "optString(...)");
                    String string2 = AbstractC0437g.m1008E0(strOptString).toString();
                    if (string2.length() > 0) {
                        hashSet.add(string2);
                    }
                }
            } catch (Exception unused) {
            }
        } else {
            Iterator it = AbstractC0437g.m1026y0(string, new String[]{","}, 6).iterator();
            while (it.hasNext()) {
                String string3 = AbstractC0437g.m1008E0((String) it.next()).toString();
                if (string3.length() > 0) {
                    hashSet.add(string3);
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: f */
    public final SharedPreferences m647f() {
        SharedPreferences sharedPreferences = this.f1097a.getSharedPreferences("FlutterSharedPreferences", 0);
        AbstractC3284h.m5897d(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: g */
    public final Typeface m648g() {
        return (Typeface) this.f1118v.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final List m649h() {
        ArrayList arrayList;
        String strM654p = m654p("taskbar_pinned_items", null);
        int i4 = 0;
        if (strM654p != null && !AbstractC0437g.m1019r0(strM654p)) {
            try {
                JSONArray jSONArray = new JSONArray(strM654p);
                ArrayList arrayList2 = new ArrayList();
                int length = jSONArray.length();
                for (int i5 = 0; i5 < length; i5++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i5);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("type", "app");
                        String strOptString2 = jSONObjectOptJSONObject.optString("value", "");
                        String strOptString3 = jSONObjectOptJSONObject.optString("label", "");
                        String strOptString4 = jSONObjectOptJSONObject.optString("extra", "");
                        AbstractC3284h.m5895b(strOptString2);
                        if (strOptString2.length() > 0) {
                            AbstractC3284h.m5895b(strOptString);
                            AbstractC3284h.m5895b(strOptString3);
                            AbstractC3284h.m5895b(strOptString4);
                            arrayList2.add(new C0259Z2(strOptString, strOptString2, strOptString3, strOptString4));
                        }
                    } else {
                        String strOptString5 = jSONArray.optString(i5, "");
                        AbstractC3284h.m5895b(strOptString5);
                        if (strOptString5.length() > 0) {
                            arrayList2.add(new C0259Z2("app", strOptString5, strOptString5, ""));
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2;
                }
            } catch (Exception e2) {
                AbstractC0025a.m60v("Error parsing taskbar_pinned_items: ", e2.getMessage(), "DroidLab.Taskbar");
            }
        }
        String strM654p2 = m654p("taskbar_pinned_apps", null);
        if (strM654p2 == null) {
            return C2357t.f8136i;
        }
        try {
            JSONArray jSONArray2 = new JSONArray(strM654p2);
            arrayList = new ArrayList();
            int length2 = jSONArray2.length();
            for (int i6 = 0; i6 < length2; i6++) {
                String string = jSONArray2.getString(i6);
                AbstractC3284h.m5895b(string);
                if (string.length() > 0) {
                    arrayList.add(new C0259Z2("app", string, string, ""));
                }
            }
        } catch (Throwable unused) {
            List listM1026y0 = AbstractC0437g.m1026y0(strM654p2, new String[]{","}, 6);
            ArrayList arrayList3 = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
            Iterator it = listM1026y0.iterator();
            while (it.hasNext()) {
                arrayList3.add(AbstractC0437g.m1008E0((String) it.next()).toString());
            }
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList3.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList3.get(i7);
                i7++;
                if (((String) obj).length() > 0) {
                    arrayList4.add(obj);
                }
            }
            arrayList = new ArrayList(AbstractC2351n.m4598J(arrayList4));
            int size2 = arrayList4.size();
            while (i4 < size2) {
                Object obj2 = arrayList4.get(i4);
                i4++;
                String str = (String) obj2;
                arrayList.add(new C0259Z2("app", str, str, ""));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final SharedPreferences m650i() {
        SharedPreferences sharedPreferences = this.f1097a.getSharedPreferences("droidlab_prefs", 0);
        AbstractC3284h.m5897d(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m651j(String str, boolean z4) {
        SharedPreferences sharedPreferencesM650i = m650i();
        SharedPreferences sharedPreferencesM647f = m647f();
        Boolean boolM625k = m625k(sharedPreferencesM650i, "feature_config_".concat(str));
        if (boolM625k != null) {
            return boolM625k.booleanValue();
        }
        Boolean boolM625k2 = m625k(sharedPreferencesM650i, "feature_".concat(str));
        if (boolM625k2 != null) {
            return boolM625k2.booleanValue();
        }
        Boolean boolM625k3 = m625k(sharedPreferencesM650i, str);
        if (boolM625k3 != null) {
            return boolM625k3.booleanValue();
        }
        Boolean boolM625k4 = m625k(sharedPreferencesM647f, "flutter.feature_config_".concat(str));
        if (boolM625k4 != null) {
            return boolM625k4.booleanValue();
        }
        Boolean boolM625k5 = m625k(sharedPreferencesM647f, "flutter.feature_".concat(str));
        if (boolM625k5 != null) {
            return boolM625k5.booleanValue();
        }
        Boolean boolM625k6 = m625k(sharedPreferencesM647f, "flutter.".concat(str));
        return boolM625k6 != null ? boolM625k6.booleanValue() : z4;
    }

    /* JADX INFO: renamed from: l */
    public final float m652l(String str, float f) {
        SharedPreferences sharedPreferencesM650i = m650i();
        SharedPreferences sharedPreferencesM647f = m647f();
        Float fM626m = m626m(sharedPreferencesM650i, "feature_config_".concat(str));
        if (fM626m != null) {
            return fM626m.floatValue();
        }
        Float fM626m2 = m626m(sharedPreferencesM650i, str);
        if (fM626m2 != null) {
            return fM626m2.floatValue();
        }
        Float fM626m3 = m626m(sharedPreferencesM647f, "flutter.feature_config_".concat(str));
        if (fM626m3 != null) {
            return fM626m3.floatValue();
        }
        Float fM626m4 = m626m(sharedPreferencesM647f, "flutter.".concat(str));
        return fM626m4 != null ? fM626m4.floatValue() : f;
    }

    /* JADX INFO: renamed from: n */
    public final int m653n(int i4, String str) {
        SharedPreferences sharedPreferencesM650i = m650i();
        SharedPreferences sharedPreferencesM647f = m647f();
        Integer numM627o = m627o(sharedPreferencesM650i, "feature_config_".concat(str));
        if (numM627o != null) {
            return numM627o.intValue();
        }
        Integer numM627o2 = m627o(sharedPreferencesM650i, str);
        if (numM627o2 != null) {
            return numM627o2.intValue();
        }
        Integer numM627o3 = m627o(sharedPreferencesM647f, "flutter.feature_config_".concat(str));
        if (numM627o3 != null) {
            return numM627o3.intValue();
        }
        Integer numM627o4 = m627o(sharedPreferencesM647f, "flutter.".concat(str));
        return numM627o4 != null ? numM627o4.intValue() : i4;
    }

    /* JADX INFO: renamed from: p */
    public final String m654p(String str, String str2) {
        SharedPreferences sharedPreferencesM650i = m650i();
        SharedPreferences sharedPreferencesM647f = m647f();
        String strM628q = m628q(sharedPreferencesM650i, "feature_config_".concat(str));
        if (strM628q != null) {
            return strM628q;
        }
        String strM628q2 = m628q(sharedPreferencesM650i, str);
        if (strM628q2 != null || (strM628q2 = m628q(sharedPreferencesM647f, "flutter.feature_config_".concat(str))) != null) {
            return strM628q2;
        }
        String strM628q3 = m628q(sharedPreferencesM647f, "flutter.".concat(str));
        return strM628q3 == null ? str2 : strM628q3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:190:0x02af  */
    /* JADX WARN: Code duplicated, block: B:191:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x013d  */
    /* JADX WARN: Code duplicated, block: B:84:0x014a  */
    /* JADX INFO: renamed from: r */
    public final Drawable m655r(Context context, String str, String str2) {
        InputStream inputStreamOpen;
        String strM654p = m654p("taskbar_icon_pack", "");
        String str3 = strM654p != null ? strM654p : "";
        try {
            if (AbstractC3284h.m5894a(str, "CALMSCREEN_FILTER")) {
                try {
                    inputStreamOpen = context.getAssets().open("flutter_assets/assets/calmscreen_logo.png");
                } catch (Exception unused) {
                    inputStreamOpen = context.getAssets().open("assets/calmscreen_logo.png");
                }
                AbstractC3284h.m5895b(inputStreamOpen);
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                inputStreamOpen.close();
                if (bitmapDecodeStream != null) {
                    return new BitmapDrawable(context.getResources(), bitmapDecodeStream);
                }
            } else {
                if (AbstractC3284h.m5894a(str, "LAUNCH_APP") && str2.length() > 0) {
                    return str3.length() > 0 ? C0346r1.f1742d.m4369x(context).m838c(str2, str3) : context.getPackageManager().getApplicationIcon(str2);
                }
                if (AbstractC3284h.m5894a(str, "LAUNCH_SHORTCUT") && str2.length() > 0) {
                    if (AbstractC0437g.m1009h0(str2, "|", false)) {
                        str2 = (String) AbstractC0437g.m1026y0(str2, new String[]{"|"}, 2).get(1);
                    }
                    Intent uri = Intent.parseUri(str2, 1);
                    String packageName = uri.getPackage();
                    if (packageName == null) {
                        ComponentName component = uri.getComponent();
                        packageName = component != null ? component.getPackageName() : null;
                    }
                    if (packageName != null) {
                        return str3.length() > 0 ? C0346r1.f1742d.m4369x(context).m838c(packageName, str3) : context.getPackageManager().getApplicationIcon(packageName);
                    }
                }
            }
        } catch (Exception unused2) {
        }
        String str4 = "ic_prev";
        switch (str.hashCode()) {
            case -2031188609:
                if (!str.equals("TOGGLE_TOUCHPAD")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_touchpad_pill";
                }
                break;
            case -1877875145:
                if (!str.equals("SWIPE_DOWN_OR_NEXT")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_chevron_down";
                }
                break;
            case -1840644466:
                if (!str.equals("MEDIA_NEXT")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_next";
                }
                break;
            case -1840572978:
                if (!str.equals("MEDIA_PREV")) {
                    str4 = "ic_settings";
                }
                break;
            case -1703471444:
                if (!str.equals("CALMSCREEN_FILTER")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_calmscreen";
                }
                break;
            case -1658244879:
                if (!str.equals("TOGGLE_FLASHLIGHT")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_flashlight";
                }
                break;
            case -1572859090:
                if (!str.equals("TRIGGER_BACK")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_back";
                }
                break;
            case -1572666586:
                if (!str.equals("TRIGGER_HOME")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_home";
                }
                break;
            case -1558931222:
                str.equals("OPEN_QUICK_SETTINGS");
                str4 = "ic_settings";
                break;
            case -1251966967:
                if (!str.equals("TOGGLE_ROTATION")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_rotate";
                }
                break;
            case -1233034397:
                if (!str.equals("TOGGLE_BLUETOOTH")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_bluetooth";
                }
                break;
            case -1106567887:
                if (!str.equals("LAUNCH_CAMERA")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_camera";
                }
                break;
            case -984299096:
                if (!str.equals("MINIMIZE_FLOAT_WIDGET")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_minimize";
                }
                break;
            case -721900657:
                if (!str.equals("TRIGGER_CLIPBOARD")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_clipboard_floating";
                }
                break;
            case -514089029:
                if (!str.equals("TRIGGER_TOUCHPAD")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_touchpad_pill";
                }
                break;
            case -438784096:
                if (!str.equals("TOGGLE_SILENT")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_mute";
                }
                break;
            case -366076529:
                if (!str.equals("TOGGLE_DND")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_dnd";
                }
                break;
            case -68272634:
                if (!str.equals("SWIPE_TO_TOP_OR_PREV")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_chevron_up";
                }
                break;
            case -41460915:
                if (!str.equals("TRIGGER_SPOTLIGHT")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_search";
                }
                break;
            case 2511358:
                if (!str.equals("REDO")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_redo";
                }
                break;
            case 2609380:
                if (!str.equals("UNDO")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_undo";
                }
                break;
            case 67303276:
                if (!str.equals("OPEN_MAPS")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_maps";
                }
                break;
            case 106487296:
                if (!str.equals("LOCK_SCREEN")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_lock";
                }
                break;
            case 227102750:
                if (!str.equals("TAKE_SCREENSHOT")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_screenshot";
                }
                break;
            case 241236070:
                if (!str.equals("MEDIA_PLAY_PAUSE")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_play_pause";
                }
                break;
            case 335962614:
                if (!str.equals("TOGGLE_AUTO_BRIGHTNESS")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_brightness";
                }
                break;
            case 565305185:
                if (!str.equals("OPEN_RECENT_APPS")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_recents";
                }
                break;
            case 658343392:
                if (!str.equals("VOLUME_UP")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_vol_up";
                }
                break;
            case 781672854:
                if (!str.equals("MEDIA_REWIND")) {
                    str4 = "ic_settings";
                }
                break;
            case 978991402:
                if (!str.equals("MEDIA_FORWARD")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_next";
                }
                break;
            case 1011192647:
                if (!str.equals("TOGGLE_VIBRATION")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_mute";
                }
                break;
            case 1164861628:
                if (!str.equals("TOGGLE_MOBILE_DATA")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_data";
                }
                break;
            case 1270909727:
                if (!str.equals("CALL_CONTACT")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_phone";
                }
                break;
            case 1307302567:
                if (!str.equals("VOLUME_DOWN")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_vol_down";
                }
                break;
            case 1334167305:
                if (!str.equals("OPEN_ASSISTANT")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_assistant";
                }
                break;
            case 1537090848:
                if (!str.equals("TOGGLE_WIFI")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_wifi";
                }
                break;
            case 1894100785:
                if (!str.equals("TOGGLE_OUTDOOR_MODE")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_brightness";
                }
                break;
            case 2038741987:
                if (!str.equals("EXPAND_NOTIFICATIONS")) {
                    str4 = "ic_settings";
                } else {
                    str4 = "ic_notifications";
                }
                break;
            default:
                str4 = "ic_settings";
                break;
        }
        int identifier = context.getResources().getIdentifier(str4, "drawable", context.getPackageName());
        if (identifier != 0) {
            return AbstractC1259a.m2254b(context, identifier);
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final void m656s() {
        this.f1100d.post(new RunnableC0235T2(this, 5));
    }

    /* JADX INFO: renamed from: t */
    public final void m657t() {
        FrameLayout frameLayout;
        WindowManager windowManager = this.f1099c;
        if (!this.f1114r || (frameLayout = this.f1102f) == null) {
            return;
        }
        try {
            try {
                windowManager.removeViewImmediate(frameLayout);
            } catch (Exception unused) {
                windowManager.removeView(this.f1102f);
            }
        } catch (Exception unused2) {
        }
        this.f1114r = false;
        this.f1102f = null;
        this.f1103g = null;
        this.f1104h = null;
        this.f1105i = null;
        this.f1106j = null;
        this.f1107k = null;
        this.f1108l = null;
        this.f1109m = null;
    }

    /* JADX INFO: renamed from: u */
    public final void m658u() {
        WindowManager windowManager = this.f1099c;
        FrameLayout frameLayout = this.f1110n;
        if (frameLayout != null) {
            try {
                try {
                    frameLayout.animate().cancel();
                    frameLayout.clearAnimation();
                    windowManager.removeViewImmediate(frameLayout);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                windowManager.removeView(frameLayout);
            }
            this.f1110n = null;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m659v() {
        this.f1100d.post(new RunnableC0235T2(this, 6));
    }

    /* JADX INFO: renamed from: w */
    public final boolean m660w() {
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        return this.f1114r && (frameLayout = this.f1102f) != null && frameLayout.getVisibility() == 0 && (linearLayout = this.f1103g) != null && linearLayout.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m661x() {
        return m651j("taskbar_floating_button", false);
    }

    /* JADX INFO: renamed from: y */
    public final boolean m662y() {
        SharedPreferences sharedPreferencesM650i = m650i();
        SharedPreferences sharedPreferencesM647f = m647f();
        return m651j("service_active", false) || m651j("master_active", false) || sharedPreferencesM650i.getBoolean("service_active", false) || sharedPreferencesM650i.getBoolean("master_active", false) || sharedPreferencesM647f.getBoolean("flutter.service_active", false) || sharedPreferencesM647f.getBoolean("flutter.master_active", false) || GestureDetectionService.f6738R0 != null;
    }
}
