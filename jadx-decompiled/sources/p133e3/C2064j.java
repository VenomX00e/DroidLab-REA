package p133e3;

import android.util.Log;
import p005B.AbstractC0025a;
import p013C2.C0128o;
import p018D2.C0344r;
import p023E2.C0417j;
import p068O1.C1144h;
import p110Z2.InterfaceC1534m;
import p156j3.AbstractC2350m;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: e3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2064j {

    /* JADX INFO: renamed from: a */
    public boolean f7140a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2057c f7141b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f7142c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2065k f7143d;

    public C2064j(C2065k c2065k, C2057c c2057c, long j4) {
        this.f7143d = c2065k;
        this.f7141b = c2057c;
        this.f7142c = j4;
    }

    /* JADX INFO: renamed from: a */
    public final void m4299a() {
        C2061g c2061g = this.f7143d.f7149m;
        C0128o c0128o = new C0128o(9, new C0344r(13));
        c2061g.getClass();
        String strM58t = AbstractC0025a.m58t("dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onBillingServiceDisconnected", "");
        new C0417j(c2061g.f7138a, strM58t, (InterfaceC1534m) C2061g.f7137b.getValue(), null).m982n(AbstractC2350m.m4591t(Long.valueOf(this.f7142c)), new C2060f(c0128o, strM58t, 1));
    }

    /* JADX INFO: renamed from: b */
    public final void m4300b(C1144h c1144h) {
        if (this.f7140a) {
            Log.d("InAppPurchasePlugin", "Tried to call onBillingSetupFinished multiple times.");
        } else {
            this.f7140a = true;
            C2054N.m4296a(AbstractC2686a.m5202q(c1144h), this.f7141b);
        }
    }
}
