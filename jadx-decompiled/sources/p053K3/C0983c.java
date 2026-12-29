package p053K3;

import p029F3.InterfaceC0620v;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: K3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0983c implements InterfaceC0620v {

    /* JADX INFO: renamed from: i */
    public final InterfaceC2547h f3771i;

    public C0983c(InterfaceC2547h interfaceC2547h) {
        this.f3771i = interfaceC2547h;
    }

    @Override // p029F3.InterfaceC0620v
    /* JADX INFO: renamed from: h */
    public final InterfaceC2547h mo1127h() {
        return this.f3771i;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f3771i + ')';
    }
}
