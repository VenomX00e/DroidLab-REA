package p071P;

import java.util.ArrayList;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.C0755x;
import p152i3.InterfaceC2236c;
import p211v3.InterfaceC3206e;
import p211v3.InterfaceC3207f;
import p211v3.InterfaceC3208g;
import p211v3.InterfaceC3209h;
import p216w3.AbstractC3298v;

/* JADX INFO: renamed from: P.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1192b implements InterfaceC3206e, InterfaceC3207f, InterfaceC3208g, InterfaceC3209h, InterfaceC2236c {

    /* JADX INFO: renamed from: i */
    public final int f4437i;

    /* JADX INFO: renamed from: j */
    public final boolean f4438j;

    /* JADX INFO: renamed from: k */
    public InterfaceC2236c f4439k;

    /* JADX INFO: renamed from: l */
    public C0752v0 f4440l;

    /* JADX INFO: renamed from: m */
    public ArrayList f4441m;

    public C1192b(int i4, boolean z4, InterfaceC2236c interfaceC2236c) {
        this.f4437i = i4;
        this.f4438j = z4;
        this.f4439k = interfaceC2236c;
    }

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo955c(Object obj, Object obj2, Object obj3) {
        return m2132d(obj, (C0741q) obj2, ((Number) obj3).intValue());
    }

    /* JADX INFO: renamed from: d */
    public final Object m2132d(Object obj, C0741q c0741q, int i4) {
        c0741q.m1447T(this.f4437i);
        m2134i(c0741q);
        int iM2142a = c0741q.m1465g(this) ? AbstractC1197g.m2142a(2, 1) : AbstractC1197g.m2142a(1, 1);
        InterfaceC2236c interfaceC2236c = this.f4439k;
        AbstractC3298v.m5910d(3, interfaceC2236c);
        Object objMo955c = ((InterfaceC3207f) interfaceC2236c).mo955c(obj, c0741q, Integer.valueOf(iM2142a | i4));
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0755x(i4, 2, this, obj);
        }
        return objMo955c;
    }

    /* JADX INFO: renamed from: e */
    public final Object m2133e(Object obj, Object obj2, C0741q c0741q, int i4) {
        c0741q.m1447T(this.f4437i);
        m2134i(c0741q);
        int iM2142a = c0741q.m1465g(this) ? AbstractC1197g.m2142a(2, 2) : AbstractC1197g.m2142a(1, 2);
        InterfaceC2236c interfaceC2236c = this.f4439k;
        AbstractC3298v.m5910d(4, interfaceC2236c);
        Object objMo1040j = ((InterfaceC3208g) interfaceC2236c).mo1040j(obj, obj2, c0741q, Integer.valueOf(iM2142a | i4));
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C1191a(i4, 0, this, obj, obj2);
        }
        return objMo1040j;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C0741q c0741q = (C0741q) obj;
        int iIntValue = ((Number) obj2).intValue();
        c0741q.m1447T(this.f4437i);
        m2134i(c0741q);
        int iM2142a = iIntValue | (c0741q.m1465g(this) ? AbstractC1197g.m2142a(2, 0) : AbstractC1197g.m2142a(1, 0));
        InterfaceC2236c interfaceC2236c = this.f4439k;
        AbstractC3298v.m5910d(2, interfaceC2236c);
        Object objMo63f = ((InterfaceC3206e) interfaceC2236c).mo63f(c0741q, Integer.valueOf(iM2142a));
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            AbstractC3298v.m5910d(2, this);
            c0752v0M1478t.f3053d = this;
        }
        return objMo63f;
    }

    /* JADX INFO: renamed from: i */
    public final void m2134i(C0741q c0741q) {
        C0752v0 c0752v0M1483y;
        if (!this.f4438j || (c0752v0M1483y = c0741q.m1483y()) == null) {
            return;
        }
        c0752v0M1483y.f3050a |= 1;
        if (AbstractC1197g.m2144c(this.f4440l, c0752v0M1483y)) {
            this.f4440l = c0752v0M1483y;
            return;
        }
        ArrayList arrayList = this.f4441m;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f4441m = arrayList2;
            arrayList2.add(c0752v0M1483y);
            return;
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (AbstractC1197g.m2144c((C0752v0) arrayList.get(i4), c0752v0M1483y)) {
                arrayList.set(i4, c0752v0M1483y);
                return;
            }
        }
        arrayList.add(c0752v0M1483y);
    }

    @Override // p211v3.InterfaceC3208g
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ Object mo1040j(Object obj, Object obj2, Object obj3, Object obj4) {
        return m2133e(obj, obj2, (C0741q) obj3, ((Number) obj4).intValue());
    }
}
