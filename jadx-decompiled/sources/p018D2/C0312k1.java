package p018D2;

import android.animation.ValueAnimator;
import android.appwidget.AppWidgetHost;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import p216w3.AbstractC3284h;
import p216w3.C3293q;

/* JADX INFO: renamed from: D2.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0312k1 extends FrameLayout {

    /* JADX INFO: renamed from: i */
    public final C0307j1 f1337i;

    /* JADX INFO: renamed from: j */
    public float f1338j;

    /* JADX INFO: renamed from: k */
    public float f1339k;

    /* JADX INFO: renamed from: l */
    public int f1340l;

    /* JADX INFO: renamed from: m */
    public int f1341m;

    /* JADX INFO: renamed from: n */
    public boolean f1342n;

    /* JADX INFO: renamed from: o */
    public final int f1343o;

    /* JADX INFO: renamed from: p */
    public final int f1344p;

    /* JADX INFO: renamed from: q */
    public final long f1345q;

    /* JADX INFO: renamed from: r */
    public final Handler f1346r;

    /* JADX INFO: renamed from: s */
    public Runnable f1347s;

    /* JADX INFO: renamed from: t */
    public boolean f1348t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0312k1(Context context, C0307j1 c0307j1) {
        super(context);
        AbstractC3284h.m5898e(context, "context");
        this.f1337i = c0307j1;
        this.f1343o = ViewConfiguration.get(context).getScaledTouchSlop();
        AppWidgetHost appWidgetHost = C0337p1.f1581a;
        this.f1344p = C0337p1.m762j(context, 24.0f);
        this.f1345q = ViewConfiguration.getLongPressTimeout();
        this.f1346r = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m676a(float f, float f4) {
        int i4 = this.f1344p;
        if (f < i4 || f > getWidth() - i4) {
            return true;
        }
        AppWidgetHost appWidgetHost = C0337p1.f1581a;
        Context context = getContext();
        AbstractC3284h.m5897d(context, "getContext(...)");
        return f4 < ((float) C0337p1.m762j(context, 36.0f)) || f4 > ((float) (getHeight() - i4));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        AbstractC3284h.m5898e(motionEvent, "ev");
        int actionMasked = motionEvent.getActionMasked();
        Handler handler = this.f1346r;
        int i4 = 1;
        C0307j1 c0307j1 = this.f1337i;
        if (actionMasked == 0) {
            AppWidgetHost appWidgetHost = C0337p1.f1581a;
            C0337p1.f1584d = c0307j1.f1290a;
            c0307j1.m675a();
            FrameLayout frameLayout = c0307j1.f1309t;
            if (frameLayout != null) {
                frameLayout.setTranslationX(0.0f);
                frameLayout.setTranslationY(0.0f);
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(1.0f);
                frameLayout.setAlpha(c0307j1.f1299j);
            }
            this.f1338j = motionEvent.getRawX();
            this.f1339k = motionEvent.getRawY();
            WindowManager.LayoutParams layoutParams = c0307j1.f1311v;
            this.f1340l = layoutParams != null ? layoutParams.x : c0307j1.f1295f;
            this.f1341m = layoutParams != null ? layoutParams.y : c0307j1.f1296g;
            this.f1342n = false;
            this.f1348t = m676a(motionEvent.getX(), motionEvent.getY()) || c0307j1.f1314y;
            if (c0307j1.f1314y && !m676a(motionEvent.getX(), motionEvent.getY())) {
                AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
                C0337p1.m763k(c0307j1);
            }
            Runnable runnable2 = this.f1347s;
            if (runnable2 != null) {
                handler.removeCallbacks(runnable2);
            }
            RunnableC0287f1 runnableC0287f1 = new RunnableC0287f1(this, i4);
            this.f1347s = runnableC0287f1;
            handler.postDelayed(runnableC0287f1, this.f1345q);
            if (this.f1348t && c0307j1.f1314y) {
                AppWidgetHost appWidgetHost3 = C0337p1.f1581a;
                C0337p1.m738E(c0307j1);
            }
        } else if (actionMasked == 1) {
            runnable = this.f1347s;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            this.f1347s = null;
            this.f1348t = false;
        } else {
            if (actionMasked == 2) {
                if (!this.f1342n) {
                    if (Math.hypot(motionEvent.getRawX() - this.f1338j, motionEvent.getRawY() - this.f1339k) > this.f1343o) {
                        Runnable runnable3 = this.f1347s;
                        if (runnable3 != null) {
                            handler.removeCallbacks(runnable3);
                        }
                        if (this.f1348t || c0307j1.f1314y) {
                            AppWidgetHost appWidgetHost4 = C0337p1.f1581a;
                            C0337p1.m753a(c0307j1);
                            this.f1342n = true;
                            c0307j1.f1305p = EnumC0317l1.f1403l;
                            Context context = getContext();
                            AbstractC3284h.m5897d(context, "getContext(...)");
                            C0337p1.m747N(context, true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                return true;
            }
            if (actionMasked == 3) {
                runnable = this.f1347s;
                if (runnable != null) {
                    handler.removeCallbacks(runnable);
                }
                this.f1347s = null;
                this.f1348t = false;
            }
        }
        return this.f1342n;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0224  */
    /* JADX WARN: Code duplicated, block: B:125:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:54:0x0115  */
    /* JADX WARN: Code duplicated, block: B:56:0x011b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0128  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:63:0x0170  */
    /* JADX WARN: Code duplicated, block: B:64:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0175  */
    /* JADX WARN: Code duplicated, block: B:68:0x0184  */
    /* JADX WARN: Code duplicated, block: B:69:0x0187  */
    /* JADX WARN: Code duplicated, block: B:70:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:95:0x020b  */
    /* JADX WARN: Code duplicated, block: B:97:0x020f  */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01c7, code lost:
    
        if (android.provider.Settings.Global.getFloat(r8.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.05f) goto L93;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        boolean z4;
        boolean z5;
        boolean z6;
        EnumC0317l1 enumC0317l1;
        Context context;
        final Context context2;
        int i4;
        final int i5;
        final int i6;
        int i7;
        int iM762j;
        final C3293q c3293q;
        final C3293q c3293q2;
        int i8;
        int i9;
        int iM762j2;
        long j4;
        int i10;
        int i11;
        WindowManager.LayoutParams layoutParams;
        float f;
        Context context3;
        AbstractC3284h.m5898e(motionEvent, "ev");
        final C0307j1 c0307j1 = this.f1337i;
        if (c0307j1.f1314y) {
            AppWidgetHost appWidgetHost = C0337p1.f1581a;
            C0337p1.m738E(c0307j1);
        }
        int actionMasked = motionEvent.getActionMasked();
        Handler handler = this.f1346r;
        if (actionMasked == 0) {
            c0307j1.m675a();
            this.f1338j = motionEvent.getRawX();
            this.f1339k = motionEvent.getRawY();
            WindowManager.LayoutParams layoutParams2 = c0307j1.f1311v;
            this.f1340l = layoutParams2 != null ? layoutParams2.x : c0307j1.f1295f;
            this.f1341m = layoutParams2 != null ? layoutParams2.y : c0307j1.f1296g;
            this.f1342n = false;
            if (this.f1347s != null) {
                return true;
            }
            RunnableC0287f1 runnableC0287f1 = new RunnableC0287f1(this, 2);
            this.f1347s = runnableC0287f1;
            handler.postDelayed(runnableC0287f1, this.f1345q);
            return true;
        }
        if (actionMasked == 1) {
            runnable = this.f1347s;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            z4 = this.f1342n;
            this.f1342n = false;
            this.f1348t = false;
            this.f1338j = 0.0f;
            this.f1339k = 0.0f;
            this.f1340l = 0;
            this.f1341m = 0;
            if (z4) {
                if (C0337p1.f1589i) {
                    z5 = true;
                } else {
                    AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
                    context3 = getContext();
                    AbstractC3284h.m5897d(context3, "getContext(...)");
                    if (C0337p1.m778z(context3, motionEvent.getRawX(), motionEvent.getRawY(), c0307j1)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
                C0337p1.f1589i = false;
                AppWidgetHost appWidgetHost3 = C0337p1.f1581a;
                Context context4 = getContext();
                AbstractC3284h.m5897d(context4, "getContext(...)");
                C0337p1.m774v(context4);
                if (z5) {
                    if (c0307j1.f1304o) {
                        Context context5 = getContext();
                        AbstractC3284h.m5897d(context5, "getContext(...)");
                        C0337p1.m751R(context5);
                    }
                    Context context6 = getContext();
                    AbstractC3284h.m5897d(context6, "getContext(...)");
                    C0337p1.m754b(context6, c0307j1);
                    return true;
                }
                z6 = c0307j1.f1302m;
                enumC0317l1 = EnumC0317l1.f1401j;
                if (z6) {
                    context = getContext();
                    AbstractC3284h.m5897d(context, "getContext(...)");
                    if (!C0337p1.m777y(context)) {
                        context2 = getContext();
                        AbstractC3284h.m5897d(context2, "getContext(...)");
                        if (!C0337p1.m777y(context2)) {
                            DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                            i4 = displayMetrics.widthPixels;
                            int i12 = displayMetrics.heightPixels;
                            i5 = c0307j1.f1295f;
                            i6 = c0307j1.f1296g;
                            i7 = c0307j1.f1297h;
                            int i13 = c0307j1.f1298i;
                            iM762j = C0337p1.m762j(context2, 64.0f);
                            c3293q = new C3293q();
                            c3293q.f11162i = i5;
                            c3293q2 = new C3293q();
                            c3293q2.f11162i = i6;
                            i8 = i4 - (i5 + i7);
                            i9 = i12 - (i6 + i13);
                            if (i5 < iM762j) {
                                c3293q.f11162i = 0;
                            } else if (i8 < iM762j) {
                                c3293q.f11162i = i4 - i7;
                            }
                            iM762j2 = (i12 - i13) - C0337p1.m762j(context2, 16.0f);
                            if (i6 < iM762j) {
                                c3293q2.f11162i = 0;
                            } else if (i9 < iM762j) {
                                c3293q2.f11162i = iM762j2 >= 0 ? iM762j2 : 0;
                            }
                            if (c3293q.f11162i != i5 && c3293q2.f11162i == i6) {
                                c0307j1.f1305p = enumC0317l1;
                                C0337p1.m745L(context2, c0307j1);
                                return true;
                            }
                            j4 = 280;
                            try {
                                f = Settings.Global.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f);
                                if (f <= 0.05f) {
                                    j4 = 0;
                                } else {
                                    j4 = (long) (280 * f);
                                }
                            } catch (Exception unused) {
                            }
                            if (j4 > 0) {
                            }
                            i10 = c3293q.f11162i;
                            c0307j1.f1295f = i10;
                            i11 = c3293q2.f11162i;
                            c0307j1.f1296g = i11;
                            layoutParams = c0307j1.f1311v;
                            if (layoutParams != null) {
                                layoutParams.x = i10;
                            }
                            if (layoutParams != null) {
                                layoutParams.y = i11;
                            }
                            try {
                                ((WindowManager) C0337p1.m773u(context2).f7683i).updateViewLayout(c0307j1.f1308s, c0307j1.f1311v);
                            } catch (Exception unused2) {
                            }
                            if (c0307j1.f1304o) {
                                C0337p1.m751R(context2);
                            }
                            c0307j1.f1305p = enumC0317l1;
                            C0337p1.m745L(context2, c0307j1);
                            return true;
                        }
                    }
                }
                c0307j1.f1305p = enumC0317l1;
                Context context7 = getContext();
                AbstractC3284h.m5897d(context7, "getContext(...)");
                C0337p1.m745L(context7, c0307j1);
                return true;
            }
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
            runnable = this.f1347s;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            z4 = this.f1342n;
            this.f1342n = false;
            this.f1348t = false;
            this.f1338j = 0.0f;
            this.f1339k = 0.0f;
            this.f1340l = 0;
            this.f1341m = 0;
            if (z4) {
                if (C0337p1.f1589i) {
                    AppWidgetHost appWidgetHost4 = C0337p1.f1581a;
                    context3 = getContext();
                    AbstractC3284h.m5897d(context3, "getContext(...)");
                    if (C0337p1.m778z(context3, motionEvent.getRawX(), motionEvent.getRawY(), c0307j1)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = true;
                }
                C0337p1.f1589i = false;
                AppWidgetHost appWidgetHost5 = C0337p1.f1581a;
                Context context8 = getContext();
                AbstractC3284h.m5897d(context8, "getContext(...)");
                C0337p1.m774v(context8);
                if (z5) {
                    if (c0307j1.f1304o) {
                        Context context9 = getContext();
                        AbstractC3284h.m5897d(context9, "getContext(...)");
                        C0337p1.m751R(context9);
                    }
                    Context context10 = getContext();
                    AbstractC3284h.m5897d(context10, "getContext(...)");
                    C0337p1.m754b(context10, c0307j1);
                    return true;
                }
                z6 = c0307j1.f1302m;
                enumC0317l1 = EnumC0317l1.f1401j;
                if (z6) {
                    context = getContext();
                    AbstractC3284h.m5897d(context, "getContext(...)");
                    if (!C0337p1.m777y(context)) {
                        context2 = getContext();
                        AbstractC3284h.m5897d(context2, "getContext(...)");
                        if (!C0337p1.m777y(context2)) {
                            DisplayMetrics displayMetrics2 = context2.getResources().getDisplayMetrics();
                            i4 = displayMetrics2.widthPixels;
                            int i14 = displayMetrics2.heightPixels;
                            i5 = c0307j1.f1295f;
                            i6 = c0307j1.f1296g;
                            i7 = c0307j1.f1297h;
                            int i15 = c0307j1.f1298i;
                            iM762j = C0337p1.m762j(context2, 64.0f);
                            c3293q = new C3293q();
                            c3293q.f11162i = i5;
                            c3293q2 = new C3293q();
                            c3293q2.f11162i = i6;
                            i8 = i4 - (i5 + i7);
                            i9 = i14 - (i6 + i15);
                            if (i5 < iM762j) {
                                c3293q.f11162i = 0;
                            } else if (i8 < iM762j) {
                                c3293q.f11162i = i4 - i7;
                            }
                            iM762j2 = (i14 - i15) - C0337p1.m762j(context2, 16.0f);
                            if (i6 < iM762j) {
                                c3293q2.f11162i = 0;
                            } else if (i9 < iM762j) {
                                c3293q2.f11162i = iM762j2 >= 0 ? iM762j2 : 0;
                            }
                            if (c3293q.f11162i != i5) {
                            }
                            j4 = 280;
                            f = Settings.Global.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f);
                            if (f <= 0.05f) {
                                j4 = 0;
                            } else {
                                j4 = (long) (280 * f);
                            }
                            if (j4 > 0) {
                            }
                            i10 = c3293q.f11162i;
                            c0307j1.f1295f = i10;
                            i11 = c3293q2.f11162i;
                            c0307j1.f1296g = i11;
                            layoutParams = c0307j1.f1311v;
                            if (layoutParams != null) {
                                layoutParams.x = i10;
                            }
                            if (layoutParams != null) {
                                layoutParams.y = i11;
                            }
                            ((WindowManager) C0337p1.m773u(context2).f7683i).updateViewLayout(c0307j1.f1308s, c0307j1.f1311v);
                            if (c0307j1.f1304o) {
                                C0337p1.m751R(context2);
                            }
                            c0307j1.f1305p = enumC0317l1;
                            C0337p1.m745L(context2, c0307j1);
                            return true;
                        }
                    }
                }
                c0307j1.f1305p = enumC0317l1;
                Context context11 = getContext();
                AbstractC3284h.m5897d(context11, "getContext(...)");
                C0337p1.m745L(context11, c0307j1);
                return true;
            }
        } else {
            int rawX = (int) (motionEvent.getRawX() - this.f1338j);
            int rawY = (int) (motionEvent.getRawY() - this.f1339k);
            if (!this.f1342n && Math.hypot(rawX, rawY) > this.f1343o) {
                Runnable runnable2 = this.f1347s;
                if (runnable2 != null) {
                    handler.removeCallbacks(runnable2);
                }
                if (this.f1348t || c0307j1.f1314y) {
                    AppWidgetHost appWidgetHost6 = C0337p1.f1581a;
                    C0337p1.m753a(c0307j1);
                    this.f1342n = true;
                    c0307j1.f1305p = EnumC0317l1.f1403l;
                    Context context12 = getContext();
                    AbstractC3284h.m5897d(context12, "getContext(...)");
                    C0337p1.m747N(context12, true);
                }
            }
            if (this.f1342n) {
                int i16 = this.f1340l + rawX;
                int i17 = this.f1341m + rawY;
                c0307j1.f1295f = i16;
                c0307j1.f1296g = i17;
                WindowManager.LayoutParams layoutParams3 = c0307j1.f1311v;
                if (layoutParams3 != null) {
                    layoutParams3.x = i16;
                    layoutParams3.y = i17;
                    try {
                        AppWidgetHost appWidgetHost7 = C0337p1.f1581a;
                        Context context13 = getContext();
                        AbstractC3284h.m5897d(context13, "getContext(...)");
                        ((WindowManager) C0337p1.m773u(context13).f7683i).updateViewLayout(this, layoutParams3);
                    } catch (Exception unused3) {
                    }
                }
                AppWidgetHost appWidgetHost8 = C0337p1.f1581a;
                Context context14 = getContext();
                AbstractC3284h.m5897d(context14, "getContext(...)");
                C0337p1.m756d(context14, motionEvent.getRawX(), motionEvent.getRawY(), c0307j1);
                return true;
            }
        }
        return true;
        c0307j1.f1305p = EnumC0317l1.f1405n;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j4);
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator(0.4f));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: D2.e1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Context context15 = context2;
                AbstractC3284h.m5898e(valueAnimator, "va");
                float animatedFraction = valueAnimator.getAnimatedFraction();
                int i18 = i5;
                int i19 = (int) (((c3293q.f11162i - i18) * animatedFraction) + i18);
                int i20 = i6;
                int i21 = (int) (((c3293q2.f11162i - i20) * animatedFraction) + i20);
                C0307j1 c0307j2 = c0307j1;
                c0307j2.f1295f = i19;
                c0307j2.f1296g = i21;
                WindowManager.LayoutParams layoutParams4 = c0307j2.f1311v;
                if (layoutParams4 != null) {
                    layoutParams4.x = i19;
                    layoutParams4.y = i21;
                    try {
                        AppWidgetHost appWidgetHost9 = C0337p1.f1581a;
                        ((WindowManager) C0337p1.m773u(context15).f7683i).updateViewLayout(c0307j2.f1308s, layoutParams4);
                    } catch (Exception unused4) {
                    }
                }
            }
        });
        valueAnimatorOfFloat.addListener(new C0332o1(c0307j1, c3293q, c3293q2, context2));
        c0307j1.f1306q = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        if (this.f1342n) {
            return;
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }
}
