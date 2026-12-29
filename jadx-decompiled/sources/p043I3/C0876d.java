package p043I3;

import p171m3.InterfaceC2542c;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: I3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0876d extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f3432l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0877e f3433m;

    /* JADX INFO: renamed from: n */
    public int f3434n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0876d(C0877e c0877e, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f3433m = c0877e;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f3432l = obj;
        this.f3434n |= Integer.MIN_VALUE;
        return this.f3433m.mo1227i(null, this);
    }
}
