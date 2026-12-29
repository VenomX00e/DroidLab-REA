package p137f3;

import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p159k1.C2412i;
import p164l1.C2519b;
import p164l1.C2521d;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2112m implements InterfaceC0880h {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f7307i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC0880h f7308j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2521d f7309k;

    public /* synthetic */ C2112m(InterfaceC0880h interfaceC0880h, C2521d c2521d, int i4) {
        this.f7307i = i4;
        this.f7308j = interfaceC0880h;
        this.f7309k = c2521d;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p043I3.InterfaceC0880h
    /* JADX INFO: renamed from: i */
    public final Object mo1227i(Object obj, InterfaceC2542c interfaceC2542c) {
        C2111l c2111l;
        C2117r c2117r;
        C2121v c2121v;
        C2123x c2123x;
        switch (this.f7307i) {
            case 0:
                if (interfaceC2542c instanceof C2111l) {
                    c2111l = (C2111l) interfaceC2542c;
                    int i4 = c2111l.f7305m;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c2111l.f7305m = i4 - Integer.MIN_VALUE;
                    } else {
                        c2111l = new C2111l(this, interfaceC2542c);
                    }
                } else {
                    c2111l = new C2111l(this, interfaceC2542c);
                }
                Object obj2 = c2111l.f7304l;
                int i5 = c2111l.f7305m;
                if (i5 == 0) {
                    AbstractC3457a.m6026U(obj2);
                    Object objM4928c = ((C2519b) obj).m4928c(this.f7309k);
                    c2111l.f7305m = 1;
                    Object objMo1227i = this.f7308j.mo1227i(objM4928c, c2111l);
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
            case 1:
                if (interfaceC2542c instanceof C2117r) {
                    c2117r = (C2117r) interfaceC2542c;
                    int i6 = c2117r.f7327m;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c2117r.f7327m = i6 - Integer.MIN_VALUE;
                    } else {
                        c2117r = new C2117r(this, interfaceC2542c);
                    }
                } else {
                    c2117r = new C2117r(this, interfaceC2542c);
                }
                Object obj3 = c2117r.f7326l;
                int i7 = c2117r.f7327m;
                if (i7 == 0) {
                    AbstractC3457a.m6026U(obj3);
                    Object objM4928c2 = ((C2519b) obj).m4928c(this.f7309k);
                    c2117r.f7327m = 1;
                    Object objMo1227i2 = this.f7308j.mo1227i(objM4928c2, c2117r);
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
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (interfaceC2542c instanceof C2121v) {
                    c2121v = (C2121v) interfaceC2542c;
                    int i8 = c2121v.f7346m;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c2121v.f7346m = i8 - Integer.MIN_VALUE;
                    } else {
                        c2121v = new C2121v(this, interfaceC2542c);
                    }
                } else {
                    c2121v = new C2121v(this, interfaceC2542c);
                }
                Object obj4 = c2121v.f7345l;
                int i9 = c2121v.f7346m;
                if (i9 == 0) {
                    AbstractC3457a.m6026U(obj4);
                    Object objM4928c3 = ((C2519b) obj).m4928c(this.f7309k);
                    c2121v.f7346m = 1;
                    Object objMo1227i3 = this.f7308j.mo1227i(objM4928c3, c2121v);
                    EnumC2577a enumC2577a3 = EnumC2577a.f8847i;
                    if (objMo1227i3 == enumC2577a3) {
                        return enumC2577a3;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj4);
                }
                return C2246m.f7694a;
            default:
                if (interfaceC2542c instanceof C2123x) {
                    c2123x = (C2123x) interfaceC2542c;
                    int i10 = c2123x.f7354m;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c2123x.f7354m = i10 - Integer.MIN_VALUE;
                    } else {
                        c2123x = new C2123x(this, interfaceC2542c);
                    }
                } else {
                    c2123x = new C2123x(this, interfaceC2542c);
                }
                Object obj5 = c2123x.f7353l;
                int i11 = c2123x.f7354m;
                if (i11 == 0) {
                    AbstractC3457a.m6026U(obj5);
                    Object objM4928c4 = ((C2519b) obj).m4928c(this.f7309k);
                    c2123x.f7354m = 1;
                    Object objMo1227i4 = this.f7308j.mo1227i(objM4928c4, c2123x);
                    EnumC2577a enumC2577a4 = EnumC2577a.f8847i;
                    if (objMo1227i4 == enumC2577a4) {
                        return enumC2577a4;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj5);
                }
                return C2246m.f7694a;
        }
    }
}
