package p018D2;

import android.content.Context;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.u2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0359u2 extends FrameLayout {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1798i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0359u2(Context context, int i4) {
        super(context);
        this.f1798i = i4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.f1798i) {
            case 0:
                if (keyEvent == null || keyEvent.getKeyCode() != 4) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                AbstractC0363v2.m852b();
                return true;
            default:
                AbstractC3284h.m5898e(keyEvent, "event");
                if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                AbstractC0196J2.m482a();
                return true;
        }
    }
}
