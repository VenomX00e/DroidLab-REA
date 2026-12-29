package p018D2;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.SidetapNotificationListener;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p002A1.C0017c;
import p005B.AbstractC0025a;
import p013C2.C0112g;
import p013C2.RunnableC0079E;
import p013C2.ViewOnClickListenerC0120k;
import p159k1.C2412i;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.W1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0246W1 {

    /* JADX INFO: renamed from: l */
    public static C0246W1 f946l;

    /* JADX INFO: renamed from: a */
    public final GestureDetectionService f947a;

    /* JADX INFO: renamed from: b */
    public final C0112g f948b;

    /* JADX INFO: renamed from: c */
    public boolean f949c;

    /* JADX INFO: renamed from: d */
    public WindowManager f950d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f951e;

    /* JADX INFO: renamed from: f */
    public FrameLayout f952f;

    /* JADX INFO: renamed from: g */
    public final Handler f953g;

    /* JADX INFO: renamed from: h */
    public FrameLayout f954h;

    /* JADX INFO: renamed from: i */
    public final C0236U f955i;

    /* JADX INFO: renamed from: j */
    public String f956j;

    /* JADX INFO: renamed from: k */
    public final RunnableC0234T1 f957k;

    public C0246W1(GestureDetectionService gestureDetectionService, C0112g c0112g) {
        AbstractC3284h.m5898e(c0112g, "actionExecutor");
        this.f947a = gestureDetectionService;
        this.f948b = c0112g;
        this.f951e = new ArrayList();
        this.f953g = new Handler(Looper.getMainLooper());
        this.f955i = new C0236U(gestureDetectionService);
        f946l = this;
        this.f956j = "";
        this.f957k = new RunnableC0234T1(this, 0);
    }

    /* JADX INFO: renamed from: e */
    public static String m592e(long j4, long j5) {
        long j6 = 1000;
        long j7 = j4 / j6;
        long j8 = 60;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j7 / j8), Long.valueOf(j7 % j8)}, 2));
        if (j5 <= 0) {
            return str;
        }
        long j9 = j5 / j6;
        return AbstractC0025a.m59u(str, " / ", String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j9 / j8), Long.valueOf(j9 % j8)}, 2)));
    }

    /* JADX INFO: renamed from: h */
    public static C0207M1 m593h(SharedPreferences sharedPreferences, String str, boolean z4) {
        int iArgb;
        boolean z5 = sharedPreferences.getBoolean("feature_config_side_sense_" + str + "_activated", z4);
        int iM594i = m594i(sharedPreferences, "feature_config_side_sense_" + str + "_thickness", 20);
        String strM49k = AbstractC0025a.m49k("feature_config_side_sense_", str, "_color", sharedPreferences, "#1FADC6FF");
        try {
            iArgb = Color.parseColor(strM49k != null ? strM49k : "#1FADC6FF");
        } catch (Exception unused) {
            iArgb = Color.argb(35, 173, 198, 255);
        }
        int iM594i2 = m594i(sharedPreferences, "feature_config_side_sense_" + str + "_sensitivity", 45);
        String strM49k2 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_seek", sharedPreferences, "NONE");
        if (strM49k2 == null) {
            strM49k2 = "NONE";
        }
        String strM49k3 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_single_tap", sharedPreferences, "NONE");
        if (strM49k3 == null) {
            strM49k3 = "NONE";
        }
        String string = sharedPreferences.getString(AbstractC0025a.m48j("feature_config_side_sense_", str, "_on_double_tap"), z4 ? "OPEN_SHORTCUTS_DRAWER" : "NONE");
        if (string == null) {
            string = "NONE";
        }
        String strM49k4 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_triple_tap", sharedPreferences, "NONE");
        if (strM49k4 == null) {
            strM49k4 = "NONE";
        }
        String strM49k5 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_long_press", sharedPreferences, "NONE");
        if (strM49k5 == null) {
            strM49k5 = "NONE";
        }
        String strM49k6 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_swipe_up", sharedPreferences, "NONE");
        if (strM49k6 == null) {
            strM49k6 = "NONE";
        }
        String strM49k7 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_swipe_down", sharedPreferences, "NONE");
        if (strM49k7 == null) {
            strM49k7 = "NONE";
        }
        String str2 = string;
        String strM49k8 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_swipe_left", sharedPreferences, "NONE");
        String str3 = strM49k8 == null ? "NONE" : strM49k8;
        String strM49k9 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_swipe_right", sharedPreferences, "NONE");
        String str4 = strM49k9 == null ? "NONE" : strM49k9;
        String strM49k10 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_swipe_up_left", sharedPreferences, "NONE");
        String str5 = strM49k10 == null ? "NONE" : strM49k10;
        String strM49k11 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_swipe_up_right", sharedPreferences, "NONE");
        String str6 = strM49k11 == null ? "NONE" : strM49k11;
        String strM49k12 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_swipe_down_left", sharedPreferences, "NONE");
        String str7 = strM49k12 == null ? "NONE" : strM49k12;
        String strM49k13 = AbstractC0025a.m49k("feature_config_side_sense_", str, "_on_swipe_down_right", sharedPreferences, "NONE");
        return new C0207M1(z5, iM594i, iArgb, iM594i2, strM49k2, strM49k3, str2, strM49k4, strM49k5, strM49k6, strM49k7, str3, str4, str5, str6, str7, strM49k13 != null ? strM49k13 : "NONE", m594i(sharedPreferences, "feature_config_side_sense_" + str + "_feedback_vibration", 50), sharedPreferences.getBoolean("feature_config_side_sense_" + str + "_feedback_toast", false), sharedPreferences.getBoolean("feature_config_side_sense_" + str + "_feedback_system_panel", true), sharedPreferences.getBoolean("feature_config_side_sense_" + str + "_feedback_brightness_panel", true), sharedPreferences.getBoolean("feature_config_side_sense_" + str + "_seek_reverse", false), m594i(sharedPreferences, "feature_config_side_sense_" + str + "_edge_bias", 0), m594i(sharedPreferences, "feature_config_side_sense_" + str + "_length", 100), m594i(sharedPreferences, "feature_config_side_sense_" + str + "_position", 50));
    }

    /* JADX INFO: renamed from: i */
    public static int m594i(SharedPreferences sharedPreferences, String str, int i4) {
        float f = i4;
        try {
            f = sharedPreferences.getFloat(str, f);
        } catch (ClassCastException unused) {
            try {
                f = sharedPreferences.getInt(str, (int) f);
            } catch (ClassCastException unused2) {
                try {
                    f = sharedPreferences.getLong(str, (long) f);
                } catch (ClassCastException unused3) {
                }
            }
        }
        return (int) f;
    }

    /* JADX INFO: renamed from: l */
    public static EnumC0336p0 m595l(EnumC0336p0 enumC0336p0, int i4) {
        EnumC0336p0 enumC0336p1 = EnumC0336p0.RIGHT_TOP;
        EnumC0336p0 enumC0336p2 = EnumC0336p0.RIGHT_CENTER;
        EnumC0336p0 enumC0336p3 = EnumC0336p0.RIGHT_BOTTOM;
        EnumC0336p0 enumC0336p4 = EnumC0336p0.LEFT_TOP;
        EnumC0336p0 enumC0336p5 = EnumC0336p0.LEFT_CENTER;
        EnumC0336p0 enumC0336p6 = EnumC0336p0.LEFT_BOTTOM;
        EnumC0336p0 enumC0336p7 = EnumC0336p0.TOP_RIGHT;
        EnumC0336p0 enumC0336p8 = EnumC0336p0.TOP_CENTER;
        EnumC0336p0 enumC0336p9 = EnumC0336p0.TOP_LEFT;
        EnumC0336p0 enumC0336p10 = EnumC0336p0.BOTTOM_RIGHT;
        EnumC0336p0 enumC0336p11 = EnumC0336p0.BOTTOM_CENTER;
        EnumC0336p0 enumC0336p12 = EnumC0336p0.BOTTOM_LEFT;
        if (i4 == 1) {
            switch (enumC0336p0.ordinal()) {
                case 0:
                    return enumC0336p6;
                case 1:
                    return enumC0336p5;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    return enumC0336p4;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    return enumC0336p3;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    return enumC0336p2;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    return enumC0336p1;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    return enumC0336p12;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    return enumC0336p11;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    return enumC0336p10;
                case 9:
                    return enumC0336p9;
                case 10:
                    return enumC0336p8;
                case 11:
                    return enumC0336p7;
                default:
                    throw new C0017c();
            }
        }
        if (i4 == 2) {
            switch (enumC0336p0.ordinal()) {
                case 0:
                    return enumC0336p10;
                case 1:
                    return enumC0336p11;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    return enumC0336p12;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    return enumC0336p7;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    return enumC0336p8;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    return enumC0336p9;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    return enumC0336p3;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    return enumC0336p2;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    return enumC0336p1;
                case 9:
                    return enumC0336p6;
                case 10:
                    return enumC0336p5;
                case 11:
                    return enumC0336p4;
                default:
                    throw new C0017c();
            }
        }
        if (i4 != 3) {
            return enumC0336p0;
        }
        switch (enumC0336p0.ordinal()) {
            case 0:
                return enumC0336p1;
            case 1:
                return enumC0336p2;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return enumC0336p3;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return enumC0336p4;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return enumC0336p5;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return enumC0336p6;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return enumC0336p7;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                return enumC0336p8;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return enumC0336p9;
            case 9:
                return enumC0336p10;
            case 10:
                return enumC0336p11;
            case 11:
                return enumC0336p12;
            default:
                throw new C0017c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m596a(SharedPreferences sharedPreferences, boolean z4, int i4, boolean z5) {
        StringBuilder sb = new StringBuilder("kb=");
        sb.append(z4);
        sb.append("|rot=");
        sb.append(i4);
        sb.append("|hl=");
        sb.append(z5);
        boolean z6 = sharedPreferences.getBoolean("feature_config_side_sense_lock_orientation", false);
        boolean z7 = sharedPreferences.getBoolean("feature_config_side_sense_hide_sides_on_keyboard", true);
        boolean z8 = sharedPreferences.getBoolean("feature_config_side_sense_disable_during_calls", false);
        boolean z9 = sharedPreferences.getBoolean("feature_config_side_sense_disable_in_landscape", false) || this.f947a.getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_config_side_sense_disable_in_landscape", false);
        sb.append("|lock=");
        sb.append(z6);
        sb.append("|hideKb=");
        sb.append(z7);
        sb.append("|disableCalls=");
        sb.append(z8);
        sb.append("|disLand=");
        sb.append(z9);
        String[] strArr = {"single_tap", "double_tap", "triple_tap", "long_press", "seek", "swipe_up", "swipe_down", "swipe_left", "swipe_right", "swipe_up_left", "swipe_up_right", "swipe_down_left", "swipe_down_right"};
        EnumC0336p0[] enumC0336p0ArrValues = EnumC0336p0.values();
        int length = enumC0336p0ArrValues.length;
        for (int i5 = 0; i5 < length; i5++) {
            EnumC0336p0 enumC0336p0 = enumC0336p0ArrValues[i5];
            boolean z10 = enumC0336p0 == EnumC0336p0.RIGHT_TOP;
            String str = enumC0336p0.f1578i;
            C0207M1 c0207m1M593h = m593h(sharedPreferences, str, z10);
            boolean zM603k = m603k(str);
            sb.append("|");
            sb.append(str);
            sb.append(":");
            sb.append(c0207m1M593h.toString());
            sb.append(",inh=");
            sb.append(zM603k);
            for (int i6 = 0; i6 < 13; i6++) {
                String str2 = strArr[i6];
                String string = sharedPreferences.getString("feature_config_side_sense_" + str + "_on_" + str2 + "_extra", null);
                if (string != null) {
                    AbstractC0025a.m57s(sb, ",", str2, "_ex=", string);
                }
            }
        }
        String string2 = sb.toString();
        AbstractC3284h.m5897d(string2, "toString(...)");
        return string2;
    }

    /* JADX INFO: renamed from: b */
    public final void m597b() {
        WindowManager windowManager;
        try {
            FrameLayout frameLayout = this.f952f;
            if (frameLayout != null && (windowManager = this.f950d) != null) {
                windowManager.removeView(frameLayout);
            }
        } catch (Exception unused) {
        }
        this.f952f = null;
    }

    /* JADX INFO: renamed from: c */
    public final LinearLayout m598c(Context context, String str, int i4, String str2) {
        LinearLayout linearLayoutM43e = AbstractC0025a.m43e(context, 1, 17);
        linearLayoutM43e.setPadding(m599d(8.0f), m599d(8.0f), m599d(8.0f), m599d(8.0f));
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
        linearLayoutM43e.setBackgroundResource(typedValue.resourceId);
        linearLayoutM43e.setOnClickListener(new ViewOnClickListenerC0120k(str2, 5, this));
        FrameLayout frameLayout = new FrameLayout(context);
        int iM599d = m599d(40.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iM599d, iM599d);
        layoutParams.bottomMargin = m599d(4.0f);
        frameLayout.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.argb(20, 173, 198, 255));
        gradientDrawable.setStroke(m599d(1.0f), Color.argb(60, 173, 198, 255));
        frameLayout.setBackground(gradientDrawable);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(i4);
        imageView.setColorFilter(Color.parseColor("#adc6ff"));
        int iM599d2 = m599d(20.0f);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(iM599d2, iM599d2, 17));
        frameLayout.addView(imageView);
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(10.0f);
        textView.setGravity(17);
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        linearLayoutM43e.addView(frameLayout);
        linearLayoutM43e.addView(textView);
        return linearLayoutM43e;
    }

    /* JADX INFO: renamed from: d */
    public final int m599d(float f) {
        return (int) TypedValue.applyDimension(1, f, this.f947a.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: f */
    public final MediaController m600f() {
        Object next;
        if (SidetapNotificationListener.f6865k != null) {
            GestureDetectionService gestureDetectionService = this.f947a;
            Object systemService = gestureDetectionService.getSystemService("media_session");
            MediaSessionManager mediaSessionManager = systemService instanceof MediaSessionManager ? (MediaSessionManager) systemService : null;
            if (mediaSessionManager != null) {
                try {
                    List<MediaController> activeSessions = mediaSessionManager.getActiveSessions(new ComponentName(gestureDetectionService, (Class<?>) SidetapNotificationListener.class));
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
                        MediaController mediaController = (MediaController) next;
                        return mediaController == null ? activeSessions.get(0) : mediaController;
                    }
                } catch (SecurityException unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final int m601g() {
        Context context = TapAccessibilityService.f6868F;
        if (context == null) {
            context = this.f947a;
        }
        Object systemService = context.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT < 30) {
            return windowManager.getDefaultDisplay().getRotation();
        }
        try {
            Display display = context.getDisplay();
            if (display == null) {
                display = windowManager.getDefaultDisplay();
            }
            return display.getRotation();
        } catch (Exception unused) {
            return windowManager.getDefaultDisplay().getRotation();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m602j() {
        this.f953g.removeCallbacksAndMessages(null);
        m597b();
        C0236U c0236u = this.f955i;
        c0236u.getClass();
        RunnableC0209N runnableC0209N = new RunnableC0209N(c0236u, 0);
        if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
            runnableC0209N.run();
        } else {
            c0236u.f880b.post(runnableC0209N);
        }
        ArrayList arrayList = this.f951e;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            View view = (View) obj;
            try {
                WindowManager windowManager = this.f950d;
                if (windowManager != null) {
                    windowManager.removeView(view);
                }
            } catch (Exception unused) {
            }
        }
        arrayList.clear();
        this.f956j = "";
    }

    /* JADX INFO: renamed from: k */
    public final boolean m603k(String str) {
        boolean z4;
        boolean z5;
        GestureDetectionService gestureDetectionService = this.f947a;
        boolean z6 = false;
        SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        SharedPreferences sharedPreferences2 = gestureDetectionService.getSharedPreferences("FlutterSharedPreferences", 0);
        String[] strArr = {"single_tap", "double_tap", "triple_tap", "long_press", "seek", "swipe_up", "swipe_down", "swipe_left", "swipe_right", "swipe_up_left", "swipe_up_right", "swipe_down_left", "swipe_down_right"};
        int i4 = 0;
        boolean z7 = false;
        while (true) {
            if (i4 >= 13) {
                z4 = z6;
                z5 = z4;
                break;
            }
            String str2 = strArr[i4];
            String string = sharedPreferences.getString("feature_config_side_sense_" + str + "_on_" + str2, null);
            z4 = z6;
            if (string == null) {
                string = sharedPreferences2.getString("flutter.feature_config_side_sense_" + str + "_on_" + str2, null);
                if (string == null) {
                    string = "NONE";
                }
            }
            if (!string.equals("NONE")) {
                if (!string.equals("STUDIO_ROUTINE")) {
                    z5 = true;
                    break;
                }
                String string2 = sharedPreferences.getString("feature_config_side_sense_" + str + "_on_" + str2 + "_extra", null);
                if (string2 == null) {
                    string2 = sharedPreferences2.getString("flutter.feature_config_side_sense_" + str + "_on_" + str2 + "_extra", null);
                }
                if (string2 != null && string2.length() != 0) {
                    this.f948b.getClass();
                    if (C0112g.m251b(gestureDetectionService, string2)) {
                        z5 = true;
                        z7 = true;
                        break;
                    }
                }
                z7 = true;
            }
            i4++;
            z6 = z4;
        }
        if (!z7 || z5) {
            return z4;
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final void m604m() {
        GestureDetectionService gestureDetectionService = this.f947a;
        int callState = 0;
        SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        boolean z4 = sharedPreferences.getBoolean("service_active", false);
        boolean z5 = sharedPreferences.getBoolean("feature_side_sense", false);
        if (!z4 || !z5) {
            Log.d("DroidLab.SideSense", "showSideSense: side_sense feature is disabled or service is inactive. Hiding overlays.");
            m602j();
            return;
        }
        boolean z6 = sharedPreferences.getBoolean("feature_config_side_sense_disable_during_calls", false);
        if (z6 && AbstractC2686a.m5197l(gestureDetectionService, "android.permission.READ_PHONE_STATE") == 0) {
            Object systemService = gestureDetectionService.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager != null) {
                try {
                    callState = telephonyManager.getCallState();
                } catch (SecurityException unused) {
                }
            }
            if (callState != 0) {
                Log.d("DroidLab.SideSense", "showSideSense: Phone call is active and disableDuringCalls is true. Hiding overlays.");
                m602j();
                return;
            }
        }
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null || Settings.canDrawOverlays(gestureDetectionService)) {
            this.f953g.post(new RunnableC0079E(sharedPreferences, this, z6, tapAccessibilityService, 1));
        } else {
            Log.w("DroidLab.SideSense", "Overlay permission not granted and Accessibility Service not running. Skipping Side Sense.");
            m602j();
        }
    }
}
