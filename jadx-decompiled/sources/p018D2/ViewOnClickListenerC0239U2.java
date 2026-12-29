package p018D2;

import android.content.Context;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import p013C2.C0112g;
import p080R0.AbstractC1312d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.U2 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0239U2 implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f901i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ FrameLayout f902j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0279d3 f903k;

    public /* synthetic */ ViewOnClickListenerC0239U2(FrameLayout frameLayout, C0279d3 c0279d3, int i4) {
        this.f901i = i4;
        this.f902j = frameLayout;
        this.f903k = c0279d3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.f901i;
        C0279d3 c0279d3 = this.f903k;
        FrameLayout frameLayout = this.f902j;
        switch (i4) {
            case 0:
                frameLayout.setClickable(false);
                AbstractC1312d.m2360F(c0279d3.f1097a);
                frameLayout.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(160L).setInterpolator(new AccelerateInterpolator()).withEndAction(new RunnableC0235T2(c0279d3, 3)).start();
                break;
            case 1:
                Context context = frameLayout.getContext();
                AbstractC3284h.m5897d(context, "getContext(...)");
                AbstractC1312d.m2360F(context);
                try {
                    WindowManager windowManager = AbstractC0196J2.f617a;
                    Context context2 = frameLayout.getContext();
                    AbstractC3284h.m5897d(context2, "getContext(...)");
                    if (Settings.canDrawOverlays(context2)) {
                        AbstractC0196J2.f623g.post(new RunnableC0185H(context2, 16));
                    }
                } catch (Throwable unused) {
                    C0112g.m254k(c0279d3.f1098b, "TRIGGER_SPOTLIGHT", null, 6);
                    return;
                }
                break;
            default:
                Context context3 = frameLayout.getContext();
                AbstractC3284h.m5897d(context3, "getContext(...)");
                AbstractC1312d.m2360F(context3);
                c0279d3.m633D();
                break;
        }
    }
}
