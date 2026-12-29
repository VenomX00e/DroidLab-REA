package p179o3;

import p171m3.C2548i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: o3.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2670g extends AbstractC2664a {
    public AbstractC2670g(InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        if (interfaceC2542c != null && interfaceC2542c.getContext() != C2548i.f8781i) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // p171m3.InterfaceC2542c
    public final InterfaceC2547h getContext() {
        return C2548i.f8781i;
    }
}
