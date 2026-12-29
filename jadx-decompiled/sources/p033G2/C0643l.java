package p033G2;

import android.os.Build;
import android.util.Log;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.C3291o;

/* JADX INFO: renamed from: G2.l */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0643l implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C3291o f2675i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f2676j;

    public /* synthetic */ C0643l(C3291o c3291o, boolean z4, C0646o c0646o) {
        this.f2675i = c3291o;
        this.f2676j = z4;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        C3291o c3291o = this.f2675i;
        if (!c3291o.f11160i && this.f2676j) {
            c3291o.f11160i = true;
            Log.d("ScreenOffFxManager", "Pre-dispatching lock action before animation end");
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            if (tapAccessibilityService == null || Build.VERSION.SDK_INT < 28) {
                C0646o.m1243c();
            } else {
                tapAccessibilityService.performGlobalAction(8);
            }
        }
        return C2246m.f7694a;
    }
}
