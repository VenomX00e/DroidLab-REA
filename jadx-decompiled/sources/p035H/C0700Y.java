package p035H;

import java.util.concurrent.CancellationException;
import p087T.AbstractC1365m;
import p158k0.AbstractC2400s;
import p159k1.C2412i;

/* JADX INFO: renamed from: H.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C0700Y extends CancellationException {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2901i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0700Y(int i4, String str) {
        super(str);
        this.f2901i = i4;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f2901i) {
            case 0:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 1:
                setStackTrace(new StackTraceElement[0]);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                setStackTrace(AbstractC1365m.f4915a);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                setStackTrace(AbstractC2400s.f8338a);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                setStackTrace(new StackTraceElement[0]);
                break;
            default:
                setStackTrace(new StackTraceElement[0]);
                break;
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0700Y() {
        super("The coroutine scope left the composition");
        this.f2901i = 0;
    }
}
