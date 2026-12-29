package p019D3;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: D3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0380a implements InterfaceC0385f {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f1895a;

    public C0380a(InterfaceC0385f interfaceC0385f) {
        this.f1895a = new AtomicReference(interfaceC0385f);
    }

    @Override // p019D3.InterfaceC0385f
    public final Iterator iterator() {
        InterfaceC0385f interfaceC0385f = (InterfaceC0385f) this.f1895a.getAndSet(null);
        if (interfaceC0385f != null) {
            return interfaceC0385f.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
