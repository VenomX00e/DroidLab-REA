package p186q0;

import androidx.compose.p116ui.focus.C1660a;
import androidx.compose.p116ui.semantics.AppendedSemanticsElement;
import p044J.C0902d;
import p087T.AbstractC1363k;
import p087T.InterfaceC1362j;
import p101X.InterfaceC1449e;
import p103Y.AbstractC1461c;
import p103Y.C1463e;
import p103Y.C1475q;
import p103Y.InterfaceC1460b;
import p103Y.InterfaceC1470l;
import p149i0.InterfaceC2160c;
import p156j3.AbstractC2350m;
import p168m0.C2530a;
import p176o.AbstractC2586E;
import p176o.C2615x;
import p181p0.InterfaceC2677d;
import p185q.C2722m;
import p185q.C2723n;
import p191r0.C2974r;
import p217x.C3311d;
import p217x.C3319l;

/* JADX INFO: renamed from: q0.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2762a0 {

    /* JADX INFO: renamed from: a */
    public static final C2615x f9499a;

    static {
        C2615x c2615x = AbstractC2586E.f8882a;
        f9499a = new C2615x();
    }

    /* JADX INFO: renamed from: a */
    public static final void m5396a(AbstractC1363k abstractC1363k) {
        if (abstractC1363k.f4914u) {
            m5397b(abstractC1363k, -1, 1);
        } else {
            AbstractC2350m.m4566D("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5397b(AbstractC1363k abstractC1363k, int i4, int i5) {
        if (!(abstractC1363k instanceof AbstractC2779j)) {
            m5398c(abstractC1363k, i4 & abstractC1363k.f4904k, i5);
            return;
        }
        AbstractC2779j abstractC2779j = (AbstractC2779j) abstractC1363k;
        m5398c(abstractC1363k, abstractC2779j.f9541v & i4, i5);
        int i6 = (~abstractC2779j.f9541v) & i4;
        for (AbstractC1363k abstractC1363k2 = abstractC2779j.f9542w; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4907n) {
            m5397b(abstractC1363k2, i6, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    public static final void m5398c(AbstractC1363k abstractC1363k, int i4, int i5) {
        if (i5 != 0 || abstractC1363k.mo2419r0()) {
            if ((i4 & 2) != 0 && (abstractC1363k instanceof InterfaceC2797t)) {
                AbstractC2739D.m5290n((InterfaceC2797t) abstractC1363k);
                if (i5 == 2) {
                    AbstractC2760Z abstractC2760ZM5294r = AbstractC2739D.m5294r(abstractC1363k, 2);
                    abstractC2760ZM5294r.f9494v = true;
                    abstractC2760ZM5294r.f9488I.mo135a();
                    if (abstractC2760ZM5294r.f9490K != null) {
                        abstractC2760ZM5294r.m5388Z0(null, false);
                        abstractC2760ZM5294r.f9491s.m5238O(false);
                    }
                }
            }
            if ((i4 & 128) != 0 && (abstractC1363k instanceof InterfaceC2796s) && i5 != 2) {
                AbstractC2739D.m5296t(abstractC1363k).m5266z();
            }
            if ((i4 & 256) != 0 && (abstractC1363k instanceof InterfaceC2785m) && i5 != 2) {
                C2736A c2736aM5296t = AbstractC2739D.m5296t(abstractC1363k);
                C2744I c2744i = c2736aM5296t.f9310D;
                if (!c2744i.f9404e && !c2744i.f9403d && !c2736aM5296t.f9316J) {
                    C2974r c2974r = (C2974r) AbstractC2739D.m5298v(c2736aM5296t);
                    ((C0902d) c2974r.f10202O.f9445e.f5312j).m1675c(c2736aM5296t);
                    c2736aM5296t.f9316J = true;
                    c2974r.m5662D(null);
                }
            }
            if ((i4 & 4) != 0 && (abstractC1363k instanceof InterfaceC2783l)) {
                AbstractC2739D.m5289m((InterfaceC2783l) abstractC1363k);
            }
            if ((i4 & 8) != 0 && (abstractC1363k instanceof InterfaceC2786m0)) {
                AbstractC2739D.m5291o((InterfaceC2786m0) abstractC1363k);
            }
            if ((i4 & 64) != 0 && (abstractC1363k instanceof InterfaceC2778i0)) {
                C2744I c2744i2 = AbstractC2739D.m5296t((InterfaceC2778i0) abstractC1363k).f9310D;
                c2744i2.f9417r.f9396w = true;
                C2742G c2742g = c2744i2.f9418s;
                if (c2742g != null) {
                    c2742g.f9357B = true;
                }
            }
            if ((i4 & 1024) != 0 && (abstractC1363k instanceof C1475q) && i5 != 2) {
                AbstractC1461c.m2582q((C1475q) abstractC1363k);
            }
            if ((i4 & 2048) != 0 && (abstractC1363k instanceof InterfaceC1470l)) {
                InterfaceC1470l interfaceC1470l = (InterfaceC1470l) abstractC1363k;
                C2767d.f9518b = null;
                interfaceC1470l.mo2596G(C2767d.f9517a);
                if (C2767d.f9518b != null) {
                    if (i5 == 2) {
                        AbstractC1363k abstractC1363k2 = ((AbstractC1363k) interfaceC1470l).f4902i;
                        if (!abstractC1363k2.f4914u) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        C0902d c0902d = new C0902d(new AbstractC1363k[16]);
                        AbstractC1363k abstractC1363k3 = abstractC1363k2.f4907n;
                        if (abstractC1363k3 == null) {
                            AbstractC2739D.m5278b(c0902d, abstractC1363k2);
                        } else {
                            c0902d.m1675c(abstractC1363k3);
                        }
                        while (c0902d.m1685m()) {
                            AbstractC1363k abstractC1363kM5282f = (AbstractC1363k) c0902d.m1687o(c0902d.f3519k - 1);
                            if ((abstractC1363kM5282f.f4905l & 1024) == 0) {
                                AbstractC2739D.m5278b(c0902d, abstractC1363kM5282f);
                            } else {
                                while (abstractC1363kM5282f != null) {
                                    if ((abstractC1363kM5282f.f4904k & 1024) != 0) {
                                        C0902d c0902d2 = null;
                                        while (abstractC1363kM5282f != null) {
                                            if (abstractC1363kM5282f instanceof C1475q) {
                                                AbstractC1461c.m2582q((C1475q) abstractC1363kM5282f);
                                            } else if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                                int i6 = 0;
                                                for (AbstractC1363k abstractC1363k4 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k4 != null; abstractC1363k4 = abstractC1363k4.f4907n) {
                                                    if ((abstractC1363k4.f4904k & 1024) != 0) {
                                                        i6++;
                                                        if (i6 == 1) {
                                                            abstractC1363kM5282f = abstractC1363k4;
                                                        } else {
                                                            if (c0902d2 == null) {
                                                                c0902d2 = new C0902d(new AbstractC1363k[16]);
                                                            }
                                                            if (abstractC1363kM5282f != null) {
                                                                c0902d2.m1675c(abstractC1363kM5282f);
                                                                abstractC1363kM5282f = null;
                                                            }
                                                            c0902d2.m1675c(abstractC1363k4);
                                                        }
                                                    }
                                                }
                                                if (i6 == 1) {
                                                }
                                            }
                                            abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d2);
                                        }
                                        break;
                                    }
                                    abstractC1363kM5282f = abstractC1363kM5282f.f4907n;
                                }
                            }
                        }
                    } else {
                        C1463e c1463e = ((C1660a) ((C2974r) AbstractC2739D.m5297u(interfaceC1470l)).getFocusOwner()).f5816e;
                        c1463e.m2593b(c1463e.f5119e, interfaceC1470l);
                    }
                }
            }
            if ((i4 & 4096) == 0 || !(abstractC1363k instanceof InterfaceC1460b)) {
                return;
            }
            InterfaceC1460b interfaceC1460b = (InterfaceC1460b) abstractC1363k;
            C1463e c1463e2 = ((C1660a) ((C2974r) AbstractC2739D.m5297u(interfaceC1460b)).getFocusOwner()).f5816e;
            c1463e2.m2593b(c1463e2.f5118d, interfaceC1460b);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m5399d(AbstractC1363k abstractC1363k) {
        if (abstractC1363k.f4914u) {
            m5397b(abstractC1363k, -1, 0);
        } else {
            AbstractC2350m.m4566D("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final int m5400e(InterfaceC1362j interfaceC1362j) {
        int i4 = interfaceC1362j instanceof C2723n ? 3 : 1;
        if (interfaceC1362j instanceof InterfaceC1449e) {
            i4 |= 4;
        }
        if (interfaceC1362j instanceof AppendedSemanticsElement) {
            i4 |= 8;
        }
        if (interfaceC1362j instanceof C3319l) {
            i4 |= 32;
        }
        if (interfaceC1362j instanceof C3311d) {
            i4 |= 256;
        }
        return interfaceC1362j instanceof C2722m ? i4 | 64 : i4;
    }

    /* JADX INFO: renamed from: f */
    public static final int m5401f(AbstractC1363k abstractC1363k) {
        int i4 = abstractC1363k.f4904k;
        if (i4 != 0) {
            return i4;
        }
        Class<?> cls = abstractC1363k.getClass();
        C2615x c2615x = f9499a;
        int iM5067c = c2615x.m5067c(cls);
        if (iM5067c >= 0) {
            return c2615x.f8968c[iM5067c];
        }
        int i5 = abstractC1363k instanceof InterfaceC2797t ? 3 : 1;
        if (abstractC1363k instanceof InterfaceC2783l) {
            i5 |= 4;
        }
        if (abstractC1363k instanceof InterfaceC2786m0) {
            i5 |= 8;
        }
        if (abstractC1363k instanceof InterfaceC2782k0) {
            i5 |= 16;
        }
        if (abstractC1363k instanceof InterfaceC2677d) {
            i5 |= 32;
        }
        if (abstractC1363k instanceof InterfaceC2778i0) {
            i5 |= 64;
        }
        if (abstractC1363k instanceof InterfaceC2796s) {
            i5 |= 128;
        }
        if (abstractC1363k instanceof InterfaceC2785m) {
            i5 |= 256;
        }
        if (abstractC1363k instanceof C1475q) {
            i5 |= 1024;
        }
        if (abstractC1363k instanceof InterfaceC1470l) {
            i5 |= 2048;
        }
        if (abstractC1363k instanceof InterfaceC1460b) {
            i5 |= 4096;
        }
        if (abstractC1363k instanceof InterfaceC2160c) {
            i5 |= 8192;
        }
        if (abstractC1363k instanceof C2530a) {
            i5 |= 16384;
        }
        if (abstractC1363k instanceof InterfaceC2775h) {
            i5 |= 32768;
        }
        if (abstractC1363k instanceof InterfaceC2792p0) {
            i5 |= 262144;
        }
        c2615x.m5070f(i5, cls);
        return i5;
    }

    /* JADX INFO: renamed from: g */
    public static final int m5402g(AbstractC1363k abstractC1363k) {
        if (!(abstractC1363k instanceof AbstractC2779j)) {
            return m5401f(abstractC1363k);
        }
        AbstractC2779j abstractC2779j = (AbstractC2779j) abstractC1363k;
        int iM5402g = abstractC2779j.f9541v;
        for (AbstractC1363k abstractC1363k2 = abstractC2779j.f9542w; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4907n) {
            iM5402g |= m5402g(abstractC1363k2);
        }
        return iM5402g;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m5403h(int i4) {
        return (i4 & 128) != 0;
    }
}
