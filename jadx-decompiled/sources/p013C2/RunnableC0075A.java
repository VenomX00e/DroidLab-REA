package p013C2;

import com.lightsourcelabs.droidlab.MainActivity;
import p110Z2.C1530i;
import p159k1.C2412i;

/* JADX INFO: renamed from: C2.A */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0075A implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f204i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ MainActivity f205j;

    public /* synthetic */ RunnableC0075A(MainActivity mainActivity, int i4) {
        this.f204i = i4;
        this.f205j = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f204i) {
            case 0:
                C1530i c1530i = this.f205j.f6858w;
                if (c1530i != null) {
                    c1530i.m2770a("openBilling", null, null);
                }
                break;
            case 1:
                C1530i c1530i2 = this.f205j.f6858w;
                if (c1530i2 != null) {
                    c1530i2.m2770a("onClipboardHistoryChanged", null, null);
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C1530i c1530i3 = this.f205j.f6858w;
                if (c1530i3 != null) {
                    c1530i3.m2770a("onFloatPinNotesChanged", null, null);
                }
                break;
            default:
                C1530i c1530i4 = this.f205j.f6858w;
                if (c1530i4 != null) {
                    c1530i4.m2770a("onOmniSearchPinnedAppsChanged", null, null);
                }
                break;
        }
    }
}
