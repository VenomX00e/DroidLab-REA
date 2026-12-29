package com.lightsourcelabs.droidlab.widget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import com.lightsourcelabs.droidlab.MainActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;
import p013C2.C0112g;
import p013C2.RunnableC0098Y;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p056L2.RunnableC1031d;
import p056L2.RunnableC1032e;
import p146h2.C2148g;
import p156j3.AbstractC2361x;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class HomescreenWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: a */
    public static final ExecutorService f6906a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b */
    public static final Set f6907b = AbstractC2361x.m4629p("TAKE_SCREENSHOT", "LOCK_SCREEN", "LOCK_SCREEN_FX", "LAUNCH_APP", "LAUNCH_SHORTCUT", "TASKER_TASK", "TOGGLE_BLUETOOTH", "OPEN_WALLET", "TOGGLE_WIFI", "TOGGLE_NFC", "QUICK_NOTE", "TIMER_TRIGGER", "UNDO", "REDO", "OPEN_RECENT_APPS", "OPEN_MOST_USED_APPS", "CALL_CONTACT", "TOGGLE_SPLIT_SCREEN", "KEEP_SCREEN_AWAKE", "RECORD_VIDEO", "READ_CLIPBOARD", "COPY_SCREEN_TEXT", "TRIGGER_FLOATPIN", "TRIGGER_SIDE_DECK", "TOGGLE_SIDE_DECK", "OPEN_FLOAT_WEB", "TRIGGER_FLOAT_WEB", "TOGGLE_FLOAT_WIDGET", "MINIMIZE_FLOAT_WIDGET", "TRIGGER_FLOATING_APPS", "OPEN_FLOATING_APPS", "OPEN_APP_BUBBLE", "LAUNCH_APP_BUBBLE", "TRIGGER_CLIPBOARD", "TRIGGER_SPOTLIGHT", "TRIGGER_LIVE_TEXT", "TRIGGER_MULTI_FINGER_SWIPE", "TRIGGER_TOUCHPAD", "TOGGLE_TOUCHPAD", "SWITCH_AUDIO_OUTPUT", "CREATE_ALARM", "MEDIA_FORWARD", "MEDIA_REWIND", "ADAPTIVE_VOLUME", "STUDIO_ROUTINE");

    @Override // android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i4, Bundle bundle) {
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(appWidgetManager, "awm");
        f6906a.execute(new RunnableC1032e(context, appWidgetManager, i4, 0));
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDeleted(Context context, int[] iArr) {
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(iArr, "ids");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("homescreen_widgets", 0).edit();
        for (int i4 : iArr) {
            editorEdit.remove("w" + i4);
        }
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0291  */
    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        String str2;
        ComponentName componentNameUnflattenFromString;
        List<LauncherActivityInfo> activityList;
        long j4;
        long j5;
        Context context2 = context;
        AbstractC3284h.m5898e(context2, "context");
        AbstractC3284h.m5898e(intent, "intent");
        super.onReceive(context, intent);
        if (AbstractC3284h.m5894a(intent.getAction(), "com.lightsourcelabs.droidlab.widget.PIN_WIDGET_SUCCESS")) {
            int intExtra = intent.getIntExtra("appWidgetId", 0);
            String stringExtra = intent.getStringExtra("pending_widget_config");
            if (intExtra == 0 || stringExtra == null || stringExtra.length() == 0) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(stringExtra);
                int iOptInt = jSONObject.optInt("appWidgetId", 0);
                jSONObject.put("appWidgetId", intExtra);
                context2.getSharedPreferences("homescreen_widgets", 0).edit().putString("w" + intExtra, jSONObject.toString()).apply();
                SharedPreferences sharedPreferences = context2.getSharedPreferences("FlutterSharedPreferences", 0);
                String string = sharedPreferences.getString("flutter.droidlab_homescreen_widgets_data", null);
                JSONObject jSONObject2 = (string == null || string.length() == 0) ? new JSONObject() : new JSONObject(string);
                jSONObject2.put(String.valueOf(intExtra), jSONObject);
                if (iOptInt != 0 && !AbstractC3284h.m5894a(String.valueOf(iOptInt), String.valueOf(intExtra))) {
                    jSONObject2.remove(String.valueOf(iOptInt));
                }
                sharedPreferences.edit().putString("flutter.droidlab_homescreen_widgets_data", jSONObject2.toString()).apply();
                MainActivity mainActivity = MainActivity.f6823T;
                if (mainActivity != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0098Y(mainActivity, iOptInt, intExtra, 0));
                }
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context2);
                AbstractC3284h.m5895b(appWidgetManager);
                C2148g.m4342I(context2, appWidgetManager, intExtra);
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (AbstractC3284h.m5894a(intent.getAction(), "com.lightsourcelabs.droidlab.HOMESCREEN_WIDGET_ITEM_CLICK")) {
            String stringExtra2 = intent.getStringExtra("extra_item_type");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            String stringExtra3 = intent.getStringExtra("extra_item_value");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            String stringExtra4 = intent.getStringExtra("extra_item_extra");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            String stringExtra5 = intent.getStringExtra("extra_premium_layout");
            String str3 = stringExtra5 != null ? stringExtra5 : "";
            int intExtra2 = intent.getIntExtra("extra_widget_id", 0);
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("FlutterSharedPreferences", 0);
            if (sharedPreferences2.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences2.getBoolean("droidlab_is_premium", false)) {
                str = stringExtra3;
                str2 = stringExtra4;
            } else {
                SharedPreferences sharedPreferences3 = context2.getSharedPreferences("droidlab_prefs", 0);
                boolean z4 = sharedPreferences3.getBoolean("is_trial_expired", false);
                String str4 = stringExtra3;
                str2 = stringExtra4;
                long j6 = sharedPreferences3.getLong("trial_start_time", 0L);
                try {
                    j4 = 0;
                    try {
                        j5 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).firstInstallTime;
                    } catch (Exception unused) {
                        j5 = j4;
                    }
                } catch (Exception unused2) {
                    j4 = 0;
                }
                if (j6 <= j4) {
                    j6 = j5;
                }
                if (z4 || (j6 > j4 && System.currentTimeMillis() > j6 + 604800000)) {
                    if (intExtra2 != 0) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        SharedPreferences sharedPreferences4 = context2.getSharedPreferences("FlutterSharedPreferences", 0);
                        String string2 = sharedPreferences4.getString("flutter.droidlab_homescreen_widgets_data", null);
                        if (string2 == null) {
                            string2 = sharedPreferences4.getString("droidlab_homescreen_widgets_data", null);
                        }
                        if (string2 != null && string2.length() != 0) {
                            try {
                                JSONObject jSONObject3 = new JSONObject(string2);
                                Iterator<String> itKeys = jSONObject3.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject(next);
                                    if (jSONObjectOptJSONObject != null) {
                                        AbstractC3284h.m5895b(next);
                                        Integer numM1038f0 = AbstractC0444n.m1038f0(next);
                                        int iOptInt2 = jSONObjectOptJSONObject.optInt("appWidgetId", numM1038f0 != null ? numM1038f0.intValue() : 0);
                                        if (iOptInt2 != 0) {
                                            linkedHashMap.put(Integer.valueOf(iOptInt2), jSONObjectOptJSONObject);
                                        }
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                        }
                        if (linkedHashMap.isEmpty()) {
                            Map<String, ?> all = context2.getSharedPreferences("homescreen_widgets", 0).getAll();
                            AbstractC3284h.m5897d(all, "getAll(...)");
                            for (Map.Entry<String, ?> entry : all.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                AbstractC3284h.m5895b(key);
                                Integer numM1038f1 = AbstractC0444n.m1038f0(AbstractC0437g.m1021t0(key, "w"));
                                if (numM1038f1 != null && (value instanceof String)) {
                                    try {
                                        linkedHashMap.put(numM1038f1, new JSONObject((String) value));
                                    } catch (Exception unused4) {
                                    }
                                }
                            }
                        }
                        if (linkedHashMap.containsKey(Integer.valueOf(intExtra2))) {
                            long j7 = Long.MAX_VALUE;
                            int i4 = 0;
                            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                int iIntValue = ((Number) entry2.getKey()).intValue();
                                long jOptLong = ((JSONObject) entry2.getValue()).optLong("createdAt", iIntValue);
                                if (jOptLong < j7 || (jOptLong == j7 && (i4 == 0 || iIntValue < i4))) {
                                    i4 = iIntValue;
                                    j7 = jOptLong;
                                }
                            }
                            if (i4 != 0 && intExtra2 != i4) {
                                C2148g.m4347a(context2, "ADDITIONAL_WIDGET");
                                return;
                            }
                        }
                    }
                    if (str3.length() > 0) {
                        C2148g.m4347a(context2, str3);
                        return;
                    } else if (stringExtra2.equals("action")) {
                        str = str4;
                        if (f6907b.contains(str)) {
                            C2148g.m4347a(context2, str);
                            return;
                        }
                    } else {
                        str = str4;
                    }
                } else {
                    str = str4;
                }
            }
            int iHashCode = stringExtra2.hashCode();
            if (iHashCode == -1422950858) {
                if (stringExtra2.equals("action") && str.length() > 0) {
                    try {
                        Context applicationContext = context2.getApplicationContext();
                        if (applicationContext != null) {
                            context2 = applicationContext;
                        }
                        new C0112g(context2).m300j(str, str2.length() == 0 ? null : str2, false);
                        return;
                    } catch (Exception e4) {
                        Log.e("HomescreenWidgetProvider", "Failed to execute action " + str + ": " + e4.getMessage(), e4);
                        return;
                    }
                }
                return;
            }
            if (iHashCode != 96801) {
                if (iHashCode == 951526432 && stringExtra2.equals("contact") && str.length() > 0) {
                    Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:".concat(str)));
                    intent2.addFlags(268435456);
                    context2.startActivity(intent2);
                    return;
                }
                return;
            }
            if (stringExtra2.equals("app") && str.length() > 0) {
                if (AbstractC0437g.m1009h0(str, "#user_", false)) {
                    String strM1006C0 = AbstractC0437g.m1006C0(str, "#user_");
                    Long lM1039g0 = AbstractC0444n.m1039g0(AbstractC0437g.m1004A0(str, "#user_"));
                    if (lM1039g0 != null) {
                        try {
                            Object systemService = context2.getSystemService("user");
                            UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
                            UserHandle userForSerialNumber = userManager != null ? userManager.getUserForSerialNumber(lM1039g0.longValue()) : null;
                            Object systemService2 = context2.getSystemService("launcherapps");
                            LauncherApps launcherApps = systemService2 instanceof LauncherApps ? (LauncherApps) systemService2 : null;
                            if (userForSerialNumber != null && launcherApps != null && (activityList = launcherApps.getActivityList(strM1006C0, userForSerialNumber)) != null && !activityList.isEmpty()) {
                                launcherApps.startMainActivity(activityList.get(0).getComponentName(), userForSerialNumber, null, null);
                                return;
                            }
                        } catch (Exception unused5) {
                        }
                    }
                }
                String strM1006C1 = AbstractC0437g.m1006C0(str, "#user_");
                Intent launchIntentForPackage = (!AbstractC0437g.m1009h0(strM1006C1, "/", false) || (componentNameUnflattenFromString = ComponentName.unflattenFromString(strM1006C1)) == null) ? context2.getPackageManager().getLaunchIntentForPackage(strM1006C1) : new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setComponent(componentNameUnflattenFromString);
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(270532608);
                    context2.startActivity(launchIntentForPackage);
                }
            }
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(appWidgetManager, "awm");
        AbstractC3284h.m5898e(iArr, "ids");
        f6906a.execute(new RunnableC1031d(iArr, context, appWidgetManager, 0));
    }
}
