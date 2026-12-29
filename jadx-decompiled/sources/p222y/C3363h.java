package p222y;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p156j3.AbstractC2360w;
import p158k0.C2403v;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y.h */
/* JADX INFO: loaded from: classes.dex */
public final class C3363h extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f11359m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2403v f11360n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3359d f11361o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3363h(C2403v c2403v, C3359d c3359d, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f11360n = c2403v;
        this.f11361o = c3359d;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3363h) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3363h(this.f11360n, this.f11361o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f11359m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3362g c3362g = new C3362g(this.f11361o, null);
            this.f11359m = 1;
            Object objM4604c = AbstractC2360w.m4604c(this.f11360n, c3362g, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM4604c == enumC2577a) {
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
