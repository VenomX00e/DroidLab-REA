package p023E2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import p003A2.C0020c;
import p013C2.RunnableC0104c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: E2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0409b {

    /* JADX INFO: renamed from: a */
    public final C0020c f1976a;

    /* JADX INFO: renamed from: b */
    public boolean f1977b;

    /* JADX INFO: renamed from: c */
    public float f1978c;

    /* JADX INFO: renamed from: d */
    public final float f1979d;

    /* JADX INFO: renamed from: e */
    public final float f1980e;

    /* JADX INFO: renamed from: f */
    public final long f1981f;

    /* JADX INFO: renamed from: g */
    public final Handler f1982g;

    /* JADX INFO: renamed from: h */
    public VelocityTracker f1983h;

    /* JADX INFO: renamed from: i */
    public EnumC0408a f1984i;

    /* JADX INFO: renamed from: j */
    public float f1985j;

    /* JADX INFO: renamed from: k */
    public float f1986k;

    /* JADX INFO: renamed from: l */
    public float f1987l;

    /* JADX INFO: renamed from: m */
    public int f1988m;

    /* JADX INFO: renamed from: n */
    public float f1989n;

    /* JADX INFO: renamed from: o */
    public final RunnableC0104c f1990o;

    public C0409b(Context context, C0020c c0020c) {
        AbstractC3284h.m5898e(context, "context");
        this.f1976a = c0020c;
        this.f1978c = -1.0f;
        this.f1979d = TypedValue.applyDimension(1, 8.0f, context.getResources().getDisplayMetrics());
        this.f1980e = TypedValue.applyDimension(1, 36.0f, context.getResources().getDisplayMetrics());
        this.f1981f = ViewConfiguration.getLongPressTimeout();
        this.f1982g = new Handler(Looper.getMainLooper());
        this.f1984i = EnumC0408a.f1970i;
        this.f1988m = -1;
        this.f1989n = 1.0f;
        this.f1990o = new RunnableC0104c(13, this);
    }

    /* JADX INFO: renamed from: a */
    public final float m961a(float f, float f4) {
        if (!this.f1977b) {
            f = f4;
        }
        return AbstractC3457a.m6058o(f / this.f1989n, 0.0f, 1.0f);
    }
}
