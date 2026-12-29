package p078Q2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: Q2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1277k implements InterfaceC1271e {

    /* JADX INFO: renamed from: a */
    public final Handler f4638a;

    public C1277k() {
        Looper mainLooper = Looper.getMainLooper();
        this.f4638a = Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(mainLooper) : new Handler(mainLooper);
    }

    @Override // p078Q2.InterfaceC1271e
    /* JADX INFO: renamed from: a */
    public final void mo2261a(RunnableC1269c runnableC1269c) {
        this.f4638a.post(runnableC1269c);
    }
}
