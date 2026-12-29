package p224y1;

import java.util.ArrayList;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: y1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3425b extends AbstractC3441r {

    /* JADX INFO: renamed from: e */
    public ArrayList f11651e;

    /* JADX INFO: renamed from: f */
    public ArrayList f11652f;

    /* JADX INFO: renamed from: g */
    public ArrayList f11653g;

    /* JADX INFO: renamed from: h */
    public ArrayList f11654h;

    /* JADX INFO: renamed from: i */
    public ArrayList f11655i;

    /* JADX INFO: renamed from: j */
    public ArrayList f11656j;

    /* JADX INFO: renamed from: k */
    public ArrayList f11657k;

    /* JADX INFO: renamed from: l */
    public ArrayList f11658l;

    /* JADX INFO: renamed from: m */
    public ArrayList f11659m;

    /* JADX INFO: renamed from: n */
    public ArrayList f11660n;

    /* JADX INFO: renamed from: o */
    public ArrayList f11661o;

    /* JADX INFO: renamed from: c */
    public static void m5980c(ArrayList arrayList) {
        int size = arrayList.size() - 1;
        if (size >= 0) {
            throw AbstractC1489d.m2664n(size, arrayList);
        }
    }

    @Override // p224y1.AbstractC3441r
    /* JADX INFO: renamed from: a */
    public final void mo5981a() {
        ArrayList arrayList = this.f11655i;
        ArrayList arrayList2 = this.f11656j;
        ArrayList arrayList3 = this.f11652f;
        ArrayList arrayList4 = this.f11657k;
        ArrayList arrayList5 = this.f11654h;
        ArrayList arrayList6 = this.f11651e;
        ArrayList arrayList7 = this.f11653g;
        int size = arrayList7.size() - 1;
        if (size >= 0) {
            AbstractC1489d.m2671u(arrayList7.get(size));
            throw null;
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            if (arrayList6.get(size2) != null) {
                throw new ClassCastException();
            }
            if (this.f11713a != null) {
                throw null;
            }
            arrayList6.remove(size2);
        }
        int size3 = arrayList3.size() - 1;
        if (size3 >= 0) {
            throw AbstractC1489d.m2664n(size3, arrayList3);
        }
        int size4 = arrayList5.size() - 1;
        if (size4 >= 0) {
            AbstractC1489d.m2671u(arrayList5.get(size4));
            throw null;
        }
        arrayList5.clear();
        if (mo5982b()) {
            for (int size5 = arrayList2.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList2.get(size5);
                int size6 = arrayList8.size() - 1;
                if (size6 >= 0) {
                    AbstractC1489d.m2671u(arrayList8.get(size6));
                    throw null;
                }
            }
            for (int size7 = arrayList.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList.get(size7);
                int size8 = arrayList9.size() - 1;
                if (size8 >= 0) {
                    throw AbstractC1489d.m2664n(size8, arrayList9);
                }
            }
            for (int size9 = arrayList4.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList4.get(size9);
                int size10 = arrayList10.size() - 1;
                if (size10 >= 0) {
                    AbstractC1489d.m2671u(arrayList10.get(size10));
                    throw null;
                }
            }
            m5980c(this.f11660n);
            m5980c(this.f11659m);
            m5980c(this.f11658l);
            m5980c(this.f11661o);
            ArrayList arrayList11 = this.f11714b;
            if (arrayList11.size() > 0) {
                throw AbstractC1489d.m2664n(0, arrayList11);
            }
            arrayList11.clear();
        }
    }

    @Override // p224y1.AbstractC3441r
    /* JADX INFO: renamed from: b */
    public final boolean mo5982b() {
        return (this.f11652f.isEmpty() && this.f11654h.isEmpty() && this.f11653g.isEmpty() && this.f11651e.isEmpty() && this.f11659m.isEmpty() && this.f11660n.isEmpty() && this.f11658l.isEmpty() && this.f11661o.isEmpty() && this.f11656j.isEmpty() && this.f11655i.isEmpty() && this.f11657k.isEmpty()) ? false : true;
    }
}
