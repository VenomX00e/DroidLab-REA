package p173n1;

import java.util.concurrent.ThreadPoolExecutor;
import p023E2.C0417j;
import p156j3.AbstractC2362y;

/* JADX INFO: renamed from: n1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2566k extends AbstractC2362y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2362y f8818a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ThreadPoolExecutor f8819b;

    public C2566k(AbstractC2362y abstractC2362y, ThreadPoolExecutor threadPoolExecutor) {
        this.f8818a = abstractC2362y;
        this.f8819b = threadPoolExecutor;
    }

    @Override // p156j3.AbstractC2362y
    /* JADX INFO: renamed from: l */
    public final void mo4642l(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f8819b;
        try {
            this.f8818a.mo4642l(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p156j3.AbstractC2362y
    /* JADX INFO: renamed from: m */
    public final void mo4643m(C0417j c0417j) {
        ThreadPoolExecutor threadPoolExecutor = this.f8819b;
        try {
            this.f8818a.mo4643m(c0417j);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
