package p013C2;

import android.view.View;
import com.lightsourcelabs.droidlab.ActionShortcutActivity;
import p018D2.AbstractC0370x1;

/* JADX INFO: renamed from: C2.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0118j implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f347i;

    public /* synthetic */ ViewOnClickListenerC0118j(int i4) {
        this.f347i = i4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f347i) {
            case 0:
                int i4 = ActionShortcutActivity.f6733B;
                break;
            default:
                AbstractC0370x1.m867a();
                break;
        }
    }
}
