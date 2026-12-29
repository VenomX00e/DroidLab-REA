package p023E2;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.AndroidRuntimeException;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import p002A1.C0017c;
import p003A2.C0020c;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p009B3.C0043c;
import p009B3.C0044d;
import p013C2.C0128o;
import p013C2.RunnableC0104c;
import p043I3.C0870Q;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2351n;
import p156j3.C2339b;
import p169m1.C2534c;
import p184p3.C2688a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: E2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0411d extends View {

    /* JADX INFO: renamed from: A */
    public final ArrayList f1994A;

    /* JADX INFO: renamed from: B */
    public float f1995B;

    /* JADX INFO: renamed from: C */
    public final C0429v f1996C;

    /* JADX INFO: renamed from: D */
    public ValueAnimator f1997D;

    /* JADX INFO: renamed from: E */
    public EnumC0430w f1998E;

    /* JADX INFO: renamed from: F */
    public final C0409b f1999F;

    /* JADX INFO: renamed from: i */
    public final C0020c f2000i;

    /* JADX INFO: renamed from: j */
    public final C0020c f2001j;

    /* JADX INFO: renamed from: k */
    public EnumC0427t f2002k;

    /* JADX INFO: renamed from: l */
    public boolean f2003l;

    /* JADX INFO: renamed from: m */
    public C0420m f2004m;

    /* JADX INFO: renamed from: n */
    public final C2688a f2005n;

    /* JADX INFO: renamed from: o */
    public final Paint f2006o;

    /* JADX INFO: renamed from: p */
    public final Paint f2007p;

    /* JADX INFO: renamed from: q */
    public final Paint f2008q;

    /* JADX INFO: renamed from: r */
    public final Paint f2009r;

    /* JADX INFO: renamed from: s */
    public final Paint f2010s;

    /* JADX INFO: renamed from: t */
    public final Paint f2011t;

    /* JADX INFO: renamed from: u */
    public final Paint f2012u;

    /* JADX INFO: renamed from: v */
    public final RectF f2013v;

    /* JADX INFO: renamed from: w */
    public final C0039g f2014w;

    /* JADX INFO: renamed from: x */
    public final float[] f2015x;

    /* JADX INFO: renamed from: y */
    public final float[] f2016y;

    /* JADX INFO: renamed from: z */
    public final ArrayList f2017z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0411d(Context context, C0020c c0020c, C0020c c0020c2) {
        super(context);
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(c0020c2, "listener");
        this.f2000i = c0020c;
        this.f2001j = c0020c2;
        this.f2002k = EnumC0427t.f2109j;
        this.f2004m = new C0420m(false, null, 0.0f, 0.0f, 0.0f, false, 0, 0.0f, 0L, false, 0.0f, false, false, 131071);
        C2688a c2688a = EnumC0430w.f2121m;
        this.f2005n = c2688a;
        this.f2006o = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f2007p = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(1426063360);
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint2.setMaskFilter(new BlurMaskFilter(18.0f, blur));
        this.f2008q = paint2;
        Paint paintM42d = AbstractC0025a.m42d(1, style);
        paintM42d.setStrokeCap(Paint.Cap.ROUND);
        paintM42d.setStrokeJoin(Paint.Join.ROUND);
        this.f2009r = paintM42d;
        this.f2010s = new Paint(1);
        Paint paint3 = new Paint(1);
        paint3.setMaskFilter(new BlurMaskFilter(16.0f, blur));
        this.f2011t = paint3;
        this.f2012u = new Paint(1);
        this.f2013v = new RectF();
        this.f2014w = new C0039g(2);
        int iMo1002b = c2688a.mo1002b();
        float[] fArr = new float[iMo1002b];
        for (int i4 = 0; i4 < iMo1002b; i4++) {
            fArr[i4] = 1.0f;
        }
        this.f2015x = fArr;
        this.f2016y = new float[this.f2005n.mo1002b()];
        C0044d c0044dM4587p = AbstractC2350m.m4587p(this.f2005n);
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(c0044dM4587p));
        Iterator it = c0044dM4587p.iterator();
        while (((C0043c) it).f112k) {
            arrayList.add(new C0429v(1.0f, 1500.0f, 0.5f, new C0410c(((C0043c) it).nextInt(), 0, this)));
        }
        this.f2017z = arrayList;
        C0044d c0044dM4587p2 = AbstractC2350m.m4587p(this.f2005n);
        ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(c0044dM4587p2));
        Iterator it2 = c0044dM4587p2.iterator();
        while (((C0043c) it2).f112k) {
            arrayList2.add(new C0429v(0.0f, 200.0f, 1.0f, new C0410c(((C0043c) it2).nextInt(), 1, this)));
        }
        this.f1994A = arrayList2;
        this.f1995B = 1.0f;
        this.f1996C = new C0429v(1.0f, 200.0f, 0.75f, new C0128o(4, this));
        this.f1999F = new C0409b(context, new C0020c(2, this));
        setLayerType(1, null);
        m967e();
    }

    /* JADX INFO: renamed from: a */
    public static final Integer m962a(C0411d c0411d, float f) {
        C2688a c2688a = c0411d.f2005n;
        return Integer.valueOf(AbstractC3457a.m6059p((int) (f * c2688a.mo1002b()), 0, c2688a.mo1002b() - 1));
    }

    /* JADX INFO: renamed from: b */
    public static final void m963b(C0411d c0411d) {
        ArrayList arrayList = c0411d.f2017z;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ((C0429v) obj).m1000a(1.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m964f(float f, int i4) {
        return Color.argb((int) (f * 255), Color.red(i4), Color.green(i4), Color.blue(i4));
    }

    private final boolean getHorizontal() {
        EnumC0427t enumC0427t = this.f2002k;
        return enumC0427t == EnumC0427t.f2110k || enumC0427t == EnumC0427t.f2111l;
    }

    /* JADX INFO: renamed from: c */
    public final float m965c(float f) {
        Context context = getContext();
        AbstractC3284h.m5897d(context, "getContext(...)");
        return f / (TypedValue.applyDimension(1, 180.0f, context.getResources().getDisplayMetrics()) / this.f2004m.f2072k);
    }

    /* JADX INFO: renamed from: d */
    public final void m966d() {
        int color;
        int color2;
        int color3;
        boolean z4 = (getResources().getConfiguration().uiMode & 48) == 32;
        if (Build.VERSION.SDK_INT >= 31) {
            Context context = getContext();
            int i4 = R.color.system_neutral1_50;
            color = context.getColor(z4 ? R.color.system_neutral1_800 : 17170463);
            Context context2 = getContext();
            if (!z4) {
                i4 = R.color.system_neutral1_900;
            }
            color2 = context2.getColor(i4);
            color3 = getContext().getColor(z4 ? R.color.system_accent1_200 : R.color.system_accent1_600);
        } else {
            color = z4 ? -14671063 : -723465;
            color2 = z4 ? -1249550 : -14934492;
            color3 = z4 ? -6307329 : -12882986;
        }
        this.f2004m.getClass();
        this.f2006o.setColor(m964f(this.f2004m.f2066e, color));
        this.f2007p.setColor(m964f(0.14f, color2));
        this.f2009r.setColor(color2);
        this.f2010s.setColor(color2);
        this.f2012u.setColor(color3);
        this.f2011t.setColor(m964f(0.9f, color3));
    }

    /* JADX INFO: renamed from: e */
    public final void m967e() {
        boolean horizontal = getHorizontal();
        C0409b c0409b = this.f1999F;
        c0409b.f1977b = horizontal;
        float f = -1.0f;
        if (getHorizontal() && !this.f2003l) {
            f = 1.0f;
        }
        c0409b.f1978c = f;
    }

    public final EnumC0430w getActiveParameter() {
        return this.f1998E;
    }

    public final boolean getDragInverted() {
        return this.f2003l;
    }

    public final EnumC0427t getScreenEdge() {
        return this.f2002k;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m966d();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fCenterX;
        float fHeight;
        float f;
        float f4;
        float f5;
        float f6;
        boolean z4;
        char c2;
        Canvas canvas2 = canvas;
        AbstractC3284h.m5898e(canvas2, "canvas");
        Context context = getContext();
        AbstractC3284h.m5897d(context, "getContext(...)");
        float fApplyDimension = TypedValue.applyDimension(1, 6.0f, context.getResources().getDisplayMetrics());
        float f7 = 1.0f - this.f1995B;
        Context context2 = getContext();
        AbstractC3284h.m5897d(context2, "getContext(...)");
        float fApplyDimension2 = TypedValue.applyDimension(1, 30.0f, context2.getResources().getDisplayMetrics()) * f7;
        canvas2.save();
        int iOrdinal = this.f2002k.ordinal();
        if (iOrdinal == 0) {
            canvas2.translate(-fApplyDimension2, 0.0f);
        } else if (iOrdinal == 1) {
            canvas2.translate(fApplyDimension2, 0.0f);
        } else if (iOrdinal == 2) {
            canvas2.translate(0.0f, -fApplyDimension2);
        } else {
            if (iOrdinal != 3) {
                throw new C0017c();
            }
            canvas2.translate(0.0f, fApplyDimension2);
        }
        float f8 = 255;
        int iM6058o = (int) (AbstractC3457a.m6058o(this.f1995B, 0.0f, 1.0f) * f8);
        float width = getWidth() - fApplyDimension;
        float height = getHeight() - fApplyDimension;
        RectF rectF = this.f2013v;
        rectF.set(fApplyDimension, fApplyDimension, width, height);
        float fHeight2 = (getHorizontal() ? rectF.height() : rectF.width()) / 2.0f;
        int i4 = (int) (56 * this.f1995B);
        Paint paint = this.f2008q;
        paint.setAlpha(i4);
        canvas2.drawRoundRect(rectF, fHeight2, fHeight2, paint);
        Paint paint2 = this.f2006o;
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * this.f1995B));
        canvas2.drawRoundRect(rectF, fHeight2, fHeight2, paint2);
        Context context3 = getContext();
        AbstractC3284h.m5897d(context3, "getContext(...)");
        float fApplyDimension3 = TypedValue.applyDimension(1, 1.0f, context3.getResources().getDisplayMetrics());
        Paint paint3 = this.f2007p;
        paint3.setStrokeWidth(fApplyDimension3);
        paint3.setAlpha((int) (36 * this.f1995B));
        canvas2.drawRoundRect(rectF, fHeight2, fHeight2, paint3);
        C2688a c2688a = this.f2005n;
        int iMo1002b = c2688a.mo1002b();
        float fHeight3 = (getHorizontal() ? rectF.height() : rectF.width()) * 0.26f;
        Context context4 = getContext();
        AbstractC3284h.m5897d(context4, "getContext(...)");
        float f9 = 1.6f;
        float fApplyDimension4 = TypedValue.applyDimension(1, 1.6f, context4.getResources().getDisplayMetrics());
        Paint paint4 = this.f2009r;
        paint4.setStrokeWidth(fApplyDimension4);
        int i5 = 0;
        while (i5 < iMo1002b) {
            float f10 = f9;
            float f11 = (i5 + 0.5f) / iMo1002b;
            if (getHorizontal()) {
                fCenterX = (rectF.width() * f11) + rectF.left;
                fHeight = rectF.centerY();
            } else {
                fCenterX = rectF.centerX();
                fHeight = (rectF.height() * f11) + rectF.top;
            }
            float f12 = fCenterX;
            float f13 = this.f2016y[i5];
            if (f13 > 0.01f) {
                int i6 = (int) (110 * f13 * this.f1995B);
                Paint paint5 = this.f2011t;
                paint5.setAlpha(i6);
                canvas2.drawCircle(f12, fHeight, fHeight3 * f10, paint5);
            }
            canvas2.save();
            float f14 = this.f2015x[i5];
            canvas2.scale(f14, f14, f12, fHeight);
            Object obj = c2688a.get(i5);
            EnumC0430w enumC0430w = EnumC0430w.f2118j;
            boolean z5 = obj == enumC0430w && this.f1998E == enumC0430w;
            int color = paint4.getColor();
            if (z5) {
                paint4.setColor(-670440);
            }
            paint4.setAlpha(iM6058o);
            Paint paint6 = this.f2010s;
            paint6.setAlpha(iM6058o);
            int i7 = i5;
            EnumC0430w enumC0430w2 = (EnumC0430w) c2688a.get(i5);
            int i8 = iMo1002b;
            C0039g c0039g = this.f2014w;
            c0039g.getClass();
            AbstractC3284h.m5898e(enumC0430w2, "icon");
            int iOrdinal2 = enumC0430w2.ordinal();
            if (iOrdinal2 == 0) {
                f = f8;
                f4 = f10;
                float f15 = fHeight3;
                float f16 = fHeight;
                RectF rectF2 = (RectF) c0039g.f98j;
                rectF2.set(f12 - f15, f16 - f15, f12 + f15, f16 + f15);
                canvas2.drawArc(rectF2, -30.0f, 120.0f, false, paint4);
                canvas.drawArc(rectF2, 150.0f, 120.0f, false, paint4);
                Paint paint7 = paint4;
                f5 = f12;
                fHeight = f16;
                f6 = f15;
                c0039g.m85C(canvas, f5, fHeight, f6, 90.0f, paint7);
                c0039g.m85C(canvas, f5, fHeight, f6, 270.0f, paint7);
                canvas2 = canvas;
                paint4 = paint7;
            } else if (iOrdinal2 != 1) {
                if (iOrdinal2 != 2) {
                    if (iOrdinal2 == 3) {
                        float f17 = 0.62f * fHeight3;
                        float f18 = 0.42f * fHeight3;
                        canvas2.drawCircle(f12, fHeight - f18, f17, paint4);
                        float f19 = 0.9f * f18;
                        float f20 = (f18 * 0.6f) + fHeight;
                        canvas2.drawCircle(f12 - f19, f20, f17, paint4);
                        canvas2.drawCircle(f19 + f12, f20, f17, paint4);
                    } else {
                        if (iOrdinal2 != 4) {
                            throw new C0017c();
                        }
                        canvas2.drawCircle(f12, fHeight, fHeight3, paint4);
                        canvas2.drawCircle(f12, fHeight, fHeight3 * 0.55f, paint6);
                    }
                    f5 = f12;
                    f = f8;
                    f4 = f10;
                } else {
                    canvas2.drawCircle(f12, fHeight, fHeight3, paint4);
                    float f21 = fHeight3 * 0.45f;
                    int i9 = 0;
                    while (i9 < 6) {
                        int i10 = i9 * 60;
                        float f22 = fHeight3;
                        double radians = Math.toRadians(i10);
                        double radians2 = Math.toRadians(i10 + 55);
                        float fCos = (((float) Math.cos(radians)) * f21) + f12;
                        float fSin = (((float) Math.sin(radians)) * f21) + fHeight;
                        float fCos2 = (f22 * ((float) Math.cos(radians2))) + f12;
                        float fSin2 = (f22 * ((float) Math.sin(radians2))) + fHeight;
                        canvas2 = canvas;
                        canvas2.drawLine(fCos, fSin, fCos2, fSin2, paint4);
                        i9++;
                        f12 = f12;
                        fHeight = fHeight;
                        fHeight3 = f22;
                        f8 = f8;
                        f10 = f10;
                    }
                    f = f8;
                    f4 = f10;
                    f5 = f12;
                }
                f6 = fHeight3;
            } else {
                f = f8;
                f4 = f10;
                float f23 = fHeight3;
                float f24 = fHeight;
                Path path = (Path) c0039g.f99k;
                float f25 = f23 * 0.55f;
                int[] iArr = {-1, 1};
                int i11 = 0;
                while (i11 < 2) {
                    int i12 = iArr[i11];
                    float f26 = f25;
                    int i13 = i11;
                    int[] iArr2 = {-1, 1};
                    int i14 = 0;
                    while (i14 < 2) {
                        int i15 = iArr2[i14];
                        int i16 = i14;
                        float f27 = i12;
                        float f28 = (f27 * f23) + f12;
                        float f29 = i15;
                        float f30 = (f29 * f23) + f24;
                        path.rewind();
                        path.moveTo(f28 - (f27 * f26), f30);
                        path.lineTo(f28, f30);
                        path.lineTo(f28, f30 - (f29 * f26));
                        canvas2.drawPath(path, paint4);
                        i14 = i16 + 1;
                        i12 = i12;
                    }
                    i11 = i13 + 1;
                    f25 = f26;
                }
                canvas2.drawCircle(f12, f24, 0.18f * f23, paint6);
                f5 = f12;
                fHeight = f24;
                f6 = f23;
            }
            paint4.setColor(color);
            canvas2.restore();
            if (f13 > 0.01f) {
                int i17 = (int) (f13 * f * this.f1995B);
                Paint paint8 = this.f2012u;
                paint8.setAlpha(i17);
                Context context5 = getContext();
                AbstractC3284h.m5897d(context5, "getContext(...)");
                z4 = true;
                float fApplyDimension5 = TypedValue.applyDimension(1, 1.8f, context5.getResources().getDisplayMetrics());
                int iOrdinal3 = this.f2002k.ordinal();
                if (iOrdinal3 == 0) {
                    c2 = 3;
                    canvas2.drawCircle((2 * fApplyDimension5) + rectF.left, fHeight, fApplyDimension5, paint8);
                } else if (iOrdinal3 == 1) {
                    c2 = 3;
                    canvas2.drawCircle(rectF.right - (2 * fApplyDimension5), fHeight, fApplyDimension5, paint8);
                } else if (iOrdinal3 != 2) {
                    c2 = 3;
                    if (iOrdinal3 != 3) {
                        throw new C0017c();
                    }
                    canvas2.drawCircle(f5, rectF.bottom - (2 * fApplyDimension5), fApplyDimension5, paint8);
                } else {
                    c2 = 3;
                    canvas2.drawCircle(f5, (2 * fApplyDimension5) + rectF.top, fApplyDimension5, paint8);
                }
            } else {
                z4 = true;
                c2 = 3;
            }
            i5 = i7 + 1;
            fHeight3 = f6;
            iMo1002b = i8;
            f8 = f;
            f9 = f4;
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        float f = getHorizontal() ? i4 : i5;
        C0409b c0409b = this.f1999F;
        c0409b.getClass();
        if (f < 1.0f) {
            f = 1.0f;
        }
        c0409b.f1989n = f;
        m966d();
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00fd  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float xVelocity;
        int iFindPointerIndex;
        EnumC0430w enumC0430w;
        EnumC0430w enumC0430w2;
        EnumC0430w enumC0430w3;
        EnumC0430w enumC0430w4;
        AbstractC3284h.m5898e(motionEvent, "event");
        C0409b c0409b = this.f1999F;
        float f = c0409b.f1979d;
        RunnableC0104c runnableC0104c = c0409b.f1990o;
        Handler handler = c0409b.f1982g;
        C0020c c0020c = c0409b.f1976a;
        C0411d c0411d = (C0411d) c0020c.f43j;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            c0409b.f1988m = motionEvent.getPointerId(0);
            c0409b.f1985j = motionEvent.getX();
            c0409b.f1986k = motionEvent.getY();
            float x4 = motionEvent.getX();
            float y4 = motionEvent.getY();
            if (!c0409b.f1977b) {
                x4 = y4;
            }
            c0409b.f1987l = x4;
            c0409b.f1984i = EnumC0408a.f1971j;
            VelocityTracker velocityTracker = c0409b.f1983h;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            velocityTrackerObtain.addMovement(motionEvent);
            c0409b.f1983h = velocityTrackerObtain;
            handler.postDelayed(runnableC0104c, c0409b.f1981f);
            float fM961a = c0409b.m961a(motionEvent.getX(), motionEvent.getY());
            ValueAnimator valueAnimator = c0411d.f1997D;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ((C0429v) c0411d.f2017z.get(m962a(c0411d, fM961a).intValue())).m1000a(0.86f, 0.0f);
            return true;
        }
        EnumC0408a enumC0408a = EnumC0408a.f1972k;
        EnumC0408a enumC0408a2 = EnumC0408a.f1970i;
        if (actionMasked == 1) {
            handler.removeCallbacks(runnableC0104c);
            boolean z4 = c0409b.f1984i == enumC0408a;
            VelocityTracker velocityTracker2 = c0409b.f1983h;
            if (velocityTracker2 != null) {
                velocityTracker2.computeCurrentVelocity(1000);
                xVelocity = (c0409b.f1977b ? velocityTracker2.getXVelocity() : velocityTracker2.getYVelocity()) * c0409b.f1978c;
            } else {
                xVelocity = 0.0f;
            }
            int iOrdinal = c0409b.f1984i.ordinal();
            if (iOrdinal == 1) {
                int iIntValue = m962a(c0411d, c0409b.m961a(motionEvent.getX(), motionEvent.getY())).intValue();
                ((C0429v) c0411d.f2017z.get(iIntValue)).m1000a(1.0f, 6.0f);
                c0411d.f2000i.m21i(c0411d.f2004m.f2068g);
                C0020c c0020c2 = c0411d.f2001j;
                EnumC0430w enumC0430w5 = (EnumC0430w) c0411d.f2005n.get(iIntValue);
                c0020c2.getClass();
                AbstractC3284h.m5898e(enumC0430w5, "parameter");
                C0419l c0419l = (C0419l) c0020c2.f43j;
                C0424q c0424q = c0419l.f2050b;
                c0424q.m997e(enumC0430w5);
                C0411d c0411d2 = c0419l.f2055g;
                if (c0411d2 != null) {
                    c0411d2.setActiveParameter((EnumC0430w) c0424q.f2090d.getValue());
                }
                c0419l.m991h();
            } else if (iOrdinal == 2 || iOrdinal == 3) {
                c0020c.m25o(xVelocity, z4);
            } else {
                c0020c.m25o(0.0f, false);
            }
            c0409b.f1984i = enumC0408a2;
            c0409b.f1988m = -1;
            VelocityTracker velocityTracker3 = c0409b.f1983h;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
            }
            c0409b.f1983h = null;
            return true;
        }
        if (actionMasked == 2) {
            int i4 = c0409b.f1988m;
            if (i4 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i4)) >= 0) {
                VelocityTracker velocityTracker4 = c0409b.f1983h;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                float x5 = motionEvent.getX(iFindPointerIndex);
                float y5 = motionEvent.getY(iFindPointerIndex);
                boolean z5 = c0409b.f1977b;
                float f4 = z5 ? x5 : y5;
                float f5 = c0409b.f1985j;
                float f6 = c0409b.f1986k;
                float f7 = f4 - (z5 ? f5 : f6);
                float f8 = z5 ? y5 : x5;
                if (z5) {
                    f5 = f6;
                }
                float f9 = f8 - f5;
                int iOrdinal2 = c0409b.f1984i.ordinal();
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 == 2) {
                        if (!c0409b.f1977b) {
                            x5 = y5;
                        }
                        float f10 = (x5 - c0409b.f1987l) * c0409b.f1978c;
                        m963b(c0411d);
                        c0411d.f2001j.m24m(c0411d.m965c(f10));
                        c0409b.f1987l = x5;
                        return true;
                    }
                    if (iOrdinal2 == 3 && Math.abs(f9) > c0409b.f1980e) {
                        c0409b.f1984i = EnumC0408a.f1974m;
                        C0020c c0020c3 = c0411d.f2000i;
                        int i5 = c0411d.f2004m.f2068g;
                        Vibrator vibrator = (Vibrator) c0020c3.f43j;
                        if (i5 > 0 && vibrator.hasVibrator()) {
                            vibrator.vibrate(VibrationEffect.createPredefined(2));
                        }
                        C0419l c0419l2 = (C0419l) c0411d.f2001j.f43j;
                        C0424q c0424q2 = c0419l2.f2050b;
                        C0870Q c0870q = c0424q2.f2089c;
                        ArrayList arrayList = new ArrayList();
                        Iterator it = EnumC0430w.f2121m.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            enumC0430w = EnumC0430w.f2119k;
                            enumC0430w2 = EnumC0430w.f2118j;
                            enumC0430w3 = EnumC0430w.f2117i;
                            if (!zHasNext) {
                                break;
                            }
                            Object next = it.next();
                            EnumC0430w enumC0430w6 = (EnumC0430w) next;
                            enumC0430w6.getClass();
                            if (enumC0430w6 == enumC0430w3 || enumC0430w6 == enumC0430w2 || enumC0430w6 == enumC0430w) {
                                arrayList.add(next);
                            }
                        }
                        EnumC0430w enumC0430w7 = (EnumC0430w) c0870q.getValue();
                        if (enumC0430w7 == null) {
                            enumC0430w4 = (EnumC0430w) AbstractC2349l.m4547S(arrayList);
                        } else {
                            enumC0430w4 = (enumC0430w7 == enumC0430w3 || enumC0430w7 == enumC0430w2 || enumC0430w7 == enumC0430w) ? enumC0430w7 : null;
                            if (enumC0430w4 == null) {
                                enumC0430w4 = (EnumC0430w) AbstractC2349l.m4547S(arrayList);
                            }
                        }
                        c0870q.m1670f((EnumC0430w) arrayList.get((arrayList.indexOf(enumC0430w4) + 1) % arrayList.size()));
                        c0424q2.m996d();
                        C0411d c0411d3 = c0419l2.f2055g;
                        if (c0411d3 != null) {
                            c0411d3.setActiveParameter((EnumC0430w) c0424q2.f2090d.getValue());
                        }
                        c0419l2.m991h();
                        return true;
                    }
                } else if (Math.abs(f7) > f || Math.abs(f9) > f) {
                    handler.removeCallbacks(runnableC0104c);
                    if (Math.abs(f9) > Math.abs(f7) * 1.4f) {
                        enumC0408a = EnumC0408a.f1973l;
                    }
                    c0409b.f1984i = enumC0408a;
                    if (!c0409b.f1977b) {
                        x5 = y5;
                    }
                    c0409b.f1987l = x5;
                    return true;
                }
                return true;
            }
        } else if (actionMasked == 3) {
            handler.removeCallbacks(runnableC0104c);
            m963b(c0411d);
            c0409b.f1984i = enumC0408a2;
            c0409b.f1988m = -1;
            VelocityTracker velocityTracker5 = c0409b.f1983h;
            if (velocityTracker5 != null) {
                velocityTracker5.recycle();
            }
            c0409b.f1983h = null;
            return true;
        }
        return false;
    }

    public final void setActiveParameter(EnumC0430w enumC0430w) {
        EnumC0430w enumC0430w2 = this.f1998E;
        this.f1998E = enumC0430w;
        C2688a c2688a = this.f2005n;
        c2688a.getClass();
        C2339b c2339b = new C2339b(0, c2688a);
        int i4 = 0;
        while (c2339b.hasNext()) {
            Object next = c2339b.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                AbstractC2350m.m4568F();
                throw null;
            }
            EnumC0430w enumC0430w3 = (EnumC0430w) next;
            ((C0429v) this.f1994A.get(i4)).m1000a(enumC0430w3 == enumC0430w ? 1.0f : 0.0f, 0.0f);
            if (enumC0430w3 == enumC0430w && enumC0430w3 != enumC0430w2) {
                ArrayList arrayList = this.f2017z;
                C0429v c0429v = (C0429v) arrayList.get(i4);
                C2534c c2534c = c0429v.f2116c;
                c2534c.getClass();
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
                }
                if (c2534c.f8757d) {
                    c2534c.m4954a();
                }
                c0429v.f2115b.f3761b = 1.18f;
                c0429v.f2114a.mo64h(Float.valueOf(1.18f));
                ((C0429v) arrayList.get(i4)).m1000a(1.0f, 0.0f);
            }
            i4 = i5;
        }
    }

    public final void setDragInverted(boolean z4) {
        this.f2003l = z4;
        m967e();
    }

    public final void setScreenEdge(EnumC0427t enumC0427t) {
        AbstractC3284h.m5898e(enumC0427t, "value");
        this.f2002k = enumC0427t;
        m967e();
        invalidate();
    }
}
