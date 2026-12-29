package p018D2;

import p013C2.RunnableC0131r;
import p152i3.C2246m;
import p211v3.InterfaceC3206e;
import p216w3.C3293q;

/* JADX INFO: renamed from: D2.L0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0202L0 implements InterfaceC3206e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f639i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3293q f640j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3293q f641k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f642l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Runnable f643m;

    public /* synthetic */ C0202L0(Object obj, C3293q c3293q, C3293q c3293q2, Runnable runnable, int i4) {
        this.f639i = i4;
        this.f642l = obj;
        this.f640j = c3293q;
        this.f641k = c3293q2;
        this.f643m = runnable;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f639i) {
            case 0:
                C0214O0 c0214o0 = (C0214O0) this.f642l;
                RunnableC0131r runnableC0131r = (RunnableC0131r) this.f643m;
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                c0214o0.f749p = this.f640j.f11162i + iIntValue;
                c0214o0.f750q = this.f641k.f11162i + iIntValue2;
                if (!c0214o0.f748o) {
                    c0214o0.f748o = true;
                    C0210N0 c0210n0 = c0214o0.f745l;
                    if (c0210n0 != null) {
                        c0210n0.postOnAnimation(runnableC0131r);
                    }
                }
                break;
            default:
                C0249X0 c0249x0 = (C0249X0) this.f642l;
                RunnableC0131r runnableC0131r2 = (RunnableC0131r) this.f643m;
                int iIntValue3 = ((Integer) obj).intValue();
                int iIntValue4 = ((Integer) obj2).intValue();
                c0249x0.f987u = this.f640j.f11162i + iIntValue3;
                c0249x0.f988v = this.f641k.f11162i + iIntValue4;
                if (!c0249x0.f986t) {
                    c0249x0.f986t = true;
                    C0245W0 c0245w0 = c0249x0.f978l;
                    if (c0245w0 != null) {
                        c0245w0.postOnAnimation(runnableC0131r2);
                    }
                }
                break;
        }
        return C2246m.f7694a;
    }
}
