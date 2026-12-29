package p048J3;

import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: J3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0945h extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f3671m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f3672n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AbstractC0946i f3673o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0945h(AbstractC0946i abstractC0946i, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f3673o = abstractC0946i;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0945h) mo584k((InterfaceC0880h) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0945h c0945h = new C0945h(this.f3673o, interfaceC2542c);
        c0945h.f3672n = obj;
        return c0945h;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f3671m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            InterfaceC0880h interfaceC0880h = (InterfaceC0880h) this.f3672n;
            this.f3671m = 1;
            Object objMo1762d = this.f3673o.mo1762d(interfaceC0880h, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo1762d == enumC2577a) {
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
