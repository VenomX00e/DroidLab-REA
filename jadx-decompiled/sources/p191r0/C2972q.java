package p191r0;

import android.os.SystemClock;
import android.view.MotionEvent;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: r0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2972q extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10178j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2974r f10179k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2972q(C2974r c2974r, int i4) {
        super(0);
        this.f10178j = i4;
        this.f10179k = c2974r;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        int actionMasked;
        switch (this.f10178j) {
            case 0:
                C2974r c2974r = this.f10179k;
                MotionEvent motionEvent = c2974r.f10242t0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    c2974r.f10244u0 = SystemClock.uptimeMillis();
                    c2974r.post(c2974r.f10250x0);
                }
                return C2246m.f7694a;
            default:
                return this.f10179k.get_viewTreeOwners();
        }
    }
}
