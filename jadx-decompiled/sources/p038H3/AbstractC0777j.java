package p038H3;

import p029F3.C0590g;
import p029F3.C0614s;
import p035H.C0758y0;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H3.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0777j {

    /* JADX INFO: renamed from: a */
    public static final C0776i f3160a = new C0776i();

    /* JADX INFO: renamed from: a */
    public static C0770c m1561a(int i4, int i5, EnumC0768a enumC0768a) {
        int i6 = i5 & 2;
        EnumC0768a enumC0768a2 = EnumC0768a.f3119i;
        if (i6 != 0) {
            enumC0768a = enumC0768a2;
        }
        if (i4 == -2) {
            if (enumC0768a != enumC0768a2) {
                return new C0781n(1, enumC0768a);
            }
            InterfaceC0774g.f3158b.getClass();
            return new C0770c(C0773f.f3157b);
        }
        if (i4 == -1) {
            if (enumC0768a == enumC0768a2) {
                return new C0781n(1, EnumC0768a.f3120j);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i4 == 0) {
            return enumC0768a == enumC0768a2 ? new C0770c(0) : new C0781n(1, enumC0768a);
        }
        if (i4 != Integer.MAX_VALUE) {
            return enumC0768a == enumC0768a2 ? new C0770c(i4) : new C0781n(i4, enumC0768a);
        }
        return new C0770c(Integer.MAX_VALUE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m1562b(InterfaceC0785r interfaceC0785r, C0758y0 c0758y0, AbstractC2666c abstractC2666c) {
        C0782o c0782o;
        if (abstractC2666c instanceof C0782o) {
            c0782o = (C0782o) abstractC2666c;
            int i4 = c0782o.f3167n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0782o.f3167n = i4 - Integer.MIN_VALUE;
            } else {
                c0782o = new C0782o(abstractC2666c);
            }
        } else {
            c0782o = new C0782o(abstractC2666c);
        }
        Object obj = c0782o.f3166m;
        int i5 = c0782o.f3167n;
        try {
            if (i5 == 0) {
                AbstractC3457a.m6026U(obj);
                InterfaceC2547h interfaceC2547h = c0782o.f9069j;
                AbstractC3284h.m5895b(interfaceC2547h);
                if (interfaceC2547h.mo1163s(C0614s.f2590j) != interfaceC0785r) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                c0782o.f3165l = c0758y0;
                c0782o.f3167n = 1;
                C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(c0782o));
                c0590g.m1181r();
                ((C0784q) interfaceC0785r).m1571h0(new C0783p(c0590g));
                Object objM1180q = c0590g.m1180q();
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM1180q == enumC2577a) {
                    return enumC2577a;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0758y0 = c0782o.f3165l;
                AbstractC3457a.m6026U(obj);
            }
            c0758y0.mo135a();
            return C2246m.f7694a;
        } catch (Throwable th) {
            c0758y0.mo135a();
            throw th;
        }
    }
}
