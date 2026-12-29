package p018D2;

import android.animation.ValueAnimator;
import android.appwidget.AppWidgetHostView;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import p013C2.RunnableC0104c;

/* JADX INFO: renamed from: D2.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0307j1 {

    /* JADX INFO: renamed from: A */
    public RunnableC0104c f1288A;

    /* JADX INFO: renamed from: B */
    public boolean f1289B;

    /* JADX INFO: renamed from: a */
    public final String f1290a;

    /* JADX INFO: renamed from: b */
    public final int f1291b;

    /* JADX INFO: renamed from: c */
    public String f1292c;

    /* JADX INFO: renamed from: d */
    public String f1293d;

    /* JADX INFO: renamed from: e */
    public final String f1294e;

    /* JADX INFO: renamed from: f */
    public int f1295f;

    /* JADX INFO: renamed from: g */
    public int f1296g;

    /* JADX INFO: renamed from: h */
    public int f1297h;

    /* JADX INFO: renamed from: i */
    public int f1298i;

    /* JADX INFO: renamed from: j */
    public float f1299j;

    /* JADX INFO: renamed from: l */
    public boolean f1301l;

    /* JADX INFO: renamed from: m */
    public boolean f1302m;

    /* JADX INFO: renamed from: n */
    public boolean f1303n;

    /* JADX INFO: renamed from: o */
    public boolean f1304o;

    /* JADX INFO: renamed from: q */
    public ValueAnimator f1306q;

    /* JADX INFO: renamed from: r */
    public AppWidgetHostView f1307r;

    /* JADX INFO: renamed from: s */
    public C0312k1 f1308s;

    /* JADX INFO: renamed from: t */
    public FrameLayout f1309t;

    /* JADX INFO: renamed from: u */
    public GradientDrawable f1310u;

    /* JADX INFO: renamed from: v */
    public WindowManager.LayoutParams f1311v;

    /* JADX INFO: renamed from: w */
    public FrameLayout f1312w;

    /* JADX INFO: renamed from: x */
    public WindowManager.LayoutParams f1313x;

    /* JADX INFO: renamed from: y */
    public boolean f1314y;

    /* JADX INFO: renamed from: z */
    public FrameLayout f1315z;

    /* JADX INFO: renamed from: k */
    public boolean f1300k = false;

    /* JADX INFO: renamed from: p */
    public EnumC0317l1 f1305p = EnumC0317l1.f1400i;

    public C0307j1(String str, int i4, String str2, String str3, String str4, int i5, int i6, int i7, int i8, float f, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f1290a = str;
        this.f1291b = i4;
        this.f1292c = str2;
        this.f1293d = str3;
        this.f1294e = str4;
        this.f1295f = i5;
        this.f1296g = i6;
        this.f1297h = i7;
        this.f1298i = i8;
        this.f1299j = f;
        this.f1301l = z4;
        this.f1302m = z5;
        this.f1303n = z6;
        this.f1304o = z7;
    }

    /* JADX INFO: renamed from: a */
    public final void m675a() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate4;
        ValueAnimator valueAnimator = this.f1306q;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        this.f1306q = null;
        C0312k1 c0312k1 = this.f1308s;
        if (c0312k1 != null && (viewPropertyAnimatorAnimate4 = c0312k1.animate()) != null) {
            viewPropertyAnimatorAnimate4.cancel();
        }
        FrameLayout frameLayout = this.f1309t;
        if (frameLayout != null && (viewPropertyAnimatorAnimate3 = frameLayout.animate()) != null) {
            viewPropertyAnimatorAnimate3.cancel();
        }
        FrameLayout frameLayout2 = this.f1312w;
        if (frameLayout2 != null && (viewPropertyAnimatorAnimate2 = frameLayout2.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        FrameLayout frameLayout3 = this.f1315z;
        if (frameLayout3 == null || (viewPropertyAnimatorAnimate = frameLayout3.animate()) == null) {
            return;
        }
        viewPropertyAnimatorAnimate.cancel();
    }
}
