package p185q;

import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0733m;
import p035H.C0741q;
import p071P.C1192b;
import p075Q.C1251h;
import p079R.C1301s;
import p152i3.C2246m;
import p176o.C2582A;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3207f;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2715f extends AbstractC3285i implements InterfaceC3207f {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1301s f9234j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9235k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C2724o f9236l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C1192b f9237m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2715f(C1301s c1301s, Object obj, C2724o c2724o, C1192b c1192b) {
        super(3);
        this.f9234j = c1301s;
        this.f9235k = obj;
        this.f9236l = c2724o;
        this.f9237m = c1192b;
    }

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
    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        InterfaceC2729t interfaceC2729t = (InterfaceC2729t) obj;
        C0741q c0741q = (C0741q) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? c0741q.m1465g(interfaceC2729t) : c0741q.m1467i(interfaceC2729t) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            C1301s c1301s = this.f9234j;
            boolean zM1465g = c0741q.m1465g(c1301s);
            Object obj4 = this.f9235k;
            boolean zM1467i = zM1465g | c0741q.m1467i(obj4);
            C2724o c2724o = this.f9236l;
            boolean zM1467i2 = zM1467i | c0741q.m1467i(c2724o);
            Object objM1438J = c0741q.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (zM1467i2 || objM1438J == c0702z) {
                objM1438J = new C1251h(c1301s, obj4, c2724o, 3);
                c0741q.m1457b0(objM1438J);
            }
            C0713d.m1383c(interfaceC2729t, (InterfaceC3204c) objM1438J, c0741q);
            C2582A c2582a = c2724o.f9264c;
            AbstractC3284h.m5896c(interfaceC2729t, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
            c2582a.m4984i(obj4, ((C2730u) interfaceC2729t).f9285a);
            Object objM1438J2 = c0741q.m1438J();
            if (objM1438J2 == c0702z) {
                objM1438J2 = new C2721l();
                c0741q.m1457b0(objM1438J2);
            }
            this.f9237m.mo1040j((C2721l) objM1438J2, obj4, c0741q, 0);
        }
        return C2246m.f7694a;
    }
}
