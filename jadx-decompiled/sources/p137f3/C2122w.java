package p137f3;

import android.content.Context;
import p029F3.InterfaceC0620v;
import p043I3.AbstractC0860G;
import p150i1.InterfaceC2201h;
import p152i3.C2246m;
import p164l1.C2521d;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.w */
/* JADX INFO: loaded from: classes.dex */
public final class C2122w extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C3295s f7348m;

    /* JADX INFO: renamed from: n */
    public int f7349n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f7350o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2095J f7351p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C3295s f7352q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2122w(String str, C2095J c2095j, C3295s c3295s, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7350o = str;
        this.f7351p = c2095j;
        this.f7352q = c3295s;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2122w) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2122w(this.f7350o, this.f7351p, this.f7352q, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C3295s c3295s;
        int i4 = this.f7349n;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C2521d c2521d = new C2521d(this.f7350o);
            Context context = this.f7351p.f7267i;
            if (context == null) {
                AbstractC3284h.m5903j("context");
                throw null;
            }
            C2113n c2113n = new C2113n(((InterfaceC2201h) AbstractC2096K.m4312a(context).f8324j).mo4387k(), c2521d, 2);
            c3295s = this.f7352q;
            this.f7348m = c3295s;
            this.f7349n = 1;
            obj = AbstractC0860G.m1666h(c2113n, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (obj == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3295s = this.f7348m;
            AbstractC3457a.m6026U(obj);
        }
        c3295s.f11164i = obj;
        return C2246m.f7694a;
    }
}
