package p013C2;

import android.graphics.Typeface;
import android.media.AudioManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.gms.internal.play_billing.AbstractC1978t;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1972r;
import com.google.android.gms.internal.play_billing.C1990x;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.kineticglass.KineticGlassWallpaperService;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.concurrent.Future;
import p003A2.C0020c;
import p005B.AbstractC0025a;
import p011C0.C0072s;
import p018D2.C0210N0;
import p018D2.C0214O0;
import p018D2.C0249X0;
import p029F3.AbstractC0612r;
import p029F3.AbstractC0624y;
import p029F3.C0569Q;
import p029F3.C0590g;
import p034G3.C0651d;
import p042I2.C0847a;
import p042I2.SharedPreferencesOnSharedPreferenceChangeListenerC0851e;
import p053K3.C0987g;
import p053K3.C1000t;
import p068O1.AbstractC1131J;
import p068O1.C1123B;
import p068O1.C1139c;
import p068O1.C1142f;
import p068O1.C1144h;
import p090T2.C1395b;
import p106Y2.C1496k;
import p109Z1.C1518h;
import p133e3.C2054N;
import p133e3.C2057c;
import p146h2.C2142a;
import p151i2.InterfaceC2225c;
import p155j2.BinderC2334s;
import p155j2.C2317b;
import p155j2.C2319d;
import p155j2.C2326k;
import p159k1.C2412i;
import p160k2.AbstractBinderC2416a;
import p160k2.AbstractC2433r;
import p160k2.C2415C;
import p160k2.C2429n;
import p160k2.InterfaceC2420e;
import p162l.C2475d;
import p162l.C2481g;
import p162l.C2501q;
import p162l.C2503r;
import p171m3.C2548i;
import p183p2.AbstractC2686a;
import p215w2.C3276e;
import p220x2.C3339d;
import p220x2.InterfaceC3336a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C2.r */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0131r implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f386i;

    /* JADX INFO: renamed from: j */
    public Object f387j;

    /* JADX INFO: renamed from: k */
    public final Object f388k;

    public /* synthetic */ RunnableC0131r(int i4, Object obj, Object obj2, boolean z4) {
        this.f386i = i4;
        this.f388k = obj;
        this.f387j = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2420e interfaceC2420e;
        Exception exc;
        int i4 = 0;
        InterfaceC2420e c2415c = null;
        switch (this.f386i) {
            case 0:
                GestureDetectionService gestureDetectionService = (GestureDetectionService) this.f388k;
                AudioManager audioManager = (AudioManager) this.f387j;
                int mode = audioManager.getMode();
                Log.d("GestureDetection", "Polling ringer mute state: audioManager.mode = " + mode);
                if (mode == 1) {
                    gestureDetectionService.f6758J0.postDelayed(this, 500L);
                    return;
                }
                Log.d("GestureDetection", "Call ringing ended (mode transitioned to " + mode + "). Restoring stream volume.");
                try {
                    audioManager.adjustStreamVolume(2, 100, 0);
                    break;
                } catch (Exception e2) {
                    AbstractC0025a.m60v("Failed to restore stream volume: ", e2.getMessage(), "GestureDetection");
                }
                gestureDetectionService.f6762L0 = null;
                return;
            case 1:
                WindowManager windowManager = (WindowManager) this.f388k;
                C0214O0 c0214o0 = (C0214O0) this.f387j;
                C0210N0 c0210n0 = c0214o0.f745l;
                if (c0210n0 == null) {
                    return;
                }
                if (!c0214o0.f747n) {
                    c0214o0.f748o = false;
                    return;
                }
                ViewGroup.LayoutParams layoutParams = c0210n0.getLayoutParams();
                WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    return;
                }
                int i5 = c0214o0.f749p - layoutParams2.x;
                int i6 = c0214o0.f750q - layoutParams2.y;
                if (Math.abs(i5) > 1 || Math.abs(i6) > 1) {
                    layoutParams2.x = Math.round(i5 * 0.38f) + layoutParams2.x;
                    int iRound = Math.round(i6 * 0.38f) + layoutParams2.y;
                    layoutParams2.y = iRound;
                    c0214o0.f738e = layoutParams2.x;
                    c0214o0.f739f = iRound;
                    try {
                        windowManager.updateViewLayout(c0210n0, layoutParams2);
                        break;
                    } catch (Exception unused) {
                    }
                    c0210n0.postOnAnimation(this);
                    return;
                }
                int i7 = c0214o0.f749p;
                layoutParams2.x = i7;
                int i8 = c0214o0.f750q;
                layoutParams2.y = i8;
                c0214o0.f738e = i7;
                c0214o0.f739f = i8;
                try {
                    windowManager.updateViewLayout(c0210n0, layoutParams2);
                    break;
                } catch (Exception unused2) {
                }
                c0214o0.f748o = false;
                return;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                WindowManager windowManager2 = (WindowManager) this.f388k;
                C0249X0 c0249x0 = (C0249X0) this.f387j;
                View view = c0249x0.f978l;
                if (view == null) {
                    return;
                }
                if (!c0249x0.f985s) {
                    c0249x0.f986t = false;
                    return;
                }
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
                if (layoutParams4 == null) {
                    return;
                }
                int i9 = c0249x0.f987u - layoutParams4.x;
                int i10 = c0249x0.f988v - layoutParams4.y;
                if (Math.abs(i9) > 1 || Math.abs(i10) > 1) {
                    layoutParams4.x = Math.round(i9 * 0.38f) + layoutParams4.x;
                    int iRound2 = Math.round(i10 * 0.38f) + layoutParams4.y;
                    layoutParams4.y = iRound2;
                    c0249x0.f971e = layoutParams4.x;
                    c0249x0.f972f = iRound2;
                    try {
                        windowManager2.updateViewLayout(view, layoutParams4);
                        break;
                    } catch (Exception unused3) {
                    }
                    view.postOnAnimation(this);
                    return;
                }
                int i11 = c0249x0.f987u;
                layoutParams4.x = i11;
                int i12 = c0249x0.f988v;
                layoutParams4.y = i12;
                c0249x0.f971e = i11;
                c0249x0.f972f = i12;
                try {
                    windowManager2.updateViewLayout(view, layoutParams4);
                    break;
                } catch (Exception unused4) {
                }
                c0249x0.f986t = false;
                return;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ((C0590g) this.f388k).m1172C((C0569Q) this.f387j);
                return;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                ((C0590g) this.f387j).m1172C((C0651d) this.f388k);
                return;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                SharedPreferencesOnSharedPreferenceChangeListenerC0851e sharedPreferencesOnSharedPreferenceChangeListenerC0851e = (SharedPreferencesOnSharedPreferenceChangeListenerC0851e) this.f388k;
                KineticGlassWallpaperService kineticGlassWallpaperService = (KineticGlassWallpaperService) this.f387j;
                if (!C0847a.m1625a(kineticGlassWallpaperService) && sharedPreferencesOnSharedPreferenceChangeListenerC0851e.m1629b()) {
                    Handler handler = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3314j;
                    long jM1627c = C0847a.m1627c(kineticGlassWallpaperService) - System.currentTimeMillis();
                    handler.postDelayed(this, AbstractC3457a.m6060q(jM1627c < 0 ? 0L : jM1627c, 1000L, 21600000L));
                    return;
                }
                return;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                C0987g c0987g = (C0987g) this.f388k;
                AbstractC0612r abstractC0612r = c0987g.f3781l;
                while (true) {
                    try {
                        ((Runnable) this.f387j).run();
                    } catch (Throwable th) {
                        AbstractC0624y.m1211n(th, C2548i.f8781i);
                    }
                    Runnable runnableM1796p = c0987g.m1796p();
                    if (runnableM1796p == null) {
                        return;
                    }
                    this.f387j = runnableM1796p;
                    i4++;
                    if (i4 >= 16 && abstractC0612r.mo1192k(c0987g)) {
                        abstractC0612r.mo1104h(c0987g, this);
                        return;
                    }
                    break;
                }
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                C1139c c1139c = (C1139c) this.f387j;
                C0090P c0090p = (C0090P) this.f388k;
                C1144h c1144h = AbstractC1131J.f4174k;
                c1139c.m2060I(24, 3, c1144h);
                c0090p.m175e(c1144h);
                return;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C1139c c1139c2 = (C1139c) this.f387j;
                C1144h c1144h2 = (C1144h) this.f388k;
                if (((C1496k) c1139c2.f4230f.f4197c) != null) {
                    ((C1496k) c1139c2.f4230f.f4197c).m2704y(c1144h2, null);
                    return;
                } else {
                    AbstractC1987w.m4069h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 9:
                C1139c c1139c3 = (C1139c) this.f387j;
                C0090P c0090p2 = (C0090P) this.f388k;
                C1144h c1144h3 = AbstractC1131J.f4174k;
                c1139c3.m2060I(24, 13, c1144h3);
                c0090p2.m177g(c1144h3);
                return;
            case 10:
                ((C1139c) this.f387j).m2071m((C0090P) this.f388k, AbstractC1131J.f4174k, 24, null);
                return;
            case 11:
                ((C1139c) this.f387j).m2069k((C0090P) this.f388k, AbstractC1131J.f4174k, 24, null);
                return;
            case 12:
                Future future = (Future) this.f387j;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                Runnable runnable = (Runnable) this.f388k;
                future.cancel(true);
                AbstractC1987w.m4069h("BillingClient", "Async task is taking too long, cancel it!");
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 13:
                C1139c c1139c4 = (C1139c) this.f387j;
                C0090P c0090p3 = (C0090P) this.f388k;
                C1144h c1144h4 = AbstractC1131J.f4174k;
                c1139c4.m2060I(24, 4, c1144h4);
                C2054N.m4296a(AbstractC2686a.m5202q(c1144h4), (C2057c) c0090p3.f262j);
                return;
            case 14:
                C1139c c1139c5 = (C1139c) this.f387j;
                C1518h c1518h = (C1518h) this.f388k;
                C1144h c1144h5 = AbstractC1131J.f4174k;
                c1139c5.m2060I(24, 7, c1144h5);
                C1972r c1972r = AbstractC1978t.f6712j;
                C1990x c1990x = C1990x.f6726m;
                c1518h.m2744b(c1144h5, new C0072s(c1990x, 12, c1990x));
                return;
            case 15:
                C1139c c1139c6 = (C1139c) this.f387j;
                C0090P c0090p4 = (C0090P) this.f388k;
                C1144h c1144h6 = AbstractC1131J.f4174k;
                c1139c6.m2060I(24, 9, c1144h6);
                C1972r c1972r2 = AbstractC1978t.f6712j;
                c0090p4.m178h(c1144h6, C1990x.f6726m);
                return;
            case 16:
                ((C1139c) this.f387j).m2073o((C0090P) this.f388k, AbstractC1131J.f4174k, 24, null);
                return;
            case 17:
                C0020c c0020c = (C0020c) this.f387j;
                Typeface typeface = (Typeface) this.f388k;
                C2501q c2501q = (C2501q) c0020c.f43j;
                if (c2501q != null) {
                    c2501q.m4848d(typeface);
                    return;
                }
                return;
            case 18:
                ((C1123B) this.f387j).accept(this.f388k);
                return;
            case 19:
                C2142a c2142a = (C2142a) this.f387j;
                C1142f c1142f = (C1142f) this.f388k;
                InterfaceC2225c interfaceC2225c = (InterfaceC2225c) c1142f.f4257b;
                C2326k c2326k = (C2326k) ((C2319d) c1142f.f4261f).f8073j.get((C2317b) c1142f.f4258c);
                if (c2326k == null) {
                    return;
                }
                if (c2142a.f7402j != 0) {
                    c2326k.m4512o(c2142a, null);
                    return;
                }
                c1142f.f4256a = true;
                if (interfaceC2225c.mo3792i()) {
                    if (!c1142f.f4256a || (interfaceC2420e = (InterfaceC2420e) c1142f.f4259d) == null) {
                        return;
                    }
                    interfaceC2225c.mo3794k(interfaceC2420e, (Set) c1142f.f4260e);
                    return;
                }
                try {
                    interfaceC2225c.mo3794k(null, interfaceC2225c.mo3785a());
                    return;
                } catch (SecurityException e4) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e4);
                    interfaceC2225c.mo3786b("Failed to get service from broker.");
                    c2326k.m4512o(new C2142a(10), null);
                    return;
                }
            case 20:
                BinderC2334s binderC2334s = (BinderC2334s) this.f388k;
                C3276e c3276e = (C3276e) this.f387j;
                C2142a c2142a2 = c3276e.f11143j;
                if (c2142a2.f7402j == 0) {
                    C2429n c2429n = c3276e.f11144k;
                    AbstractC2433r.m4773b(c2429n);
                    C2142a c2142a3 = c2429n.f8426k;
                    if (c2142a3.f7402j != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(c2142a3)), new Exception());
                        binderC2334s.f8116h.m2084b(c2142a3);
                        binderC2334s.f8115g.disconnect();
                        return;
                    }
                    C1142f c1142f2 = binderC2334s.f8116h;
                    IBinder iBinder = c2429n.f8425j;
                    if (iBinder != null) {
                        int i13 = AbstractBinderC2416a.f8372b;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        c2415c = iInterfaceQueryLocalInterface instanceof InterfaceC2420e ? (InterfaceC2420e) iInterfaceQueryLocalInterface : new C2415C(iBinder);
                    }
                    Set set = binderC2334s.f8113e;
                    c1142f2.getClass();
                    if (c2415c == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        c1142f2.m2084b(new C2142a(4));
                    } else {
                        c1142f2.f4259d = c2415c;
                        c1142f2.f4260e = set;
                        if (c1142f2.f4256a) {
                            ((InterfaceC2225c) c1142f2.f4257b).mo3794k(c2415c, set);
                        }
                    }
                } else {
                    binderC2334s.f8116h.m2084b(c2142a2);
                }
                binderC2334s.f8115g.disconnect();
                return;
            case 21:
                C2475d c2475d = (C2475d) this.f387j;
                C2481g c2481g = (C2481g) this.f388k;
                ActionMenuView actionMenuView = c2481g.f8603o;
                if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
                    if (c2475d.m4695b()) {
                        c2481g.f8614z = c2475d;
                    } else if (c2475d.f8249e != null) {
                        c2475d.m4697d(0, 0, false, false);
                        c2481g.f8614z = c2475d;
                    }
                }
                c2481g.f8594B = null;
                return;
            case 22:
                C2503r c2503r = (C2503r) ((WeakReference) this.f387j).get();
                if (c2503r == null) {
                    return;
                }
                Typeface typeface2 = (Typeface) this.f388k;
                if (c2503r.f8684m) {
                    c2503r.f8672a.setTypeface(typeface2);
                    c2503r.f8683l = typeface2;
                    return;
                }
                return;
            case 23:
                synchronized (((C3339d) this.f388k).f11270c) {
                    ((InterfaceC3336a) ((C3339d) this.f388k).f11271d).mo2758j((C1395b) this.f387j);
                    break;
                }
                return;
            case 24:
                synchronized (((C3339d) this.f388k).f11270c) {
                    C0091Q c0091q = (C0091Q) ((C3339d) this.f388k).f11271d;
                    C1395b c1395b = (C1395b) this.f387j;
                    synchronized (c1395b.f4991b) {
                        exc = (Exception) c1395b.f4994e;
                        break;
                    }
                    AbstractC2433r.m4773b(exc);
                    c0091q.m180a(exc);
                }
                return;
            default:
                synchronized (((C3339d) this.f388k).f11270c) {
                    C0090P c0090p5 = (C0090P) ((C3339d) this.f388k).f11271d;
                    Object objM2462a = ((C1395b) this.f387j).m2462a();
                    switch (c0090p5.f261i) {
                        case 0:
                            C0089O c0089o = (C0089O) c0090p5.f262j;
                            MainActivity mainActivity = MainActivity.f6823T;
                            c0089o.mo64h(objM2462a);
                            break;
                        default:
                            C0089O c0089o2 = (C0089O) c0090p5.f262j;
                            MainActivity mainActivity2 = MainActivity.f6823T;
                            c0089o2.mo64h(objM2462a);
                            break;
                    }
                    break;
                }
                return;
        }
    }

    public /* synthetic */ RunnableC0131r(C1139c c1139c, C0090P c0090p, C1000t c1000t) {
        this.f386i = 13;
        this.f387j = c1139c;
        this.f388k = c0090p;
    }

    public /* synthetic */ RunnableC0131r(Object obj, int i4, Object obj2) {
        this.f386i = i4;
        this.f387j = obj;
        this.f388k = obj2;
    }
}
