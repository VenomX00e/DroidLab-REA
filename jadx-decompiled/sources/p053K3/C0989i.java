package p053K3;

import p014C3.InterfaceC0140a;
import p014C3.InterfaceC0142c;
import p035H.InterfaceC0706a1;
import p216w3.AbstractC3290n;
import p216w3.AbstractC3296t;

/* JADX INFO: renamed from: K3.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0989i extends AbstractC3290n implements InterfaceC0142c {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f3786p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0989i(Object obj, Class cls, String str, String str2, int i4, int i5) {
        super(obj, cls, str, str2, i4);
        this.f3786p = i5;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        return get();
    }

    @Override // p216w3.AbstractC3278b
    /* JADX INFO: renamed from: d */
    public final InterfaceC0140a mo1797d() {
        AbstractC3296t.f11165a.getClass();
        return this;
    }

    @Override // p014C3.InterfaceC0142c
    public final Object get() {
        switch (this.f3786p) {
            case 0:
                return this.f11147j.getClass().getSimpleName();
            default:
                return ((InterfaceC0706a1) this.f11147j).getValue();
        }
    }
}
