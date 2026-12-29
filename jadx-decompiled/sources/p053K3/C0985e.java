package p053K3;

import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: K3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0985e extends RuntimeException {

    /* JADX INFO: renamed from: i */
    public final transient InterfaceC2547h f3773i;

    public C0985e(InterfaceC2547h interfaceC2547h) {
        this.f3773i = interfaceC2547h;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f3773i.toString();
    }
}
