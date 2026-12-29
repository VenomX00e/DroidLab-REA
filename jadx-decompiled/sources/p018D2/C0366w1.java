package p018D2;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p005B.AbstractC0025a;
import p013C2.AbstractC0100a;
import p013C2.C0112g;
import p013C2.ViewOnClickListenerC0118j;
import p152i3.C2239f;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2351n;
import p156j3.AbstractC2355r;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.w1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0366w1 extends FrameLayout {

    /* JADX INFO: renamed from: i */
    public final HashMap f1827i;

    /* JADX INFO: renamed from: j */
    public final long f1828j;

    /* JADX INFO: renamed from: k */
    public final HashMap f1829k;

    /* JADX INFO: renamed from: l */
    public final HashMap f1830l;

    /* JADX INFO: renamed from: m */
    public final HashMap f1831m;

    /* JADX INFO: renamed from: n */
    public int f1832n;

    /* JADX INFO: renamed from: o */
    public boolean f1833o;

    /* JADX INFO: renamed from: p */
    public long f1834p;

    /* JADX INFO: renamed from: q */
    public long f1835q;

    /* JADX INFO: renamed from: r */
    public final Paint f1836r;

    /* JADX INFO: renamed from: s */
    public final Paint f1837s;

    public C0366w1(Context context) {
        super(context);
        this.f1827i = new HashMap();
        this.f1828j = 500L;
        this.f1829k = new HashMap();
        this.f1830l = new HashMap();
        this.f1831m = new HashMap();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint.setColor(Color.parseColor("#FF6D00"));
        this.f1836r = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
        paint2.setColor(-1);
        this.f1837s = paint2;
        setWillNotDraw(false);
        setBackgroundColor(Color.parseColor("#660A0C0E"));
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(m860c(24.0f));
        gradientDrawable.setColor(Color.parseColor("#4D12131A"));
        gradientDrawable.setStroke(m860c(1.5f), Color.parseColor("#4DFFFFFF"));
        frameLayout.setBackground(gradientDrawable);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m860c(120.0f), m860c(48.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = m860c(80.0f);
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setClickable(true);
        frameLayout.setFocusable(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(context);
        textView.setText("✕");
        textView.setTextColor(-1);
        textView.setTextSize(14.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        linearLayout.addView(textView);
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(m860c(8.0f), -1));
        linearLayout.addView(view);
        TextView textView2 = new TextView(context);
        textView2.setText("Close");
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setGravity(17);
        linearLayout.addView(textView2);
        frameLayout.addView(linearLayout);
        frameLayout.setOnClickListener(new ViewOnClickListenerC0118j(1));
        addView(frameLayout);
    }

    /* JADX INFO: renamed from: b */
    public static float m858b(PointF pointF, PointF pointF2) {
        float f = pointF.x - pointF2.x;
        float f4 = pointF.y - pointF2.y;
        return (float) Math.sqrt((f4 * f4) + (f * f));
    }

    /* JADX INFO: renamed from: a */
    public final void m859a(int i4, boolean z4) {
        SharedPreferences sharedPreferences = getContext().getSharedPreferences("droidlab_prefs", 0);
        String str = z4 ? "pinch_in" : "pinch_out";
        String string = sharedPreferences.getString("feature_config_multi_finger_swipe_" + i4 + "_on_" + str, "NONE");
        if (string == null) {
            string = "NONE";
        }
        Log.d("DroidLab.MultiFinger", "Triggering " + i4 + "-finger " + str + " (action: " + string + ")");
        if (string.equals("NONE")) {
            this.f1833o = true;
            AbstractC0370x1.m867a();
            return;
        }
        this.f1833o = true;
        m862e();
        String string2 = sharedPreferences.getString("feature_config_multi_finger_swipe_" + i4 + "_on_" + str + "_extra", null);
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService != null) {
            gestureDetectionService.m4095E("multi_finger_swipe", string, string2);
        } else {
            Context context = getContext();
            AbstractC3284h.m5897d(context, "getContext(...)");
            new C0112g(context).m300j(string, string2, false);
        }
        AbstractC0370x1.m867a();
    }

    /* JADX INFO: renamed from: c */
    public final int m860c(float f) {
        return (int) TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: d */
    public final EnumC0358u1 m861d(ArrayList arrayList, int i4, boolean z4) {
        float f;
        float f4;
        float f5;
        arrayList = arrayList;
        int size = arrayList.size();
        EnumC0358u1 enumC0358u1 = EnumC0358u1.f1796k;
        if (size < 2) {
            return enumC0358u1;
        }
        int size2 = arrayList.size();
        ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(arrayList));
        int size3 = arrayList.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj = arrayList.get(i5);
            i5++;
            arrayList2.add(Float.valueOf(((PointF) ((C2239f) obj).f7683i).x));
        }
        float fM4542N = (float) AbstractC2349l.m4542N(arrayList2);
        ArrayList arrayList3 = new ArrayList(AbstractC2351n.m4598J(arrayList));
        int size4 = arrayList.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj2 = arrayList.get(i6);
            i6++;
            arrayList3.add(Float.valueOf(((PointF) ((C2239f) obj2).f7683i).y));
        }
        float fM4542N2 = (float) AbstractC2349l.m4542N(arrayList3);
        ArrayList arrayList4 = new ArrayList(AbstractC2351n.m4598J(arrayList));
        int size5 = arrayList.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj3 = arrayList.get(i7);
            i7++;
            arrayList4.add(Float.valueOf(((PointF) ((C2239f) obj3).f7684j).x));
        }
        float fM4542N3 = (float) AbstractC2349l.m4542N(arrayList4);
        ArrayList arrayList5 = new ArrayList(AbstractC2351n.m4598J(arrayList));
        int size6 = arrayList.size();
        int i8 = 0;
        while (i8 < size6) {
            Object obj4 = arrayList.get(i8);
            i8++;
            arrayList5.add(Float.valueOf(((PointF) ((C2239f) obj4).f7684j).y));
        }
        float fM4542N4 = (float) AbstractC2349l.m4542N(arrayList5);
        PointF pointF = new PointF(fM4542N, fM4542N2);
        PointF pointF2 = new PointF(fM4542N3, fM4542N4);
        float fM858b = m858b(pointF, pointF2);
        ArrayList arrayList6 = new ArrayList(AbstractC2351n.m4598J(arrayList));
        int size7 = arrayList.size();
        int i9 = 0;
        while (i9 < size7) {
            Object obj5 = arrayList.get(i9);
            i9++;
            arrayList6.add(Float.valueOf(m858b((PointF) ((C2239f) obj5).f7683i, pointF)));
        }
        ArrayList arrayList7 = new ArrayList(AbstractC2351n.m4598J(arrayList));
        int size8 = arrayList.size();
        int i10 = 0;
        while (i10 < size8) {
            Object obj6 = arrayList.get(i10);
            i10++;
            arrayList7.add(Float.valueOf(m858b((PointF) ((C2239f) obj6).f7684j, pointF2)));
        }
        float fM4542N5 = (float) AbstractC2349l.m4542N(arrayList6);
        float fM4542N6 = fM4542N5 > 0.001f ? ((float) AbstractC2349l.m4542N(arrayList7)) / fM4542N5 : 1.0f;
        int iM860c = m860c(8.0f);
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        float f6 = 0.0f;
        float f7 = 0.0f;
        while (i14 < size2) {
            int i15 = i14 + 1;
            int i16 = i15;
            while (i16 < size2) {
                EnumC0358u1 enumC0358u2 = enumC0358u1;
                float fM858b2 = m858b((PointF) ((C2239f) arrayList.get(i14)).f7683i, (PointF) ((C2239f) arrayList.get(i16)).f7683i);
                float fM858b3 = m858b((PointF) ((C2239f) arrayList.get(i14)).f7684j, (PointF) ((C2239f) arrayList.get(i16)).f7684j);
                float f8 = fM858b3 - fM858b2;
                f7 += fM858b2;
                f6 += fM858b3;
                i11++;
                if (f8 < (-iM860c)) {
                    i12++;
                } else if (f8 > iM860c) {
                    i13++;
                }
                i16++;
                enumC0358u1 = enumC0358u2;
            }
            i14 = i15;
        }
        EnumC0358u1 enumC0358u3 = enumC0358u1;
        float f9 = i11 > 0 ? (f6 - f7) / i11 : 0.0f;
        int iM860c2 = m860c(6.0f);
        int size9 = arrayList.size();
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < size9) {
            i17++;
            C2239f c2239f = (C2239f) arrayList.get(i17);
            size9 = size9;
            PointF pointF3 = (PointF) c2239f.f7683i;
            PointF pointF4 = (PointF) c2239f.f7684j;
            float f10 = pointF3.x - pointF.x;
            float f11 = pointF3.y - pointF.y;
            i13 = i13;
            int i20 = i19;
            float fSqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10));
            float f12 = pointF4.x - pointF3.x;
            float f13 = pointF4.y - pointF3.y;
            if (fSqrt > 0.001f) {
                f5 = ((f13 * f11) + (f12 * f10)) / fSqrt;
            } else {
                f5 = 0.0f;
            }
            if (f5 < (-iM860c2)) {
                i18++;
            } else if (f5 > iM860c2) {
                i19 = i20 + 1;
            }
            i19 = i20;
        }
        Log.d("DroidLab.MultiFinger", "Pinch check: fingers=" + i4 + " (tracked=" + size2 + "), ratio=" + fM4542N6 + ", avgPairDelta=" + f9 + ", shift=" + fM858b + ", contracting=" + i12 + "/" + i11 + ", expanding=" + i13 + "/" + i11 + ", inward=" + i18 + ", outward=" + i19 + ", inFlight=" + z4);
        float fM860c = m860c(z4 ? 40.0f : 32.0f);
        EnumC0358u1 enumC0358u4 = EnumC0358u1.f1795j;
        EnumC0358u1 enumC0358u5 = EnumC0358u1.f1794i;
        if (i4 == 2) {
            PointF pointF5 = (PointF) ((C2239f) arrayList.get(0)).f7683i;
            PointF pointF6 = (PointF) ((C2239f) arrayList.get(1)).f7683i;
            PointF pointF7 = (PointF) ((C2239f) arrayList.get(0)).f7684j;
            PointF pointF8 = (PointF) ((C2239f) arrayList.get(1)).f7684j;
            float fM858b4 = m858b(pointF5, pointF6);
            float fM858b5 = m858b(pointF7, pointF8);
            float f14 = fM858b5 - fM858b4;
            float f15 = pointF7.x;
            float f16 = pointF5.x;
            float f17 = f15 - f16;
            float f18 = pointF7.y;
            float f19 = pointF5.y;
            float f20 = f18 - f19;
            float f21 = pointF8.x;
            float f22 = pointF6.x;
            float f23 = f21 - f22;
            float f24 = pointF8.y;
            float f25 = pointF6.y;
            float f26 = f24 - f25;
            float f27 = f22 - f16;
            float f28 = f25 - f19;
            float fSqrt2 = (float) Math.sqrt((f28 * f28) + (f27 * f27));
            if (fSqrt2 > 0.001f) {
                f = ((f20 * f28) + (f17 * f27)) / fSqrt2;
            } else {
                f = 0.0f;
            }
            if (fSqrt2 > 0.001f) {
                f4 = ((f26 * (-f28)) + (f23 * (-f27))) / fSqrt2;
            } else {
                f4 = 0.0f;
            }
            if (f14 <= (-fM860c)) {
                if (fM4542N6 <= (z4 ? 0.65f : 0.74f) && Math.abs(f14) > fM858b * 1.0f && ((f > 0.0f || f4 > 0.0f) && fM858b4 >= m860c(45.0f))) {
                    return enumC0358u5;
                }
            }
            if (f14 >= fM860c) {
                if (fM4542N6 >= (z4 ? 1.45f : 1.3f) && f14 > fM858b * 1.0f && ((f < 0.0f || f4 < 0.0f) && fM858b5 >= m860c(65.0f))) {
                    return enumC0358u4;
                }
            }
        } else if (i4 == 3) {
            if (f9 <= (-fM860c)) {
                if (fM4542N6 <= (z4 ? 0.65f : 0.74f) && i12 >= 2 && i18 >= 2 && Math.abs(f9) > fM858b * 0.85f) {
                    return enumC0358u5;
                }
            }
            if (f9 >= fM860c) {
                if (fM4542N6 >= (z4 ? 1.4f : 1.28f) && i13 >= 2 && i19 >= 2 && f9 > fM858b * 0.85f) {
                    return enumC0358u4;
                }
            }
        } else if (i4 == 4) {
            if (f9 <= (-fM860c)) {
                if (fM4542N6 <= (z4 ? 0.68f : 0.76f) && i12 >= 4 && i18 >= 2 && Math.abs(f9) > fM858b * 0.8f) {
                    return enumC0358u5;
                }
            }
            if (f9 >= fM860c) {
                if (fM4542N6 >= (z4 ? 1.35f : 1.26f) && i13 >= 4 && i19 >= 2 && f9 > fM858b * 0.8f) {
                    return enumC0358u4;
                }
            }
        } else if (i4 == 5) {
            if (f9 <= (-fM860c)) {
                if (fM4542N6 <= (z4 ? 0.7f : 0.78f) && i12 >= 6 && i18 >= 3 && Math.abs(f9) > fM858b * 0.75f) {
                    return enumC0358u5;
                }
            }
            if (f9 >= fM860c) {
                if (fM4542N6 >= (z4 ? 1.3f : 1.24f) && i13 >= 6 && i19 >= 3 && f9 > fM858b * 0.75f) {
                    return enumC0358u4;
                }
            }
        }
        return enumC0358u3;
    }

    /* JADX INFO: renamed from: e */
    public final void m862e() {
        Vibrator defaultVibrator;
        String string = getContext().getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter.feature_config_haptic_profile", "Default Pulse");
        if ((string != null ? string : "Default Pulse").equals("Silent")) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                Object systemService = getContext().getSystemService("vibrator_manager");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                defaultVibrator = AbstractC0100a.m187b(systemService).getDefaultVibrator();
            } else {
                Object systemService2 = getContext().getSystemService("vibrator");
                AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                defaultVibrator = (Vibrator) systemService2;
            }
            AbstractC3284h.m5895b(defaultVibrator);
            defaultVibrator.vibrate(VibrationEffect.createOneShot(50L, -1));
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        AbstractC3284h.m5898e(canvas2, "canvas");
        super.onDraw(canvas);
        int i4 = 0;
        int i5 = 1;
        if (getContext().getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_config_multi_finger_swipe_visualize_trails", true)) {
            final long jUptimeMillis = SystemClock.uptimeMillis();
            float fM860c = m860c(12.0f);
            float fM860c2 = m860c(3.0f);
            Iterator it = this.f1827i.entrySet().iterator();
            int i6 = 0;
            while (it.hasNext()) {
                List list = (List) ((Map.Entry) it.next()).getValue();
                AbstractC2355r.m4601M(list, new InterfaceC3204c() { // from class: D2.t1
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) {
                        C0319l3 c0319l3 = (C0319l3) obj;
                        AbstractC3284h.m5898e(c0319l3, "it");
                        return Boolean.valueOf(jUptimeMillis - c0319l3.f1415c > this.f1828j);
                    }
                });
                if (!list.isEmpty()) {
                    int size = list.size();
                    Paint paint = this.f1837s;
                    Paint paint2 = this.f1836r;
                    if (size >= 2) {
                        int size2 = list.size() - i5;
                        int i7 = i4;
                        while (i7 < size2) {
                            C0319l3 c0319l3 = (C0319l3) list.get(i7);
                            int i8 = i7 + 1;
                            int i9 = i5;
                            C0319l3 c0319l4 = (C0319l3) list.get(i8);
                            float fM6058o = AbstractC3457a.m6058o((i7 / (list.size() - 1)) * AbstractC3457a.m6058o(1.0f - ((jUptimeMillis - c0319l4.f1415c) / this.f1828j), 0.0f, 1.0f), 0.0f, 1.0f);
                            paint2.setStrokeWidth(fM860c * fM6058o);
                            paint.setStrokeWidth(fM860c2 * fM6058o);
                            float f = fM6058o * 255;
                            paint2.setAlpha((int) (0.7f * f));
                            Paint paint3 = paint;
                            canvas.drawLine(c0319l3.f1413a, c0319l3.f1414b, c0319l4.f1413a, c0319l4.f1414b, paint2);
                            paint3.setAlpha((int) f);
                            canvas2 = canvas;
                            canvas2.drawLine(c0319l3.f1413a, c0319l3.f1414b, c0319l4.f1413a, c0319l4.f1414b, paint3);
                            paint = paint3;
                            paint2 = paint2;
                            size2 = size2;
                            i5 = i9;
                            i7 = i8;
                            jUptimeMillis = jUptimeMillis;
                        }
                    }
                    Paint paint4 = paint2;
                    Paint paint5 = paint;
                    C0319l3 c0319l5 = (C0319l3) AbstractC2349l.m4552X(list);
                    Paint.Style style = Paint.Style.FILL;
                    paint4.setStyle(style);
                    paint4.setColor(Color.parseColor("#FF6D00"));
                    paint4.setAlpha(38);
                    float f4 = c0319l5.f1413a;
                    float f5 = c0319l5.f1414b;
                    canvas2.drawCircle(f4, f5, 2.5f * fM860c, paint4);
                    paint4.setColor(Color.parseColor("#FFC400"));
                    paint4.setAlpha(102);
                    canvas2.drawCircle(f4, f5, fM860c * 1.5f, paint4);
                    paint5.setStyle(style);
                    paint5.setAlpha(255);
                    canvas2.drawCircle(f4, f5, 1.5f * fM860c2, paint5);
                    Paint.Style style2 = Paint.Style.STROKE;
                    paint4.setStyle(style2);
                    paint4.setColor(Color.parseColor("#FF6D00"));
                    paint5.setStyle(style2);
                    i6 = i5;
                    i5 = i6;
                    jUptimeMillis = jUptimeMillis;
                    i4 = 0;
                }
            }
            if (i6 != 0) {
                postInvalidateDelayed(16L);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v20 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        HashMap map;
        HashMap map2;
        C0366w1 c0366w1;
        ?? r4;
        int i4;
        double d3;
        double d4;
        C2239f c2239f;
        String str;
        String str2;
        Object next;
        int i5;
        C0362v1 c0362v1;
        int i6;
        int i7;
        int i8;
        EnumC0358u1 enumC0358u1M861d;
        AbstractC3284h.m5898e(motionEvent, "event");
        int pointerCount = motionEvent.getPointerCount();
        if (pointerCount > this.f1832n) {
            this.f1832n = pointerCount;
        }
        boolean z4 = getContext().getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_config_multi_finger_swipe_visualize_trails", true);
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        long jUptimeMillis = SystemClock.uptimeMillis();
        HashMap map3 = this.f1827i;
        if (z4) {
            int pointerCount2 = motionEvent.getPointerCount();
            for (int i9 = 0; i9 < pointerCount2; i9++) {
                int pointerId = motionEvent.getPointerId(i9);
                float x5 = motionEvent.getX(i9);
                float y5 = motionEvent.getY(i9);
                Integer numValueOf = Integer.valueOf(pointerId);
                Object obj = map3.get(numValueOf);
                if (obj == null) {
                    ArrayList arrayList = new ArrayList();
                    map3.put(numValueOf, arrayList);
                    obj = arrayList;
                }
                ((List) obj).add(new C0319l3(x5, y5, jUptimeMillis));
            }
            invalidate();
        }
        if (motionEvent.getActionMasked() != 2) {
            Log.d("DroidLab.MultiFinger", "onTouch: action=" + motionEvent.getActionMasked() + ", pointers=" + pointerCount + ", maxPointers=" + this.f1832n + ", screenX=" + x4 + ", screenY=" + y4);
        }
        int actionMasked = motionEvent.getActionMasked();
        HashMap map4 = this.f1830l;
        HashMap map5 = this.f1829k;
        HashMap map6 = this.f1831m;
        if (actionMasked == 0) {
            map5.clear();
            map4.clear();
            map6.clear();
            int pointerId2 = motionEvent.getPointerId(0);
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
            map5.put(Integer.valueOf(pointerId2), pointF);
            map6.put(Integer.valueOf(pointerId2), pointF);
            this.f1835q = jUptimeMillis2;
            this.f1832n = 1;
            this.f1833o = false;
            this.f1834p = jUptimeMillis2;
            return true;
        }
        EnumC0358u1 enumC0358u1 = EnumC0358u1.f1794i;
        EnumC0358u1 enumC0358u2 = EnumC0358u1.f1796k;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int pointerCount3 = motionEvent.getPointerCount();
                for (int i10 = 0; i10 < pointerCount3; i10++) {
                    map6.put(Integer.valueOf(motionEvent.getPointerId(i10)), new PointF(motionEvent.getX(i10), motionEvent.getY(i10)));
                }
                if (!this.f1833o && 2 <= (i8 = this.f1832n) && i8 < 6 && motionEvent.getPointerCount() == this.f1832n) {
                    ArrayList arrayList2 = new ArrayList();
                    int pointerCount4 = motionEvent.getPointerCount();
                    for (int i11 = 0; i11 < pointerCount4; i11++) {
                        int pointerId3 = motionEvent.getPointerId(i11);
                        PointF pointF2 = (PointF) map5.get(Integer.valueOf(pointerId3));
                        PointF pointF3 = (PointF) map6.get(Integer.valueOf(pointerId3));
                        if (pointF2 != null && pointF3 != null) {
                            arrayList2.add(new C2239f(pointF2, pointF3));
                        }
                    }
                    int size = arrayList2.size();
                    int i12 = this.f1832n;
                    if (size == i12 && (enumC0358u1M861d = m861d(arrayList2, i12, true)) != enumC0358u2) {
                        Log.d("DroidLab.MultiFinger", "In-flight pinch detected: " + enumC0358u1M861d + " for " + this.f1832n + " fingers");
                        m859a(this.f1832n, enumC0358u1M861d == enumC0358u1);
                    }
                }
            } else {
                if (actionMasked == 3) {
                    Log.d("DroidLab.MultiFinger", "onTouch: ACTION_CANCEL received! maxPointers=" + this.f1832n);
                    map3.clear();
                    invalidate();
                    this.f1833o = false;
                    this.f1832n = 0;
                    map5.clear();
                    map4.clear();
                    map6.clear();
                    AbstractC0370x1.m867a();
                    return true;
                }
                if (actionMasked == 5) {
                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                    int actionIndex = motionEvent.getActionIndex();
                    int pointerId4 = motionEvent.getPointerId(actionIndex);
                    PointF pointF4 = new PointF(motionEvent.getX(actionIndex), motionEvent.getY(actionIndex));
                    map6.put(Integer.valueOf(pointerId4), pointF4);
                    if (jUptimeMillis3 - this.f1835q > 350) {
                        map5.clear();
                        map4.clear();
                        int pointerCount5 = motionEvent.getPointerCount();
                        for (int i13 = 0; i13 < pointerCount5; i13++) {
                            int pointerId5 = motionEvent.getPointerId(i13);
                            PointF pointF5 = new PointF(motionEvent.getX(i13), motionEvent.getY(i13));
                            map5.put(Integer.valueOf(pointerId5), pointF5);
                            map6.put(Integer.valueOf(pointerId5), pointF5);
                        }
                        this.f1835q = jUptimeMillis3;
                        this.f1834p = jUptimeMillis3;
                    } else {
                        map5.put(Integer.valueOf(pointerId4), pointF4);
                    }
                    Log.d("DroidLab.MultiFinger", "ACTION_POINTER_DOWN: maxPointers=" + this.f1832n + ", start positions count=" + map5.size());
                    return true;
                }
                if (actionMasked == 6) {
                    int actionIndex2 = motionEvent.getActionIndex();
                    int pointerId6 = motionEvent.getPointerId(actionIndex2);
                    PointF pointF6 = new PointF(motionEvent.getX(actionIndex2), motionEvent.getY(actionIndex2));
                    map4.put(Integer.valueOf(pointerId6), pointF6);
                    map6.put(Integer.valueOf(pointerId6), pointF6);
                    map3.remove(Integer.valueOf(pointerId6));
                    return true;
                }
            }
            return true;
        }
        Log.d("DroidLab.MultiFinger", "onTouch: ACTION_UP received! maxPointers=" + this.f1832n);
        int pointerId7 = motionEvent.getPointerId(0);
        PointF pointF7 = new PointF(motionEvent.getX(), motionEvent.getY());
        map4.put(Integer.valueOf(pointerId7), pointF7);
        map6.put(Integer.valueOf(pointerId7), pointF7);
        map3.clear();
        invalidate();
        if (this.f1833o || (i4 = this.f1832n) < 1 || i4 > 5) {
            map = map4;
            map2 = map5;
            c0366w1 = this;
            AbstractC0370x1.m867a();
        } else {
            HashMap map7 = map5;
            if (SystemClock.uptimeMillis() - this.f1834p < (this.f1832n == 5 ? 1500L : 1200L)) {
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map7.entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    PointF pointF8 = (PointF) entry.getValue();
                    PointF pointF9 = (PointF) map4.get(Integer.valueOf(iIntValue));
                    if (pointF9 == null) {
                        pointF9 = (PointF) map6.get(Integer.valueOf(iIntValue));
                    }
                    if (pointF9 != null) {
                        arrayList3.add(new C2239f(pointF8, pointF9));
                    }
                }
                int iM6059p = AbstractC3457a.m6059p(Math.max(this.f1832n, arrayList3.size()), 1, 5);
                EnumC0358u1 enumC0358u1M861d2 = iM6059p >= 2 ? m861d(arrayList3, iM6059p, false) : enumC0358u2;
                if (enumC0358u1M861d2 != enumC0358u2) {
                    m859a(iM6059p, enumC0358u1M861d2 == enumC0358u1);
                    map = map4;
                    map6 = map6;
                    map2 = map7;
                    r4 = 0;
                    c0366w1 = this;
                } else {
                    ArrayList arrayList4 = new ArrayList(AbstractC2351n.m4598J(arrayList3));
                    int size2 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size2) {
                        Object obj2 = arrayList3.get(i14);
                        i14++;
                        C2239f c2239f2 = (C2239f) obj2;
                        PointF pointF10 = (PointF) c2239f2.f7684j;
                        float f = pointF10.x;
                        PointF pointF11 = (PointF) c2239f2.f7683i;
                        arrayList4.add(new PointF(f - pointF11.x, pointF10.y - pointF11.y));
                    }
                    if (arrayList4.isEmpty()) {
                        map = map4;
                        map2 = map7;
                        c0366w1 = this;
                        AbstractC0370x1.m867a();
                    } else {
                        if (iM6059p != 5 || arrayList4.size() < 4) {
                            map = map4;
                            map2 = map7;
                            d3 = 0.0d;
                            d4 = 360.0d;
                            int size3 = arrayList4.size();
                            float f4 = 0.0f;
                            float f5 = 0.0f;
                            int i15 = 0;
                            while (i15 < size3) {
                                Object obj3 = arrayList4.get(i15);
                                i15++;
                                PointF pointF12 = (PointF) obj3;
                                f5 += pointF12.x;
                                f4 += pointF12.y;
                            }
                            c2239f = new C2239f(Float.valueOf(f5 / arrayList4.size()), Float.valueOf(f4 / arrayList4.size()));
                        } else {
                            ArrayList arrayList5 = new ArrayList(AbstractC2351n.m4598J(arrayList4));
                            int size4 = arrayList4.size();
                            int i16 = 0;
                            d3 = 0.0d;
                            while (i16 < size4) {
                                Object obj4 = arrayList4.get(i16);
                                i16++;
                                PointF pointF13 = (PointF) obj4;
                                float f6 = pointF13.x;
                                float f7 = pointF13.y;
                                float fSqrt = (float) Math.sqrt((f7 * f7) + (f6 * f6));
                                HashMap map8 = map7;
                                double degrees = Math.toDegrees(Math.atan2(pointF13.y, pointF13.x));
                                if (degrees < 0.0d) {
                                    degrees += 360.0d;
                                }
                                arrayList5.add(new C0362v1(pointF13.x, pointF13.y, fSqrt, degrees));
                                map7 = map8;
                            }
                            map2 = map7;
                            d4 = 360.0d;
                            float fM860c = m860c(15.0f);
                            ArrayList arrayList6 = new ArrayList(AbstractC2351n.m4598J(arrayList5));
                            int size5 = arrayList5.size();
                            int i17 = 0;
                            while (i17 < size5) {
                                Object obj5 = arrayList5.get(i17);
                                i17++;
                                C0362v1 c0362v2 = (C0362v1) obj5;
                                ArrayList arrayList7 = new ArrayList();
                                int size6 = arrayList5.size();
                                int i18 = 0;
                                while (i18 < size6) {
                                    Object obj6 = arrayList5.get(i18);
                                    int i19 = i18 + 1;
                                    float f8 = fM860c;
                                    C0362v1 c0362v3 = (C0362v1) obj6;
                                    HashMap map9 = map4;
                                    if (c0362v3.f1818c >= f8) {
                                        i6 = size6;
                                        i7 = i19;
                                        i5 = i17;
                                        c0362v1 = c0362v2;
                                        double dAbs = Math.abs(c0362v2.f1819d - c0362v3.f1819d) % 360.0d;
                                        if (dAbs > 180.0d) {
                                            dAbs = 360.0d - dAbs;
                                        }
                                        if (dAbs <= 45.0d) {
                                            arrayList7.add(obj6);
                                        }
                                    } else {
                                        i5 = i17;
                                        c0362v1 = c0362v2;
                                        i6 = size6;
                                        i7 = i19;
                                    }
                                    size6 = i6;
                                    fM860c = f8;
                                    map4 = map9;
                                    i18 = i7;
                                    i17 = i5;
                                    c0362v2 = c0362v1;
                                }
                                arrayList6.add(arrayList7);
                            }
                            map = map4;
                            Iterator it = arrayList6.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                                if (it.hasNext()) {
                                    int size7 = ((List) next).size();
                                    do {
                                        Object next2 = it.next();
                                        int size8 = ((List) next2).size();
                                        if (size7 < size8) {
                                            next = next2;
                                            size7 = size8;
                                        }
                                    } while (it.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            List list = (List) next;
                            if (list == null) {
                                list = arrayList5;
                            }
                            if (list.size() >= 3) {
                                ArrayList arrayList8 = new ArrayList(AbstractC2351n.m4598J(list));
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    arrayList8.add(Float.valueOf(((C0362v1) it2.next()).f1816a));
                                }
                                float fM4542N = (float) AbstractC2349l.m4542N(arrayList8);
                                ArrayList arrayList9 = new ArrayList(AbstractC2351n.m4598J(list));
                                Iterator it3 = list.iterator();
                                while (it3.hasNext()) {
                                    arrayList9.add(Float.valueOf(((C0362v1) it3.next()).f1817b));
                                }
                                float fM4542N2 = (float) AbstractC2349l.m4542N(arrayList9);
                                float fSqrt2 = (float) Math.sqrt((fM4542N2 * fM4542N2) + (fM4542N * fM4542N));
                                ArrayList arrayList10 = new ArrayList();
                                int size9 = arrayList5.size();
                                int i20 = 0;
                                while (i20 < size9) {
                                    Object obj7 = arrayList5.get(i20);
                                    i20++;
                                    if (!list.contains((C0362v1) obj7)) {
                                        arrayList10.add(obj7);
                                    }
                                }
                                int size10 = arrayList10.size();
                                float fM39a = fM4542N;
                                float fM39a2 = fM4542N2;
                                int i21 = 0;
                                while (i21 < size10) {
                                    Object obj8 = arrayList10.get(i21);
                                    i21++;
                                    C0362v1 c0362v4 = (C0362v1) obj8;
                                    float f9 = (c0362v4.f1817b * fM4542N2) + (c0362v4.f1816a * fM4542N);
                                    if (f9 > 0.0f && fSqrt2 > 0.0f) {
                                        float f10 = f9 / fSqrt2;
                                        fM39a = AbstractC0025a.m39a(fM4542N / fSqrt2, f10, 0.15f, fM39a * 0.85f);
                                        fM39a2 = AbstractC0025a.m39a(fM4542N2 / fSqrt2, f10, 0.15f, fM39a2 * 0.85f);
                                    }
                                    fM4542N = fM4542N;
                                }
                                c2239f = new C2239f(Float.valueOf(fM39a), Float.valueOf(fM39a2));
                            } else {
                                ArrayList arrayList11 = new ArrayList(AbstractC2351n.m4598J(arrayList5));
                                int size11 = arrayList5.size();
                                int i22 = 0;
                                while (i22 < size11) {
                                    Object obj9 = arrayList5.get(i22);
                                    i22++;
                                    arrayList11.add(Float.valueOf(((C0362v1) obj9).f1816a));
                                }
                                float fM4542N3 = (float) AbstractC2349l.m4542N(arrayList11);
                                ArrayList arrayList12 = new ArrayList(AbstractC2351n.m4598J(arrayList5));
                                int size12 = arrayList5.size();
                                int i23 = 0;
                                while (i23 < size12) {
                                    Object obj10 = arrayList5.get(i23);
                                    i23++;
                                    arrayList12.add(Float.valueOf(((C0362v1) obj10).f1817b));
                                }
                                c2239f = new C2239f(Float.valueOf(fM4542N3), Float.valueOf((float) AbstractC2349l.m4542N(arrayList12)));
                            }
                        }
                        float fFloatValue = ((Number) c2239f.f7683i).floatValue();
                        float fFloatValue2 = ((Number) c2239f.f7684j).floatValue();
                        SharedPreferences sharedPreferences = getContext().getSharedPreferences("droidlab_prefs", 0);
                        if (((float) Math.sqrt((fFloatValue2 * fFloatValue2) + (fFloatValue * fFloatValue))) < m860c(40.0f)) {
                            AbstractC0370x1.m867a();
                            c0366w1 = this;
                        } else {
                            double degrees2 = Math.toDegrees(Math.atan2(fFloatValue2, fFloatValue));
                            double d5 = degrees2 < d3 ? degrees2 + d4 : degrees2;
                            if (d5 >= 337.5d || d5 < 22.5d) {
                                str = "RIGHT";
                            } else if (d5 >= 22.5d && d5 < 67.5d) {
                                str = "DOWN_RIGHT";
                            } else if (d5 >= 67.5d && d5 < 112.5d) {
                                str = "DOWN";
                            } else if (d5 >= 112.5d && d5 < 157.5d) {
                                str = "DOWN_LEFT";
                            } else if (d5 >= 157.5d && d5 < 202.5d) {
                                str = "LEFT";
                            } else if (d5 < 202.5d || d5 >= 247.5d) {
                                str = (d5 < 247.5d || d5 >= 292.5d) ? "UP_RIGHT" : "UP";
                            } else {
                                str = "UP_LEFT";
                            }
                            Log.d("DroidLab.MultiFinger", "Detected " + iM6059p + "-finger swipe in direction: " + str + " (angle: " + degrees2 + ")");
                            Locale locale = Locale.ROOT;
                            String lowerCase = str.toLowerCase(locale);
                            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                            String string = sharedPreferences.getString("feature_config_multi_finger_swipe_" + iM6059p + "_on_swipe_" + lowerCase, "NONE");
                            if (string == null) {
                                string = "NONE";
                            }
                            String lowerCase2 = str.toLowerCase(locale);
                            AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                            if (string.equals("NONE") && (str.equals("UP_LEFT") || str.equals("UP_RIGHT") || str.equals("DOWN_LEFT") || str.equals("DOWN_RIGHT"))) {
                                double d6 = degrees2 < d3 ? degrees2 + d4 : degrees2;
                                if (d6 >= 315.0d || d6 < 45.0d) {
                                    str2 = "RIGHT";
                                } else if (d6 < 45.0d || d6 >= 135.0d) {
                                    str2 = (d6 < 135.0d || d6 >= 225.0d) ? "UP" : "LEFT";
                                } else {
                                    str2 = "DOWN";
                                }
                                String lowerCase3 = str2.toLowerCase(locale);
                                AbstractC3284h.m5897d(lowerCase3, "toLowerCase(...)");
                                String string2 = sharedPreferences.getString("feature_config_multi_finger_swipe_" + iM6059p + "_on_swipe_" + lowerCase3, "NONE");
                                if (string2 == null) {
                                    string2 = "NONE";
                                }
                                if (!string2.equals("NONE")) {
                                    StringBuilder sbM52n = AbstractC0025a.m52n("Diagonal action for ", str, " was NONE. Falling back to primary direction: ", str2, " (action: ");
                                    sbM52n.append(string2);
                                    sbM52n.append(")");
                                    Log.d("DroidLab.MultiFinger", sbM52n.toString());
                                    lowerCase2 = str2.toLowerCase(locale);
                                    AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                                    string = string2;
                                }
                            }
                            c0366w1 = this;
                            if (!string.equals("NONE")) {
                                c0366w1.f1833o = true;
                                c0366w1.m862e();
                                String string3 = sharedPreferences.getString("feature_config_multi_finger_swipe_" + iM6059p + "_on_swipe_" + lowerCase2 + "_extra", null);
                                GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
                                if (gestureDetectionService != null) {
                                    gestureDetectionService.m4095E("multi_finger_swipe", string, string3);
                                } else {
                                    Context context = c0366w1.getContext();
                                    AbstractC3284h.m5897d(context, "getContext(...)");
                                    new C0112g(context).m300j(string, string3, false);
                                }
                            }
                            AbstractC0370x1.m867a();
                        }
                    }
                }
                c0366w1.f1832n = r4;
                c0366w1.f1833o = r4;
                map2.clear();
                map.clear();
                map6.clear();
                return true;
            }
            map = map4;
            map2 = map7;
            c0366w1 = this;
            AbstractC0370x1.m867a();
        }
        r4 = 0;
        c0366w1.f1832n = r4;
        c0366w1.f1833o = r4;
        map2.clear();
        map.clear();
        map6.clear();
        return true;
    }
}
