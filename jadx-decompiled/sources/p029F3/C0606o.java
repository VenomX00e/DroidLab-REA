package p029F3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: F3.o */
/* JADX INFO: loaded from: classes.dex */
public class C0606o {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2577b = AtomicIntegerFieldUpdater.newUpdater(C0606o.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a */
    public final Throwable f2578a;

    public C0606o(Throwable th, boolean z4) {
        this.f2578a = th;
        this._handled$volatile = z4 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f2578a + ']';
    }
}
