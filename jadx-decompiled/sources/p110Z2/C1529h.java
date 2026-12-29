package p110Z2;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p008B2.C0039g;

/* JADX INFO: renamed from: Z2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1529h {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f5317a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0039g f5318b;

    public C1529h(C0039g c0039g) {
        this.f5318b = c0039g;
    }

    /* JADX INFO: renamed from: a */
    public final void m2769a(Object obj) {
        if (this.f5317a.get()) {
            return;
        }
        C0039g c0039g = this.f5318b;
        if (((AtomicReference) c0039g.f99k).get() != this) {
            return;
        }
        C1530i c1530i = (C1530i) c0039g.f100l;
        c1530i.f5319a.mo15c(c1530i.f5320b, c1530i.f5321c.mo2776a(obj));
    }
}
