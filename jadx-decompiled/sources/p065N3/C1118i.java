package p065N3;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p053K3.AbstractC0998r;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: N3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1118i extends AbstractC0998r {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AtomicReferenceArray f4133e;

    public C1118i(long j4, C1118i c1118i, int i4) {
        super(j4, c1118i, i4);
        this.f4133e = new AtomicReferenceArray(AbstractC1117h.f4132f);
    }

    @Override // p053K3.AbstractC0998r
    /* JADX INFO: renamed from: f */
    public final int mo1563f() {
        return AbstractC1117h.f4132f;
    }

    @Override // p053K3.AbstractC0998r
    /* JADX INFO: renamed from: g */
    public final void mo1564g(int i4, InterfaceC2547h interfaceC2547h) {
        this.f4133e.set(i4, AbstractC1117h.f4131e);
        m1814h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f3803c + ", hashCode=" + hashCode() + ']';
    }
}
