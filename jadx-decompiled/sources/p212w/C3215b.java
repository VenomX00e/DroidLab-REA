package p212w;

import p045J0.C0909e;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p106Y2.AbstractC1489d;
import p177o0.InterfaceC2660z;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: w.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3215b implements InterfaceC3214a, InterfaceC3218e {

    /* JADX INFO: renamed from: a */
    public final float f10933a;

    /* JADX INFO: renamed from: b */
    public final boolean f10934b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3206e f10935c;

    /* JADX INFO: renamed from: d */
    public final float f10936d;

    public C3215b(float f, boolean z4, C3219f c3219f) {
        this.f10933a = f;
        this.f10934b = z4;
        this.f10935c = c3219f;
        this.f10936d = f;
    }

    @Override // p212w.InterfaceC3214a, p212w.InterfaceC3218e
    /* JADX INFO: renamed from: a */
    public final float mo1777a() {
        return this.f10936d;
    }

    @Override // p212w.InterfaceC3214a
    /* JADX INFO: renamed from: b */
    public final void mo1778b(InterfaceC0906b interfaceC0906b, int i4, int[] iArr, EnumC0914j enumC0914j, int[] iArr2) {
        int i5;
        int iMin;
        if (iArr.length == 0) {
            return;
        }
        int iMo1702K = interfaceC0906b.mo1702K(this.f10933a);
        boolean z4 = this.f10934b && enumC0914j == EnumC0914j.f3547j;
        C3216c c3216c = AbstractC3220g.f10938a;
        if (z4) {
            i5 = 0;
            iMin = 0;
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i6 = iArr[length];
                int iMin2 = Math.min(i5, i4 - i6);
                iArr2[length] = iMin2;
                iMin = Math.min(iMo1702K, (i4 - iMin2) - i6);
                i5 = iArr2[length] + i6 + iMin;
            }
        } else {
            int length2 = iArr.length;
            int i7 = 0;
            i5 = 0;
            iMin = 0;
            int i8 = 0;
            while (i7 < length2) {
                int i9 = iArr[i7];
                int iMin3 = Math.min(i5, i4 - i9);
                iArr2[i8] = iMin3;
                int iMin4 = Math.min(iMo1702K, (i4 - iMin3) - i9);
                int i10 = iArr2[i8] + i9 + iMin4;
                i7++;
                iMin = iMin4;
                i5 = i10;
                i8++;
            }
        }
        int i11 = i5 - iMin;
        InterfaceC3206e interfaceC3206e = this.f10935c;
        if (interfaceC3206e == null || i11 >= i4) {
            return;
        }
        int iIntValue = ((Number) interfaceC3206e.mo63f(Integer.valueOf(i4 - i11), enumC0914j)).intValue();
        int length3 = iArr2.length;
        for (int i12 = 0; i12 < length3; i12++) {
            iArr2[i12] = iArr2[i12] + iIntValue;
        }
    }

    @Override // p212w.InterfaceC3218e
    /* JADX INFO: renamed from: c */
    public final void mo1779c(int i4, InterfaceC2660z interfaceC2660z, int[] iArr, int[] iArr2) {
        mo1778b(interfaceC2660z, i4, iArr, EnumC0914j.f3546i, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3215b)) {
            return false;
        }
        C3215b c3215b = (C3215b) obj;
        return C0909e.m1712a(this.f10933a, c3215b.f10933a) && this.f10934b == c3215b.f10934b && AbstractC3284h.m5894a(this.f10935c, c3215b.f10935c);
    }

    public final int hashCode() {
        int iM2662l = AbstractC1489d.m2662l(Float.hashCode(this.f10933a) * 31, 31, this.f10934b);
        InterfaceC3206e interfaceC3206e = this.f10935c;
        return iM2662l + (interfaceC3206e == null ? 0 : interfaceC3206e.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10934b ? "" : "Absolute");
        sb.append("Arrangement#spacedAligned(");
        sb.append((Object) C0909e.m1713b(this.f10933a));
        sb.append(", ");
        sb.append(this.f10935c);
        sb.append(')');
        return sb.toString();
    }
}
