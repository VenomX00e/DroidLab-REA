package p028F2;

import android.content.Intent;
import android.os.BatteryManager;
import p043I3.AbstractC0860G;
import p043I3.C0870Q;

/* JADX INFO: renamed from: F2.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0505c {

    /* JADX INFO: renamed from: a */
    public static final C0870Q f2349a;

    /* JADX INFO: renamed from: b */
    public static final C0870Q f2350b;

    /* JADX INFO: renamed from: c */
    public static boolean f2351c;

    static {
        C0870Q c0870qM1659a = AbstractC0860G.m1659a(new C0507d(0, false, 0.0f, 0.0f, 0, "Good"));
        f2349a = c0870qM1659a;
        f2350b = c0870qM1659a;
    }

    /* JADX INFO: renamed from: a */
    public static void m1079a(BatteryManager batteryManager, Intent intent) {
        String str;
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", 100);
        if (intExtra2 < 1) {
            intExtra2 = 1;
        }
        int i4 = intExtra >= 0 ? (intExtra * 100) / intExtra2 : 0;
        boolean z4 = intent.getIntExtra("plugged", 0) != 0;
        int intExtra3 = intent.getIntExtra("voltage", 0);
        int intProperty = batteryManager.getIntProperty(2);
        float fAbs = (!z4 || intProperty == Integer.MIN_VALUE || intExtra3 <= 0) ? 0.0f : ((Math.abs(intProperty) / 1000000.0f) * intExtra3) / 1000.0f;
        float intExtra4 = intent.getIntExtra("temperature", 0) / 10.0f;
        int intExtra5 = intent.getIntExtra("health", 1);
        if (intExtra5 == 3) {
            str = "Overheat";
        } else if (intExtra5 == 4) {
            str = "Dead";
        } else if (intExtra5 == 5) {
            str = "Over Voltage";
        } else if (intExtra5 != 6) {
            str = intExtra5 != 7 ? "Good" : "Cold";
        } else {
            str = "Failure";
        }
        C0507d c0507d = new C0507d(i4, z4, fAbs, intExtra4, intExtra3, str);
        C0870Q c0870q = f2349a;
        c0870q.getClass();
        c0870q.m1671g(null, c0507d);
    }
}
