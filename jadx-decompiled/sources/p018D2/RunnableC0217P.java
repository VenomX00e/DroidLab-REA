package p018D2;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.widget.TextView;
import io.flutter.plugin.platform.ViewOnSystemUiVisibilityChangeListenerC2271c;
import java.util.Arrays;
import p005B.AbstractC0025a;
import p011C0.C0072s;
import p110Z2.C1530i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.P */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0217P implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f774i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f775j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f776k;

    public /* synthetic */ RunnableC0217P(int i4, int i5, Object obj) {
        this.f774i = i5;
        this.f775j = obj;
        this.f776k = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f774i) {
            case 0:
                C0236U c0236u = (C0236U) this.f775j;
                int i4 = this.f776k;
                try {
                    c0236u.m581b();
                    RunnableC0209N runnableC0209N = c0236u.f891m;
                    Handler handler = c0236u.f880b;
                    c0236u.f888j = AbstractC3457a.m6058o(i4 / 255, 0.0f, 1.0f);
                    handler.removeCallbacks(runnableC0209N);
                    ValueAnimator valueAnimator = c0236u.f890l;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f = c0236u.f888j;
                    c0236u.f887i = f;
                    C0228S c0228s = c0236u.f882d;
                    if (c0228s != null) {
                        c0228s.f814j = AbstractC3457a.m6058o(f, 0.0f, 1.0f);
                        c0228s.invalidate();
                    }
                    C0221Q c0221q = c0236u.f883e;
                    if (c0221q != null) {
                        c0221q.f789i = AbstractC3457a.m6058o(c0236u.f887i, 0.0f, 1.0f);
                        c0221q.invalidate();
                    }
                    TextView textView = c0236u.f884f;
                    if (textView != null) {
                        textView.setText(((int) (c0236u.f887i * 100)) + "%");
                    }
                    if (!c0236u.f886h) {
                        c0236u.m582c();
                    }
                    handler.removeCallbacks(runnableC0209N);
                    handler.postDelayed(runnableC0209N, 1400L);
                } catch (Exception e2) {
                    AbstractC0025a.m60v("Error updating level: ", e2.getMessage(), "BrightnessSliderHud");
                    return;
                }
                break;
            case 1:
                C0236U c0236u2 = (C0236U) this.f775j;
                int i5 = this.f776k;
                try {
                    c0236u2.m581b();
                    RunnableC0209N runnableC0209N2 = c0236u2.f891m;
                    Handler handler2 = c0236u2.f880b;
                    c0236u2.f888j = AbstractC3457a.m6058o(i5 / 255, 0.0f, 1.0f);
                    handler2.removeCallbacks(runnableC0209N2);
                    ValueAnimator valueAnimator2 = c0236u2.f890l;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    float f4 = c0236u2.f888j;
                    c0236u2.f887i = f4;
                    C0228S c0228s2 = c0236u2.f882d;
                    if (c0228s2 != null) {
                        c0228s2.f814j = AbstractC3457a.m6058o(f4, 0.0f, 1.0f);
                        c0228s2.invalidate();
                    }
                    C0221Q c0221q2 = c0236u2.f883e;
                    if (c0221q2 != null) {
                        c0221q2.f789i = AbstractC3457a.m6058o(c0236u2.f887i, 0.0f, 1.0f);
                        c0221q2.invalidate();
                    }
                    TextView textView2 = c0236u2.f884f;
                    if (textView2 != null) {
                        textView2.setText(((int) (c0236u2.f887i * 100)) + "%");
                    }
                    if (!c0236u2.f886h) {
                        c0236u2.m582c();
                    }
                    handler2.removeCallbacks(runnableC0209N2);
                    handler2.postDelayed(runnableC0209N2, 1400L);
                } catch (Exception e4) {
                    AbstractC0025a.m60v("Error showing BrightnessSliderHud: ", e4.getMessage(), "BrightnessSliderHud");
                    return;
                }
                break;
            default:
                C0072s c0072s = ((ViewOnSystemUiVisibilityChangeListenerC2271c) this.f775j).f7802b.f7804b;
                if ((this.f776k & 4) != 0) {
                    ((C1530i) c0072s.f200j).m2770a("SystemChrome.systemUIChange", Arrays.asList(Boolean.FALSE), null);
                } else {
                    ((C1530i) c0072s.f200j).m2770a("SystemChrome.systemUIChange", Arrays.asList(Boolean.TRUE), null);
                }
                break;
        }
    }
}
