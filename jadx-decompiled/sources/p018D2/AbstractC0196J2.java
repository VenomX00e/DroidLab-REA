package p018D2;

import android.R;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p005B.AbstractC0025a;
import p013C2.RunnableC0095V;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2351n;
import p156j3.C2357t;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.J2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0196J2 {

    /* JADX INFO: renamed from: a */
    public static WindowManager f617a;

    /* JADX INFO: renamed from: b */
    public static C0359u2 f618b;

    /* JADX INFO: renamed from: c */
    public static LinearLayout f619c;

    /* JADX INFO: renamed from: d */
    public static LinearLayout f620d;

    /* JADX INFO: renamed from: e */
    public static ScrollView f621e;

    /* JADX INFO: renamed from: h */
    public static boolean f624h;

    /* JADX INFO: renamed from: i */
    public static InterfaceC3202a f625i;

    /* JADX INFO: renamed from: j */
    public static C0192I2 f626j;

    /* JADX INFO: renamed from: k */
    public static Typeface f627k;

    /* JADX INFO: renamed from: l */
    public static boolean f628l;

    /* JADX INFO: renamed from: f */
    public static List f622f = C2357t.f8136i;

    /* JADX INFO: renamed from: g */
    public static final Handler f623g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: m */
    public static final List f629m = AbstractC2348k.m4531m0(new C0176E2[]{new C0176E2("TOGGLE_FLASHLIGHT", "Flashlight", 63343), new C0176E2("TAKE_SCREENSHOT", "Take Screenshot", 983351), new C0176E2("LOCK_SCREEN", "Lock Screen", 63624), new C0176E2("LAUNCH_CAMERA", "Open Camera", 983181), new C0176E2("MEDIA_PLAY_PAUSE", "Play/Pause Media", 983200), new C0176E2("MEDIA_NEXT", "Next Track", 983442), new C0176E2("MEDIA_PREV", "Previous Track", 983443), new C0176E2("MEDIA_FORWARD", "Forward Media", 983213), new C0176E2("MEDIA_REWIND", "Rewind Media", 983214), new C0176E2("TOGGLE_SILENT", "Mute Phone", 983705), new C0176E2("TOGGLE_VIBRATION", "Vibration Mode", 59041), new C0176E2("TOGGLE_DND", "Do Not Disturb", 63176), new C0176E2("OPEN_ASSISTANT", "Voice Assistant", 62859), new C0176E2("UNDO", "Undo Typing", 983649), new C0176E2("REDO", "Redo Typing", 983271), new C0176E2("VOLUME_UP", "Volume Up", 983706), new C0176E2("VOLUME_DOWN", "Volume Down", 983703), new C0176E2("EXPAND_NOTIFICATIONS", "Expand Notifications", 983082), new C0176E2("OPEN_QUICK_SETTINGS", "Quick Settings", 983396), new C0176E2("TOGGLE_WIFI", "Toggle Wi-Fi", 983743), new C0176E2("TOGGLE_BLUETOOTH", "Toggle Bluetooth", 62916), new C0176E2("TOGGLE_ROTATION", "Auto Rotate", 983348), new C0176E2("TOGGLE_AUTO_BRIGHTNESS", "Auto Brightness", 62952), new C0176E2("TOGGLE_OUTDOOR_MODE", "Outdoor Mode", 58416), new C0176E2("TOGGLE_MOBILE_DATA", "Mobile Data", 63739), new C0176E2("OPEN_MAPS", "Open Maps", 63648), new C0176E2("OPEN_QR_SCANNER", "QR Scanner", 983244), new C0176E2("OPEN_WALLET", "Open Wallet", 985132), new C0176E2("VOICE_NOTE", "Voice Note", 63677), new C0176E2("SHARE_LOCATION", "Share Location", 983401), new C0176E2("AI_TRANSLATE", "AI Translate", 983632), new C0176E2("EMERGENCY_SOS", "Emergency SOS", 985079), new C0176E2("READ_SCREEN", "Read Screen Aloud", 983269), new C0176E2("MAGNIFY", "Magnify", 983758), new C0176E2("TOGGLE_NFC", "Toggle NFC", 983043), new C0176E2("TOGGLE_MIC", "Mute Microphone", 63676), new C0176E2("QUICK_NOTE", "Quick Note", 983072), new C0176E2("TIMER_TRIGGER", "Start Timer", 983612), new C0176E2("TOGGLE_LOCATION", "Toggle Location", 63620), new C0176E2("TOGGLE_POWER_MENU", "Power Menu", 983224), new C0176E2("TOGGLE_AIRPLANE_MODE", "Airplane Mode", 62796), new C0176E2("OPEN_RECENT_APPS", "Recent Apps", 63352), new C0176E2("OPEN_MOST_USED_APPS", "Most Used Apps", 63428), new C0176E2("TOGGLE_SPLIT_SCREEN", "Split Screen", 983479), new C0176E2("KEEP_SCREEN_AWAKE", "Keep Screen Awake", 983346), new C0176E2("RECORD_VIDEO", "Record Video", 983678), new C0176E2("TOGGLE_HOTSPOT", "Hotspot", 983746), new C0176E2("READ_CLIPBOARD", "Read Clipboard Aloud", 62853), new C0176E2("LAUNCH_SELFIE_CAMERA", "Selfie Camera", 62989), new C0176E2("TOGGLE_MEDIA_MUTE", "Mute Media", 983704), new C0176E2("OPEN_CALCULATOR", "Calculator", 62973), new C0176E2("STROBE_FLASHLIGHT", "Strobe Flashlight", 983713), new C0176E2("COPY_SCREEN_TEXT", "Copy Screen Text", 63084), new C0176E2("TRIGGER_SPOTLIGHT", "Search (Spotlight)", 983357), new C0176E2("TRIGGER_LIVE_TEXT", "Live Text", 983582), new C0176E2("TRIGGER_FLOATPIN", "FloatPin Notes", 983195), new C0176E2("TRIGGER_CLIPBOARD", "Clipboard", 63087), new C0176E2("TRIGGER_AUDIO_SCREEN", "Audio Screen", 57777), new C0176E2("TRIGGER_MULTI_FINGER_SWIPE", "Multi Finger Swipe", 983550), new C0176E2("SWIPE_TO_TOP_OR_PREV", "Swipe to Top / Prev", 983881), new C0176E2("SWIPE_DOWN_OR_NEXT", "Swipe Down / Next", 983878), new C0176E2("TRIGGER_BACK", "Back", 62834), new C0176E2("TRIGGER_HOME", "Home", 63477), new C0176E2("PREV_RECENT_APP", "Previous App", 983879), new C0176E2("NEXT_RECENT_APP", "Next App", 983876), new C0176E2("SWITCH_AUDIO_OUTPUT", "Switch Audio Output", 983706), new C0176E2("CREATE_CALENDAR_EVENT", "Create Calendar Event", 62921), new C0176E2("CREATE_ALARM", "Create Alarm", 62800)});

    /* JADX INFO: renamed from: a */
    public static void m482a() {
        WindowManager windowManager;
        C0359u2 c0359u2 = f618b;
        if (c0359u2 == null || (windowManager = f617a) == null || f624h) {
            return;
        }
        f624h = true;
        Context context = c0359u2.getContext();
        AbstractC3284h.m5897d(context, "getContext(...)");
        C0192I2 c0192i2 = f626j;
        if (c0192i2 != null) {
            try {
                context.unregisterReceiver(c0192i2);
            } catch (Exception unused) {
            }
        }
        f626j = null;
        Object systemService = c0359u2.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(c0359u2.getWindowToken(), 0);
        }
        c0359u2.animate().alpha(0.0f).setDuration(200L).withEndAction(new RunnableC0095V(c0359u2, 14, windowManager)).start();
    }

    /* JADX INFO: renamed from: b */
    public static int m483b(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m484c(int i4, Context context, String str) {
        try {
            Drawable applicationIcon = context.getPackageManager().getApplicationIcon(str);
            AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i4, Bitmap.Config.ARGB_8888);
            AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (!(applicationIcon instanceof AdaptiveIconDrawable)) {
                applicationIcon.setBounds(0, 0, i4, i4);
                applicationIcon.draw(canvas);
                return bitmapCreateBitmap;
            }
            Drawable background = ((AdaptiveIconDrawable) applicationIcon).getBackground();
            if (background != null) {
                background.setBounds(0, 0, i4, i4);
                background.draw(canvas);
            }
            Drawable foreground = ((AdaptiveIconDrawable) applicationIcon).getForeground();
            if (foreground != null) {
                foreground.setBounds(0, 0, i4, i4);
                foreground.draw(canvas);
            }
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m485d(Context context, String str) {
        List<LauncherActivityInfo> activityList;
        try {
            Intent intent = null;
            if (AbstractC0437g.m1009h0(str, "#user_", false)) {
                String strM1006C0 = AbstractC0437g.m1006C0(str, "#user_");
                Long lM1039g0 = AbstractC0444n.m1039g0(AbstractC0437g.m1004A0(str, "#user_"));
                if (lM1039g0 != null) {
                    Object systemService = context.getSystemService("user");
                    UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
                    UserHandle userForSerialNumber = userManager != null ? userManager.getUserForSerialNumber(lM1039g0.longValue()) : null;
                    Object systemService2 = context.getSystemService("launcherapps");
                    LauncherApps launcherApps = systemService2 instanceof LauncherApps ? (LauncherApps) systemService2 : null;
                    if (userForSerialNumber != null && launcherApps != null && (activityList = launcherApps.getActivityList(strM1006C0, userForSerialNumber)) != null && !activityList.isEmpty()) {
                        launcherApps.startMainActivity(activityList.get(0).getComponentName(), userForSerialNumber, null, null);
                        m482a();
                        return;
                    }
                }
            }
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(AbstractC0437g.m1006C0(str, "#user_"));
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268435456);
                intent = launchIntentForPackage;
            }
            if (intent != null) {
                context.startActivity(intent);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        m482a();
    }

    /* JADX INFO: renamed from: e */
    public static void m486e(Context context, String str, String str2) {
        Uri uriWithAppendedId;
        try {
            if (str2.length() <= 0 || str.length() <= 0) {
                uriWithAppendedId = str.length() > 0 ? ContentUris.withAppendedId(ContactsContract.Contacts.CONTENT_URI, Long.parseLong(str)) : null;
            } else {
                uriWithAppendedId = ContactsContract.Contacts.getLookupUri(Long.parseLong(str), str2);
            }
            if (uriWithAppendedId != null) {
                Intent intent = new Intent("android.intent.action.VIEW", uriWithAppendedId);
                intent.addFlags(268435456);
                context.startActivity(intent);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        m482a();
    }

    /* JADX INFO: renamed from: f */
    public static void m487f(Context context, LinearLayout linearLayout) {
        byte b4;
        linearLayout.removeAllViews();
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        String string = sharedPreferences.getString("flutter.feature_config_omnisearch_pinned_apps", "");
        List listM1026y0 = AbstractC0437g.m1026y0(string != null ? string : "", new String[]{","}, 6);
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
        Iterator it = listM1026y0.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC0437g.m1008E0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#25FFFFFF"));
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, m483b(context, 1.2f)));
        linearLayout.addView(view);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        int i5 = 1;
        horizontalScrollView.setOverScrollMode(1);
        int i6 = -2;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = m483b(context, 16.0f);
        layoutParams.leftMargin = m483b(context, 14.0f);
        layoutParams.rightMargin = m483b(context, 14.0f);
        horizontalScrollView.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(8388611);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        horizontalScrollView.addView(linearLayout2);
        linearLayout.addView(horizontalScrollView);
        String string2 = sharedPreferences.getString("flutter.feature_config_omnisearch_icon_shape", "circle");
        if (string2 == null) {
            string2 = "circle";
        }
        boolean z4 = sharedPreferences.getBoolean("flutter.feature_config_omnisearch_show_names", true);
        int size2 = arrayList2.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj2 = arrayList2.get(i7);
            i7++;
            String str = (String) obj2;
            if (AbstractC0437g.m1008E0(str).toString().length() != 0) {
                ViewOnClickListenerC0379z2 viewOnClickListenerC0379z2 = new ViewOnClickListenerC0379z2(0, context, str);
                LinearLayout linearLayoutM43e = AbstractC0025a.m43e(context, i5, i5);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(m483b(context, 58.0f), i6);
                layoutParams2.rightMargin = m483b(context, 10.0f);
                linearLayoutM43e.setLayoutParams(layoutParams2);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setLayoutParams(new LinearLayout.LayoutParams(m483b(context, 48.0f), m483b(context, 48.0f)));
                frameLayout.setOnClickListener(viewOnClickListenerC0379z2);
                GradientDrawable gradientDrawable = new GradientDrawable();
                if (string2.equals("circle")) {
                    gradientDrawable.setShape(1);
                } else {
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(m483b(context, string2.equals("squircle") ? 16.0f : string2.equals("rounded_square") ? 10.0f : 0.0f));
                }
                gradientDrawable.setColor(Color.parseColor("#14FFFFFF"));
                gradientDrawable.setStroke(m483b(context, 1.0f), Color.parseColor("#28FFFFFF"));
                frameLayout.setBackground(gradientDrawable);
                frameLayout.setClipToOutline(true);
                ImageView imageView = new ImageView(context);
                Bitmap bitmapM484c = m484c(m483b(context, 48.0f), context, str);
                if (bitmapM484c != null) {
                    imageView.setImageBitmap(bitmapM484c);
                } else {
                    imageView.setImageResource(R.drawable.sym_def_app_icon);
                }
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(imageView);
                linearLayoutM43e.addView(frameLayout);
                if (z4) {
                    for (Map map : f622f) {
                        if (AbstractC3284h.m5894a(map.get("package"), str)) {
                            String str2 = (String) map.get("name");
                            if (str2 == null) {
                                break;
                            }
                            str = str2;
                            break;
                        }
                    }
                    TextView textView = new TextView(context);
                    textView.setText(str);
                    textView.setTextColor(Color.parseColor("#B3FFFFFF"));
                    textView.setTextSize(9.5f);
                    textView.setGravity(17);
                    i5 = 1;
                    textView.setMaxLines(1);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    i6 = -2;
                    b4 = -1;
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams3.topMargin = m483b(context, 4.0f);
                    textView.setLayoutParams(layoutParams3);
                    textView.setOnClickListener(viewOnClickListenerC0379z2);
                    linearLayoutM43e.addView(textView);
                } else {
                    i5 = 1;
                    i6 = -2;
                    b4 = -1;
                }
                linearLayout2.addView(linearLayoutM43e);
            }
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 24211. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    /* JADX INFO: renamed from: g */
    public static void m488g(android.content.Context r34, java.lang.String r35) {
        /*
            Method dump skipped, instruction units count: 2421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p018D2.AbstractC0196J2.m488g(android.content.Context, java.lang.String):void");
    }
}
