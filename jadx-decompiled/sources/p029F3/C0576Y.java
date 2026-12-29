package p029F3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: F3.Y */
/* JADX INFO: loaded from: classes.dex */
public class C0576Y extends C0587e0 {

    /* JADX INFO: renamed from: k */
    public final boolean f2539k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0576Y(InterfaceC0574W interfaceC0574W) {
        super(true);
        boolean z4 = true;
        m1146N(interfaceC0574W);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0587e0.f2559j;
        InterfaceC0596j interfaceC0596j = (InterfaceC0596j) atomicReferenceFieldUpdater.get(this);
        C0598k c0598k = interfaceC0596j instanceof C0598k ? (C0598k) interfaceC0596j : null;
        if (c0598k == null) {
            z4 = false;
            break;
        }
        C0587e0 c0587e0M1128j = c0598k.m1128j();
        while (!c0587e0M1128j.mo1119I()) {
            InterfaceC0596j interfaceC0596j2 = (InterfaceC0596j) atomicReferenceFieldUpdater.get(c0587e0M1128j);
            C0598k c0598k2 = interfaceC0596j2 instanceof C0598k ? (C0598k) interfaceC0596j2 : null;
            if (c0598k2 == null) {
                z4 = false;
                break;
            }
            c0587e0M1128j = c0598k2.m1128j();
        }
        this.f2539k = z4;
    }

    @Override // p029F3.C0587e0
    /* JADX INFO: renamed from: I */
    public final boolean mo1119I() {
        return this.f2539k;
    }

    @Override // p029F3.C0587e0
    /* JADX INFO: renamed from: J */
    public final boolean mo1120J() {
        return true;
    }
}
