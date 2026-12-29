package p018D2;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.util.Log;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import p013C2.RunnableC0095V;
import p024E3.AbstractC0437g;
import p033G2.AbstractC0640i;
import p033G2.C0635d;
import p033G2.C0637f;
import p033G2.C0646o;
import p156j3.C2357t;
import p159k1.C2412i;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;
import p231z3.AbstractC3497a;
import p231z3.AbstractC3500d;

/* JADX INFO: renamed from: D2.O1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0215O1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f754i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f755j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f756k;

    public /* synthetic */ RunnableC0215O1(Object obj, boolean z4, int i4) {
        this.f754i = i4;
        this.f756k = obj;
        this.f755j = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        long j4;
        long j5;
        Intent intent;
        switch (this.f754i) {
            case 0:
                ((C0230S1) this.f756k).m552e(this.f755j);
                return;
            case 1:
                C0231S2 c0231s2 = (C0231S2) this.f756k;
                boolean z4 = this.f755j;
                RunnableC0095V runnableC0095V = c0231s2.f860f;
                if (runnableC0095V != null) {
                    c0231s2.f856b.removeCallbacks(runnableC0095V);
                }
                c0231s2.f860f = null;
                if (!z4) {
                    synchronized (c0231s2.f857c) {
                    }
                    c0231s2.m575q();
                    return;
                }
                String packageName = c0231s2.f855a.getPackageName();
                AbstractC3284h.m5897d(packageName, "getPackageName(...)");
                String packageName2 = c0231s2.f855a.getPackageName();
                AbstractC3284h.m5897d(packageName2, "getPackageName(...)");
                C0224Q2 c0224q2 = new C0224Q2(68, 100, c0231s2.m576r(packageName2), "__droidlab_preview__", packageName, false);
                synchronized (c0231s2.f857c) {
                    c0231s2.f857c.put(c0224q2.f800a, c0224q2);
                }
                c0231s2.m575q();
                return;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C0279d3 c0279d3 = (C0279d3) this.f756k;
                boolean z5 = this.f755j;
                FrameLayout frameLayout = c0279d3.f1102f;
                FrameLayout frameLayout2 = c0279d3.f1110n;
                if (z5 && !c0279d3.f1117u) {
                    c0279d3.f1117u = true;
                    if (frameLayout != null && c0279d3.f1114r) {
                        frameLayout.animate().cancel();
                        frameLayout.animate().alpha(0.0f).translationY(c0279d3.m645c(40.0f)).setDuration(180L).setInterpolator(new AccelerateInterpolator(1.4f)).withEndAction(new RunnableC0095V(c0279d3, 17, frameLayout)).start();
                    }
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (z5 || !c0279d3.f1117u) {
                    return;
                }
                c0279d3.f1117u = false;
                if (frameLayout != null && c0279d3.f1114r) {
                    frameLayout.animate().cancel();
                    frameLayout.setVisibility(0);
                    frameLayout.animate().alpha(1.0f).translationY(0.0f).setDuration(220L).setInterpolator(new DecelerateInterpolator(1.4f)).start();
                }
                if (c0279d3.f1116t && !c0279d3.f1115s) {
                    if (frameLayout == null || !c0279d3.f1114r) {
                        return;
                    }
                    frameLayout.animate().cancel();
                    frameLayout.setVisibility(0);
                    frameLayout.animate().alpha(1.0f).translationY(0.0f).setDuration(220L).setInterpolator(new DecelerateInterpolator(1.4f)).start();
                    return;
                }
                if (!c0279d3.m661x()) {
                    c0279d3.m656s();
                    return;
                } else if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                    return;
                } else {
                    c0279d3.m638I();
                    return;
                }
            default:
                C0646o c0646o = (C0646o) this.f756k;
                boolean z6 = this.f755j;
                Context context = c0646o.f2690a;
                SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
                boolean z7 = sharedPreferences.getBoolean("service_active", false);
                boolean z8 = sharedPreferences.getBoolean("feature_screen_off_fx", true) || sharedPreferences.getBoolean("feature_config_screen_off_fx_floating_button", false);
                boolean zCanDrawOverlays = Settings.canDrawOverlays(context);
                if ((!z6 && (!z7 || !z8)) || !zCanDrawOverlays) {
                    Log.d("ScreenOffFxManager", "Screen Off FX disabled or service inactive or missing overlay perm, falling back to direct lock");
                    C0646o.m1243c();
                    return;
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("FlutterSharedPreferences", 0);
                if (!sharedPreferences2.getBoolean("flutter.droidlab_is_premium", false) && !sharedPreferences2.getBoolean("droidlab_is_premium", false)) {
                    SharedPreferences sharedPreferences3 = context.getSharedPreferences("droidlab_prefs", 0);
                    boolean z9 = sharedPreferences3.getBoolean("is_trial_expired", false);
                    long j6 = sharedPreferences3.getLong("trial_start_time", 0L);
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
                    if (z9 || (j6 > j4 && jCurrentTimeMillis > j6 + 604800000)) {
                        Log.d("ScreenOffFxManager", "Screen Off FX trial expired, blocking trigger");
                        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                        if (launchIntentForPackage != null) {
                            launchIntentForPackage.addFlags(872415232);
                            launchIntentForPackage.putExtra("open_billing", true);
                            intent = launchIntentForPackage;
                        } else {
                            intent = null;
                        }
                        if (intent != null) {
                            context.startActivity(intent);
                            return;
                        }
                        return;
                    }
                    break;
                }
                if (c0646o.f2695f) {
                    Log.w("ScreenOffFxManager", "Screen Off FX animation already running, ignoring trigger");
                    return;
                }
                String string = sharedPreferences.getString("feature_config_screen_off_fx_effect", "classic_crt");
                String str = string != null ? string : "classic_crt";
                long j7 = (long) sharedPreferences.getFloat("feature_config_screen_off_fx_duration_ms", 350.0f);
                String string2 = sharedPreferences.getString("feature_config_screen_off_fx_focus_point", "center");
                String str2 = string2 == null ? "center" : string2;
                String string3 = sharedPreferences.getString("feature_config_screen_off_fx_sound", "crt_power_down");
                String str3 = string3 == null ? "crt_power_down" : string3;
                float fM6058o = AbstractC3457a.m6058o(sharedPreferences.getFloat("feature_config_screen_off_fx_sound_volume", 60.0f) / 100.0f, 0.0f, 1.0f);
                String string4 = sharedPreferences.getString("feature_config_screen_off_fx_haptic", "subtle");
                String str4 = string4 == null ? "subtle" : string4;
                float f = sharedPreferences.getFloat("feature_config_screen_off_fx_glow_intensity", 1.0f);
                float f4 = sharedPreferences.getFloat("feature_config_screen_off_fx_beam_thickness", 1.0f);
                float f5 = sharedPreferences.getFloat("feature_config_screen_off_fx_pixel_size", 16.0f);
                float f6 = sharedPreferences.getFloat("feature_config_screen_off_fx_gravity_strength", 1.0f);
                float f7 = sharedPreferences.getFloat("feature_config_screen_off_fx_density", 1.0f);
                boolean z10 = sharedPreferences.getBoolean("feature_config_screen_off_fx_random_active", false);
                String string5 = sharedPreferences.getString("feature_config_screen_off_fx_random_category", "All");
                if (string5 == null) {
                    string5 = "All";
                }
                boolean z11 = sharedPreferences.getBoolean("feature_config_screen_off_fx_random_avoid_repeat", true);
                String string6 = sharedPreferences.getString("feature_config_screen_off_fx_favorites", "");
                String str5 = string6 != null ? string6 : "";
                List listM1026y0 = str5.length() > 0 ? AbstractC0437g.m1026y0(str5, new String[]{","}, 6) : C2357t.f8136i;
                if (z10) {
                    String str6 = z11 ? c0646o.f2696g : null;
                    ArrayList arrayList2 = AbstractC0640i.f2670b;
                    if (string5.equalsIgnoreCase("Favorites") && !listM1026y0.isEmpty()) {
                        arrayList = new ArrayList();
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (listM1026y0.contains(((C0635d) obj).f2641a)) {
                                arrayList.add(obj);
                            }
                        }
                    } else if (string5.equalsIgnoreCase("All")) {
                        arrayList = arrayList2;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList2.get(i5);
                            i5++;
                            if (((C0635d) obj2).f2643c.equalsIgnoreCase(string5)) {
                                arrayList3.add(obj2);
                            }
                        }
                        arrayList = arrayList3;
                    }
                    if (!arrayList.isEmpty()) {
                        arrayList2 = arrayList;
                    }
                    if (arrayList2.size() > 1 && str6 != null) {
                        ArrayList arrayList4 = new ArrayList();
                        int size3 = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj3 = arrayList2.get(i6);
                            i6++;
                            if (!((C0635d) obj3).f2641a.equals(str6)) {
                                arrayList4.add(obj3);
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            arrayList2 = arrayList4;
                        }
                    }
                    AbstractC3497a abstractC3497a = AbstractC3500d.f11821i;
                    str = AbstractC0640i.m1237a(((C0635d) arrayList2.get(AbstractC3500d.f11821i.mo6125e(arrayList2.size()))).f2641a).f2625a;
                    c0646o.f2696g = str;
                }
                c0646o.m1246b(str, new C0637f(j7, str2, str3, fM6058o, str4, f, f4, f5, f6, f7, 1024), true);
                return;
        }
    }
}
