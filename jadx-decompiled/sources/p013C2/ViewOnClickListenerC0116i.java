package p013C2;

import android.view.View;
import com.lightsourcelabs.droidlab.ActionShortcutActivity;
import com.lightsourcelabs.droidlab.ambient.SnapTextRefineActivity;
import p117b.AbstractActivityC1798l;

/* JADX INFO: renamed from: C2.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0116i implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f343i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractActivityC1798l f344j;

    public /* synthetic */ ViewOnClickListenerC0116i(AbstractActivityC1798l abstractActivityC1798l, int i4) {
        this.f343i = i4;
        this.f344j = abstractActivityC1798l;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.f343i;
        AbstractActivityC1798l abstractActivityC1798l = this.f344j;
        switch (i4) {
            case 0:
                ActionShortcutActivity actionShortcutActivity = (ActionShortcutActivity) abstractActivityC1798l;
                int i5 = ActionShortcutActivity.f6733B;
                actionShortcutActivity.setResult(0);
                actionShortcutActivity.m4086i();
                break;
            default:
                int i6 = SnapTextRefineActivity.f6899B;
                ((SnapTextRefineActivity) abstractActivityC1798l).finish();
                break;
        }
    }
}
