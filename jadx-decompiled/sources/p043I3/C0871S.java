package p043I3;

import java.util.concurrent.atomic.AtomicReference;
import p048J3.AbstractC0939b;
import p048J3.AbstractC0940c;
import p048J3.AbstractC0941d;
import p171m3.InterfaceC2542c;

/* JADX INFO: renamed from: I3.S */
/* JADX INFO: loaded from: classes.dex */
public final class C0871S extends AbstractC0941d {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f3420a = new AtomicReference(null);

    @Override // p048J3.AbstractC0941d
    /* JADX INFO: renamed from: a */
    public final boolean mo1668a(AbstractC0939b abstractC0939b) {
        AtomicReference atomicReference = this.f3420a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(AbstractC0860G.f3394b);
        return true;
    }

    @Override // p048J3.AbstractC0941d
    /* JADX INFO: renamed from: b */
    public final InterfaceC2542c[] mo1669b(AbstractC0939b abstractC0939b) {
        this.f3420a.set(null);
        return AbstractC0940c.f3659a;
    }
}
