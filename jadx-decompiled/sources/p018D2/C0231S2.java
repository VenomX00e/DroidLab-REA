package p018D2;

import android.animation.ValueAnimator;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import com.lightsourcelabs.droidlab.SidetapNotificationListener;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import p005B.AbstractC0025a;
import p009B3.C0042b;
import p009B3.C0043c;
import p009B3.C0044d;
import p011C0.C0072s;
import p013C2.C0134u;
import p013C2.RunnableC0095V;
import p013C2.RunnableC0136w;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p024E3.C0436f;
import p079R.C1306x;
import p146h2.C2148g;
import p152i3.C2239f;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2351n;
import p156j3.C2359v;
import p161k3.C2443b;
import p167m.C2528a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.S2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0231S2 {

    /* JADX INFO: renamed from: q */
    public static final C2148g f852q = new C2148g(11);

    /* JADX INFO: renamed from: r */
    public static final C0436f f853r = new C0436f("(\\d{1,3})\\s*%");

    /* JADX INFO: renamed from: s */
    public static volatile C0231S2 f854s;

    /* JADX INFO: renamed from: a */
    public final Context f855a;

    /* JADX INFO: renamed from: d */
    public C0228S f858d;

    /* JADX INFO: renamed from: e */
    public ValueAnimator f859e;

    /* JADX INFO: renamed from: f */
    public RunnableC0095V f860f;

    /* JADX INFO: renamed from: h */
    public boolean f862h;

    /* JADX INFO: renamed from: i */
    public C0224Q2 f863i;

    /* JADX INFO: renamed from: k */
    public boolean f865k;

    /* JADX INFO: renamed from: l */
    public MediaController f866l;

    /* JADX INFO: renamed from: m */
    public C0224Q2 f867m;

    /* JADX INFO: renamed from: b */
    public final Handler f856b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f857c = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f861g = new LinkedHashMap();

    /* JADX INFO: renamed from: j */
    public final C0134u f864j = new C0134u(2, this);

    /* JADX INFO: renamed from: n */
    public final RunnableC0136w f868n = new RunnableC0136w(3, this);

    /* JADX INFO: renamed from: o */
    public final C0227R2 f869o = new C0227R2(this);

    /* JADX INFO: renamed from: p */
    public final C0208M2 f870p = new MediaSessionManager.OnActiveSessionsChangedListener() { // from class: D2.M2
        @Override // android.media.session.MediaSessionManager.OnActiveSessionsChangedListener
        public final void onActiveSessionsChanged(List list) {
            this.f714a.m573o(list);
        }
    };

    /* JADX WARN: Type inference failed for: r2v7, types: [D2.M2] */
    public C0231S2(Context context) {
        this.f855a = context;
    }

    /* JADX INFO: renamed from: b */
    public static int m559b(Bitmap bitmap) {
        int i4;
        Object obj;
        int i5;
        float[] fArr = new float[12];
        float[] fArr2 = new float[12];
        float[] fArr3 = new float[12];
        float[] fArr4 = new float[12];
        float[] fArr5 = new float[3];
        int i6 = 0;
        int i7 = 2;
        C0042b c0042bM6025T = AbstractC3457a.m6025T(AbstractC3457a.m6028W(0, bitmap.getHeight()), 2);
        int i8 = c0042bM6025T.f107i;
        int i9 = c0042bM6025T.f108j;
        int i10 = c0042bM6025T.f109k;
        int i11 = 11;
        if ((i10 > 0 && i8 <= i9) || (i10 < 0 && i9 <= i8)) {
            while (true) {
                C0042b c0042bM6025T2 = AbstractC3457a.m6025T(AbstractC3457a.m6028W(i6, bitmap.getWidth()), i7);
                int i12 = c0042bM6025T2.f107i;
                int i13 = c0042bM6025T2.f108j;
                int i14 = c0042bM6025T2.f109k;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    i5 = i7;
                    while (true) {
                        int pixel = bitmap.getPixel(i12, i8);
                        i4 = 1;
                        int i15 = i6;
                        if (Color.alpha(pixel) >= 128) {
                            Color.colorToHSV(pixel, fArr5);
                            if (fArr5[1] >= 0.18f && fArr5[i5] >= 0.18f) {
                                int iM6059p = AbstractC3457a.m6059p((int) (fArr5[i15] / 30.0f), i15, i11);
                                float f = (fArr5[i5] + 0.45f) * fArr5[1];
                                fArr[iM6059p] = fArr[iM6059p] + f;
                                fArr2[iM6059p] = (Color.red(pixel) * f) + fArr2[iM6059p];
                                fArr3[iM6059p] = (Color.green(pixel) * f) + fArr3[iM6059p];
                                fArr4[iM6059p] = (Color.blue(pixel) * f) + fArr4[iM6059p];
                            }
                        }
                        if (i12 == i13) {
                            break;
                        }
                        i12 += i14;
                        i6 = 0;
                        i11 = 11;
                    }
                } else {
                    i5 = i7;
                    i4 = 1;
                }
                if (i8 == i9) {
                    break;
                }
                i8 += i10;
                i7 = i5;
                i6 = 0;
                i11 = 11;
            }
        } else {
            i4 = 1;
        }
        C0043c c0043c = (C0043c) new C0044d(0, 11, i4).iterator();
        if (c0043c.f112k) {
            Object next = c0043c.next();
            if (c0043c.f112k) {
                float f4 = fArr[((Number) next).intValue()];
                do {
                    Object next2 = c0043c.next();
                    float f5 = fArr[((Number) next2).intValue()];
                    if (Float.compare(f4, f5) < 0) {
                        next = next2;
                        f4 = f5;
                    }
                } while (c0043c.f112k);
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return Color.rgb(114, 241, 184);
        }
        int iIntValue = num.intValue();
        float f6 = fArr[iIntValue];
        return f6 <= 0.0f ? Color.rgb(114, 241, 184) : Color.rgb(AbstractC3457a.m6059p((int) (fArr2[iIntValue] / f6), 0, 255), AbstractC3457a.m6059p((int) (fArr3[iIntValue] / f6), 0, 255), AbstractC3457a.m6059p((int) (fArr4[iIntValue] / f6), 0, 255));
    }

    /* JADX INFO: renamed from: k */
    public static Set m560k(Object obj) {
        int i4 = 0;
        if (obj instanceof Set) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                if (obj2 instanceof String) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(arrayList));
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj3 = arrayList.get(i5);
                i5++;
                arrayList2.add(AbstractC0437g.m1008E0((String) obj3).toString());
            }
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            while (i4 < size2) {
                Object obj4 = arrayList2.get(i4);
                i4++;
                if (((String) obj4).length() > 0) {
                    arrayList3.add(obj4);
                }
            }
            return AbstractC2349l.m4562h0(arrayList3);
        }
        if (obj instanceof List) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj5 : (Iterable) obj) {
                if (obj5 instanceof String) {
                    arrayList4.add(obj5);
                }
            }
            ArrayList arrayList5 = new ArrayList(AbstractC2351n.m4598J(arrayList4));
            int size3 = arrayList4.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj6 = arrayList4.get(i6);
                i6++;
                arrayList5.add(AbstractC0437g.m1008E0((String) obj6).toString());
            }
            ArrayList arrayList6 = new ArrayList();
            int size4 = arrayList5.size();
            while (i4 < size4) {
                Object obj7 = arrayList5.get(i4);
                i4++;
                if (((String) obj7).length() > 0) {
                    arrayList6.add(obj7);
                }
            }
            return AbstractC2349l.m4562h0(arrayList6);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (AbstractC0444n.m1036d0(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false)) {
                String strSubstring = str.substring(40);
                AbstractC3284h.m5897d(strSubstring, "substring(...)");
                if (AbstractC0444n.m1036d0(strSubstring, "!", false)) {
                    strSubstring = strSubstring.substring(1);
                    AbstractC3284h.m5897d(strSubstring, "substring(...)");
                }
                try {
                    ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(Base64.decode(strSubstring, 0)));
                    try {
                        Object object = objectInputStream.readObject();
                        List list = object instanceof List ? (List) object : null;
                        if (list != null) {
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj8 : list) {
                                if (obj8 instanceof String) {
                                    arrayList7.add(obj8);
                                }
                            }
                            ArrayList arrayList8 = new ArrayList(AbstractC2351n.m4598J(arrayList7));
                            int size5 = arrayList7.size();
                            int i7 = 0;
                            while (i7 < size5) {
                                Object obj9 = arrayList7.get(i7);
                                i7++;
                                arrayList8.add(AbstractC0437g.m1008E0((String) obj9).toString());
                            }
                            ArrayList arrayList9 = new ArrayList();
                            int size6 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size6) {
                                Object obj10 = arrayList8.get(i8);
                                i8++;
                                if (((String) obj10).length() > 0) {
                                    arrayList9.add(obj10);
                                }
                            }
                            Set setM4562h0 = AbstractC2349l.m4562h0(arrayList9);
                            objectInputStream.close();
                            return setM4562h0;
                        }
                        objectInputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C2528a.m4937f(objectInputStream, th);
                            throw th2;
                        }
                    }
                } catch (Exception e2) {
                    Log.e("StatusProgress", "Failed to deserialize base64 list, falling back to string split", e2);
                }
                Log.e("StatusProgress", "Failed to deserialize base64 list, falling back to string split", e2);
            }
            if (AbstractC0444n.m1036d0(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false)) {
                obj = str.substring(41);
                AbstractC3284h.m5897d(obj, "substring(...)");
            }
            String str2 = (String) obj;
            if (AbstractC0444n.m1036d0(str2, "[", false) && str2.endsWith("]")) {
                obj = str2.substring(1, str2.length() - 1);
                AbstractC3284h.m5897d(obj, "substring(...)");
            }
            if (AbstractC0437g.m1008E0((String) obj).toString().length() != 0) {
                List listM1026y0 = AbstractC0437g.m1026y0((CharSequence) obj, new String[]{","}, 6);
                ArrayList arrayList10 = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
                Iterator it = listM1026y0.iterator();
                while (it.hasNext()) {
                    arrayList10.add(AbstractC0437g.m1023v0(AbstractC0437g.m1023v0(AbstractC0437g.m1008E0((String) it.next()).toString(), "\""), "'"));
                }
                ArrayList arrayList11 = new ArrayList();
                int size7 = arrayList10.size();
                while (i4 < size7) {
                    Object obj11 = arrayList10.get(i4);
                    i4++;
                    if (((String) obj11).length() > 0) {
                        arrayList11.add(obj11);
                    }
                }
                return AbstractC2349l.m4562h0(arrayList11);
            }
        }
        return C2359v.f8138i;
    }

    /* JADX INFO: renamed from: a */
    public final void m561a(boolean z4) {
        boolean zContainsKey;
        synchronized (this.f857c) {
            try {
                if (z4) {
                    C0224Q2 c0224q2 = (C0224Q2) this.f857c.get("__droidlab_preview__");
                    this.f857c.clear();
                    if (c0224q2 != null) {
                        this.f857c.put("__droidlab_preview__", c0224q2);
                    }
                } else {
                    this.f857c.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f857c) {
            zContainsKey = this.f857c.containsKey("__droidlab_preview__");
        }
        C0216O2 c0216o2M571m = m571m();
        boolean z5 = m566g(zContainsKey) && (c0216o2M571m.f757a.equals("battery") || c0216o2M571m.f757a.equals("playback") || c0216o2M571m.f757a.equals("auto") || c0216o2M571m.f757a.equals("both"));
        if (zContainsKey || z5) {
            m575q();
            return;
        }
        m563d(false);
        m564e(false);
        this.f856b.post(new RunnableC0204L2(this, 0));
    }

    /* JADX INFO: renamed from: c */
    public final int m562c(float f) {
        return (int) (f * this.f855a.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: d */
    public final void m563d(boolean z4) {
        C0134u c0134u = this.f864j;
        Context context = this.f855a;
        if (!z4 || this.f862h) {
            if (z4 || !this.f862h) {
                return;
            }
            try {
                context.unregisterReceiver(c0134u);
            } catch (Exception unused) {
            }
            this.f862h = false;
            this.f863i = null;
            return;
        }
        try {
            Intent intentRegisterReceiver = context.registerReceiver(c0134u, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            this.f862h = true;
            if (intentRegisterReceiver != null) {
                m578t(intentRegisterReceiver);
            }
        } catch (Exception e2) {
            Log.w("StatusProgress", "Failed to register battery receiver", e2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m564e(boolean z4) {
        RunnableC0136w runnableC0136w = this.f868n;
        Handler handler = this.f856b;
        C0208M2 c0208m2 = this.f870p;
        Context context = this.f855a;
        if (!z4 || this.f865k) {
            if (z4 || !this.f865k) {
                return;
            }
            this.f865k = false;
            handler.removeCallbacks(runnableC0136w);
            try {
                Object systemService = context.getSystemService("media_session");
                MediaSessionManager mediaSessionManager = systemService instanceof MediaSessionManager ? (MediaSessionManager) systemService : null;
                if (mediaSessionManager != null) {
                    mediaSessionManager.removeOnActiveSessionsChangedListener(c0208m2);
                }
            } catch (Exception unused) {
            }
            try {
                MediaController mediaController = this.f866l;
                if (mediaController != null) {
                    mediaController.unregisterCallback(this.f869o);
                }
            } catch (Exception unused2) {
            }
            this.f866l = null;
            this.f867m = null;
            return;
        }
        this.f865k = true;
        try {
            Object systemService2 = context.getSystemService("media_session");
            MediaSessionManager mediaSessionManager2 = systemService2 instanceof MediaSessionManager ? (MediaSessionManager) systemService2 : null;
            SidetapNotificationListener sidetapNotificationListener = SidetapNotificationListener.f6865k;
            if (mediaSessionManager2 != null && sidetapNotificationListener != null) {
                ComponentName componentName = new ComponentName(context, (Class<?>) SidetapNotificationListener.class);
                mediaSessionManager2.addOnActiveSessionsChangedListener(c0208m2, componentName);
                List<MediaController> activeSessions = mediaSessionManager2.getActiveSessions(componentName);
                AbstractC3284h.m5897d(activeSessions, "getActiveSessions(...)");
                m573o(activeSessions);
            }
        } catch (Exception e2) {
            AbstractC0025a.m53o("Failed to init media session monitoring: ", e2.getMessage(), "StatusProgress");
        }
        handler.post(runnableC0136w);
    }

    /* JADX INFO: renamed from: f */
    public final WindowManager m565f() {
        Context context = TapAccessibilityService.f6868F;
        if (context == null) {
            context = this.f855a;
        }
        Object systemService = context.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        return (WindowManager) systemService;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m566g(boolean z4) {
        Context context = this.f855a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
        return (sharedPreferences2.getBoolean("service_active", false) || sharedPreferences.getBoolean("flutter.service_active", false) || sharedPreferences.getBoolean("flutter.master_active", false)) && (sharedPreferences.getBoolean("flutter.feature_status_progress", false) || sharedPreferences2.getBoolean("feature_status_progress", false) || z4) && Settings.canDrawOverlays(context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:114:0x028e  */
    /* JADX WARN: Code duplicated, block: B:122:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:130:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02d0  */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x026b, code lost:
    
        if (r2 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x026d, code lost:
    
        r5 = "top_center";
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x026f, code lost:
    
        r5 = "right_center";
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0241, code lost:
    
        r5 = "notch_center";
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WindowManager.LayoutParams m567h(C0216O2 c0216o2, int i4) {
        int i5;
        C2239f c2239f;
        DisplayCutout displayCutout;
        List boundingRects;
        Context context = this.f855a;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        String str = c0216o2.f760d;
        String str2 = c0216o2.f761e;
        boolean z4 = c0216o2.f767k;
        float f = c0216o2.f771o;
        float f4 = c0216o2.f762f;
        float f5 = c0216o2.f765i;
        if (str.equals("radial")) {
            int iM562c = (m562c(Math.max(f4, 2.0f) + 6.0f) * 2) + (m562c(c0216o2.f764h) * 2);
            int iM562c2 = z4 ? m562c(24.0f) + Math.max(0, m562c(Math.max(0.0f, f))) : 0;
            int i6 = displayMetrics.widthPixels;
            Rect rect = null;
            Object next = null;
            rect = null;
            rect = null;
            if (Build.VERSION.SDK_INT >= 30 && (displayCutout = m565f().getCurrentWindowMetrics().getWindowInsets().getDisplayCutout()) != null && (boundingRects = displayCutout.getBoundingRects()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : boundingRects) {
                    if (((Rect) obj).top <= m562c(40.0f)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        Rect rect2 = (Rect) next;
                        int iHeight = rect2.height() * rect2.width();
                        do {
                            Object next2 = it.next();
                            Rect rect3 = (Rect) next2;
                            int iHeight2 = rect3.height() * rect3.width();
                            if (iHeight < iHeight2) {
                                next = next2;
                                iHeight = iHeight2;
                            }
                        } while (it.hasNext());
                    }
                }
                rect = (Rect) next;
            }
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? context.getResources().getDimensionPixelSize(identifier) : m562c(24.0f);
            if (str2.equals("notch_left")) {
                c2239f = new C2239f(Integer.valueOf((rect == null || rect.centerX() >= i6 / 3) ? m562c(30.0f) : rect.centerX()), Integer.valueOf(rect != null ? rect.centerY() : dimensionPixelSize / 2));
            } else if (str2.equals("notch_right")) {
                c2239f = new C2239f(Integer.valueOf((rect == null || rect.centerX() <= (i6 * 2) / 3) ? i6 - m562c(30.0f) : rect.centerX()), Integer.valueOf(rect != null ? rect.centerY() : dimensionPixelSize / 2));
            } else {
                c2239f = rect != null ? new C2239f(Integer.valueOf(rect.centerX()), Integer.valueOf(rect.centerY())) : new C2239f(Integer.valueOf(i6 / 2), Integer.valueOf(dimensionPixelSize / 2));
            }
            int iIntValue = ((Number) c2239f.f7683i).intValue();
            int iIntValue2 = ((Number) c2239f.f7684j).intValue();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(iM562c, iM562c + iM562c2, i4, 792, -3);
            layoutParams.gravity = 8388659;
            int i7 = iM562c / 2;
            layoutParams.x = m562c(c0216o2.f766j) + (iIntValue - i7);
            layoutParams.y = m562c(f5) + (iIntValue2 - i7);
            return layoutParams;
        }
        boolean zEquals = str.equals("horizontal");
        int i8 = zEquals ? displayMetrics.widthPixels : displayMetrics.heightPixels;
        int iM6059p = AbstractC3457a.m6059p((int) ((i8 * c0216o2.f763g) / 100.0f), 1, i8);
        int iM562c3 = m562c(Math.max(f4, 2.0f));
        int iMax = Math.max(0, m562c(Math.max(0.0f, f)));
        if (z4) {
            iM562c3 = m562c(48.0f) + m562c(32.0f) + iM562c3 + iMax;
        }
        int i9 = zEquals ? iM6059p : iM562c3;
        if (zEquals) {
            iM6059p = iM562c3;
        }
        if (str.equals("radial")) {
            if ((r2 = str2.hashCode()) != 1733278101) {
            }
        } else if ((r2 = str.equals("horizontal"))) {
        }
        switch (str2.hashCode()) {
            case -1699597560:
                if (str2.equals("bottom_right")) {
                    i5 = 8388693;
                } else {
                    i5 = 49;
                }
                break;
            case -1580828439:
                if (str2.equals("bottom_center")) {
                    i5 = 81;
                } else {
                    i5 = 49;
                }
                break;
            case -1568783182:
                if (str2.equals("right_top")) {
                    i5 = 8388661;
                } else {
                    i5 = 49;
                }
                break;
            case -1514196637:
                if (str2.equals("left_bottom")) {
                    i5 = 8388691;
                } else {
                    i5 = 49;
                }
                break;
            case -1494981747:
                if (str2.equals("left_center")) {
                    i5 = 8388627;
                } else {
                    i5 = 49;
                }
                break;
            case -1113993601:
                str2.equals("top_center");
                i5 = 49;
                break;
            case -966253391:
                if (str2.equals("top_left")) {
                    i5 = 8388659;
                } else {
                    i5 = 49;
                }
                break;
            case -609197669:
                if (str2.equals("bottom_left")) {
                    i5 = 8388691;
                } else {
                    i5 = 49;
                }
                break;
            case 116576946:
                if (str2.equals("top_right")) {
                    i5 = 8388661;
                } else {
                    i5 = 49;
                }
                break;
            case 1699249582:
                if (str2.equals("right_bottom")) {
                    i5 = 8388693;
                } else {
                    i5 = 49;
                }
                break;
            case 1718464472:
                if (str2.equals("right_center")) {
                    i5 = 8388629;
                } else {
                    i5 = 49;
                }
                break;
            case 1718760733:
                if (str2.equals("left_top")) {
                    i5 = 8388659;
                } else {
                    i5 = 49;
                }
                break;
            default:
                i5 = 49;
                break;
        }
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i9, iM6059p, i4, 792, -3);
        layoutParams2.gravity = i5;
        layoutParams2.x = zEquals ? 0 : m562c(f5);
        layoutParams2.y = zEquals ? m562c(f5) : 0;
        return layoutParams2;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0299 A[EDGE_INSN: B:151:0x0299->B:153:0x02c0 BREAK  A[LOOP:3: B:99:0x01c4->B:218:0x01c4]] */
    /* JADX WARN: Code duplicated, block: B:152:0x029f  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a4  */
    /* JADX WARN: Instruction removed from duplicated block: B:152:0x029f, please report this as an issue */
    /* JADX INFO: renamed from: i */
    public final void m568i(StatusBarNotification statusBarNotification) {
        boolean z4;
        boolean z5;
        Integer numM1038f0;
        C0220P2 c0220p2;
        String str;
        C0220P2 c0220p3;
        int i4;
        Bundle bundle;
        if (!m566g(false)) {
            m561a(false);
            return;
        }
        String packageName = statusBarNotification.getPackageName();
        String packageName2 = this.f855a.getPackageName();
        AbstractC3284h.m5895b(packageName);
        String strM1022u0 = AbstractC0437g.m1022u0(packageName);
        AbstractC3284h.m5895b(packageName2);
        if (strM1022u0.equals(AbstractC0437g.m1022u0(packageName2)) || packageName.equals("android") || packageName.equals("com.android.systemui")) {
            String key = statusBarNotification.getKey();
            AbstractC3284h.m5897d(key, "getKey(...)");
            m569j(key);
            return;
        }
        Context context = this.f855a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
        Iterator it = AbstractC2348k.m4531m0(new String[]{"flutter.feature_config_status_progress_excluded_packages", "flutter.status_progress_excluded_packages"}).iterator();
        while (it.hasNext()) {
            Object obj = sharedPreferences.getAll().get((String) it.next());
            if (obj != null) {
                linkedHashSet.addAll(m560k(obj));
            }
        }
        Iterator it2 = AbstractC2348k.m4531m0(new String[]{"feature_config_status_progress_excluded_packages", "status_progress_excluded_packages"}).iterator();
        while (it2.hasNext()) {
            Object obj2 = sharedPreferences2.getAll().get((String) it2.next());
            if (obj2 != null) {
                linkedHashSet.addAll(m560k(obj2));
            }
        }
        if (!linkedHashSet.isEmpty()) {
            String strM1022u1 = AbstractC0437g.m1022u0(packageName);
            if (!linkedHashSet.isEmpty()) {
                for (String str2 : linkedHashSet) {
                    String strM1022u2 = AbstractC0437g.m1022u0(str2);
                    if (str2.equalsIgnoreCase(packageName) || strM1022u2.equalsIgnoreCase(strM1022u1) || str2.equalsIgnoreCase(strM1022u1) || strM1022u2.equalsIgnoreCase(packageName)) {
                        String key2 = statusBarNotification.getKey();
                        AbstractC3284h.m5897d(key2, "getKey(...)");
                        m569j(key2);
                        return;
                    }
                }
            }
        }
        Notification notification = statusBarNotification.getNotification();
        C2443b c2443b = new C2443b(10);
        Bundle bundle2 = notification.extras;
        if (bundle2 != null) {
            c2443b.add(bundle2);
        }
        Notification notification2 = notification.publicVersion;
        if (notification2 != null && (bundle = notification2.extras) != null) {
            c2443b.add(bundle);
        }
        C2443b c2443bM4577f = AbstractC2350m.m4577f(c2443b);
        if ((notification.flags & 512) != 0) {
            c0220p2 = null;
            break;
        }
        String channelId = notification.getChannelId();
        if (channelId == null) {
            channelId = "";
        }
        String lowerCase = channelId.toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        if (c2443bM4577f != null && c2443bM4577f.isEmpty()) {
            z4 = false;
            break;
        }
        ListIterator listIterator = c2443bM4577f.listIterator(0);
        while (true) {
            C1306x c1306x = (C1306x) listIterator;
            if (c1306x.hasNext()) {
                if (((Bundle) c1306x.next()).containsKey("Chrome.NotificationBundleIconIdExtra")) {
                    z4 = true;
                    break;
                }
            } else {
                z4 = false;
                break;
            }
        }
        boolean z6 = AbstractC0437g.m1009h0(lowerCase, "download", false) || AbstractC0437g.m1009h0(lowerCase, "upload", false) || AbstractC0437g.m1009h0(lowerCase, "transfer", false);
        boolean zM5894a = AbstractC3284h.m5894a(notification.category, "progress");
        if (AbstractC3284h.m5894a(statusBarNotification.getPackageName(), "com.android.chrome")) {
            z5 = true;
        } else {
            String packageName3 = statusBarNotification.getPackageName();
            AbstractC3284h.m5897d(packageName3, "getPackageName(...)");
            if (AbstractC0444n.m1036d0(packageName3, "com.chrome.", false)) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        boolean z7 = z5 && (statusBarNotification.isOngoing() || (notification.flags & 2) != 0) && (z6 || z4);
        ListIterator listIterator2 = c2443bM4577f.listIterator(0);
        while (true) {
            C1306x c1306x2 = (C1306x) listIterator2;
            if (c1306x2.hasNext()) {
                Bundle bundle3 = (Bundle) c1306x2.next();
                Object obj3 = bundle3.get("android.progressMax");
                Number number = obj3 instanceof Number ? (Number) obj3 : null;
                int iIntValue = number != null ? number.intValue() : 0;
                Object obj4 = bundle3.get("android.progress");
                Number number2 = obj4 instanceof Number ? (Number) obj4 : null;
                int iIntValue2 = number2 != null ? number2.intValue() : 0;
                boolean z8 = bundle3.getBoolean("android.progressIndeterminate", false);
                if (iIntValue > 0) {
                    c0220p3 = new C0220P2(iIntValue2, iIntValue, false);
                } else if (z8 && (zM5894a || z6 || z4)) {
                    c0220p3 = new C0220P2(iIntValue2, 0, true);
                }
                c0220p2 = c0220p3;
                break;
            }
            if (!z7 && !z6 && !zM5894a) {
                if (z7) {
                    Log.d("DroidLab.StatusProgress", "Ignored non-progress notification from " + statusBarNotification.getPackageName() + "; channel=" + channelId);
                    c0220p2 = null;
                    break;
                }
                c0220p2 = new C0220P2(0, 0, true);
                break;
            }
            ListIterator listIterator3 = c2443bM4577f.listIterator(0);
            while (true) {
                C1306x c1306x3 = (C1306x) listIterator3;
                if (!c1306x3.hasNext()) {
                    if (z7) {
                        Log.d("DroidLab.StatusProgress", "Ignored non-progress notification from " + statusBarNotification.getPackageName() + "; channel=" + channelId);
                        c0220p2 = null;
                        break;
                    }
                    c0220p2 = new C0220P2(0, 0, true);
                    break;
                }
                Bundle bundle4 = (Bundle) c1306x3.next();
                Iterator it3 = AbstractC2348k.m4531m0(new CharSequence[]{bundle4.getCharSequence("android.subText"), bundle4.getCharSequence("android.infoText")}).iterator();
                do {
                    if (!it3.hasNext()) {
                        numM1038f0 = null;
                        break;
                    }
                    CharSequence charSequence = (CharSequence) it3.next();
                    C0436f c0436f = f853r;
                    String string = charSequence != null ? charSequence.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    C0072s c0072sM1003a = C0436f.m1003a(c0436f, string);
                    numM1038f0 = (c0072sM1003a == null || (str = (String) AbstractC2349l.m4549U(1, c0072sM1003a.m160n())) == null) ? null : AbstractC0444n.m1038f0(str);
                } while (numM1038f0 == null);
                if (numM1038f0 != null) {
                    c0220p2 = new C0220P2(AbstractC3457a.m6059p(numM1038f0.intValue(), 0, 100), 100, false);
                    break;
                }
            }
        }
        if (c0220p2 == null) {
            String key3 = statusBarNotification.getKey();
            AbstractC3284h.m5897d(key3, "getKey(...)");
            m569j(key3);
            return;
        }
        if (!c0220p2.f788c && (i4 = c0220p2.f787b) > 0 && c0220p2.f786a >= i4 && this.f855a.getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_config_status_progress_hide_on_complete", false)) {
            synchronized (this.f857c) {
            }
            m575q();
            return;
        }
        String packageName4 = statusBarNotification.getPackageName();
        AbstractC3284h.m5897d(packageName4, "getPackageName(...)");
        int iM576r = m576r(packageName4);
        String key4 = statusBarNotification.getKey();
        AbstractC3284h.m5897d(key4, "getKey(...)");
        String packageName5 = statusBarNotification.getPackageName();
        AbstractC3284h.m5897d(packageName5, "getPackageName(...)");
        int i5 = c0220p2.f786a;
        int i6 = i5 < 0 ? 0 : i5;
        int i7 = c0220p2.f787b;
        C0224Q2 c0224q2 = new C0224Q2(i6, i7 < 0 ? 0 : i7, iM576r, key4, packageName5, c0220p2.f788c);
        synchronized (this.f857c) {
            this.f857c.put(statusBarNotification.getKey(), c0224q2);
        }
        m575q();
    }

    /* JADX INFO: renamed from: j */
    public final void m569j(String str) {
        synchronized (this.f857c) {
        }
        m575q();
    }

    /* JADX INFO: renamed from: l */
    public final void m570l() {
        if (m566g(true)) {
            RunnableC0095V runnableC0095V = this.f860f;
            if (runnableC0095V != null) {
                this.f856b.removeCallbacks(runnableC0095V);
            }
            String packageName = this.f855a.getPackageName();
            AbstractC3284h.m5897d(packageName, "getPackageName(...)");
            String packageName2 = this.f855a.getPackageName();
            AbstractC3284h.m5897d(packageName2, "getPackageName(...)");
            C0224Q2 c0224q2 = new C0224Q2(68, 100, m576r(packageName2), "__droidlab_preview__", packageName, false);
            synchronized (this.f857c) {
                this.f857c.put(c0224q2.f800a, c0224q2);
            }
            m575q();
            RunnableC0095V runnableC0095V2 = new RunnableC0095V(this, 16, c0224q2);
            this.f856b.postDelayed(runnableC0095V2, 3500L);
            this.f860f = runnableC0095V2;
        }
    }

    /* JADX INFO: renamed from: m */
    public final C0216O2 m571m() {
        Context context = this.f855a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
        String string = sharedPreferences.getString("flutter.feature_config_status_progress_mode", "downloads");
        if (string == null && (string = sharedPreferences2.getString("feature_config_status_progress_mode", "downloads")) == null) {
            string = "downloads";
        }
        String string2 = sharedPreferences.getString("flutter.feature_config_status_progress_style", "aurora_beam");
        if (string2 == null) {
            string2 = "aurora_beam";
        }
        String string3 = sharedPreferences.getString("flutter.feature_config_status_progress_theme", "aurora");
        if (string3 == null) {
            string3 = "aurora";
        }
        String string4 = sharedPreferences.getString("flutter.feature_config_status_progress_orientation", "horizontal");
        if (string4 == null) {
            string4 = "horizontal";
        }
        String string5 = sharedPreferences.getString("flutter.feature_config_status_progress_position", "top_center");
        if (string5 == null) {
            string5 = "top_center";
        }
        float fM6058o = AbstractC3457a.m6058o(sharedPreferences2.getFloat("feature_config_status_progress_thickness", 5.0f), 2.0f, 12.0f);
        float fM6058o2 = AbstractC3457a.m6058o(sharedPreferences2.getFloat("feature_config_status_progress_length", 100.0f), 25.0f, 100.0f);
        float fM6058o3 = AbstractC3457a.m6058o(sharedPreferences2.getFloat("feature_config_status_progress_radius", 22.0f), 10.0f, 36.0f);
        float fM6058o4 = AbstractC3457a.m6058o(sharedPreferences2.getFloat("feature_config_status_progress_edge_bias", 0.0f), 0.0f, 48.0f);
        float fM6058o5 = AbstractC3457a.m6058o(sharedPreferences2.getFloat("feature_config_status_progress_radial_x_offset", 0.0f), -150.0f, 150.0f);
        boolean z4 = sharedPreferences.getBoolean("flutter.feature_config_status_progress_show_percentage", false);
        boolean z5 = sharedPreferences.getBoolean("flutter.feature_config_status_progress_show_track", true);
        boolean z6 = sharedPreferences.getBoolean("flutter.feature_config_status_progress_use_app_color", false);
        String string6 = sharedPreferences.getString("flutter.feature_config_status_progress_percentage_position", "middle");
        return new C0216O2(string, string2, string3, string4, string5, fM6058o, fM6058o2, fM6058o3, fM6058o4, fM6058o5, z4, z5, z6, string6 != null ? string6 : "middle", AbstractC3457a.m6058o(sharedPreferences2.getFloat("feature_config_status_progress_percentage_edge_bias", 18.0f), 0.0f, 96.0f), sharedPreferences.getBoolean("flutter.feature_config_status_progress_hide_in_fullscreen", false), sharedPreferences.getBoolean("flutter.feature_config_status_progress_hide_on_complete", false));
    }

    /* JADX INFO: renamed from: n */
    public final void m572n() {
        m575q();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002a A[PHI: r3
      0x002a: PHI (r3v7 android.media.session.MediaController) = (r3v1 android.media.session.MediaController), (r3v11 android.media.session.MediaController) binds: [B:29:0x0052, B:14:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x002c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:54:0x004d A[SYNTHETIC] */
    /* JADX INFO: renamed from: o */
    public final void m573o(List list) {
        MediaController mediaController;
        Iterator it;
        Object next;
        PlaybackState playbackState;
        Object next2;
        C0227R2 c0227r2 = this.f869o;
        MediaController mediaController2 = null;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                PlaybackState playbackState2 = ((MediaController) next2).getPlaybackState();
                if (playbackState2 != null && playbackState2.getState() == 3) {
                    break;
                }
            }
            mediaController = (MediaController) next2;
            if (mediaController == null) {
                if (list != null) {
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        playbackState = ((MediaController) next).getPlaybackState();
                        if (playbackState == null && playbackState.getState() == 2) {
                            break;
                        }
                    }
                    mediaController = (MediaController) next;
                } else {
                    mediaController = null;
                }
                if (mediaController == null) {
                    mediaController2 = mediaController;
                } else if (list != null) {
                    mediaController2 = (MediaController) AbstractC2349l.m4548T(list);
                }
            } else {
                mediaController2 = mediaController;
            }
        } else {
            if (list != null) {
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        playbackState = ((MediaController) next).getPlaybackState();
                        if (playbackState == null) {
                        }
                    }
                }
                mediaController = (MediaController) next;
            } else {
                mediaController = null;
            }
            if (mediaController == null) {
                mediaController2 = mediaController;
            } else if (list != null) {
                mediaController2 = (MediaController) AbstractC2349l.m4548T(list);
            }
        }
        if (!AbstractC3284h.m5894a(mediaController2, this.f866l)) {
            try {
                MediaController mediaController3 = this.f866l;
                if (mediaController3 != null) {
                    mediaController3.unregisterCallback(c0227r2);
                }
            } catch (Exception unused) {
            }
            this.f866l = mediaController2;
            if (mediaController2 != null) {
                try {
                    mediaController2.registerCallback(c0227r2);
                } catch (Exception unused2) {
                }
            }
        }
        m579u();
    }

    /* JADX INFO: renamed from: p */
    public final void m574p() {
        ValueAnimator valueAnimator = this.f859e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f859e = null;
        C0228S c0228s = this.f858d;
        if (c0228s != null) {
            try {
                m565f().removeView(c0228s);
            } catch (Exception unused) {
            }
        }
        this.f858d = null;
    }

    /* JADX INFO: renamed from: q */
    public final void m575q() {
        this.f856b.post(new RunnableC0204L2(this, 1));
    }

    /* JADX INFO: renamed from: r */
    public final int m576r(String str) {
        int iRgb;
        int iIntValue;
        synchronized (this.f861g) {
            LinkedHashMap linkedHashMap = this.f861g;
            Object objValueOf = linkedHashMap.get(str);
            if (objValueOf == null) {
                try {
                    Drawable applicationIcon = this.f855a.getPackageManager().getApplicationIcon(str);
                    AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(48, 48, Bitmap.Config.ARGB_8888);
                    AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    applicationIcon.setBounds(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                    applicationIcon.draw(canvas);
                    iRgb = m559b(bitmapCreateBitmap);
                } catch (Exception unused) {
                    iRgb = Color.rgb(114, 241, 184);
                }
                objValueOf = Integer.valueOf(iRgb);
                linkedHashMap.put(str, objValueOf);
            }
            iIntValue = ((Number) objValueOf).intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: s */
    public final void m577s(C0228S c0228s) {
        ValueAnimator valueAnimator = this.f859e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1600L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C0348s(3, c0228s));
        valueAnimatorOfFloat.start();
        this.f859e = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: t */
    public final void m578t(Intent intent) {
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", 100);
        if (intExtra2 < 1) {
            intExtra2 = 1;
        }
        int iM6059p = intExtra >= 0 ? AbstractC3457a.m6059p((intExtra * 100) / intExtra2, 0, 100) : 0;
        C0224Q2 c0224q2 = this.f863i;
        Integer numValueOf = c0224q2 != null ? Integer.valueOf(c0224q2.f802c) : null;
        String packageName = this.f855a.getPackageName();
        AbstractC3284h.m5897d(packageName, "getPackageName(...)");
        this.f863i = new C0224Q2(iM6059p, 100, Color.rgb(114, 241, 184), "__droidlab_battery__", packageName, false);
        if (numValueOf != null && numValueOf.intValue() == iM6059p) {
            return;
        }
        m575q();
    }

    /* JADX INFO: renamed from: u */
    public final void m579u() {
        long jM6060q;
        MediaController mediaController = this.f866l;
        if (mediaController == null) {
            if (this.f867m != null) {
                this.f867m = null;
                m575q();
                return;
            }
            return;
        }
        PlaybackState playbackState = mediaController.getPlaybackState();
        MediaMetadata metadata = mediaController.getMetadata();
        Integer numValueOf = playbackState != null ? Integer.valueOf(playbackState.getState()) : null;
        boolean z4 = true;
        boolean z5 = numValueOf != null && numValueOf.intValue() == 3;
        boolean z6 = numValueOf != null && numValueOf.intValue() == 2;
        if (playbackState == null || !(z5 || z6)) {
            if (this.f867m != null) {
                this.f867m = null;
                m575q();
                return;
            }
            return;
        }
        long j4 = metadata != null ? metadata.getLong("android.media.metadata.DURATION") : -1L;
        if (j4 <= 0) {
            if (this.f867m != null) {
                this.f867m = null;
                m575q();
                return;
            }
            return;
        }
        long lastPositionUpdateTime = playbackState.getLastPositionUpdateTime();
        if (!z5 || lastPositionUpdateTime <= 0) {
            jM6060q = AbstractC3457a.m6060q(playbackState.getPosition(), 0L, j4);
        } else {
            jM6060q = AbstractC3457a.m6060q(playbackState.getPosition() + ((long) (playbackState.getPlaybackSpeed() * (SystemClock.elapsedRealtime() - lastPositionUpdateTime))), 0L, j4);
        }
        int iM6059p = AbstractC3457a.m6059p((int) ((jM6060q * ((long) 100)) / j4), 0, 100);
        String packageName = mediaController.getPackageName();
        if (packageName == null) {
            packageName = this.f855a.getPackageName();
        }
        String str = packageName;
        AbstractC3284h.m5895b(str);
        int iM576r = m576r(str);
        C0224Q2 c0224q2 = this.f867m;
        if (c0224q2 != null && c0224q2.f802c == iM6059p && AbstractC3284h.m5894a(c0224q2.f801b, str)) {
            z4 = false;
        }
        this.f867m = new C0224Q2(iM6059p, 100, iM576r, "__droidlab_playback__", str, false);
        if (z4) {
            m575q();
        }
    }
}
