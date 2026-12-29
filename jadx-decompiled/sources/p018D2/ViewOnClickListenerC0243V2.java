package p018D2;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import p080R0.AbstractC1312d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.V2 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0243V2 implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f921i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ FrameLayout f922j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0279d3 f923k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f924l;

    public /* synthetic */ ViewOnClickListenerC0243V2(FrameLayout frameLayout, C0279d3 c0279d3, String str, int i4) {
        this.f921i = i4;
        this.f922j = frameLayout;
        this.f923k = c0279d3;
        this.f924l = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f921i) {
            case 0:
                Context context = this.f922j.getContext();
                AbstractC3284h.m5897d(context, "getContext(...)");
                AbstractC1312d.m2360F(context);
                this.f923k.m630A(this.f924l);
                break;
            default:
                Context context2 = this.f922j.getContext();
                AbstractC3284h.m5897d(context2, "getContext(...)");
                AbstractC1312d.m2360F(context2);
                this.f923k.m630A(this.f924l);
                break;
        }
    }
}
