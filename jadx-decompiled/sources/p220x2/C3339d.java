package p220x2;

import java.util.concurrent.Executor;
import p013C2.C0090P;
import p013C2.C0091Q;
import p013C2.RunnableC0131r;
import p090T2.C1395b;

/* JADX INFO: renamed from: x2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3339d {

    /* JADX INFO: renamed from: b */
    public final Executor f11269b;

    /* JADX INFO: renamed from: d */
    public final Object f11271d;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11268a = 2;

    /* JADX INFO: renamed from: c */
    public final Object f11270c = new Object();

    public C3339d(Executor executor, C0090P c0090p) {
        this.f11269b = executor;
        this.f11271d = c0090p;
    }

    /* JADX INFO: renamed from: a */
    public final void m5930a(C1395b c1395b) {
        switch (this.f11268a) {
            case 0:
                synchronized (this.f11270c) {
                    break;
                }
                this.f11269b.execute(new RunnableC0131r(23, this, c1395b, false));
                return;
            case 1:
                if (c1395b.m2463b()) {
                    return;
                }
                synchronized (this.f11270c) {
                    break;
                }
                this.f11269b.execute(new RunnableC0131r(24, this, c1395b, false));
                return;
            default:
                if (c1395b.m2463b()) {
                    synchronized (this.f11270c) {
                        break;
                    }
                    this.f11269b.execute(new RunnableC0131r(25, this, c1395b, false));
                    return;
                }
                return;
        }
    }

    public C3339d(Executor executor, C0091Q c0091q) {
        this.f11269b = executor;
        this.f11271d = c0091q;
    }

    public C3339d(Executor executor, InterfaceC3336a interfaceC3336a) {
        this.f11269b = executor;
        this.f11271d = interfaceC3336a;
    }
}
