package p018D2;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.B1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0163B1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f441i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ViewOnTouchListenerC0167C1 f442j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0171D1 f443k;

    public /* synthetic */ RunnableC0163B1(ViewOnTouchListenerC0167C1 viewOnTouchListenerC0167C1, C0171D1 c0171d1, int i4) {
        this.f441i = i4;
        this.f442j = viewOnTouchListenerC0167C1;
        this.f443k = c0171d1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f441i) {
            case 0:
                ViewOnTouchListenerC0167C1 viewOnTouchListenerC0167C1 = this.f442j;
                C0171D1 c0171d1 = this.f443k;
                if (!viewOnTouchListenerC0167C1.f451m && !AbstractC3284h.m5894a(c0171d1.f485q, "NONE")) {
                    viewOnTouchListenerC0167C1.f451m = true;
                    viewOnTouchListenerC0167C1.f455q = 0;
                    viewOnTouchListenerC0167C1.f452n = 0L;
                    Runnable runnable = viewOnTouchListenerC0167C1.f456r;
                    if (runnable != null) {
                        c0171d1.f474f.removeCallbacks(runnable);
                    }
                    viewOnTouchListenerC0167C1.f456r = null;
                    viewOnTouchListenerC0167C1.m447b(c0171d1.f485q, "long_press_action");
                    break;
                }
                break;
            case 1:
                ViewOnTouchListenerC0167C1 viewOnTouchListenerC0167C2 = this.f442j;
                C0171D1 c0171d2 = this.f443k;
                viewOnTouchListenerC0167C2.f455q = 0;
                viewOnTouchListenerC0167C2.f452n = 0L;
                viewOnTouchListenerC0167C2.f456r = null;
                viewOnTouchListenerC0167C2.m447b(c0171d2.f480l, "touch_action");
                break;
            default:
                ViewOnTouchListenerC0167C1 viewOnTouchListenerC0167C3 = this.f442j;
                C0171D1 c0171d3 = this.f443k;
                viewOnTouchListenerC0167C3.f455q = 0;
                viewOnTouchListenerC0167C3.f452n = 0L;
                viewOnTouchListenerC0167C3.f456r = null;
                if (!AbstractC3284h.m5894a(c0171d3.f483o, "NONE")) {
                    viewOnTouchListenerC0167C3.m447b(c0171d3.f483o, "double_tap_action");
                }
                break;
        }
    }
}
