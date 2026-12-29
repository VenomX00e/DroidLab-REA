package p175n3;

import p171m3.InterfaceC2542c;
import p179o3.AbstractC2670g;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: n3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2578b extends AbstractC2670g {

    /* JADX INFO: renamed from: j */
    public int f8851j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC3206e f8852k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC2542c f8853l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2578b(InterfaceC2542c interfaceC2542c, InterfaceC2542c interfaceC2542c2, InterfaceC3206e interfaceC3206e) {
        super(interfaceC2542c);
        this.f8852k = interfaceC3206e;
        this.f8853l = interfaceC2542c2;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f8851j;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f8851j = 2;
            AbstractC3457a.m6026U(obj);
            return obj;
        }
        this.f8851j = 1;
        AbstractC3457a.m6026U(obj);
        InterfaceC3206e interfaceC3206e = this.f8852k;
        AbstractC3284h.m5896c(interfaceC3206e, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        AbstractC3298v.m5910d(2, interfaceC3206e);
        return interfaceC3206e.mo63f(this.f8853l, this);
    }
}
