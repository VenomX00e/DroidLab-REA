package p177o0;

import p107Z.C1509f;
import p159k1.C2412i;

/* JADX INFO: renamed from: o0.A */
/* JADX INFO: loaded from: classes.dex */
public final class C2618A implements InterfaceC2634Q {

    /* JADX INFO: renamed from: j */
    public static final C2618A f8978j = new C2618A(0);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8979i;

    public /* synthetic */ C2618A(int i4) {
        this.f8979i = i4;
    }

    /* JADX INFO: renamed from: a */
    public long m5072a(long j4, long j5) {
        switch (this.f8979i) {
            case 1:
                float fMax = Math.max(C1509f.m2739d(j5) / C1509f.m2739d(j4), C1509f.m2737b(j5) / C1509f.m2737b(j4));
                return AbstractC2639e.m5096a(fMax, fMax);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                float fMin = Math.min(C1509f.m2739d(j5) / C1509f.m2739d(j4), C1509f.m2737b(j5) / C1509f.m2737b(j4));
                return AbstractC2639e.m5096a(fMin, fMin);
            default:
                if (C1509f.m2739d(j4) <= C1509f.m2739d(j5) && C1509f.m2737b(j4) <= C1509f.m2737b(j5)) {
                    return AbstractC2639e.m5096a(1.0f, 1.0f);
                }
                float fMin2 = Math.min(C1509f.m2739d(j5) / C1509f.m2739d(j4), C1509f.m2737b(j5) / C1509f.m2737b(j4));
                return AbstractC2639e.m5096a(fMin2, fMin2);
        }
    }

    @Override // p177o0.InterfaceC2634Q
    /* JADX INFO: renamed from: t */
    public boolean mo2762t(Object obj, Object obj2) {
        return false;
    }

    public String toString() {
        switch (this.f8979i) {
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }

    @Override // p177o0.InterfaceC2634Q
    /* JADX INFO: renamed from: u */
    public void mo2763u(C2633P c2633p) {
        c2633p.clear();
    }
}
