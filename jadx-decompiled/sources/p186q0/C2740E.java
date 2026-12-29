package p186q0;

import java.util.NoSuchElementException;
import p018D2.ViewOnAttachStateChangeListenerC0368x;
import p035H.InterfaceC0717e0;
import p044J.C0899a;
import p044J.C0902d;
import p045J0.C0913i;
import p074P2.C1240i;
import p107Z.C1507d;
import p111a.AbstractC1541a;
import p112a0.C1549H;
import p112a0.InterfaceC1571o;
import p127d0.C2003b;
import p152i3.C2246m;
import p158k0.C2387f;
import p159k1.C2412i;
import p191r0.AbstractC2940a;
import p195s.C3048o;
import p199t.C3070B0;
import p199t.C3108h;
import p199t.C3114k;
import p199t.InterfaceC3100d;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3208g;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p216w3.C3295s;
import p222y.C3375t;
import p227z.C3463f;

/* JADX INFO: renamed from: q0.E */
/* JADX INFO: loaded from: classes.dex */
public final class C2740E extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9349j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9350k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f9351l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f9352m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2740E(Object obj, Object obj2, Object obj3, int i4) {
        super(0);
        this.f9349j = i4;
        this.f9350k = obj;
        this.f9351l = obj2;
        this.f9352m = obj3;
    }

    /* JADX WARN: Type inference failed for: r4v13, types: [v3.a, w3.i] */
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
    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        int i4 = this.f9349j;
        C2246m c2246m = C2246m.f7694a;
        Object obj = this.f9352m;
        Object obj2 = this.f9351l;
        Object obj3 = this.f9350k;
        switch (i4) {
            case 0:
                C2744I c2744i = (C2744I) obj;
                C2742G c2742g = (C2742G) obj3;
                C2744I c2744i2 = c2742g.f9360E;
                c2744i2.f9409j = 0;
                C0902d c0902dM5261u = c2744i2.f9400a.m5261u();
                int i5 = c0902dM5261u.f3519k;
                if (i5 > 0) {
                    Object[] objArr = c0902dM5261u.f3517i;
                    int i6 = 0;
                    do {
                        C2742G c2742g2 = ((C2736A) objArr[i6]).f9310D.f9418s;
                        AbstractC3284h.m5895b(c2742g2);
                        c2742g2.f9362o = c2742g2.f9363p;
                        c2742g2.f9363p = Integer.MAX_VALUE;
                        if (c2742g2.f9364q == 2) {
                            c2742g2.f9364q = 3;
                        }
                        i6++;
                    } while (i6 < i5);
                }
                C2736A c2736a = c2744i2.f9400a;
                C2736A c2736a2 = c2744i2.f9400a;
                C0902d c0902dM5261u2 = c2736a.m5261u();
                int i7 = c0902dM5261u2.f3519k;
                if (i7 > 0) {
                    Object[] objArr2 = c0902dM5261u2.f3517i;
                    int i8 = 0;
                    do {
                        C2742G c2742g3 = ((C2736A) objArr2[i8]).f9310D.f9418s;
                        AbstractC3284h.m5895b(c2742g3);
                        c2742g3.f9371x.getClass();
                        i8++;
                    } while (i8 < i7);
                }
                C2791p c2791p = c2742g.mo5309i().f9563Q;
                if (c2791p != null) {
                    boolean z4 = c2791p.f9428o;
                    C0899a c0899a = (C0899a) c2744i.f9400a.m5253m();
                    int i9 = c0899a.f3511i.f3519k;
                    for (int i10 = 0; i10 < i9; i10++) {
                        AbstractC2748M abstractC2748MMo5367E0 = ((AbstractC2760Z) ((C2736A) c0899a.get(i10)).f9309C.f3044d).mo5367E0();
                        if (abstractC2748MMo5367E0 != null) {
                            abstractC2748MMo5367E0.f9428o = z4;
                        }
                    }
                }
                ((AbstractC2748M) obj2).mo5337j0().mo5113c();
                if (c2742g.mo5309i().f9563Q != null) {
                    C0899a c0899a2 = (C0899a) c2744i.f9400a.m5253m();
                    int i11 = c0899a2.f3511i.f3519k;
                    for (int i12 = 0; i12 < i11; i12++) {
                        AbstractC2748M abstractC2748MMo5367E1 = ((AbstractC2760Z) ((C2736A) c0899a2.get(i12)).f9309C.f3044d).mo5367E0();
                        if (abstractC2748MMo5367E1 != null) {
                            abstractC2748MMo5367E1.f9428o = false;
                        }
                    }
                }
                C0902d c0902dM5261u3 = c2736a2.m5261u();
                int i13 = c0902dM5261u3.f3519k;
                if (i13 > 0) {
                    Object[] objArr3 = c0902dM5261u3.f3517i;
                    int i14 = 0;
                    do {
                        C2742G c2742g4 = ((C2736A) objArr3[i14]).f9310D.f9418s;
                        AbstractC3284h.m5895b(c2742g4);
                        int i15 = c2742g4.f9362o;
                        int i16 = c2742g4.f9363p;
                        if (i15 != i16 && i16 == Integer.MAX_VALUE) {
                            c2742g4.m5304b0();
                        }
                        i14++;
                    } while (i14 < i13);
                }
                C0902d c0902dM5261u4 = c2736a2.m5261u();
                int i17 = c0902dM5261u4.f3519k;
                if (i17 > 0) {
                    Object[] objArr4 = c0902dM5261u4.f3517i;
                    int i18 = 0;
                    do {
                        C2742G c2742g5 = ((C2736A) objArr4[i18]).f9310D.f9418s;
                        AbstractC3284h.m5895b(c2742g5);
                        C2737B c2737b = c2742g5.f9371x;
                        c2737b.getClass();
                        c2737b.f9340c = false;
                        i18++;
                    } while (i18 < i17);
                }
                return c2246m;
            case 1:
                C1549H c1549h = AbstractC2760Z.f9476L;
                ((AbstractC2760Z) obj3).m5363A0((InterfaceC1571o) obj2, (C2003b) obj);
                return c2246m;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC2940a abstractC2940a = (AbstractC2940a) obj3;
                abstractC2940a.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC0368x) obj2);
                C1240i c1240i = (C1240i) obj;
                AbstractC3284h.m5898e(c1240i, "listener");
                AbstractC1541a.m2804J(abstractC2940a).f7383a.remove(c1240i);
                return c2246m;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C2738C c2738c = (C2738C) obj;
                ((C3295s) obj3).f11164i = ((C3048o) obj2).f10454y.mo1d(c2738c.f9346i.mo3767c(), c2738c.getLayoutDirection(), c2738c);
                return c2246m;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C3114k c3114k = (C3114k) obj3;
                C2387f c2387f = c3114k.f10691y;
                while (true) {
                    C0902d c0902d = c2387f.f8297a;
                    if (c0902d.m1685m()) {
                        if (c0902d.m1684l()) {
                            throw new NoSuchElementException("MutableVector is empty.");
                        }
                        C1507d c1507d = (C1507d) ((C3108h) c0902d.f3517i[c0902d.f3519k - 1]).f10657a.mo135a();
                        if (c1507d == null ? true : c3114k.m5761E0(c1507d, c3114k.f10686C)) {
                            ((C3108h) c0902d.m1687o(c0902d.f3519k - 1)).f10658b.resumeWith(c2246m);
                        }
                    }
                }
                if (c3114k.f10685B) {
                    C1507d c1507dM5760D0 = c3114k.m5760D0();
                    if (c1507dM5760D0 != null && c3114k.m5761E0(c1507dM5760D0, c3114k.f10686C)) {
                        c3114k.f10685B = false;
                    }
                }
                ((C3070B0) obj2).f10535e = C3114k.m5759C0(c3114k, (InterfaceC3100d) obj);
                return c2246m;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return new C3375t((InterfaceC3208g) ((InterfaceC0717e0) obj3).getValue(), (InterfaceC3204c) ((InterfaceC0717e0) obj2).getValue(), ((Number) ((InterfaceC3202a) obj).mo135a()).intValue());
            default:
                C3463f c3463f = (C3463f) obj3;
                C1507d c1507dM6069C0 = C3463f.m6069C0(c3463f, (AbstractC2760Z) obj2, (AbstractC3285i) obj);
                if (c1507dM6069C0 == null) {
                    return null;
                }
                C3114k c3114k2 = c3463f.f11750v;
                if (C0913i.m1718a(c3114k2.f10686C, 0L)) {
                    throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return c1507dM6069C0.m2733e(c3114k2.m5763G0(c1507dM6069C0, c3114k2.f10686C) ^ (-9223372034707292160L));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2740E(C3463f c3463f, AbstractC2760Z abstractC2760Z, InterfaceC3202a interfaceC3202a) {
        super(0);
        this.f9349j = 6;
        this.f9350k = c3463f;
        this.f9351l = abstractC2760Z;
        this.f9352m = (AbstractC3285i) interfaceC3202a;
    }
}
