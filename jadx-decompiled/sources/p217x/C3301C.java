package p217x;

import java.util.Map;
import p075Q.InterfaceC1254k;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: x.C */
/* JADX INFO: loaded from: classes.dex */
public final class C3301C extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11175j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC1254k f11176k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3301C(InterfaceC1254k interfaceC1254k, int i4) {
        super(1);
        this.f11175j = i4;
        this.f11176k = interfaceC1254k;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f11175j) {
            case 0:
                InterfaceC1254k interfaceC1254k = this.f11176k;
                return Boolean.valueOf(interfaceC1254k != null ? interfaceC1254k.mo2249a(obj) : true);
            default:
                return new C3303E(this.f11176k, (Map) obj);
        }
    }
}
