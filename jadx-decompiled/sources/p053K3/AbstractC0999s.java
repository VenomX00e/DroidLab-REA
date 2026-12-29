package p053K3;

import p111a.AbstractC1541a;
import p152i3.C2242i;
import p179o3.AbstractC2664a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: K3.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0999s {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3804a = 0;

    static {
        Object objM6062s;
        Object objM6062s2;
        Exception exc = new Exception();
        String simpleName = AbstractC1541a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objM6062s = AbstractC2664a.class.getCanonicalName();
        } catch (Throwable th) {
            objM6062s = AbstractC3457a.m6062s(th);
        }
        if (C2242i.m4403a(objM6062s) != null) {
            objM6062s = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objM6062s2 = AbstractC0999s.class.getCanonicalName();
        } catch (Throwable th2) {
            objM6062s2 = AbstractC3457a.m6062s(th2);
        }
        if (C2242i.m4403a(objM6062s2) != null) {
            objM6062s2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
