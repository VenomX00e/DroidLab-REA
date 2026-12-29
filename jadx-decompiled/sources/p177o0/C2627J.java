package p177o0;

import java.util.ArrayList;
import java.util.List;
import p010C.C0052h;
import p045J0.C0905a;
import p058M0.C1063n;
import p111a.AbstractC1541a;
import p156j3.C2358u;
import p186q0.AbstractC2802y;

/* JADX INFO: renamed from: o0.J */
/* JADX INFO: loaded from: classes.dex */
public final class C2627J extends AbstractC2802y {

    /* JADX INFO: renamed from: a */
    public static final C2627J f8995a = new C2627J();

    @Override // p177o0.InterfaceC2658x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2659y mo65a(InterfaceC2660z interfaceC2660z, List list, long j4) {
        boolean zIsEmpty = list.isEmpty();
        C2358u c2358u = C2358u.f8137i;
        if (zIsEmpty) {
            return interfaceC2660z.mo5110p0(C0905a.m1699j(j4), C0905a.m1698i(j4), c2358u, C2625H.f8991l);
        }
        if (list.size() == 1) {
            AbstractC2624G abstractC2624GMo5123d = ((InterfaceC2657w) list.get(0)).mo5123d(j4);
            return interfaceC2660z.mo5110p0(AbstractC1541a.m2841x(j4, abstractC2624GMo5123d.f8985i), AbstractC1541a.m2840w(j4, abstractC2624GMo5123d.f8986j), c2358u, new C0052h(abstractC2624GMo5123d, 3));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(((InterfaceC2657w) list.get(i4)).mo5123d(j4));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i5 = 0; i5 < size2; i5++) {
            AbstractC2624G abstractC2624G = (AbstractC2624G) arrayList.get(i5);
            iMax = Math.max(abstractC2624G.f8985i, iMax);
            iMax2 = Math.max(abstractC2624G.f8986j, iMax2);
        }
        return interfaceC2660z.mo5110p0(AbstractC1541a.m2841x(j4, iMax), AbstractC1541a.m2840w(j4, iMax2), c2358u, new C1063n(1, arrayList));
    }
}
