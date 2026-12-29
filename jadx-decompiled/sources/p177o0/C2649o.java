package p177o0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p044J.C0899a;
import p045J0.EnumC0914j;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p186q0.C2736A;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: o0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2649o implements InterfaceC2632O {

    /* JADX INFO: renamed from: i */
    public EnumC0914j f9032i = EnumC0914j.f3547j;

    /* JADX INFO: renamed from: j */
    public float f9033j;

    /* JADX INFO: renamed from: k */
    public float f9034k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C2654t f9035l;

    public C2649o(C2654t c2654t) {
        this.f9035l = c2654t;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f9033j;
    }

    @Override // p177o0.InterfaceC2660z
    public final EnumC0914j getLayoutDirection() {
        return this.f9032i;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f9034k;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p177o0.InterfaceC2632O
    /* JADX INFO: renamed from: n0 */
    public final List mo5094n0(Object obj, InterfaceC3206e interfaceC3206e) throws NoSuchMethodException, ClassNotFoundException {
        C2736A c2736a;
        C2654t c2654t = this.f9035l;
        c2654t.m5117e();
        C2736A c2736a2 = c2654t.f9045i;
        int i4 = c2736a2.f9310D.f9402c;
        if (i4 != 1 && i4 != 3 && i4 != 2 && i4 != 4) {
            AbstractC2350m.m4566D("subcompose can only be used inside the measure or layout blocks");
            throw null;
        }
        HashMap map = c2654t.f9051o;
        Object obj2 = map.get(obj);
        Object obj3 = obj2;
        if (obj2 == null) {
            C2736A c2736a3 = (C2736A) c2654t.f9054r.remove(obj);
            if (c2736a3 != null) {
                int i5 = c2654t.f9059w;
                if (i5 <= 0) {
                    AbstractC2350m.m4566D("Check failed.");
                    throw null;
                }
                c2654t.f9059w = i5 - 1;
                c2736a = c2736a3;
            } else {
                C2736A c2736aM5121j = c2654t.m5121j(obj);
                if (c2736aM5121j == null) {
                    int i6 = c2654t.f9048l;
                    C2736A c2736a4 = new C2736A(2);
                    c2736a2.f9330s = true;
                    c2736a2.m5263w(i6, c2736a4);
                    c2736a2.f9330s = false;
                    c2736a = c2736a4;
                } else {
                    c2736a = c2736aM5121j;
                }
            }
            map.put(obj, c2736a);
            obj3 = c2736a;
        }
        C2736A c2736a5 = (C2736A) obj3;
        if (AbstractC2349l.m4549U(c2654t.f9048l, c2736a2.m5255o()) != c2736a5) {
            int iM1683k = ((C0899a) c2736a2.m5255o()).f3511i.m1683k(c2736a5);
            int i7 = c2654t.f9048l;
            if (iM1683k < i7) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i7 != iM1683k) {
                c2736a2.f9330s = true;
                c2736a2.m5231G(iM1683k, i7, 1);
                c2736a2.f9330s = false;
            }
        }
        c2654t.f9048l++;
        c2654t.m5120h(c2736a5, obj, interfaceC3206e);
        return (i4 == 1 || i4 == 3) ? c2736a5.f9310D.f9417r.m5314a0() : c2736a5.m5252l();
    }

    @Override // p177o0.InterfaceC2660z
    /* JADX INFO: renamed from: o */
    public final boolean mo5109o() {
        int i4 = this.f9035l.f9045i.f9310D.f9402c;
        return i4 == 4 || i4 == 2;
    }

    @Override // p177o0.InterfaceC2660z
    /* JADX INFO: renamed from: w */
    public final InterfaceC2659y mo5111w(int i4, int i5, Map map, InterfaceC3204c interfaceC3204c) {
        if ((i4 & (-16777216)) == 0 && ((-16777216) & i5) == 0) {
            return new C2648n(i4, i5, map, this, this.f9035l, interfaceC3204c);
        }
        AbstractC2350m.m4566D("Size(" + i4 + " x " + i5 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }
}
