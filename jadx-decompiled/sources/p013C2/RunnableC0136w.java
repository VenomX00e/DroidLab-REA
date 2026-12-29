package p013C2;

import android.animation.ValueAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.SidetapNotificationListener;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p003A2.C0020c;
import p005B.AbstractC0025a;
import p018D2.C0231S2;
import p018D2.C0286f0;
import p018D2.C0291g0;
import p024E3.AbstractC0437g;
import p047J2.C0921b;
import p047J2.C0926g;
import p047J2.C0932m;
import p068O1.AbstractC1131J;
import p068O1.C1125D;
import p068O1.C1139c;
import p068O1.C1144h;
import p068O1.ServiceConnectionC1160x;
import p080R0.AbstractC1312d;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;
import p113a1.AbstractC1583A;
import p132e1.C2026a;
import p132e1.ViewOnTouchListenerC2031f;
import p146h2.C2142a;
import p146h2.C2148g;
import p151i2.InterfaceC2225c;
import p155j2.AbstractDialogInterfaceOnCancelListenerC2324i;
import p155j2.BinderC2334s;
import p155j2.C2326k;
import p156j3.AbstractC2348k;
import p156j3.C2357t;
import p159k1.C2412i;
import p162l.AbstractC2513z;
import p162l.C2481g;
import p187q1.C2815l;
import p191r0.C2974r;
import p216w3.AbstractC3284h;
import p224y1.AbstractC3441r;
import p224y1.C3425b;
import p224y1.C3429f;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C2.w */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0136w implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f393i;

    /* JADX INFO: renamed from: j */
    public final Object f394j;

    public /* synthetic */ RunnableC0136w(int i4, Object obj) {
        this.f393i = i4;
        this.f394j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:231:0x0403 A[Catch: Exception -> 0x0471, TryCatch #11 {Exception -> 0x0471, blocks: (B:229:0x03fd, B:231:0x0403, B:232:0x0407, B:234:0x040d, B:266:0x046c, B:275:0x047d, B:276:0x0481, B:277:0x0484, B:237:0x041a, B:239:0x0420, B:245:0x042a, B:247:0x0430, B:250:0x0437, B:252:0x043d, B:254:0x0443, B:256:0x0449, B:258:0x044f, B:260:0x0455, B:265:0x0469, B:272:0x0475, B:273:0x0479, B:274:0x047c, B:262:0x045b, B:264:0x0461), top: B:613:0x03fd, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x040d A[Catch: Exception -> 0x0471, TRY_LEAVE, TryCatch #11 {Exception -> 0x0471, blocks: (B:229:0x03fd, B:231:0x0403, B:232:0x0407, B:234:0x040d, B:266:0x046c, B:275:0x047d, B:276:0x0481, B:277:0x0484, B:237:0x041a, B:239:0x0420, B:245:0x042a, B:247:0x0430, B:250:0x0437, B:252:0x043d, B:254:0x0443, B:256:0x0449, B:258:0x044f, B:260:0x0455, B:265:0x0469, B:272:0x0475, B:273:0x0479, B:274:0x047c, B:262:0x045b, B:264:0x0461), top: B:613:0x03fd, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x0429  */
    /* JADX WARN: Code duplicated, block: B:252:0x043d A[Catch: all -> 0x0427, TryCatch #5 {all -> 0x0427, blocks: (B:237:0x041a, B:239:0x0420, B:245:0x042a, B:247:0x0430, B:250:0x0437, B:252:0x043d, B:254:0x0443, B:256:0x0449, B:258:0x044f, B:260:0x0455, B:265:0x0469, B:272:0x0475, B:273:0x0479, B:274:0x047c, B:262:0x045b, B:264:0x0461), top: B:605:0x041a, outer: #11, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x0443 A[Catch: all -> 0x0427, TryCatch #5 {all -> 0x0427, blocks: (B:237:0x041a, B:239:0x0420, B:245:0x042a, B:247:0x0430, B:250:0x0437, B:252:0x043d, B:254:0x0443, B:256:0x0449, B:258:0x044f, B:260:0x0455, B:265:0x0469, B:272:0x0475, B:273:0x0479, B:274:0x047c, B:262:0x045b, B:264:0x0461), top: B:605:0x041a, outer: #11, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x0449 A[Catch: all -> 0x0427, TryCatch #5 {all -> 0x0427, blocks: (B:237:0x041a, B:239:0x0420, B:245:0x042a, B:247:0x0430, B:250:0x0437, B:252:0x043d, B:254:0x0443, B:256:0x0449, B:258:0x044f, B:260:0x0455, B:265:0x0469, B:272:0x0475, B:273:0x0479, B:274:0x047c, B:262:0x045b, B:264:0x0461), top: B:605:0x041a, outer: #11, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x044f A[Catch: all -> 0x0427, TryCatch #5 {all -> 0x0427, blocks: (B:237:0x041a, B:239:0x0420, B:245:0x042a, B:247:0x0430, B:250:0x0437, B:252:0x043d, B:254:0x0443, B:256:0x0449, B:258:0x044f, B:260:0x0455, B:265:0x0469, B:272:0x0475, B:273:0x0479, B:274:0x047c, B:262:0x045b, B:264:0x0461), top: B:605:0x041a, outer: #11, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:260:0x0455 A[Catch: all -> 0x0427, TRY_LEAVE, TryCatch #5 {all -> 0x0427, blocks: (B:237:0x041a, B:239:0x0420, B:245:0x042a, B:247:0x0430, B:250:0x0437, B:252:0x043d, B:254:0x0443, B:256:0x0449, B:258:0x044f, B:260:0x0455, B:265:0x0469, B:272:0x0475, B:273:0x0479, B:274:0x047c, B:262:0x045b, B:264:0x0461), top: B:605:0x041a, outer: #11, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:272:0x0475 A[Catch: all -> 0x0427, TRY_ENTER, TryCatch #5 {all -> 0x0427, blocks: (B:237:0x041a, B:239:0x0420, B:245:0x042a, B:247:0x0430, B:250:0x0437, B:252:0x043d, B:254:0x0443, B:256:0x0449, B:258:0x044f, B:260:0x0455, B:265:0x0469, B:272:0x0475, B:273:0x0479, B:274:0x047c, B:262:0x045b, B:264:0x0461), top: B:605:0x041a, outer: #11, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:341:0x0526 A[PHI: r2
      0x0526: PHI (r2v30 boolean) = (r2v19 boolean), (r2v21 boolean), (r2v19 boolean), (r2v22 boolean) binds: [B:305:0x04cc, B:340:0x0523, B:307:0x04d2, B:640:0x0526] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:343:0x0529  */
    /* JADX WARN: Code duplicated, block: B:345:0x0536  */
    /* JADX WARN: Code duplicated, block: B:382:0x0601  */
    /* JADX WARN: Code duplicated, block: B:383:0x0611 A[Catch: all -> 0x05c7, PHI: r13
      0x0611: PHI (r13v11 boolean) = 
      (r13v10 boolean)
      (r13v10 boolean)
      (r13v10 boolean)
      (r13v10 boolean)
      (r13v10 boolean)
      (r13v10 boolean)
      (r13v15 boolean)
     binds: [B:368:0x05d9, B:370:0x05df, B:372:0x05e5, B:374:0x05eb, B:376:0x05f1, B:378:0x05f7, B:381:0x05ff] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x05c7, blocks: (B:356:0x05ac, B:358:0x05b2, B:360:0x05ba, B:367:0x05d5, B:369:0x05db, B:371:0x05e1, B:373:0x05e7, B:375:0x05ed, B:377:0x05f3, B:379:0x05f9, B:383:0x0611, B:385:0x0617, B:388:0x061f, B:389:0x0624), top: B:604:0x05ac }] */
    /* JADX WARN: Code duplicated, block: B:385:0x0617 A[Catch: all -> 0x05c7, TryCatch #4 {all -> 0x05c7, blocks: (B:356:0x05ac, B:358:0x05b2, B:360:0x05ba, B:367:0x05d5, B:369:0x05db, B:371:0x05e1, B:373:0x05e7, B:375:0x05ed, B:377:0x05f3, B:379:0x05f9, B:383:0x0611, B:385:0x0617, B:388:0x061f, B:389:0x0624), top: B:604:0x05ac }] */
    /* JADX WARN: Code duplicated, block: B:442:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:478:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:479:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:605:0x041a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x045b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x0461 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x0407 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C0926g c0926g;
        C0921b c0921b;
        List listM4531m0;
        EnumC0121k0 enumC0121k0;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String str;
        String lowerCase;
        boolean z4;
        String str2;
        String str3;
        TapAccessibilityService tapAccessibilityService;
        String lowerCase2;
        EnumC0121k0 enumC0121k1;
        String str4;
        EnumC0121k0 enumC0121k2;
        List list;
        AccessibilityNodeInfo accessibilityNodeInfoM4152x;
        String string;
        boolean z5;
        boolean z6;
        String string2;
        List<AccessibilityWindowInfo> windows;
        Iterator<AccessibilityWindowInfo> it;
        AccessibilityNodeInfo root;
        CharSequence packageName;
        String string3;
        AccessibilityNodeInfo accessibilityNodeInfoM4143o;
        C2481g c2481g;
        boolean z7 = true;
        Long l4 = null;
        switch (this.f393i) {
            case 0:
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                GestureDetectionService gestureDetectionService = (GestureDetectionService) this.f394j;
                long j4 = jElapsedRealtime - gestureDetectionService.f6746D0;
                if (j4 < 600000) {
                    long j5 = 600000 - j4;
                    gestureDetectionService.f6758J0.postDelayed(this, j5 > 0 ? j5 : 1000L);
                    return;
                }
                Log.d("GestureDetection", "No motion detected for 10 minutes. Suspending sensors to save battery.");
                if (gestureDetectionService.f6820y0 || gestureDetectionService.m4109p()) {
                    return;
                }
                boolean z8 = gestureDetectionService.m4108o("back_tap") && gestureDetectionService.m4107n("back_tap_allow_when_locked");
                boolean zM4108o = gestureDetectionService.m4108o("standby");
                boolean z9 = gestureDetectionService.m4108o("chop_chop") && gestureDetectionService.m4107n("chop_chop_allow_when_locked");
                boolean z10 = gestureDetectionService.m4108o("wrist_twist") && gestureDetectionService.m4107n("wrist_twist_allow_when_locked");
                boolean z11 = gestureDetectionService.m4108o("flip_to_shhh") && (gestureDetectionService.m4107n("flip_to_shhh_allow_when_locked") || gestureDetectionService.m4107n("flip_to_shhh_lock_screen") || ((c0921b = gestureDetectionService.f6801p) != null && c0921b.f3568n));
                boolean z12 = gestureDetectionService.m4108o("lift_to_silence") && gestureDetectionService.m4111r();
                boolean zM4108o2 = gestureDetectionService.m4108o("pocket_wake");
                boolean z13 = gestureDetectionService.m4108o("wave_to_silence") && gestureDetectionService.m4107n("wave_to_silence_allow_when_locked") && gestureDetectionService.m4111r();
                boolean zM4108o3 = gestureDetectionService.m4108o("smart_ear");
                boolean z14 = gestureDetectionService.m4108o("proximity_reader") && gestureDetectionService.m4107n("proximity_reader_allow_when_locked") && (c0926g = gestureDetectionService.f6815w) != null && c0926g.m1742c();
                boolean z15 = AbstractC3284h.m5894a(gestureDetectionService.f6770R, "CALIBRATION_MODE") || AbstractC3284h.m5894a(gestureDetectionService.f6770R, "CALIBRATION_TEST_MODE");
                if ((z8 || z15 || zM4108o || z9 || z10 || z11 || z12 || zM4108o2 || z13 || zM4108o3 || z14) && !gestureDetectionService.f6744C0) {
                    Log.d("GestureDetection", "Suspending active sensors and releasing wake lock. Registering Significant Motion and Tilt Sensors.");
                    gestureDetectionService.m4096F();
                    PowerManager.WakeLock wakeLock = gestureDetectionService.f6818x0;
                    if (wakeLock != null && wakeLock.isHeld()) {
                        try {
                            PowerManager.WakeLock wakeLock2 = gestureDetectionService.f6818x0;
                            if (wakeLock2 != null) {
                                wakeLock2.release();
                            }
                            Log.d("GestureDetection", "Released DroidLab::SensorWakeLock");
                        } catch (Exception e2) {
                            AbstractC0025a.m60v("Failed to release wake lock: ", e2.getMessage(), "GestureDetection");
                        }
                        break;
                    }
                    Sensor sensor = gestureDetectionService.f6740A0;
                    if (sensor != null) {
                        SensorManager sensorManager = gestureDetectionService.f6787i;
                        if (sensorManager == null) {
                            AbstractC3284h.m5903j("sensorManager");
                            throw null;
                        }
                        Log.d("GestureDetection", "Significant motion trigger request: " + sensorManager.requestTriggerSensor(gestureDetectionService.f6752G0, sensor));
                    }
                    Sensor sensor2 = gestureDetectionService.f6742B0;
                    if (sensor2 != null) {
                        SensorManager sensorManager2 = gestureDetectionService.f6787i;
                        if (sensorManager2 == null) {
                            AbstractC3284h.m5903j("sensorManager");
                            throw null;
                        }
                        Log.d("GestureDetection", "Tilt motion trigger request: " + sensorManager2.requestTriggerSensor(gestureDetectionService.f6754H0, sensor2));
                    }
                    gestureDetectionService.f6744C0 = true;
                    return;
                }
                return;
            case 1:
                EnumC0121k0 enumC0121k3 = EnumC0121k0.f358n;
                EnumC0121k0 enumC0121k4 = EnumC0121k0.f357m;
                TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                EnumC0121k0 enumC0121k5 = TapAccessibilityService.f6869G;
                EnumC0121k0 enumC0121k6 = EnumC0121k0.f353i;
                if (enumC0121k5 == enumC0121k6) {
                    return;
                }
                if (System.currentTimeMillis() - TapAccessibilityService.f6870H > 6000) {
                    TapAccessibilityService.f6869G = enumC0121k6;
                    return;
                }
                TapAccessibilityService tapAccessibilityService3 = (TapAccessibilityService) this.f394j;
                if (enumC0121k5 == EnumC0121k0.f354j || enumC0121k5 == EnumC0121k0.f355k || enumC0121k5 == enumC0121k4) {
                    int iOrdinal = enumC0121k5.ordinal();
                    if (iOrdinal == 1) {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"wi-fi", "wifi", "wlan", "w-lan", "internet", "connectivity"});
                    } else if (iOrdinal != 2) {
                        listM4531m0 = iOrdinal != 4 ? C2357t.f8136i : AbstractC2348k.m4531m0(new String[]{"use location", "location", "location access", "location services", "gps", "standort", "ubicación", "localisation"});
                    } else {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"bluetooth", "bt"});
                    }
                    AccessibilityNodeInfo accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService3);
                    enumC0121k0 = enumC0121k6;
                    String str5 = "coloros";
                    String str6 = "android";
                    String str7 = "systemui";
                    String str8 = ". Clicking node...";
                    try {
                        if (accessibilityNodeInfoM2366L != null) {
                            try {
                                CharSequence packageName2 = accessibilityNodeInfoM2366L.getPackageName();
                                if (packageName2 != null) {
                                    str = " in package ";
                                    String string4 = packageName2.toString();
                                    if (string4 != null) {
                                        lowerCase = string4.toLowerCase(Locale.ROOT);
                                        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                                    }
                                    z4 = false;
                                    if (AbstractC0437g.m1009h0(lowerCase, "settings", false) && !AbstractC0437g.m1009h0(lowerCase, "systemui", false) && !AbstractC0437g.m1009h0(lowerCase, "android", false) && !AbstractC0437g.m1009h0(lowerCase, "oplus", false) && !AbstractC0437g.m1009h0(lowerCase, "coloros", false) && !AbstractC0437g.m1009h0(lowerCase, "samsung", false)) {
                                        if (AbstractC0437g.m1009h0(lowerCase, "miui", false)) {
                                            z4 = false;
                                            if (AbstractC0437g.m1009h0(lowerCase, "lightsourcelabs", z4)) {
                                                accessibilityNodeInfo = accessibilityNodeInfoM2366L;
                                                tapAccessibilityService = tapAccessibilityService3;
                                                str3 = "DroidLab.ToggleLocation";
                                                str2 = str;
                                            } else {
                                                accessibilityNodeInfo = accessibilityNodeInfoM2366L;
                                                tapAccessibilityService = tapAccessibilityService3;
                                                str3 = "DroidLab.ToggleLocation";
                                                str2 = str;
                                            }
                                        } else {
                                            accessibilityNodeInfo = accessibilityNodeInfoM2366L;
                                            tapAccessibilityService = tapAccessibilityService3;
                                            str3 = "DroidLab.ToggleLocation";
                                            str2 = str;
                                        }
                                        accessibilityNodeInfo.recycle();
                                    } else if (AbstractC0437g.m1009h0(lowerCase, "lightsourcelabs", z4) || AbstractC0437g.m1009h0(lowerCase, "launcher", z4)) {
                                        accessibilityNodeInfo = accessibilityNodeInfoM2366L;
                                        tapAccessibilityService = tapAccessibilityService3;
                                        str3 = "DroidLab.ToggleLocation";
                                        str2 = str;
                                        accessibilityNodeInfo.recycle();
                                    } else {
                                        AccessibilityNodeInfo accessibilityNodeInfoM4146r = enumC0121k5 == enumC0121k4 ? TapAccessibilityService.m4146r(accessibilityNodeInfoM2366L) : TapAccessibilityService.m4152x(accessibilityNodeInfoM2366L, listM4531m0);
                                        if (accessibilityNodeInfoM4146r != null) {
                                            accessibilityNodeInfo = accessibilityNodeInfoM2366L;
                                            try {
                                                try {
                                                    StringBuilder sb = new StringBuilder("Found switch node for action ");
                                                    sb.append(enumC0121k5);
                                                    str2 = str;
                                                    sb.append(str2);
                                                    sb.append(lowerCase);
                                                    sb.append(str8);
                                                    str8 = str8;
                                                    str3 = "DroidLab.ToggleLocation";
                                                    Log.d(str3, sb.toString());
                                                    tapAccessibilityService = tapAccessibilityService3;
                                                    if (tapAccessibilityService.m4165f(accessibilityNodeInfoM4146r)) {
                                                        tapAccessibilityService.m4167h(400L);
                                                        accessibilityNodeInfoM4146r.recycle();
                                                        accessibilityNodeInfo.recycle();
                                                    } else {
                                                        accessibilityNodeInfoM4146r.recycle();
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    accessibilityNodeInfo.recycle();
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                accessibilityNodeInfoM4146r.recycle();
                                                throw th2;
                                            }
                                        } else {
                                            accessibilityNodeInfo = accessibilityNodeInfoM2366L;
                                            tapAccessibilityService = tapAccessibilityService3;
                                            str3 = "DroidLab.ToggleLocation";
                                            str2 = str;
                                        }
                                        accessibilityNodeInfo.recycle();
                                    }
                                    z7 = true;
                                } else {
                                    str = " in package ";
                                }
                                lowerCase = "";
                                z4 = false;
                                if (AbstractC0437g.m1009h0(lowerCase, "settings", false)) {
                                    if (AbstractC0437g.m1009h0(lowerCase, "lightsourcelabs", z4)) {
                                        accessibilityNodeInfo = accessibilityNodeInfoM2366L;
                                        tapAccessibilityService = tapAccessibilityService3;
                                        str3 = "DroidLab.ToggleLocation";
                                        str2 = str;
                                        accessibilityNodeInfo.recycle();
                                    } else {
                                        accessibilityNodeInfo = accessibilityNodeInfoM2366L;
                                        tapAccessibilityService = tapAccessibilityService3;
                                        str3 = "DroidLab.ToggleLocation";
                                        str2 = str;
                                        accessibilityNodeInfo.recycle();
                                    }
                                } else if (AbstractC0437g.m1009h0(lowerCase, "lightsourcelabs", z4)) {
                                    accessibilityNodeInfo = accessibilityNodeInfoM2366L;
                                    tapAccessibilityService = tapAccessibilityService3;
                                    str3 = "DroidLab.ToggleLocation";
                                    str2 = str;
                                    accessibilityNodeInfo.recycle();
                                } else {
                                    accessibilityNodeInfo = accessibilityNodeInfoM2366L;
                                    tapAccessibilityService = tapAccessibilityService3;
                                    str3 = "DroidLab.ToggleLocation";
                                    str2 = str;
                                    accessibilityNodeInfo.recycle();
                                }
                                z7 = true;
                            } catch (Throwable th3) {
                                th = th3;
                                accessibilityNodeInfo = accessibilityNodeInfoM2366L;
                            }
                        } else {
                            listM4531m0 = listM4531m0;
                            str2 = " in package ";
                            tapAccessibilityService = tapAccessibilityService3;
                            str3 = "DroidLab.ToggleLocation";
                            enumC0121k4 = enumC0121k4;
                            enumC0121k5 = enumC0121k5;
                        }
                        List<AccessibilityWindowInfo> windows2 = tapAccessibilityService.getWindows();
                        if (windows2 != null) {
                            Iterator<AccessibilityWindowInfo> it2 = windows2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    AccessibilityNodeInfo root2 = it2.next().getRoot();
                                    if (root2 != null) {
                                        try {
                                            CharSequence packageName3 = root2.getPackageName();
                                            if (packageName3 == null || (string = packageName3.toString()) == null) {
                                                lowerCase2 = "";
                                            } else {
                                                lowerCase2 = string.toLowerCase(Locale.ROOT);
                                                AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                                            }
                                            boolean z16 = false;
                                            if (AbstractC0437g.m1009h0(lowerCase2, "settings", false) || AbstractC0437g.m1009h0(lowerCase2, str7, false) || AbstractC0437g.m1009h0(lowerCase2, str6, false) || AbstractC0437g.m1009h0(lowerCase2, "oplus", false) || AbstractC0437g.m1009h0(lowerCase2, str5, false) || AbstractC0437g.m1009h0(lowerCase2, "samsung", false)) {
                                                if (!AbstractC0437g.m1009h0(lowerCase2, "lightsourcelabs", z16) || AbstractC0437g.m1009h0(lowerCase2, "launcher", z16)) {
                                                    root2 = root2;
                                                    enumC0121k1 = enumC0121k4;
                                                    str4 = str6;
                                                    enumC0121k2 = enumC0121k5;
                                                    str5 = str5;
                                                } else {
                                                    enumC0121k1 = enumC0121k4;
                                                    str4 = str6;
                                                    enumC0121k2 = enumC0121k5;
                                                    if (enumC0121k2 == enumC0121k1) {
                                                        accessibilityNodeInfoM4152x = TapAccessibilityService.m4146r(root2);
                                                        list = listM4531m0;
                                                    } else {
                                                        list = listM4531m0;
                                                        accessibilityNodeInfoM4152x = TapAccessibilityService.m4152x(root2, list);
                                                    }
                                                    if (accessibilityNodeInfoM4152x != null) {
                                                        listM4531m0 = list;
                                                        try {
                                                            StringBuilder sb2 = new StringBuilder();
                                                            str7 = str7;
                                                            sb2.append("Found switch node in window for action ");
                                                            sb2.append(enumC0121k2);
                                                            sb2.append(str2);
                                                            sb2.append(lowerCase2);
                                                            str8 = str8;
                                                            sb2.append(str8);
                                                            Log.d(str3, sb2.toString());
                                                            if (tapAccessibilityService.m4165f(accessibilityNodeInfoM4152x)) {
                                                                tapAccessibilityService.m4167h(400L);
                                                                accessibilityNodeInfoM4152x.recycle();
                                                                root2.recycle();
                                                                z7 = true;
                                                            } else {
                                                                try {
                                                                    accessibilityNodeInfoM4152x.recycle();
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                }
                                                            }
                                                        } catch (Throwable th5) {
                                                            accessibilityNodeInfoM4152x.recycle();
                                                            throw th5;
                                                        }
                                                        th = th4;
                                                        root2.recycle();
                                                        throw th;
                                                    }
                                                    listM4531m0 = list;
                                                }
                                            } else if (AbstractC0437g.m1009h0(lowerCase2, "miui", false)) {
                                                z16 = false;
                                                if (AbstractC0437g.m1009h0(lowerCase2, "lightsourcelabs", z16)) {
                                                    root2 = root2;
                                                    enumC0121k1 = enumC0121k4;
                                                    str4 = str6;
                                                    enumC0121k2 = enumC0121k5;
                                                    str5 = str5;
                                                } else {
                                                    root2 = root2;
                                                    enumC0121k1 = enumC0121k4;
                                                    str4 = str6;
                                                    enumC0121k2 = enumC0121k5;
                                                    str5 = str5;
                                                }
                                            } else {
                                                root2 = root2;
                                                enumC0121k1 = enumC0121k4;
                                                str4 = str6;
                                                enumC0121k2 = enumC0121k5;
                                                str5 = str5;
                                            }
                                            root2.recycle();
                                            str8 = str8;
                                            str5 = str5;
                                            it2 = it2;
                                            str7 = str7;
                                            enumC0121k5 = enumC0121k2;
                                            str6 = str4;
                                            enumC0121k4 = enumC0121k1;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            root2 = root2;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                    z7 = false;
                } else {
                    if (enumC0121k5 == EnumC0121k0.f356l) {
                        AccessibilityNodeInfo accessibilityNodeInfoM2366L2 = AbstractC1312d.m2366L(tapAccessibilityService3);
                        if (accessibilityNodeInfoM2366L2 != null) {
                            try {
                                CharSequence packageName4 = accessibilityNodeInfoM2366L2.getPackageName();
                                String str9 = (packageName4 == null || (string2 = packageName4.toString()) == null) ? "" : string2;
                                if (!str9.equals("com.lightsourcelabs.droidlab") && !AbstractC0437g.m1009h0(str9, "launcher", false)) {
                                    AccessibilityNodeInfo accessibilityNodeInfoM4143o2 = TapAccessibilityService.m4143o(accessibilityNodeInfoM2366L2, "mobile data", true);
                                    if (accessibilityNodeInfoM4143o2 == null) {
                                        accessibilityNodeInfoM4143o2 = TapAccessibilityService.m4143o(accessibilityNodeInfoM2366L2, "cellular data", true);
                                    }
                                    if (accessibilityNodeInfoM4143o2 == null) {
                                        accessibilityNodeInfoM4143o2 = TapAccessibilityService.m4143o(accessibilityNodeInfoM2366L2, "mobile data", false);
                                    }
                                    if (accessibilityNodeInfoM4143o2 == null) {
                                        accessibilityNodeInfoM4143o2 = TapAccessibilityService.m4143o(accessibilityNodeInfoM2366L2, "cellular data", false);
                                    }
                                    if (accessibilityNodeInfoM4143o2 == null) {
                                        accessibilityNodeInfoM4143o2 = TapAccessibilityService.m4143o(accessibilityNodeInfoM2366L2, "data connection", false);
                                    }
                                    if (accessibilityNodeInfoM4143o2 == null) {
                                        accessibilityNodeInfoM4143o2 = TapAccessibilityService.m4143o(accessibilityNodeInfoM2366L2, "mobile internet", false);
                                    }
                                    if (accessibilityNodeInfoM4143o2 != null) {
                                        try {
                                            if (tapAccessibilityService3.m4165f(accessibilityNodeInfoM4143o2)) {
                                                TapAccessibilityService.f6869G = enumC0121k3;
                                                TapAccessibilityService.f6870H = System.currentTimeMillis();
                                                accessibilityNodeInfoM4143o2.recycle();
                                                accessibilityNodeInfoM2366L2.recycle();
                                            } else {
                                                accessibilityNodeInfoM4143o2.recycle();
                                            }
                                        } catch (Throwable th7) {
                                            accessibilityNodeInfoM4143o2.recycle();
                                            throw th7;
                                        }
                                    }
                                }
                                accessibilityNodeInfoM2366L2.recycle();
                                try {
                                    windows = tapAccessibilityService3.getWindows();
                                    if (windows != null) {
                                        it = windows.iterator();
                                        while (it.hasNext()) {
                                            root = it.next().getRoot();
                                            if (root == null) {
                                                try {
                                                    packageName = root.getPackageName();
                                                    if (packageName != null || (string3 = packageName.toString()) == null) {
                                                        string3 = "";
                                                    }
                                                    if (!string3.equals("com.lightsourcelabs.droidlab") && !AbstractC0437g.m1009h0(string3, "launcher", false)) {
                                                        accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "mobile data", true);
                                                        if (accessibilityNodeInfoM4143o == null) {
                                                            accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "cellular data", true);
                                                        }
                                                        if (accessibilityNodeInfoM4143o == null) {
                                                            accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "mobile data", false);
                                                        }
                                                        if (accessibilityNodeInfoM4143o == null) {
                                                            accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "cellular data", false);
                                                        }
                                                        if (accessibilityNodeInfoM4143o == null) {
                                                            accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "data connection", false);
                                                        }
                                                        if (accessibilityNodeInfoM4143o == null) {
                                                            accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "mobile internet", false);
                                                        }
                                                        if (accessibilityNodeInfoM4143o != null) {
                                                            try {
                                                                if (tapAccessibilityService3.m4165f(accessibilityNodeInfoM4143o)) {
                                                                    TapAccessibilityService.f6869G = enumC0121k3;
                                                                    TapAccessibilityService.f6870H = System.currentTimeMillis();
                                                                    accessibilityNodeInfoM4143o.recycle();
                                                                    root.recycle();
                                                                } else {
                                                                    accessibilityNodeInfoM4143o.recycle();
                                                                }
                                                            } catch (Throwable th8) {
                                                                accessibilityNodeInfoM4143o.recycle();
                                                                throw th8;
                                                            }
                                                        }
                                                    }
                                                    root.recycle();
                                                } catch (Throwable th9) {
                                                    root.recycle();
                                                    throw th9;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e5) {
                                    e5.printStackTrace();
                                }
                            } catch (Throwable th10) {
                                accessibilityNodeInfoM2366L2.recycle();
                                throw th10;
                            }
                        } else {
                            windows = tapAccessibilityService3.getWindows();
                            if (windows != null) {
                                it = windows.iterator();
                                while (it.hasNext()) {
                                    root = it.next().getRoot();
                                    if (root == null) {
                                        packageName = root.getPackageName();
                                        if (packageName != null) {
                                            string3 = "";
                                        } else {
                                            string3 = "";
                                        }
                                        if (!string3.equals("com.lightsourcelabs.droidlab")) {
                                            accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "mobile data", true);
                                            if (accessibilityNodeInfoM4143o == null) {
                                                accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "cellular data", true);
                                            }
                                            if (accessibilityNodeInfoM4143o == null) {
                                                accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "mobile data", false);
                                            }
                                            if (accessibilityNodeInfoM4143o == null) {
                                                accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "cellular data", false);
                                            }
                                            if (accessibilityNodeInfoM4143o == null) {
                                                accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "data connection", false);
                                            }
                                            if (accessibilityNodeInfoM4143o == null) {
                                                accessibilityNodeInfoM4143o = TapAccessibilityService.m4143o(root, "mobile internet", false);
                                            }
                                            if (accessibilityNodeInfoM4143o != null) {
                                                if (tapAccessibilityService3.m4165f(accessibilityNodeInfoM4143o)) {
                                                    TapAccessibilityService.f6869G = enumC0121k3;
                                                    TapAccessibilityService.f6870H = System.currentTimeMillis();
                                                    accessibilityNodeInfoM4143o.recycle();
                                                    root.recycle();
                                                } else {
                                                    accessibilityNodeInfoM4143o.recycle();
                                                }
                                            }
                                        }
                                        root.recycle();
                                    }
                                }
                            }
                        }
                    } else if (enumC0121k5 == enumC0121k3) {
                        AccessibilityNodeInfo accessibilityNodeInfoM2366L3 = AbstractC1312d.m2366L(tapAccessibilityService3);
                        if (accessibilityNodeInfoM2366L3 != null) {
                            try {
                                if (TapAccessibilityService.m4135A(accessibilityNodeInfoM2366L3)) {
                                    AccessibilityNodeInfo accessibilityNodeInfoM4145q = TapAccessibilityService.m4145q(accessibilityNodeInfoM2366L3);
                                    if (accessibilityNodeInfoM4145q != null) {
                                        try {
                                            if (tapAccessibilityService3.m4165f(accessibilityNodeInfoM4145q)) {
                                                tapAccessibilityService3.m4167h(800L);
                                                accessibilityNodeInfoM4145q.recycle();
                                                accessibilityNodeInfoM2366L3.recycle();
                                            } else {
                                                accessibilityNodeInfoM4145q.recycle();
                                            }
                                            enumC0121k0 = enumC0121k6;
                                        } catch (Throwable th11) {
                                            accessibilityNodeInfoM4145q.recycle();
                                            throw th11;
                                        }
                                    }
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                accessibilityNodeInfoM2366L3.recycle();
                                z6 = z5;
                            } catch (Throwable th12) {
                                accessibilityNodeInfoM2366L3.recycle();
                                throw th12;
                            }
                        } else {
                            z6 = false;
                        }
                        if (!z6) {
                            try {
                                List<AccessibilityWindowInfo> windows3 = tapAccessibilityService3.getWindows();
                                if (windows3 != null) {
                                    Iterator<AccessibilityWindowInfo> it3 = windows3.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            AccessibilityNodeInfo root3 = it3.next().getRoot();
                                            if (root3 != null) {
                                                try {
                                                    z6 = z6;
                                                    if (TapAccessibilityService.m4135A(root3)) {
                                                        try {
                                                            AccessibilityNodeInfo accessibilityNodeInfoM4145q2 = TapAccessibilityService.m4145q(root3);
                                                            if (accessibilityNodeInfoM4145q2 != null) {
                                                                try {
                                                                    if (tapAccessibilityService3.m4165f(accessibilityNodeInfoM4145q2)) {
                                                                        tapAccessibilityService3.m4167h(800L);
                                                                        accessibilityNodeInfoM4145q2.recycle();
                                                                        try {
                                                                            root3.recycle();
                                                                            break;
                                                                        } catch (Exception e6) {
                                                                            e = e6;
                                                                            z6 = true;
                                                                            e.printStackTrace();
                                                                            if (!z6) {
                                                                                if (System.currentTimeMillis() - TapAccessibilityService.f6870H > 600) {
                                                                                    tapAccessibilityService3.m4167h(300L);
                                                                                } else {
                                                                                    enumC0121k0 = enumC0121k6;
                                                                                    z7 = false;
                                                                                }
                                                                                if (z7) {
                                                                                    ((TapAccessibilityService) this.f394j).f6878k.postDelayed(this, 300L);
                                                                                    return;
                                                                                } else {
                                                                                    TapAccessibilityService tapAccessibilityService4 = TapAccessibilityService.f6868F;
                                                                                    TapAccessibilityService.f6869G = enumC0121k0;
                                                                                    return;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        accessibilityNodeInfoM4145q2.recycle();
                                                                    }
                                                                } catch (Throwable th13) {
                                                                    accessibilityNodeInfoM4145q2.recycle();
                                                                    throw th13;
                                                                }
                                                            }
                                                            z6 = true;
                                                        } catch (Throwable th14) {
                                                            th = th14;
                                                            z6 = true;
                                                            root3.recycle();
                                                            throw th;
                                                        }
                                                    }
                                                    root3.recycle();
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                }
                                            }
                                        } else if (!z6) {
                                            if (System.currentTimeMillis() - TapAccessibilityService.f6870H > 600) {
                                                tapAccessibilityService3.m4167h(300L);
                                            }
                                        }
                                    }
                                } else if (!z6) {
                                    if (System.currentTimeMillis() - TapAccessibilityService.f6870H > 600) {
                                        tapAccessibilityService3.m4167h(300L);
                                    }
                                }
                            } catch (Exception e7) {
                                e = e7;
                                z6 = z6;
                            }
                        } else if (!z6) {
                            if (System.currentTimeMillis() - TapAccessibilityService.f6870H > 600) {
                                tapAccessibilityService3.m4167h(300L);
                            }
                        }
                        enumC0121k0 = enumC0121k6;
                    }
                    enumC0121k0 = enumC0121k6;
                    z7 = false;
                }
                if (z7) {
                    ((TapAccessibilityService) this.f394j).f6878k.postDelayed(this, 300L);
                    return;
                } else {
                    TapAccessibilityService tapAccessibilityService5 = TapAccessibilityService.f6868F;
                    TapAccessibilityService.f6869G = enumC0121k0;
                    return;
                }
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                Object obj = C0291g0.f1161p;
                C0291g0 c0291g0 = (C0291g0) this.f394j;
                GestureDetectionService gestureDetectionService2 = c0291g0.f1170a;
                if (C2148g.m4336C(gestureDetectionService2)) {
                    c0291g0.m673k();
                    return;
                }
                List listM4338E = C2148g.m4338E(gestureDetectionService2);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it4 = listM4338E.iterator();
                if (it4.hasNext()) {
                    Long lValueOf = Long.valueOf(((C0286f0) it4.next()).f1150c + 86400000);
                    while (true) {
                        l4 = lValueOf;
                        while (true) {
                            if (it4.hasNext()) {
                                lValueOf = Long.valueOf(((C0286f0) it4.next()).f1150c + 86400000);
                                if (l4.compareTo(lValueOf) > 0) {
                                }
                            }
                        }
                    }
                }
                long jM6060q = l4 != null ? AbstractC3457a.m6060q(l4.longValue() - jCurrentTimeMillis, 1000L, 900000L) : 900000L;
                if (c0291g0.f1176g) {
                    c0291g0.f1174e.postDelayed(this, jM6060q);
                    return;
                }
                return;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C0231S2 c0231s2 = (C0231S2) this.f394j;
                Context context = c0231s2.f855a;
                if (c0231s2.f865k) {
                    if (c0231s2.f866l == null) {
                        try {
                            Object systemService = context.getSystemService("media_session");
                            MediaSessionManager mediaSessionManager = systemService instanceof MediaSessionManager ? (MediaSessionManager) systemService : null;
                            List<MediaController> activeSessions = mediaSessionManager != null ? mediaSessionManager.getActiveSessions(new ComponentName(context, (Class<?>) SidetapNotificationListener.class)) : null;
                            if (activeSessions != null && !activeSessions.isEmpty()) {
                                c0231s2.m573o(activeSessions);
                            }
                            break;
                        } catch (Exception unused) {
                        }
                    }
                    c0231s2.m579u();
                    c0231s2.f856b.postDelayed(this, 1000L);
                    return;
                }
                return;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C0932m c0932m = (C0932m) this.f394j;
                c0932m.m1745a();
                c0932m.f3614o.postDelayed(this, 1000L);
                return;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                ServiceConnectionC1160x serviceConnectionC1160x = (ServiceConnectionC1160x) this.f394j;
                C1139c c1139c = serviceConnectionC1160x.f4327d;
                c1139c.m2077s(0);
                C1144h c1144h = AbstractC1131J.f4174k;
                c1139c.m2076r(24, c1144h);
                serviceConnectionC1160x.m2092c(c1144h);
                return;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                try {
                    ((Runnable) this.f394j).run();
                    return;
                } catch (Exception e8) {
                    AbstractC3457a.m6067y("Executor", "Background execution failure.", e8);
                    return;
                }
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                Object obj2 = ((C0020c) this.f394j).f43j;
                return;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                ViewOnTouchListenerC2031f viewOnTouchListenerC2031f = (ViewOnTouchListenerC2031f) this.f394j;
                AbstractC2513z abstractC2513z = viewOnTouchListenerC2031f.f7038k;
                C2026a c2026a = viewOnTouchListenerC2031f.f7036i;
                if (viewOnTouchListenerC2031f.f7050w) {
                    if (viewOnTouchListenerC2031f.f7048u) {
                        viewOnTouchListenerC2031f.f7048u = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        c2026a.f7029e = jCurrentAnimationTimeMillis;
                        c2026a.f7031g = -1L;
                        c2026a.f7030f = jCurrentAnimationTimeMillis;
                        c2026a.f7032h = 0.5f;
                    }
                    if ((c2026a.f7031g > 0 && AnimationUtils.currentAnimationTimeMillis() > c2026a.f7031g + ((long) c2026a.f7033i)) || !viewOnTouchListenerC2031f.m4277e()) {
                        viewOnTouchListenerC2031f.f7050w = false;
                        return;
                    }
                    if (viewOnTouchListenerC2031f.f7049v) {
                        viewOnTouchListenerC2031f.f7049v = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        abstractC2513z.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (c2026a.f7030f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fM4264a = c2026a.m4264a(jCurrentAnimationTimeMillis2);
                    long j6 = jCurrentAnimationTimeMillis2 - c2026a.f7030f;
                    c2026a.f7030f = jCurrentAnimationTimeMillis2;
                    viewOnTouchListenerC2031f.f7052y.scrollListBy((int) (j6 * ((fM4264a * 4.0f) + ((-4.0f) * fM4264a * fM4264a)) * c2026a.f7028d));
                    Field field = AbstractC1583A.f5416a;
                    abstractC2513z.postOnAnimation(this);
                    return;
                }
                return;
            case 9:
                ((C2326k) this.f394j).m4505h();
                return;
            case 10:
                InterfaceC2225c interfaceC2225c = ((C2326k) ((C1496k) this.f394j).f5212j).f8080b;
                interfaceC2225c.mo3786b(interfaceC2225c.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 11:
                ((BinderC2334s) this.f394j).f8116h.m2084b(new C2142a(4));
                return;
            case 12:
                throw null;
            case 13:
                AbstractC2513z abstractC2513z2 = (AbstractC2513z) this.f394j;
                abstractC2513z2.f8718u = null;
                abstractC2513z2.drawableStateChanged();
                return;
            case 14:
                ActionMenuView actionMenuView = ((Toolbar) this.f394j).f5712i;
                if (actionMenuView == null || (c2481g = actionMenuView.f5589A) == null) {
                    return;
                }
                c2481g.m4817k();
                return;
            case 15:
                ((C2815l) this.f394j).m5446i();
                throw null;
            case 16:
                C2974r c2974r = (C2974r) this.f394j;
                c2974r.removeCallbacks(this);
                MotionEvent motionEvent = c2974r.f10242t0;
                if (motionEvent != null) {
                    boolean z17 = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z17) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i4 = (actionMasked == 7 || actionMasked == 9) ? 7 : 2;
                    C2974r c2974r2 = (C2974r) this.f394j;
                    c2974r2.m5665G(motionEvent, i4, c2974r2.f10244u0, false);
                    return;
                }
                return;
            case 17:
                C3429f c3429f = (C3429f) this.f394j;
                ValueAnimator valueAnimator = c3429f.f11687u;
                int i5 = c3429f.f11688v;
                if (i5 == 1) {
                    valueAnimator.cancel();
                } else if (i5 != 2) {
                    return;
                }
                c3429f.f11688v = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case 18:
                AbstractC3441r abstractC3441r = ((RecyclerView) this.f394j).f6187L;
                if (abstractC3441r != null) {
                    C3425b c3425b = (C3425b) abstractC3441r;
                    ArrayList arrayList = c3425b.f11651e;
                    ArrayList arrayList2 = c3425b.f11655i;
                    ArrayList arrayList3 = c3425b.f11657k;
                    ArrayList arrayList4 = c3425b.f11656j;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = c3425b.f11653g;
                    boolean zIsEmpty2 = arrayList5.isEmpty();
                    ArrayList arrayList6 = c3425b.f11654h;
                    boolean zIsEmpty3 = arrayList6.isEmpty();
                    ArrayList arrayList7 = c3425b.f11652f;
                    boolean zIsEmpty4 = arrayList7.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        return;
                    }
                    Iterator it5 = arrayList.iterator();
                    if (it5.hasNext()) {
                        it5.next().getClass();
                        throw new ClassCastException();
                    }
                    arrayList.clear();
                    if (!zIsEmpty2) {
                        ArrayList arrayList8 = new ArrayList();
                        arrayList8.addAll(arrayList5);
                        arrayList4.add(arrayList8);
                        arrayList5.clear();
                        if (!zIsEmpty) {
                            AbstractC1489d.m2671u(arrayList8.get(0));
                            throw null;
                        }
                        Iterator it6 = arrayList8.iterator();
                        if (it6.hasNext()) {
                            AbstractC1489d.m2671u(it6.next());
                            throw null;
                        }
                        arrayList8.clear();
                        arrayList4.remove(arrayList8);
                    }
                    if (!zIsEmpty3) {
                        ArrayList arrayList9 = new ArrayList();
                        arrayList9.addAll(arrayList6);
                        arrayList3.add(arrayList9);
                        arrayList6.clear();
                        if (!zIsEmpty) {
                            AbstractC1489d.m2671u(arrayList9.get(0));
                            throw null;
                        }
                        if (arrayList9.size() > 0) {
                            AbstractC1489d.m2671u(arrayList9.get(0));
                            throw null;
                        }
                        arrayList9.clear();
                        arrayList3.remove(arrayList9);
                    }
                    if (zIsEmpty4) {
                        return;
                    }
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.addAll(arrayList7);
                    arrayList2.add(arrayList10);
                    arrayList7.clear();
                    if (!zIsEmpty || !zIsEmpty2 || !zIsEmpty3) {
                        Math.max(!zIsEmpty2 ? c3425b.f11715c : 0L, zIsEmpty3 ? 0L : c3425b.f11716d);
                        throw AbstractC1489d.m2664n(0, arrayList10);
                    }
                    Iterator it7 = arrayList10.iterator();
                    if (it7.hasNext()) {
                        it7.next().getClass();
                        throw new ClassCastException();
                    }
                    arrayList10.clear();
                    arrayList2.remove(arrayList10);
                    return;
                }
                return;
            default:
                ((StaggeredGridLayoutManager) this.f394j).m3660J();
                return;
        }
    }

    public RunnableC0136w(AbstractDialogInterfaceOnCancelListenerC2324i abstractDialogInterfaceOnCancelListenerC2324i, C1125D c1125d) {
        this.f393i = 12;
        this.f394j = c1125d;
    }

    public RunnableC0136w(C0020c c0020c, int i4) {
        this.f393i = 7;
        this.f394j = c0020c;
    }
}
