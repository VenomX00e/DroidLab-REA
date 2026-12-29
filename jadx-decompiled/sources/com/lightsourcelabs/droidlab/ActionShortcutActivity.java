package com.lightsourcelabs.droidlab;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;
import java.util.Locale;
import p013C2.C0112g;
import p013C2.C0122l;
import p013C2.ViewOnClickListenerC0116i;
import p013C2.ViewOnClickListenerC0118j;
import p013C2.ViewOnClickListenerC0120k;
import p018D2.RunnableC0215O1;
import p033G2.C0646o;
import p080R0.AbstractC1312d;
import p117b.AbstractActivityC1798l;
import p156j3.AbstractC2348k;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class ActionShortcutActivity extends AbstractActivityC1798l {

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ int f6733B = 0;

    /* JADX INFO: renamed from: h */
    public final int m4085h(float f) {
        return (int) TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: i */
    public final void m4086i() {
        finish();
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:120:0x0469  */
    /* JADX WARN: Code duplicated, block: B:133:0x0490  */
    /* JADX WARN: Code duplicated, block: B:139:0x04a0 A[PHI: r1
      0x04a0: PHI (r1v42 java.lang.String) = (r1v19 java.lang.String), (r1v43 java.lang.String) binds: [B:144:0x04b0, B:137:0x049d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:92:0x040d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p117b.AbstractActivityC1798l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String className;
        String stringExtra;
        String stringExtra2;
        Uri data;
        boolean z4;
        long j4;
        Intent intent;
        Uri data2;
        ComponentName component;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 30) {
            setTranslucent(true);
        }
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        Intent intent2 = getIntent();
        String queryParameter = null;
        String str = "TOGGLE_TASKBAR";
        if ("android.intent.action.CREATE_SHORTCUT".equals(intent2 != null ? intent2.getAction() : null)) {
            List<C0122l> listM4531m0 = AbstractC2348k.m4531m0(new C0122l[]{new C0122l("LOCK_SCREEN_FX", "Screen Off FX", "Play configured CRT / animation and lock screen"), new C0122l("TRIGGER_SPOTLIGHT", "OmniSearch", "Fast universal search for apps, contacts & tools"), new C0122l("TRIGGER_MULTI_FINGER_SWIPE", "Multi-Finger Swipe Area", "Activate multi-finger gesture recognition overlay"), new C0122l("TOGGLE_TASKBAR", "Toggle Taskbar", "Expand or collapse floating taskbar dock"), new C0122l("LOCK_SCREEN", "Lock Screen", "Instant system lock via Accessibility"), new C0122l("TOGGLE_FLASHLIGHT", "Toggle Flashlight", "Switch rear torch on/off"), new C0122l("TAKE_SCREENSHOT", "Take Screenshot", "Capture display immediately"), new C0122l("OPEN_SMART_SIDEBAR", "Smart Sidebar", "Open floating multi-tasking edge panel"), new C0122l("LAUNCH_FLOAT_WEB", "FloatWeb Browser", "Open persistent floating mini browser"), new C0122l("TOGGLE_FLOAT_NOTE", "FloatNote Notepad", "Toggle floating scratchpad notes"), new C0122l("TRIGGER_FLOAT_PIN", "FloatPin Note", "Pin a new quick memo to your screen"), new C0122l("TOGGLE_DND", "Toggle Do Not Disturb", "Switch DND mode on/off"), new C0122l("TOGGLE_SILENT", "Toggle Silent / Ringer", "Cycle ringer, vibrate, and silent modes"), new C0122l("EXPAND_NOTIFICATIONS", "Open Notifications", "Pull down system notification shade"), new C0122l("OPEN_QUICK_SETTINGS", "Open Quick Settings", "Expand system quick toggles panel")});
            FrameLayout frameLayout = new FrameLayout(this);
            int i4 = -1;
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            frameLayout.setBackgroundColor(Color.argb(140, 0, 0, 0));
            frameLayout.setOnClickListener(new ViewOnClickListenerC0116i(this, 0));
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(Color.parseColor("#FF121317"));
            gradientDrawable.setCornerRadius(m4085h(20.0f));
            int i5 = 255;
            gradientDrawable.setStroke(m4085h(1.0f), Color.argb(20, 255, 255, 255));
            linearLayout.setBackground(gradientDrawable);
            linearLayout.setPadding(m4085h(20.0f), m4085h(20.0f), m4085h(20.0f), m4085h(24.0f));
            linearLayout.setOnClickListener(new ViewOnClickListenerC0118j(0));
            View view = new View(this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(m4085h(38.0f), m4085h(4.0f));
            layoutParams.gravity = 1;
            layoutParams.bottomMargin = m4085h(16.0f);
            view.setLayoutParams(layoutParams);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(Color.argb(50, 255, 255, 255));
            gradientDrawable2.setCornerRadius(m4085h(2.0f));
            view.setBackground(gradientDrawable2);
            linearLayout.addView(view);
            TextView textView = new TextView(this);
            textView.setText("Select DroidLab Action");
            textView.setTextColor(-1);
            textView.setTextSize(18.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.bottomMargin = m4085h(16.0f);
            textView.setLayoutParams(layoutParams2);
            linearLayout.addView(textView);
            ScrollView scrollView = new ScrollView(this);
            scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, m4085h(360.0f)));
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(1);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(1);
            linearLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            for (C0122l c0122l : listM4531m0) {
                LinearLayout linearLayout3 = new LinearLayout(this);
                linearLayout3.setOrientation(0);
                linearLayout3.setGravity(16);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i4, -2);
                layoutParams3.bottomMargin = m4085h(6.0f);
                linearLayout3.setLayoutParams(layoutParams3);
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setShape(0);
                gradientDrawable3.setColor(Color.parseColor("#FF1A1D24"));
                gradientDrawable3.setCornerRadius(m4085h(4.0f));
                gradientDrawable3.setStroke(m4085h(1.0f), Color.argb(15, i5, i5, i5));
                linearLayout3.setBackground(gradientDrawable3);
                linearLayout3.setPadding(m4085h(12.0f), m4085h(10.0f), m4085h(12.0f), m4085h(10.0f));
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                linearLayout3.setOnClickListener(new ViewOnClickListenerC0120k(this, 0, c0122l));
                ImageView imageView = new ImageView(this);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(m4085h(28.0f), m4085h(28.0f));
                layoutParams4.setMarginEnd(m4085h(12.0f));
                imageView.setLayoutParams(layoutParams4);
                c0122l.getClass();
                imageView.setImageResource(R.mipmap.launcher_icon);
                linearLayout3.addView(imageView);
                LinearLayout linearLayout4 = new LinearLayout(this);
                linearLayout4.setOrientation(1);
                linearLayout4.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                TextView textView2 = new TextView(this);
                textView2.setText(c0122l.f361b);
                textView2.setTextColor(Color.parseColor("#FFADC6FF"));
                textView2.setTextSize(14.0f);
                textView2.setTypeface(Typeface.DEFAULT_BOLD);
                linearLayout4.addView(textView2);
                TextView textView3 = new TextView(this);
                textView3.setText(c0122l.f362c);
                textView3.setTextColor(Color.parseColor("#99FFFFFF"));
                textView3.setTextSize(11.5f);
                linearLayout4.addView(textView3);
                linearLayout3.addView(linearLayout4);
                linearLayout2.addView(linearLayout3);
                i4 = -1;
                i5 = 255;
            }
            scrollView.addView(linearLayout2);
            linearLayout.addView(scrollView);
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams5.gravity = 80;
            layoutParams5.setMargins(m4085h(12.0f), m4085h(12.0f), m4085h(12.0f), m4085h(24.0f));
            frameLayout.addView(linearLayout, layoutParams5);
            setContentView(frameLayout);
            return;
        }
        Intent intent3 = getIntent();
        if (intent3 == null || (component = intent3.getComponent()) == null || (className = component.getClassName()) == null) {
            className = "";
        }
        if (className.endsWith("ScreenOffFxActivity")) {
            stringExtra = "LOCK_SCREEN_FX";
        } else if (className.endsWith("OmniSearchActivity") || className.endsWith("SpotlightActivity")) {
            stringExtra = "TRIGGER_SPOTLIGHT";
        } else if (className.endsWith("MultiFingerSwipeActivity")) {
            stringExtra = "TRIGGER_MULTI_FINGER_SWIPE";
        } else {
            stringExtra = (className.endsWith("ToggleTaskbarActivity") || className.endsWith("TaskbarActivity")) ? "TOGGLE_TASKBAR" : null;
        }
        if (stringExtra == null && ((intent = getIntent()) == null || (stringExtra = intent.getStringExtra("action_id")) == null)) {
            Intent intent4 = getIntent();
            stringExtra = intent4 != null ? intent4.getStringExtra("action") : null;
            if (stringExtra == null) {
                Intent intent5 = getIntent();
                stringExtra = intent5 != null ? intent5.getStringExtra("EXTRA_ACTION") : null;
                if (stringExtra == null) {
                    Intent intent6 = getIntent();
                    stringExtra = (intent6 == null || (data2 = intent6.getData()) == null) ? null : data2.getQueryParameter("action");
                    if (stringExtra == null) {
                        Intent intent7 = getIntent();
                        String action = intent7 != null ? intent7.getAction() : null;
                        if (action != null) {
                            switch (action.hashCode()) {
                                case -1002667554:
                                    if (action.equals("com.lightsourcelabs.droidlab.ACTION_OMNI_SEARCH")) {
                                        stringExtra = "TRIGGER_SPOTLIGHT";
                                    } else {
                                        stringExtra = "LOCK_SCREEN_FX";
                                    }
                                    break;
                                case -853602684:
                                    if (action.equals("com.lightsourcelabs.droidlab.ACTION_SPOTLIGHT")) {
                                        stringExtra = "TRIGGER_SPOTLIGHT";
                                    } else {
                                        stringExtra = "LOCK_SCREEN_FX";
                                    }
                                    break;
                                case -151943611:
                                    action.equals("com.lightsourcelabs.droidlab.ACTION_SCREEN_OFF_FX");
                                    stringExtra = "LOCK_SCREEN_FX";
                                    break;
                                case 85175710:
                                    if (action.equals("com.lightsourcelabs.droidlab.ACTION_TASKBAR")) {
                                        stringExtra = "TOGGLE_TASKBAR";
                                    } else {
                                        stringExtra = "LOCK_SCREEN_FX";
                                    }
                                    break;
                                case 929338586:
                                    if (action.equals("com.lightsourcelabs.droidlab.ACTION_MULTI_FINGER_SWIPE")) {
                                        stringExtra = "TRIGGER_MULTI_FINGER_SWIPE";
                                    } else {
                                        stringExtra = "LOCK_SCREEN_FX";
                                    }
                                    break;
                                case 1151847187:
                                    if (action.equals("com.lightsourcelabs.droidlab.ACTION_TOGGLE_TASKBAR")) {
                                        stringExtra = "TOGGLE_TASKBAR";
                                    } else {
                                        stringExtra = "LOCK_SCREEN_FX";
                                    }
                                    break;
                                default:
                                    stringExtra = "LOCK_SCREEN_FX";
                                    break;
                            }
                        } else {
                            stringExtra = "LOCK_SCREEN_FX";
                        }
                    }
                }
            }
        }
        String upperCase = stringExtra.toUpperCase(Locale.ROOT);
        AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case -2081717735:
                if (upperCase.equals("OPEN_OMNI_SEARCH")) {
                    str = "TRIGGER_SPOTLIGHT";
                } else {
                    str = stringExtra;
                }
                break;
            case -1015619201:
                if (upperCase.equals("OPEN_SPOTLIGHT")) {
                    str = "TRIGGER_SPOTLIGHT";
                } else {
                    str = stringExtra;
                }
                break;
            case -819255218:
                if (!upperCase.equals("TASKBAR")) {
                    str = stringExtra;
                }
                break;
            case -141911897:
                if (!upperCase.equals("TRIGGER_TASKBAR")) {
                    str = stringExtra;
                }
                break;
            case -69301206:
                if (upperCase.equals("MULTI_FINGER_SWIPE")) {
                    str = "TRIGGER_MULTI_FINGER_SWIPE";
                } else {
                    str = stringExtra;
                }
                break;
            case -52303261:
                if (!upperCase.equals("TOGGLE_TASKBAR")) {
                    str = stringExtra;
                }
                break;
            case 901442623:
                if (upperCase.equals("OPEN_MULTI_FINGER_SWIPE")) {
                    str = "TRIGGER_MULTI_FINGER_SWIPE";
                } else {
                    str = stringExtra;
                }
                break;
            case 1202324313:
                if (!upperCase.equals("OPEN_TASKBAR")) {
                    str = stringExtra;
                }
                break;
            case 1225733889:
                if (upperCase.equals("OMNISEARCH")) {
                    str = "TRIGGER_SPOTLIGHT";
                } else {
                    str = stringExtra;
                }
                break;
            case 1807164558:
                if (upperCase.equals("OMNI_SEARCH")) {
                    str = "TRIGGER_SPOTLIGHT";
                } else {
                    str = stringExtra;
                }
                break;
            case 1866636596:
                if (upperCase.equals("SPOTLIGHT")) {
                    str = "TRIGGER_SPOTLIGHT";
                } else {
                    str = stringExtra;
                }
                break;
            case 2076491879:
                if (upperCase.equals("TRIGGER_OMNI_SEARCH")) {
                    str = "TRIGGER_SPOTLIGHT";
                } else {
                    str = stringExtra;
                }
                break;
            default:
                str = stringExtra;
                break;
        }
        Intent intent8 = getIntent();
        if (intent8 == null || (stringExtra2 = intent8.getStringExtra("extra_data")) == null) {
            Intent intent9 = getIntent();
            stringExtra2 = intent9 != null ? intent9.getStringExtra("extraData") : null;
            if (stringExtra2 == null) {
                Intent intent10 = getIntent();
                if (intent10 != null && (data = intent10.getData()) != null) {
                    queryParameter = data.getQueryParameter("extra");
                }
            } else {
                queryParameter = stringExtra2;
            }
        } else {
            queryParameter = stringExtra2;
        }
        SharedPreferences sharedPreferences = getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = getSharedPreferences("droidlab_prefs", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (sharedPreferences.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences.getBoolean("droidlab_is_premium", false) || sharedPreferences2.getBoolean("droidlab_is_premium", false)) {
            z4 = true;
        } else {
            boolean z5 = sharedPreferences2.getBoolean("is_trial_expired", false) || sharedPreferences.getBoolean("flutter.is_trial_expired", false);
            long j5 = sharedPreferences2.getLong("trial_start_time", 0L);
            if (j5 <= 0) {
                j5 = sharedPreferences.getLong("flutter.trial_start_time", 0L);
            }
            try {
                j4 = getPackageManager().getPackageInfo(getPackageName(), 0).firstInstallTime;
            } catch (Exception unused) {
                j4 = 0;
            }
            if (j5 <= 0) {
                j5 = j4;
            }
            z4 = !(z5 || (j5 > 0 && jCurrentTimeMillis > j5 + 604800000));
        }
        if (!z4) {
            Toast.makeText(this, "DroidLab Premium required to trigger shortcuts", 0).show();
            boolean z6 = C0112g.f323c;
            AbstractC1312d.m2356B(this, "SHORTCUT_ACTION", str);
            m4086i();
            return;
        }
        if (str.equals("LOCK_SCREEN_FX")) {
            Context applicationContext = getApplicationContext();
            AbstractC3284h.m5897d(applicationContext, "getApplicationContext(...)");
            C0646o c0646oM4371z = C0646o.f2688m.m4371z(applicationContext);
            c0646oM4371z.f2691b.post(new RunnableC0215O1(c0646oM4371z, true, 3));
        } else {
            Context applicationContext2 = getApplicationContext();
            AbstractC3284h.m5897d(applicationContext2, "getApplicationContext(...)");
            new C0112g(applicationContext2).m300j(str, queryParameter, true);
        }
        m4086i();
    }
}
