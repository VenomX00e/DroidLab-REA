package p029F3;

import java.util.concurrent.CancellationException;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F3.X */
/* JADX INFO: loaded from: classes.dex */
public final class C0575X extends CancellationException {

    /* JADX INFO: renamed from: i */
    public final transient C0587e0 f2538i;

    public C0575X(String str, Throwable th, C0587e0 c0587e0) {
        super(str);
        this.f2538i = c0587e0;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0575X)) {
            return false;
        }
        C0575X c0575x = (C0575X) obj;
        return AbstractC3284h.m5894a(c0575x.getMessage(), getMessage()) && AbstractC3284h.m5894a(c0575x.f2538i, this.f2538i) && AbstractC3284h.m5894a(c0575x.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        AbstractC3284h.m5895b(message);
        int iHashCode = (this.f2538i.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f2538i;
    }
}
