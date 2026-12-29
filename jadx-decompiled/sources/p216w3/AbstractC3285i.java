package p216w3;

import java.io.Serializable;

/* JADX INFO: renamed from: w3.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3285i implements InterfaceC3281e, Serializable {

    /* JADX INFO: renamed from: i */
    public final int f11157i;

    public AbstractC3285i(int i4) {
        this.f11157i = i4;
    }

    @Override // p216w3.InterfaceC3281e
    /* JADX INFO: renamed from: b */
    public final int mo5131b() {
        return this.f11157i;
    }

    public final String toString() {
        AbstractC3296t.f11165a.getClass();
        String strM5906a = C3297u.m5906a(this);
        AbstractC3284h.m5897d(strM5906a, "renderLambdaToString(...)");
        return strM5906a;
    }
}
