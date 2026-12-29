package p018D2;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.C3293q;
import p216w3.C3295s;

/* JADX INFO: renamed from: D2.X1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0250X1 implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0343q2 f989i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f990j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0323m2 f991k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C3295s f992l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C3293q f993m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ FrameLayout f994n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ TextView f995o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ View f996p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ SharedPreferences f997q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C0313k2 f998r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f999s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ boolean f1000t;

    public /* synthetic */ C0250X1(C0343q2 c0343q2, Context context, C0323m2 c0323m2, C3295s c3295s, C3293q c3293q, FrameLayout frameLayout, TextView textView, View view, SharedPreferences sharedPreferences, C0313k2 c0313k2, int i4, boolean z4) {
        this.f989i = c0343q2;
        this.f990j = context;
        this.f991k = c0323m2;
        this.f992l = c3295s;
        this.f993m = c3293q;
        this.f994n = frameLayout;
        this.f995o = textView;
        this.f996p = view;
        this.f997q = sharedPreferences;
        this.f998r = c0313k2;
        this.f999s = i4;
        this.f1000t = z4;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        C0343q2 c0343q2 = this.f989i;
        Context context = this.f990j;
        C0313k2 c0313k2M815l = c0343q2.m815l(context);
        int i4 = c0313k2M815l.f1350b;
        C0323m2 c0323m2 = this.f991k;
        c0323m2.removeAllViews();
        View viewM808p = C0343q2.m808p(c0343q2, this.f997q, context, this.f998r, this.f999s, this.f1000t, this.f993m.f11162i);
        this.f992l.f11164i = viewM808p;
        c0323m2.addView(viewM808p);
        FrameLayout frameLayout = this.f994n;
        Drawable background = frameLayout.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(c0313k2M815l.f1353e);
        }
        View childAt = frameLayout.getChildAt(0);
        ImageView imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
        if (imageView != null) {
            imageView.setColorFilter(c0313k2M815l.f1349a ? Color.parseColor("#1C1C1F") : i4);
        }
        this.f995o.setTextColor(i4);
        this.f996p.setBackgroundColor(c0313k2M815l.f1352d);
        return C2246m.f7694a;
    }
}
