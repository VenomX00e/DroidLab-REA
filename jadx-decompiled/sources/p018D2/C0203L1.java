package p018D2;

import android.animation.ValueAnimator;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import p005B.AbstractC0025a;
import p013C2.RunnableC0104c;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0443m;
import p024E3.AbstractC0444n;
import p146h2.C2148g;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2351n;
import p156j3.C2359v;
import p167m.C2528a;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3293q;
import p216w3.C3294r;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.L1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0203L1 {

    /* JADX INFO: renamed from: j */
    public static final C2148g f644j = new C2148g(10);

    /* JADX INFO: renamed from: k */
    public static volatile C0203L1 f645k;

    /* JADX INFO: renamed from: a */
    public final Context f646a;

    /* JADX INFO: renamed from: b */
    public final Handler f647b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f648c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public FrameLayout f649d;

    /* JADX INFO: renamed from: e */
    public C0195J1 f650e;

    /* JADX INFO: renamed from: f */
    public C0187H1 f651f;

    /* JADX INFO: renamed from: g */
    public boolean f652g;

    /* JADX INFO: renamed from: h */
    public ValueAnimator f653h;

    /* JADX INFO: renamed from: i */
    public ValueAnimator f654i;

    public C0203L1(Context context) {
        this.f646a = context;
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m489b(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                Bitmap bitmap = bitmapDrawable.getBitmap();
                AbstractC3284h.m5897d(bitmap, "getBitmap(...)");
                return bitmap;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth() > 0 ? drawable.getIntrinsicWidth() : 96, drawable.getIntrinsicHeight() > 0 ? drawable.getIntrinsicHeight() : 96, Bitmap.Config.ARGB_8888);
        AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m490k(String str) {
        if (AbstractC0437g.m1019r0(str)) {
            return true;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        String string = AbstractC0437g.m1008E0(lowerCase).toString();
        Pattern patternCompile = Pattern.compile("^\\d+\\s+(new\\s+)?(messages?|chats?|unread)$");
        AbstractC3284h.m5897d(patternCompile, "compile(...)");
        AbstractC3284h.m5898e(string, "input");
        return patternCompile.matcher(string).matches() || AbstractC0437g.m1009h0(string, "new message", false) || AbstractC0437g.m1009h0(string, "unread message", false) || string.endsWith("new messages") || string.endsWith("unread");
    }

    /* JADX INFO: renamed from: l */
    public static Set m491l(Object obj) {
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
                    Log.e("DroidLab:NotifTicker", "Failed to deserialize base64 list, falling back to string split", e2);
                }
                Log.e("DroidLab:NotifTicker", "Failed to deserialize base64 list, falling back to string split", e2);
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

    /* JADX INFO: renamed from: q */
    public static void m492q(C0203L1 c0203l1) {
        FrameLayout frameLayout = c0203l1.f649d;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            ValueAnimator valueAnimator = c0203l1.f654i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = c0203l1.f653h;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            boolean zM5894a = AbstractC3284h.m5894a(c0203l1.m496e(), "bottom");
            float f = c0203l1.f646a.getResources().getDisplayMetrics().density * 130.0f;
            if (!zM5894a) {
                f = -f;
            }
            float f4 = f;
            float translationY = frameLayout.getTranslationY();
            float alpha = frameLayout.getAlpha();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(240L);
            valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator(1.8f));
            valueAnimatorOfFloat.addUpdateListener(new C0179F1(frameLayout, translationY, f4, alpha, 0));
            valueAnimatorOfFloat.addListener(new C0199K1(frameLayout, c0203l1, 0));
            valueAnimatorOfFloat.start();
            c0203l1.f653h = valueAnimatorOfFloat;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m493a(boolean z4) {
        if (z4 && this.f652g) {
            return;
        }
        this.f647b.removeCallbacksAndMessages(null);
        ValueAnimator valueAnimator = this.f654i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f653h;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.f648c.clear();
        FrameLayout frameLayout = this.f649d;
        if (frameLayout != null) {
            try {
                m501j().removeViewImmediate(frameLayout);
            } catch (Exception e2) {
                AbstractC0025a.m53o("Error removing overlay container: ", e2.getMessage(), "DroidLab:NotifTicker");
            }
        }
        this.f649d = null;
        this.f650e = null;
        this.f651f = null;
        this.f652g = false;
    }

    /* JADX INFO: renamed from: c */
    public final SharedPreferences m494c() {
        SharedPreferences sharedPreferences = this.f646a.getSharedPreferences("FlutterSharedPreferences", 0);
        AbstractC3284h.m5897d(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: d */
    public final SharedPreferences m495d() {
        SharedPreferences sharedPreferences = this.f646a.getSharedPreferences("droidlab_prefs", 0);
        AbstractC3284h.m5897d(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: e */
    public final String m496e() {
        return m500i("notification_ticker_position", "top");
    }

    /* JADX INFO: renamed from: f */
    public final boolean m497f(String str, boolean z4) {
        LinkedHashMap linkedHashMap = this.f648c;
        Object obj = linkedHashMap.get(str);
        if (obj == null && (obj = linkedHashMap.get("flutter.".concat(str))) == null) {
            obj = linkedHashMap.get("feature_config_".concat(str));
        }
        if (obj == null) {
            Object obj2 = m494c().getAll().get("flutter.".concat(str));
            if (obj2 != null || (obj2 = m494c().getAll().get(str)) != null || (obj2 = m494c().getAll().get("flutter.feature_config_".concat(str))) != null || (obj2 = m495d().getAll().get("feature_config_".concat(str))) != null || (obj2 = m495d().getAll().get(str)) != null) {
                if (obj2 instanceof Boolean) {
                    return ((Boolean) obj2).booleanValue();
                }
                if (obj2 instanceof String) {
                    return ((String) obj2).equalsIgnoreCase("true");
                }
                if (obj2 instanceof Number) {
                    return ((Number) obj2).intValue() != 0;
                }
            }
        } else {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if (obj instanceof String) {
                return ((String) obj).equalsIgnoreCase("true");
            }
            if (obj instanceof Number) {
                return ((Number) obj).intValue() != 0;
            }
        }
        return z4;
    }

    /* JADX INFO: renamed from: g */
    public final float m498g(String str, float f) {
        Float fM1030X;
        Float fM1030X2;
        LinkedHashMap linkedHashMap = this.f648c;
        Object obj = linkedHashMap.get(str);
        if (obj == null && (obj = linkedHashMap.get("flutter.".concat(str))) == null) {
            obj = linkedHashMap.get("feature_config_".concat(str));
        }
        if (obj == null) {
            Object obj2 = m494c().getAll().get("flutter.".concat(str));
            if (obj2 != null || (obj2 = m494c().getAll().get(str)) != null || (obj2 = m494c().getAll().get("flutter.feature_config_".concat(str))) != null) {
                if (obj2 instanceof Number) {
                    return ((Number) obj2).floatValue();
                }
                if ((obj2 instanceof String) && (fM1030X = AbstractC0443m.m1030X((String) obj2)) != null) {
                    return fM1030X.floatValue();
                }
            }
        } else {
            if (obj instanceof Number) {
                return ((Number) obj).floatValue();
            }
            if ((obj instanceof String) && (fM1030X2 = AbstractC0443m.m1030X((String) obj)) != null) {
                return fM1030X2.floatValue();
            }
        }
        return f;
    }

    /* JADX INFO: renamed from: h */
    public final int m499h(int i4, String str) {
        Integer numM1038f0;
        Integer numM1038f1;
        LinkedHashMap linkedHashMap = this.f648c;
        Object obj = linkedHashMap.get(str);
        if (obj == null && (obj = linkedHashMap.get("flutter.".concat(str))) == null) {
            obj = linkedHashMap.get("feature_config_".concat(str));
        }
        if (obj != null) {
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
            return (!(obj instanceof String) || (numM1038f1 = AbstractC0444n.m1038f0((String) obj)) == null) ? i4 : numM1038f1.intValue();
        }
        Object obj2 = m494c().getAll().get("flutter.".concat(str));
        if (obj2 == null && (obj2 = m494c().getAll().get(str)) == null && (obj2 = m494c().getAll().get("flutter.feature_config_".concat(str))) == null) {
            return i4;
        }
        if (obj2 instanceof Number) {
            return ((Number) obj2).intValue();
        }
        return (!(obj2 instanceof String) || (numM1038f0 = AbstractC0444n.m1038f0((String) obj2)) == null) ? i4 : numM1038f0.intValue();
    }

    /* JADX INFO: renamed from: i */
    public final String m500i(String str, String str2) {
        LinkedHashMap linkedHashMap = this.f648c;
        Object obj = linkedHashMap.get(str);
        if (obj == null && (obj = linkedHashMap.get("flutter.".concat(str))) == null) {
            obj = linkedHashMap.get("feature_config_".concat(str));
        }
        if (obj != null) {
            return obj.toString();
        }
        Object obj2 = m494c().getAll().get("flutter.".concat(str));
        return (obj2 == null && (obj2 = m494c().getAll().get(str)) == null && (obj2 = m494c().getAll().get("flutter.feature_config_".concat(str))) == null) ? str2 : obj2.toString();
    }

    /* JADX INFO: renamed from: j */
    public final WindowManager m501j() {
        Context context = TapAccessibilityService.f6868F;
        if (context == null) {
            context = this.f646a;
        }
        Object systemService = context.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        return (WindowManager) systemService;
    }

    /* JADX INFO: renamed from: m */
    public final void m502m() {
        m504o(true, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m503n(Map map) {
        if (map != null) {
            this.f648c.putAll(map);
        }
        this.f647b.post(new RunnableC0104c(8, this));
    }

    /* JADX INFO: renamed from: o */
    public final void m504o(boolean z4, Map map) {
        Bitmap bitmapCreateBitmap;
        Context context = this.f646a;
        if (map != null) {
            this.f648c.putAll(map);
        }
        if (!z4) {
            m492q(this);
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
            Drawable applicationIcon = context.getPackageManager().getApplicationIcon(applicationInfo);
            AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
            bitmapCreateBitmap = m489b(applicationIcon);
        } catch (Exception unused) {
            bitmapCreateBitmap = Bitmap.createBitmap(64, 64, Bitmap.Config.ARGB_8888);
            AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint(1);
            paint.setColor(-5388545);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            float f = 64 / 2.0f;
            canvas.drawCircle(f, f, f, paint);
            Paint paint2 = new Paint(1);
            paint2.setColor(-15723752);
            paint2.setStyle(style);
            canvas.drawRoundRect(new RectF(16.0f, 16.0f, 48.0f, 44.0f), 6.0f, 6.0f, paint2);
            Path path = new Path();
            path.moveTo(22.0f, 44.0f);
            path.lineTo(22.0f, 52.0f);
            path.lineTo(30.0f, 44.0f);
            path.close();
            canvas.drawPath(path, paint2);
        }
        m505p(new C0187H1("preview_ticker", "com.lightsourcelabs.droidlab", "DroidLab", "Sarah Jenkins", "Hey! The Q3 UI presentation is ready for your review. Let me know what you think of the new styles!", bitmapCreateBitmap, -5388545, null, true));
    }

    /* JADX INFO: renamed from: p */
    public final void m505p(C0187H1 c0187h1) {
        C0195J1 c0195j1;
        ValueAnimator valueAnimator = this.f653h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f654i;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.f651f = c0187h1;
        this.f652g = c0187h1.f557i;
        FrameLayout frameLayout = this.f649d;
        Context context = this.f646a;
        if (frameLayout == null) {
            try {
                final FrameLayout frameLayout2 = new FrameLayout(context);
                C0195J1 c0195j2 = new C0195J1(context);
                final C3292p c3292p = new C3292p();
                final C3292p c3292p2 = new C3292p();
                final C3294r c3294r = new C3294r();
                final C3291o c3291o = new C3291o();
                final C3293q c3293q = new C3293q();
                frameLayout2.setOnTouchListener(new View.OnTouchListener() { // from class: D2.G1
                    /* JADX WARN: Code duplicated, block: B:170:0x0322  */
                    /* JADX WARN: Code duplicated, block: B:172:0x0328  */
                    /* JADX WARN: Code duplicated, block: B:173:0x032a  */
                    /* JADX WARN: Code duplicated, block: B:177:0x0338 A[Catch: Exception -> 0x0348, TRY_LEAVE, TryCatch #2 {Exception -> 0x0348, blocks: (B:175:0x032e, B:177:0x0338), top: B:202:0x032e }] */
                    /* JADX WARN: Code duplicated, block: B:202:0x032e A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        ValueAnimator valueAnimator3;
                        ValueAnimator valueAnimator4;
                        ValueAnimator valueAnimator5;
                        boolean z4;
                        Bundle bundle;
                        boolean z5;
                        Intent launchIntentForPackage;
                        ValueAnimator valueAnimator6;
                        ValueAnimator valueAnimator7;
                        ValueAnimator valueAnimator8;
                        C0203L1 c0203l1 = this.f527i;
                        String strM496e = c0203l1.m496e();
                        Context context2 = c0203l1.f646a;
                        boolean zM5894a = AbstractC3284h.m5894a(strM496e, "bottom");
                        int actionMasked = motionEvent.getActionMasked();
                        C3292p c3292p3 = c3292p;
                        C3292p c3292p4 = c3292p2;
                        C3294r c3294r2 = c3294r;
                        C3291o c3291o2 = c3291o;
                        C3293q c3293q2 = c3293q;
                        if (actionMasked != 0) {
                            FrameLayout frameLayout3 = frameLayout2;
                            if (actionMasked == 1) {
                                float rawY = motionEvent.getRawY() - c3292p3.f11161i;
                                float rawX = motionEvent.getRawX() - c3292p4.f11161i;
                                float fAbs = Math.abs(rawX);
                                float fAbs2 = Math.abs(rawY);
                                long jCurrentTimeMillis = System.currentTimeMillis() - c3294r2.f11163i;
                                int i4 = c3293q2.f11162i;
                                boolean z6 = (i4 == 2 && fAbs > 25.0f) || (!c3291o2.f11160i && fAbs > 25.0f && fAbs > fAbs2 && jCurrentTimeMillis < 600);
                                boolean z7 = !zM5894a ? rawY >= -20.0f : rawY <= 20.0f;
                                boolean z8 = (i4 == 1 && z7) || (!c3291o2.f11160i && z7 && fAbs2 > fAbs && jCurrentTimeMillis < 600);
                                if (z6) {
                                    if (c0203l1.m497f("notification_ticker_swipe_horizontal_to_dismiss", true)) {
                                        boolean z9 = rawX > 0.0f;
                                        FrameLayout frameLayout4 = c0203l1.f649d;
                                        if (frameLayout4 != null && frameLayout4.getVisibility() == 0) {
                                            ValueAnimator valueAnimator9 = c0203l1.f654i;
                                            if (valueAnimator9 != null) {
                                                valueAnimator9.cancel();
                                            }
                                            ValueAnimator valueAnimator10 = c0203l1.f653h;
                                            if (valueAnimator10 != null) {
                                                valueAnimator10.cancel();
                                            }
                                            float f = context2.getResources().getDisplayMetrics().widthPixels;
                                            float fMax = Math.max(f, frameLayout4.getWidth() > 0 ? frameLayout4.getWidth() : f);
                                            float translationX = frameLayout4.getTranslationX();
                                            float f4 = z9 ? fMax + translationX : translationX - fMax;
                                            float alpha = frameLayout4.getAlpha();
                                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                            valueAnimatorOfFloat.setDuration(240L);
                                            valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator(1.8f));
                                            valueAnimatorOfFloat.addUpdateListener(new C0179F1(frameLayout4, translationX, f4, alpha, 1));
                                            valueAnimatorOfFloat.addListener(new C0199K1(frameLayout4, c0203l1, 1));
                                            valueAnimatorOfFloat.start();
                                            c0203l1.f653h = valueAnimatorOfFloat;
                                            return true;
                                        }
                                    } else {
                                        frameLayout3.animate().translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(160L).start();
                                        C0195J1 c0195j3 = c0203l1.f650e;
                                        if (c0195j3 != null && (valueAnimator7 = c0195j3.f584A) != null) {
                                            valueAnimator7.resume();
                                            return true;
                                        }
                                    }
                                } else if (z8) {
                                    if (c0203l1.m497f("notification_ticker_swipe_to_dismiss", true)) {
                                        C0203L1.m492q(c0203l1);
                                        return true;
                                    }
                                    frameLayout3.animate().translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(160L).start();
                                    C0195J1 c0195j4 = c0203l1.f650e;
                                    if (c0195j4 != null && (valueAnimator6 = c0195j4.f584A) != null) {
                                        valueAnimator6.resume();
                                        return true;
                                    }
                                } else if (c3291o2.f11160i || fAbs >= 25.0f || fAbs2 >= 25.0f || jCurrentTimeMillis >= 600) {
                                    frameLayout3.animate().translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(160L).start();
                                    C0195J1 c0195j5 = c0203l1.f650e;
                                    if (c0195j5 != null && (valueAnimator4 = c0195j5.f584A) != null) {
                                        valueAnimator4.resume();
                                        return true;
                                    }
                                } else {
                                    if (c0203l1.m497f("notification_ticker_tap_to_open", true)) {
                                        C0187H1 c0187h2 = c0203l1.f651f;
                                        if (c0187h2 != null) {
                                            PendingIntent pendingIntent = c0187h2.f556h;
                                            String str = c0187h2.f550b;
                                            if (!c0187h2.f557i) {
                                                if (pendingIntent != null) {
                                                    try {
                                                        if (Build.VERSION.SDK_INT >= 34) {
                                                            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                                                            try {
                                                                ActivityOptions.class.getMethod("setPendingIntentBackgroundActivityStartMode", Integer.TYPE).invoke(activityOptionsMakeBasic, 1);
                                                            } catch (Exception e2) {
                                                                Log.d("DroidLab:NotifTicker", "setPendingIntentBackgroundActivityStartMode error: " + e2.getMessage());
                                                            }
                                                            bundle = activityOptionsMakeBasic.toBundle();
                                                        } else {
                                                            bundle = ActivityOptions.makeBasic().toBundle();
                                                        }
                                                        Bundle bundle2 = bundle;
                                                        if (bundle2 != null) {
                                                            c0187h2.f556h.send(context2, 0, null, null, null, null, bundle2);
                                                        } else {
                                                            pendingIntent.send();
                                                        }
                                                        try {
                                                            Log.d("DroidLab:NotifTicker", "Successfully sent PendingIntent for ".concat(str));
                                                            z4 = true;
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            z4 = true;
                                                            Log.w("DroidLab:NotifTicker", "Failed sending contentIntent for " + str + ": " + e.getMessage());
                                                        }
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        z4 = false;
                                                        Log.w("DroidLab:NotifTicker", "Failed sending contentIntent for " + str + ": " + e.getMessage());
                                                        if (!z4) {
                                                            if (str.length() > 0) {
                                                                z5 = true;
                                                            } else {
                                                                z5 = false;
                                                            }
                                                            if (z5) {
                                                                try {
                                                                    launchIntentForPackage = context2.getPackageManager().getLaunchIntentForPackage(str);
                                                                    if (launchIntentForPackage != null) {
                                                                        launchIntentForPackage.addFlags(270532608);
                                                                        context2.startActivity(launchIntentForPackage);
                                                                        Log.d("DroidLab:NotifTicker", "Launched app via package launcher intent for ".concat(str));
                                                                    }
                                                                } catch (Exception e6) {
                                                                    AbstractC0025a.m53o("Failed launching app by package: ", e6.getMessage(), "DroidLab:NotifTicker");
                                                                }
                                                            }
                                                        }
                                                        C0203L1.m492q(c0203l1);
                                                        return true;
                                                    }
                                                } else {
                                                    z4 = false;
                                                }
                                                if (!z4) {
                                                    if (str.length() > 0) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    if (z5) {
                                                        launchIntentForPackage = context2.getPackageManager().getLaunchIntentForPackage(str);
                                                        if (launchIntentForPackage != null) {
                                                            launchIntentForPackage.addFlags(270532608);
                                                            context2.startActivity(launchIntentForPackage);
                                                            Log.d("DroidLab:NotifTicker", "Launched app via package launcher intent for ".concat(str));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C0203L1.m492q(c0203l1);
                                        return true;
                                    }
                                    frameLayout3.animate().translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(160L).start();
                                    C0195J1 c0195j6 = c0203l1.f650e;
                                    if (c0195j6 != null && (valueAnimator5 = c0195j6.f584A) != null) {
                                        valueAnimator5.resume();
                                        return true;
                                    }
                                }
                            } else if (actionMasked == 2) {
                                float rawY2 = motionEvent.getRawY() - c3292p3.f11161i;
                                float rawX2 = motionEvent.getRawX() - c3292p4.f11161i;
                                float fAbs3 = Math.abs(rawX2);
                                float fAbs4 = Math.abs(rawY2);
                                if (!c3291o2.f11160i) {
                                    if (fAbs3 > fAbs4 && fAbs3 > 10.0f) {
                                        c3291o2.f11160i = true;
                                        c3293q2.f11162i = 2;
                                    } else if (fAbs4 >= fAbs3 && fAbs4 > 8.0f && ((!zM5894a && rawY2 < -4.0f) || (zM5894a && rawY2 > 4.0f))) {
                                        c3291o2.f11160i = true;
                                        c3293q2.f11162i = 1;
                                    }
                                }
                                if (c3291o2.f11160i) {
                                    int i5 = c3293q2.f11162i;
                                    if (i5 == 2) {
                                        frameLayout3.setTranslationX(rawX2);
                                        frameLayout3.setTranslationY(0.0f);
                                        frameLayout3.setAlpha(AbstractC3457a.m6058o(1.0f - (AbstractC3457a.m6058o(fAbs3 / (context2.getResources().getDisplayMetrics().widthPixels * 0.5f), 0.0f, 1.0f) * 0.6f), 0.2f, 1.0f));
                                        return true;
                                    }
                                    if (i5 != 1) {
                                        return true;
                                    }
                                    frameLayout3.setTranslationY(rawY2);
                                    frameLayout3.setTranslationX(0.0f);
                                    frameLayout3.setAlpha(AbstractC3457a.m6058o(1.0f - (AbstractC3457a.m6058o(fAbs4 / (context2.getResources().getDisplayMetrics().density * 120.0f), 0.0f, 1.0f) * 0.6f), 0.2f, 1.0f));
                                    return true;
                                }
                            } else {
                                if (actionMasked != 3) {
                                    return false;
                                }
                                frameLayout3.animate().translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(160L).start();
                                C0195J1 c0195j7 = c0203l1.f650e;
                                if (c0195j7 != null && (valueAnimator8 = c0195j7.f584A) != null) {
                                    valueAnimator8.resume();
                                    return true;
                                }
                            }
                        } else {
                            c3292p3.f11161i = motionEvent.getRawY();
                            c3292p4.f11161i = motionEvent.getRawX();
                            c3294r2.f11163i = System.currentTimeMillis();
                            c3291o2.f11160i = false;
                            c3293q2.f11162i = 0;
                            C0195J1 c0195j8 = c0203l1.f650e;
                            if (c0195j8 != null && (valueAnimator3 = c0195j8.f584A) != null) {
                                valueAnimator3.pause();
                                return true;
                            }
                        }
                        return true;
                    }
                });
                int i4 = (AbstractC3284h.m5894a(m496e(), "bottom") ? 80 : 48) | 1;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = i4;
                frameLayout2.addView(c0195j2, layoutParams);
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-1, -2, 2038, 776, -3);
                layoutParams2.gravity = i4;
                layoutParams2.y = 0;
                m501j().addView(frameLayout2, layoutParams2);
                this.f649d = frameLayout2;
                this.f650e = c0195j2;
            } catch (Exception e2) {
                AbstractC0025a.m54p("Failed to create ticker overlay window: ", e2.getMessage(), "DroidLab:NotifTicker", e2);
            }
        }
        FrameLayout frameLayout3 = this.f649d;
        if (frameLayout3 == null || (c0195j1 = this.f650e) == null) {
            return;
        }
        m506r();
        c0195j1.m473a(c0187h1, m500i("notification_ticker_style", "material_ambient"), m500i("notification_ticker_bg_mode", "solid"), m500i("notification_ticker_solid_bg_color", "midnight_black"), AbstractC3457a.m6058o(m498g("notification_ticker_container_width", 0.7f), 0.55f, 1.0f), AbstractC3457a.m6058o(m498g("notification_ticker_speed", 1.0f), 0.3f, 2.5f), AbstractC3457a.m6059p(m499h(1, "notification_ticker_loops"), 1, 3), m500i("notification_ticker_privacy_mode", "full"), m497f("notification_ticker_show_app_icon", true), m500i("notification_ticker_color_mode", "ice_blue"), m499h(-5388545, "notification_ticker_custom_color"), AbstractC3457a.m6058o(m498g("notification_ticker_font_size", 12.0f), 10.0f, 18.0f), AbstractC3457a.m6058o(m498g("notification_ticker_position_offset", 32.0f), 0.0f, 48.0f), m496e(), this.f652g, new C0175E1(this, 0));
        frameLayout3.setVisibility(0);
        boolean zM5894a = AbstractC3284h.m5894a(m496e(), "bottom");
        float f = context.getResources().getDisplayMetrics().density * 120.0f;
        if (!zM5894a) {
            f = -f;
        }
        frameLayout3.setTranslationY(f);
        frameLayout3.setTranslationX(0.0f);
        frameLayout3.setAlpha(0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(340L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.8f));
        valueAnimatorOfFloat.addUpdateListener(new C0352t(frameLayout3, f, 4));
        valueAnimatorOfFloat.addListener(new C0320m(frameLayout3, 6, c0195j1));
        valueAnimatorOfFloat.start();
        this.f654i = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: r */
    public final void m506r() {
        C0195J1 c0195j1;
        FrameLayout frameLayout = this.f649d;
        if (frameLayout == null || (c0195j1 = this.f650e) == null) {
            return;
        }
        int i4 = (AbstractC3284h.m5894a(m496e(), "bottom") ? 80 : 48) | 1;
        ViewGroup.LayoutParams layoutParams = c0195j1.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.gravity != i4) {
            layoutParams2.gravity = i4;
            c0195j1.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
        WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
        if (layoutParams4 == null || layoutParams4.gravity == i4) {
            return;
        }
        layoutParams4.gravity = i4;
        try {
            m501j().updateViewLayout(frameLayout, layoutParams4);
        } catch (Exception e2) {
            AbstractC0025a.m53o("Failed to update overlay gravity: ", e2.getMessage(), "DroidLab:NotifTicker");
        }
    }
}
