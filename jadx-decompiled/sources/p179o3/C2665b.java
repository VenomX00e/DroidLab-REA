package p179o3;

import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: o3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2665b implements InterfaceC2542c {

    /* JADX INFO: renamed from: i */
    public static final C2665b f9068i = new C2665b();

    @Override // p171m3.InterfaceC2542c
    public final InterfaceC2547h getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // p171m3.InterfaceC2542c
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
