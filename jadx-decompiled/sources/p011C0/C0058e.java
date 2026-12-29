package p011C0;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p002A1.C0017c;
import p003A2.C0020c;
import p008B2.C0039g;
import p009B3.C0041a;
import p014C3.InterfaceC0144e;
import p018D2.C0200K2;
import p029F3.C0590g;
import p029F3.InterfaceC0574W;
import p035H.C0662E0;
import p035H.C0663F;
import p035H.C0721g;
import p035H.C0753w;
import p035H.ChoreographerFrameCallbackC0661E;
import p035H.EnumC0754w0;
import p035H.InterfaceC0706a1;
import p035H.InterfaceC0717e0;
import p038H3.C0770c;
import p043I3.C0870Q;
import p044J.C0902d;
import p045J0.C0909e;
import p045J0.C0913i;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p058M0.C1053d;
import p075Q.C1252i;
import p075Q.InterfaceC1254k;
import p079R.AbstractC1308z;
import p079R.C1303u;
import p079R.C1304v;
import p080R0.AbstractC1312d;
import p087T.InterfaceC1362j;
import p097W.C1427d;
import p101X.C1447c;
import p106Y2.C1496k;
import p107Z.C1506c;
import p107Z.C1507d;
import p107Z.C1508e;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1545D;
import p112a0.AbstractC1561e;
import p112a0.AbstractC1566j;
import p112a0.AbstractC1570n;
import p112a0.C1542A;
import p112a0.C1543B;
import p112a0.C1544C;
import p112a0.C1549H;
import p112a0.C1553L;
import p112a0.C1554M;
import p112a0.C1560d;
import p112a0.C1563g;
import p112a0.C1565i;
import p112a0.C1567k;
import p112a0.C1568l;
import p112a0.C1574r;
import p112a0.C1581y;
import p112a0.InterfaceC1546E;
import p112a0.InterfaceC1552K;
import p112a0.InterfaceC1571o;
import p118b0.AbstractC1809c;
import p118b0.C1810d;
import p118b0.C1823q;
import p123c0.C1847a;
import p123c0.C1848b;
import p123c0.C1852f;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p127d0.C2003b;
import p150i1.C2173L;
import p150i1.C2180T;
import p150i1.C2183W;
import p152i3.C2245l;
import p152i3.C2246m;
import p156j3.AbstractC2360w;
import p158k0.AbstractC2400s;
import p158k0.C2394m;
import p158k0.C2401t;
import p159k1.C2412i;
import p176o.C2585D;
import p176o.C2615x;
import p177o0.C2643i;
import p177o0.InterfaceC2644j;
import p183p2.AbstractC2686a;
import p185q.C2691C;
import p185q.C2724o;
import p186q0.AbstractC2760Z;
import p186q0.C2737B;
import p186q0.EnumC2790o0;
import p186q0.InterfaceC2761a;
import p190r.C2861g0;
import p190r.C2880q;
import p191r0.AbstractC2957i0;
import p191r0.C2947d0;
import p191r0.C2959j0;
import p195s.C3049p;
import p195s.C3050q;
import p195s.C3051r;
import p195s.C3052s;
import p195s.C3053t;
import p195s.C3055v;
import p199t.C3107g0;
import p199t.C3121n0;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p213w0.AbstractC3258s;
import p213w0.C3244e;
import p213w0.C3248i;
import p213w0.C3255p;
import p213w0.C3259t;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p216w3.C3291o;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0058e extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f165j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f166k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0058e(int i4, Object obj) {
        super(1);
        this.f165j = i4;
        this.f166k = obj;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ee  */
    /* JADX WARN: Type inference failed for: r3v41, types: [o0.G, q0.a] */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        int i4;
        C1567k c1567k;
        int i5 = 2;
        int i6 = 0;
        switch (this.f165j) {
            case 0:
                C0071r c0071r = (C0071r) obj;
                return ((C0059f) this.f166k).m140a(new C0071r(null, c0071r.f194b, c0071r.f195c, c0071r.f196d, c0071r.f197e)).f202i;
            case 1:
                C3244e c3244e = new C3244e(((Number) ((InterfaceC3202a) this.f166k).mo135a()).floatValue(), new C0041a(0.0f, 1.0f));
                InterfaceC0144e[] interfaceC0144eArr = AbstractC3258s.f11091a;
                C3259t c3259t = C3255p.f11064c;
                InterfaceC0144e interfaceC0144e = AbstractC3258s.f11091a[1];
                c3259t.m5856a((C3248i) obj, c3244e);
                return C2246m.f7694a;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C0663F.f2776j.removeFrameCallback((ChoreographerFrameCallbackC0661E) this.f166k);
                return C2246m.f7694a;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                C0662E0 c0662e0 = (C0662E0) this.f166k;
                synchronized (c0662e0.f2755b) {
                    try {
                        InterfaceC0574W interfaceC0574W = c0662e0.f2756c;
                        if (interfaceC0574W != null) {
                            C0870Q c0870q = c0662e0.f2771r;
                            EnumC0754w0 enumC0754w0 = EnumC0754w0.f3076j;
                            c0870q.getClass();
                            c0870q.m1671g(null, enumC0754w0);
                            C0870Q c0870q2 = C0662E0.f2752v;
                            interfaceC0574W.mo1112a(cancellationException);
                            c0662e0.f2768o = null;
                            interfaceC0574W.mo1116m(new C0721g(c0662e0, i5, th));
                        } else {
                            c0662e0.f2757d = cancellationException;
                            C0870Q c0870q3 = c0662e0.f2771r;
                            EnumC0754w0 enumC0754w1 = EnumC0754w0.f3075i;
                            c0870q3.getClass();
                            c0870q3.m1671g(null, enumC0754w1);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return C2246m.f7694a;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                ((C0753w) this.f166k).m1526v(obj);
                return C2246m.f7694a;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                if (obj instanceof AbstractC1308z) {
                    ((AbstractC1308z) obj).m2352f(4);
                }
                ((C2585D) this.f166k).m4985a(obj);
                return C2246m.f7694a;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1254k interfaceC1254k = ((C1252i) this.f166k).f4587c;
                return Boolean.valueOf(interfaceC1254k != null ? interfaceC1254k.mo2249a(obj) : true);
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                List list = (List) this.f166k;
                int size = list.size();
                while (i6 < size) {
                    ((InterfaceC3204c) list.get(i6)).mo64h(obj);
                    i6++;
                }
                return C2246m.f7694a;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C1304v c1304v = (C1304v) this.f166k;
                synchronized (c1304v.f4737f) {
                    C1303u c1303u = c1304v.f4739h;
                    AbstractC3284h.m5895b(c1303u);
                    Object obj2 = c1303u.f4721b;
                    AbstractC3284h.m5895b(obj2);
                    int i7 = c1303u.f4723d;
                    C2615x c2615x = c1303u.f4722c;
                    if (c2615x == null) {
                        c2615x = new C2615x();
                        c1303u.f4722c = c2615x;
                        c1303u.f4725f.m4984i(obj2, c2615x);
                    }
                    c1303u.m2337c(obj, i7, obj2, c2615x);
                }
                return C2246m.f7694a;
            case 9:
                if (!((C1427d) obj).f4914u) {
                    return EnumC2790o0.f9558j;
                }
                C3291o c3291o = (C3291o) this.f166k;
                c3291o.f11160i = c3291o.f11160i;
                return EnumC2790o0.f9557i;
            case 10:
                C1549H c1549h = (C1549H) obj;
                C1553L c1553l = (C1553L) this.f166k;
                c1549h.m2861f(c1553l.f5366v);
                c1549h.m2862h(c1553l.f5367w);
                c1549h.m2858b(c1553l.f5368x);
                c1549h.m2860e(0.0f);
                c1549h.m2859d(c1553l.f5369y);
                c1549h.m2863i(c1553l.f5370z);
                InterfaceC1552K interfaceC1552K = c1553l.f5361A;
                if (!AbstractC3284h.m5894a(c1549h.f5349r, interfaceC1552K)) {
                    c1549h.f5340i |= 8192;
                    c1549h.f5349r = interfaceC1552K;
                }
                boolean z4 = c1553l.f5362B;
                if (c1549h.f5350s != z4) {
                    c1549h.f5340i |= 16384;
                    c1549h.f5350s = z4;
                }
                long j4 = c1553l.f5363C;
                if (!C1574r.m2987c(c1549h.f5344m, j4)) {
                    c1549h.f5340i |= 64;
                    c1549h.f5344m = j4;
                }
                long j5 = c1553l.f5364D;
                if (!C1574r.m2987c(c1549h.f5345n, j5)) {
                    c1549h.f5340i |= 128;
                    c1549h.f5345n = j5;
                }
                return C2246m.f7694a;
            case 11:
                Throwable th3 = (Throwable) obj;
                C2173L c2173l = (C2173L) this.f166k;
                if (th3 != null) {
                    c2173l.f7505p.m2691E(new C2183W(th3));
                }
                if (c2173l.f7507r.f7688j != C2245l.f7693a) {
                    ((C2180T) c2173l.f7507r.getValue()).close();
                }
                return C2246m.f7694a;
            case 12:
                Throwable th4 = (Throwable) obj;
                C2401t c2401t = (C2401t) this.f166k;
                C0590g c0590g = c2401t.f8341k;
                if (c0590g != null) {
                    c0590g.mo1166l(th4);
                }
                c2401t.f8341k = null;
                return C2246m.f7694a;
            case 13:
                return Boolean.valueOf(AbstractC3284h.m5894a(obj, this.f166k));
            case 14:
                InterfaceC0706a1 interfaceC0706a1 = (InterfaceC0706a1) ((C2724o) this.f166k).f9264c.m4980e(obj);
                return new C0913i(interfaceC0706a1 != null ? ((C0913i) interfaceC0706a1.getValue()).f3545a : 0L);
            case 15:
                C2880q c2880q = (C2880q) obj;
                float f = c2880q.f9856b;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f4 = c2880q.f9857c;
                if (f4 < -0.5f) {
                    f4 = -0.5f;
                }
                if (f4 > 0.5f) {
                    f4 = 0.5f;
                }
                float f5 = c2880q.f9858d;
                float f6 = f5 >= -0.5f ? f5 : -0.5f;
                float f7 = f6 <= 0.5f ? f6 : 0.5f;
                float f8 = c2880q.f9855a;
                float f9 = f8 >= 0.0f ? f8 : 0.0f;
                return new C1574r(C1574r.m2985a(AbstractC1570n.m2961a(f, f4, f7, f9 <= 1.0f ? f9 : 1.0f, C1810d.f6346t), (AbstractC1809c) this.f166k));
            case 16:
                InterfaceC2761a interfaceC2761a = (InterfaceC2761a) obj;
                C2737B c2737b = (C2737B) this.f166k;
                if (interfaceC2761a.mo5312v()) {
                    if (interfaceC2761a.mo5303b().f9339b) {
                        interfaceC2761a.mo5311n();
                    }
                    for (Map.Entry entry : interfaceC2761a.mo5303b().f9344g.entrySet()) {
                        C2737B.m5267a(c2737b, (C2643i) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC2761a.mo5309i());
                    }
                    AbstractC2760Z abstractC2760Z = interfaceC2761a.mo5309i().f9493u;
                    AbstractC3284h.m5895b(abstractC2760Z);
                    while (!abstractC2760Z.equals(c2737b.f9338a.mo5309i())) {
                        for (C2643i c2643i : c2737b.m5268b(abstractC2760Z).keySet()) {
                            C2737B.m5267a(c2737b, c2643i, c2737b.m5269c(abstractC2760Z, c2643i), abstractC2760Z);
                        }
                        abstractC2760Z = abstractC2760Z.f9493u;
                        AbstractC3284h.m5895b(abstractC2760Z);
                    }
                }
                return C2246m.f7694a;
            case 17:
                ((C0902d) this.f166k).m1675c((InterfaceC1362j) obj);
                return Boolean.TRUE;
            case 18:
                return new C1053d(1, (C2861g0) this.f166k);
            case 19:
                ((InterfaceC0717e0) this.f166k).setValue(new Configuration((Configuration) obj));
                return C2246m.f7694a;
            case 20:
                return new C1053d(i5, (C2947d0) this.f166k);
            case 21:
                C2246m c2246m = C2246m.f7694a;
                if (AbstractC2957i0.f10115b.compareAndSet(false, true)) {
                    ((C0770c) this.f166k).mo1552q(c2246m);
                }
                return c2246m;
            case 22:
                InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                C2959j0 c2959j0 = (C2959j0) this.f166k;
                InterfaceC1571o interfaceC1571oM87E = interfaceC1850d.mo3754y().m87E();
                InterfaceC3206e interfaceC3206e = c2959j0.f10121l;
                if (interfaceC3206e != null) {
                    interfaceC3206e.mo63f(interfaceC1571oM87E, (C2003b) interfaceC1850d.mo3754y().f99k);
                }
                return C2246m.f7694a;
            case 23:
                ((InterfaceC3206e) this.f166k).mo63f((InterfaceC1571o) obj, null);
                return C2246m.f7694a;
            case 24:
                C1447c c1447c = (C1447c) obj;
                C3053t c3053t = (C3053t) this.f166k;
                if (c1447c.mo1705a() * c3053t.f10478y < 0.0f || C1509f.m2738c(c1447c.f5084i.mo2544c()) <= 0.0f) {
                    return c1447c.m2548b(C3050q.f10460k);
                }
                float f10 = 2;
                float fMin = Math.min(C0909e.m1712a(c3053t.f10478y, 0.0f) ? 1.0f : (float) Math.ceil(c1447c.mo1705a() * c3053t.f10478y), (float) Math.ceil(C1509f.m2738c(c1447c.f5084i.mo2544c()) / f10));
                float f11 = fMin / f10;
                long jM5193e = AbstractC2686a.m5193e(f11, f11);
                long jM2831k = AbstractC1541a.m2831k(C1509f.m2739d(c1447c.f5084i.mo2544c()) - fMin, C1509f.m2737b(c1447c.f5084i.mo2544c()) - fMin);
                float f12 = f10 * fMin;
                boolean z5 = f12 > C1509f.m2738c(c1447c.f5084i.mo2544c());
                AbstractC1545D abstractC1545DMo1d = c3053t.f10475A.mo1d(c1447c.f5084i.mo2544c(), c1447c.f5084i.getLayoutDirection(), c1447c);
                if (!(abstractC1545DMo1d instanceof C1542A)) {
                    if (!(abstractC1545DMo1d instanceof C1544C)) {
                        boolean z6 = z5;
                        if (!(abstractC1545DMo1d instanceof C1543B)) {
                            throw new C0017c();
                        }
                        C1554M c1554m = c3053t.f10479z;
                        long j6 = z6 ? 0L : jM5193e;
                        if (z6) {
                            jM2831k = c1447c.f5084i.mo2544c();
                        }
                        return c1447c.m2548b(new C2691C(c1554m, j6, jM2831k, z6 ? C1852f.f6426b : new C1853g(fMin, 30), 1));
                    }
                    C1554M c1554m2 = c3053t.f10479z;
                    C1508e c1508e = ((C1544C) abstractC1545DMo1d).f5335a;
                    if (AbstractC1312d.m2392y(c1508e)) {
                        return c1447c.m2548b(new C3052s(z5, c1554m2, c1508e.f5264e, f11, fMin, jM5193e, jM2831k, new C1853g(fMin, 30)));
                    }
                    boolean z7 = z5;
                    if (c3053t.f10477x == null) {
                        c3053t.f10477x = new C3049p();
                    }
                    C3049p c3049p = c3053t.f10477x;
                    AbstractC3284h.m5895b(c3049p);
                    C1565i c1565i = c3049p.f10459d;
                    C1565i c1565i2 = c1565i;
                    if (c1565i == null) {
                        C1565i c1565iM2964d = AbstractC1570n.m2964d();
                        c3049p.f10459d = c1565iM2964d;
                        c1565i2 = c1565iM2964d;
                    }
                    c1565i2.m2956h();
                    InterfaceC1546E.m2856b(c1565i2, c1508e);
                    if (!z7) {
                        InterfaceC1546E interfaceC1546EM2964d = AbstractC1570n.m2964d();
                        InterfaceC1546E.m2856b(interfaceC1546EM2964d, new C1508e(fMin, fMin, c1508e.m2735b() - fMin, c1508e.m2734a() - fMin, AbstractC2360w.m4618q(fMin, c1508e.f5264e), AbstractC2360w.m4618q(fMin, c1508e.f5265f), AbstractC2360w.m4618q(fMin, c1508e.f5266g), AbstractC2360w.m4618q(fMin, c1508e.f5267h)));
                        c1565i2.m2955g(c1565i2, interfaceC1546EM2964d, 0);
                    }
                    return c1447c.m2548b(new C0721g(c1565i2, 20, c1554m2));
                }
                C1554M c1554m3 = c3053t.f10479z;
                C1542A c1542a = (C1542A) abstractC1545DMo1d;
                InterfaceC1546E interfaceC1546E = c1542a.f5333a;
                if (z5) {
                    return c1447c.m2548b(new C0721g(c1542a, 19, c1554m3));
                }
                if (c1554m3 != null) {
                    long j7 = c1554m3.f5371e;
                    c1567k = new C1567k(j7, 5, Build.VERSION.SDK_INT >= 29 ? C1568l.f5390a.m2959a(j7, 5) : new PorterDuffColorFilter(AbstractC1570n.m2977r(j7), AbstractC1570n.m2979t(5)));
                    i4 = 1;
                } else {
                    i4 = 0;
                    c1567k = null;
                }
                C1507d c1507dM2952d = ((C1565i) interfaceC1546E).m2952d();
                if (c3053t.f10477x == null) {
                    c3053t.f10477x = new C3049p();
                }
                C3049p c3049p2 = c3053t.f10477x;
                AbstractC3284h.m5895b(c3049p2);
                C1565i c1565i3 = c3049p2.f10459d;
                C1565i c1565i4 = c1565i3;
                if (c1565i3 == null) {
                    C1565i c1565iM2964d2 = AbstractC1570n.m2964d();
                    c3049p2.f10459d = c1565iM2964d2;
                    c1565i4 = c1565iM2964d2;
                }
                c1565i4.m2956h();
                InterfaceC1546E.m2855a(c1565i4, c1507dM2952d);
                c1565i4.m2955g(c1565i4, interfaceC1546E, 0);
                C3295s c3295s = new C3295s();
                long jM6040e = AbstractC3457a.m6040e((int) Math.ceil(c1507dM2952d.m2731c()), (int) Math.ceil(c1507dM2952d.m2730b()));
                C3049p c3049p3 = c3053t.f10477x;
                AbstractC3284h.m5895b(c3049p3);
                C1563g c1563g = c3049p3.f10456a;
                C1560d c1560d = c3049p3.f10457b;
                C1581y c1581y = c1563g != null ? new C1581y(c1563g.m2950a()) : null;
                if (c1581y != null && c1581y.f5412a == 0) {
                    i6 = 1;
                } else {
                    C1581y c1581y2 = c1563g != null ? new C1581y(c1563g.m2950a()) : null;
                    if (c1581y2 != null && i4 == c1581y2.f5412a) {
                        i6 = 1;
                    }
                }
                if (c1563g != null) {
                    Bitmap bitmap = c1563g.f5381a;
                    if (c1560d == null || C1509f.m2739d(c1447c.f5084i.mo2544c()) > bitmap.getWidth() || C1509f.m2737b(c1447c.f5084i.mo2544c()) > bitmap.getHeight() || i6 == 0) {
                        C1823q c1823q = C1810d.f6329c;
                        AbstractC1570n.m2978s(i4);
                        Bitmap bitmapM2958b = AbstractC1566j.m2958b((int) (jM6040e >> 32), (int) (jM6040e & 4294967295L), i4, true, c1823q);
                        c1563g = new C1563g(bitmapM2958b);
                        c3049p3.f10456a = c1563g;
                        Canvas canvas = AbstractC1561e.f5380a;
                        c1560d = new C1560d();
                        c1560d.f5377a = new Canvas(bitmapM2958b);
                        c3049p3.f10457b = c1560d;
                    }
                } else {
                    C1823q c1823q2 = C1810d.f6329c;
                    AbstractC1570n.m2978s(i4);
                    Bitmap bitmapM2958b2 = AbstractC1566j.m2958b((int) (jM6040e >> 32), (int) (jM6040e & 4294967295L), i4, true, c1823q2);
                    c1563g = new C1563g(bitmapM2958b2);
                    c3049p3.f10456a = c1563g;
                    Canvas canvas2 = AbstractC1561e.f5380a;
                    c1560d = new C1560d();
                    c1560d.f5377a = new Canvas(bitmapM2958b2);
                    c3049p3.f10457b = c1560d;
                }
                C1848b c1848b = c3049p3.f10458c;
                if (c1848b == null) {
                    c1848b = new C1848b();
                    c3049p3.f10458c = c1848b;
                }
                C0039g c0039g = c1848b.f6422j;
                C1847a c1847a = c1848b.f6421i;
                long jM6027V = AbstractC3457a.m6027V(jM6040e);
                EnumC0914j layoutDirection = c1447c.f5084i.getLayoutDirection();
                C1848b c1848b2 = c1848b;
                InterfaceC0906b interfaceC0906b = c1847a.f6417a;
                EnumC0914j enumC0914j = c1847a.f6418b;
                InterfaceC1571o interfaceC1571o = c1847a.f6419c;
                C1565i c1565i5 = c1565i4;
                C1563g c1563g2 = c1563g;
                long j8 = c1847a.f6420d;
                c1847a.f6417a = c1447c;
                c1847a.f6418b = layoutDirection;
                c1847a.f6419c = c1560d;
                c1847a.f6420d = jM6027V;
                c1560d.mo2940l();
                InterfaceC1850d.m3757B(c1848b2, C1574r.f5398b, 0L, jM6027V, null, 58);
                float f13 = -c1507dM2952d.f5256a;
                float f14 = -c1507dM2952d.f5257b;
                ((C1496k) c0039g.f98j).m2690D(f13, f14);
                try {
                    C1560d c1560d2 = c1560d;
                    InterfaceC1850d.m3762l0(c1848b2, interfaceC1546E, c1554m3, new C1853g(f12, 30), 52);
                    float f15 = 1;
                    float fM2739d = (C1509f.m2739d(c1848b2.mo3767c()) + f15) / C1509f.m2739d(c1848b2.mo3767c());
                    float fM2737b = (C1509f.m2737b(c1848b2.mo3767c()) + f15) / C1509f.m2737b(c1848b2.mo3767c());
                    long jMo3766O = c1848b2.mo3766O();
                    long jM88F = c0039g.m88F();
                    c0039g.m87E().mo2940l();
                    try {
                        ((C1496k) c0039g.f98j).m2688B(fM2739d, fM2737b, jMo3766O);
                        InterfaceC1850d.m3762l0(c1848b2, c1565i5, c1554m3, null, 28);
                        c0039g.m87E().mo2939k();
                        c0039g.m101T(jM88F);
                        ((C1496k) c0039g.f98j).m2690D(-f13, -f14);
                        c1560d2.mo2939k();
                        c1847a.f6417a = interfaceC0906b;
                        c1847a.f6418b = enumC0914j;
                        c1847a.f6419c = interfaceC1571o;
                        c1847a.f6420d = j8;
                        c1563g2.f5381a.prepareToDraw();
                        c3295s.f11164i = c1563g2;
                        return c1447c.m2548b(new C3051r(c1507dM2952d, c3295s, jM6040e, c1567k));
                    } catch (Throwable th5) {
                        c0039g.m87E().mo2939k();
                        c0039g.m101T(jM88F);
                        throw th5;
                    }
                } catch (Throwable th6) {
                    ((C1496k) c0039g.f98j).m2690D(-f13, -f14);
                    throw th6;
                }
            case 25:
                long j9 = ((C1506c) obj).f5254a;
                C3055v c3055v = (C3055v) this.f166k;
                if (c3055v.f10498z) {
                    c3055v.f10485A.mo135a();
                }
                return C2246m.f7694a;
            case 26:
                C2394m c2394m = (C2394m) obj;
                ((C0200K2) this.f166k).mo63f(c2394m, Float.valueOf(C1506c.m2723e(AbstractC2400s.m4722e(c2394m, false))));
                c2394m.m4711a();
                return C2246m.f7694a;
            case 27:
                ((C3107g0) this.f166k).f10650M.f10692z = (InterfaceC2644j) obj;
                return C2246m.f7694a;
            case 28:
                long j10 = ((C1506c) obj).f5254a;
                C3121n0 c3121n0 = (C3121n0) this.f166k;
                return new C1506c(C3121n0.m5764a(c3121n0, c3121n0.f10722g, j10, c3121n0.f10721f));
            default:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) this.f166k).cancel();
                }
                return C2246m.f7694a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0058e(C0020c c0020c, C1427d c1427d, C3291o c3291o) {
        super(1);
        this.f165j = 9;
        this.f166k = c3291o;
    }
}
