package p179o3;

import p171m3.InterfaceC2542c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3296t;
import p216w3.C3297u;
import p216w3.InterfaceC3281e;

/* JADX INFO: renamed from: o3.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2672i extends AbstractC2666c implements InterfaceC3281e {

    /* JADX INFO: renamed from: l */
    public final int f9074l;

    public AbstractC2672i(int i4, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f9074l = i4;
    }

    @Override // p216w3.InterfaceC3281e
    /* JADX INFO: renamed from: b */
    public final int mo5131b() {
        return this.f9074l;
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
