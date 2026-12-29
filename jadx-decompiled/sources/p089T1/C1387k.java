package p089T1;

import java.io.Closeable;
import p054L.C1008e;
import p114a2.C1637e;
import p114a2.C1641i;
import p114a2.InterfaceC1636d;
import p147h3.InterfaceC2156a;

/* JADX INFO: renamed from: T1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1387k implements Closeable {

    /* JADX INFO: renamed from: i */
    public InterfaceC2156a f4969i;

    /* JADX INFO: renamed from: j */
    public C1008e f4970j;

    /* JADX INFO: renamed from: k */
    public InterfaceC2156a f4971k;

    /* JADX INFO: renamed from: l */
    public C1637e f4972l;

    /* JADX INFO: renamed from: m */
    public InterfaceC2156a f4973m;

    /* JADX INFO: renamed from: n */
    public InterfaceC2156a f4974n;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((C1641i) ((InterfaceC1636d) this.f4973m.get())).close();
    }
}
