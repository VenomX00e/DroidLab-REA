package p191r0;

import android.view.accessibility.AccessibilityEvent;
import p035H.C0758y0;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: r0.A */
/* JADX INFO: loaded from: classes.dex */
public final class C2891A extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9880j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2893B f9881k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2891A(C2893B c2893b, int i4) {
        super(1);
        this.f9880j = i4;
        this.f9881k = c2893b;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f9880j) {
            case 0:
                C2893B c2893b = this.f9881k;
                return Boolean.valueOf(c2893b.f9896d.getParent().requestSendAccessibilityEvent(c2893b.f9896d, (AccessibilityEvent) obj));
            default:
                C2983v0 c2983v0 = (C2983v0) obj;
                if (c2983v0.f10274j.contains(c2983v0)) {
                    C2893B c2893b2 = this.f9881k;
                    c2893b2.f9896d.getSnapshotObserver().m5420a(c2983v0, c2893b2.f9895M, new C0758y0(c2983v0, 10, c2893b2));
                }
                return C2246m.f7694a;
        }
    }
}
