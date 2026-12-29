package p137f3;

import android.content.Context;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p158k0.C2396o;
import p164l1.C2521d;
import p164l1.C2525h;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.B */
/* JADX INFO: loaded from: classes.dex */
public final class C2087B extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f7237m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f7238n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2095J f7239o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f7240p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2087B(String str, C2095J c2095j, boolean z4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7238n = str;
        this.f7239o = c2095j;
        this.f7240p = z4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2087B) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2087B(this.f7238n, this.f7239o, this.f7240p, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f7237m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C2521d c2521d = new C2521d(this.f7238n);
            Context context = this.f7239o.f7267i;
            if (context == null) {
                AbstractC3284h.m5903j("context");
                throw null;
            }
            C2396o c2396oM4312a = AbstractC2096K.m4312a(context);
            C2086A c2086a = new C2086A(c2521d, this.f7240p, null);
            this.f7237m = 1;
            Object objMo4385i = c2396oM4312a.mo4385i(new C2525h(c2086a, null), this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo4385i == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return C2246m.f7694a;
    }
}
