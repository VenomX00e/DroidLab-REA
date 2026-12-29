package p048J3;

import java.util.concurrent.CancellationException;
import p043I3.InterfaceC0880h;

/* JADX INFO: renamed from: J3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0938a extends CancellationException {

    /* JADX INFO: renamed from: i */
    public final transient Object f3654i;

    public C0938a(InterfaceC0880h interfaceC0880h) {
        super("Flow was aborted, no more elements needed");
        this.f3654i = interfaceC0880h;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
