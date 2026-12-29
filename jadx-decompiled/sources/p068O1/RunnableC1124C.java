package p068O1;

import android.os.Handler;
import p013C2.C0090P;
import p013C2.RunnableC0131r;
import p053K3.C1000t;
import p102X0.CallableC1453b;
import p109Z1.C1518h;
import p159k1.C2412i;

/* JADX INFO: renamed from: O1.C */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1124C implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f4144i;

    /* JADX INFO: renamed from: j */
    public Object f4145j;

    /* JADX INFO: renamed from: k */
    public Object f4146k;

    /* JADX INFO: renamed from: l */
    public Object f4147l;

    public /* synthetic */ RunnableC1124C() {
        this.f4144i = 3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        switch (this.f4144i) {
            case 0:
                super/*O1.c*/.mo2032e((C1151o) this.f4146k, (C1518h) this.f4147l);
                break;
            case 1:
                super/*O1.c*/.mo2029b((C0090P) this.f4147l, (C1000t) this.f4146k);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                super/*O1.c*/.mo2028a((C0090P) this.f4147l, (C1000t) this.f4146k);
                break;
            default:
                try {
                    objCall = ((CallableC1453b) this.f4145j).call();
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.f4147l).post(new RunnableC0131r((C1123B) this.f4146k, 18, objCall));
                break;
        }
    }

    public /* synthetic */ RunnableC1124C(C1128G c1128g, Object obj, Object obj2, int i4) {
        this.f4144i = i4;
        this.f4145j = c1128g;
        this.f4146k = obj;
        this.f4147l = obj2;
    }
}
