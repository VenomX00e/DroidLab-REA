package p137f3;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.I */
/* JADX INFO: loaded from: classes.dex */
public final class C2094I extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f7263m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2095J f7264n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f7265o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f7266p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2094I(C2095J c2095j, String str, String str2, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7264n = c2095j;
        this.f7265o = str;
        this.f7266p = str2;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2094I) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2094I(this.f7264n, this.f7265o, this.f7266p, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f7263m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            this.f7263m = 1;
            Object objM4310g = C2095J.m4310g(this.f7264n, this.f7265o, this.f7266p, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM4310g == enumC2577a) {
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
