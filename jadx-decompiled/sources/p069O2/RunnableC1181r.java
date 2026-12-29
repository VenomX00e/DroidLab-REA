package p069O2;

import android.content.Context;
import android.view.KeyEvent;
import java.util.List;
import p018D2.C0291g0;
import p146h2.C2148g;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.C3295s;

/* JADX INFO: renamed from: O2.r */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1181r implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f4412i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f4413j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f4414k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f4415l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f4416m;

    public /* synthetic */ RunnableC1181r(Object obj, Object obj2, long j4, Object obj3, int i4) {
        this.f4412i = i4;
        this.f4413j = obj;
        this.f4414k = obj2;
        this.f4415l = j4;
        this.f4416m = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f4412i;
        Object obj = this.f4416m;
        long j4 = this.f4415l;
        Object obj2 = this.f4414k;
        Object obj3 = this.f4413j;
        switch (i4) {
            case 0:
                C1182s c1182s = (C1182s) obj3;
                c1182s.getClass();
                c1182s.m2129b(false, Long.valueOf(((C1187x) obj2).f4426b), Long.valueOf(j4), ((KeyEvent) obj).getEventTime());
                break;
            case 1:
                C1182s c1182s2 = (C1182s) obj3;
                c1182s2.getClass();
                c1182s2.m2129b(false, Long.valueOf(((C1187x) obj2).f4426b), Long.valueOf(j4), ((KeyEvent) obj).getEventTime());
                break;
            default:
                Context context = (Context) obj3;
                InterfaceC3202a interfaceC3202a = (InterfaceC3202a) obj;
                Object obj4 = C0291g0.f1161p;
                AbstractC3284h.m5895b(context);
                C2148g.m4352f(context, (List) ((C3295s) obj2).f11164i, true, j4);
                if (interfaceC3202a != null) {
                    interfaceC3202a.mo135a();
                }
                break;
        }
    }
}
