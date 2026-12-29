package p185q;

import java.util.ArrayList;
import java.util.List;
import p045J0.C0913i;
import p058M0.C1063n;
import p156j3.AbstractC2350m;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2658x;
import p177o0.InterfaceC2659y;
import p177o0.InterfaceC2660z;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2725p implements InterfaceC2658x {

    /* JADX INFO: renamed from: a */
    public final C2730u f9265a;

    /* JADX INFO: renamed from: b */
    public boolean f9266b;

    public C2725p(C2730u c2730u) {
        this.f9265a = c2730u;
    }

    @Override // p177o0.InterfaceC2658x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2659y mo65a(InterfaceC2660z interfaceC2660z, List list, long j4) {
        Object obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(((InterfaceC2657w) list.get(i4)).mo5123d(j4));
        }
        Object obj2 = null;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int i5 = ((AbstractC2624G) obj).f8985i;
            int iM4588q = AbstractC2350m.m4588q(arrayList);
            if (1 <= iM4588q) {
                int i6 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i6);
                    int i7 = ((AbstractC2624G) obj3).f8985i;
                    if (i5 < i7) {
                        obj = obj3;
                        i5 = i7;
                    }
                    if (i6 == iM4588q) {
                        break;
                    }
                    i6++;
                }
            }
        } else {
            obj = null;
        }
        AbstractC2624G abstractC2624G = (AbstractC2624G) obj;
        int i8 = abstractC2624G != null ? abstractC2624G.f8985i : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i9 = ((AbstractC2624G) obj2).f8986j;
            int iM4588q2 = AbstractC2350m.m4588q(arrayList);
            if (1 <= iM4588q2) {
                int i10 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i10);
                    int i11 = ((AbstractC2624G) obj4).f8986j;
                    if (i9 < i11) {
                        obj2 = obj4;
                        i9 = i11;
                    }
                    if (i10 == iM4588q2) {
                        break;
                    }
                    i10++;
                }
            }
        }
        AbstractC2624G abstractC2624G2 = (AbstractC2624G) obj2;
        int i12 = abstractC2624G2 != null ? abstractC2624G2.f8986j : 0;
        boolean zMo5109o = interfaceC2660z.mo5109o();
        C2730u c2730u = this.f9265a;
        if (zMo5109o) {
            this.f9266b = true;
            c2730u.f9285a.setValue(new C0913i(AbstractC3457a.m6040e(i8, i12)));
        } else if (!this.f9266b) {
            c2730u.f9285a.setValue(new C0913i(AbstractC3457a.m6040e(i8, i12)));
        }
        return interfaceC2660z.mo5110p0(i8, i12, C2358u.f8137i, new C1063n(2, arrayList));
    }
}
