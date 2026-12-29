package p018D2;

import android.view.KeyEvent;
import android.widget.TextView;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: D2.B2 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0164B2 implements TextView.OnEditorActionListener {
    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
        if (i4 != 3 && (keyEvent == null || keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 0)) {
            return false;
        }
        InterfaceC3202a interfaceC3202a = AbstractC0196J2.f625i;
        if (interfaceC3202a == null) {
            return true;
        }
        interfaceC3202a.mo135a();
        return true;
    }
}
