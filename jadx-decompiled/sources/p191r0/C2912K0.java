package p191r0;

import android.view.View;
import com.lightsourcelabs.droidlab.R;
import p029F3.InterfaceC0620v;
import p035H.C0662E0;
import p035H.C0756x0;
import p043I3.AbstractC0860G;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r0.K0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2912K0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f9984m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0662E0 f9985n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ View f9986o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2912K0(C0662E0 c0662e0, View view, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f9985n = c0662e0;
        this.f9986o = view;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2912K0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2912K0(this.f9985n, this.f9986o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f9984m;
        C2246m c2246m = C2246m.f7694a;
        C0662E0 c0662e0 = this.f9985n;
        View view = this.f9986o;
        try {
            if (i4 == 0) {
                AbstractC3457a.m6026U(obj);
                this.f9984m = 1;
                Object objM1665g = AbstractC0860G.m1665g(c0662e0.f2771r, new C0756x0(2, null), this);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM1665g != enumC2577a) {
                    objM1665g = c2246m;
                }
                if (objM1665g == enumC2577a) {
                    return enumC2577a;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC3457a.m6026U(obj);
            }
            if (AbstractC2925R0.m5583b(view) == c0662e0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return c2246m;
        } catch (Throwable th) {
            if (AbstractC2925R0.m5583b(view) == c0662e0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            throw th;
        }
    }
}
