package p187q1;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2355r;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2805b {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f9578a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f9579b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f9580c;

    public C2805b(ViewGroup viewGroup) {
        AbstractC3284h.m5898e(viewGroup, "container");
        this.f9578a = viewGroup;
        this.f9579b = new ArrayList();
        this.f9580c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m5433a(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC2820q abstractC2820q = (AbstractC2820q) arrayList.get(i4);
            abstractC2820q.getClass();
            if (!abstractC2820q.f9623a) {
                abstractC2820q.f9623a = true;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList.get(i5);
            i5++;
            ((AbstractC2820q) obj).getClass();
            AbstractC2355r.m4600L(null, arrayList2);
        }
        List listM4560f0 = AbstractC2349l.m4560f0(AbstractC2349l.m4562h0(arrayList2));
        int size3 = listM4560f0.size();
        for (int i6 = 0; i6 < size3; i6++) {
            AbstractC2819p abstractC2819p = (AbstractC2819p) listM4560f0.get(i6);
            abstractC2819p.getClass();
            ViewGroup viewGroup = this.f9578a;
            AbstractC3284h.m5898e(viewGroup, "container");
            if (!abstractC2819p.f9622a) {
                abstractC2819p.m5449b(viewGroup);
            }
            abstractC2819p.f9622a = true;
        }
    }
}
