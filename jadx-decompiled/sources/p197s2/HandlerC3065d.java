package p197s2;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: s2.d */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC3065d extends Handler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC3065d(Looper looper, int i4) {
        super(looper);
        switch (i4) {
            case 1:
                super(looper);
                Looper.getMainLooper();
                break;
            default:
                Looper.getMainLooper();
                break;
        }
    }
}
