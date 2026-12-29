package p018D2;

import android.view.View;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: D2.D */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0169D implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f463i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC3202a f464j;

    public /* synthetic */ ViewOnClickListenerC0169D(int i4, InterfaceC3202a interfaceC3202a) {
        this.f463i = i4;
        this.f464j = interfaceC3202a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f463i) {
            case 0:
                this.f464j.mo135a();
                break;
            case 1:
                this.f464j.mo135a();
                break;
            default:
                this.f464j.mo135a();
                break;
        }
    }
}
