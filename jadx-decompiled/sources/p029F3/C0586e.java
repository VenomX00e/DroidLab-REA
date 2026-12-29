package p029F3;

import java.util.concurrent.ScheduledFuture;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: F3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0586e implements InterfaceC0597j0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2556a;

    /* JADX INFO: renamed from: b */
    public final Object f2557b;

    public /* synthetic */ C0586e(int i4, Object obj) {
        this.f2556a = i4;
        this.f2557b = obj;
    }

    public final String toString() {
        switch (this.f2556a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f2557b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((InterfaceC3204c) this.f2557b).getClass().getSimpleName() + '@' + AbstractC0624y.m1208k(this) + ']';
            default:
                return "DisposeOnCancel[" + ((InterfaceC0559G) this.f2557b) + ']';
        }
    }
}
