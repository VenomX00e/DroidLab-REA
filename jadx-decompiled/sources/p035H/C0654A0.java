package p035H;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p010C.C0051g;
import p029F3.AbstractC0624y;
import p029F3.C0590g;
import p029F3.InterfaceC0588f;
import p038H3.C0770c;
import p044J.C0904f;
import p058M0.AbstractC1065p;
import p058M0.C1071v;
import p071P.C1192b;
import p079R.AbstractC1308z;
import p079R.C1304v;
import p087T.AbstractC1365m;
import p087T.C1359g;
import p087T.C1361i;
import p087T.InterfaceC1362j;
import p087T.InterfaceC1364l;
import p112a0.C1549H;
import p112a0.InterfaceC1571o;
import p127d0.C2003b;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p158k0.C2394m;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p176o.C2585D;
import p185q.C2696H;
import p185q.EnumC2732w;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.C2736A;
import p186q0.C2740E;
import p186q0.C2765c;
import p186q0.C2776h0;
import p190r.C2831I;
import p191r0.AbstractC2940a;
import p191r0.C2941a0;
import p191r0.C2974r;
import p199t.C3103e0;
import p199t.C3107g0;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;
import p216w3.AbstractC3298v;
import p216w3.C3292p;
import p222y.AbstractC3348D;

