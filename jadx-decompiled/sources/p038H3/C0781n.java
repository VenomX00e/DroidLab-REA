package p038H3;

import p005B.AbstractC0025a;
import p029F3.InterfaceC0621v0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p173n1.InterfaceC2568m;
import p216w3.AbstractC3296t;

/* JADX INFO: renamed from: H3.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0781n extends C0770c {

    /* JADX INFO: renamed from: s */
    public final EnumC0768a f3164s;

    public C0781n(int i4, EnumC0768a enumC0768a) {
        super(i4);
        this.f3164s = enumC0768a;
        if (enumC0768a != EnumC0768a.f3119i) {
            if (i4 < 1) {
                throw new IllegalArgumentException(AbstractC0025a.m46h(i4, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + AbstractC3296t.m5905a(C0770c.class).m5890b() + " instead").toString());
        }
    }

    /* JADX INFO: renamed from: F */
    public final Object m1570F(Object obj, boolean z4) {
        EnumC0768a enumC0768a = this.f3164s;
        EnumC0768a enumC0768a2 = EnumC0768a.f3121k;
        C2246m c2246m = C2246m.f7694a;
        if (enumC0768a == enumC0768a2) {
            Object objMo1552q = super.mo1552q(obj);
            return (!(objMo1552q instanceof C0776i) || (objMo1552q instanceof C0775h)) ? objMo1552q : c2246m;
        }
        InterfaceC2568m interfaceC2568m = AbstractC0772e.f3140d;
        C0778k c0778k = (C0778k) C0770c.f3130n.get(this);
        while (true) {
            long andIncrement = C0770c.f3126j.getAndIncrement(this);
            long j4 = 1152921504606846975L & andIncrement;
            boolean zM1554t = m1554t(andIncrement, false);
            int i4 = AbstractC0772e.f3138b;
            long j5 = i4;
            long j6 = j4 / j5;
            int i5 = (int) (j4 % j5);
            if (c0778k.f3803c != j6) {
                C0778k c0778kM1531b = C0770c.m1531b(this, j6, c0778k);
                if (c0778kM1531b != null) {
                    c0778k = c0778kM1531b;
                } else if (zM1554t) {
                    return new C0775h(m1549n());
                }
            }
            int iM1533d = C0770c.m1533d(this, c0778k, i5, obj, j4, interfaceC2568m, zM1554t);
            if (iM1533d == 0) {
                c0778k.m1792a();
                return c2246m;
            }
            if (iM1533d != 1) {
                if (iM1533d != 2) {
                    if (iM1533d == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iM1533d == 4) {
                        if (j4 < C0770c.f3127k.get(this)) {
                            c0778k.m1792a();
                        }
                        return new C0775h(m1549n());
                    }
                    if (iM1533d == 5) {
                        c0778k.m1792a();
                    }
                } else {
                    if (zM1554t) {
                        c0778k.m1814h();
                        return new C0775h(m1549n());
                    }
                    InterfaceC0621v0 interfaceC0621v0 = interfaceC2568m instanceof InterfaceC0621v0 ? (InterfaceC0621v0) interfaceC2568m : null;
                    if (interfaceC0621v0 != null) {
                        interfaceC0621v0.mo1173a(c0778k, i5 + i4);
                    }
                    m1543h((c0778k.f3803c * j5) + ((long) i5));
                }
            }
            return c2246m;
        }
    }

    @Override // p038H3.C0770c, p038H3.InterfaceC0787t
    /* JADX INFO: renamed from: k */
    public final Object mo1546k(Object obj, InterfaceC2542c interfaceC2542c) throws Throwable {
        if (m1570F(obj, true) instanceof C0775h) {
            throw m1549n();
        }
        return C2246m.f7694a;
    }

    @Override // p038H3.C0770c, p038H3.InterfaceC0787t
    /* JADX INFO: renamed from: q */
    public final Object mo1552q(Object obj) {
        return m1570F(obj, false);
    }

    @Override // p038H3.C0770c
    /* JADX INFO: renamed from: v */
    public final boolean mo1556v() {
        return this.f3164s == EnumC0768a.f3120j;
    }
}
