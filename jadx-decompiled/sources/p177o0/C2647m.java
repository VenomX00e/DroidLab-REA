package p177o0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p044J.C0899a;
import p044J.C0902d;
import p045J0.EnumC0914j;
import p156j3.C2357t;
import p186q0.C2736A;
import p186q0.C2743H;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: o0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2647m implements InterfaceC2632O, InterfaceC2660z {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2649o f9024i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2654t f9025j;

    public C2647m(C2654t c2654t) {
        this.f9025j = c2654t;
        this.f9024i = c2654t.f9052p;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: E */
    public final float mo1701E(long j4) {
        return this.f9024i.mo1701E(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: K */
    public final int mo1702K(float f) {
        return this.f9024i.mo1702K(f);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: S */
    public final long mo1703S(long j4) {
        return this.f9024i.mo1703S(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: Z */
    public final float mo1704Z(long j4) {
        return this.f9024i.mo1704Z(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f9024i.f9033j;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: d0 */
    public final long mo1706d0(float f) {
        return this.f9024i.mo1706d0(f);
    }

    @Override // p177o0.InterfaceC2660z
    public final EnumC0914j getLayoutDirection() {
        return this.f9024i.f9032i;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f9024i.f9034k;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k0 */
    public final float mo1708k0(int i4) {
        return this.f9024i.mo1708k0(i4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: m0 */
    public final float mo1709m0(float f) {
        return f / this.f9024i.mo1705a();
    }

    @Override // p177o0.InterfaceC2632O
    /* JADX INFO: renamed from: n0 */
    public final List mo5094n0(Object obj, InterfaceC3206e interfaceC3206e) {
        C2654t c2654t = this.f9025j;
        C2736A c2736a = (C2736A) c2654t.f9051o.get(obj);
        List listM5314a0 = c2736a != null ? c2736a.f9310D.f9417r.m5314a0() : null;
        if (listM5314a0 != null) {
            return listM5314a0;
        }
        HashMap map = c2654t.f9054r;
        C0902d c0902d = c2654t.f9057u;
        int i4 = c0902d.f3519k;
        int i5 = c2654t.f9049m;
        if (i4 < i5) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        if (i4 == i5) {
            c0902d.m1675c(obj);
        } else {
            Object[] objArr = c0902d.f3517i;
            Object obj2 = objArr[i5];
            objArr[i5] = obj;
        }
        c2654t.f9049m++;
        if (!map.containsKey(obj)) {
            c2654t.f9056t.put(obj, c2654t.m5119g(obj, interfaceC3206e));
            C2736A c2736a2 = c2654t.f9045i;
            if (c2736a2.f9310D.f9402c == 3) {
                c2736a2.m5237M(true);
            } else {
                C2736A.m5222N(c2736a2, true, 6);
            }
        }
        C2736A c2736a3 = (C2736A) map.get(obj);
        if (c2736a3 == null) {
            return C2357t.f8136i;
        }
        List listM5314a1 = c2736a3.f9310D.f9417r.m5314a0();
        C0899a c0899a = (C0899a) listM5314a1;
        int i6 = c0899a.f3511i.f3519k;
        for (int i7 = 0; i7 < i6; i7++) {
            ((C2743H) c0899a.get(i7)).f9386M.f9401b = true;
        }
        return listM5314a1;
    }

    @Override // p177o0.InterfaceC2660z
    /* JADX INFO: renamed from: o */
    public final boolean mo5109o() {
        return this.f9024i.mo5109o();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: p */
    public final long mo1710p(float f) {
        return this.f9024i.mo1710p(f);
    }

    @Override // p177o0.InterfaceC2660z
    /* JADX INFO: renamed from: p0 */
    public final InterfaceC2659y mo5110p0(int i4, int i5, Map map, InterfaceC3204c interfaceC3204c) {
        return this.f9024i.mo5111w(i4, i5, map, interfaceC3204c);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: r */
    public final float mo1711r(float f) {
        return this.f9024i.mo1705a() * f;
    }

    @Override // p177o0.InterfaceC2660z
    /* JADX INFO: renamed from: w */
    public final InterfaceC2659y mo5111w(int i4, int i5, Map map, InterfaceC3204c interfaceC3204c) {
        return this.f9024i.mo5111w(i4, i5, map, interfaceC3204c);
    }
}
