package p018D2;

import java.util.ArrayList;
import java.util.List;
import p019D3.AbstractC0388i;
import p026F0.AbstractC0456k;
import p026F0.C0453h;
import p026F0.C0457l;
import p155j2.C2326k;

/* JADX INFO: renamed from: D2.o3 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0334o3 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1489i = 0;

    /* JADX INFO: renamed from: j */
    public final int f1490j;

    /* JADX INFO: renamed from: k */
    public final Object f1491k;

    public RunnableC0334o3(C2326k c2326k, int i4) {
        this.f1491k = c2326k;
        this.f1490j = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1489i) {
            case 0:
                C0339p3 c0339p3 = (C0339p3) this.f1491k;
                int i4 = this.f1490j;
                if ((i4 == 24 ? c0339p3.f1604K : c0339p3.f1605L) && !c0339p3.f1614U) {
                    c0339p3.m781a(i4);
                    c0339p3.f1622b.postDelayed(this, c0339p3.f1625c0);
                } else {
                    c0339p3.m786h();
                }
                break;
            case 1:
                ((C2326k) this.f1491k).m4506i(this.f1490j);
                break;
            default:
                ArrayList arrayList = (ArrayList) this.f1491k;
                int size = arrayList.size();
                int i5 = 0;
                if (this.f1490j == 1) {
                    while (i5 < size) {
                        C0453h c0453h = (C0453h) arrayList.get(i5);
                        c0453h.f2166a.setValue(Boolean.TRUE);
                        c0453h.f2167b.f43j = new C0457l(true);
                        i5++;
                    }
                } else {
                    while (i5 < size) {
                        ((C0453h) arrayList.get(i5)).f2167b.f43j = AbstractC0456k.f2170a;
                        i5++;
                    }
                }
                break;
        }
    }

    public RunnableC0334o3(int i4, C0339p3 c0339p3) {
        this.f1490j = i4;
        this.f1491k = c0339p3;
    }

    public RunnableC0334o3(List list, int i4, Throwable th) {
        AbstractC0388i.m947s(list, "initCallbacks cannot be null");
        this.f1491k = new ArrayList(list);
        this.f1490j = i4;
    }
}
