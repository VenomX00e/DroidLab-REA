package p018D2;

import android.animation.ValueAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.Toast;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p005B.AbstractC0025a;
import p009B3.C0044d;
import p013C2.AbstractC0100a;
import p013C2.C0112g;
import p013C2.RunnableC0095V;
import p106Y2.AbstractC1489d;
import p152i3.C2239f;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC0345r0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: d0 */
    public static long f1690d0 = 0;

    /* JADX INFO: renamed from: e0 */
    public static float f1691e0 = 0.0f;

    /* JADX INFO: renamed from: f0 */
    public static float f1692f0 = 0.0f;

    /* JADX INFO: renamed from: g0 */
    public static String f1693g0 = "";

    /* JADX INFO: renamed from: h0 */
    public static int f1694h0;

    /* JADX INFO: renamed from: A */
    public final String f1695A;

    /* JADX INFO: renamed from: B */
    public final boolean f1696B;

    /* JADX INFO: renamed from: C */
    public final boolean f1697C;

    /* JADX INFO: renamed from: D */
    public boolean f1698D;

    /* JADX INFO: renamed from: E */
    public boolean f1699E;

    /* JADX INFO: renamed from: F */
    public boolean f1700F;

    /* JADX INFO: renamed from: G */
    public C0044d f1701G;

    /* JADX INFO: renamed from: H */
    public Integer f1702H;

    /* JADX INFO: renamed from: I */
    public int f1703I;

    /* JADX INFO: renamed from: J */
    public final long f1704J;

    /* JADX INFO: renamed from: K */
    public final float f1705K;

    /* JADX INFO: renamed from: L */
    public final float f1706L;

    /* JADX INFO: renamed from: M */
    public final Handler f1707M;

    /* JADX INFO: renamed from: N */
    public final long f1708N;

    /* JADX INFO: renamed from: O */
    public final float f1709O;

    /* JADX INFO: renamed from: P */
    public float f1710P;

    /* JADX INFO: renamed from: Q */
    public float f1711Q;

    /* JADX INFO: renamed from: R */
    public Runnable f1712R;

    /* JADX INFO: renamed from: S */
    public final RunnableC0341q0 f1713S;

    /* JADX INFO: renamed from: T */
    public VelocityTracker f1714T;

    /* JADX INFO: renamed from: U */
    public float f1715U;

    /* JADX INFO: renamed from: V */
    public float f1716V;

    /* JADX INFO: renamed from: W */
    public long f1717W;

    /* JADX INFO: renamed from: X */
    public final float f1718X;

    /* JADX INFO: renamed from: Y */
    public final float f1719Y;

    /* JADX INFO: renamed from: Z */
    public Toast f1720Z;

    /* JADX INFO: renamed from: a0 */
    public long f1721a0;

    /* JADX INFO: renamed from: b0 */
    public String f1722b0;

    /* JADX INFO: renamed from: c0 */
    public final RunnableC0341q0 f1723c0;

    /* JADX INFO: renamed from: i */
    public final Context f1724i;

    /* JADX INFO: renamed from: j */
    public final C0112g f1725j;

    /* JADX INFO: renamed from: k */
    public final String f1726k;

    /* JADX INFO: renamed from: l */
    public final String f1727l;

    /* JADX INFO: renamed from: m */
    public final C0207M1 f1728m;

    /* JADX INFO: renamed from: n */
    public final int f1729n;

    /* JADX INFO: renamed from: o */
    public final String f1730o;

    /* JADX INFO: renamed from: p */
    public final String f1731p;

    /* JADX INFO: renamed from: q */
    public final String f1732q;

    /* JADX INFO: renamed from: r */
    public final String f1733r;

    /* JADX INFO: renamed from: s */
    public final String f1734s;

    /* JADX INFO: renamed from: t */
    public final String f1735t;

    /* JADX INFO: renamed from: u */
    public final String f1736u;

    /* JADX INFO: renamed from: v */
    public final String f1737v;

    /* JADX INFO: renamed from: w */
    public final String f1738w;

    /* JADX INFO: renamed from: x */
    public final String f1739x;

    /* JADX INFO: renamed from: y */
    public final String f1740y;

    /* JADX INFO: renamed from: z */
    public final String f1741z;

    public ViewOnTouchListenerC0345r0(Context context, C0112g c0112g, String str, String str2, C0207M1 c0207m1, int i4) {
        AbstractC3284h.m5898e(c0112g, "actionExecutor");
        this.f1724i = context;
        this.f1725j = c0112g;
        this.f1726k = str;
        this.f1727l = str2;
        this.f1728m = c0207m1;
        this.f1729n = i4;
        this.f1730o = c0207m1.f693e;
        this.f1731p = c0207m1.f694f;
        this.f1732q = c0207m1.f695g;
        this.f1733r = c0207m1.f696h;
        this.f1734s = c0207m1.f697i;
        String str3 = c0207m1.f698j;
        this.f1735t = str3;
        String str4 = c0207m1.f699k;
        this.f1736u = str4;
        String str5 = c0207m1.f700l;
        this.f1737v = str5;
        String str6 = c0207m1.f701m;
        this.f1738w = str6;
        String str7 = c0207m1.f702n;
        this.f1739x = str7;
        String str8 = c0207m1.f703o;
        this.f1740y = str8;
        String str9 = c0207m1.f704p;
        this.f1741z = str9;
        String str10 = c0207m1.f705q;
        this.f1695A = str10;
        boolean z4 = true;
        boolean z5 = (str7.equals("NONE") && str8.equals("NONE") && str9.equals("NONE") && str10.equals("NONE")) ? false : true;
        this.f1696B = z5;
        if (str3.equals("NONE") && str4.equals("NONE") && str5.equals("NONE") && str6.equals("NONE") && !z5) {
            z4 = false;
        }
        this.f1697C = z4;
        this.f1704J = 280L;
        this.f1705K = m827a(40.0f);
        this.f1706L = m827a(100.0f);
        this.f1707M = new Handler(Looper.getMainLooper());
        this.f1708N = 350L;
        this.f1709O = m827a(80.0f);
        this.f1713S = new RunnableC0341q0(this, 0);
        this.f1718X = m827a(36.0f);
        this.f1719Y = 180.0f;
        this.f1723c0 = new RunnableC0341q0(this, 1);
    }

    /* JADX INFO: renamed from: a */
    public final float m827a(float f) {
        return (this.f1729n / 160.0f) * f;
    }

    /* JADX INFO: renamed from: b */
    public final void m828b(String str, String str2) {
        if (AbstractC3284h.m5894a(str, "OPEN_SHORTCUTS_DRAWER")) {
            C0246W1 c0246w1 = C0246W1.f946l;
            if (c0246w1 != null) {
                c0246w1.f953g.post(new RunnableC0095V(c0246w1, 11, this.f1726k));
                return;
            }
            return;
        }
        String string = this.f1724i.getSharedPreferences("droidlab_prefs", 0).getString("feature_config_side_sense_" + this.f1727l + "_on_" + str2 + "_extra", null);
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService != null) {
            gestureDetectionService.m4095E("side_sense", str, string);
        } else {
            C0112g.m254k(this.f1725j, str, string, 4);
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m829c(String str) {
        if (!str.equals("ADAPTIVE_VOLUME")) {
            return str;
        }
        Object systemService = this.f1724i.getApplicationContext().getSystemService("audio");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        return (audioManager.getMode() == 2 || audioManager.getMode() == 3) ? "CALL_VOLUME" : "MEDIA_VOLUME";
    }

    /* JADX INFO: renamed from: d */
    public final String m830d(String str) {
        String strM829c = m829c(str);
        switch (strM829c.hashCode()) {
            case -1892835319:
                return !strM829c.equals("RING_VOLUME") ? "Volume" : "Ring Volume";
            case -581505238:
                return !strM829c.equals("SYSTEM_VOLUME") ? "Volume" : "System Volume";
            case 307798043:
                return !strM829c.equals("CALL_VOLUME") ? "Volume" : "Call Volume";
            case 603565288:
                return !strM829c.equals("ALARM_VOLUME") ? "Volume" : "Alarm Volume";
            case 905108469:
                return !strM829c.equals("MEDIA_VOLUME") ? "Volume" : "Media Volume";
            default:
                return "Volume";
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m831e(String str) {
        String strM829c = m829c(str);
        switch (strM829c.hashCode()) {
            case -1892835319:
                return !strM829c.equals("RING_VOLUME") ? 3 : 2;
            case -581505238:
                return !strM829c.equals("SYSTEM_VOLUME") ? 3 : 1;
            case 307798043:
                return !strM829c.equals("CALL_VOLUME") ? 3 : 0;
            case 603565288:
                return !strM829c.equals("ALARM_VOLUME") ? 3 : 4;
            case 905108469:
                strM829c.equals("MEDIA_VOLUME");
                return 3;
            default:
                return 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x026d  */
    /* JADX INFO: renamed from: f */
    public final void m832f() {
        long j4;
        long j5;
        Intent intent;
        C0044d c0044d;
        MediaMetadata metadata;
        PlaybackState playbackState;
        C0246W1 c0246w1;
        int i4;
        String string;
        String string2;
        Bitmap bitmap;
        Bitmap bitmap2;
        String str = this.f1730o;
        boolean zEquals = str.equals("MEDIA_SEEK");
        Context context = this.f1724i;
        int position = 0;
        if (zEquals || str.equals("ADAPTIVE_VOLUME")) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("FlutterSharedPreferences", 0);
            boolean z4 = sharedPreferences2.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences2.getBoolean("droidlab_is_premium", false);
            boolean z5 = sharedPreferences.getBoolean("is_trial_expired", false);
            long j6 = sharedPreferences.getLong("trial_start_time", 0L);
            try {
                j4 = 0;
                try {
                    j5 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
                } catch (Exception unused) {
                    j5 = j4;
                }
            } catch (Exception unused2) {
                j4 = 0;
            }
            if (j6 <= j4) {
                j6 = j5;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!z4 && (z5 || (j6 > j4 && jCurrentTimeMillis > j6 + 604800000))) {
                this.f1698D = false;
                Log.d("SideSense.Seek", "Block " + str + " - Trial Expired");
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(872415232);
                    launchIntentForPackage.putExtra("trial_expired_trigger", true);
                    launchIntentForPackage.putExtra("blocked_feature", "side_sense");
                    launchIntentForPackage.putExtra("blocked_action", str);
                    intent = launchIntentForPackage;
                } else {
                    intent = null;
                }
                if (intent != null) {
                    SharedPreferences.Editor editorEdit = context.getSharedPreferences("droidlab_prefs", 0).edit();
                    editorEdit.putBoolean("show_trial_expired_dialog", true);
                    editorEdit.putString("blocked_feature", "side_sense");
                    editorEdit.putString("blocked_action", str);
                    editorEdit.apply();
                    if (!MainActivity.f6824U) {
                        context.startActivity(intent);
                        return;
                    }
                    MainActivity mainActivity = MainActivity.f6823T;
                    if (mainActivity != null) {
                        mainActivity.m4130u("side_sense", str);
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            j4 = 0;
        }
        if (str.equals("MEDIA_SEEK")) {
            C0246W1 c0246w2 = C0246W1.f946l;
            if (c0246w2 == null) {
                return;
            }
            MediaController mediaControllerM600f = c0246w2.m600f();
            Handler handler = this.f1707M;
            if (mediaControllerM600f == null) {
                this.f1698D = false;
                handler.post(new RunnableC0341q0(this, 4));
                return;
            }
            MediaMetadata metadata2 = mediaControllerM600f.getMetadata();
            long j7 = metadata2 != null ? metadata2.getLong("android.media.metadata.DURATION") : -1L;
            if (j7 <= j4) {
                this.f1698D = false;
                handler.post(new RunnableC0341q0(this, 5));
                return;
            }
            this.f1701G = new C0044d(0, (int) j7, 1);
            PlaybackState playbackState2 = mediaControllerM600f.getPlaybackState();
            Integer numValueOf = playbackState2 != null ? Integer.valueOf((int) playbackState2.getPosition()) : 0;
            this.f1702H = numValueOf;
            this.f1703I = numValueOf.intValue();
            MediaMetadata metadata3 = mediaControllerM600f.getMetadata();
            if (metadata3 == null || (string = metadata3.getString("android.media.metadata.TITLE")) == null) {
                string = "Media";
            }
            String str2 = string;
            MediaMetadata metadata4 = mediaControllerM600f.getMetadata();
            if (metadata4 == null || (string2 = metadata4.getString("android.media.metadata.ARTIST")) == null) {
                string2 = "Unknown Artist";
            }
            String str3 = string2;
            MediaMetadata metadata5 = mediaControllerM600f.getMetadata();
            if (metadata5 == null || (bitmap2 = metadata5.getBitmap("android.media.metadata.ALBUM_ART")) == null) {
                MediaMetadata metadata6 = mediaControllerM600f.getMetadata();
                bitmap = metadata6 != null ? metadata6.getBitmap("android.media.metadata.ART") : null;
            } else {
                bitmap = bitmap2;
            }
            c0246w2.f953g.post(new RunnableC0242V1(c0246w2, bitmap, str2, str3, j7, this.f1703I));
            m833g();
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1840496109) {
            c0044d = iHashCode != -1698425761 ? new C0044d(0, 255, 1) : new C0044d(0, 255, 1);
        } else if (str.equals("MEDIA_SEEK")) {
            C0246W1 c0246w3 = C0246W1.f946l;
            MediaController mediaControllerM600f2 = c0246w3 != null ? c0246w3.m600f() : null;
            long j8 = (mediaControllerM600f2 == null || (metadata = mediaControllerM600f2.getMetadata()) == null) ? -1L : metadata.getLong("android.media.metadata.DURATION");
            c0044d = new C0044d(0, j8 > j4 ? (int) j8 : 100, 1);
        } else {
            int iM831e = m831e(str);
            Object systemService = context.getApplicationContext().getSystemService("audio");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            c0044d = new C0044d(0, ((AudioManager) systemService).getStreamMaxVolume(iM831e), 1);
        }
        this.f1701G = c0044d;
        int iHashCode2 = str.hashCode();
        if (iHashCode2 != -1840496109) {
            if (iHashCode2 != -1698425761) {
                if (iHashCode2 == 1133254737 && str.equals("BRIGHTNESS")) {
                    try {
                        i4 = Settings.System.getInt(context.getContentResolver(), "screen_brightness");
                    } catch (Exception unused3) {
                        i4 = 128;
                    }
                    position = i4;
                } else {
                    int iM831e2 = m831e(str);
                    Object systemService2 = context.getApplicationContext().getSystemService("audio");
                    AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
                    position = ((AudioManager) systemService2).getStreamVolume(iM831e2);
                }
            } else if (str.equals("CALMSCREEN_INTENSITY")) {
                i4 = 180;
                try {
                    i4 = context.getSharedPreferences("calmscreen_prefs", 0).getInt("dim_alpha", 180);
                } catch (Exception unused4) {
                }
                position = i4;
            } else {
                int iM831e3 = m831e(str);
                Object systemService3 = context.getApplicationContext().getSystemService("audio");
                AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.media.AudioManager");
                position = ((AudioManager) systemService3).getStreamVolume(iM831e3);
            }
        } else if (str.equals("MEDIA_SEEK")) {
            C0246W1 c0246w4 = C0246W1.f946l;
            MediaController mediaControllerM600f3 = c0246w4 != null ? c0246w4.m600f() : null;
            if (mediaControllerM600f3 != null && (playbackState = mediaControllerM600f3.getPlaybackState()) != null) {
                position = (int) playbackState.getPosition();
            }
        } else {
            int iM831e4 = m831e(str);
            Object systemService4 = context.getApplicationContext().getSystemService("audio");
            AbstractC3284h.m5896c(systemService4, "null cannot be cast to non-null type android.media.AudioManager");
            position = ((AudioManager) systemService4).getStreamVolume(iM831e4);
        }
        this.f1702H = Integer.valueOf(position);
        this.f1703I = position;
        m833g();
        if (str.equals("BRIGHTNESS") && this.f1728m.f709u && (c0246w1 = C0246W1.f946l) != null) {
            C0236U c0236u = c0246w1.f955i;
            c0236u.getClass();
            RunnableC0217P runnableC0217P = new RunnableC0217P(position, 1, c0236u);
            if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
                runnableC0217P.run();
            } else {
                c0236u.f880b.post(runnableC0217P);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m833g() {
        Vibrator defaultVibrator;
        int i4 = this.f1728m.f706r;
        Context context = this.f1724i;
        String string = context.getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter.feature_config_haptic_profile", "Default Pulse");
        if (!(string != null ? string : "Default Pulse").equals("Silent") && i4 > 0) {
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
                defaultVibrator.vibrate(VibrationEffect.createOneShot(i4, -1));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m834h(String str) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0095V(this, 6, str));
    }

    /* JADX INFO: renamed from: i */
    public final void m835i(int i4) {
        boolean z4;
        C0246W1 c0246w1;
        MediaController mediaControllerM600f;
        String string;
        String string2;
        Bitmap bitmap;
        String str = "com.lightsourcelabs.calmscreen.debug";
        C0207M1 c0207m1 = this.f1728m;
        boolean z5 = c0207m1.f707s;
        String str2 = this.f1730o;
        if (str2.equals("MEDIA_SEEK")) {
            C0246W1 c0246w2 = C0246W1.f946l;
            if (c0246w2 == null || (mediaControllerM600f = c0246w2.m600f()) == null) {
                return;
            }
            long j4 = i4;
            mediaControllerM600f.getTransportControls().seekTo(j4);
            MediaMetadata metadata = mediaControllerM600f.getMetadata();
            long j5 = metadata != null ? metadata.getLong("android.media.metadata.DURATION") : -1L;
            MediaMetadata metadata2 = mediaControllerM600f.getMetadata();
            if (metadata2 == null || (string = metadata2.getString("android.media.metadata.TITLE")) == null) {
                string = "Media";
            }
            String str3 = string;
            MediaMetadata metadata3 = mediaControllerM600f.getMetadata();
            if (metadata3 == null || (string2 = metadata3.getString("android.media.metadata.ARTIST")) == null) {
                string2 = "Unknown Artist";
            }
            String str4 = string2;
            MediaMetadata metadata4 = mediaControllerM600f.getMetadata();
            if (metadata4 == null || (bitmap = metadata4.getBitmap("android.media.metadata.ALBUM_ART")) == null) {
                MediaMetadata metadata5 = mediaControllerM600f.getMetadata();
                bitmap = metadata5 != null ? metadata5.getBitmap("android.media.metadata.ART") : null;
            }
            c0246w2.f953g.post(new RunnableC0242V1(c0246w2, bitmap, str3, str4, j5, j4));
            return;
        }
        boolean zEquals = str2.equals("CALMSCREEN_INTENSITY");
        boolean z6 = true;
        Context context = this.f1724i;
        if (zEquals) {
            try {
                context.getPackageManager().getPackageInfo("com.lightsourcelabs.calmscreen", 0);
                z4 = true;
            } catch (Exception unused) {
                z4 = false;
            }
            try {
                context.getPackageManager().getPackageInfo("com.lightsourcelabs.calmscreen.debug", 0);
            } catch (Exception unused2) {
                z6 = false;
            }
            if (!z4 && !z6) {
                if (z5) {
                    m834h("CalmScreen is not installed");
                    return;
                }
                return;
            }
            if (!z6) {
                if (!z4) {
                    return;
                } else {
                    str = "com.lightsourcelabs.calmscreen";
                }
            }
            try {
                Intent intent = new Intent("com.calmscreen.ACTION_SET_INTENSITY");
                intent.putExtra("dim_alpha", i4);
                intent.setPackage(str);
                intent.setComponent(new ComponentName(str, "com.lightsourcelabs.calmscreen.receiver.CalmIntegrationReceiver"));
                intent.addFlags(32);
                intent.addFlags(268435456);
                context.sendBroadcast(intent);
            } catch (Exception e2) {
                AbstractC0025a.m60v("Failed to broadcast CalmScreen intensity: ", e2.getMessage(), "SideSense.Touch");
            }
            this.f1703I = i4;
            if (z5) {
                m834h("CalmScreen: " + ((i4 * 100) / 255) + "%");
                return;
            }
            return;
        }
        if (str2.equals("BRIGHTNESS")) {
            if (Settings.System.canWrite(context)) {
                try {
                    Settings.System.putInt(context.getContentResolver(), "screen_brightness_mode", 0);
                    Settings.System.putInt(context.getContentResolver(), "screen_brightness", i4);
                    if (c0207m1.f709u && (c0246w1 = C0246W1.f946l) != null) {
                        C0236U c0236u = c0246w1.f955i;
                        c0236u.getClass();
                        RunnableC0217P runnableC0217P = new RunnableC0217P(i4, 0, c0236u);
                        if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
                            runnableC0217P.run();
                        } else {
                            c0236u.f880b.post(runnableC0217P);
                        }
                    }
                    this.f1703I = i4;
                    if (z5) {
                        m834h("Brightness: " + ((i4 * 100) / 255) + "%");
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    AbstractC0025a.m60v("Failed to write brightness: ", e4.getMessage(), "SideSense.Touch");
                    return;
                }
            }
            return;
        }
        int iM831e = m831e(str2);
        Object systemService = context.getApplicationContext().getSystemService("audio");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        try {
            int i5 = this.f1703I;
            if (i4 != i5) {
                int i6 = c0207m1.f708t ? 1 : 8;
                int i7 = i4 - i5;
                if (i7 > 0) {
                    for (int i8 = 0; i8 < i7; i8++) {
                        audioManager.adjustStreamVolume(iM831e, 1, i6);
                    }
                } else if (i7 < 0) {
                    int i9 = -i7;
                    for (int i10 = 0; i10 < i9; i10++) {
                        audioManager.adjustStreamVolume(iM831e, -1, i6);
                    }
                }
                this.f1703I = i4;
                if (z5) {
                    int streamMaxVolume = audioManager.getStreamMaxVolume(iM831e);
                    int i11 = streamMaxVolume > 0 ? (i4 * 100) / streamMaxVolume : 0;
                    m834h(m830d(str2) + ": " + i11 + "%");
                }
            }
        } catch (Exception e5) {
            AbstractC0025a.m60v("Failed to write volume: ", e5.getMessage(), "SideSense.Touch");
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:125:0x0204  */
    /* JADX WARN: Code duplicated, block: B:149:0x0235  */
    /* JADX WARN: Code duplicated, block: B:272:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:283:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:287:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:289:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:290:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:295:0x0506  */
    /* JADX WARN: Code duplicated, block: B:297:0x0509  */
    /* JADX WARN: Code duplicated, block: B:298:0x050c  */
    /* JADX WARN: Code duplicated, block: B:303:0x0520  */
    /* JADX WARN: Code duplicated, block: B:305:0x0523  */
    /* JADX WARN: Code duplicated, block: B:306:0x0526  */
    /* JADX WARN: Code duplicated, block: B:309:0x0531  */
    /* JADX WARN: Code duplicated, block: B:311:0x0536  */
    /* JADX WARN: Code duplicated, block: B:318:0x0553  */
    /* JADX WARN: Code duplicated, block: B:321:0x055e  */
    /* JADX WARN: Code duplicated, block: B:322:0x0568  */
    /* JADX WARN: Code duplicated, block: B:324:0x0572 A[PHI: r18
      0x0572: PHI (r18v6 float) = (r18v4 float), (r18v7 float), (r18v9 float) binds: [B:323:0x0570, B:319:0x055b, B:313:0x053b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:325:0x057c  */
    /* JADX WARN: Code duplicated, block: B:336:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:337:0x05db  */
    /* JADX WARN: Code duplicated, block: B:339:0x05de  */
    /* JADX WARN: Code duplicated, block: B:357:0x0632  */
    /* JADX WARN: Code duplicated, block: B:359:0x064a  */
    /* JADX WARN: Code duplicated, block: B:377:0x069e  */
    /* JADX WARN: Code duplicated, block: B:379:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:382:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:384:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:399:0x0712  */
    /* JADX WARN: Code duplicated, block: B:401:0x072a  */
    /* JADX WARN: Code duplicated, block: B:403:0x0732  */
    /* JADX WARN: Code duplicated, block: B:418:0x0776  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Object obj;
        int i4;
        boolean z4;
        float f;
        boolean z5;
        String str;
        boolean z6;
        String str2;
        float f4;
        float f5;
        Runnable runnable;
        Runnable runnable2;
        boolean z7;
        boolean z8;
        boolean z9;
        String str3;
        int iHashCode;
        C2239f c2239f;
        String str4;
        boolean z10;
        Runnable runnable3;
        Runnable runnable4;
        C0246W1 c0246w1;
        int rotation;
        float f6;
        int iIntValue;
        C0246W1 c0246w2;
        C0246W1 c0246w3;
        AbstractC3284h.m5898e(view, "v");
        AbstractC3284h.m5898e(motionEvent, "event");
        int action = motionEvent.getAction();
        boolean z11 = this.f1697C;
        long j4 = this.f1704J;
        String str5 = this.f1732q;
        RunnableC0341q0 runnableC0341q0 = this.f1713S;
        String str6 = this.f1733r;
        String str7 = this.f1730o;
        Handler handler = this.f1707M;
        String str8 = this.f1726k;
        if (action == 0) {
            VelocityTracker velocityTracker = this.f1714T;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            velocityTrackerObtain.addMovement(motionEvent);
            this.f1714T = velocityTrackerObtain;
            this.f1698D = false;
            this.f1699E = false;
            this.f1700F = false;
            this.f1701G = null;
            this.f1702H = null;
            this.f1710P = motionEvent.getRawX();
            this.f1711Q = motionEvent.getRawY();
            this.f1715U = motionEvent.getRawX();
            this.f1716V = motionEvent.getRawY();
            this.f1717W = SystemClock.uptimeMillis();
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            StringBuilder sb = new StringBuilder("[");
            sb.append(str8);
            sb.append("] ACTION_DOWN: rawX=");
            sb.append(rawX);
            sb.append(", rawY=");
            sb.append(rawY);
            sb.append(", onSeek=");
            sb.append(str7);
            sb.append(", onDoubleTap=");
            AbstractC0025a.m57s(sb, str5, ", onTripleTap=", str6, ", hasSwipes=");
            sb.append(z11);
            Log.d("SideSense.Touch", sb.toString());
            long jUptimeMillis = SystemClock.uptimeMillis() - f1690d0;
            if (!(((1L > jUptimeMillis ? 1 : (1L == jUptimeMillis ? 0 : -1)) <= 0 && (jUptimeMillis > j4 ? 1 : (jUptimeMillis == j4 ? 0 : -1)) <= 0) && AbstractC3284h.m5894a(f1693g0, str8) && ((float) Math.sqrt((double) AbstractC1489d.m2672v(motionEvent.getRawY(), f1692f0, motionEvent.getRawY() - f1692f0, (motionEvent.getRawX() - f1691e0) * (motionEvent.getRawX() - f1691e0)))) <= this.f1706L) || f1694h0 <= 0) {
                f1694h0 = 0;
            } else {
                Runnable runnable5 = this.f1712R;
                if (runnable5 != null) {
                    handler.removeCallbacks(runnable5);
                }
                this.f1712R = null;
            }
            if (AbstractC3284h.m5894a(this.f1734s, "NONE")) {
                return true;
            }
            handler.removeCallbacks(runnableC0341q0);
            handler.postDelayed(runnableC0341q0, this.f1708N);
            return true;
        }
        C0207M1 c0207m1 = this.f1728m;
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    return true;
                }
                VelocityTracker velocityTracker2 = this.f1714T;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                }
                this.f1714T = null;
                handler.removeCallbacks(runnableC0341q0);
                Runnable runnable6 = this.f1712R;
                if (runnable6 != null) {
                    handler.removeCallbacks(runnable6);
                }
                this.f1712R = null;
                f1694h0 = 0;
                f1690d0 = 0L;
                f1693g0 = "";
                if (this.f1698D && str7.equals("MEDIA_SEEK") && (c0246w3 = C0246W1.f946l) != null) {
                    c0246w3.f953g.post(new RunnableC0234T1(c0246w3, 1));
                }
                if (this.f1698D && str7.equals("BRIGHTNESS") && (c0246w2 = C0246W1.f946l) != null) {
                    C0236U c0236u = c0246w2.f955i;
                    c0236u.getClass();
                    RunnableC0209N runnableC0209N = new RunnableC0209N(c0236u, 0);
                    if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
                        runnableC0209N.run();
                    } else {
                        c0236u.f880b.post(runnableC0209N);
                    }
                }
                this.f1698D = false;
                return true;
            }
            VelocityTracker velocityTracker3 = this.f1714T;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
            float rawX2 = motionEvent.getRawX() - this.f1710P;
            float rawY2 = motionEvent.getRawY() - this.f1711Q;
            float fSqrt = (float) Math.sqrt((rawY2 * rawY2) + (rawX2 * rawX2));
            if (fSqrt > (this.f1698D ? m827a(15.0f) : this.f1709O) || this.f1698D) {
                handler.removeCallbacks(runnableC0341q0);
            }
            if (!str7.equals("NONE") && !this.f1698D && !this.f1700F && !this.f1699E && fSqrt > m827a(10.0f)) {
                float fAbs = Math.abs(rawX2);
                float fAbs2 = Math.abs(rawY2);
                boolean z12 = fAbs2 > fAbs;
                boolean z13 = fAbs > fAbs2;
                if (this.f1696B && fAbs >= m827a(6.0f) && fAbs2 >= m827a(6.0f)) {
                    z12 = false;
                } else if (!str8.equals("left") && !str8.equals("right")) {
                    z12 = z13;
                }
                if (z12) {
                    this.f1698D = true;
                    Runnable runnable7 = this.f1712R;
                    if (runnable7 != null) {
                        handler.removeCallbacks(runnable7);
                    }
                    this.f1712R = null;
                    f1694h0 = 0;
                    f1690d0 = 0L;
                    f1693g0 = "";
                    handler.removeCallbacks(runnableC0341q0);
                    m832f();
                } else if (z11) {
                    this.f1700F = true;
                }
            }
            if (!this.f1698D || this.f1699E) {
                return true;
            }
            Context context = this.f1724i;
            if (context.getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_config_side_sense_lock_orientation", false)) {
                Context context2 = TapAccessibilityService.f6868F;
                if (context2 == null) {
                    context2 = context;
                }
                Object systemService = context2.getSystemService("window");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                WindowManager windowManager = (WindowManager) systemService;
                if (Build.VERSION.SDK_INT >= 30) {
                    try {
                        Display display = context2.getDisplay();
                        if (display == null) {
                            display = windowManager.getDefaultDisplay();
                        }
                        rotation = display.getRotation();
                    } catch (Exception unused) {
                        rotation = windowManager.getDefaultDisplay().getRotation();
                    }
                } else {
                    rotation = windowManager.getDefaultDisplay().getRotation();
                }
            } else {
                rotation = 0;
            }
            float rawX3 = motionEvent.getRawX() - this.f1710P;
            float rawY3 = motionEvent.getRawY() - this.f1711Q;
            boolean z14 = context.getResources().getConfiguration().orientation == 2;
            if (str7.equals("MEDIA_SEEK")) {
                if (z14) {
                    if (str8.equals("left") || str8.equals("right")) {
                        if (rotation == 3) {
                            rawX3 = rawY3;
                        } else {
                            rawX3 = -rawY3;
                        }
                    } else if (rotation != 1) {
                        rawX3 = -rawX3;
                    }
                } else if (str8.equals("left") || str8.equals("right")) {
                    if (rotation == 2) {
                        rawX3 = rawY3;
                    } else {
                        rawX3 = -rawY3;
                    }
                } else if (rotation == 2) {
                    rawX3 = -rawX3;
                }
            } else if (str8.equals("left") || str8.equals("right")) {
                if (rotation == 2 || rotation == 3) {
                    rawX3 = rawY3;
                } else {
                    rawX3 = -rawY3;
                }
            } else if (rotation == 1 || rotation == 2) {
                rawX3 = -rawX3;
            }
            if (c0207m1.f710v) {
                rawX3 = -rawX3;
            }
            Integer num = this.f1702H;
            if (num == null) {
                return true;
            }
            int iIntValue2 = num.intValue();
            C0044d c0044d = this.f1701G;
            if (c0044d == null) {
                return true;
            }
            int i5 = c0044d.f107i;
            int i6 = c0044d.f108j;
            float f7 = c0207m1.f692d / 50.0f;
            float f8 = this.f1729n / 160.0f;
            int i7 = i6 - i5;
            if (i7 < 1) {
                i7 = 1;
            }
            if (str7.equals("BRIGHTNESS") || str7.equals("CALMSCREEN_INTENSITY")) {
                f6 = 350.0f;
            } else if (str7.equals("MEDIA_SEEK")) {
                f6 = 800.0f;
            } else {
                f6 = (str7.endsWith("_VOLUME") || str7.equals("ADAPTIVE_VOLUME") || i7 > 15) ? 600.0f : 500.0f;
            }
            int i8 = iIntValue2 + ((int) ((rawX3 * f7) / ((f6 * f8) / i7)));
            if (c0044d.isEmpty()) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: " + c0044d + '.');
            }
            if (i8 < ((Number) c0044d.m132c()).intValue()) {
                iIntValue = ((Number) c0044d.m132c()).intValue();
            } else {
                iIntValue = i8 > ((Number) c0044d.m131b()).intValue() ? ((Number) c0044d.m131b()).intValue() : i8;
            }
            if (iIntValue != this.f1703I) {
                m835i(iIntValue);
            }
            if (i8 >= i5 && i8 <= i6) {
                return true;
            }
            this.f1702H = Integer.valueOf(iIntValue);
            this.f1710P = motionEvent.getRawX();
            this.f1711Q = motionEvent.getRawY();
            return true;
        }
        handler.removeCallbacks(runnableC0341q0);
        VelocityTracker velocityTracker4 = this.f1714T;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEvent);
        }
        VelocityTracker velocityTracker5 = this.f1714T;
        if (velocityTracker5 != null) {
            velocityTracker5.computeCurrentVelocity(1000);
        }
        VelocityTracker velocityTracker6 = this.f1714T;
        final float yVelocity = velocityTracker6 != null ? velocityTracker6.getYVelocity() : 0.0f;
        float rawX4 = motionEvent.getRawX() - this.f1710P;
        float rawY4 = motionEvent.getRawY() - this.f1711Q;
        float fSqrt2 = (float) Math.sqrt((rawY4 * rawY4) + (rawX4 * rawX4));
        float rawX5 = motionEvent.getRawX();
        float rawY5 = motionEvent.getRawY();
        boolean z15 = this.f1698D;
        boolean z16 = this.f1699E;
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(str8);
        sb2.append("] ACTION_UP: rawX=");
        sb2.append(rawX5);
        sb2.append(", rawY=");
        sb2.append(rawY5);
        sb2.append(", totalDrift=");
        sb2.append(fSqrt2);
        sb2.append("px (tapSlopPx=");
        float f9 = this.f1705K;
        sb2.append(f9);
        sb2.append("px), isSeeking=");
        sb2.append(z15);
        sb2.append(", isGestureDone=");
        sb2.append(z16);
        Log.d("SideSense.Touch", sb2.toString());
        if (this.f1698D) {
            this.f1698D = false;
            m833g();
            Runnable runnable8 = this.f1712R;
            if (runnable8 != null) {
                handler.removeCallbacks(runnable8);
            }
            if (str7.equals("BRIGHTNESS") && c0207m1.f709u && (c0246w1 = C0246W1.f946l) != null) {
                final int i9 = this.f1703I;
                final C0236U c0236u2 = c0246w1.f955i;
                c0236u2.getClass();
                Runnable runnable9 = new Runnable() { // from class: D2.O
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0236U c0236u3 = c0236u2;
                        float f10 = yVelocity;
                        int i10 = i9;
                        try {
                            if (c0236u3.f886h) {
                                if (Math.abs(f10) > 500.0f) {
                                    int iM6059p = AbstractC3457a.m6059p(((int) ((-f10) * 0.05f)) + i10, 0, 255);
                                    ValueAnimator valueAnimator = c0236u3.f890l;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i10, iM6059p);
                                    valueAnimatorOfInt.setDuration(240L);
                                    valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator(1.8f));
                                    valueAnimatorOfInt.addUpdateListener(new C0348s(2, c0236u3));
                                    valueAnimatorOfInt.start();
                                    c0236u3.f890l = valueAnimatorOfInt;
                                }
                                Handler handler2 = c0236u3.f880b;
                                RunnableC0209N runnableC0209N2 = c0236u3.f891m;
                                handler2.removeCallbacks(runnableC0209N2);
                                handler2.postDelayed(runnableC0209N2, 1400L);
                            }
                        } catch (Exception e2) {
                            AbstractC0025a.m60v("Error onSeekReleased: ", e2.getMessage(), "BrightnessSliderHud");
                        }
                    }
                };
                if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
                    runnable9.run();
                } else {
                    c0236u2.f880b.post(runnable9);
                }
            }
            AbstractC0025a.m55q("[", str8, "] Seek gesture completed. Consuming touch event.", "SideSense.Touch");
            VelocityTracker velocityTracker7 = this.f1714T;
            if (velocityTracker7 != null) {
                velocityTracker7.recycle();
            }
            this.f1714T = null;
            return true;
        }
        if (this.f1699E) {
            VelocityTracker velocityTracker8 = this.f1714T;
            if (velocityTracker8 != null) {
                velocityTracker8.recycle();
            }
            this.f1714T = null;
            return true;
        }
        float rawX6 = motionEvent.getRawX() - this.f1715U;
        float rawY6 = motionEvent.getRawY() - this.f1716V;
        long jUptimeMillis2 = SystemClock.uptimeMillis() - this.f1717W;
        if (jUptimeMillis2 < 1) {
            jUptimeMillis2 = 1;
        }
        float f10 = jUptimeMillis2;
        float f11 = (rawX6 / f10) * 1000.0f;
        float f12 = (rawY6 / f10) * 1000.0f;
        float fSqrt3 = (float) Math.sqrt((f12 * f12) + (f11 * f11));
        if (((float) Math.sqrt((rawY6 * rawY6) + (rawX6 * rawX6))) <= this.f1718X || !z11) {
            obj = "NONE";
        } else {
            double degrees = Math.toDegrees(Math.atan2(rawY6, rawX6));
            if (degrees < 0.0d) {
                degrees += 360.0d;
            }
            if (22.5d <= degrees && degrees <= 67.5d) {
                z4 = true;
            } else {
                if (112.5d <= degrees && degrees <= 157.5d) {
                    z4 = true;
                } else {
                    if (202.5d <= degrees && degrees <= 247.5d) {
                        z4 = true;
                    } else {
                        if (292.5d <= degrees && degrees <= 337.5d) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                }
            }
            if (z4) {
                f = rawX6;
                if (Math.abs(rawX6) >= m827a(12.0f) && Math.abs(rawY6) >= m827a(12.0f)) {
                    z5 = true;
                }
                str = this.f1737v;
                z6 = z5;
                String str9 = this.f1738w;
                str2 = this.f1735t;
                String str10 = this.f1736u;
                f4 = this.f1719Y;
                if (z6) {
                    if (22.5d <= degrees || degrees > 67.5d) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        str3 = "down_right";
                    } else {
                        if (112.5d <= degrees || degrees > 157.5d) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        if (z8) {
                            str3 = "down_left";
                        } else {
                            if (202.5d <= degrees || degrees > 247.5d) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            if (z9) {
                                str3 = "up_left";
                            } else {
                                str3 = "up_right";
                            }
                        }
                    }
                    iHashCode = str3.hashCode();
                    if (iHashCode != -238734549) {
                        f5 = f4;
                        if (str3.equals("up_left")) {
                            c2239f = new C2239f(this.f1739x, "swipe_up_left");
                        } else {
                            c2239f = new C2239f(this.f1740y, "swipe_up_right");
                        }
                    } else if (iHashCode == 1300613508) {
                        f5 = f4;
                        if (str3.equals("down_left")) {
                            c2239f = new C2239f(this.f1741z, "swipe_down_left");
                        } else {
                            c2239f = new C2239f(this.f1740y, "swipe_up_right");
                        }
                    } else if (iHashCode == 1669974079 && str3.equals("down_right")) {
                        f5 = f4;
                        c2239f = new C2239f(this.f1695A, "swipe_down_right");
                    } else {
                        f5 = f4;
                        c2239f = new C2239f(this.f1740y, "swipe_up_right");
                    }
                    str4 = (String) c2239f.f7683i;
                    String str11 = (String) c2239f.f7684j;
                    obj = "NONE";
                    if (AbstractC3284h.m5894a(str4, obj) && fSqrt3 > f5) {
                        StringBuilder sbM52n = AbstractC0025a.m52n("[", str8, "] Diagonal Swipe ", str3, " detected (action: ");
                        sbM52n.append(str4);
                        sbM52n.append(")");
                        Log.d("SideSense.Touch", sbM52n.toString());
                        this.f1699E = true;
                        Runnable runnable10 = this.f1712R;
                        if (runnable10 != null) {
                            handler.removeCallbacks(runnable10);
                        }
                        this.f1712R = null;
                        f1694h0 = 0;
                        f1690d0 = 0L;
                        f1693g0 = "";
                        m833g();
                        m828b(str4, str11);
                        return true;
                    }
                    if (Math.abs(rawY6) >= Math.abs(f)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        if (rawY6 <= 0.0f && !str10.equals(obj) && Math.abs(f12) > f5) {
                            AbstractC0025a.m55q("[", str8, "] Diagonal swipe fallback to Swipe Down", "SideSense.Touch");
                            this.f1699E = true;
                            Runnable runnable11 = this.f1712R;
                            if (runnable11 != null) {
                                handler.removeCallbacks(runnable11);
                            }
                            this.f1712R = null;
                            f1694h0 = 0;
                            f1690d0 = 0L;
                            f1693g0 = "";
                            m833g();
                            m828b(str10, "swipe_down");
                            return true;
                        }
                        if (rawY6 < 0.0f && !str2.equals(obj) && Math.abs(f12) > f5) {
                            AbstractC0025a.m55q("[", str8, "] Diagonal swipe fallback to Swipe Up", "SideSense.Touch");
                            this.f1699E = true;
                            runnable4 = this.f1712R;
                            if (runnable4 != null) {
                                handler.removeCallbacks(runnable4);
                            }
                            this.f1712R = null;
                            f1694h0 = 0;
                            f1690d0 = 0L;
                            f1693g0 = "";
                            m833g();
                            m828b(str2, "swipe_up");
                            return true;
                        }
                    } else {
                        if (f <= 0.0f && !str9.equals(obj) && Math.abs(f11) > f5) {
                            AbstractC0025a.m55q("[", str8, "] Diagonal swipe fallback to Swipe Right", "SideSense.Touch");
                            this.f1699E = true;
                            Runnable runnable12 = this.f1712R;
                            if (runnable12 != null) {
                                handler.removeCallbacks(runnable12);
                            }
                            this.f1712R = null;
                            f1694h0 = 0;
                            f1690d0 = 0L;
                            f1693g0 = "";
                            m833g();
                            m828b(str9, "swipe_right");
                            return true;
                        }
                        if (f < 0.0f && !str.equals(obj) && Math.abs(f11) > f5) {
                            AbstractC0025a.m55q("[", str8, "] Diagonal swipe fallback to Swipe Left", "SideSense.Touch");
                            this.f1699E = true;
                            runnable3 = this.f1712R;
                            if (runnable3 != null) {
                                handler.removeCallbacks(runnable3);
                            }
                            this.f1712R = null;
                            f1694h0 = 0;
                            f1690d0 = 0L;
                            f1693g0 = "";
                            m833g();
                            m828b(str, "swipe_left");
                            return true;
                        }
                    }
                } else {
                    f5 = f4;
                    obj = "NONE";
                }
                if (Math.abs(rawY6) > Math.abs(f)) {
                    if (Math.abs(f12) > f5) {
                        if (rawY6 <= 0.0f && !str10.equals(obj)) {
                            AbstractC0025a.m55q("[", str8, "] Swipe Down detected", "SideSense.Touch");
                            this.f1699E = true;
                            Runnable runnable13 = this.f1712R;
                            if (runnable13 != null) {
                                handler.removeCallbacks(runnable13);
                            }
                            this.f1712R = null;
                            f1694h0 = 0;
                            f1690d0 = 0L;
                            f1693g0 = "";
                            m833g();
                            m828b(str10, "swipe_down");
                            return true;
                        }
                        if (rawY6 < 0.0f && !str2.equals(obj)) {
                            AbstractC0025a.m55q("[", str8, "] Swipe Up detected", "SideSense.Touch");
                            this.f1699E = true;
                            runnable2 = this.f1712R;
                            if (runnable2 != null) {
                                handler.removeCallbacks(runnable2);
                            }
                            this.f1712R = null;
                            f1694h0 = 0;
                            f1690d0 = 0L;
                            f1693g0 = "";
                            m833g();
                            m828b(str2, "swipe_up");
                            return true;
                        }
                    }
                } else if (Math.abs(f11) > f5) {
                    if (f <= 0.0f && !str9.equals(obj)) {
                        AbstractC0025a.m55q("[", str8, "] Swipe Right detected", "SideSense.Touch");
                        this.f1699E = true;
                        Runnable runnable14 = this.f1712R;
                        if (runnable14 != null) {
                            handler.removeCallbacks(runnable14);
                        }
                        this.f1712R = null;
                        f1694h0 = 0;
                        f1690d0 = 0L;
                        f1693g0 = "";
                        m833g();
                        m828b(str9, "swipe_right");
                        return true;
                    }
                    if (f < 0.0f && !str.equals(obj)) {
                        AbstractC0025a.m55q("[", str8, "] Swipe Left detected", "SideSense.Touch");
                        this.f1699E = true;
                        runnable = this.f1712R;
                        if (runnable != null) {
                            handler.removeCallbacks(runnable);
                        }
                        this.f1712R = null;
                        f1694h0 = 0;
                        f1690d0 = 0L;
                        f1693g0 = "";
                        m833g();
                        m828b(str, "swipe_left");
                        return true;
                    }
                }
            } else {
                f = rawX6;
            }
            z5 = false;
            str = this.f1737v;
            z6 = z5;
            String str12 = this.f1738w;
            str2 = this.f1735t;
            String str13 = this.f1736u;
            f4 = this.f1719Y;
            if (z6) {
                if (22.5d <= degrees) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (z7) {
                    str3 = "down_right";
                } else {
                    if (112.5d <= degrees) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        str3 = "down_left";
                    } else {
                        if (202.5d <= degrees) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            str3 = "up_left";
                        } else {
                            str3 = "up_right";
                        }
                    }
                }
                iHashCode = str3.hashCode();
                if (iHashCode != -238734549) {
                    f5 = f4;
                    if (str3.equals("up_left")) {
                        c2239f = new C2239f(this.f1740y, "swipe_up_right");
                    } else {
                        c2239f = new C2239f(this.f1739x, "swipe_up_left");
                    }
                } else if (iHashCode == 1300613508) {
                    if (iHashCode == 1669974079) {
                        f5 = f4;
                        c2239f = new C2239f(this.f1695A, "swipe_down_right");
                    }
                    f5 = f4;
                    c2239f = new C2239f(this.f1740y, "swipe_up_right");
                } else {
                    f5 = f4;
                    if (str3.equals("down_left")) {
                        c2239f = new C2239f(this.f1740y, "swipe_up_right");
                    } else {
                        c2239f = new C2239f(this.f1741z, "swipe_down_left");
                    }
                }
                str4 = (String) c2239f.f7683i;
                String str14 = (String) c2239f.f7684j;
                obj = "NONE";
                if (AbstractC3284h.m5894a(str4, obj)) {
                }
                if (Math.abs(rawY6) >= Math.abs(f)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (rawY6 <= 0.0f) {
                    }
                    if (rawY6 < 0.0f) {
                        AbstractC0025a.m55q("[", str8, "] Diagonal swipe fallback to Swipe Up", "SideSense.Touch");
                        this.f1699E = true;
                        runnable4 = this.f1712R;
                        if (runnable4 != null) {
                            handler.removeCallbacks(runnable4);
                        }
                        this.f1712R = null;
                        f1694h0 = 0;
                        f1690d0 = 0L;
                        f1693g0 = "";
                        m833g();
                        m828b(str2, "swipe_up");
                        return true;
                    }
                } else {
                    if (f <= 0.0f) {
                    }
                    if (f < 0.0f) {
                        AbstractC0025a.m55q("[", str8, "] Diagonal swipe fallback to Swipe Left", "SideSense.Touch");
                        this.f1699E = true;
                        runnable3 = this.f1712R;
                        if (runnable3 != null) {
                            handler.removeCallbacks(runnable3);
                        }
                        this.f1712R = null;
                        f1694h0 = 0;
                        f1690d0 = 0L;
                        f1693g0 = "";
                        m833g();
                        m828b(str, "swipe_left");
                        return true;
                    }
                }
            } else {
                f5 = f4;
                obj = "NONE";
            }
            if (Math.abs(rawY6) > Math.abs(f)) {
                if (Math.abs(f12) > f5) {
                    if (rawY6 <= 0.0f) {
                    }
                    if (rawY6 < 0.0f) {
                        AbstractC0025a.m55q("[", str8, "] Swipe Up detected", "SideSense.Touch");
                        this.f1699E = true;
                        runnable2 = this.f1712R;
                        if (runnable2 != null) {
                            handler.removeCallbacks(runnable2);
                        }
                        this.f1712R = null;
                        f1694h0 = 0;
                        f1690d0 = 0L;
                        f1693g0 = "";
                        m833g();
                        m828b(str2, "swipe_up");
                        return true;
                    }
                }
            } else if (Math.abs(f11) > f5) {
                if (f <= 0.0f) {
                }
                if (f < 0.0f) {
                    AbstractC0025a.m55q("[", str8, "] Swipe Left detected", "SideSense.Touch");
                    this.f1699E = true;
                    runnable = this.f1712R;
                    if (runnable != null) {
                        handler.removeCallbacks(runnable);
                    }
                    this.f1712R = null;
                    f1694h0 = 0;
                    f1690d0 = 0L;
                    f1693g0 = "";
                    m833g();
                    m828b(str, "swipe_left");
                    return true;
                }
            }
        }
        if (fSqrt2 <= f9) {
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            long j5 = jUptimeMillis3 - f1690d0;
            float fSqrt4 = (float) Math.sqrt(AbstractC1489d.m2672v(motionEvent.getRawY(), f1692f0, motionEvent.getRawY() - f1692f0, (motionEvent.getRawX() - f1691e0) * (motionEvent.getRawX() - f1691e0)));
            boolean z17 = ((1L > j5 ? 1 : (1L == j5 ? 0 : -1)) <= 0 && (j5 > j4 ? 1 : (j5 == j4 ? 0 : -1)) <= 0) && f1693g0.equals(str8) && fSqrt4 <= this.f1706L;
            boolean z18 = (AbstractC3284h.m5894a(str5, obj) && AbstractC3284h.m5894a(str6, obj)) ? false : true;
            boolean zM5894a = AbstractC3284h.m5894a(str6, obj);
            if (!z17 || (i4 = f1694h0) <= 0) {
                f1694h0 = 1;
            } else {
                f1694h0 = i4 + 1;
            }
            f1690d0 = jUptimeMillis3;
            f1691e0 = motionEvent.getRawX();
            f1692f0 = motionEvent.getRawY();
            f1693g0 = str8;
            int i10 = f1694h0;
            StringBuilder sb3 = new StringBuilder("[");
            sb3.append(str8);
            sb3.append("] Stationary tap detected. tapCount=");
            sb3.append(i10);
            sb3.append(", timeSinceLast=");
            sb3.append(j5);
            sb3.append("ms, dist=");
            sb3.append(fSqrt4);
            String str15 = this.f1731p;
            AbstractC0025a.m57s(sb3, "px, onSingleTap=", str15, ", onDoubleTap=", str5);
            sb3.append(", onTripleTap=");
            sb3.append(str6);
            Log.d("SideSense.Touch", sb3.toString());
            if (z18) {
                int i11 = f1694h0;
                if (i11 == 1) {
                    AbstractC0025a.m55q("[", str8, "] First tap registered. Waiting for multi-tap...", "SideSense.Touch");
                    Runnable runnable15 = this.f1712R;
                    if (runnable15 != null) {
                        handler.removeCallbacks(runnable15);
                    }
                    RunnableC0341q0 runnableC0341q1 = new RunnableC0341q0(this, 2);
                    this.f1712R = runnableC0341q1;
                    handler.postDelayed(runnableC0341q1, j4);
                } else if (i11 == 2) {
                    Runnable runnable16 = this.f1712R;
                    if (runnable16 != null) {
                        handler.removeCallbacks(runnable16);
                    }
                    this.f1712R = null;
                    if (zM5894a) {
                        f1694h0 = 0;
                        f1690d0 = 0L;
                        f1693g0 = "";
                        if (!AbstractC3284h.m5894a(str5, obj)) {
                            Log.d("SideSense.Touch", "[" + str8 + "] Double-tap confirmed immediately! Triggering: " + str5);
                            this.f1699E = true;
                            m833g();
                            m828b(str5, "double_tap");
                        }
                    } else {
                        Log.d("SideSense.Touch", "[" + str8 + "] Second tap registered. Waiting for triple-tap...");
                        RunnableC0341q0 runnableC0341q2 = new RunnableC0341q0(this, 3);
                        this.f1712R = runnableC0341q2;
                        handler.postDelayed(runnableC0341q2, j4);
                    }
                } else if (i11 >= 3) {
                    Runnable runnable17 = this.f1712R;
                    if (runnable17 != null) {
                        handler.removeCallbacks(runnable17);
                    }
                    this.f1712R = null;
                    f1694h0 = 0;
                    f1690d0 = 0L;
                    f1693g0 = "";
                    if (!AbstractC3284h.m5894a(str6, obj)) {
                        Log.d("SideSense.Touch", "[" + str8 + "] Triple-tap confirmed! Triggering: " + str6);
                        this.f1699E = true;
                        m833g();
                        m828b(str6, "triple_tap");
                    }
                }
            } else {
                f1694h0 = 0;
                f1690d0 = 0L;
                f1693g0 = "";
                Runnable runnable18 = this.f1712R;
                if (runnable18 != null) {
                    handler.removeCallbacks(runnable18);
                }
                this.f1712R = null;
                if (!AbstractC3284h.m5894a(str15, obj)) {
                    Log.d("SideSense.Touch", "[" + str8 + "] Single-tap confirmed immediately (no multi-taps configured)! Triggering: " + str15);
                    this.f1699E = true;
                    m833g();
                    m828b(str15, "single_tap");
                }
            }
        } else {
            Log.d("SideSense.Touch", "[" + str8 + "] Touch rejected as tap: totalDrift=" + fSqrt2 + "px > tapSlopPx=" + f9 + "px");
        }
        VelocityTracker velocityTracker9 = this.f1714T;
        if (velocityTracker9 != null) {
            velocityTracker9.recycle();
        }
        this.f1714T = null;
        return true;
    }
}
