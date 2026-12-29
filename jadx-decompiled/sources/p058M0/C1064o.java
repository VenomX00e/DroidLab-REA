package p058M0;

import java.util.ArrayList;
import java.util.List;
import p010C.C0052h;
import p156j3.AbstractC2350m;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2658x;
import p177o0.InterfaceC2659y;
import p177o0.InterfaceC2660z;

/* JADX INFO: renamed from: M0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1064o implements InterfaceC2658x {

    /* JADX INFO: renamed from: a */
    public static final C1064o f3959a = new C1064o();

    @Override // p177o0.InterfaceC2658x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2659y mo65a(InterfaceC2660z interfaceC2660z, List list, long j4) {
        int iMax;
        int size = list.size();
        C2358u c2358u = C2358u.f8137i;
        int i4 = 0;
        if (size == 0) {
            return interfaceC2660z.mo5110p0(0, 0, c2358u, C1057h.f3938n);
        }
        if (size == 1) {
            AbstractC2624G abstractC2624GMo5123d = ((InterfaceC2657w) list.get(0)).mo5123d(j4);
            return interfaceC2660z.mo5110p0(abstractC2624GMo5123d.f8985i, abstractC2624GMo5123d.f8986j, c2358u, new C0052h(abstractC2624GMo5123d, 1));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i5 = 0; i5 < size2; i5++) {
            arrayList.add(((InterfaceC2657w) list.get(i5)).mo5123d(j4));
        }
        int iM4588q = AbstractC2350m.m4588q(arrayList);
        if (iM4588q >= 0) {
            int iMax2 = 0;
            iMax = 0;
            while (true) {
                AbstractC2624G abstractC2624G = (AbstractC2624G) arrayList.get(i4);
                iMax2 = Math.max(iMax2, abstractC2624G.f8985i);
                iMax = Math.max(iMax, abstractC2624G.f8986j);
                if (i4 == iM4588q) {
                    break;
                }
                i4++;
            }
            i4 = iMax2;
        } else {
            iMax = 0;
        }
        return interfaceC2660z.mo5110p0(i4, iMax, c2358u, new C1063n(0, arrayList));
    }
}
