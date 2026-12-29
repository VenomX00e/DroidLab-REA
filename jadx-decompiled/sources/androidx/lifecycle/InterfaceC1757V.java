package androidx.lifecycle;

import p156j3.AbstractC2360w;
import p201t1.C3156b;
import p216w3.C3280d;

/* JADX INFO: renamed from: androidx.lifecycle.V */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1757V {
    /* JADX INFO: renamed from: a */
    default AbstractC1755T mo2643a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    /* JADX INFO: renamed from: b */
    default AbstractC1755T mo2644b(C3280d c3280d, C3156b c3156b) {
        return mo2645c(AbstractC2360w.m4608g(c3280d), c3156b);
    }

    /* JADX INFO: renamed from: c */
    AbstractC1755T mo2645c(Class cls, C3156b c3156b);
}
