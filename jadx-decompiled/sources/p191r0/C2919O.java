package p191r0;

import android.os.Looper;
import android.view.Choreographer;
import java.util.Random;
import p080R0.AbstractC1312d;
import p163l0.AbstractC2517d;

/* JADX INFO: renamed from: r0.O */
/* JADX INFO: loaded from: classes.dex */
public final class C2919O extends ThreadLocal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9999a;

    public /* synthetic */ C2919O(int i4) {
        this.f9999a = i4;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f9999a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    throw new IllegalStateException("no Looper on this thread");
                }
                C2923Q c2923q = new C2923Q(choreographer, AbstractC1312d.m2382j(looperMyLooper));
                return AbstractC2517d.m4923p(c2923q, c2923q.f10024t);
            default:
                return new Random();
        }
    }
}
