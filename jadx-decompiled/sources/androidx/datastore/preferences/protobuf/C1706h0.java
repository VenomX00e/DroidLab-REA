package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1706h0 extends AbstractC1710j0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5990b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1706h0(Unsafe unsafe, int i4) {
        super(unsafe);
        this.f5990b = i4;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: c */
    public final boolean mo3464c(long j4, Object obj) {
        switch (this.f5990b) {
            case 0:
                return AbstractC1712k0.f6008g ? AbstractC1712k0.m3496b(j4, obj) : AbstractC1712k0.m3497c(j4, obj);
            default:
                return AbstractC1712k0.f6008g ? AbstractC1712k0.m3496b(j4, obj) : AbstractC1712k0.m3497c(j4, obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: d */
    public final double mo3465d(long j4, Object obj) {
        switch (this.f5990b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(m3489g(j4, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: e */
    public final float mo3466e(long j4, Object obj) {
        switch (this.f5990b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(m3488f(j4, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: j */
    public final void mo3467j(Object obj, long j4, boolean z4) {
        switch (this.f5990b) {
            case 0:
                if (!AbstractC1712k0.f6008g) {
                    AbstractC1712k0.m3506l(obj, j4, z4 ? (byte) 1 : (byte) 0);
                } else {
                    AbstractC1712k0.m3505k(obj, j4, z4 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!AbstractC1712k0.f6008g) {
                    AbstractC1712k0.m3506l(obj, j4, z4 ? (byte) 1 : (byte) 0);
                } else {
                    AbstractC1712k0.m3505k(obj, j4, z4 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: k */
    public final void mo3468k(Object obj, long j4, byte b4) {
        switch (this.f5990b) {
            case 0:
                if (!AbstractC1712k0.f6008g) {
                    AbstractC1712k0.m3506l(obj, j4, b4);
                } else {
                    AbstractC1712k0.m3505k(obj, j4, b4);
                }
                break;
            default:
                if (!AbstractC1712k0.f6008g) {
                    AbstractC1712k0.m3506l(obj, j4, b4);
                } else {
                    AbstractC1712k0.m3505k(obj, j4, b4);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: l */
    public final void mo3469l(Object obj, long j4, double d3) {
        switch (this.f5990b) {
            case 0:
                m3493o(obj, j4, Double.doubleToLongBits(d3));
                break;
            default:
                m3493o(obj, j4, Double.doubleToLongBits(d3));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: m */
    public final void mo3470m(Object obj, long j4, float f) {
        switch (this.f5990b) {
            case 0:
                m3492n(obj, j4, Float.floatToIntBits(f));
                break;
            default:
                m3492n(obj, j4, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: r */
    public final boolean mo3471r() {
        switch (this.f5990b) {
        }
        return false;
    }
}
