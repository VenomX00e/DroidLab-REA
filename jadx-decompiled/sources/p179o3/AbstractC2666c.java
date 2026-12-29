package p179o3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p029F3.C0590g;
import p053K3.AbstractC0981a;
import p053K3.C0986f;
import p171m3.C2543d;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2545f;
import p171m3.InterfaceC2547h;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o3.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2666c extends AbstractC2664a {

    /* JADX INFO: renamed from: j */
    public final InterfaceC2547h f9069j;

    /* JADX INFO: renamed from: k */
    public transient InterfaceC2542c f9070k;

    public AbstractC2666c(InterfaceC2542c interfaceC2542c, InterfaceC2547h interfaceC2547h) {
        super(interfaceC2542c);
        this.f9069j = interfaceC2547h;
    }

    @Override // p171m3.InterfaceC2542c
    public InterfaceC2547h getContext() {
        InterfaceC2547h interfaceC2547h = this.f9069j;
        AbstractC3284h.m5895b(interfaceC2547h);
        return interfaceC2547h;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: o */
    public void mo5125o() {
        InterfaceC2542c interfaceC2542c = this.f9070k;
        if (interfaceC2542c != null && interfaceC2542c != this) {
            InterfaceC2545f interfaceC2545fMo1163s = getContext().mo1163s(C2543d.f8780i);
            AbstractC3284h.m5895b(interfaceC2545fMo1163s);
            C0986f c0986f = (C0986f) interfaceC2542c;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0986f.f3774p;
            while (atomicReferenceFieldUpdater.get(c0986f) == AbstractC0981a.f3764c) {
            }
            Object obj = atomicReferenceFieldUpdater.get(c0986f);
            C0590g c0590g = obj instanceof C0590g ? (C0590g) obj : null;
            if (c0590g != null) {
                c0590g.m1178n();
            }
        }
        this.f9070k = C2665b.f9068i;
    }

    public AbstractC2666c(InterfaceC2542c interfaceC2542c) {
        this(interfaceC2542c, interfaceC2542c != null ? interfaceC2542c.getContext() : null);
    }
}
