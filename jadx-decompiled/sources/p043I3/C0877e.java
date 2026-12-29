package p043I3;

import java.io.Serializable;
import p018D2.C0240V;
import p048J3.AbstractC0940c;
import p048J3.C0938a;
import p150i1.C2211o;
import p152i3.C2246m;
import p159k1.C2412i;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0877e implements InterfaceC0880h {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3435i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f3436j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Serializable f3437k;

    public C0877e(C0878f c0878f, C3295s c3295s, InterfaceC0880h interfaceC0880h) {
        this.f3435i = 0;
        this.f3437k = c3295s;
        this.f3436j = interfaceC0880h;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x013f  */
    /* JADX WARN: Code duplicated, block: B:82:0x015c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p043I3.InterfaceC0880h
    /* JADX INFO: renamed from: i */
    public final Object mo1227i(Object obj, InterfaceC2542c interfaceC2542c) {
        C0876d c0876d;
        C0890r c0890r;
        Object obj2;
        Object obj3;
        C0877e c0877e;
        C0893u c0893u;
        C0877e c0877e2;
        C0854A c0854a;
        Object obj4;
        InterfaceC0880h interfaceC0880h;
        switch (this.f3435i) {
            case 0:
                C3295s c3295s = (C3295s) this.f3437k;
                if (interfaceC2542c instanceof C0876d) {
                    c0876d = (C0876d) interfaceC2542c;
                    int i4 = c0876d.f3434n;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0876d.f3434n = i4 - Integer.MIN_VALUE;
                    } else {
                        c0876d = new C0876d(this, interfaceC2542c);
                    }
                } else {
                    c0876d = new C0876d(this, interfaceC2542c);
                }
                Object obj5 = c0876d.f3432l;
                int i5 = c0876d.f3434n;
                C2246m c2246m = C2246m.f7694a;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj5);
                    return c2246m;
                }
                AbstractC3457a.m6026U(obj5);
                Object obj6 = c3295s.f11164i;
                if (obj6 != AbstractC0940c.f3660b && AbstractC3284h.m5894a(obj6, obj)) {
                    return c2246m;
                }
                c3295s.f11164i = obj;
                InterfaceC0880h interfaceC0880h2 = (InterfaceC0880h) this.f3436j;
                c0876d.f3434n = 1;
                Object objMo1227i = interfaceC0880h2.mo1227i(obj, c0876d);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                return objMo1227i == enumC2577a ? enumC2577a : c2246m;
            case 1:
                if (interfaceC2542c instanceof C0890r) {
                    c0890r = (C0890r) interfaceC2542c;
                    int i6 = c0890r.f3478n;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c0890r.f3478n = i6 - Integer.MIN_VALUE;
                    } else {
                        c0890r = new C0890r(this, interfaceC2542c);
                    }
                } else {
                    c0890r = new C0890r(this, interfaceC2542c);
                }
                Object obj7 = c0890r.f3477m;
                int i7 = c0890r.f3478n;
                boolean z4 = true;
                EnumC2577a enumC2577a2 = EnumC2577a.f8847i;
                if (i7 != 0) {
                    if (i7 == 1) {
                        Object obj8 = c0890r.f3480p;
                        C0877e c0877e3 = c0890r.f3476l;
                        AbstractC3457a.m6026U(obj7);
                        obj3 = obj8;
                        c0877e = c0877e3;
                        obj2 = obj7;
                    } else {
                        if (i7 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0877e = c0890r.f3476l;
                        AbstractC3457a.m6026U(obj7);
                    }
                    if (z4) {
                        return C2246m.f7694a;
                    }
                    throw new C0938a(c0877e);
                }
                AbstractC3457a.m6026U(obj7);
                C2211o c2211o = (C2211o) this.f3437k;
                c0890r.f3476l = this;
                c0890r.f3480p = obj;
                c0890r.f3478n = 1;
                Object objMo63f = c2211o.mo63f(obj, c0890r);
                if (objMo63f == enumC2577a2) {
                    return enumC2577a2;
                }
                obj2 = objMo63f;
                obj3 = obj;
                c0877e = this;
                if (((Boolean) obj2).booleanValue()) {
                    InterfaceC0880h interfaceC0880h3 = (InterfaceC0880h) c0877e.f3436j;
                    c0890r.f3476l = c0877e;
                    c0890r.f3480p = null;
                    c0890r.f3478n = 2;
                    if (interfaceC0880h3.mo1227i(obj3, c0890r) == enumC2577a2) {
                        return enumC2577a2;
                    }
                } else {
                    z4 = false;
                }
                if (z4) {
                    return C2246m.f7694a;
                }
                throw new C0938a(c0877e);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (interfaceC2542c instanceof C0893u) {
                    c0893u = (C0893u) interfaceC2542c;
                    int i8 = c0893u.f3488n;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c0893u.f3488n = i8 - Integer.MIN_VALUE;
                    } else {
                        c0893u = new C0893u(this, interfaceC2542c);
                    }
                } else {
                    c0893u = new C0893u(this, interfaceC2542c);
                }
                Object objMo63f2 = c0893u.f3487m;
                int i9 = c0893u.f3488n;
                if (i9 == 0) {
                    AbstractC3457a.m6026U(objMo63f2);
                    InterfaceC3206e interfaceC3206e = (InterfaceC3206e) this.f3436j;
                    c0893u.f3486l = this;
                    c0893u.f3490p = obj;
                    c0893u.f3488n = 1;
                    objMo63f2 = interfaceC3206e.mo63f(obj, c0893u);
                    EnumC2577a enumC2577a3 = EnumC2577a.f8847i;
                    if (objMo63f2 == enumC2577a3) {
                        return enumC2577a3;
                    }
                    c0877e2 = this;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c0893u.f3490p;
                    c0877e2 = c0893u.f3486l;
                    AbstractC3457a.m6026U(objMo63f2);
                }
                if (!((Boolean) objMo63f2).booleanValue()) {
                    return C2246m.f7694a;
                }
                ((C3295s) c0877e2.f3437k).f11164i = obj;
                throw new C0938a(c0877e2);
            default:
                if (interfaceC2542c instanceof C0854A) {
                    c0854a = (C0854A) interfaceC2542c;
                    int i10 = c0854a.f3369m;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0854a.f3369m = i10 - Integer.MIN_VALUE;
                    } else {
                        c0854a = new C0854A(this, interfaceC2542c);
                    }
                } else {
                    c0854a = new C0854A(this, interfaceC2542c);
                }
                Object obj9 = c0854a.f3368l;
                int i11 = c0854a.f3369m;
                C2246m c2246m2 = C2246m.f7694a;
                EnumC2577a enumC2577a4 = EnumC2577a.f8847i;
                if (i11 == 0) {
                    AbstractC3457a.m6026U(obj9);
                    InterfaceC0880h interfaceC0880h4 = (InterfaceC0880h) this.f3436j;
                    C0240V c0240v = (C0240V) this.f3437k;
                    c0854a.f3371o = obj;
                    c0854a.f3372p = interfaceC0880h4;
                    c0854a.f3369m = 1;
                    c0240v.mo63f(obj, c0854a);
                    if (c2246m2 != enumC2577a4) {
                        obj4 = obj;
                        interfaceC0880h = interfaceC0880h4;
                    }
                    return enumC2577a4;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj9);
                    return c2246m2;
                }
                interfaceC0880h = c0854a.f3372p;
                obj4 = c0854a.f3371o;
                AbstractC3457a.m6026U(obj9);
                c0854a.f3371o = null;
                c0854a.f3372p = null;
                c0854a.f3369m = 2;
                if (interfaceC0880h.mo1227i(obj4, c0854a) != enumC2577a4) {
                    return c2246m2;
                }
                return enumC2577a4;
        }
    }

    public /* synthetic */ C0877e(Object obj, Serializable serializable, int i4) {
        this.f3435i = i4;
        this.f3436j = obj;
        this.f3437k = serializable;
    }

    public C0877e(C2211o c2211o, InterfaceC0880h interfaceC0880h) {
        this.f3435i = 1;
        this.f3437k = c2211o;
        this.f3436j = interfaceC0880h;
    }
}
