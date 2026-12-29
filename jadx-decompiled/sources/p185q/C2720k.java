package p185q;

import java.util.List;
import java.util.NoSuchElementException;
import p009B3.C0044d;
import p045J0.C0913i;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2658x;
import p177o0.InterfaceC2659y;
import p177o0.InterfaceC2660z;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2720k implements InterfaceC2658x {

    /* JADX INFO: renamed from: a */
    public final C2724o f9257a;

    public C2720k(C2724o c2724o) {
        this.f9257a = c2724o;
    }

    @Override // p177o0.InterfaceC2658x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2659y mo65a(InterfaceC2660z interfaceC2660z, List list, long j4) {
        AbstractC2624G abstractC2624G;
        AbstractC2624G abstractC2624G2;
        int i4;
        int i5;
        int size = list.size();
        AbstractC2624G[] abstractC2624GArr = new AbstractC2624G[size];
        int size2 = list.size();
        long j5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            abstractC2624G = null;
            if (i7 >= size2) {
                break;
            }
            InterfaceC2657w interfaceC2657w = (InterfaceC2657w) list.get(i7);
            Object objMo5088f = interfaceC2657w.mo5088f();
            C2722m c2722m = objMo5088f instanceof C2722m ? (C2722m) objMo5088f : null;
            if (c2722m != null && ((Boolean) c2722m.f9258a.getValue()).booleanValue()) {
                AbstractC2624G abstractC2624GMo5123d = interfaceC2657w.mo5123d(j4);
                long jM6040e = AbstractC3457a.m6040e(abstractC2624GMo5123d.f8985i, abstractC2624GMo5123d.f8986j);
                abstractC2624GArr[i7] = abstractC2624GMo5123d;
                j5 = jM6040e;
            }
            i7++;
        }
        int size3 = list.size();
        for (int i8 = 0; i8 < size3; i8++) {
            InterfaceC2657w interfaceC2657w2 = (InterfaceC2657w) list.get(i8);
            if (abstractC2624GArr[i8] == null) {
                abstractC2624GArr[i8] = interfaceC2657w2.mo5123d(j4);
            }
        }
        if (interfaceC2660z.mo5109o()) {
            i4 = (int) (j5 >> 32);
        } else {
            if (size == 0) {
                abstractC2624G2 = null;
            } else {
                abstractC2624G2 = abstractC2624GArr[0];
                int i9 = size - 1;
                if (i9 != 0) {
                    int i10 = abstractC2624G2 != null ? abstractC2624G2.f8985i : 0;
                    int i11 = new C0044d(1, i9, 1).f108j;
                    boolean z4 = 1 <= i11;
                    int i12 = z4 ? 1 : i11;
                    while (z4) {
                        if (i12 != i11) {
                            i12++;
                            z4 = z4;
                        } else {
                            if (!z4) {
                                throw new NoSuchElementException();
                            }
                            z4 = false;
                            i12 = i12;
                        }
                        AbstractC2624G abstractC2624G3 = abstractC2624GArr[i12];
                        int i13 = abstractC2624G3 != null ? abstractC2624G3.f8985i : 0;
                        if (i10 < i13) {
                            abstractC2624G2 = abstractC2624G3;
                            i10 = i13;
                        }
                    }
                }
            }
            i4 = abstractC2624G2 != null ? abstractC2624G2.f8985i : 0;
        }
        if (interfaceC2660z.mo5109o()) {
            i6 = (int) (4294967295L & j5);
        } else {
            if (size != 0) {
                abstractC2624G = abstractC2624GArr[0];
                int i14 = size - 1;
                if (i14 != 0) {
                    int i15 = abstractC2624G != null ? abstractC2624G.f8986j : 0;
                    int i16 = new C0044d(1, i14, 1).f108j;
                    boolean z5 = 1 <= i16;
                    int i17 = z5 ? 1 : i16;
                    while (z5) {
                        if (i17 != i16) {
                            i5 = i17 + 1;
                            z5 = z5;
                        } else {
                            if (!z5) {
                                throw new NoSuchElementException();
                            }
                            z5 = false;
                            i5 = i17;
                        }
                        AbstractC2624G abstractC2624G4 = abstractC2624GArr[i17];
                        int i18 = abstractC2624G4 != null ? abstractC2624G4.f8986j : 0;
                        i17 = i5;
                        if (i15 < i18) {
                            abstractC2624G = abstractC2624G4;
                            i15 = i18;
                        }
                    }
                }
            }
            if (abstractC2624G != null) {
                i6 = abstractC2624G.f8986j;
            }
        }
        if (!interfaceC2660z.mo5109o()) {
            this.f9257a.f9263b.setValue(new C0913i(AbstractC3457a.m6040e(i4, i6)));
        }
        return interfaceC2660z.mo5110p0(i4, i6, C2358u.f8137i, new C2719j(abstractC2624GArr, this, i4, i6));
    }
}
