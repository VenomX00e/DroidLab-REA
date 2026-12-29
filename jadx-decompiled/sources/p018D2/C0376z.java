package p018D2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import p005B.AbstractC0025a;
import p013C2.C0126n;
import p013C2.RunnableC0088N;
import p013C2.RunnableC0108e;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0443m;
import p024E3.AbstractC0444n;
import p146h2.C2148g;
import p152i3.C2243j;
import p156j3.AbstractC2349l;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0376z {

    /* JADX INFO: renamed from: r */
    public static final C2148g f1869r = new C2148g(6);

    /* JADX INFO: renamed from: s */
    public static volatile C0376z f1870s;

    /* JADX INFO: renamed from: a */
    public final Context f1871a;

    /* JADX INFO: renamed from: c */
    public WindowManager f1873c;

    /* JADX INFO: renamed from: d */
    public FrameLayout f1874d;

    /* JADX INFO: renamed from: e */
    public C0360v f1875e;

    /* JADX INFO: renamed from: f */
    public FrameLayout f1876f;

    /* JADX INFO: renamed from: g */
    public TextView f1877g;

    /* JADX INFO: renamed from: h */
    public ImageView f1878h;

    /* JADX INFO: renamed from: i */
    public TextView f1879i;

    /* JADX INFO: renamed from: j */
    public boolean f1880j;

    /* JADX INFO: renamed from: k */
    public boolean f1881k;

    /* JADX INFO: renamed from: l */
    public ValueAnimator f1882l;

    /* JADX INFO: renamed from: m */
    public ValueAnimator f1883m;

    /* JADX INFO: renamed from: p */
    public final RunnableC0356u f1886p;

    /* JADX INFO: renamed from: q */
    public final C2243j f1887q;

    /* JADX INFO: renamed from: b */
    public final Handler f1872b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: n */
    public final RunnableC0356u f1884n = new RunnableC0356u(this, 0);

    /* JADX INFO: renamed from: o */
    public final RunnableC0356u f1885o = new RunnableC0356u(this, 1);

    public C0376z(Context context) {
        this.f1871a = context;
        int i4 = 2;
        this.f1886p = new RunnableC0356u(this, i4);
        this.f1887q = AbstractC2686a.m5179I(new C0126n(i4, this));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x0193  */
    /* JADX WARN: Code duplicated, block: B:117:0x01af  */
    /* JADX WARN: Code duplicated, block: B:274:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:309:0x0473  */
    /* JADX WARN: Code duplicated, block: B:345:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:348:0x04fc  */
    /* JADX INFO: renamed from: g */
    public static String m869g(String str) {
        int i4 = 983693;
        switch (str.hashCode()) {
            case -2100835548:
                if (!str.equals("QUICK_NOTE")) {
                    i4 = 58796;
                } else {
                    i4 = 983072;
                }
                break;
            case -2031188609:
                if (!str.equals("TOGGLE_TOUCHPAD")) {
                    i4 = 58796;
                } else {
                    i4 = 983171;
                }
                break;
            case -1979405184:
                if (!str.equals("TRIGGER_FLOATPIN")) {
                    i4 = 58796;
                } else {
                    i4 = 983195;
                }
                break;
            case -1877875145:
                if (!str.equals("SWIPE_DOWN_OR_NEXT")) {
                    i4 = 58796;
                } else {
                    i4 = 983878;
                }
                break;
            case -1840644466:
                if (!str.equals("MEDIA_NEXT")) {
                    i4 = 58796;
                } else {
                    i4 = 983442;
                }
                break;
            case -1840572978:
                if (!str.equals("MEDIA_PREV")) {
                    i4 = 58796;
                } else {
                    i4 = 983443;
                }
                break;
            case -1757701583:
                if (!str.equals("TRIGGER_MULTI_FINGER_SWIPE")) {
                    i4 = 58796;
                } else {
                    i4 = 983550;
                }
                break;
            case -1710428988:
                if (!str.equals("TOGGLE_HOTSPOT")) {
                    i4 = 58796;
                } else {
                    i4 = 983746;
                }
                break;
            case -1703471444:
                str.equals("CALMSCREEN_FILTER");
                i4 = 58796;
                break;
            case -1658244879:
                if (!str.equals("TOGGLE_FLASHLIGHT")) {
                    i4 = 58796;
                } else {
                    i4 = 63343;
                }
                break;
            case -1624202410:
                if (!str.equals("COPY_SCREEN_TEXT")) {
                    i4 = 58796;
                } else {
                    i4 = 63084;
                }
                break;
            case -1624137564:
                if (!str.equals("TRIGGER_FLOATING_APPS")) {
                    i4 = 58796;
                } else {
                    i4 = 62960;
                }
                break;
            case -1617703055:
                if (!str.equals("LOCK_SCREEN_FX")) {
                    i4 = 58796;
                } else {
                    i4 = 983620;
                }
                break;
            case -1605921642:
                if (!str.equals("LAUNCH_APP_BUBBLE")) {
                    i4 = 58796;
                } else {
                    i4 = 62960;
                }
                break;
            case -1572859090:
                if (!str.equals("TRIGGER_BACK")) {
                    i4 = 58796;
                } else {
                    i4 = 62834;
                }
                break;
            case -1572666586:
                if (!str.equals("TRIGGER_HOME")) {
                    i4 = 58796;
                } else {
                    i4 = 63477;
                }
                break;
            case -1558931222:
                if (!str.equals("OPEN_QUICK_SETTINGS")) {
                    i4 = 58796;
                } else {
                    i4 = 983396;
                }
                break;
            case -1356651095:
                if (!str.equals("EMERGENCY_SOS")) {
                    i4 = 58796;
                } else {
                    i4 = 985079;
                }
                break;
            case -1251966967:
                if (!str.equals("TOGGLE_ROTATION")) {
                    i4 = 58796;
                } else {
                    i4 = 983348;
                }
                break;
            case -1233034397:
                if (!str.equals("TOGGLE_BLUETOOTH")) {
                    i4 = 58796;
                } else {
                    i4 = 62916;
                }
                break;
            case -1231558454:
                if (!str.equals("TRIGGER_FLOAT_WEB")) {
                    i4 = 58796;
                } else {
                    i4 = 63551;
                }
                break;
            case -1162275248:
                if (!str.equals("LAUNCH_SELFIE_CAMERA")) {
                    i4 = 58796;
                } else {
                    i4 = 62989;
                }
                break;
            case -1106567887:
                if (!str.equals("LAUNCH_CAMERA")) {
                    i4 = 58796;
                } else {
                    i4 = 983181;
                }
                break;
            case -1085067351:
                if (!str.equals("PREV_RECENT_APP")) {
                    i4 = 58796;
                } else {
                    i4 = 983879;
                }
                break;
            case -1038388132:
                if (!str.equals("TRIGGER_AUDIO_SCREEN")) {
                    i4 = 58796;
                } else {
                    i4 = 57777;
                }
                break;
            case -1000385793:
                if (!str.equals("VOICE_NOTE")) {
                    i4 = 58796;
                } else {
                    i4 = 63677;
                }
                break;
            case -984299096:
                if (!str.equals("MINIMIZE_FLOAT_WIDGET")) {
                    i4 = 58796;
                } else {
                    i4 = 63546;
                }
                break;
            case -940878678:
                if (!str.equals("TRIGGER_SIDE_DECK")) {
                    i4 = 58796;
                }
                break;
            case -898127694:
                if (!str.equals("TOGGLE_FLOAT_WIDGET")) {
                    i4 = 58796;
                } else {
                    i4 = 983688;
                }
                break;
            case -726325402:
                if (!str.equals("TOGGLE_SIDE_DECK")) {
                    i4 = 58796;
                }
                break;
            case -721900657:
                if (!str.equals("TRIGGER_CLIPBOARD")) {
                    i4 = 58796;
                } else {
                    i4 = 63087;
                }
                break;
            case -668172075:
                if (!str.equals("SWITCH_AUDIO_OUTPUT")) {
                    i4 = 58796;
                } else {
                    i4 = 983706;
                }
                break;
            case -514089029:
                if (!str.equals("TRIGGER_TOUCHPAD")) {
                    i4 = 58796;
                } else {
                    i4 = 983171;
                }
                break;
            case -452591987:
                if (!str.equals("OPEN_MOST_USED_APPS")) {
                    i4 = 58796;
                } else {
                    i4 = 63428;
                }
                break;
            case -438784096:
                if (!str.equals("TOGGLE_SILENT")) {
                    i4 = 58796;
                } else {
                    i4 = 983705;
                }
                break;
            case -366076529:
                if (!str.equals("TOGGLE_DND")) {
                    i4 = 58796;
                } else {
                    i4 = 63176;
                }
                break;
            case -366068036:
                if (!str.equals("TOGGLE_MIC")) {
                    i4 = 58796;
                } else {
                    i4 = 63676;
                }
                break;
            case -366067168:
                if (!str.equals("TOGGLE_NFC")) {
                    i4 = 58796;
                } else {
                    i4 = 983043;
                }
                break;
            case -177475113:
                if (!str.equals("AI_TRANSLATE")) {
                    i4 = 58796;
                } else {
                    i4 = 983632;
                }
                break;
            case -141911897:
                if (!str.equals("TRIGGER_TASKBAR")) {
                    i4 = 58796;
                }
                break;
            case -114980043:
                if (!str.equals("READ_SCREEN")) {
                    i4 = 58796;
                } else {
                    i4 = 983269;
                }
                break;
            case -68272634:
                if (!str.equals("SWIPE_TO_TOP_OR_PREV")) {
                    i4 = 58796;
                } else {
                    i4 = 983881;
                }
                break;
            case -52303261:
                if (!str.equals("TOGGLE_TASKBAR")) {
                    i4 = 58796;
                }
                break;
            case -41460915:
                if (!str.equals("TRIGGER_SPOTLIGHT")) {
                    i4 = 58796;
                } else {
                    i4 = 983357;
                }
                break;
            case -4880828:
                if (!str.equals("TOGGLE_POWER_MENU")) {
                    i4 = 58796;
                } else {
                    i4 = 983224;
                }
                break;
            case 2511358:
                if (!str.equals("REDO")) {
                    i4 = 58796;
                } else {
                    i4 = 983271;
                }
                break;
            case 2609380:
                if (!str.equals("UNDO")) {
                    i4 = 58796;
                } else {
                    i4 = 983649;
                }
                break;
            case 67303276:
                if (!str.equals("OPEN_MAPS")) {
                    i4 = 58796;
                } else {
                    i4 = 63648;
                }
                break;
            case 106487296:
                if (!str.equals("LOCK_SCREEN")) {
                    i4 = 58796;
                } else {
                    i4 = 63624;
                }
                break;
            case 190161534:
                if (!str.equals("TIMER_TRIGGER")) {
                    i4 = 58796;
                } else {
                    i4 = 983612;
                }
                break;
            case 190946327:
                if (!str.equals("OPEN_CALCULATOR")) {
                    i4 = 58796;
                } else {
                    i4 = 62973;
                }
                break;
            case 212073275:
                if (!str.equals("STUDIO_ROUTINE")) {
                    i4 = 58796;
                } else {
                    i4 = 57461;
                }
                break;
            case 227102750:
                if (!str.equals("TAKE_SCREENSHOT")) {
                    i4 = 58796;
                } else {
                    i4 = 983351;
                }
                break;
            case 241236070:
                if (!str.equals("MEDIA_PLAY_PAUSE")) {
                    i4 = 58796;
                } else {
                    i4 = 983200;
                }
                break;
            case 288011789:
                if (!str.equals("READ_CLIPBOARD")) {
                    i4 = 58796;
                } else {
                    i4 = 62853;
                }
                break;
            case 335962614:
                if (!str.equals("TOGGLE_AUTO_BRIGHTNESS")) {
                    i4 = 58796;
                } else {
                    i4 = 62952;
                }
                break;
            case 462903711:
                if (!str.equals("OPEN_APP_BUBBLE")) {
                    i4 = 58796;
                } else {
                    i4 = 62960;
                }
                break;
            case 540106638:
                if (!str.equals("OPEN_WALLET")) {
                    i4 = 58796;
                } else {
                    i4 = 985132;
                }
                break;
            case 565305185:
                if (!str.equals("OPEN_RECENT_APPS")) {
                    i4 = 58796;
                } else {
                    i4 = 63352;
                }
                break;
            case 602029253:
                if (!str.equals("TOGGLE_AIRPLANE_MODE")) {
                    i4 = 58796;
                } else {
                    i4 = 62796;
                }
                break;
            case 616482517:
                if (!str.equals("OPEN_QR_SCANNER")) {
                    i4 = 58796;
                } else {
                    i4 = 983244;
                }
                break;
            case 658343392:
                if (!str.equals("VOLUME_UP")) {
                    i4 = 58796;
                } else {
                    i4 = 983706;
                }
                break;
            case 689377344:
                if (!str.equals("TOGGLE_LOCATION")) {
                    i4 = 58796;
                } else {
                    i4 = 63620;
                }
                break;
            case 745434270:
                if (!str.equals("CLIPBOARD_COPY")) {
                    i4 = 58796;
                } else {
                    i4 = 63084;
                }
                break;
            case 776109644:
                if (!str.equals("KEEP_SCREEN_AWAKE")) {
                    i4 = 58796;
                } else {
                    i4 = 983346;
                }
                break;
            case 781672854:
                if (!str.equals("MEDIA_REWIND")) {
                    i4 = 58796;
                } else {
                    i4 = 983214;
                }
                break;
            case 800050478:
                if (!str.equals("CREATE_ALARM")) {
                    i4 = 58796;
                } else {
                    i4 = 62800;
                }
                break;
            case 909493426:
                if (!str.equals("TASKER_TASK")) {
                    i4 = 58796;
                } else {
                    i4 = 983201;
                }
                break;
            case 934235881:
                if (!str.equals("NEXT_RECENT_APP")) {
                    i4 = 58796;
                } else {
                    i4 = 983876;
                }
                break;
            case 950975958:
                if (!str.equals("OPEN_FLOATING_APPS")) {
                    i4 = 58796;
                } else {
                    i4 = 62960;
                }
                break;
            case 978991402:
                if (!str.equals("MEDIA_FORWARD")) {
                    i4 = 58796;
                } else {
                    i4 = 983213;
                }
                break;
            case 1011192647:
                if (!str.equals("TOGGLE_VIBRATION")) {
                    i4 = 58796;
                } else {
                    i4 = 59041;
                }
                break;
            case 1016503612:
                if (!str.equals("COPY_TO_CLIPBOARD")) {
                    i4 = 58796;
                } else {
                    i4 = 63084;
                }
                break;
            case 1032794997:
                if (!str.equals("LAUNCH_APP")) {
                    i4 = 58796;
                } else {
                    i4 = 983922;
                }
                break;
            case 1077240924:
                if (!str.equals("TOGGLE_SPLIT_SCREEN")) {
                    i4 = 58796;
                } else {
                    i4 = 983479;
                }
                break;
            case 1126473453:
                if (!str.equals("RECORD_VIDEO")) {
                    i4 = 58796;
                } else {
                    i4 = 983678;
                }
                break;
            case 1164861628:
                if (!str.equals("TOGGLE_MOBILE_DATA")) {
                    i4 = 58796;
                } else {
                    i4 = 63739;
                }
                break;
            case 1270909727:
                if (!str.equals("CALL_CONTACT")) {
                    i4 = 58796;
                } else {
                    i4 = 62984;
                }
                break;
            case 1307302567:
                if (!str.equals("VOLUME_DOWN")) {
                    i4 = 58796;
                } else {
                    i4 = 983703;
                }
                break;
            case 1318470916:
                if (!str.equals("STROBE_FLASHLIGHT")) {
                    i4 = 58796;
                } else {
                    i4 = 983713;
                }
                break;
            case 1334167305:
                if (!str.equals("OPEN_ASSISTANT")) {
                    i4 = 58796;
                } else {
                    i4 = 62859;
                }
                break;
            case 1368105948:
                if (!str.equals("CREATE_CALENDAR_EVENT")) {
                    i4 = 58796;
                } else {
                    i4 = 62921;
                }
                break;
            case 1494044543:
                if (!str.equals("TOGGLE_MEDIA_MUTE")) {
                    i4 = 58796;
                } else {
                    i4 = 983704;
                }
                break;
            case 1537090848:
                if (!str.equals("TOGGLE_WIFI")) {
                    i4 = 58796;
                } else {
                    i4 = 983743;
                }
                break;
            case 1547167617:
                if (!str.equals("MAGNIFY")) {
                    i4 = 58796;
                } else {
                    i4 = 983758;
                }
                break;
            case 1894100785:
                if (!str.equals("TOGGLE_OUTDOOR_MODE")) {
                    i4 = 58796;
                } else {
                    i4 = 58416;
                }
                break;
            case 1917042361:
                if (!str.equals("TRIGGER_LIVE_TEXT")) {
                    i4 = 58796;
                } else {
                    i4 = 983582;
                }
                break;
            case 1917104181:
                if (!str.equals("SHARE_LOCATION")) {
                    i4 = 58796;
                } else {
                    i4 = 983401;
                }
                break;
            case 2038741987:
                if (!str.equals("EXPAND_NOTIFICATIONS")) {
                    i4 = 58796;
                } else {
                    i4 = 983082;
                }
                break;
            case 2089250556:
                if (!str.equals("OPEN_FLOAT_WEB")) {
                    i4 = 58796;
                } else {
                    i4 = 63551;
                }
                break;
            default:
                i4 = 58796;
                break;
        }
        char[] chars = Character.toChars(i4);
        AbstractC3284h.m5897d(chars, "toChars(...)");
        return new String(chars);
    }

    /* JADX INFO: renamed from: a */
    public final void m870a() {
        RunnableC0356u runnableC0356u = this.f1884n;
        Handler handler = this.f1872b;
        handler.removeCallbacks(runnableC0356u);
        handler.removeCallbacks(this.f1885o);
        handler.removeCallbacks(this.f1886p);
        ValueAnimator valueAnimator = this.f1882l;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
        this.f1882l = null;
        ValueAnimator valueAnimator2 = this.f1883m;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            valueAnimator2.removeAllUpdateListeners();
            valueAnimator2.cancel();
        }
        this.f1883m = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m871b() {
        RunnableC0356u runnableC0356u = this.f1884n;
        Handler handler = this.f1872b;
        handler.removeCallbacks(runnableC0356u);
        handler.removeCallbacks(this.f1885o);
        handler.removeCallbacks(this.f1886p);
        ValueAnimator valueAnimator = this.f1882l;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
        this.f1882l = null;
        ValueAnimator valueAnimator2 = this.f1883m;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            valueAnimator2.removeAllUpdateListeners();
            valueAnimator2.cancel();
        }
        this.f1883m = null;
        this.f1881k = false;
        FrameLayout frameLayout = this.f1876f;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            frameLayout.setAlpha(1.0f);
            frameLayout.setScaleX(1.0f);
            frameLayout.setScaleY(1.0f);
            frameLayout.setTranslationY(0.0f);
        }
        C0360v c0360v = this.f1875e;
        if (c0360v != null) {
            c0360v.setVisibility(8);
            c0360v.m850e(0.0f);
        }
        FrameLayout frameLayout2 = this.f1874d;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:139:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:150:0x021c  */
    /* JADX WARN: Code duplicated, block: B:267:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:313:0x048f  */
    /* JADX WARN: Code duplicated, block: B:341:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:376:0x056b  */
    /* JADX WARN: Code duplicated, block: B:416:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:419:0x05f8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c */
    public final void m872c(String str, String str2) {
        ImageView imageView;
        TextView textView;
        String strM4551W;
        String strM1035c0;
        TextView textView2 = this.f1877g;
        if (textView2 == null || (imageView = this.f1878h) == null || (textView = this.f1879i) == null) {
            return;
        }
        int iHashCode = str.hashCode();
        Context context = this.f1871a;
        switch (iHashCode) {
            case -2100835548:
                if (!str.equals("QUICK_NOTE")) {
                    String lowerCase = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Quick Note";
                }
                break;
            case -2031188609:
                if (!str.equals("TOGGLE_TOUCHPAD")) {
                    String lowerCase2 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase2, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "TouchPad";
                }
                break;
            case -1979405184:
                if (!str.equals("TRIGGER_FLOATPIN")) {
                    String lowerCase3 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase3, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase3, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "FloatPin Note";
                }
                break;
            case -1877875145:
                if (!str.equals("SWIPE_DOWN_OR_NEXT")) {
                    String lowerCase4 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase4, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase4, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Scroll to Bottom";
                }
                break;
            case -1840644466:
                if (!str.equals("MEDIA_NEXT")) {
                    String lowerCase5 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase5, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase5, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Next Track";
                }
                break;
            case -1840572978:
                if (!str.equals("MEDIA_PREV")) {
                    String lowerCase6 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase6, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase6, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Previous Track";
                }
                break;
            case -1757701583:
                if (!str.equals("TRIGGER_MULTI_FINGER_SWIPE")) {
                    String lowerCase7 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase7, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase7, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Multi-Finger Swipe";
                }
                break;
            case -1710428988:
                if (!str.equals("TOGGLE_HOTSPOT")) {
                    String lowerCase8 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase8, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase8, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Hotspot";
                }
                break;
            case -1703471444:
                if (!str.equals("CALMSCREEN_FILTER")) {
                    String lowerCase9 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase9, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase9, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "CalmScreen";
                }
                break;
            case -1658244879:
                if (!str.equals("TOGGLE_FLASHLIGHT")) {
                    String lowerCase10 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase10, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase10, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Flashlight";
                }
                break;
            case -1624202410:
                if (!str.equals("COPY_SCREEN_TEXT")) {
                    String lowerCase11 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Copy Screen Text";
                }
                break;
            case -1624137564:
                if (!str.equals("TRIGGER_FLOATING_APPS")) {
                    String lowerCase12 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase12, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase12, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Floating Apps";
                }
                break;
            case -1617703055:
                if (!str.equals("LOCK_SCREEN_FX")) {
                    String lowerCase13 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase13, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase13, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Screen Off FX";
                }
                break;
            case -1605921642:
                if (!str.equals("LAUNCH_APP_BUBBLE")) {
                    String lowerCase14 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase14, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase14, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Floating Apps";
                }
                break;
            case -1572859090:
                if (!str.equals("TRIGGER_BACK")) {
                    String lowerCase15 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase15, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase15, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Back";
                }
                break;
            case -1572666586:
                if (!str.equals("TRIGGER_HOME")) {
                    String lowerCase16 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase16, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase16, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Home";
                }
                break;
            case -1558931222:
                if (!str.equals("OPEN_QUICK_SETTINGS")) {
                    String lowerCase17 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase17, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase17, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Quick Settings";
                }
                break;
            case -1356651095:
                if (!str.equals("EMERGENCY_SOS")) {
                    String lowerCase18 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase18, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase18, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Emergency SOS";
                }
                break;
            case -1251966967:
                if (!str.equals("TOGGLE_ROTATION")) {
                    String lowerCase19 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase19, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase19, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Auto-Rotate";
                }
                break;
            case -1233034397:
                if (!str.equals("TOGGLE_BLUETOOTH")) {
                    String lowerCase110 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase110, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase110, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Bluetooth";
                }
                break;
            case -1231558454:
                if (!str.equals("TRIGGER_FLOAT_WEB")) {
                    String lowerCase111 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "FloatWeb";
                }
                break;
            case -1162275248:
                if (!str.equals("LAUNCH_SELFIE_CAMERA")) {
                    String lowerCase112 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase112, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase112, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Selfie Camera";
                }
                break;
            case -1106567887:
                if (!str.equals("LAUNCH_CAMERA")) {
                    String lowerCase113 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase113, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase113, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Camera";
                }
                break;
            case -1085067351:
                if (!str.equals("PREV_RECENT_APP")) {
                    String lowerCase114 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase114, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase114, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Previous App";
                }
                break;
            case -1038388132:
                if (!str.equals("TRIGGER_AUDIO_SCREEN")) {
                    String lowerCase115 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase115, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase115, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Audio Screen";
                }
                break;
            case -1000385793:
                if (!str.equals("VOICE_NOTE")) {
                    String lowerCase116 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase116, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase116, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Voice Note";
                }
                break;
            case -984299096:
                if (!str.equals("MINIMIZE_FLOAT_WIDGET")) {
                    String lowerCase117 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase117, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase117, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Minimize Widget";
                }
                break;
            case -940878678:
                if (!str.equals("TRIGGER_SIDE_DECK")) {
                    String lowerCase118 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase118, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase118, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Side Deck";
                }
                break;
            case -898127694:
                if (!str.equals("TOGGLE_FLOAT_WIDGET")) {
                    String lowerCase119 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase119, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase119, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Floating Widget";
                }
                break;
            case -726325402:
                if (!str.equals("TOGGLE_SIDE_DECK")) {
                    String lowerCase1110 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1110, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1110, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Side Deck";
                }
                break;
            case -721900657:
                if (!str.equals("TRIGGER_CLIPBOARD")) {
                    String lowerCase1111 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Clipboard";
                }
                break;
            case -668172075:
                if (!str.equals("SWITCH_AUDIO_OUTPUT")) {
                    String lowerCase1112 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1112, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1112, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Audio Output";
                }
                break;
            case -514089029:
                if (!str.equals("TRIGGER_TOUCHPAD")) {
                    String lowerCase1113 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1113, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1113, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "TouchPad";
                }
                break;
            case -452591987:
                if (!str.equals("OPEN_MOST_USED_APPS")) {
                    String lowerCase1114 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1114, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1114, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Most Used Apps";
                }
                break;
            case -438784096:
                if (!str.equals("TOGGLE_SILENT")) {
                    String lowerCase1115 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1115, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1115, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Silent Mode";
                }
                break;
            case -366076529:
                if (!str.equals("TOGGLE_DND")) {
                    String lowerCase1116 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1116, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1116, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Do Not Disturb";
                }
                break;
            case -366068036:
                if (!str.equals("TOGGLE_MIC")) {
                    String lowerCase1117 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1117, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1117, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Mute Mic";
                }
                break;
            case -366067168:
                if (!str.equals("TOGGLE_NFC")) {
                    String lowerCase1118 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1118, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1118, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "NFC";
                }
                break;
            case -177475113:
                if (!str.equals("AI_TRANSLATE")) {
                    String lowerCase1119 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1119, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1119, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "AI Translate";
                }
                break;
            case -141911897:
                if (!str.equals("TRIGGER_TASKBAR")) {
                    String lowerCase11110 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11110, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11110, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Taskbar";
                }
                break;
            case -114980043:
                if (!str.equals("READ_SCREEN")) {
                    String lowerCase11111 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11111, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11111, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Read Screen";
                }
                break;
            case -68272634:
                if (!str.equals("SWIPE_TO_TOP_OR_PREV")) {
                    String lowerCase11112 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11112, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11112, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Scroll to Top";
                }
                break;
            case -52303261:
                if (!str.equals("TOGGLE_TASKBAR")) {
                    String lowerCase11113 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11113, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11113, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Taskbar";
                }
                break;
            case -41460915:
                if (!str.equals("TRIGGER_SPOTLIGHT")) {
                    String lowerCase11114 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11114, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11114, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Spotlight";
                }
                break;
            case -4880828:
                if (!str.equals("TOGGLE_POWER_MENU")) {
                    String lowerCase11115 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11115, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11115, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Power Menu";
                }
                break;
            case 2511358:
                if (!str.equals("REDO")) {
                    String lowerCase11116 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11116, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11116, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Redo";
                }
                break;
            case 2609380:
                if (!str.equals("UNDO")) {
                    String lowerCase11117 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11117, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11117, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Undo";
                }
                break;
            case 67303276:
                if (!str.equals("OPEN_MAPS")) {
                    String lowerCase11118 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11118, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11118, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Maps";
                }
                break;
            case 106487296:
                if (!str.equals("LOCK_SCREEN")) {
                    String lowerCase11119 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11119, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11119, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Lock Screen";
                }
                break;
            case 190161534:
                if (!str.equals("TIMER_TRIGGER")) {
                    String lowerCase111110 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111110, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111110, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Timer";
                }
                break;
            case 190946327:
                if (!str.equals("OPEN_CALCULATOR")) {
                    String lowerCase111111 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111111, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111111, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Calculator";
                }
                break;
            case 212073275:
                if (!str.equals("STUDIO_ROUTINE")) {
                    String lowerCase111112 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111112, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111112, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                    break;
                } else if (str2 == null || AbstractC0437g.m1019r0(str2)) {
                    strM4551W = "Studio Routine";
                    break;
                } else {
                    try {
                        String string = context.getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter.droidlab_studio_routines", null);
                        if (string == null || string.length() == 0) {
                            string = context.getSharedPreferences("droidlab_prefs", 0).getString("droidlab_studio_routines", null);
                        }
                        if (string == null || string.length() == 0) {
                            strM4551W = "Routine";
                        } else {
                            JSONArray jSONArray = new JSONArray(string);
                            int length = jSONArray.length();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= length) {
                                    strM4551W = "Routine";
                                } else {
                                    JSONObject jSONObject = jSONArray.getJSONObject(i4);
                                    if (AbstractC3284h.m5894a(jSONObject.optString("id"), str2)) {
                                        String strOptString = jSONObject.optString("name");
                                        AbstractC3284h.m5895b(strOptString);
                                        if (strOptString.length() > 0) {
                                            strM4551W = strOptString;
                                            break;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        break;
                    } catch (Exception unused) {
                    }
                }
                break;
            case 227102750:
                if (!str.equals("TAKE_SCREENSHOT")) {
                    String lowerCase111113 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111113, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111113, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Screenshot";
                }
                break;
            case 241236070:
                if (!str.equals("MEDIA_PLAY_PAUSE")) {
                    String lowerCase111114 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111114, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111114, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Play / Pause";
                }
                break;
            case 288011789:
                if (!str.equals("READ_CLIPBOARD")) {
                    String lowerCase111115 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111115, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111115, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Speak Clipboard";
                }
                break;
            case 335962614:
                if (!str.equals("TOGGLE_AUTO_BRIGHTNESS")) {
                    String lowerCase111116 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111116, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111116, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Auto-Brightness";
                }
                break;
            case 462903711:
                if (!str.equals("OPEN_APP_BUBBLE")) {
                    String lowerCase111117 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111117, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111117, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Floating Apps";
                }
                break;
            case 540106638:
                if (!str.equals("OPEN_WALLET")) {
                    String lowerCase111118 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111118, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111118, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Wallet";
                }
                break;
            case 565305185:
                if (!str.equals("OPEN_RECENT_APPS")) {
                    String lowerCase111119 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111119, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111119, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Recent Apps";
                }
                break;
            case 602029253:
                if (!str.equals("TOGGLE_AIRPLANE_MODE")) {
                    String lowerCase1111110 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111110, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111110, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Airplane Mode";
                }
                break;
            case 616482517:
                if (!str.equals("OPEN_QR_SCANNER")) {
                    String lowerCase1111111 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111111, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111111, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "QR Scanner";
                }
                break;
            case 658343392:
                if (!str.equals("VOLUME_UP")) {
                    String lowerCase1111112 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111112, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111112, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Volume Up";
                }
                break;
            case 689377344:
                if (!str.equals("TOGGLE_LOCATION")) {
                    String lowerCase1111113 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111113, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111113, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Location";
                }
                break;
            case 745434270:
                if (!str.equals("CLIPBOARD_COPY")) {
                    String lowerCase1111114 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111114, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111114, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    try {
                        strM4551W = context.getString(R.string.clipboard_copied);
                    } catch (Exception unused2) {
                        strM4551W = "Copied to clipboard";
                    }
                    AbstractC3284h.m5895b(strM4551W);
                    if (str2 != null && !AbstractC0437g.m1019r0(str2)) {
                        strM1035c0 = AbstractC0444n.m1035c0(AbstractC0444n.m1035c0(AbstractC0444n.m1035c0(AbstractC0437g.m1008E0(str2).toString(), "\n", " "), "\r", " "), "\t", " ");
                        if (strM1035c0.length() > 20) {
                            strM1035c0 = AbstractC0437g.m1007D0(18, strM1035c0).concat("…");
                        }
                        strM4551W = strM4551W + ": \"" + strM1035c0 + "\"";
                    }
                }
                break;
            case 776109644:
                if (!str.equals("KEEP_SCREEN_AWAKE")) {
                    String lowerCase1111115 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111115, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111115, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Caffeine Awake";
                }
                break;
            case 781672854:
                if (!str.equals("MEDIA_REWIND")) {
                    String lowerCase1111116 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111116, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111116, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Rewind";
                }
                break;
            case 800050478:
                if (!str.equals("CREATE_ALARM")) {
                    String lowerCase1111117 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111117, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111117, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "New Alarm";
                }
                break;
            case 909493426:
                if (!str.equals("TASKER_TASK")) {
                    String lowerCase1111118 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111118, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111118, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else if (str2 == null || AbstractC0437g.m1019r0(str2)) {
                    strM4551W = "Tasker Task";
                } else {
                    strM4551W = "Tasker: ".concat(str2);
                }
                break;
            case 934235881:
                if (!str.equals("NEXT_RECENT_APP")) {
                    String lowerCase1111119 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111119, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111119, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Next App";
                }
                break;
            case 950975958:
                if (!str.equals("OPEN_FLOATING_APPS")) {
                    String lowerCase11111110 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11111110, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11111110, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Floating Apps";
                }
                break;
            case 978991402:
                if (!str.equals("MEDIA_FORWARD")) {
                    String lowerCase11111111 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11111111, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11111111, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Fast Forward";
                }
                break;
            case 1011192647:
                if (!str.equals("TOGGLE_VIBRATION")) {
                    String lowerCase11111112 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11111112, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11111112, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Vibration Mode";
                }
                break;
            case 1016503612:
                if (!str.equals("COPY_TO_CLIPBOARD")) {
                    String lowerCase11111113 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11111113, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11111113, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = context.getString(R.string.clipboard_copied);
                    AbstractC3284h.m5895b(strM4551W);
                    if (str2 != null) {
                        strM1035c0 = AbstractC0444n.m1035c0(AbstractC0444n.m1035c0(AbstractC0444n.m1035c0(AbstractC0437g.m1008E0(str2).toString(), "\n", " "), "\r", " "), "\t", " ");
                        if (strM1035c0.length() > 20) {
                            strM1035c0 = AbstractC0437g.m1007D0(18, strM1035c0).concat("…");
                        }
                        strM4551W = strM4551W + ": \"" + strM1035c0 + "\"";
                    }
                }
                break;
            case 1032794997:
                if (!str.equals("LAUNCH_APP")) {
                    String lowerCase11111114 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11111114, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11111114, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else if (str2 == null || AbstractC0437g.m1019r0(str2)) {
                    strM4551W = "Launch App";
                } else {
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getApplicationInfo(str2, PackageManager.ApplicationInfoFlags.of(0L)) : packageManager.getApplicationInfo(str2, 0);
                        AbstractC3284h.m5895b(applicationInfo);
                        strM4551W = packageManager.getApplicationLabel(applicationInfo).toString();
                    } catch (Exception unused3) {
                        strM4551W = "Open App";
                    }
                }
                break;
            case 1077240924:
                if (!str.equals("TOGGLE_SPLIT_SCREEN")) {
                    String lowerCase11111115 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11111115, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11111115, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Split Screen";
                }
                break;
            case 1126473453:
                if (!str.equals("RECORD_VIDEO")) {
                    String lowerCase11111116 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11111116, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11111116, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Record Video";
                }
                break;
            case 1164861628:
                if (!str.equals("TOGGLE_MOBILE_DATA")) {
                    String lowerCase11111117 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11111117, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11111117, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Mobile Data";
                }
                break;
            case 1270909727:
                if (!str.equals("CALL_CONTACT")) {
                    String lowerCase11111118 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11111118, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11111118, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else if (str2 == null || AbstractC0437g.m1019r0(str2)) {
                    strM4551W = "Call Contact";
                } else {
                    strM4551W = "Call ".concat(str2);
                }
                break;
            case 1307302567:
                if (!str.equals("VOLUME_DOWN")) {
                    String lowerCase11111119 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase11111119, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase11111119, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Volume Down";
                }
                break;
            case 1318470916:
                if (!str.equals("STROBE_FLASHLIGHT")) {
                    String lowerCase111111110 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111111110, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111111110, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Strobe Light";
                }
                break;
            case 1334167305:
                if (!str.equals("OPEN_ASSISTANT")) {
                    String lowerCase111111111 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111111111, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111111111, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Voice Assistant";
                }
                break;
            case 1368105948:
                if (!str.equals("CREATE_CALENDAR_EVENT")) {
                    String lowerCase111111112 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111111112, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111111112, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Calendar Event";
                }
                break;
            case 1494044543:
                if (!str.equals("TOGGLE_MEDIA_MUTE")) {
                    String lowerCase111111113 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111111113, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111111113, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Mute Media";
                }
                break;
            case 1537090848:
                if (!str.equals("TOGGLE_WIFI")) {
                    String lowerCase111111114 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111111114, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111111114, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Wi-Fi";
                }
                break;
            case 1547167617:
                if (!str.equals("MAGNIFY")) {
                    String lowerCase111111115 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111111115, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111111115, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Magnifier";
                }
                break;
            case 1894100785:
                if (!str.equals("TOGGLE_OUTDOOR_MODE")) {
                    String lowerCase111111116 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111111116, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111111116, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Outdoor Mode";
                }
                break;
            case 1917042361:
                if (!str.equals("TRIGGER_LIVE_TEXT")) {
                    String lowerCase111111117 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111111117, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111111117, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Live Text OCR";
                }
                break;
            case 1917104181:
                if (!str.equals("SHARE_LOCATION")) {
                    String lowerCase111111118 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111111118, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111111118, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Share Location";
                }
                break;
            case 2038741987:
                if (!str.equals("EXPAND_NOTIFICATIONS")) {
                    String lowerCase111111119 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase111111119, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase111111119, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "Notifications";
                }
                break;
            case 2089250556:
                if (!str.equals("OPEN_FLOAT_WEB")) {
                    String lowerCase1111111110 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase1111111110, "toLowerCase(...)");
                    strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111111110, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                } else {
                    strM4551W = "FloatWeb";
                }
                break;
            default:
                String lowerCase1111111111 = AbstractC0444n.m1035c0(str, "_", " ").toLowerCase(Locale.ROOT);
                AbstractC3284h.m5897d(lowerCase1111111111, "toLowerCase(...)");
                strM4551W = AbstractC2349l.m4551W(AbstractC0437g.m1026y0(lowerCase1111111111, new String[]{" "}, 6), " ", null, null, new C0344r(0), 30);
                break;
        }
        textView.setText(strM4551W);
        if (!str.equals("LAUNCH_APP") || str2 == null || AbstractC0437g.m1019r0(str2)) {
            imageView.setVisibility(8);
            textView2.setVisibility(0);
            textView2.setText(m869g(str));
            return;
        }
        try {
            Drawable applicationIcon = context.getPackageManager().getApplicationIcon(str2);
            AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
            imageView.setImageDrawable(applicationIcon);
            imageView.setVisibility(0);
            textView2.setVisibility(8);
        } catch (Exception unused4) {
            imageView.setVisibility(8);
            textView2.setVisibility(0);
            textView2.setText(m869g(str));
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m873d(float f) {
        return (int) TypedValue.applyDimension(1, f, this.f1871a.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: e */
    public final void m874e() {
        if (this.f1874d == null || !this.f1880j) {
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            Context context = tapAccessibilityService != null ? tapAccessibilityService : this.f1871a;
            Object systemService = context.getSystemService("window");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            this.f1873c = (WindowManager) systemService;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, tapAccessibilityService != null ? 2032 : 2038, 16778008, -3);
            layoutParams.gravity = 8388659;
            if (Build.VERSION.SDK_INT >= 28) {
                layoutParams.layoutInDisplayCutoutMode = 1;
            }
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setBackgroundColor(0);
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            frameLayout.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0368x(0, this));
            C0360v c0360v = new C0360v(context);
            c0360v.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            c0360v.setVisibility(8);
            frameLayout.addView(c0360v);
            this.f1875e = c0360v;
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setClipChildren(false);
            frameLayout2.setClipToPadding(false);
            frameLayout2.setVisibility(8);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 49;
            layoutParams2.topMargin = m873d(54.0f);
            frameLayout2.setLayoutParams(layoutParams2);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            int iM873d = m873d(16.0f);
            int iM873d2 = m873d(10.0f);
            linearLayout.setPadding(iM873d, iM873d2, iM873d, iM873d2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(m873d(28.0f));
            gradientDrawable.setColor(Color.parseColor("#14151C"));
            linearLayout.setBackground(gradientDrawable);
            linearLayout.setElevation(m873d(8.0f));
            linearLayout.setOutlineProvider(new C0364w(0, this));
            linearLayout.setClipToOutline(true);
            TextView textView = new TextView(context);
            textView.setTypeface((Typeface) this.f1887q.getValue());
            textView.setTextSize(17.0f);
            textView.setTextColor(Color.parseColor("#ADC6FF"));
            textView.setGravity(17);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.setMarginEnd(m873d(10.0f));
            textView.setLayoutParams(layoutParams3);
            this.f1877g = textView;
            linearLayout.addView(textView);
            ImageView imageView = new ImageView(context);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(m873d(20.0f), m873d(20.0f));
            layoutParams4.setMarginEnd(m873d(10.0f));
            imageView.setLayoutParams(layoutParams4);
            imageView.setVisibility(8);
            this.f1878h = imageView;
            linearLayout.addView(imageView);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(13.5f);
            textView2.setTextColor(-1);
            textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
            textView2.setMaxLines(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setIncludeFontPadding(false);
            textView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.f1879i = textView2;
            linearLayout.addView(textView2);
            View view = new View(context);
            int iM873d3 = m873d(5.0f);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(Color.parseColor("#ADC6FF"));
            view.setBackground(gradientDrawable2);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(iM873d3, iM873d3);
            layoutParams5.gravity = 16;
            layoutParams5.setMarginStart(m873d(6.0f));
            view.setLayoutParams(layoutParams5);
            linearLayout.addView(view);
            frameLayout2.addView(linearLayout);
            frameLayout.addView(frameLayout2);
            this.f1876f = frameLayout2;
            this.f1874d = frameLayout;
            try {
                WindowManager windowManager = this.f1873c;
                if (windowManager != null) {
                    windowManager.addView(frameLayout, layoutParams);
                }
                this.f1880j = true;
            } catch (Exception e2) {
                AbstractC0025a.m54p("Failed adding ActionPulseHud overlay to WindowManager: ", e2.getMessage(), "DroidLab.ActionPulseHud", e2);
                this.f1880j = false;
                this.f1874d = null;
                this.f1875e = null;
                this.f1876f = null;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final SharedPreferences m875f() {
        SharedPreferences sharedPreferences = this.f1871a.getSharedPreferences("FlutterSharedPreferences", 0);
        AbstractC3284h.m5897d(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: h */
    public final SharedPreferences m876h() {
        SharedPreferences sharedPreferences = this.f1871a.getSharedPreferences("droidlab_prefs", 0);
        AbstractC3284h.m5897d(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0071  */
    /* JADX INFO: renamed from: i */
    public final float m877i() {
        Float fM1030X;
        float fFloatValue;
        Object obj = m875f().getAll().get("flutter.action_pulse_offset_y");
        if (obj == null && (obj = m875f().getAll().get("action_pulse_offset_y")) == null && (obj = m875f().getAll().get("flutter.feature_config_action_pulse_offset_y")) == null && (obj = m876h().getAll().get("feature_config_action_pulse_offset_y")) == null && (obj = m876h().getAll().get("action_pulse_offset_y")) == null) {
            fFloatValue = 54.0f;
        } else if (obj instanceof Number) {
            fFloatValue = ((Number) obj).floatValue();
        } else if (!(obj instanceof String) || (fM1030X = AbstractC0443m.m1030X(AbstractC0437g.m1021t0((String) obj, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu"))) == null) {
            fFloatValue = 54.0f;
        } else {
            fFloatValue = fM1030X.floatValue();
        }
        return AbstractC3457a.m6058o(fFloatValue, 16.0f, 180.0f);
    }

    /* JADX INFO: renamed from: j */
    public final String m878j() {
        String lowerCase = m880l("action_pulse_position", "top").toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m879k(String str) {
        Object obj = m875f().getAll().get("flutter.".concat(str));
        if (obj != null || (obj = m875f().getAll().get(str)) != null || (obj = m875f().getAll().get("flutter.feature_config_".concat(str))) != null || (obj = m876h().getAll().get("feature_config_".concat(str))) != null || (obj = m876h().getAll().get(str)) != null) {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if (obj instanceof String) {
                return ((String) obj).equalsIgnoreCase("true");
            }
            return ((obj instanceof Number) && ((Number) obj).intValue() == 0) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final String m880l(String str, String str2) {
        Object obj = m875f().getAll().get("flutter.".concat(str));
        return (obj == null && (obj = m875f().getAll().get(str)) == null && (obj = m875f().getAll().get("flutter.feature_config_".concat(str))) == null && (obj = m876h().getAll().get("feature_config_".concat(str))) == null && (obj = m876h().getAll().get(str)) == null) ? str2 : obj.toString();
    }

    /* JADX INFO: renamed from: m */
    public final long m881m() {
        String lowerCase = m880l("action_pulse_timing", "balanced").toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1249497187:
                return !lowerCase.equals("gentle") ? 1500L : 2000L;
            case -898026669:
                return !lowerCase.equals("snappy") ? 1500L : 1000L;
            case 3135580:
                return !lowerCase.equals("fast") ? 1500L : 1000L;
            case 3314548:
                return !lowerCase.equals("lazy") ? 1500L : 2000L;
            case 3533313:
                return !lowerCase.equals("slow") ? 1500L : 2000L;
            case 107947501:
                return !lowerCase.equals("quick") ? 1500L : 1000L;
            case 1090497327:
                return !lowerCase.equals("relaxed") ? 1500L : 2000L;
            default:
                return 1500L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX INFO: renamed from: n */
    public final void m882n(String str, String str2) {
        boolean z4;
        boolean zBooleanValue;
        AbstractC3284h.m5898e(str, "actionId");
        Context context = this.f1871a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences.contains("service_active")) {
            z4 = sharedPreferences.getBoolean("service_active", false);
        } else {
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("FlutterSharedPreferences", 0);
            if (sharedPreferences2.contains("flutter.service_active")) {
                z4 = sharedPreferences2.getBoolean("flutter.service_active", false);
            } else {
                z4 = sharedPreferences2.contains("flutter.master_active") ? sharedPreferences2.getBoolean("flutter.master_active", false) : false;
            }
        }
        if (z4) {
            if (m879k("action_pulse_pill_enabled") || m879k("action_pulse_wavy_overlay_enabled")) {
                Object obj = m875f().getAll().get("flutter.feature_action_pulse");
                if (obj == null) {
                    obj = m875f().getAll().get("feature_action_pulse");
                }
                if (!(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) {
                    Object obj2 = m876h().getAll().get("feature_action_pulse");
                    if (obj2 instanceof Boolean) {
                        Boolean bool = (Boolean) obj2;
                        if (!bool.booleanValue() && AbstractC3284h.m5894a(obj, Boolean.TRUE) && (m879k("action_pulse_pill_enabled") || m879k("action_pulse_wavy_overlay_enabled"))) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = true;
                    }
                } else {
                    zBooleanValue = false;
                }
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                if ((str.length() == 0) || str.equals("NONE") || AbstractC0437g.m1009h0(str, "SEEK", true)) {
                    return;
                }
                boolean zM879k = m879k("action_pulse_pill_enabled");
                boolean zM879k2 = m879k("action_pulse_wavy_overlay_enabled");
                if (zM879k || zM879k2) {
                    this.f1872b.post(new RunnableC0108e(this, str, str2, 4));
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m883o(String str, String str2, String str3) {
        this.f1872b.post(new RunnableC0088N(this, str, str2, str3, 1));
    }

    /* JADX INFO: renamed from: p */
    public final void m884p(String str, String str2, boolean z4, String str3) {
        String lowerCase;
        try {
            m874e();
            FrameLayout frameLayout = this.f1874d;
            if (frameLayout == null) {
                return;
            }
            m870a();
            boolean z5 = z4 || m879k("action_pulse_pill_enabled");
            boolean z6 = z4 || m879k("action_pulse_wavy_overlay_enabled");
            if (str3 == null) {
                lowerCase = m880l("action_pulse_overlay_style", "plasma_crest").toLowerCase(Locale.ROOT);
                AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = str3;
            }
            long jM881m = m881m();
            if (z6) {
                C0360v c0360v = this.f1875e;
                if (c0360v != null) {
                    boolean z7 = !m878j().equals("bottom");
                    float fM877i = m877i();
                    String lowerCase2 = lowerCase.toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                    c0360v.f1811u = lowerCase2;
                    c0360v.f1812v = z7;
                    c0360v.f1813w = fM877i;
                    c0360v.invalidate();
                }
                C0360v c0360v2 = this.f1875e;
                if (c0360v2 != null) {
                    c0360v2.setVisibility(0);
                }
                C0360v c0360v3 = this.f1875e;
                if (c0360v3 != null) {
                    c0360v3.m850e(0.0f);
                }
            } else {
                C0360v c0360v4 = this.f1875e;
                if (c0360v4 != null) {
                    c0360v4.setVisibility(8);
                }
                C0360v c0360v5 = this.f1875e;
                if (c0360v5 != null) {
                    c0360v5.m850e(0.0f);
                }
            }
            if (z5) {
                m872c(str, str2);
                FrameLayout frameLayout2 = this.f1876f;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
            } else {
                FrameLayout frameLayout3 = this.f1876f;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(8);
                }
            }
            frameLayout.setVisibility(0);
            this.f1881k = true;
            if (z6) {
                m886r(jM881m);
            }
            Handler handler = this.f1872b;
            if (z5) {
                m885q(jM881m);
            } else {
                handler.postDelayed(this.f1884n, jM881m);
            }
            handler.postDelayed(this.f1886p, jM881m + 800);
        } catch (Exception e2) {
            Log.e("DroidLab.ActionPulseHud", "Error presenting ActionPulseHud: " + e2.getMessage(), e2);
            m871b();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m885q(long j4) {
        FrameLayout frameLayout = this.f1876f;
        if (frameLayout == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f1882l;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
        this.f1882l = null;
        boolean zEquals = m878j().equals("bottom");
        float fM873d = m873d(m877i());
        float fM873d2 = m873d(40.0f);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        int i4 = 1;
        int i5 = 0;
        if (layoutParams2 != null) {
            layoutParams2.gravity = (!zEquals ? 48 : 80) | 1;
            int i6 = !zEquals ? (int) fM873d : 0;
            int i7 = !zEquals ? 0 : (int) fM873d;
            if (layoutParams2.topMargin != i6 || layoutParams2.bottomMargin != i7) {
                layoutParams2.topMargin = i6;
                layoutParams2.bottomMargin = i7;
                frameLayout.setLayoutParams(layoutParams2);
            }
        }
        float f = j4;
        long jM6060q = AbstractC3457a.m6060q((long) (0.22f * f), 200L, 400L);
        long jMax = Math.max(100L, j4 - AbstractC3457a.m6060q((long) (f * 0.18f), 180L, 350L));
        if (frameLayout.getVisibility() != 0 || frameLayout.getAlpha() <= 0.65f) {
            if (!zEquals) {
                fM873d2 = -fM873d2;
            }
            frameLayout.setTranslationY(fM873d2);
            frameLayout.setScaleX(0.7f);
            frameLayout.setScaleY(0.7f);
            frameLayout.setAlpha(0.0f);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(jM6060q);
            valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator(1.08f));
            valueAnimatorOfFloat.addUpdateListener(new C0352t(frameLayout, fM873d2, i5));
            valueAnimatorOfFloat.addListener(new C0372y(this, frameLayout, 1));
            this.f1882l = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        } else {
            frameLayout.setTranslationY(0.0f);
            frameLayout.setAlpha(1.0f);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.92f, 1.05f, 1.0f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.setInterpolator(new OvershootInterpolator(1.2f));
            valueAnimatorOfFloat2.addUpdateListener(new C0348s(i4, frameLayout));
            valueAnimatorOfFloat2.addListener(new C0372y(this, frameLayout, 0));
            this.f1882l = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.start();
        }
        this.f1872b.postDelayed(this.f1884n, jMax);
    }

    /* JADX INFO: renamed from: r */
    public final void m886r(long j4) {
        C0360v c0360v = this.f1875e;
        if (c0360v == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f1883m;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
        this.f1883m = null;
        c0360v.setVisibility(0);
        c0360v.m850e(0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j4);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.15f));
        valueAnimatorOfFloat.addUpdateListener(new C0348s(0, c0360v));
        valueAnimatorOfFloat.addListener(new C0320m(c0360v, 1, this));
        this.f1883m = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }
}
