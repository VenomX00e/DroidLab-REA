package p162l;

import android.content.Context;
import android.view.View;
import com.lightsourcelabs.droidlab.R;
import p157k.AbstractC2373k;
import p157k.C2375m;
import p157k.MenuC2371i;
import p157k.SubMenuC2381s;
import p158k0.C2396o;

/* JADX INFO: renamed from: l.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2475d extends C2375m {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f8565l = 1;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C2481g f8566m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2475d(C2481g c2481g, Context context, MenuC2371i menuC2371i, View view) {
        super(context, menuC2371i, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.f8566m = c2481g;
        this.f8250f = 8388613;
        C2396o c2396o = c2481g.f8596D;
        this.f8252h = c2396o;
        AbstractC2373k abstractC2373k = this.f8253i;
        if (abstractC2373k != null) {
            abstractC2373k.mo4652h(c2396o);
        }
    }

    @Override // p157k.C2375m
    /* JADX INFO: renamed from: c */
    public final void mo4696c() {
        switch (this.f8565l) {
            case 0:
                C2481g c2481g = this.f8566m;
                c2481g.f8593A = null;
                c2481g.getClass();
                super.mo4696c();
                break;
            default:
                C2481g c2481g2 = this.f8566m;
                MenuC2371i menuC2371i = c2481g2.f8599k;
                if (menuC2371i != null) {
                    menuC2371i.m4668c(true);
                }
                c2481g2.f8614z = null;
                super.mo4696c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2475d(C2481g c2481g, Context context, SubMenuC2381s subMenuC2381s, View view) {
        super(context, subMenuC2381s, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.f8566m = c2481g;
        if ((subMenuC2381s.f8276w.f8240x & 32) != 32) {
            View view2 = c2481g.f8604p;
            this.f8249e = view2 == null ? c2481g.f8603o : view2;
        }
        C2396o c2396o = c2481g.f8596D;
        this.f8252h = c2396o;
        AbstractC2373k abstractC2373k = this.f8253i;
        if (abstractC2373k != null) {
            abstractC2373k.mo4652h(c2396o);
        }
    }
}
