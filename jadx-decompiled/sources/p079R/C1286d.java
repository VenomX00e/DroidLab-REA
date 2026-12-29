package p079R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p035H.C0713d;
import p044J.C0904f;
import p152i3.C2239f;
import p156j3.AbstractC2349l;
import p156j3.C2357t;
import p176o.AbstractC2589H;
import p176o.C2585D;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: R.d */
/* JADX INFO: loaded from: classes.dex */
public class C1286d extends AbstractC1290h {

    /* JADX INFO: renamed from: n */
    public static final int[] f4662n = new int[0];

    /* JADX INFO: renamed from: e */
    public final InterfaceC3204c f4663e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC3204c f4664f;

    /* JADX INFO: renamed from: g */
    public int f4665g;

    /* JADX INFO: renamed from: h */
    public C2585D f4666h;

    /* JADX INFO: renamed from: i */
    public ArrayList f4667i;

    /* JADX INFO: renamed from: j */
    public C1295m f4668j;

    /* JADX INFO: renamed from: k */
    public int[] f4669k;

    /* JADX INFO: renamed from: l */
    public int f4670l;

    /* JADX INFO: renamed from: m */
    public boolean f4671m;

    public C1286d(int i4, C1295m c1295m, InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2) {
        super(i4, c1295m);
        this.f4663e = interfaceC3204c;
        this.f4664f = interfaceC3204c2;
        this.f4668j = C1295m.f4694m;
        this.f4669k = f4662n;
        this.f4670l = 1;
    }

    /* JADX INFO: renamed from: A */
    public void mo2264A(C2585D c2585d) {
        this.f4666h = c2585d;
    }

