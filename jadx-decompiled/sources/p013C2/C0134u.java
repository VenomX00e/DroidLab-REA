package p013C2;

import android.appwidget.AppWidgetHost;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.WindowManager;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.ambient.StandByActivity;
import p018D2.AbstractC0225R0;
import p018D2.AbstractC0262a1;
import p018D2.C0171D1;
import p018D2.C0231S2;
import p018D2.C0337p1;
import p018D2.C0376z;
import p018D2.RunnableC0185H;
import p018D2.RunnableC0356u;
import p024E3.AbstractC0444n;
import p028F2.AbstractC0505c;
import p033G2.C0646o;
import p033G2.RunnableC0642k;
import p042I2.SharedPreferencesOnSharedPreferenceChangeListenerC0851e;
import p043I3.C0870Q;
import p146h2.C2148g;
import p159k1.C2412i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0134u extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f389a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f390b;

    public /* synthetic */ C0134u(int i4, Object obj) {
        this.f389a = i4;
        this.f390b = obj;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C0171D1 c0171d1;
        WifiInfo connectionInfo;
        String ssid;
        String name;
        int i4 = this.f389a;
        int i5 = 3;
        String action = null;
        Object obj = this.f390b;
        switch (i4) {
            case 0:
                GestureDetectionService gestureDetectionService = (GestureDetectionService) obj;
                Handler handler = gestureDetectionService.f6758J0;
                if (intent != null) {
                    try {
                        String action2 = intent.getAction();
                        if (action2 == null) {
                            return;
                        }
                        int iHashCode = action2.hashCode();
                        C2148g c2148g = C0646o.f2688m;
                        switch (iHashCode) {
                            case -2128145023:
                                if (action2.equals("android.intent.action.SCREEN_OFF")) {
                                    RunnableC0130q runnableC0130q = gestureDetectionService.f6760K0;
                                    if (runnableC0130q != null) {
                                        handler.removeCallbacks(runnableC0130q);
                                    }
                                    gestureDetectionService.f6760K0 = null;
                                    C0376z c0376zM4367v = C0376z.f1869r.m4367v(gestureDetectionService);
                                    c0376zM4367v.f1872b.post(new RunnableC0356u(c0376zM4367v, 4));
                                    C0646o c0646oM4371z = c2148g.m4371z(gestureDetectionService);
                                    RunnableC0642k runnableC0642k = new RunnableC0642k(c0646oM4371z, 3);
                                    if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
                                        runnableC0642k.run();
                                    } else {
                                        c0646oM4371z.f2691b.post(runnableC0642k);
                                    }
                                    WindowManager windowManager = AbstractC0225R0.f807a;
                                    new Handler(Looper.getMainLooper()).post(new RunnableC0185H(gestureDetectionService, 2));
                                    WindowManager windowManager2 = AbstractC0262a1.f1031a;
                                    new Handler(Looper.getMainLooper()).post(new RunnableC0185H(gestureDetectionService, 7));
                                    AppWidgetHost appWidgetHost = C0337p1.f1581a;
                                    C0337p1.f1585e.post(new RunnableC0185H(gestureDetectionService, 14));
                                    gestureDetectionService.m4104k(false, false);
                                    if (gestureDetectionService.m4107n("notch_touch_disable_in_lockscreen") && (c0171d1 = gestureDetectionService.f6817x) != null) {
                                        c0171d1.m455f();
                                    }
                                    handler.postDelayed(new RunnableC0130q(gestureDetectionService, 2), 500L);
                                    C0112g c0112g = gestureDetectionService.f6814v0;
                                    if (c0112g == null) {
                                        AbstractC3284h.m5903j("actionExecutor");
                                        throw null;
                                    }
                                    boolean z4 = C0112g.f323c;
                                    c0112g.m294f("screen_off", null);
                                    return;
                                }
                                return;
                            case -1886648615:
                                if (action2.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                    C0112g c0112g2 = gestureDetectionService.f6814v0;
                                    if (c0112g2 == null) {
                                        AbstractC3284h.m5903j("actionExecutor");
                                        throw null;
                                    }
                                    boolean z5 = C0112g.f323c;
                                    c0112g2.m294f("power_disconnected", null);
                                    return;
                                }
                                return;
                            case -1454123155:
                                if (action2.equals("android.intent.action.SCREEN_ON")) {
                                    c2148g.m4371z(gestureDetectionService).m1248e();
                                    WindowManager windowManager3 = AbstractC0225R0.f807a;
                                    new Handler(Looper.getMainLooper()).post(new RunnableC0185H(gestureDetectionService, 1));
                                    WindowManager windowManager4 = AbstractC0262a1.f1031a;
                                    new Handler(Looper.getMainLooper()).post(new RunnableC0185H(gestureDetectionService, 9));
                                    AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
                                    C0337p1.f1585e.post(new RunnableC0185H(gestureDetectionService, 13));
                                    gestureDetectionService.m4104k(true, false);
                                    gestureDetectionService.m4117x();
                                    handler.postDelayed(new RunnableC0130q(gestureDetectionService, 3), 200L);
                                    C0112g c0112g3 = gestureDetectionService.f6814v0;
                                    if (c0112g3 == null) {
                                        AbstractC3284h.m5903j("actionExecutor");
                                        throw null;
                                    }
                                    boolean z6 = C0112g.f323c;
                                    c0112g3.m294f("screen_on", null);
                                    return;
                                }
                                return;
                            case -1326089125:
                                if (action2.equals("android.intent.action.PHONE_STATE")) {
                                    Log.d("GestureDetection", "Phone state changed broadcast received - refreshing notch touch overlay and re-evaluating sensors.");
                                    gestureDetectionService.m4117x();
                                    gestureDetectionService.m4104k(gestureDetectionService.f6820y0, true);
                                    return;
                                }
                                return;
                            case -343630553:
                                if (action2.equals("android.net.wifi.STATE_CHANGE")) {
                                    NetworkInfo networkInfo = Build.VERSION.SDK_INT >= 33 ? (NetworkInfo) intent.getParcelableExtra("networkInfo", NetworkInfo.class) : (NetworkInfo) intent.getParcelableExtra("networkInfo");
                                    if (networkInfo != null && networkInfo.isConnected()) {
                                        Object systemService = gestureDetectionService.getApplicationContext().getSystemService("wifi");
                                        WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
                                        String strM1035c0 = (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null || (ssid = connectionInfo.getSSID()) == null) ? null : AbstractC0444n.m1035c0(ssid, "\"", "");
                                        C0112g c0112g4 = gestureDetectionService.f6814v0;
                                        if (c0112g4 != null) {
                                            c0112g4.m294f("wifi_connected", strM1035c0);
                                            return;
                                        } else {
                                            AbstractC3284h.m5903j("actionExecutor");
                                            throw null;
                                        }
                                    }
                                    if (networkInfo == null || networkInfo.isConnected()) {
                                        return;
                                    }
                                    C0112g c0112g5 = gestureDetectionService.f6814v0;
                                    if (c0112g5 == null) {
                                        AbstractC3284h.m5903j("actionExecutor");
                                        throw null;
                                    }
                                    boolean z7 = C0112g.f323c;
                                    c0112g5.m294f("wifi_disconnected", null);
                                    return;
                                }
                                return;
                            case -301431627:
                                if (action2.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                                    BluetoothDevice bluetoothDevice = Build.VERSION.SDK_INT >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                                    if (bluetoothDevice != null) {
                                        try {
                                            name = bluetoothDevice.getName();
                                        } catch (SecurityException unused) {
                                            name = null;
                                        }
                                    } else {
                                        name = null;
                                    }
                                    C0112g c0112g6 = gestureDetectionService.f6814v0;
                                    if (c0112g6 != null) {
                                        c0112g6.m294f("bluetooth_connected", name);
                                        return;
                                    } else {
                                        AbstractC3284h.m5903j("actionExecutor");
                                        throw null;
                                    }
                                }
                                return;
                            case 490310653:
                                if (action2.equals("android.intent.action.BATTERY_LOW")) {
                                    C0112g c0112g7 = gestureDetectionService.f6814v0;
                                    if (c0112g7 == null) {
                                        AbstractC3284h.m5903j("actionExecutor");
                                        throw null;
                                    }
                                    boolean z8 = C0112g.f323c;
                                    c0112g7.m294f("battery_low", null);
                                    return;
                                }
                                return;
                            case 823795052:
                                if (action2.equals("android.intent.action.USER_PRESENT")) {
                                    Log.d("GestureDetection", "User present (device unlocked) - resetting DSP filters immediately.");
                                    AppWidgetHost appWidgetHost3 = C0337p1.f1581a;
                                    C0337p1.m736C(gestureDetectionService);
                                    c2148g.m4371z(gestureDetectionService).m1248e();
                                    boolean z9 = GestureDetectionService.f6735O0;
                                    gestureDetectionService.m4119z();
                                    gestureDetectionService.m4117x();
                                    RunnableC0130q runnableC0130q2 = gestureDetectionService.f6760K0;
                                    if (runnableC0130q2 != null) {
                                        handler.removeCallbacks(runnableC0130q2);
                                    }
                                    RunnableC0130q runnableC0130q3 = new RunnableC0130q(gestureDetectionService, 4);
                                    gestureDetectionService.f6760K0 = runnableC0130q3;
                                    handler.postDelayed(runnableC0130q3, 250L);
                                    C0112g c0112g8 = gestureDetectionService.f6814v0;
                                    if (c0112g8 == null) {
                                        AbstractC3284h.m5903j("actionExecutor");
                                        throw null;
                                    }
                                    boolean z10 = C0112g.f323c;
                                    c0112g8.m294f("device_unlocked", null);
                                    return;
                                }
                                return;
                            case 1019184907:
                                if (action2.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                    handler.postDelayed(new RunnableC0130q(gestureDetectionService, 5), 200L);
                                    C0112g c0112g9 = gestureDetectionService.f6814v0;
                                    if (c0112g9 == null) {
                                        AbstractC3284h.m5903j("actionExecutor");
                                        throw null;
                                    }
                                    boolean z11 = C0112g.f323c;
                                    c0112g9.m294f("power_connected", null);
                                    return;
                                }
                                return;
                            case 1821585647:
                                if (action2.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                                    C0112g c0112g10 = gestureDetectionService.f6814v0;
                                    if (c0112g10 == null) {
                                        AbstractC3284h.m5903j("actionExecutor");
                                        throw null;
                                    }
                                    boolean z12 = C0112g.f323c;
                                    c0112g10.m294f("bluetooth_disconnected", null);
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                    } catch (Throwable th) {
                        Log.e("GestureDetection", "Error processing broadcast in screenReceiver: " + th.getMessage(), th);
                        return;
                    }
                }
                return;
            case 1:
                StandByActivity standByActivity = (StandByActivity) obj;
                if (intent != null) {
                    try {
                        action = intent.getAction();
                    } catch (Throwable th2) {
                        Log.e("StandByActivity", "Error handling exit broadcast: " + th2.getMessage(), th2);
                        return;
                    }
                }
                if (action != null) {
                    switch (action.hashCode()) {
                        case -2128145023:
                            if (action.equals("android.intent.action.SCREEN_OFF")) {
                                standByActivity.finish();
                                return;
                            }
                            return;
                        case -1886648615:
                            if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED") && !standByActivity.f6903D) {
                                standByActivity.finish();
                                return;
                            }
                            return;
                        case -667326010:
                            if (action.equals("com.lightsourcelabs.droidlab.ambient.ACTION_EXIT_STANDBY")) {
                                standByActivity.finish();
                                return;
                            }
                            return;
                        case 823795052:
                            if (action.equals("android.intent.action.USER_PRESENT")) {
                                standByActivity.finish();
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (intent == null) {
                    return;
                }
                ((C0231S2) obj).m578t(intent);
                return;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                if (intent == null) {
                    return;
                }
                C0870Q c0870q = AbstractC0505c.f2349a;
                AbstractC0505c.m1079a((BatteryManager) obj, intent);
                return;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C0646o c0646o = (C0646o) obj;
                action = intent != null ? intent.getAction() : null;
                if (action != null) {
                    int iHashCode2 = action.hashCode();
                    if (iHashCode2 != -2128145023) {
                        if (iHashCode2 != -1454123155) {
                            if (iHashCode2 != 823795052 || !action.equals("android.intent.action.USER_PRESENT")) {
                                return;
                            }
                        } else if (!action.equals("android.intent.action.SCREEN_ON")) {
                            return;
                        }
                        c0646o.m1248e();
                        return;
                    }
                    if (action.equals("android.intent.action.SCREEN_OFF")) {
                        RunnableC0642k runnableC0642k2 = new RunnableC0642k(c0646o, i5);
                        if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
                            runnableC0642k2.run();
                            return;
                        } else {
                            c0646o.f2691b.post(runnableC0642k2);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                SharedPreferencesOnSharedPreferenceChangeListenerC0851e sharedPreferencesOnSharedPreferenceChangeListenerC0851e = (SharedPreferencesOnSharedPreferenceChangeListenerC0851e) obj;
                try {
                    if (sharedPreferencesOnSharedPreferenceChangeListenerC0851e.m1631d("kinetic_glass_gesture_reactions")) {
                        sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3303G = SystemClock.uptimeMillis();
                        sharedPreferencesOnSharedPreferenceChangeListenerC0851e.m1636i(true);
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    Log.e("KineticGlass", "Error in reactionReceiver: " + th3.getMessage(), th3);
                    return;
                }
        }
    }
}
