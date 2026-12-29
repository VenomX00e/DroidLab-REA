package p058M0;

import androidx.compose.foundation.layout.C1655b;
import androidx.compose.p116ui.layout.AbstractC1665a;
import androidx.compose.p116ui.semantics.AppendedSemanticsElement;
import java.util.concurrent.atomic.AtomicInteger;
import p019D3.AbstractC0388i;
import p035H.C0654A0;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0733m;
import p035H.C0741q;
import p035H.InterfaceC0717e0;
import p035H.InterfaceC0740p0;
import p038H3.C0770c;
import p045J0.C0905a;
import p071P.AbstractC1197g;
import p071P.C1192b;
import p075Q.AbstractC1256m;
import p075Q.C1252i;
import p075Q.C1253j;
import p075Q.InterfaceC1254k;
import p087T.AbstractC1365m;
import p087T.InterfaceC1364l;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p158k0.C2394m;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p163l0.C2516c;
import p177o0.C2646l;
import p177o0.InterfaceC2632O;
import p177o0.InterfaceC2658x;
import p177o0.InterfaceC2659y;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.InterfaceC2773g;
import p191r0.AbstractC2915M;
import p191r0.C2974r;
import p199t.C3107g0;
import p199t.C3126q;
import p199t.InterfaceC3084P;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p213w0.AbstractC3249j;
import p213w0.C3257r;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p216w3.C3292p;
import p217x.C3303E;
import p217x.C3320m;
import p217x.C3321n;
import p217x.C3325r;
import p222y.C3376u;

