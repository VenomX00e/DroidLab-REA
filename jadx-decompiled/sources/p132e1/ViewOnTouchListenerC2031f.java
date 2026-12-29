package p132e1;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import java.lang.reflect.Field;
import p013C2.RunnableC0136w;
import p113a1.AbstractC1583A;
import p162l.AbstractC2513z;

/* JADX INFO: renamed from: e1.f */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC2031f implements View.OnTouchListener {

    /* JADX INFO: renamed from: z */
    public static final int f7035z = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: i */
    public final C2026a f7036i;

    /* JADX INFO: renamed from: j */
    public final AccelerateInterpolator f7037j;

    /* JADX INFO: renamed from: k */
    public final AbstractC2513z f7038k;

    /* JADX INFO: renamed from: l */
    public RunnableC0136w f7039l;

    /* JADX INFO: renamed from: m */
    public final float[] f7040m;

    /* JADX INFO: renamed from: n */
    public final float[] f7041n;

    /* JADX INFO: renamed from: o */
    public final int f7042o;

    /* JADX INFO: renamed from: p */
    public final int f7043p;

    /* JADX INFO: renamed from: q */
    public final float[] f7044q;

    /* JADX INFO: renamed from: r */
    public final float[] f7045r;

    /* JADX INFO: renamed from: s */
    public final float[] f7046s;

    /* JADX INFO: renamed from: t */
    public boolean f7047t;

    /* JADX INFO: renamed from: u */
    public boolean f7048u;

    /* JADX INFO: renamed from: v */
    public boolean f7049v;

    /* JADX INFO: renamed from: w */
    public boolean f7050w;

    /* JADX INFO: renamed from: x */
    public boolean f7051x;

    /* JADX INFO: renamed from: y */
    public final AbstractC2513z f7052y;

    public ViewOnTouchListenerC2031f(AbstractC2513z abstractC2513z) {
        C2026a c2026a = new C2026a();
        c2026a.f7029e = Long.MIN_VALUE;
        c2026a.f7031g = -1L;
        c2026a.f7030f = 0L;
        this.f7036i = c2026a;
        this.f7037j = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f7040m = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f7041n = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f7044q = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f7045r = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f7046s = fArr5;
        this.f7038k = abstractC2513z;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f4 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f4;
        fArr5[1] = f4;
        float f5 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f5;
        fArr4[1] = f5;
        this.f7042o = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f7043p = f7035z;
        c2026a.f7025a = 500;
        c2026a.f7026b = 500;
        this.f7052y = abstractC2513z;
    }

    /* JADX INFO: renamed from: b */
    public static float m4273b(float f, float f4, float f5) {
        if (f > f5) {
            return f5;
        }
        return f < f4 ? f4 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX INFO: renamed from: a */
    public final float m4274a(float f, float f4, float f5, int i4) {
        float fM4273b;
        float interpolation;
        float fM4273b2 = m4273b(this.f7040m[i4] * f4, 0.0f, this.f7041n[i4]);
        float fM4275c = m4275c(f4 - f, fM4273b2) - m4275c(f, fM4273b2);
        AccelerateInterpolator accelerateInterpolator = this.f7037j;
        if (fM4275c >= 0.0f) {
            if (fM4275c > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fM4275c);
            } else {
                fM4273b = 0.0f;
            }
            if (fM4273b == 0.0f) {
                return 0.0f;
            }
            float f6 = this.f7044q[i4];
            float f7 = this.f7045r[i4];
            float f8 = this.f7046s[i4];
            float f9 = f6 * f5;
            return fM4273b > 0.0f ? m4273b(fM4273b * f9, f7, f8) : -m4273b((-fM4273b) * f9, f7, f8);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fM4275c);
        fM4273b = m4273b(interpolation, -1.0f, 1.0f);
        if (fM4273b == 0.0f) {
            return 0.0f;
        }
        float f10 = this.f7044q[i4];
        float f11 = this.f7045r[i4];
        float f12 = this.f7046s[i4];
        float f13 = f10 * f5;
        if (fM4273b > 0.0f) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final float m4275c(float f, float f4) {
        if (f4 != 0.0f) {
            int i4 = this.f7042o;
            if (i4 == 0 || i4 == 1) {
                if (f < f4) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f4);
                    }
                    if (this.f7050w && i4 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i4 == 2 && f < 0.0f) {
                return f / (-f4);
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final void m4276d() {
        int i4 = 0;
        if (this.f7048u) {
            this.f7050w = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        C2026a c2026a = this.f7036i;
        int i5 = (int) (jCurrentAnimationTimeMillis - c2026a.f7029e);
        int i6 = c2026a.f7026b;
        if (i5 > i6) {
            i4 = i6;
        } else if (i5 >= 0) {
            i4 = i5;
        }
        c2026a.f7033i = i4;
        c2026a.f7032h = c2026a.m4264a(jCurrentAnimationTimeMillis);
        c2026a.f7031g = jCurrentAnimationTimeMillis;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4277e() {
        AbstractC2513z abstractC2513z;
        int count;
        C2026a c2026a = this.f7036i;
        float f = c2026a.f7028d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(c2026a.f7027c);
        if (iAbs != 0 && (count = (abstractC2513z = this.f7052y).getCount()) != 0) {
            int childCount = abstractC2513z.getChildCount();
            int firstVisiblePosition = abstractC2513z.getFirstVisiblePosition();
            int i4 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && abstractC2513z.getChildAt(0).getTop() >= 0)) : !(i4 >= count && abstractC2513z.getChildAt(childCount - 1).getBottom() <= abstractC2513z.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i4;
        if (this.f7051x) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                m4276d();
                return false;
            }
            this.f7049v = true;
            this.f7047t = false;
            float x4 = motionEvent.getX();
            float width = view.getWidth();
            AbstractC2513z abstractC2513z = this.f7038k;
            float fM4274a = m4274a(x4, width, abstractC2513z.getWidth(), 0);
            float fM4274a2 = m4274a(motionEvent.getY(), view.getHeight(), abstractC2513z.getHeight(), 1);
            C2026a c2026a = this.f7036i;
            c2026a.f7027c = fM4274a;
            c2026a.f7028d = fM4274a2;
            if (!this.f7050w && m4277e()) {
                if (this.f7039l == null) {
                    this.f7039l = new RunnableC0136w(8, this);
                }
                this.f7050w = true;
                this.f7048u = true;
                if (this.f7047t || (i4 = this.f7043p) <= 0) {
                    this.f7039l.run();
                } else {
                    RunnableC0136w runnableC0136w = this.f7039l;
                    long j4 = i4;
                    Field field = AbstractC1583A.f5416a;
                    abstractC2513z.postOnAnimationDelayed(runnableC0136w, j4);
                }
                this.f7047t = true;
            }
        }
        return false;
    }
}
