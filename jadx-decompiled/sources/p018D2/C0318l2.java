package p018D2;

import android.content.Context;
import android.view.KeyEvent;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: D2.l2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0318l2 extends FrameLayout {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1411i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f1412j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0318l2(Context context, C0343q2 c0343q2, int i4) {
        super(context);
        this.f1411i = i4;
        this.f1412j = c0343q2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.f1411i) {
            case 0:
                C0343q2 c0343q2 = (C0343q2) this.f1412j;
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                if (c0343q2.m812d()) {
                    return true;
                }
                c0343q2.m810b(false);
                return true;
            case 1:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                ((C0343q2) this.f1412j).m812d();
                return true;
            default:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                ((C0279d3) this.f1412j).m644b(true);
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0318l2(C0279d3 c0279d3, Context context) {
        super(context);
        this.f1411i = 2;
        this.f1412j = c0279d3;
    }
}
