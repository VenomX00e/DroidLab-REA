package p052K2;

import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p159k1.C2412i;
import p177o0.InterfaceC2660z;
import p212w.AbstractC3220g;
import p212w.InterfaceC3214a;
import p212w.InterfaceC3218e;

/* JADX INFO: renamed from: K2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0980f implements InterfaceC3214a, InterfaceC3218e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3760a;

    /* JADX INFO: renamed from: b */
    public float f3761b;

    public /* synthetic */ C0980f(int i4, boolean z4) {
        this.f3760a = i4;
    }

    @Override // p212w.InterfaceC3214a, p212w.InterfaceC3218e
    /* JADX INFO: renamed from: a */
    public float mo1777a() {
        switch (this.f3760a) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                break;
        }
        return this.f3761b;
    }

    @Override // p212w.InterfaceC3214a
    /* JADX INFO: renamed from: b */
    public void mo1778b(InterfaceC0906b interfaceC0906b, int i4, int[] iArr, EnumC0914j enumC0914j, int[] iArr2) {
        switch (this.f3760a) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (enumC0914j != EnumC0914j.f3546i) {
                    AbstractC3220g.m5820a(i4, iArr, iArr2, true);
                } else {
                    AbstractC3220g.m5820a(i4, iArr, iArr2, false);
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                if (enumC0914j != EnumC0914j.f3546i) {
                    AbstractC3220g.m5823d(i4, iArr, iArr2, true);
                } else {
                    AbstractC3220g.m5823d(i4, iArr, iArr2, false);
                }
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                if (enumC0914j != EnumC0914j.f3546i) {
                    AbstractC3220g.m5824e(i4, iArr, iArr2, true);
                } else {
                    AbstractC3220g.m5824e(i4, iArr, iArr2, false);
                }
                break;
            default:
                if (enumC0914j != EnumC0914j.f3546i) {
                    AbstractC3220g.m5825f(i4, iArr, iArr2, true);
                } else {
                    AbstractC3220g.m5825f(i4, iArr, iArr2, false);
                }
                break;
        }
    }

    @Override // p212w.InterfaceC3218e
    /* JADX INFO: renamed from: c */
    public void mo1779c(int i4, InterfaceC2660z interfaceC2660z, int[] iArr, int[] iArr2) {
        switch (this.f3760a) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC3220g.m5820a(i4, iArr, iArr2, false);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                AbstractC3220g.m5823d(i4, iArr, iArr2, false);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                AbstractC3220g.m5824e(i4, iArr, iArr2, false);
                break;
            default:
                AbstractC3220g.m5825f(i4, iArr, iArr2, false);
                break;
        }
    }

    public String toString() {
        switch (this.f3760a) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return "Arrangement#Center";
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return "Arrangement#SpaceAround";
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return "Arrangement#SpaceBetween";
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return "Arrangement#SpaceEvenly";
            default:
                return super.toString();
        }
    }

    public C0980f(int i4) {
        this.f3760a = i4;
        switch (i4) {
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                this.f3761b = 0;
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                this.f3761b = 0;
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                this.f3761b = 0;
                break;
            default:
                this.f3761b = 0;
                break;
        }
    }
}
