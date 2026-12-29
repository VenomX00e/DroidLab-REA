package p043I3;

import p038H3.C0784q;
import p038H3.EnumC0768a;
import p038H3.InterfaceC0785r;
import p041I1.C0842j;
import p048J3.AbstractC0944g;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0875c extends AbstractC0944g {

    /* JADX INFO: renamed from: l */
    public final C0842j f3430l;

    /* JADX INFO: renamed from: m */
    public final C0842j f3431m;

    public C0875c(C0842j c0842j, InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a) {
        super(interfaceC2547h, i4, enumC0768a);
        this.f3430l = c0842j;
        this.f3431m = c0842j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p048J3.AbstractC0944g
    /* JADX INFO: renamed from: a */
    public final Object mo1672a(InterfaceC0785r interfaceC0785r, InterfaceC2542c interfaceC2542c) {
        C0874b c0874b;
        if (interfaceC2542c instanceof C0874b) {
            c0874b = (C0874b) interfaceC2542c;
            int i4 = c0874b.f3429o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0874b.f3429o = i4 - Integer.MIN_VALUE;
            } else {
                c0874b = new C0874b(this, (AbstractC2666c) interfaceC2542c);
            }
        } else {
            c0874b = new C0874b(this, (AbstractC2666c) interfaceC2542c);
        }
        Object obj = c0874b.f3427m;
        int i5 = c0874b.f3429o;
        C2246m c2246m = C2246m.f7694a;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            c0874b.f3426l = interfaceC0785r;
            c0874b.f3429o = 1;
            Object objMo63f = this.f3430l.mo63f(interfaceC0785r, c0874b);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo63f != enumC2577a) {
                objMo63f = c2246m;
            }
            if (objMo63f == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0785r = c0874b.f3426l;
            AbstractC3457a.m6026U(obj);
        }
        if (((C0784q) interfaceC0785r).f3169l.m1555u()) {
            return c2246m;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // p048J3.AbstractC0944g
    /* JADX INFO: renamed from: b */
    public final AbstractC0944g mo1673b(InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a) {
        return new C0875c(this.f3431m, interfaceC2547h, i4, enumC0768a);
    }

    @Override // p048J3.AbstractC0944g
    public final String toString() {
        return "block[" + this.f3430l + "] -> " + super.toString();
    }
}
