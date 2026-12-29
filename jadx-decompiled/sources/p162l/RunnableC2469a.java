package p162l;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: l.a */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2469a implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8551i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ActionBarOverlayLayout f8552j;

    public /* synthetic */ RunnableC2469a(ActionBarOverlayLayout actionBarOverlayLayout, int i4) {
        this.f8551i = i4;
        this.f8552j = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8551i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f8552j;
                actionBarOverlayLayout.m3223h();
                actionBarOverlayLayout.f5566B = actionBarOverlayLayout.f5573k.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f5567C);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f8552j;
                actionBarOverlayLayout2.m3223h();
                actionBarOverlayLayout2.f5566B = actionBarOverlayLayout2.f5573k.animate().translationY(-actionBarOverlayLayout2.f5573k.getHeight()).setListener(actionBarOverlayLayout2.f5567C);
                break;
        }
    }
}
