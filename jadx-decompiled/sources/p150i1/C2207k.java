package p150i1;

import p065N3.C1112c;
import p065N3.InterfaceC1110a;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2207k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC1110a f7606a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3291o f7607b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3295s f7608c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2173L f7609d;

    public C2207k(InterfaceC1110a interfaceC1110a, C3291o c3291o, C3295s c3295s, C2173L c2173l) {
        this.f7606a = interfaceC1110a;
        this.f7607b = c3291o;
        this.f7608c = c3295s;
        this.f7609d = c2173l;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:21:0x0050, B:36:0x00ae, B:38:0x00b6), top: B:54:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m4396a(C2199g c2199g, AbstractC2666c abstractC2666c) throws Throwable {
        C2205j c2205j;
        C2173L c2173l;
        C3291o c3291o;
        C3295s c3295s;
        InterfaceC1110a interfaceC1110a;
        InterfaceC3206e interfaceC3206e;
        InterfaceC1110a interfaceC1110a2;
        InterfaceC1110a interfaceC1110a3;
        C2173L c2173l2;
        Object obj;
        InterfaceC1110a interfaceC1110a4;
        if (abstractC2666c instanceof C2205j) {
            c2205j = (C2205j) abstractC2666c;
            int i4 = c2205j.f7603s;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2205j.f7603s = i4 - Integer.MIN_VALUE;
            } else {
                c2205j = new C2205j(this, abstractC2666c);
            }
        } else {
            c2205j = new C2205j(this, abstractC2666c);
        }
        Object obj2 = c2205j.f7601q;
        int i5 = c2205j.f7603s;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            if (i5 == 0) {
                AbstractC3457a.m6026U(obj2);
                c2205j.f7596l = c2199g;
                InterfaceC1110a interfaceC1110a5 = this.f7606a;
                c2205j.f7597m = interfaceC1110a5;
                C3291o c3291o2 = this.f7607b;
                c2205j.f7598n = c3291o2;
                C3295s c3295s2 = this.f7608c;
                c2205j.f7599o = c3295s2;
                c2173l = this.f7609d;
                c2205j.f7600p = c2173l;
                c2205j.f7603s = 1;
                C1112c c1112c = (C1112c) interfaceC1110a5;
                if (c1112c.m1999c(c2205j) != enumC2577a) {
                    c3291o = c3291o2;
                    c3295s = c3295s2;
                    interfaceC3206e = c2199g;
                    interfaceC1110a = c1112c;
                }
                return enumC2577a;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c2205j.f7598n;
                    c3295s = (C3295s) c2205j.f7597m;
                    interfaceC1110a2 = (InterfaceC1110a) c2205j.f7596l;
                    try {
                        AbstractC3457a.m6026U(obj2);
                        interfaceC1110a4 = interfaceC1110a2;
                        c3295s.f11164i = obj;
                        interfaceC1110a2 = interfaceC1110a4;
                        Object obj3 = c3295s.f11164i;
                        ((C1112c) interfaceC1110a2).m2001e(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        ((C1112c) interfaceC1110a2).m2001e(null);
                        throw th;
                    }
                }
                c2173l2 = (C2173L) c2205j.f7598n;
                c3295s = (C3295s) c2205j.f7597m;
                interfaceC1110a3 = (InterfaceC1110a) c2205j.f7596l;
                try {
                    AbstractC3457a.m6026U(obj2);
                    interfaceC1110a3 = interfaceC1110a3;
                    if (!AbstractC3284h.m5894a(obj2, c3295s.f11164i)) {
                        c2205j.f7596l = interfaceC1110a3;
                        c2205j.f7597m = c3295s;
                        c2205j.f7598n = obj2;
                        c2205j.f7603s = 3;
                        if (c2173l2.m4386j(obj2, false, c2205j) != enumC2577a) {
                            obj = obj2;
                            interfaceC1110a4 = interfaceC1110a3;
                            c3295s.f11164i = obj;
                            interfaceC1110a2 = interfaceC1110a4;
                        }
                        return enumC2577a;
                    }
                    interfaceC1110a2 = interfaceC1110a3;
                    Object obj4 = c3295s.f11164i;
                    ((C1112c) interfaceC1110a2).m2001e(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC1110a2 = interfaceC1110a3;
                    ((C1112c) interfaceC1110a2).m2001e(null);
                    throw th;
                }
            }
            C2173L c2173l3 = c2205j.f7600p;
            c3295s = c2205j.f7599o;
            c3291o = (C3291o) c2205j.f7598n;
            InterfaceC1110a interfaceC1110a6 = (InterfaceC1110a) c2205j.f7597m;
            InterfaceC3206e interfaceC3206e2 = (InterfaceC3206e) c2205j.f7596l;
            AbstractC3457a.m6026U(obj2);
            c2173l = c2173l3;
            interfaceC3206e = interfaceC3206e2;
            interfaceC1110a = interfaceC1110a6;
            if (c3291o.f11160i) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = c3295s.f11164i;
            c2205j.f7596l = interfaceC1110a;
            c2205j.f7597m = c3295s;
            c2205j.f7598n = c2173l;
            c2205j.f7599o = null;
            c2205j.f7600p = null;
            c2205j.f7603s = 2;
            Object objMo63f = interfaceC3206e.mo63f(obj5, c2205j);
            if (objMo63f != enumC2577a) {
                interfaceC1110a3 = interfaceC1110a;
                obj2 = objMo63f;
                c2173l2 = c2173l;
                if (!AbstractC3284h.m5894a(obj2, c3295s.f11164i)) {
                    c2205j.f7596l = interfaceC1110a3;
                    c2205j.f7597m = c3295s;
                    c2205j.f7598n = obj2;
                    c2205j.f7603s = 3;
                    if (c2173l2.m4386j(obj2, false, c2205j) != enumC2577a) {
                        obj = obj2;
                        interfaceC1110a4 = interfaceC1110a3;
                        c3295s.f11164i = obj;
                        interfaceC1110a2 = interfaceC1110a4;
                    }
                } else {
                    interfaceC1110a2 = interfaceC1110a3;
                }
                Object obj6 = c3295s.f11164i;
                ((C1112c) interfaceC1110a2).m2001e(null);
                return obj6;
            }
            return enumC2577a;
        } catch (Throwable th3) {
            th = th3;
            interfaceC1110a2 = interfaceC1110a;
            ((C1112c) interfaceC1110a2).m2001e(null);
            throw th;
        }
    }
}
