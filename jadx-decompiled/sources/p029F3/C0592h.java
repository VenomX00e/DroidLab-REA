package p029F3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: F3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0592h extends C0606o {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2566c = AtomicIntegerFieldUpdater.newUpdater(C0592h.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C0592h(C0590g c0590g, Throwable th, boolean z4) {
        if (th == null) {
            th = new CancellationException("Continuation " + c0590g + " was cancelled normally");
        }
        super(th, z4);
        this._resumed$volatile = 0;
    }
}
