package p018D2;

import android.view.View;

/* JADX INFO: renamed from: D2.Z1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0258Z1 implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1021i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0343q2 f1022j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f1023k;

    public /* synthetic */ ViewOnClickListenerC0258Z1(C0343q2 c0343q2, String str, int i4) {
        this.f1021i = i4;
        this.f1022j = c0343q2;
        this.f1023k = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1021i) {
            case 0:
                C0343q2 c0343q2 = this.f1022j;
                c0343q2.m825x();
                c0343q2.m810b(false);
                c0343q2.m817n(this.f1023k);
                break;
            default:
                C0343q2 c0343q3 = this.f1022j;
                c0343q3.m825x();
                c0343q3.m818o(this.f1023k, true);
                break;
        }
    }
}
