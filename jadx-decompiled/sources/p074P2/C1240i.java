package p074P2;

import p118b0.InterfaceC1815i;
import p159k1.C2412i;
import p190r.InterfaceC2888x;

/* JADX INFO: renamed from: P2.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1240i implements InterfaceC1815i, InterfaceC2888x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4552a;

    public /* synthetic */ C1240i(int i4) {
        this.f4552a = i4;
    }

    @Override // p190r.InterfaceC2888x
    /* JADX INFO: renamed from: a */
    public float mo2244a(float f) {
        return f;
    }

    @Override // p118b0.InterfaceC1815i
    /* JADX INFO: renamed from: b */
    public double mo2245b(double d3) {
        double d4;
        switch (this.f4552a) {
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                double dPow = d3 < 0.0d ? -d3 : d3;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d4 = 0.9478672985781991d;
                } else {
                    d4 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d4, d3);
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                double d5 = d3 < 0.0d ? -d3 : d3;
                return Math.copySign(d5 >= 0.04045d ? Math.pow((0.9478672985781991d * d5) + 0.05213270142180095d, 2.4d) : d5 * 0.07739938080495357d, d3);
            default:
                return d3;
        }
    }
}
