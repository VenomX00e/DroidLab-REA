package p013C2;

import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.MainActivity;

/* JADX INFO: renamed from: C2.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C0099Z {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f286a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MainActivity f287b;

    public /* synthetic */ C0099Z(MainActivity mainActivity, int i4) {
        this.f286a = i4;
        this.f287b = mainActivity;
    }

    /* JADX INFO: renamed from: a */
    public final void m181a() {
        switch (this.f286a) {
            case 0:
                this.f287b.f6855t = null;
                GestureDetectionService.f6736P0 = null;
                break;
            default:
                this.f287b.f6856u = null;
                GestureDetectionService.f6737Q0 = null;
                break;
        }
    }
}
