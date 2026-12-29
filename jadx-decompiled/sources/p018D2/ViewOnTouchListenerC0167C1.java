package p018D2;

import android.app.KeyguardManager;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p005B.AbstractC0025a;
import p013C2.AbstractC0100a;
import p013C2.C0112g;
import p106Y2.AbstractC1489d;
import p152i3.C2239f;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.C1 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC0167C1 implements View.OnTouchListener {

    /* JADX INFO: renamed from: i */
    public float f447i;

    /* JADX INFO: renamed from: j */
    public float f448j;

    /* JADX INFO: renamed from: k */
    public long f449k;

    /* JADX INFO: renamed from: l */
    public boolean f450l;

    /* JADX INFO: renamed from: m */
    public boolean f451m;

    /* JADX INFO: renamed from: n */
    public long f452n;

    /* JADX INFO: renamed from: o */
    public float f453o;

    /* JADX INFO: renamed from: p */
    public float f454p;

    /* JADX INFO: renamed from: q */
    public int f455q;

    /* JADX INFO: renamed from: r */
    public Runnable f456r;

    /* JADX INFO: renamed from: s */
    public final RunnableC0163B1 f457s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C0171D1 f458t;

    public ViewOnTouchListenerC0167C1(C0171D1 c0171d1) {
        this.f458t = c0171d1;
        this.f457s = new RunnableC0163B1(this, c0171d1, 0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m446a(float f, float f4, float f5, long j4) {
        C2239f c2239f;
        if (!this.f450l && !this.f451m && j4 <= 600) {
            int i4 = this.f458t.f486r;
            if (i4 == 1) {
                c2239f = new C2239f(Float.valueOf(f4), Float.valueOf(-f));
            } else if (i4 != 2) {
                c2239f = i4 != 3 ? new C2239f(Float.valueOf(f), Float.valueOf(f4)) : new C2239f(Float.valueOf(-f4), Float.valueOf(f));
            } else {
                c2239f = new C2239f(Float.valueOf(-f), Float.valueOf(-f4));
            }
            float fFloatValue = ((Number) c2239f.f7683i).floatValue();
            float fFloatValue2 = ((Number) c2239f.f7684j).floatValue();
            float fAbs = Math.abs(fFloatValue);
            float fAbs2 = Math.abs(fFloatValue2);
            if (fAbs >= f5 || fAbs2 >= f5) {
                boolean z4 = fAbs < fAbs2 ? fFloatValue2 < 0.0f : fFloatValue < 0.0f;
                this.f450l = true;
                this.f451m = true;
                this.f455q = 0;
                this.f452n = 0L;
                this.f458t.f474f.removeCallbacks(this.f457s);
                Runnable runnable = this.f456r;
                if (runnable != null) {
                    this.f458t.f474f.removeCallbacks(runnable);
                }
                this.f456r = null;
                if (z4) {
                    m447b(this.f458t.f481m, "swipe_left_action");
                    return true;
                }
                m447b(this.f458t.f482n, "swipe_right_action");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m447b(String str, String str2) {
        Vibrator defaultVibrator;
        if (AbstractC3284h.m5894a(str, "NONE")) {
            return;
        }
        C0171D1 c0171d1 = this.f458t;
        GestureDetectionService gestureDetectionService = c0171d1.f469a;
        String string = gestureDetectionService.getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter.feature_config_haptic_profile", "Default Pulse");
        if (!(string != null ? string : "Default Pulse").equals("Silent")) {
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    Object systemService = gestureDetectionService.getSystemService("vibrator_manager");
                    AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                    defaultVibrator = AbstractC0100a.m187b(systemService).getDefaultVibrator();
                } else {
                    Object systemService2 = gestureDetectionService.getSystemService("vibrator");
                    AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                    defaultVibrator = (Vibrator) systemService2;
                }
                AbstractC3284h.m5895b(defaultVibrator);
                defaultVibrator.vibrate(VibrationEffect.createOneShot(50L, -1));
            } catch (Exception unused) {
            }
        }
        String str3 = c0171d1.f471c;
        int i4 = c0171d1.f487s;
        StringBuilder sbM52n = AbstractC0025a.m52n("Notch Action Triggered: ", str, " (", str2, ", profile=");
        sbM52n.append(i4);
        sbM52n.append(")");
        Log.d(str3, sbM52n.toString());
        String strM454d = c0171d1.m454d(str2);
        GestureDetectionService gestureDetectionService2 = GestureDetectionService.f6738R0;
        if (gestureDetectionService2 != null) {
            gestureDetectionService2.m4095E("notch_touch", str, strM454d);
        } else {
            C0112g.m254k(c0171d1.f470b, str, strM454d, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022e  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        float fM452b = this.f458t.m452b(48);
        float fM452b2 = this.f458t.m452b(24);
        float fM452b3 = this.f458t.m452b(16);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            SharedPreferences sharedPreferences = this.f458t.f469a.getSharedPreferences("droidlab_prefs", 0);
            boolean z4 = sharedPreferences.getBoolean("feature_config_notch_touch_disable_in_lockscreen", false);
            boolean z5 = sharedPreferences.getBoolean("feature_config_notch_touch_visualize", false);
            if (z4 && !z5) {
                Object systemService = this.f458t.f469a.getSystemService("keyguard");
                KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                    Log.d(this.f458t.f471c, "onTouch: Suppressed notch gesture due to active lockscreen.");
                    this.f458t.m455f();
                    return false;
                }
            }
            this.f458t.m456h();
            this.f447i = motionEvent.getRawX();
            this.f448j = motionEvent.getRawY();
            this.f449k = jUptimeMillis;
            this.f450l = false;
            this.f451m = false;
            float fSqrt = (float) Math.sqrt(AbstractC1489d.m2672v(motionEvent.getRawY(), this.f454p, motionEvent.getRawY() - this.f454p, (motionEvent.getRawX() - this.f453o) * (motionEvent.getRawX() - this.f453o)));
            long j4 = this.f452n;
            if (j4 > 0) {
                long j5 = jUptimeMillis - j4;
                C0171D1 c0171d1 = this.f458t;
                if (j5 >= c0171d1.f489u || fSqrt >= fM452b || this.f455q <= 0) {
                    this.f455q = 0;
                } else {
                    Runnable runnable = this.f456r;
                    if (runnable != null) {
                        c0171d1.f474f.removeCallbacks(runnable);
                    }
                    this.f456r = null;
                }
            } else {
                this.f455q = 0;
            }
            if (!AbstractC3284h.m5894a(this.f458t.f485q, "NONE")) {
                this.f458t.f474f.removeCallbacks(this.f457s);
                C0171D1 c0171d2 = this.f458t;
                c0171d2.f474f.postDelayed(this.f457s, c0171d2.f490v);
            }
        } else if (actionMasked == 1) {
            this.f458t.f474f.removeCallbacks(this.f457s);
            float rawX = motionEvent.getRawX() - this.f447i;
            float rawY = motionEvent.getRawY() - this.f448j;
            long j6 = jUptimeMillis - this.f449k;
            if ((this.f450l || this.f451m || !m446a(rawX, rawY, fM452b3, j6)) && !this.f450l && !this.f451m) {
                if (view != null) {
                    view.performClick();
                }
                boolean z6 = (AbstractC3284h.m5894a(this.f458t.f483o, "NONE") && AbstractC3284h.m5894a(this.f458t.f484p, "NONE")) ? false : true;
                boolean zM5894a = AbstractC3284h.m5894a(this.f458t.f484p, "NONE");
                if (!z6) {
                    this.f455q = 0;
                    this.f452n = 0L;
                    Runnable runnable2 = this.f456r;
                    if (runnable2 != null) {
                        this.f458t.f474f.removeCallbacks(runnable2);
                    }
                    this.f456r = null;
                    m447b(this.f458t.f480l, "touch_action");
                    return true;
                }
                this.f455q++;
                this.f452n = jUptimeMillis;
                this.f453o = motionEvent.getRawX();
                this.f454p = motionEvent.getRawY();
                int i4 = this.f455q;
                if (i4 == 1) {
                    Runnable runnable3 = this.f456r;
                    if (runnable3 != null) {
                        this.f458t.f474f.removeCallbacks(runnable3);
                    }
                    C0171D1 c0171d3 = this.f458t;
                    RunnableC0163B1 runnableC0163B1 = new RunnableC0163B1(this, c0171d3, 1);
                    this.f456r = runnableC0163B1;
                    c0171d3.f474f.postDelayed(runnableC0163B1, c0171d3.f489u);
                    return true;
                }
                if (i4 == 2) {
                    Runnable runnable4 = this.f456r;
                    if (runnable4 != null) {
                        this.f458t.f474f.removeCallbacks(runnable4);
                    }
                    this.f456r = null;
                    if (zM5894a) {
                        this.f455q = 0;
                        this.f452n = 0L;
                        m447b(this.f458t.f483o, "double_tap_action");
                        return true;
                    }
                    C0171D1 c0171d4 = this.f458t;
                    RunnableC0163B1 runnableC0163B2 = new RunnableC0163B1(this, c0171d4, 2);
                    this.f456r = runnableC0163B2;
                    c0171d4.f474f.postDelayed(runnableC0163B2, c0171d4.f489u);
                    return true;
                }
                if (i4 >= 3) {
                    Runnable runnable5 = this.f456r;
                    if (runnable5 != null) {
                        this.f458t.f474f.removeCallbacks(runnable5);
                    }
                    this.f456r = null;
                    this.f455q = 0;
                    this.f452n = 0L;
                    m447b(this.f458t.f484p, "triple_tap_action");
                    return true;
                }
            }
        } else if (actionMasked == 2) {
            float rawX2 = motionEvent.getRawX() - this.f447i;
            float rawY2 = motionEvent.getRawY() - this.f448j;
            if (((float) Math.sqrt((rawY2 * rawY2) + (rawX2 * rawX2))) > fM452b2) {
                this.f458t.f474f.removeCallbacks(this.f457s);
                this.f455q = 0;
                this.f452n = 0L;
            }
            if (!this.f450l && !this.f451m) {
                m446a(rawX2, rawY2, fM452b3, jUptimeMillis - this.f449k);
                return true;
            }
        } else if (actionMasked == 3) {
            this.f458t.f474f.removeCallbacks(this.f457s);
            Runnable runnable6 = this.f456r;
            if (runnable6 != null) {
                this.f458t.f474f.removeCallbacks(runnable6);
            }
            this.f456r = null;
            this.f455q = 0;
            this.f452n = 0L;
            this.f451m = true;
            return true;
        }
        return true;
    }
}
