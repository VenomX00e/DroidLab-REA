package p018D2;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.AbstractC1750N;
import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.C1758W;
import androidx.lifecycle.C1785y;
import androidx.lifecycle.EnumC1775o;
import androidx.lifecycle.InterfaceC1759X;
import androidx.lifecycle.InterfaceC1783w;
import com.lightsourcelabs.droidlab.R;
import p103Y.C1476r;
import p216w3.AbstractC3284h;
import p229z1.C3493e;
import p229z1.InterfaceC3494f;

/* JADX INFO: renamed from: D2.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0296h0 extends FrameLayout implements InterfaceC1783w, InterfaceC3494f, InterfaceC1759X {

    /* JADX INFO: renamed from: i */
    public final C1785y f1209i;

    /* JADX INFO: renamed from: j */
    public final C1476r f1210j;

    /* JADX INFO: renamed from: k */
    public final C1758W f1211k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0296h0(Context context) {
        super(context);
        AbstractC3284h.m5898e(context, "context");
        C1785y c1785y = new C1785y(this);
        this.f1209i = c1785y;
        C1476r c1476r = new C1476r(this);
        this.f1210j = c1476r;
        this.f1211k = new C1758W();
        c1785y.m3601d("setCurrentState");
        c1785y.m3603f(EnumC1775o.f6124j);
        c1476r.m2609e(null);
        AbstractC1750N.m3582g(this, this);
        setTag(R.id.view_tree_saved_state_registry_owner, this);
        setTag(R.id.view_tree_view_model_store_owner, this);
    }

    @Override // androidx.lifecycle.InterfaceC1783w
    public AbstractC1776p getLifecycle() {
        return this.f1209i;
    }

    @Override // p229z1.InterfaceC3494f
    public C3493e getSavedStateRegistry() {
        return (C3493e) this.f1210j.f5153c;
    }

    @Override // androidx.lifecycle.InterfaceC1759X
    public C1758W getViewModelStore() {
        return this.f1211k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EnumC1775o enumC1775o = EnumC1775o.f6126l;
        C1785y c1785y = this.f1209i;
        c1785y.m3604g(enumC1775o);
        c1785y.m3604g(EnumC1775o.f6127m);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f1209i.m3604g(EnumC1775o.f6123i);
        this.f1211k.m3590a();
        super.onDetachedFromWindow();
    }
}