    /* JADX INFO: renamed from: B */
    public C1286d mo2265B(InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2) throws Throwable {
        if (this.f4680c) {
            C0713d.m1377O("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f4671m && this.f4681d < 0) {
            C0713d.m1378P("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        m2290z(mo2268d());
        Object obj = AbstractC1298p.f4705b;
        synchronized (obj) {
            try {
                int i4 = AbstractC1298p.f4707d;
                AbstractC1298p.f4707d = i4 + 1;
                AbstractC1298p.f4706c = AbstractC1298p.f4706c.m2301g(i4);
                C1295m c1295mMo2269e = mo2269e();
                mo2279r(c1295mMo2269e.m2301g(i4));
                try {
                    C1287e c1287e = new C1287e(i4, AbstractC1298p.m2306e(c1295mMo2269e, mo2268d() + 1, i4), AbstractC1298p.m2313l(interfaceC3204c, mo2270f(), true), AbstractC1298p.m2303b(interfaceC3204c2, mo2273i()), this);
                    if (this.f4671m || this.f4680c) {
                        return c1287e;
                    }
                    int iMo2268d = mo2268d();
                    synchronized (obj) {
                        int i5 = AbstractC1298p.f4707d;
                        AbstractC1298p.f4707d = i5 + 1;
                        mo2278q(i5);
                        AbstractC1298p.f4706c = AbstractC1298p.f4706c.m2301g(mo2268d());
                    }
                    mo2279r(AbstractC1298p.m2306e(mo2269e(), iMo2268d + 1, mo2268d()));
                    return c1287e;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: b */
    public final void mo2286b() {
        AbstractC1298p.f4706c = AbstractC1298p.f4706c.m2298c(mo2268d()).m2297b(this.f4668j);
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: c */
    public void mo2267c() {
        if (this.f4680c) {
            return;
        }
        this.f4680c = true;
        synchronized (AbstractC1298p.f4705b) {
            int i4 = this.f4681d;
            if (i4 >= 0) {
                AbstractC1298p.m2322u(i4);
                this.f4681d = -1;
            }
        }
        mo2275l();
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: g */
    public boolean mo2271g() {
        return false;
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: h */
    public int mo2272h() {
        return this.f4665g;
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: i */
    public InterfaceC3204c mo2273i() {
        return this.f4664f;
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: k */
    public void mo2274k() {
        this.f4670l++;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007a A[LOOP:0: B:15:0x002b->B:32:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0083 A[EDGE_INSN: B:40:0x0083->B:35:0x0083 BREAK  A[LOOP:0: B:15:0x002b->B:32:0x007a], SYNTHETIC] */
    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: l */
    public void mo2275l() {
        int i4 = this.f4670l;
        if (i4 <= 0) {
            C0713d.m1377O("no pending nested snapshots");
            throw null;
        }
        int i5 = i4 - 1;
        this.f4670l = i5;
        if (i5 != 0 || this.f4671m) {
            return;
        }
        C2585D c2585dMo2283w = mo2283w();
        if (c2585dMo2283w != null) {
            if (this.f4671m) {
                C0713d.m1378P("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            mo2264A(null);
            int iMo2268d = mo2268d();
            Object[] objArr = c2585dMo2283w.f8878b;
            long[] jArr = c2585dMo2283w.f8877a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j4 = jArr[i6];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i6 != length) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((255 & j4) < 128) {
                                for (AbstractC1278A abstractC1278AMo1290b = ((InterfaceC1307y) objArr[(i6 << 3) + i8]).mo1290b(); abstractC1278AMo1290b != null; abstractC1278AMo1290b = abstractC1278AMo1290b.f4640b) {
                                    int i9 = abstractC1278AMo1290b.f4639a;
                                    if (i9 == iMo2268d || AbstractC2349l.m4543O(this.f4668j, Integer.valueOf(i9))) {
                                        abstractC1278AMo1290b.f4639a = 0;
                                    }
                                }
                            }
                            j4 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        } else if (i6 != length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
        }
        m2292a();
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: m */
    public void mo2276m() {
        if (this.f4671m || this.f4680c) {
            return;
        }
        m2288u();
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: n */
    public void mo2277n(InterfaceC1307y interfaceC1307y) {
        C2585D c2585dMo2283w = mo2283w();
        if (c2585dMo2283w == null) {
            int i4 = AbstractC2589H.f8885a;
            c2585dMo2283w = new C2585D();
            mo2264A(c2585dMo2283w);
        }
        c2585dMo2283w.m4985a(interfaceC1307y);
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: o */
    public final void mo2287o() {
        int length = this.f4669k.length;
        for (int i4 = 0; i4 < length; i4++) {
            AbstractC1298p.m2322u(this.f4669k[i4]);
        }
        int i5 = this.f4681d;
        if (i5 >= 0) {
            AbstractC1298p.m2322u(i5);
            this.f4681d = -1;
        }
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: s */
    public void mo2280s(int i4) {
        this.f4665g = i4;
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: t */
    public AbstractC1290h mo2281t(InterfaceC3204c interfaceC3204c) {
        C1288f c1288f;
        if (this.f4680c) {
            C0713d.m1377O("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f4671m && this.f4681d < 0) {
            C0713d.m1378P("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int iMo2268d = mo2268d();
        m2290z(mo2268d());
        Object obj = AbstractC1298p.f4705b;
        synchronized (obj) {
            int i4 = AbstractC1298p.f4707d;
            AbstractC1298p.f4707d = i4 + 1;
            AbstractC1298p.f4706c = AbstractC1298p.f4706c.m2301g(i4);
            c1288f = new C1288f(i4, AbstractC1298p.m2306e(mo2269e(), iMo2268d + 1, i4), AbstractC1298p.m2313l(interfaceC3204c, mo2270f(), true), this);
        }
        if (this.f4671m || this.f4680c) {
            return c1288f;
        }
        int iMo2268d2 = mo2268d();
        synchronized (obj) {
            int i5 = AbstractC1298p.f4707d;
            AbstractC1298p.f4707d = i5 + 1;
            mo2278q(i5);
            AbstractC1298p.f4706c = AbstractC1298p.f4706c.m2301g(mo2268d());
        }
        mo2279r(AbstractC1298p.m2306e(mo2269e(), iMo2268d2 + 1, mo2268d()));
        return c1288f;
    }

    /* JADX INFO: renamed from: u */
    public final void m2288u() {
        m2290z(mo2268d());
        if (this.f4671m || this.f4680c) {
            return;
        }
        int iMo2268d = mo2268d();
        synchronized (AbstractC1298p.f4705b) {
            int i4 = AbstractC1298p.f4707d;
            AbstractC1298p.f4707d = i4 + 1;
            mo2278q(i4);
            AbstractC1298p.f4706c = AbstractC1298p.f4706c.m2301g(mo2268d());
        }
        mo2279r(AbstractC1298p.m2306e(mo2269e(), iMo2268d + 1, mo2268d()));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015e A[EDGE_INSN: B:101:0x015e->B:77:0x015e BREAK  A[LOOP:4: B:66:0x012f->B:76:0x015b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x011c A[Catch: all -> 0x0112, LOOP:2: B:48:0x00ea->B:60:0x011c, LOOP_END, TryCatch #0 {all -> 0x0112, blocks: (B:43:0x00ce, B:45:0x00de, B:48:0x00ea, B:50:0x00f6, B:52:0x0100, B:54:0x0106, B:57:0x0114, B:63:0x0125, B:66:0x012f, B:68:0x0139, B:70:0x0143, B:72:0x0149, B:73:0x0153, B:76:0x015b, B:77:0x015e, B:79:0x0162, B:81:0x0169, B:82:0x0175, B:60:0x011c), top: B:90:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:61:0x011f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x015b A[Catch: all -> 0x0112, LOOP:4: B:66:0x012f->B:76:0x015b, LOOP_END, TryCatch #0 {all -> 0x0112, blocks: (B:43:0x00ce, B:45:0x00de, B:48:0x00ea, B:50:0x00f6, B:52:0x0100, B:54:0x0106, B:57:0x0114, B:63:0x0125, B:66:0x012f, B:68:0x0139, B:70:0x0143, B:72:0x0149, B:73:0x0153, B:76:0x015b, B:77:0x015e, B:79:0x0162, B:81:0x0169, B:82:0x0175, B:60:0x011c), top: B:90:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0123 A[EDGE_INSN: B:96:0x0123->B:62:0x0123 BREAK  A[LOOP:2: B:48:0x00ea->B:60:0x011c], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX INFO: renamed from: v */
    public AbstractC1302t mo2282v() {
        HashMap mapM2304c;
        C2585D c2585d;
        ?? r4;
        long j4;
        long j5;
        C2585D c2585dMo2283w = mo2283w();
        if (c2585dMo2283w != null) {
            AtomicReference atomicReference = AbstractC1298p.f4712i;
            mapM2304c = AbstractC1298p.m2304c((C1286d) atomicReference.get(), this, AbstractC1298p.f4706c.m2298c(((C1285c) atomicReference.get()).f4679b));
        } else {
            mapM2304c = null;
        }
        C2357t c2357t = C2357t.f8136i;
        synchronized (AbstractC1298p.f4705b) {
            try {
                AbstractC1298p.m2305d(this);
                if (c2585dMo2283w == null || c2585dMo2283w.f8880d == 0) {
                    mo2286b();
                    C1285c c1285c = (C1285c) AbstractC1298p.f4712i.get();
                    AbstractC1298p.m2323v(c1285c, C1296n.f4700l);
                    c2585d = c1285c.f4666h;
                    if (c2585d == null || !c2585d.m4992h()) {
                        c2585d = null;
                        r4 = c2357t;
                    } else {
                        r4 = AbstractC1298p.f4710g;
                    }
                } else {
                    C1285c c1285c2 = (C1285c) AbstractC1298p.f4712i.get();
                    AbstractC1302t abstractC1302tM2289y = m2289y(AbstractC1298p.f4707d, mapM2304c, AbstractC1298p.f4706c.m2298c(c1285c2.f4679b));
                    if (!abstractC1302tM2289y.equals(C1292j.f4682b)) {
                        return abstractC1302tM2289y;
                    }
                    mo2286b();
                    AbstractC1298p.m2323v(c1285c2, C1296n.f4700l);
                    c2585d = c1285c2.f4666h;
                    mo2264A(null);
                    c1285c2.f4666h = null;
                    r4 = AbstractC1298p.f4710g;
                }
                this.f4671m = true;
                if (c2585d != null) {
                    C0904f c0904f = new C0904f(c2585d);
                    if (!c2585d.m4991g()) {
                        int size = r4.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            ((InterfaceC3206e) r4.get(i4)).mo63f(c0904f, this);
                        }
                    }
                }
                if (c2585dMo2283w != null && c2585dMo2283w.m4992h()) {
                    C0904f c0904f2 = new C0904f(c2585dMo2283w);
                    int size2 = r4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        ((InterfaceC3206e) r4.get(i5)).mo63f(c0904f2, this);
                    }
                }
                synchronized (AbstractC1298p.f4705b) {
                    try {
                        mo2287o();
                        AbstractC1298p.m2308g();
                        if (c2585d != null) {
                            Object[] objArr = c2585d.f8878b;
                            long[] jArr = c2585d.f8877a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i6 = 0;
                                j4 = 128;
                                while (true) {
                                    long j6 = jArr[i6];
                                    j5 = 255;
                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i6 != length) {
                                            break;
                                            break;
                                        }
                                        i6++;
                                    } else {
                                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                                        for (int i8 = 0; i8 < i7; i8++) {
                                            if ((j6 & 255) < 128) {
                                                AbstractC1298p.m2318q((InterfaceC1307y) objArr[(i6 << 3) + i8]);
                                            }
                                            j6 >>= 8;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                        if (i6 != length) {
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                            } else {
                                j4 = 128;
                                j5 = 255;
                            }
                        } else {
                            j4 = 128;
                            j5 = 255;
                        }
                        if (c2585dMo2283w != null) {
                            Object[] objArr2 = c2585dMo2283w.f8878b;
                            long[] jArr2 = c2585dMo2283w.f8877a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i9 = 0;
                                while (true) {
                                    long j7 = jArr2[i9];
                                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i9 != length2) {
                                            break;
                                            break;
                                        }
                                        i9++;
                                    } else {
                                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                        for (int i11 = 0; i11 < i10; i11++) {
                                            if ((j7 & j5) < j4) {
                                                AbstractC1298p.m2318q((InterfaceC1307y) objArr2[(i9 << 3) + i11]);
                                            }
                                            j7 >>= 8;
                                        }
                                        if (i10 != 8) {
                                            break;
                                        }
                                        if (i9 != length2) {
                                            break;
                                        }
                                        i9++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.f4667i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i12 = 0; i12 < size3; i12++) {
                                AbstractC1298p.m2318q((InterfaceC1307y) arrayList.get(i12));
                            }
                        }
                        this.f4667i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return C1292j.f4682b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public C2585D mo2283w() {
        return this.f4666h;
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public InterfaceC3204c mo2270f() {
        return this.f4663e;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0148  */
    /* JADX WARN: Code duplicated, block: B:64:0x0152  */
    /* JADX WARN: Code duplicated, block: B:73:0x017b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0182 A[LOOP:3: B:74:0x0180->B:75:0x0182, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0193  */
    /* JADX WARN: Code duplicated, block: B:83:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: y */
    public final AbstractC1302t m2289y(int i4, HashMap map, C1295m c1295m) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayListM4556b0;
        ArrayList arrayList3;
        int size;
        int i5;
        ArrayList arrayList4;
        int size2;
        int i6;
        InterfaceC1307y interfaceC1307y;
        AbstractC1278A abstractC1278A;
        C1295m c1295m2;
        Object[] objArr;
        long[] jArr;
        C1295m c1295m3;
        Object[] objArr2;
        long[] jArr2;
        int i7;
        int i8;
        AbstractC1278A abstractC1278AM2320s;
        AbstractC1278A abstractC1278AMo1409d;
        C1295m c1295mM2300f = mo2269e().m2301g(mo2268d()).m2300f(this.f4668j);
        C2585D c2585dMo2283w = mo2283w();
        AbstractC3284h.m5895b(c2585dMo2283w);
        Object[] objArr3 = c2585dMo2283w.f8878b;
        long[] jArr3 = c2585dMo2283w.f8877a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i9 = 0;
            arrayList3 = null;
            arrayListM4556b0 = null;
            while (true) {
                long j4 = jArr3[i9];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8;
                    int i11 = 8 - ((~(i9 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j4 & 255) < 128) {
                            InterfaceC1307y interfaceC1307y2 = (InterfaceC1307y) objArr3[(i9 << 3) + i12];
                            i8 = i10;
                            AbstractC1278A abstractC1278AMo1290b = interfaceC1307y2.mo1290b();
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i7 = i12;
                            AbstractC1278A abstractC1278AM2320s2 = AbstractC1298p.m2320s(abstractC1278AMo1290b, i4, c1295m);
                            if (abstractC1278AM2320s2 == null || (abstractC1278AM2320s = AbstractC1298p.m2320s(abstractC1278AMo1290b, mo2268d(), c1295mM2300f)) == null) {
                                c1295m3 = c1295mM2300f;
                            } else {
                                c1295m3 = c1295mM2300f;
                                if (abstractC1278AM2320s.f4639a != 1 && !abstractC1278AM2320s2.equals(abstractC1278AM2320s)) {
                                    AbstractC1278A abstractC1278AM2320s3 = AbstractC1298p.m2320s(abstractC1278AMo1290b, mo2268d(), mo2269e());
                                    if (abstractC1278AM2320s3 == null) {
                                        AbstractC1298p.m2319r();
                                        throw null;
                                    }
                                    if (map == null || (abstractC1278AMo1409d = (AbstractC1278A) map.get(abstractC1278AM2320s2)) == null) {
                                        abstractC1278AMo1409d = interfaceC1307y2.mo1409d(abstractC1278AM2320s, abstractC1278AM2320s2, abstractC1278AM2320s3);
                                    }
                                    if (abstractC1278AMo1409d == null) {
                                        return new C1291i();
                                    }
                                    if (!abstractC1278AMo1409d.equals(abstractC1278AM2320s3)) {
                                        if (abstractC1278AMo1409d.equals(abstractC1278AM2320s2)) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(new C2239f(interfaceC1307y2, abstractC1278AM2320s2.mo1287b()));
                                            if (arrayListM4556b0 == null) {
                                                arrayListM4556b0 = new ArrayList();
                                            }
                                            arrayListM4556b0.add(interfaceC1307y2);
                                        } else {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(!abstractC1278AMo1409d.equals(abstractC1278AM2320s) ? new C2239f(interfaceC1307y2, abstractC1278AMo1409d) : new C2239f(interfaceC1307y2, abstractC1278AM2320s.mo1287b()));
                                        }
                                    }
                                }
                            }
                        } else {
                            c1295m3 = c1295mM2300f;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i7 = i12;
                            i8 = i10;
                        }
                        j4 >>= i8;
                        i12 = i7 + 1;
                        i10 = i8;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        c1295mM2300f = c1295m3;
                    }
                    c1295m2 = c1295mM2300f;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i11 != i10) {
                        break;
                    }
                } else {
                    c1295m2 = c1295mM2300f;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i9 != length) {
                    i9++;
                    objArr3 = objArr;
                    jArr3 = jArr;
                    c1295mM2300f = c1295m2;
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayListM4556b0;
                }
            }
            if (arrayList3 != null) {
                m2288u();
                size2 = arrayList3.size();
                for (i6 = 0; i6 < size2; i6++) {
                    C2239f c2239f = (C2239f) arrayList3.get(i6);
                    interfaceC1307y = (InterfaceC1307y) c2239f.f7683i;
                    abstractC1278A = (AbstractC1278A) c2239f.f7684j;
                    abstractC1278A.f4639a = mo2268d();
                    synchronized (AbstractC1298p.f4705b) {
                        abstractC1278A.f4640b = interfaceC1307y.mo1290b();
                        interfaceC1307y.mo1291c(abstractC1278A);
                    }
                }
            }
            if (arrayListM4556b0 != null) {
                size = arrayListM4556b0.size();
                for (i5 = 0; i5 < size; i5++) {
                    c2585dMo2283w.m4994j((InterfaceC1307y) arrayListM4556b0.get(i5));
                }
                arrayList4 = this.f4667i;
                if (arrayList4 != null) {
                    arrayListM4556b0 = AbstractC2349l.m4556b0(arrayList4, arrayListM4556b0);
                }
                this.f4667i = arrayListM4556b0;
            }
            return C1292j.f4682b;
        }
        arrayList = null;
        arrayList2 = null;
        arrayList3 = arrayList2;
        arrayListM4556b0 = arrayList;
        if (arrayList3 != null) {
            m2288u();
            size2 = arrayList3.size();
            while (i6 < size2) {
                C2239f c2239f2 = (C2239f) arrayList3.get(i6);
                interfaceC1307y = (InterfaceC1307y) c2239f2.f7683i;
                abstractC1278A = (AbstractC1278A) c2239f2.f7684j;
                abstractC1278A.f4639a = mo2268d();
                synchronized (AbstractC1298p.f4705b) {
                    abstractC1278A.f4640b = interfaceC1307y.mo1290b();
                    interfaceC1307y.mo1291c(abstractC1278A);
                }
            }
        }
        if (arrayListM4556b0 != null) {
            size = arrayListM4556b0.size();
            while (i5 < size) {
                c2585dMo2283w.m4994j((InterfaceC1307y) arrayListM4556b0.get(i5));
            }
            arrayList4 = this.f4667i;
            if (arrayList4 != null) {
                arrayListM4556b0 = AbstractC2349l.m4556b0(arrayList4, arrayListM4556b0);
            }
            this.f4667i = arrayListM4556b0;
        }
        return C1292j.f4682b;
    }

    /* JADX INFO: renamed from: z */
    public final void m2290z(int i4) {
        synchronized (AbstractC1298p.f4705b) {
            this.f4668j = this.f4668j.m2301g(i4);
        }
    }
}
