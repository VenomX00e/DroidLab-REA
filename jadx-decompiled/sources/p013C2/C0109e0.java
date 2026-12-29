package p013C2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.widget.Toast;
import com.lightsourcelabs.droidlab.R;
import p024E3.AbstractC0443m;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C2.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0109e0 {

    /* JADX INFO: renamed from: a */
    public static final C0109e0 f316a = new C0109e0();

    /* JADX INFO: renamed from: b */
    public static final int[] f317b = {2, 5, 10, 30};

    /* JADX WARN: Code duplicated, block: B:42:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1 A[Catch: Exception -> 0x00f6, TryCatch #7 {Exception -> 0x00f6, blocks: (B:34:0x00b3, B:44:0x00e5, B:46:0x00ef, B:65:0x015b, B:71:0x0180, B:72:0x0185, B:64:0x0156, B:49:0x00f9, B:51:0x0103, B:60:0x0131, B:56:0x0127, B:40:0x00cd, B:43:0x00e1, B:73:0x0191, B:74:0x0198, B:57:0x012c, B:61:0x0136, B:68:0x017b, B:53:0x0122), top: B:99:0x00b1, inners: #0, #8, #10, #12 }] */
    /* JADX INFO: renamed from: a */
    public static void m242a(Context context) {
        int i4;
        int i5;
        int streamVolume;
        int streamVolume2;
        Integer numValueOf;
        boolean zCommit;
        int i6;
        Object obj;
        ContentResolver contentResolver = context.getContentResolver();
        Object systemService = context.getSystemService("audio");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_outdoor_mode", 0);
        try {
            i4 = Settings.System.getInt(contentResolver, "screen_brightness_mode", 0);
        } catch (Exception unused) {
            i4 = 0;
        }
        int i7 = 128;
        try {
            i7 = Settings.System.getInt(contentResolver, "screen_brightness", 128);
        } catch (Exception unused2) {
        }
        float f = 0.0f;
        try {
            f = Settings.System.getFloat(contentResolver, "screen_auto_brightness_adj", 0.0f);
        } catch (Exception unused3) {
        }
        long j4 = 30000;
        try {
            j4 = Settings.System.getLong(contentResolver, "screen_off_timeout", 30000L);
        } catch (Exception unused4) {
        }
        try {
            i5 = Settings.System.getInt(contentResolver, "accelerometer_rotation", 0);
        } catch (Exception unused5) {
            i5 = 0;
        }
        try {
            streamVolume = audioManager.getStreamVolume(3);
        } catch (Exception unused6) {
            streamVolume = 0;
        }
        try {
            streamVolume2 = audioManager.getStreamVolume(2);
        } catch (Exception unused7) {
            streamVolume2 = 0;
        }
        try {
            numValueOf = Integer.valueOf(audioManager.getRingerMode());
        } catch (Exception unused8) {
            numValueOf = null;
        }
        try {
            SharedPreferences.Editor editorPutBoolean = sharedPreferences.edit().putInt("brightness_mode", i4).putInt("brightness", i7).putFloat("auto_brightness_adjustment", f).putLong("screen_timeout", j4).putInt("auto_rotate", i5).putInt("media_volume", streamVolume).putInt("ring_volume", streamVolume2).putBoolean("active", true);
            if (numValueOf != null) {
                editorPutBoolean.putInt("ringer_mode", numValueOf.intValue());
            }
            zCommit = editorPutBoolean.commit();
            try {
                if (!zCommit) {
                    throw new IllegalStateException("Outdoor Mode snapshot could not be saved");
                }
                String string = "adaptive";
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
                if (sharedPreferences2.contains("feature_config_outdoor_brightness_profile")) {
                    try {
                        String string2 = sharedPreferences2.getString("feature_config_outdoor_brightness_profile", "adaptive");
                        if (string2 != null) {
                            string = string2;
                        }
                    } catch (Exception unused9) {
                        obj = context.getSharedPreferences("FlutterSharedPreferences", 0).getAll().get("flutter.feature_config_outdoor_brightness_profile");
                        if (obj == null) {
                            string = obj.toString();
                        }
                    }
                } else {
                    obj = context.getSharedPreferences("FlutterSharedPreferences", 0).getAll().get("flutter.feature_config_outdoor_brightness_profile");
                    if (obj == null) {
                        string = obj.toString();
                    }
                }
                if (AbstractC3284h.m5894a(string, "maximum")) {
                    AbstractC3284h.m5895b(contentResolver);
                    m247f(contentResolver, 255);
                } else if (AbstractC3284h.m5894a(string, "custom")) {
                    float fM6058o = AbstractC3457a.m6058o(m245d(context, "outdoor_brightness_level", 100.0f), 1.0f, 100.0f);
                    AbstractC3284h.m5895b(contentResolver);
                    m247f(contentResolver, AbstractC3457a.m6059p(AbstractC3457a.m6021P(fM6058o * 2.55f), 1, 255));
                } else {
                    try {
                        Settings.System.putInt(contentResolver, "screen_brightness_mode", 1);
                    } catch (Exception e2) {
                        Log.w("DroidLab.OutdoorMode", "Failed to apply auto brightness mode setting", e2);
                    }
                    try {
                        Settings.System.putFloat(contentResolver, "screen_auto_brightness_adj", 1.0f);
                    } catch (Exception e4) {
                        Log.w("DroidLab.OutdoorMode", "Failed to apply auto brightness adjustment setting", e4);
                    }
                }
                try {
                    Settings.System.putLong(contentResolver, "screen_off_timeout", ((long) f317b[AbstractC3457a.m6059p(AbstractC3457a.m6021P(m245d(context, "outdoor_screen_timeout_index", 2.0f)), 0, 3)]) * 60000);
                } catch (Exception e5) {
                    Log.w("DroidLab.OutdoorMode", "Failed to apply screen timeout setting", e5);
                }
                m248g(audioManager, 3, m245d(context, "outdoor_media_volume", 85.0f));
                m248g(audioManager, 2, m245d(context, "outdoor_ringtone_volume", 85.0f));
                if (m244c(context)) {
                    try {
                        Settings.System.putInt(contentResolver, "accelerometer_rotation", 1);
                    } catch (Exception e6) {
                        Log.w("DroidLab.OutdoorMode", "Failed to apply auto rotate setting", e6);
                    }
                }
                Toast.makeText(context, R.string.outdoor_mode_on, 0).show();
            } catch (Exception e7) {
                e = e7;
                Log.e("DroidLab.OutdoorMode", "Failed to activate Outdoor Mode", e);
                if (zCommit) {
                    i6 = 0;
                    m246e(context, false);
                } else {
                    i6 = 0;
                    sharedPreferences.edit().clear().apply();
                }
                Toast.makeText(context, R.string.outdoor_mode_failed, i6).show();
            }
        } catch (Exception e8) {
            e = e8;
            zCommit = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m243b(Context context, C0107d0 c0107d0) {
        int streamMaxVolume;
        ContentResolver contentResolver = context.getContentResolver();
        Object systemService = context.getSystemService("audio");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        try {
            Settings.System.putInt(contentResolver, "screen_brightness_mode", c0107d0.f304a);
        } catch (Exception e2) {
            Log.e("DroidLab.OutdoorMode", "Failed to restore brightness mode", e2);
        }
        try {
            Settings.System.putInt(contentResolver, "screen_brightness", c0107d0.f305b);
        } catch (Exception e4) {
            Log.e("DroidLab.OutdoorMode", "Failed to restore brightness", e4);
        }
        try {
            Settings.System.putFloat(contentResolver, "screen_auto_brightness_adj", c0107d0.f306c);
        } catch (Exception e5) {
            Log.e("DroidLab.OutdoorMode", "Failed to restore auto-brightness adjustment", e5);
        }
        try {
            Settings.System.putLong(contentResolver, "screen_off_timeout", c0107d0.f307d);
        } catch (Exception e6) {
            Log.e("DroidLab.OutdoorMode", "Failed to restore screen timeout", e6);
        }
        try {
            Settings.System.putInt(contentResolver, "accelerometer_rotation", c0107d0.f308e);
        } catch (Exception e7) {
            Log.e("DroidLab.OutdoorMode", "Failed to restore auto rotate", e7);
        }
        int streamMaxVolume2 = 15;
        try {
            int i4 = c0107d0.f309f;
            try {
                streamMaxVolume = audioManager.getStreamMaxVolume(3);
            } catch (Exception unused) {
                streamMaxVolume = 15;
            }
            audioManager.setStreamVolume(3, AbstractC3457a.m6059p(i4, 0, streamMaxVolume), 8);
        } catch (Exception e8) {
            Log.e("DroidLab.OutdoorMode", "Failed to restore media volume", e8);
        }
        try {
            int i5 = c0107d0.f310g;
            try {
                streamMaxVolume2 = audioManager.getStreamMaxVolume(2);
            } catch (Exception unused2) {
            }
            audioManager.setStreamVolume(2, AbstractC3457a.m6059p(i5, 0, streamMaxVolume2), 8);
        } catch (Exception e9) {
            Log.e("DroidLab.OutdoorMode", "Failed to restore ring volume", e9);
        }
        Integer num = c0107d0.f311h;
        if (num != null) {
            try {
                audioManager.setRingerMode(num.intValue());
            } catch (Exception e10) {
                Log.e("DroidLab.OutdoorMode", "Failed to restore ringer mode", e10);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m244c(Context context) {
        Boolean bool;
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences.contains("feature_config_outdoor_auto_rotate")) {
            try {
                return sharedPreferences.getBoolean("feature_config_outdoor_auto_rotate", true);
            } catch (Exception unused) {
            }
        }
        Object obj = context.getSharedPreferences("FlutterSharedPreferences", 0).getAll().get("flutter.feature_config_outdoor_auto_rotate");
        if (obj == null) {
            return true;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (!(obj instanceof String)) {
            return true;
        }
        String str = (String) obj;
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else {
            bool = str.equals("false") ? Boolean.FALSE : null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static float m245d(Context context, String str, float f) {
        Float fM1030X;
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences.contains("feature_config_".concat(str))) {
            try {
                return sharedPreferences.getFloat("feature_config_".concat(str), f);
            } catch (Exception unused) {
            }
        }
        Object obj = context.getSharedPreferences("FlutterSharedPreferences", 0).getAll().get("flutter.feature_config_".concat(str));
        if (obj == null) {
            return f;
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        return (!(obj instanceof String) || (fM1030X = AbstractC0443m.m1030X((String) obj)) == null) ? f : fM1030X.floatValue();
    }

    /* JADX INFO: renamed from: e */
    public static void m246e(Context context, boolean z4) {
        int streamVolume;
        int streamVolume2;
        Object systemService = context.getSystemService("audio");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_outdoor_mode", 0);
        int i4 = sharedPreferences.getInt("brightness_mode", 0);
        int i5 = sharedPreferences.getInt("brightness", 128);
        float f = sharedPreferences.getFloat("auto_brightness_adjustment", 0.0f);
        long j4 = sharedPreferences.getLong("screen_timeout", 30000L);
        int i6 = sharedPreferences.getInt("auto_rotate", 0);
        try {
            streamVolume = audioManager.getStreamVolume(3);
        } catch (Exception unused) {
            streamVolume = 0;
        }
        int i7 = sharedPreferences.getInt("media_volume", streamVolume);
        try {
            streamVolume2 = audioManager.getStreamVolume(2);
        } catch (Exception unused2) {
            streamVolume2 = 0;
        }
        C0107d0 c0107d0 = new C0107d0(i4, i5, f, j4, i6, i7, sharedPreferences.getInt("ring_volume", streamVolume2), sharedPreferences.contains("ringer_mode") ? Integer.valueOf(sharedPreferences.getInt("ringer_mode", 2)) : null);
        sharedPreferences.edit().clear().commit();
        m243b(context, c0107d0);
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0108e(sharedPreferences, context, c0107d0, 3), 350L);
        if (z4) {
            Toast.makeText(context, R.string.outdoor_mode_off, 0).show();
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m247f(ContentResolver contentResolver, int i4) {
        try {
            Settings.System.putInt(contentResolver, "screen_brightness_mode", 0);
        } catch (Exception e2) {
            Log.w("DroidLab.OutdoorMode", "Failed to apply manual brightness mode setting", e2);
        }
        try {
            Settings.System.putInt(contentResolver, "screen_brightness", i4);
        } catch (Exception e4) {
            Log.w("DroidLab.OutdoorMode", "Failed to apply manual brightness value setting", e4);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m248g(AudioManager audioManager, int i4, float f) {
        if (audioManager.isVolumeFixed()) {
            return;
        }
        try {
            int streamMaxVolume = audioManager.getStreamMaxVolume(i4);
            audioManager.setStreamVolume(i4, AbstractC3457a.m6059p(AbstractC3457a.m6021P((streamMaxVolume * AbstractC3457a.m6058o(f, 0.0f, 100.0f)) / 100.0f), 0, streamMaxVolume), 8);
        } catch (Exception e2) {
            Log.w("DroidLab.OutdoorMode", "Volume stream " + i4 + " could not be changed", e2);
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m249h(Context context) {
        AbstractC3284h.m5898e(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (Settings.System.canWrite(applicationContext)) {
            if (applicationContext.getSharedPreferences("droidlab_outdoor_mode", 0).getBoolean("active", false)) {
                m246e(applicationContext, true);
            } else {
                m242a(applicationContext);
            }
            return;
        }
        Toast.makeText(applicationContext, R.string.outdoor_mode_permission, 1).show();
        try {
            applicationContext.startActivity(new Intent("android.settings.action.MANAGE_WRITE_SETTINGS", Uri.parse("package:" + applicationContext.getPackageName())).addFlags(268435456));
        } catch (Exception e2) {
            Log.e("DroidLab.OutdoorMode", "Unable to open Modify system settings access", e2);
        }
    }
}
