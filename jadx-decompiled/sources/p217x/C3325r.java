package p217x;

import java.util.HashMap;
import java.util.Map;
import p045J0.EnumC0914j;
import p177o0.InterfaceC2632O;
import p177o0.InterfaceC2659y;
import p177o0.InterfaceC2660z;
import p211v3.InterfaceC3204c;
import p222y.C3376u;

/* JADX INFO: renamed from: x.r */
/* JADX INFO: loaded from: classes.dex */
public final class C3325r implements InterfaceC2660z {

    /* JADX INFO: renamed from: i */
    public final C3321n f11242i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2632O f11243j;

    /* JADX INFO: renamed from: k */
    public final C3376u f11244k;

    /* JADX INFO: renamed from: l */
    public final HashMap f11245l = new HashMap();

    public C3325r(C3321n c3321n, InterfaceC2632O interfaceC2632O) {
        this.f11242i = c3321n;
        this.f11243j = interfaceC2632O;
        this.f11244k = (C3376u) c3321n.f11226b.mo135a();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: E */
    public final float mo1701E(long j4) {
        return this.f11243j.mo1701E(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: K */
    public final int mo1702K(float f) {
        return this.f11243j.mo1702K(f);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: S */
    public final long mo1703S(long j4) {
        return this.f11243j.mo1703S(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: Z */
    public final float mo1704Z(long j4) {
        return this.f11243j.mo1704Z(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f11243j.mo1705a();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: d0 */
    public final long mo1706d0(float f) {
        return this.f11243j.mo1706d0(f);
    }

    @Override // p177o0.InterfaceC2660z
    public final EnumC0914j getLayoutDirection() {
        return this.f11243j.getLayoutDirection();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f11243j.mo1707k();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k0 */
    public final float mo1708k0(int i4) {
        return this.f11243j.mo1708k0(i4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: m0 */
    public final float mo1709m0(float f) {
        return this.f11243j.mo1709m0(f);
    }

    @Override // p177o0.InterfaceC2660z
    /* JADX INFO: renamed from: o */
    public final boolean mo5109o() {
        return this.f11243j.mo5109o();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: p */
    public final long mo1710p(float f) {
        return this.f11243j.mo1710p(f);
    }

    @Override // p177o0.InterfaceC2660z
    /* JADX INFO: renamed from: p0 */
    public final InterfaceC2659y mo5110p0(int i4, int i5, Map map, InterfaceC3204c interfaceC3204c) {
        return this.f11243j.mo5110p0(i4, i5, map, interfaceC3204c);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: r */
    public final float mo1711r(float f) {
        return this.f11243j.mo1711r(f);
    }

    @Override // p177o0.InterfaceC2660z
    /* JADX INFO: renamed from: w */
    public final InterfaceC2659y mo5111w(int i4, int i5, Map map, InterfaceC3204c interfaceC3204c) {
        return this.f11243j.mo5111w(i4, i5, map, interfaceC3204c);
    }
}
