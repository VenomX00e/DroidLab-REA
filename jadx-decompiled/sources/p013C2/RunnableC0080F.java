package p013C2;

import com.lightsourcelabs.droidlab.MainActivity;
import p110Z2.C1530i;
import p152i3.C2239f;
import p156j3.AbstractC2360w;

/* JADX INFO: renamed from: C2.F */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0080F implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f222i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ MainActivity f223j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f224k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f225l;

    public /* synthetic */ RunnableC0080F(MainActivity mainActivity, String str, String str2, int i4) {
        this.f222i = i4;
        this.f223j = mainActivity;
        this.f224k = str;
        this.f225l = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f222i) {
            case 0:
                C1530i c1530i = this.f223j.f6858w;
                if (c1530i != null) {
                    c1530i.m2770a("onTrialExpiredTriggered", AbstractC2360w.m4614m(new C2239f("blockedFeature", this.f224k), new C2239f("blockedAction", this.f225l)), null);
                }
                break;
            default:
                C1530i c1530i2 = this.f223j.f6858w;
                if (c1530i2 != null) {
                    c1530i2.m2770a("onTrialExpiredTriggered", AbstractC2360w.m4614m(new C2239f("blockedFeature", this.f224k), new C2239f("blockedAction", this.f225l)), null);
                }
                break;
        }
    }
}
