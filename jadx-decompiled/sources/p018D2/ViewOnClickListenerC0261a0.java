package p018D2;

import android.view.View;

/* JADX INFO: renamed from: D2.a0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0261a0 implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1029i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0291g0 f1030j;

    public /* synthetic */ ViewOnClickListenerC0261a0(C0291g0 c0291g0, int i4) {
        this.f1029i = i4;
        this.f1030j = c0291g0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1029i) {
            case 0:
                this.f1030j.m671i();
                break;
            case 1:
                this.f1030j.m664b(false);
                break;
            default:
                this.f1030j.m664b(false);
                break;
        }
    }
}
