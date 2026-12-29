package p029F3;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: F3.K */
/* JADX INFO: loaded from: classes.dex */
public final class C0563K extends AbstractRunnableC0564L {

    /* JADX INFO: renamed from: k */
    public final RunnableC0611q0 f2522k;

    public C0563K(long j4, RunnableC0611q0 runnableC0611q0) {
        super(j4);
        this.f2522k = runnableC0611q0;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        this.f2522k.run();
    }

    @Override // p029F3.AbstractRunnableC0564L
    public final String toString() {
        return super.toString() + this.f2522k;
    }
}
