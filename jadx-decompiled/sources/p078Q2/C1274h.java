package p078Q2;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p013C2.RunnableC0104c;

/* JADX INFO: renamed from: Q2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1274h implements InterfaceC1271e {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f4625a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue f4626b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f4627c = new AtomicBoolean(false);

    public C1274h(ExecutorService executorService) {
        this.f4625a = executorService;
    }

    @Override // p078Q2.InterfaceC1271e
    /* JADX INFO: renamed from: a */
    public final void mo2261a(RunnableC1269c runnableC1269c) {
        this.f4626b.add(runnableC1269c);
        this.f4625a.execute(new RunnableC0104c(18, this));
    }
}
