package p224y1;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import p018D2.C0281e0;
import p098W0.AbstractC1435h;
import p163l0.C2515b;

/* JADX INFO: renamed from: y1.i */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3432i implements Runnable {

    /* JADX INFO: renamed from: m */
    public static final ThreadLocal f11698m = new ThreadLocal();

    /* JADX INFO: renamed from: n */
    public static final C0281e0 f11699n = new C0281e0(5);

    /* JADX INFO: renamed from: i */
    public ArrayList f11700i;

    /* JADX INFO: renamed from: j */
    public long f11701j;

    /* JADX INFO: renamed from: k */
    public long f11702k;

    /* JADX INFO: renamed from: l */
    public ArrayList f11703l;

    /* JADX INFO: renamed from: a */
    public final void m5989a(RecyclerView recyclerView, int i4, int i5) {
        if (recyclerView.f6226u && this.f11701j == 0) {
            this.f11701j = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C3430g c3430g = recyclerView.f6203e0;
        c3430g.f11690a = i4;
        c3430g.f11691b = i5;
    }

    /* JADX INFO: renamed from: b */
    public final void m5990b(long j4) {
        C3431h c3431h;
        RecyclerView recyclerView;
        ArrayList arrayList = this.f11703l;
        ArrayList arrayList2 = this.f11700i;
        int size = arrayList2.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView2 = (RecyclerView) arrayList2.get(i5);
            int windowVisibility = recyclerView2.getWindowVisibility();
            C3430g c3430g = recyclerView2.f6203e0;
            if (windowVisibility == 0) {
                c3430g.f11692c = 0;
                i4 += c3430g.f11692c;
            }
        }
        arrayList.ensureCapacity(i4);
        for (int i6 = 0; i6 < size; i6++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i6);
            if (recyclerView3.getWindowVisibility() == 0) {
                C3430g c3430g2 = recyclerView3.f6203e0;
                Math.abs(c3430g2.f11690a);
                Math.abs(c3430g2.f11691b);
                if (c3430g2.f11692c * 2 > 0) {
                    if (arrayList.size() <= 0) {
                        arrayList.add(new C3431h());
                    }
                    throw null;
                }
            }
        }
        Collections.sort(arrayList, f11699n);
        if (arrayList.size() <= 0 || (recyclerView = (c3431h = (C3431h) arrayList.get(0)).f11696d) == null) {
            return;
        }
        int i7 = c3431h.f11697e;
        if (recyclerView.f6213l.m4828i() > 0) {
            RecyclerView.m3641j(recyclerView.f6213l.m4827h(0));
            throw null;
        }
        C2515b c2515b = recyclerView.f6207i;
        try {
            recyclerView.f6180E++;
            c2515b.m4906c(i7);
            throw null;
        } catch (Throwable th) {
            int i8 = recyclerView.f6180E - 1;
            recyclerView.f6180E = i8;
            if (i8 < 1) {
                recyclerView.f6180E = 0;
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f11700i;
        try {
            int i4 = AbstractC1435h.f5056a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i5);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m5990b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f11702k);
                }
            }
            this.f11701j = 0L;
        } finally {
            this.f11701j = 0L;
            int i6 = AbstractC1435h.f5056a;
            Trace.endSection();
        }
    }
}
