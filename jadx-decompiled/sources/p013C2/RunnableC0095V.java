package p013C2;

import android.app.job.JobParameters;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.ArrayList;
import java.util.List;
import p005B.AbstractC0025a;
import p018D2.AbstractC0196J2;
import p018D2.AbstractC0370x1;
import p018D2.C0187H1;
import p018D2.C0203L1;
import p018D2.C0224Q2;
import p018D2.C0230S1;
import p018D2.C0231S2;
import p018D2.C0246W1;
import p018D2.C0279d3;
import p018D2.C0291g0;
import p018D2.C0323m2;
import p018D2.C0343q2;
import p018D2.C0366w1;
import p018D2.ComponentCallbacks2C0314k3;
import p018D2.ComponentCallbacksC0338p2;
import p018D2.RunnableC0341q0;
import p018D2.ViewOnTouchListenerC0161B;
import p018D2.ViewOnTouchListenerC0345r0;
import p033G2.C0646o;
import p033G2.C0647p;
import p047J2.C0926g;
import p047J2.C0932m;
import p094V.C1417a;
import p094V.ViewOnAttachStateChangeListenerC1419c;
import p106Y2.C1497l;
import p110Z2.C1529h;
import p117b.AbstractActivityC1798l;
import p117b.C1792f;
import p117b.C1805s;
import p146h2.C2148g;
import p159k1.C2412i;
import p162l.C2501q;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C2.V */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0095V implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f274i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f275j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f276k;

    public /* synthetic */ RunnableC0095V(Object obj, int i4, Object obj2) {
        this.f274i = i4;
        this.f275j = obj;
        this.f276k = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:213:0x0411  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        int i4;
        switch (this.f274i) {
            case 0:
                C1497l c1497l = (C1497l) this.f275j;
                Object obj = this.f276k;
                MainActivity mainActivity = MainActivity.f6823T;
                c1497l.m2709d(obj);
                return;
            case 1:
                float[] fArr = (float[]) this.f275j;
                MainActivity mainActivity2 = (MainActivity) this.f276k;
                ArrayList arrayList = new ArrayList();
                for (float f : fArr) {
                    arrayList.add(Double.valueOf(f));
                }
                C1529h c1529h = mainActivity2.f6855t;
                if (c1529h != null) {
                    c1529h.m2769a(arrayList);
                    return;
                }
                return;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ClipData clipData = (ClipData) this.f275j;
                ClipboardManager clipboardManager = (ClipboardManager) this.f276k;
                TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                try {
                    Object obj2 = C0291g0.f1161p;
                    C0291g0.f1169x = System.currentTimeMillis() + 500;
                    if (clipData != null) {
                        clipboardManager.setPrimaryClip(clipData);
                    } else if (Build.VERSION.SDK_INT >= 28) {
                        clipboardManager.clearPrimaryClip();
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C0291g0 c0291g0 = (C0291g0) this.f275j;
                List list = (List) this.f276k;
                if (c0291g0.f1178i != null) {
                    c0291g0.m666d(list);
                    return;
                }
                return;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                ((C0291g0) this.f275j).m668f((View) this.f276k);
                return;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                C0291g0 c0291g1 = (C0291g0) this.f275j;
                FrameLayout frameLayout = (FrameLayout) this.f276k;
                Object obj3 = C0291g0.f1161p;
                GestureDetectionService gestureDetectionService = c0291g1.f1170a;
                C2148g.m4350d(gestureDetectionService);
                c0291g1.f1174e.post(new RunnableC0108e(c0291g1, frameLayout, C2148g.m4338E(gestureDetectionService), 5));
                return;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                ViewOnTouchListenerC0345r0 viewOnTouchListenerC0345r0 = (ViewOnTouchListenerC0345r0) this.f275j;
                String str = (String) this.f276k;
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j4 = viewOnTouchListenerC0345r0.f1721a0;
                RunnableC0341q0 runnableC0341q0 = viewOnTouchListenerC0345r0.f1723c0;
                Handler handler = viewOnTouchListenerC0345r0.f1707M;
                if (jUptimeMillis - j4 < 300) {
                    viewOnTouchListenerC0345r0.f1722b0 = str;
                    handler.removeCallbacks(runnableC0341q0);
                    handler.postDelayed(runnableC0341q0, 300 - (jUptimeMillis - viewOnTouchListenerC0345r0.f1721a0));
                    return;
                }
                handler.removeCallbacks(runnableC0341q0);
                Toast toast = viewOnTouchListenerC0345r0.f1720Z;
                if (toast != null) {
                    toast.cancel();
                }
                Toast toastMakeText = Toast.makeText(viewOnTouchListenerC0345r0.f1724i, str, 0);
                viewOnTouchListenerC0345r0.f1720Z = toastMakeText;
                if (toastMakeText != null) {
                    toastMakeText.show();
                }
                viewOnTouchListenerC0345r0.f1721a0 = jUptimeMillis;
                viewOnTouchListenerC0345r0.f1722b0 = null;
                return;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                C0366w1 c0366w1 = (C0366w1) this.f275j;
                WindowManager windowManager = (WindowManager) this.f276k;
                try {
                    c0366w1.setVisibility(8);
                    windowManager.removeView(c0366w1);
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                AbstractC0370x1.f1846b = null;
                AbstractC0370x1.f1848d = false;
                Log.d("DroidLab.MultiFinger", "Multi-Finger Swipe overlay dismissed.");
                return;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                TapAccessibilityService tapAccessibilityService2 = (TapAccessibilityService) this.f275j;
                Context context = (Context) this.f276k;
                if (AbstractC0370x1.f1846b != null || AbstractC0370x1.f1848d) {
                    return;
                }
                if (tapAccessibilityService2 != null) {
                    context = tapAccessibilityService2;
                }
                Object systemService = context.getSystemService("window");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                AbstractC0370x1.f1845a = (WindowManager) systemService;
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, tapAccessibilityService2 != null ? 2032 : 2038, -2147483384, -3);
                layoutParams.gravity = 8388659;
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                if (i5 >= 31) {
                    layoutParams.flags |= 4;
                    layoutParams.setBlurBehindRadius(30);
                }
                C0366w1 c0366w2 = new C0366w1(context);
                AbstractC0370x1.f1846b = c0366w2;
                c0366w2.setAlpha(0.0f);
                WindowManager windowManager2 = AbstractC0370x1.f1845a;
                if (windowManager2 != null) {
                    windowManager2.addView(AbstractC0370x1.f1846b, layoutParams);
                }
                C0366w1 c0366w3 = AbstractC0370x1.f1846b;
                if (c0366w3 != null && (viewPropertyAnimatorAnimate = c0366w3.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(250L)) != null) {
                    duration.start();
                }
                Log.d("DroidLab.MultiFinger", "Multi-Finger Swipe overlay displayed successfully.");
                return;
            case 9:
                ((C0203L1) this.f275j).m505p((C0187H1) this.f276k);
                return;
            case 10:
                C0230S1 c0230s1 = (C0230S1) this.f275j;
                ImageView imageView = (ImageView) this.f276k;
                if (c0230s1.f845t) {
                    imageView.setImageResource(R.drawable.ic_chevron_down);
                    imageView.setVisibility(0);
                    return;
                }
                if (!c0230s1.f843r) {
                    imageView.setImageResource(R.drawable.ic_unfold_more);
                    imageView.setVisibility(0);
                    return;
                }
                float f4 = c0230s1.f844s;
                if (f4 > 0.0f) {
                    imageView.setImageResource(R.drawable.ic_chevron_down);
                    imageView.setVisibility(0);
                    return;
                } else if (f4 < 0.0f) {
                    imageView.setImageResource(R.drawable.ic_chevron_up);
                    imageView.setVisibility(0);
                    return;
                } else {
                    imageView.setImageResource(R.drawable.ic_unfold_more);
                    imageView.setVisibility(0);
                    return;
                }
            case 11:
                C0246W1 c0246w1 = (C0246W1) this.f275j;
                String str2 = (String) this.f276k;
                if (c0246w1.f952f != null) {
                    c0246w1.m597b();
                    return;
                }
                TapAccessibilityService tapAccessibilityService3 = TapAccessibilityService.f6868F;
                Context context2 = tapAccessibilityService3 != null ? tapAccessibilityService3 : c0246w1.f947a;
                if (c0246w1.f950d == null) {
                    Object systemService2 = context2.getSystemService("window");
                    AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
                    c0246w1.f950d = (WindowManager) systemService2;
                }
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams((str2.equals("top") || str2.equals("bottom")) ? -2 : c0246w1.m599d(180.0f), (str2.equals("top") || str2.equals("bottom")) ? c0246w1.m599d(140.0f) : -2, tapAccessibilityService3 != null ? 2032 : 2038, 262176, -3);
                int iHashCode = str2.hashCode();
                if (iHashCode != -1383228885) {
                    if (iHashCode != 115029) {
                        if (iHashCode == 3317767 && str2.equals("left")) {
                            i4 = 8388627;
                        } else {
                            i4 = 8388629;
                        }
                    } else if (str2.equals("top")) {
                        i4 = 49;
                    } else {
                        i4 = 8388629;
                    }
                } else if (str2.equals("bottom")) {
                    i4 = 81;
                } else {
                    i4 = 8388629;
                }
                layoutParams2.gravity = i4;
                switch (str2.hashCode()) {
                    case -1383228885:
                        if (str2.equals("bottom")) {
                            layoutParams2.y = c0246w1.m599d(15.0f);
                        }
                        break;
                    case 115029:
                        if (str2.equals("top")) {
                            layoutParams2.y = c0246w1.m599d(15.0f);
                        }
                        break;
                    case 3317767:
                        if (str2.equals("left")) {
                            layoutParams2.x = c0246w1.m599d(15.0f);
                        }
                        break;
                    case 108511772:
                        if (str2.equals("right")) {
                            layoutParams2.x = c0246w1.m599d(15.0f);
                        }
                        break;
                }
                LinearLayout linearLayout = new LinearLayout(context2);
                linearLayout.setOrientation(1);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(Color.parseColor("#121317"));
                gradientDrawable.setCornerRadius(c0246w1.m599d(16.0f));
                gradientDrawable.setStroke(c0246w1.m599d(1.5f), Color.argb(45, 255, 255, 255));
                linearLayout.setBackground(gradientDrawable);
                linearLayout.setPadding(c0246w1.m599d(8.0f), c0246w1.m599d(12.0f), c0246w1.m599d(8.0f), c0246w1.m599d(12.0f));
                TextView textView = new TextView(context2);
                textView.setText("EDGE SENSE");
                textView.setTextColor(Color.parseColor("#adc6ff"));
                textView.setTextSize(10.0f);
                textView.setGravity(17);
                textView.setPadding(0, 0, 0, c0246w1.m599d(12.0f));
                textView.setTypeface(Typeface.create("sans-serif-condensed", 1));
                textView.setLetterSpacing(0.15f);
                linearLayout.addView(textView);
                LinearLayout linearLayout2 = new LinearLayout(context2);
                linearLayout2.setOrientation(0);
                linearLayout2.setWeightSum(2.0f);
                LinearLayout linearLayoutM598c = c0246w1.m598c(context2, "Camera", android.R.drawable.ic_menu_camera, "LAUNCH_CAMERA");
                LinearLayout linearLayoutM598c2 = c0246w1.m598c(context2, "Flashlight", android.R.drawable.ic_menu_compass, "TOGGLE_FLASHLIGHT");
                linearLayout2.addView(linearLayoutM598c, new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout2.addView(linearLayoutM598c2, new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout.addView(linearLayout2);
                LinearLayout linearLayout3 = new LinearLayout(context2);
                linearLayout3.setOrientation(0);
                linearLayout3.setWeightSum(2.0f);
                LinearLayout linearLayoutM598c3 = c0246w1.m598c(context2, "Screenshot", android.R.drawable.ic_menu_gallery, "TAKE_SCREENSHOT");
                LinearLayout linearLayoutM598c4 = c0246w1.m598c(context2, "Mute", android.R.drawable.ic_lock_silent_mode, "TOGGLE_SILENT");
                LinearLayout linearLayoutM598c5 = c0246w1.m598c(context2, "Vibrate", android.R.drawable.ic_lock_silent_mode, "TOGGLE_VIBRATION");
                linearLayout3.addView(linearLayoutM598c3, new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout3.addView(linearLayoutM598c4, new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout3.addView(linearLayoutM598c5, new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout.addView(linearLayout3);
                LinearLayout linearLayout4 = new LinearLayout(context2);
                linearLayout4.setOrientation(0);
                linearLayout4.setWeightSum(2.0f);
                LinearLayout linearLayoutM598c6 = c0246w1.m598c(context2, "Assistant", android.R.drawable.ic_btn_speak_now, "OPEN_ASSISTANT");
                LinearLayout linearLayoutM598c7 = c0246w1.m598c(context2, "Close", android.R.drawable.ic_menu_close_clear_cancel, "CLOSE_DRAWER");
                linearLayout4.addView(linearLayoutM598c6, new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout4.addView(linearLayoutM598c7, new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout.addView(linearLayout4);
                FrameLayout frameLayout2 = new FrameLayout(context2);
                frameLayout2.addView(linearLayout);
                frameLayout2.setOnTouchListener(new ViewOnTouchListenerC0161B(2, c0246w1));
                c0246w1.f952f = frameLayout2;
                try {
                    WindowManager windowManager3 = c0246w1.f950d;
                    if (windowManager3 != null) {
                        windowManager3.addView(frameLayout2, layoutParams2);
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    AbstractC0025a.m54p("Failed to display shortcuts drawer: ", e4.getMessage(), "DroidLab.SideSense", e4);
                    return;
                }
            case 12:
                ((C0323m2) this.f275j).removeView((View) this.f276k);
                return;
            case 13:
                final SharedPreferences sharedPreferences = (SharedPreferences) this.f275j;
                final C0343q2 c0343q2 = (C0343q2) this.f276k;
                Context context3 = c0343q2.f1667a;
                String str3 = "tap";
                try {
                    boolean z4 = sharedPreferences.getBoolean("service_active", false);
                    boolean z5 = sharedPreferences.contains("feature_config_smart_sidebar_edge_handle") ? sharedPreferences.getBoolean("feature_config_smart_sidebar_edge_handle", false) : sharedPreferences.getBoolean("feature_smart_sidebar", false);
                    if (z4 && z5) {
                        String string = sharedPreferences.getString("feature_config_smart_sidebar_position", "right");
                        if (string == null) {
                            string = "right";
                        }
                        final float fM807k = C0343q2.m807k(sharedPreferences, "feature_config_smart_sidebar_opacity", 45.0f);
                        float fM807k2 = C0343q2.m807k(sharedPreferences, "feature_config_smart_sidebar_height", 120.0f);
                        float fM807k3 = C0343q2.m807k(sharedPreferences, "feature_config_smart_sidebar_width", 18.0f);
                        float fM807k4 = C0343q2.m807k(sharedPreferences, "feature_config_smart_sidebar_offset_y", 0.0f);
                        String string2 = sharedPreferences.getString("feature_config_smart_sidebar_trigger_type", "tap");
                        if (string2 != null) {
                            str3 = string2;
                        }
                        Object systemService3 = context3.getSystemService("window");
                        AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.view.WindowManager");
                        WindowManager windowManager4 = (WindowManager) systemService3;
                        c0343q2.f1669c = windowManager4;
                        int i6 = Build.VERSION.SDK_INT;
                        Display defaultDisplay = windowManager4.getDefaultDisplay();
                        int rotation = defaultDisplay != null ? defaultDisplay.getRotation() : 0;
                        int i7 = (rotation == 1 || rotation == 3) ? context3.getResources().getDisplayMetrics().widthPixels : context3.getResources().getDisplayMetrics().heightPixels;
                        int iM813e = c0343q2.m813e(fM807k2);
                        int iM813e2 = c0343q2.m813e(fM807k3);
                        int iM813e3 = c0343q2.m813e(80.0f);
                        int iM813e4 = (i7 - iM813e) - c0343q2.m813e(120.0f);
                        int iM6059p = AbstractC3457a.m6059p((int) (i7 * 0.25f), iM813e3, iM813e4);
                        int i8 = iM6059p + (fM807k4 < 0.0f ? (int) ((fM807k4 / 100.0f) * (iM6059p - iM813e3)) : (int) ((fM807k4 / 100.0f) * (iM813e4 - iM6059p)));
                        boolean zEquals = string.equals("right");
                        final WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(0, 0, 2038, 264, -3);
                        if (i6 >= 30) {
                            layoutParams3.layoutInDisplayCutoutMode = 3;
                        }
                        if (rotation == 1) {
                            layoutParams3.gravity = zEquals ? 8388691 : 8388659;
                            layoutParams3.x = i8;
                            layoutParams3.y = 0;
                            layoutParams3.width = iM813e;
                            layoutParams3.height = iM813e2;
                        } else if (rotation == 2) {
                            layoutParams3.gravity = zEquals ? 8388691 : 8388693;
                            layoutParams3.x = 0;
                            layoutParams3.y = i8;
                            layoutParams3.width = iM813e2;
                            layoutParams3.height = iM813e;
                        } else if (rotation != 3) {
                            layoutParams3.gravity = zEquals ? 8388661 : 8388659;
                            layoutParams3.x = 0;
                            layoutParams3.y = i8;
                            layoutParams3.width = iM813e2;
                            layoutParams3.height = iM813e;
                        } else {
                            layoutParams3.gravity = zEquals ? 8388661 : 8388693;
                            layoutParams3.x = i8;
                            layoutParams3.y = 0;
                            layoutParams3.width = iM813e;
                            layoutParams3.height = iM813e2;
                        }
                        InterfaceC3202a interfaceC3202a = new InterfaceC3202a() { // from class: D2.d2
                            @Override // p211v3.InterfaceC3202a
                            /* JADX INFO: renamed from: a */
                            public final Object mo135a() {
                                GradientDrawable gradientDrawable2 = new GradientDrawable();
                                gradientDrawable2.setShape(0);
                                int i9 = (int) (((double) fM807k) * 2.55d);
                                int iM6059p2 = i9 <= 0 ? 1 : AbstractC3457a.m6059p(i9, 1, 255);
                                C0343q2 c0343q3 = c0343q2;
                                int iM803f = C0343q2.m803f(c0343q3.f1667a, sharedPreferences);
                                gradientDrawable2.setColor(Color.argb(iM6059p2, (int) ((Color.red(iM803f) * 0.3f) + 84.0f), (int) ((Color.green(iM803f) * 0.3f) + 84.0f), (int) ((Color.blue(iM803f) * 0.3f) + 84.0f)));
                                float fM813e = c0343q3.m813e(4.0f);
                                int i10 = layoutParams3.gravity;
                                if ((i10 & 80) == 80) {
                                    gradientDrawable2.setCornerRadii(new float[]{fM813e, fM813e, fM813e, fM813e, 0.0f, 0.0f, 0.0f, 0.0f});
                                    return gradientDrawable2;
                                }
                                if ((i10 & 48) == 48 && i10 != 8388659 && i10 != 8388661) {
                                    gradientDrawable2.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fM813e, fM813e, fM813e, fM813e});
                                    return gradientDrawable2;
                                }
                                if ((i10 & 8388613) == 8388613) {
                                    gradientDrawable2.setCornerRadii(new float[]{fM813e, fM813e, 0.0f, 0.0f, 0.0f, 0.0f, fM813e, fM813e});
                                    return gradientDrawable2;
                                }
                                gradientDrawable2.setCornerRadii(new float[]{0.0f, 0.0f, fM813e, fM813e, fM813e, fM813e, 0.0f, 0.0f});
                                return gradientDrawable2;
                            }
                        };
                        View view = c0343q2.f1670d;
                        if (view != null) {
                            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                            WindowManager.LayoutParams layoutParams5 = layoutParams4 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams4 : null;
                            if (layoutParams5 == null || layoutParams5.gravity != layoutParams3.gravity) {
                                c0343q2.m816m();
                            } else {
                                view.setBackground((Drawable) interfaceC3202a.mo135a());
                                c0343q2.m822u(view, str3, string);
                                try {
                                    WindowManager windowManager5 = c0343q2.f1669c;
                                    if (windowManager5 != null) {
                                        windowManager5.updateViewLayout(view, layoutParams3);
                                        return;
                                    }
                                    return;
                                } catch (Exception unused2) {
                                    c0343q2.m816m();
                                }
                            }
                        }
                        View view2 = new View(context3);
                        view2.setClickable(true);
                        view2.setFocusable(true);
                        view2.setBackground((Drawable) interfaceC3202a.mo135a());
                        c0343q2.m822u(view2, str3, string);
                        c0343q2.f1670d = view2;
                        WindowManager windowManager6 = c0343q2.f1669c;
                        if (windowManager6 != null) {
                            windowManager6.addView(view2, layoutParams3);
                        }
                        if (c0343q2.f1679m == null) {
                            ComponentCallbacksC0338p2 componentCallbacksC0338p2 = new ComponentCallbacksC0338p2(c0343q2);
                            context3.registerComponentCallbacks(componentCallbacksC0338p2);
                            c0343q2.f1679m = componentCallbacksC0338p2;
                        }
                        Log.d("DroidLab.SmartSidebar", "Smart Sidebar handle overlay added on side: ".concat(string));
                        return;
                    }
                    c0343q2.m816m();
                    return;
                } catch (Exception e5) {
                    AbstractC0025a.m54p("Failed to create Smart Sidebar handle overlay: ", e5.getMessage(), "DroidLab.SmartSidebar", e5);
                    return;
                }
            case 14:
                View view3 = (View) this.f275j;
                WindowManager windowManager7 = (WindowManager) this.f276k;
                try {
                    view3.setVisibility(8);
                    windowManager7.removeView(view3);
                    break;
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
                AbstractC0196J2.f618b = null;
                AbstractC0196J2.f619c = null;
                AbstractC0196J2.f620d = null;
                AbstractC0196J2.f621e = null;
                AbstractC0196J2.f625i = null;
                AbstractC0196J2.f624h = false;
                return;
            case 15:
                ((InputMethodManager) this.f275j).showSoftInput((EditText) this.f276k, 1);
                return;
            case 16:
                C0231S2 c0231s2 = (C0231S2) this.f275j;
                C0224Q2 c0224q2 = (C0224Q2) this.f276k;
                synchronized (c0231s2.f857c) {
                }
                c0231s2.m575q();
                return;
            case 17:
                C0279d3 c0279d3 = (C0279d3) this.f275j;
                FrameLayout frameLayout3 = (FrameLayout) this.f276k;
                if (c0279d3.f1117u) {
                    frameLayout3.setVisibility(8);
                    return;
                }
                return;
            case 18:
                C0279d3 c0279d4 = (C0279d3) this.f275j;
                try {
                    c0279d4.f1099c.removeView((View) this.f276k);
                    break;
                } catch (Exception unused3) {
                }
                c0279d4.f1112p = null;
                c0279d4.f1113q = false;
                return;
            case 19:
                ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = (ComponentCallbacks2C0314k3) this.f275j;
                FrameLayout frameLayout4 = (FrameLayout) this.f276k;
                boolean z6 = componentCallbacks2C0314k3.f1376i.getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_config_touchpad_floating_button", false);
                frameLayout4.setVisibility(8);
                FrameLayout frameLayout5 = componentCallbacks2C0314k3.f1380m;
                if (frameLayout5 != null) {
                    frameLayout5.setVisibility(8);
                }
                if (!z6) {
                    componentCallbacks2C0314k3.m679b(true);
                    return;
                } else {
                    componentCallbacks2C0314k3.f1371P = true;
                    componentCallbacks2C0314k3.m683f();
                    return;
                }
            case 20:
                ComponentCallbacks2C0314k3 componentCallbacks2C0314k4 = (ComponentCallbacks2C0314k3) this.f275j;
                View view4 = (View) this.f276k;
                try {
                    try {
                        WindowManager windowManager8 = componentCallbacks2C0314k4.f1378k;
                        if (windowManager8 != null) {
                            windowManager8.removeViewImmediate(view4);
                        }
                        break;
                    } catch (Exception unused4) {
                    }
                } catch (Exception unused5) {
                    WindowManager windowManager9 = componentCallbacks2C0314k4.f1378k;
                    if (windowManager9 != null) {
                        windowManager9.removeView(view4);
                    }
                    break;
                }
                if (AbstractC3284h.m5894a(componentCallbacks2C0314k4.f1372Q, view4)) {
                    componentCallbacks2C0314k4.f1372Q = null;
                }
                componentCallbacks2C0314k4.f1371P = false;
                componentCallbacks2C0314k4.f1373R = true;
                componentCallbacks2C0314k4.m684g(true);
                return;
            case 21:
                C0646o c0646o = (C0646o) this.f275j;
                C0647p c0647p = (C0647p) this.f276k;
                if (c0646o.f2695f && AbstractC3284h.m5894a(c0646o.f2694e, c0647p)) {
                    Log.w("ScreenOffFxManager", "Screen Off FX absolute failsafe timer triggered: forcing cleanup");
                    c0646o.m1245a();
                    return;
                }
                return;
            case 22:
                TextToSpeech textToSpeech = (TextToSpeech) this.f275j;
                C0926g c0926g = (C0926g) this.f276k;
                try {
                    textToSpeech.stop();
                    textToSpeech.shutdown();
                    c0926g.getClass();
                    Log.d("DroidLab.ProximityReader", "TTS background shutdown completed");
                    return;
                } catch (Throwable th) {
                    c0926g.getClass();
                    AbstractC0025a.m60v("Error shutting down TTS in background: ", th.getMessage(), "DroidLab.ProximityReader");
                    return;
                }
            case 23:
                C0932m c0932m = (C0932m) this.f275j;
                SharedPreferences sharedPreferences2 = (SharedPreferences) this.f276k;
                if (c0932m.f3615p && c0932m.m1747d() && !c0932m.m1746c()) {
                    float f5 = sharedPreferences2.getFloat("feature_config_smart_ear_distance", 5.0f);
                    float f6 = c0932m.f3611l;
                    if (f6 == -1.0f || f6 >= f5) {
                        Log.d("DroidLab.SmartEar", "Auto-toggling speakerphone ON at call start (after delay).");
                        c0932m.m1750g(true);
                    }
                }
                c0932m.f3615p = false;
                return;
            case 24:
                ((C2501q) this.f275j).m4848d((Typeface) this.f276k);
                return;
            case 25:
                C1417a.m2509a((ViewOnAttachStateChangeListenerC1419c) this.f275j, (LongSparseArray) this.f276k);
                return;
            case 26:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.f275j;
                JobParameters jobParameters = (JobParameters) this.f276k;
                int i9 = JobInfoSchedulerService.f6450i;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            default:
                AbstractActivityC1798l abstractActivityC1798l = (AbstractActivityC1798l) this.f275j;
                C1805s c1805s = (C1805s) this.f276k;
                int i10 = AbstractActivityC1798l.f6279A;
                abstractActivityC1798l.f6280i.mo3597a(new C1792f(c1805s, abstractActivityC1798l));
                return;
        }
    }
}
