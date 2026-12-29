package p171m3;

import java.io.Serializable;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: m3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2548i implements InterfaceC2547h, Serializable {

    /* JADX INFO: renamed from: i */
    public static final C2548i f8781i = new C2548i();

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: f */
    public final InterfaceC2547h mo1160f(InterfaceC2546g interfaceC2546g) {
        AbstractC3284h.m5898e(interfaceC2546g, "key");
        return this;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: i */
    public final Object mo1161i(Object obj, InterfaceC3206e interfaceC3206e) {
        return obj;
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: o */
    public final InterfaceC2547h mo1162o(InterfaceC2547h interfaceC2547h) {
        AbstractC3284h.m5898e(interfaceC2547h, "context");
        return interfaceC2547h;
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: s */
    public final InterfaceC2545f mo1163s(InterfaceC2546g interfaceC2546g) {
        AbstractC3284h.m5898e(interfaceC2546g, "key");
        return null;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