/* JADX INFO: renamed from: H.A0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0654A0 extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f2719j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2720k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0654A0(int i4, int i5, Object obj) {
        super(2);
        this.f2719j = i5;
        this.f2720k = obj;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x030b  */
    /* JADX WARN: Code duplicated, block: B:143:0x030f A[Catch: all -> 0x02ff, LOOP:5: B:125:0x02ce->B:143:0x030f, LOOP_END, TryCatch #0 {all -> 0x02ff, blocks: (B:118:0x02ab, B:120:0x02bb, B:122:0x02c1, B:125:0x02ce, B:127:0x02dc, B:129:0x02e6, B:131:0x02ec, B:133:0x02f5, B:138:0x0301, B:139:0x0304, B:143:0x030f, B:153:0x0336, B:144:0x0314, B:145:0x031a, B:147:0x0320, B:149:0x0328, B:152:0x0332), top: B:161:0x02ab }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0336 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [v3.c, w3.i] */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.lang.Object, v3.f, w3.i] */
    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        long j4;
        Collection collectionM4556b0;
        int i4 = 8;
        long j5 = -9187201950435737472L;
        InterfaceC0588f interfaceC0588fM1279t = null;
        char c2 = 7;
        boolean z4 = false;
        int i5 = 1;
        switch (this.f2719j) {
            case 0:
                Set set = (Set) obj;
                C0662E0 c0662e0 = (C0662E0) this.f2720k;
                synchronized (c0662e0.f2755b) {
                    try {
                        if (((EnumC0754w0) c0662e0.f2771r.getValue()).compareTo(EnumC0754w0.f3079m) >= 0) {
                            C2585D c2585d = c0662e0.f2760g;
                            if (set instanceof C0904f) {
                                C2585D c2585d2 = ((C0904f) set).f3530i;
                                Object[] objArr = c2585d2.f8878b;
                                long[] jArr = c2585d2.f8877a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i6 = 0;
                                    while (true) {
                                        long j6 = jArr[i6];
                                        int i7 = i4;
                                        int i8 = length;
                                        if ((((~j6) << c2) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i9 = 8 - ((~(i6 - i8)) >>> 31);
                                            for (int i10 = 0; i10 < i9; i10++) {
                                                if ((j6 & 255) < 128) {
                                                    Object obj3 = objArr[(i6 << 3) + i10];
                                                    if (!(obj3 instanceof AbstractC1308z) || ((AbstractC1308z) obj3).m2351e(1)) {
                                                        c2585d.m4985a(obj3);
                                                    }
                                                }
                                                j6 >>= i7;
                                            }
                                            if (i9 == i7) {
                                                length = i8;
                                                if (i6 != length) {
                                                    i6++;
                                                    i4 = i7;
                                                    c2 = 7;
                                                }
                                            }
                                        } else {
                                            length = i8;
                                            if (i6 != length) {
                                                i6++;
                                                i4 = i7;
                                                c2 = 7;
                                            }
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof AbstractC1308z) || ((AbstractC1308z) obj4).m2351e(1)) {
                                        c2585d.m4985a(obj4);
                                    }
                                }
                            }
                            interfaceC0588fM1279t = c0662e0.m1279t();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (interfaceC0588fM1279t != null) {
                    ((C0590g) interfaceC0588fM1279t).resumeWith(C2246m.f7694a);
                }
                return C2246m.f7694a;
            case 1:
                Set set2 = (Set) obj;
                if (set2 instanceof C0904f) {
                    C2585D c2585d3 = ((C0904f) set2).f3530i;
                    Object[] objArr2 = c2585d3.f8878b;
                    long[] jArr2 = c2585d3.f8877a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i11 = 0;
                        while (true) {
                            long j7 = jArr2[i11];
                            if ((((~j7) << 7) & j7 & j5) != j5) {
                                int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                int i13 = 0;
                                while (true) {
                                    if (i13 < i12) {
                                        if ((j7 & 255) < 128) {
                                            Object obj5 = objArr2[(i11 << 3) + i13];
                                            if (!(obj5 instanceof AbstractC1308z) || ((AbstractC1308z) obj5).m2351e(4)) {
                                                ((C0770c) this.f2720k).mo1552q(set2);
                                            }
                                        }
                                        j7 >>= 8;
                                        i13++;
                                        j5 = j5;
                                    } else {
                                        j4 = j5;
                                        if (i12 == 8) {
                                        }
                                    }
                                }
                            } else {
                                j4 = j5;
                            }
                            if (i11 != length2) {
                                i11++;
                                j5 = j4;
                            }
                        }
                    }
                } else {
                    Set set3 = set2;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        for (Object obj6 : set3) {
                            if (!(obj6 instanceof AbstractC1308z) || ((AbstractC1308z) obj6).m2351e(4)) {
                                ((C0770c) this.f2720k).mo1552q(set2);
                            }
                        }
                    }
                }
                return C2246m.f7694a;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C0741q c0741q = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q.m1429A()) {
                    c0741q.m1442O();
                } else {
                    InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) this.f2720k;
                    C0655B c0655b = AbstractC1065p.f3960a;
                    ((InterfaceC3206e) interfaceC0717e0.getValue()).mo63f(c0741q, 0);
                }
                return C2246m.f7694a;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ((Number) obj2).intValue();
                ((C1071v) this.f2720k).mo1939a((C0741q) obj, C0713d.m1379Q(1));
                return C2246m.f7694a;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                Collection collection = (Set) obj;
                C1304v c1304v = (C1304v) this.f2720k;
                AtomicReference atomicReference = c1304v.f4733b;
                while (true) {
                    Object obj7 = atomicReference.get();
                    if (obj7 == null) {
                        collectionM4556b0 = collection;
                    } else if (obj7 instanceof Set) {
                        collectionM4556b0 = AbstractC2348k.m4531m0(new Set[]{obj7, collection});
                    } else {
                        if (!(obj7 instanceof List)) {
                            C0713d.m1402v("Unexpected notification");
                            throw null;
                        }
                        collectionM4556b0 = AbstractC2349l.m4556b0((Collection) obj7, AbstractC2350m.m4591t(collection));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj7, collectionM4556b0)) {
                            if (C1304v.m2340a(c1304v)) {
                                c1304v.f4732a.mo64h(new C0051g(11, c1304v));
                            }
                            return C2246m.f7694a;
                        }
                    } while (atomicReference.get() == obj7);
                }
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                InterfaceC1364l interfaceC1364l = (InterfaceC1364l) obj;
                InterfaceC1364l interfaceC1364lM2428a = (InterfaceC1362j) obj2;
                C0741q c0741q2 = (C0741q) this.f2720k;
                if (interfaceC1364lM2428a instanceof C1359g) {
                    ?? r4 = ((C1359g) interfaceC1364lM2428a).f4899c;
                    AbstractC3298v.m5910d(3, r4);
                    interfaceC1364lM2428a = AbstractC1365m.m2428a(c0741q2, (InterfaceC1364l) r4.mo955c(C1361i.f4901a, c0741q2, 0));
                }
                return interfaceC1364l.mo2415d(interfaceC1364lM2428a);
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                EnumC2732w enumC2732w = (EnumC2732w) obj;
                EnumC2732w enumC2732w2 = (EnumC2732w) obj2;
                EnumC2732w enumC2732w3 = EnumC2732w.f9292k;
                if (enumC2732w == enumC2732w3 && enumC2732w2 == enumC2732w3 && !((C2696H) this.f2720k).f9184a.f9212c) {
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                InterfaceC1571o interfaceC1571o = (InterfaceC1571o) obj;
                C2003b c2003b = (C2003b) obj2;
                AbstractC2760Z abstractC2760Z = (AbstractC2760Z) this.f2720k;
                C2736A c2736a = abstractC2760Z.f9491s;
                if (c2736a.m5228D()) {
                    C2776h0 snapshotObserver = ((C2974r) AbstractC2739D.m5298v(c2736a)).getSnapshotObserver();
                    C1549H c1549h = AbstractC2760Z.f9476L;
                    snapshotObserver.m5420a(abstractC2760Z, C2765c.f9505m, new C2740E(abstractC2760Z, interfaceC1571o, c2003b, i5));
                    abstractC2760Z.f9489J = false;
                } else {
                    abstractC2760Z.f9489J = true;
                }
                return C2246m.f7694a;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                ((Number) obj2).intValue();
                ((C2831I) this.f2720k).m5456a((C0741q) obj, C0713d.m1379Q(1));
                return C2246m.f7694a;
            case 9:
                C0741q c0741q3 = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q3.m1429A()) {
                    c0741q3.m1442O();
                } else {
                    ((AbstractC2940a) this.f2720k).mo1939a(c0741q3, 0);
                }
                return C2246m.f7694a;
            case 10:
                ((Number) obj2).intValue();
                ((C2941a0) this.f2720k).mo1939a((C0741q) obj, C0713d.m1379Q(1));
                return C2246m.f7694a;
            case 11:
                float fFloatValue = ((Number) obj2).floatValue();
                ((C2394m) obj).m4711a();
                ((C3292p) this.f2720k).f11161i = fFloatValue;
                return C2246m.f7694a;
            case 12:
                float fFloatValue2 = ((Number) obj).floatValue();
                float fFloatValue3 = ((Number) obj2).floatValue();
                C3107g0 c3107g0 = (C3107g0) this.f2720k;
                AbstractC0624y.m1215r(c3107g0.m2418q0(), null, new C3103e0(c3107g0, fFloatValue2, fFloatValue3, null), 3);
                return Boolean.TRUE;
            case 13:
                ((Number) obj2).intValue();
                AbstractC2517d.m4912e((C1192b) this.f2720k, (C0741q) obj, C0713d.m1379Q(7));
                return C2246m.f7694a;
            default:
                int iIntValue = ((Number) obj2).intValue();
                AbstractC3348D abstractC3348D = (AbstractC3348D) this.f2720k;
                abstractC3348D.f11305r.m1413h(abstractC3348D.m5935d(iIntValue));
                return C2246m.f7694a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0654A0(int i4, Object obj) {
        super(2);
        this.f2719j = i4;
        this.f2720k = obj;
    }
}
