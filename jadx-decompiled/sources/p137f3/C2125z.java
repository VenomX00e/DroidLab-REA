package p137f3;

import java.util.Set;
import p002A1.C0017c;
import p043I3.InterfaceC0880h;
import p150i1.AbstractC2198f0;
import p150i1.C2183W;
import p150i1.C2185Y;
import p150i1.C2191c;
import p150i1.C2200g0;
import p150i1.C2214r;
import p152i3.C2246m;
import p164l1.C2519b;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.z */
/* JADX INFO: loaded from: classes.dex */
public final class C2125z implements InterfaceC0880h {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f7359i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC0880h f7360j;

    public /* synthetic */ C2125z(InterfaceC0880h interfaceC0880h, int i4) {
        this.f7359i = i4;
        this.f7360j = interfaceC0880h;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p043I3.InterfaceC0880h
    /* JADX INFO: renamed from: i */
    public final Object mo1227i(Object obj, InterfaceC2542c interfaceC2542c) throws Throwable {
        C2124y c2124y;
        C2214r c2214r;
        switch (this.f7359i) {
            case 0:
                if (interfaceC2542c instanceof C2124y) {
                    c2124y = (C2124y) interfaceC2542c;
                    int i4 = c2124y.f7357m;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c2124y.f7357m = i4 - Integer.MIN_VALUE;
                    } else {
                        c2124y = new C2124y(this, interfaceC2542c);
                    }
                } else {
                    c2124y = new C2124y(this, interfaceC2542c);
                }
                Object obj2 = c2124y.f7356l;
                int i5 = c2124y.f7357m;
                if (i5 == 0) {
                    AbstractC3457a.m6026U(obj2);
                    Set setKeySet = ((C2519b) obj).m4926a().keySet();
                    c2124y.f7357m = 1;
                    Object objMo1227i = this.f7360j.mo1227i(setKeySet, c2124y);
                    EnumC2577a enumC2577a = EnumC2577a.f8847i;
                    if (objMo1227i == enumC2577a) {
                        return enumC2577a;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj2);
                }
                return C2246m.f7694a;
            default:
                if (interfaceC2542c instanceof C2214r) {
                    c2214r = (C2214r) interfaceC2542c;
                    int i6 = c2214r.f7630m;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c2214r.f7630m = i6 - Integer.MIN_VALUE;
                    } else {
                        c2214r = new C2214r(this, interfaceC2542c);
                    }
                } else {
                    c2214r = new C2214r(this, interfaceC2542c);
                }
                Object obj3 = c2214r.f7629l;
                int i7 = c2214r.f7630m;
                if (i7 == 0) {
                    AbstractC3457a.m6026U(obj3);
                    AbstractC2198f0 abstractC2198f0 = (AbstractC2198f0) obj;
                    if (abstractC2198f0 instanceof C2185Y) {
                        throw ((C2185Y) abstractC2198f0).f7550b;
                    }
                    if (!(abstractC2198f0 instanceof C2191c)) {
                        if (abstractC2198f0 instanceof C2183W ? true : abstractC2198f0 instanceof C2200g0) {
                            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        }
                        throw new C0017c();
                    }
                    Object obj4 = ((C2191c) abstractC2198f0).f7564b;
                    c2214r.f7630m = 1;
                    Object objMo1227i2 = this.f7360j.mo1227i(obj4, c2214r);
                    EnumC2577a enumC2577a2 = EnumC2577a.f8847i;
                    if (objMo1227i2 == enumC2577a2) {
                        return enumC2577a2;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj3);
                }
                return C2246m.f7694a;
        }
    }
}
