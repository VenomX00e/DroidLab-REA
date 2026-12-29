package p150i1;

import java.util.concurrent.atomic.AtomicInteger;
import p003A2.C0020c;
import p065N3.C1112c;
import p065N3.InterfaceC1110a;
import p106Y2.C1496k;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2196e0 {

    /* JADX INFO: renamed from: a */
    public final C1112c f7578a = new C1112c();

    /* JADX INFO: renamed from: b */
    public final C1496k f7579b = new C1496k(21);

    /* JADX INFO: renamed from: c */
    public final C0020c f7580c = new C0020c(new C2194d0(2, null));

    public C2196e0(String str) {
    }

    /* JADX INFO: renamed from: a */
    public final Integer m4392a() {
        return new Integer(((AtomicInteger) this.f7579b.f5212j).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m4393b(InterfaceC3204c interfaceC3204c, AbstractC2666c abstractC2666c) {
        C2190b0 c2190b0;
        C1112c c1112c;
        Throwable th;
        InterfaceC1110a interfaceC1110a;
        if (abstractC2666c instanceof C2190b0) {
            c2190b0 = (C2190b0) abstractC2666c;
            int i4 = c2190b0.f7563p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2190b0.f7563p = i4 - Integer.MIN_VALUE;
            } else {
                c2190b0 = new C2190b0(this, abstractC2666c);
            }
        } else {
            c2190b0 = new C2190b0(this, abstractC2666c);
        }
        Object obj = c2190b0.f7561n;
        int i5 = c2190b0.f7563p;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            if (i5 == 0) {
                AbstractC3457a.m6026U(obj);
                c2190b0.f7559l = interfaceC3204c;
                c1112c = this.f7578a;
                c2190b0.f7560m = c1112c;
                c2190b0.f7563p = 1;
                if (c1112c.m1999c(c2190b0) != enumC2577a) {
                }
                return enumC2577a;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1110a = (InterfaceC1110a) c2190b0.f7559l;
                try {
                    AbstractC3457a.m6026U(obj);
                    ((C1112c) interfaceC1110a).m2001e(null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    ((C1112c) interfaceC1110a).m2001e(null);
                    throw th;
                }
            }
            C1112c c1112c2 = c2190b0.f7560m;
            InterfaceC3204c interfaceC3204c2 = (InterfaceC3204c) c2190b0.f7559l;
            AbstractC3457a.m6026U(obj);
            c1112c = c1112c2;
            interfaceC3204c = interfaceC3204c2;
            c2190b0.f7559l = c1112c;
            c2190b0.f7560m = null;
            c2190b0.f7563p = 2;
            Object objMo64h = interfaceC3204c.mo64h(c2190b0);
            if (objMo64h != enumC2577a) {
                C1112c c1112c3 = c1112c;
                obj = objMo64h;
                interfaceC1110a = c1112c3;
                ((C1112c) interfaceC1110a).m2001e(null);
                return obj;
            }
            return enumC2577a;
        } catch (Throwable th3) {
            C1112c c1112c4 = c1112c;
            th = th3;
            interfaceC1110a = c1112c4;
            ((C1112c) interfaceC1110a).m2001e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m4394c(InterfaceC3206e interfaceC3206e, AbstractC2666c abstractC2666c) throws Throwable {
        C2192c0 c2192c0;
        C1112c c1112c;
        Throwable th;
        boolean z4;
        if (abstractC2666c instanceof C2192c0) {
            c2192c0 = (C2192c0) abstractC2666c;
            int i4 = c2192c0.f7570p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2192c0.f7570p = i4 - Integer.MIN_VALUE;
            } else {
                c2192c0 = new C2192c0(this, abstractC2666c);
            }
        } else {
            c2192c0 = new C2192c0(this, abstractC2666c);
        }
        Object obj = c2192c0.f7568n;
        int i5 = c2192c0.f7570p;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z4 = c2192c0.f7567m;
            c1112c = c2192c0.f7566l;
            try {
                AbstractC3457a.m6026U(obj);
                if (z4) {
                    c1112c.m2001e(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z4) {
                    c1112c.m2001e(null);
                }
                throw th;
            }
        }
        AbstractC3457a.m6026U(obj);
        C1112c c1112c2 = this.f7578a;
        boolean zM2000d = c1112c2.m2000d();
        try {
            Object objValueOf = Boolean.valueOf(zM2000d);
            c2192c0.f7566l = c1112c2;
            c2192c0.f7567m = zM2000d;
            c2192c0.f7570p = 1;
            Object objMo63f = interfaceC3206e.mo63f(objValueOf, c2192c0);
            Object obj2 = EnumC2577a.f8847i;
            if (objMo63f == obj2) {
                return obj2;
            }
            c1112c = c1112c2;
            obj = objMo63f;
            z4 = zM2000d;
            if (z4) {
                c1112c.m2001e(null);
            }
            return obj;
        } catch (Throwable th3) {
            c1112c = c1112c2;
            th = th3;
            z4 = zM2000d;
            if (z4) {
                c1112c.m2001e(null);
            }
            throw th;
        }
    }
}
