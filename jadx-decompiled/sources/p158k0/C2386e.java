package p158k0;

import java.util.ArrayList;
import java.util.List;
import p044J.C0902d;
import p068O1.C1125D;
import p087T.AbstractC1363k;
import p107Z.C1506c;
import p110Z2.C1522a;
import p156j3.C2357t;
import p176o.AbstractC2605n;
import p176o.C2604m;
import p176o.C2616y;
import p177o0.InterfaceC2644j;
import p180p.AbstractC2673a;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.AbstractC2779j;
import p186q0.InterfaceC2782k0;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: k0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2386e extends C2387f {

    /* JADX INFO: renamed from: b */
    public final AbstractC1363k f8289b;

    /* JADX INFO: renamed from: c */
    public final C1125D f8290c;

    /* JADX INFO: renamed from: d */
    public final C2604m f8291d;

    /* JADX INFO: renamed from: e */
    public AbstractC2760Z f8292e;

    /* JADX INFO: renamed from: f */
    public C2388g f8293f;

    /* JADX INFO: renamed from: g */
    public boolean f8294g;

    /* JADX INFO: renamed from: h */
    public boolean f8295h;

    /* JADX INFO: renamed from: i */
    public boolean f8296i;

    public C2386e(AbstractC1363k abstractC1363k) {
        super(0);
        this.f8289b = abstractC1363k;
        C1125D c1125d = new C1125D();
        c1125d.f4149b = new long[2];
        this.f8290c = c1125d;
        this.f8291d = new C2604m(2);
        this.f8295h = true;
        this.f8296i = true;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0287  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T.k] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T.k] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25, types: [T.k] */
    /* JADX WARN: Type inference failed for: r5v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [J.d] */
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
    @Override // p158k0.C2387f
    /* JADX INFO: renamed from: a */
    public final boolean mo4700a(C2604m c2604m, InterfaceC2644j interfaceC2644j, C1522a c1522a, boolean z4) {
        C2604m c2604m2;
        C1125D c1125d;
        Object obj;
        boolean z5;
        boolean z6;
        C2388g c2388g;
        int i4;
        boolean z7;
        boolean zMo4700a = super.mo4700a(c2604m, interfaceC2644j, c1522a, z4);
        ?? M5282f = this.f8289b;
        boolean z8 = true;
        if (!M5282f.f4914u) {
            return true;
        }
        ?? c0902d = 0;
        while (M5282f != 0) {
            if (M5282f instanceof InterfaceC2782k0) {
                this.f8292e = AbstractC2739D.m5294r((InterfaceC2782k0) M5282f, 16);
            } else if ((M5282f.f4904k & 16) != 0 && (M5282f instanceof AbstractC2779j)) {
                AbstractC1363k abstractC1363k = ((AbstractC2779j) M5282f).f9542w;
                int i5 = 0;
                M5282f = M5282f;
                c0902d = c0902d;
                while (abstractC1363k != null) {
                    if ((abstractC1363k.f4904k & 16) != 0) {
                        i5++;
                        c0902d = c0902d;
                        if (i5 == 1) {
                            M5282f = abstractC1363k;
                        } else {
                            if (c0902d == 0) {
                                c0902d = new C0902d(new AbstractC1363k[16]);
                            }
                            if (M5282f != 0) {
                                c0902d.m1675c(M5282f);
                                M5282f = 0;
                            }
                            c0902d.m1675c(abstractC1363k);
                        }
                    }
                    abstractC1363k = abstractC1363k.f4907n;
                    M5282f = M5282f;
                    c0902d = c0902d;
                }
                if (i5 == 1) {
                }
            }
            M5282f = AbstractC2739D.m5282f(c0902d);
        }
        int iM5023e = c2604m.m5023e();
        int i6 = 0;
        while (true) {
            c2604m2 = this.f8291d;
            c1125d = this.f8290c;
            if (i6 >= iM5023e) {
                break;
            }
            long jM5021c = c2604m.m5021c(i6);
            C2394m c2394m = (C2394m) c2604m.m5024f(i6);
            if (c1125d.m2016b(jM5021c)) {
                boolean z9 = z8;
                long j4 = c2394m.f8313g;
                long j5 = c2394m.f8309c;
                if (C1506c.m2724f(j4) && C1506c.m2724f(j5)) {
                    z7 = z9;
                    List list = c2394m.f8317k;
                    C2357t c2357t = C2357t.f8136i;
                    if (list == null) {
                        list = c2357t;
                    }
                    ArrayList arrayList = new ArrayList(list.size());
                    List list2 = c2394m.f8317k;
                    if (list2 == null) {
                        list2 = c2357t;
                    }
                    int size = list2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = size;
                        C2383b c2383b = (C2383b) list2.get(i7);
                        long j6 = jM5021c;
                        long j7 = c2383b.f8280b;
                        if (C1506c.m2724f(j7)) {
                            long j8 = c2383b.f8279a;
                            AbstractC2760Z abstractC2760Z = this.f8292e;
                            AbstractC3284h.m5895b(abstractC2760Z);
                            arrayList.add(new C2383b(j8, abstractC2760Z.m5377O0(interfaceC2644j, j7), c2383b.f8281c));
                        }
                        i7++;
                        list2 = list2;
                        size = i8;
                        jM5021c = j6;
                        c2394m = c2394m;
                    }
                    AbstractC2760Z abstractC2760Z2 = this.f8292e;
                    AbstractC3284h.m5895b(abstractC2760Z2);
                    long jM5377O0 = abstractC2760Z2.m5377O0(interfaceC2644j, j4);
                    AbstractC2760Z abstractC2760Z3 = this.f8292e;
                    AbstractC3284h.m5895b(abstractC2760Z3);
                    C2394m c2394m2 = new C2394m(c2394m.f8307a, c2394m.f8308b, abstractC2760Z3.m5377O0(interfaceC2644j, j5), c2394m.f8310d, c2394m.f8311e, c2394m.f8312f, jM5377O0, c2394m.f8314h, c2394m.f8315i, arrayList, c2394m.f8316j, c2394m.f8318l);
                    c2394m2.f8319m = c2394m.f8319m;
                    c2604m2.m5022d(jM5021c, c2394m2);
                } else {
                    z7 = z9;
                }
            } else {
                z7 = z8;
            }
            i6++;
            z8 = z7;
            zMo4700a = zMo4700a;
            iM5023e = iM5023e;
        }
        boolean z10 = zMo4700a;
        boolean z11 = z8;
        if (c2604m2.m5023e() == 0) {
            c1125d.f4148a = 0;
            this.f8297a.m1680h();
            return z11;
        }
        int i9 = c1125d.f4148a;
        while (true) {
            i9--;
            if (-1 >= i9) {
                break;
            }
            long j9 = ((long[]) c1125d.f4149b)[i9];
            if (c2604m.f8915i) {
                int i10 = c2604m.f8918l;
                long[] jArr = c2604m.f8916j;
                Object[] objArr = c2604m.f8917k;
                int i11 = 0;
                for (int i12 = 0; i12 < i10; i12++) {
                    Object obj2 = objArr[i12];
                    if (obj2 != AbstractC2605n.f8919a) {
                        if (i12 != i11) {
                            jArr[i11] = jArr[i12];
                            objArr[i11] = obj2;
                            objArr[i12] = null;
                        }
                        i11++;
                    }
                }
                c2604m.f8915i = false;
                c2604m.f8918l = i11;
            }
            if (AbstractC2673a.m5133b(c2604m.f8916j, c2604m.f8918l, j9) < 0) {
                c1125d.m2017c(i9);
            }
        }
        ArrayList arrayList2 = new ArrayList(c2604m2.m5023e());
        int iM5023e2 = c2604m2.m5023e();
        for (int i13 = 0; i13 < iM5023e2; i13++) {
            arrayList2.add(c2604m2.m5024f(i13));
        }
        C2388g c2388g2 = new C2388g(arrayList2, c1522a);
        int size2 = arrayList2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i14);
            if (c1522a.m2764v(((C2394m) obj).f8307a)) {
                break;
            }
            i14++;
        }
        C2394m c2394m3 = (C2394m) obj;
        if (c2394m3 != null) {
            boolean z12 = c2394m3.f8310d;
            if (z4) {
                z5 = false;
                if (!this.f8295h && (z12 || c2394m3.f8314h)) {
                    AbstractC2760Z abstractC2760Z4 = this.f8292e;
                    AbstractC3284h.m5895b(abstractC2760Z4);
                    this.f8295h = !AbstractC2400s.m4721d(c2394m3, abstractC2760Z4.f8987k);
                }
            } else {
                z5 = false;
                this.f8295h = false;
            }
            boolean z13 = this.f8295h;
            boolean z14 = this.f8294g;
            if (z13 == z14 || !((i4 = c2388g2.f8299b) == 3 || i4 == 4 || i4 == 5)) {
                int i15 = c2388g2.f8299b;
                if (i15 == 4 && z14 && !this.f8296i) {
                    c2388g2.f8299b = 3;
                } else if (i15 == 5 && z13 && z12) {
                    c2388g2.f8299b = 3;
                }
            } else {
                c2388g2.f8299b = z13 ? 4 : 5;
            }
        } else {
            z5 = false;
        }
        if (!z10 && c2388g2.f8299b == 3 && (c2388g = this.f8293f) != null) {
            ?? r4 = c2388g.f8298a;
            int size3 = r4.size();
            ?? r5 = c2388g2.f8298a;
            if (size3 != r5.size()) {
                z6 = z11;
                break;
            }
            int size4 = r5.size();
            ?? r6 = z5;
            while (true) {
                if (r6 >= size4) {
                    z6 = z5;
                    break;
                }
                if (!C1506c.m2720b(((C2394m) r4.get(r6)).f8309c, ((C2394m) r5.get(r6)).f8309c)) {
                    z6 = z11;
                    break;
                }
                r6++;
            }
        } else {
            z6 = z11;
            break;
        }
        this.f8293f = c2388g2;
        return z6;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p158k0.C2387f
    /* JADX INFO: renamed from: c */
    public final void mo4701c(C1522a c1522a) {
        super.mo4701c(c1522a);
        C2388g c2388g = this.f8293f;
        if (c2388g == null) {
            return;
        }
        this.f8294g = this.f8295h;
        ?? r4 = c2388g.f8298a;
        int size = r4.size();
        for (int i4 = 0; i4 < size; i4++) {
            C2394m c2394m = (C2394m) r4.get(i4);
            boolean z4 = c2394m.f8310d;
            long j4 = c2394m.f8307a;
            boolean zM2764v = c1522a.m2764v(j4);
            boolean z5 = this.f8295h;
            if ((!z4 && !zM2764v) || (!z4 && !z5)) {
                C1125D c1125d = this.f8290c;
                int i5 = c1125d.f4148a;
                for (int i6 = 0; i6 < i5; i6++) {
                    if (j4 == ((long[]) c1125d.f4149b)[i6]) {
                        c1125d.m2017c(i6);
                        break;
                    }
                }
            }
        }
        this.f8295h = false;
        this.f8296i = c2388g.f8299b == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T.k] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [T.k] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [T.k] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX INFO: renamed from: f */
    public final void m4702f() {
        C0902d c0902d = this.f8297a;
        int i4 = c0902d.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902d.f3517i;
            int i5 = 0;
            do {
                ((C2386e) objArr[i5]).m4702f();
                i5++;
            } while (i5 < i4);
        }
        ?? M5282f = this.f8289b;
        ?? c0902d2 = 0;
        while (M5282f != 0) {
            if (M5282f instanceof InterfaceC2782k0) {
                ((InterfaceC2782k0) M5282f).mo4728a0();
            } else if ((M5282f.f4904k & 16) != 0 && (M5282f instanceof AbstractC2779j)) {
                AbstractC1363k abstractC1363k = ((AbstractC2779j) M5282f).f9542w;
                int i6 = 0;
                M5282f = M5282f;
                c0902d2 = c0902d2;
                while (abstractC1363k != null) {
                    if ((abstractC1363k.f4904k & 16) != 0) {
                        i6++;
                        c0902d2 = c0902d2;
                        if (i6 == 1) {
                            M5282f = abstractC1363k;
                        } else {
                            if (c0902d2 == 0) {
                                c0902d2 = new C0902d(new AbstractC1363k[16]);
                            }
                            if (M5282f != 0) {
                                c0902d2.m1675c(M5282f);
                                M5282f = 0;
                            }
                            c0902d2.m1675c(abstractC1363k);
                        }
                    }
                    abstractC1363k = abstractC1363k.f4907n;
                    M5282f = M5282f;
                    c0902d2 = c0902d2;
                }
                if (i6 == 1) {
                }
            }
            M5282f = AbstractC2739D.m5282f(c0902d2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [T.k] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [T.k] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: g */
    public final boolean m4703g(C1522a c1522a) {
        C0902d c0902d;
        int i4;
        C2604m c2604m = this.f8291d;
        boolean z4 = false;
        int i5 = 0;
        z4 = false;
        if (c2604m.m5023e() != 0) {
            AbstractC1363k abstractC1363k = this.f8289b;
            if (abstractC1363k.f4914u) {
                C2388g c2388g = this.f8293f;
                AbstractC3284h.m5895b(c2388g);
                AbstractC2760Z abstractC2760Z = this.f8292e;
                AbstractC3284h.m5895b(abstractC2760Z);
                long j4 = abstractC2760Z.f8987k;
                ?? M5282f = abstractC1363k;
                ?? c0902d2 = 0;
                while (M5282f != 0) {
                    if (M5282f instanceof InterfaceC2782k0) {
                        ((InterfaceC2782k0) M5282f).mo4729e0(c2388g, EnumC2389h.f8302k, j4);
                    } else if ((M5282f.f4904k & 16) != 0 && (M5282f instanceof AbstractC2779j)) {
                        AbstractC1363k abstractC1363k2 = ((AbstractC2779j) M5282f).f9542w;
                        int i6 = 0;
                        M5282f = M5282f;
                        c0902d2 = c0902d2;
                        while (abstractC1363k2 != null) {
                            if ((abstractC1363k2.f4904k & 16) != 0) {
                                i6++;
                                c0902d2 = c0902d2;
                                if (i6 == 1) {
                                    M5282f = abstractC1363k2;
                                } else {
                                    if (c0902d2 == 0) {
                                        c0902d2 = new C0902d(new AbstractC1363k[16]);
                                    }
                                    if (M5282f != 0) {
                                        c0902d2.m1675c(M5282f);
                                        M5282f = 0;
                                    }
                                    c0902d2.m1675c(abstractC1363k2);
                                }
                            }
                            abstractC1363k2 = abstractC1363k2.f4907n;
                            M5282f = M5282f;
                            c0902d2 = c0902d2;
                        }
                        if (i6 == 1) {
                        }
                    }
                    M5282f = AbstractC2739D.m5282f(c0902d2);
                }
                if (abstractC1363k.f4914u && (i4 = (c0902d = this.f8297a).f3519k) > 0) {
                    Object[] objArr = c0902d.f3517i;
                    do {
                        ((C2386e) objArr[i5]).m4703g(c1522a);
                        i5++;
                    } while (i5 < i4);
                }
                z4 = true;
            }
        }
        mo4701c(c1522a);
        c2604m.m5019a();
        this.f8292e = null;
        return z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [T.k] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T.k] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [T.k] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [J.d] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [J.d] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [T.k] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [T.k] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [J.d] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [J.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: h */
    public final boolean m4704h(C1522a c1522a, boolean z4) {
        C0902d c0902d;
        int i4;
        if (this.f8291d.m5023e() == 0) {
            return false;
        }
        ?? M5282f = this.f8289b;
        if (!M5282f.f4914u) {
            return false;
        }
        C2388g c2388g = this.f8293f;
        AbstractC3284h.m5895b(c2388g);
        AbstractC2760Z abstractC2760Z = this.f8292e;
        AbstractC3284h.m5895b(abstractC2760Z);
        long j4 = abstractC2760Z.f8987k;
        ?? M5282f2 = M5282f;
        ?? c0902d2 = 0;
        while (M5282f2 != 0) {
            if (M5282f2 instanceof InterfaceC2782k0) {
                ((InterfaceC2782k0) M5282f2).mo4729e0(c2388g, EnumC2389h.f8300i, j4);
            } else if ((M5282f2.f4904k & 16) != 0 && (M5282f2 instanceof AbstractC2779j)) {
                AbstractC1363k abstractC1363k = ((AbstractC2779j) M5282f2).f9542w;
                int i5 = 0;
                M5282f2 = M5282f2;
                c0902d2 = c0902d2;
                while (abstractC1363k != null) {
                    if ((abstractC1363k.f4904k & 16) != 0) {
                        i5++;
                        c0902d2 = c0902d2;
                        if (i5 == 1) {
                            M5282f2 = abstractC1363k;
                        } else {
                            if (c0902d2 == 0) {
                                c0902d2 = new C0902d(new AbstractC1363k[16]);
                            }
                            if (M5282f2 != 0) {
                                c0902d2.m1675c(M5282f2);
                                M5282f2 = 0;
                            }
                            c0902d2.m1675c(abstractC1363k);
                        }
                    }
                    abstractC1363k = abstractC1363k.f4907n;
                    M5282f2 = M5282f2;
                    c0902d2 = c0902d2;
                }
                if (i5 == 1) {
                }
            }
            M5282f2 = AbstractC2739D.m5282f(c0902d2);
        }
        if (M5282f.f4914u && (i4 = (c0902d = this.f8297a).f3519k) > 0) {
            Object[] objArr = c0902d.f3517i;
            int i6 = 0;
            do {
                C2386e c2386e = (C2386e) objArr[i6];
                AbstractC3284h.m5895b(this.f8292e);
                c2386e.m4704h(c1522a, z4);
                i6++;
            } while (i6 < i4);
        }
        if (M5282f.f4914u) {
            ?? c0902d3 = 0;
            while (M5282f != 0) {
                if (M5282f instanceof InterfaceC2782k0) {
                    ((InterfaceC2782k0) M5282f).mo4729e0(c2388g, EnumC2389h.f8301j, j4);
                } else if ((M5282f.f4904k & 16) != 0 && (M5282f instanceof AbstractC2779j)) {
                    AbstractC1363k abstractC1363k2 = ((AbstractC2779j) M5282f).f9542w;
                    int i7 = 0;
                    M5282f = M5282f;
                    c0902d3 = c0902d3;
                    while (abstractC1363k2 != null) {
                        if ((abstractC1363k2.f4904k & 16) != 0) {
                            i7++;
                            c0902d3 = c0902d3;
                            if (i7 == 1) {
                                M5282f = abstractC1363k2;
                            } else {
                                if (c0902d3 == 0) {
                                    c0902d3 = new C0902d(new AbstractC1363k[16]);
                                }
                                if (M5282f != 0) {
                                    c0902d3.m1675c(M5282f);
                                    M5282f = 0;
                                }
                                c0902d3.m1675c(abstractC1363k2);
                            }
                        }
                        abstractC1363k2 = abstractC1363k2.f4907n;
                        M5282f = M5282f;
                        c0902d3 = c0902d3;
                    }
                    if (i7 == 1) {
                    }
                }
                M5282f = AbstractC2739D.m5282f(c0902d3);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m4705i(long j4, C2616y c2616y) {
        C1125D c1125d = this.f8290c;
        int i4 = 0;
        if (c1125d.m2016b(j4)) {
            Object[] objArr = c2616y.f8972a;
            int i5 = c2616y.f8973b;
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    i6 = -1;
                    break;
                } else if (equals(objArr[i6])) {
                    break;
                } else {
                    i6++;
                }
            }
            if (!(i6 >= 0)) {
                int i7 = c1125d.f4148a;
                for (int i8 = 0; i8 < i7; i8++) {
                    if (j4 == ((long[]) c1125d.f4149b)[i8]) {
                        c1125d.m2017c(i8);
                        break;
                    }
                }
                C2604m c2604m = this.f8291d;
                int iM5133b = AbstractC2673a.m5133b(c2604m.f8916j, c2604m.f8918l, j4);
                if (iM5133b >= 0) {
                    Object[] objArr2 = c2604m.f8917k;
                    Object obj = objArr2[iM5133b];
                    Object obj2 = AbstractC2605n.f8919a;
                    if (obj != obj2) {
                        objArr2[iM5133b] = obj2;
                        c2604m.f8915i = true;
                    }
                }
            }
        }
        C0902d c0902d = this.f8297a;
        int i9 = c0902d.f3519k;
        if (i9 > 0) {
            Object[] objArr3 = c0902d.f3517i;
            do {
                ((C2386e) objArr3[i4]).m4705i(j4, c2616y);
                i4++;
            } while (i4 < i9);
        }
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.f8289b + ", children=" + this.f8297a + ", pointerIds=" + this.f8290c + ')';
    }
}
