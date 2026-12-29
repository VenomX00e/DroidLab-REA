package p191r0;

import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.EnumC1774n;
import androidx.lifecycle.InterfaceC1781u;
import androidx.lifecycle.InterfaceC1783w;
import com.lightsourcelabs.droidlab.R;
import p035H.C0721g;
import p035H.C0753w;
import p035H.InterfaceC0745s;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: r0.V0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2933V0 implements InterfaceC0745s, InterfaceC1781u {

    /* JADX INFO: renamed from: i */
    public final C2974r f10044i;

    /* JADX INFO: renamed from: j */
    public final C0753w f10045j;

    /* JADX INFO: renamed from: k */
    public boolean f10046k;

    /* JADX INFO: renamed from: l */
    public AbstractC1776p f10047l;

    /* JADX INFO: renamed from: m */
    public InterfaceC3206e f10048m = AbstractC2939Z.f10057a;

    public C2933V0(C2974r c2974r, C0753w c0753w) {
        this.f10044i = c2974r;
        this.f10045j = c0753w;
    }

    @Override // androidx.lifecycle.InterfaceC1781u
    /* JADX INFO: renamed from: b */
    public final void mo3574b(InterfaceC1783w interfaceC1783w, EnumC1774n enumC1774n) {
        if (enumC1774n == EnumC1774n.ON_DESTROY) {
            m5584e();
        } else {
            if (enumC1774n != EnumC1774n.ON_CREATE || this.f10046k) {
                return;
            }
            m5585f(this.f10048m);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5584e() {
        if (!this.f10046k) {
            this.f10046k = true;
            this.f10044i.getView().setTag(R.id.wrapped_composition_tag, null);
            AbstractC1776p abstractC1776p = this.f10047l;
            if (abstractC1776p != null) {
                abstractC1776p.mo3598b(this);
            }
        }
        this.f10045j.m1516l();
    }

    /* JADX INFO: renamed from: f */
    public final void m5585f(InterfaceC3206e interfaceC3206e) {
        this.f10044i.setOnViewTreeOwnersAvailable(new C0721g(this, 18, interfaceC3206e));
    }
}
