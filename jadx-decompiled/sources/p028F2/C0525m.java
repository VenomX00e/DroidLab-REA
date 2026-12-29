package p028F2;

import p035H.InterfaceC0717e0;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: F2.m */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0525m implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2415i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC0717e0 f2416j;

    public /* synthetic */ C0525m(InterfaceC0717e0 interfaceC0717e0, int i4) {
        this.f2415i = i4;
        this.f2416j = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f2415i) {
            case 0:
                InterfaceC0717e0 interfaceC0717e0 = this.f2416j;
                interfaceC0717e0.setValue(Boolean.valueOf(!((Boolean) interfaceC0717e0.getValue()).booleanValue()));
                break;
            case 1:
                this.f2416j.setValue(Boolean.FALSE);
                break;
            default:
                this.f2416j.setValue(Boolean.FALSE);
                break;
        }
        return C2246m.f7694a;
    }
}
