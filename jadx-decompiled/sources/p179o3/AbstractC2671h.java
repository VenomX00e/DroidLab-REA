package p179o3;

import p171m3.InterfaceC2542c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3296t;
import p216w3.C3297u;
import p216w3.InterfaceC3281e;

/* JADX INFO: renamed from: o3.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2671h extends AbstractC2670g implements InterfaceC3281e {

    /* JADX INFO: renamed from: j */
    public final int f9073j;

    public AbstractC2671h(InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f9073j = 2;
    }

    @Override // p216w3.InterfaceC3281e
    /* JADX INFO: renamed from: b */
    public final int mo5131b() {
        return this.f9073j;
    }

    @Override // p179o3.AbstractC2664a
    public final String toString() {
        if (this.f9067i != null) {
            return super.toString();
        }
        AbstractC3296t.f11165a.getClass();
        String strM5906a = C3297u.m5906a(this);
        AbstractC3284h.m5897d(strM5906a, "renderLambdaToString(...)");
        return strM5906a;
    }
}