/* JADX INFO: renamed from: M0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1062m extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3954j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f3955k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f3956l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1062m(Object obj, int i4, Object obj2) {
        super(2);
        this.f3954j = i4;
        this.f3955k = obj;
        this.f3956l = obj2;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        int i4 = this.f3954j;
        C0702Z c0702z = C0733m.f2959a;
        int i5 = 1;
        int i6 = 2;
        C2246m c2246m = C2246m.f7694a;
        Object obj3 = this.f3956l;
        Object obj4 = this.f3955k;
        switch (i4) {
            case 0:
                C0741q c0741q = (C0741q) obj;
                C1071v c1071v = (C1071v) obj4;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q.m1429A()) {
                    c0741q.m1442O();
                } else {
                    C1057h c1057h = C1057h.f3937m;
                    AtomicInteger atomicInteger = AbstractC3249j.f11034a;
                    AppendedSemanticsElement appendedSemanticsElement = new AppendedSemanticsElement(c1057h, false);
                    boolean zM1467i = c0741q.m1467i(c1071v);
                    Object objM1438J = c0741q.m1438J();
                    if (zM1467i || objM1438J == c0702z) {
                        objM1438J = new C1059j(c1071v, 1);
                        c0741q.m1457b0(objM1438J);
                    }
                    InterfaceC1364l interfaceC1364lM943o = AbstractC0388i.m943o(AbstractC1665a.m3304c(appendedSemanticsElement, (InterfaceC3204c) objM1438J), c1071v.getCanCalculatePosition() ? 1.0f : 0.0f);
                    C1192b c1192bM2143b = AbstractC1197g.m2143b(606497925, new C0654A0(i6, (InterfaceC0717e0) obj3), c0741q);
                    int i7 = c0741q.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q, interfaceC1364lM943o);
                    InterfaceC2773g.f9532h.getClass();
                    C2781k c2781k = C2771f.f9527b;
                    c0741q.m1449V();
                    if (c0741q.f2998O) {
                        c0741q.m1471m(c2781k);
                    } else {
                        c0741q.m1463e0();
                    }
                    C0713d.m1376N(c0741q, C1064o.f3959a, C2771f.f9530e);
                    C0713d.m1376N(c0741q, interfaceC0740p0M1472n, C2771f.f9529d);
                    C2769e c2769e = C2771f.f9531f;
                    if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i7))) {
                        AbstractC1489d.m2670t(i7, c0741q, i7, c2769e);
                    }
                    C0713d.m1376N(c0741q, interfaceC1364lM2429b, C2771f.f9528c);
                    c1192bM2143b.mo63f(c0741q, 6);
                    c0741q.m1476r(true);
                }
                return c2246m;
            case 1:
                C0741q c0741q2 = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q2.m1429A()) {
                    c0741q2.m1442O();
                } else {
                    Boolean bool = (Boolean) ((C2646l) obj4).f9023f.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    InterfaceC3206e interfaceC3206e = (InterfaceC3206e) obj3;
                    c0741q2.m1448U(bool);
                    boolean zM1466h = c0741q2.m1466h(zBooleanValue);
                    c0741q2.m1446S(-869707859);
                    if (zBooleanValue) {
                        interfaceC3206e.mo63f(c0741q2, 0);
                    } else {
                        c0741q2.m1473o(zM1466h);
                    }
                    c0741q2.m1476r(false);
                    c0741q2.m1479u();
                }
                return c2246m;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ((Number) obj2).intValue();
                AbstractC2915M.m5579a((C2974r) obj4, (InterfaceC3206e) obj3, (C0741q) obj, C0713d.m1379Q(1));
                return c2246m;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                long j4 = ((C1506c) obj2).f5254a;
                AbstractC2517d.m4917j((C2516c) obj4, (C2394m) obj);
                C0770c c0770c = ((C3107g0) obj3).f10639B;
                if (c0770c != null) {
                    c0770c.mo1552q(new C3126q(j4));
                }
                return c2246m;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C0741q c0741q3 = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q3.m1429A()) {
                    c0741q3.m1442O();
                } else {
                    ((C1192b) obj4).mo955c((C1655b) obj3, c0741q3, 0);
                }
                return c2246m;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                InterfaceC2632O interfaceC2632O = (InterfaceC2632O) obj;
                long j5 = ((C0905a) obj2).f3531a;
                return ((InterfaceC2658x) obj4).mo65a(interfaceC2632O, interfaceC2632O.mo5094n0(c2246m, new C1192b(-1945019079, true, new C1062m((C1192b) obj3, 4, new C1655b(interfaceC2632O, j5)))), j5);
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                C0741q c0741q4 = (C0741q) obj;
                int iIntValue = ((Number) obj2).intValue();
                C3321n c3321n = (C3321n) obj4;
                C3320m c3320m = (C3320m) obj3;
                Object obj5 = c3320m.f11221a;
                if ((iIntValue & 3) == 2 && c0741q4.m1429A()) {
                    c0741q4.m1442O();
                } else {
                    C3376u c3376u = (C3376u) c3321n.f11226b.mo135a();
                    int iM5951b = c3320m.f11222b;
                    if ((iM5951b >= c3376u.m5952c() || !c3376u.m5953d(iM5951b).equals(obj5)) && (iM5951b = c3376u.m5951b(obj5)) != -1) {
                        c3320m.f11222b = iM5951b;
                    }
                    boolean z4 = iM5951b != -1;
                    c0741q4.m1448U(Boolean.valueOf(z4));
                    boolean zM1466h2 = c0741q4.m1466h(z4);
                    c0741q4.m1446S(-869707859);
                    if (z4) {
                        c0741q4.m1446S(-2120139493);
                        AbstractC2350m.m4575d(c3376u, c3321n.f11225a, iM5951b, obj5, c0741q4, 0);
                        c0741q4.m1476r(false);
                    } else {
                        c0741q4.m1473o(zM1466h2);
                    }
                    c0741q4.m1476r(false);
                    c0741q4.m1479u();
                    boolean zM1467i2 = c0741q4.m1467i(c3320m);
                    Object objM1438J2 = c0741q4.m1438J();
                    if (zM1467i2 || objM1438J2 == c0702z) {
                        objM1438J2 = new C3257r(i5, c3320m);
                        c0741q4.m1457b0(objM1438J2);
                    }
                    C0713d.m1383c(obj5, (InterfaceC3204c) objM1438J2, c0741q4);
                }
                return c2246m;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                return (InterfaceC2659y) ((InterfaceC3206e) obj3).mo63f(new C3325r((C3321n) obj4, (InterfaceC2632O) obj), new C0905a(((C0905a) obj2).f3531a));
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C0741q c0741q5 = (C0741q) obj;
                C3303E c3303e = (C3303E) obj4;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q5.m1429A()) {
                    c0741q5.m1442O();
                } else {
                    c0741q5.m1446S(-796080049);
                    C1252i c1252i = (C1252i) AbstractC0388i.m916O(new Object[0], C1252i.f4584d, C1253j.f4588k, c0741q5, 3072, 4);
                    c1252i.f4587c = (InterfaceC1254k) c0741q5.m1470l(AbstractC1256m.f4594a);
                    c0741q5.m1476r(false);
                    c3303e.f11179b.setValue(c1252i);
                    ((C1192b) obj3).mo955c(c3303e, c0741q5, 0);
                }
                return c2246m;
            default:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                C3292p c3292p = (C3292p) obj4;
                c3292p.f11161i += ((InterfaceC3084P) obj3).mo5751a(fFloatValue - c3292p.f11161i);
                return c2246m;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1062m(C2974r c2974r, InterfaceC3206e interfaceC3206e, int i4) {
        super(2);
        this.f3954j = 2;
        this.f3955k = c2974r;
        this.f3956l = interfaceC3206e;
    }
}
