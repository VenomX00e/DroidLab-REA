package p013C2;

import com.lightsourcelabs.droidlab.GestureDetectionService;
import p152i3.C2246m;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.p */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0129p implements InterfaceC3206e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f382i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ GestureDetectionService f383j;

    public /* synthetic */ C0129p(GestureDetectionService gestureDetectionService, int i4) {
        this.f382i = i4;
        this.f383j = gestureDetectionService;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        int i4 = this.f382i;
        C2246m c2246m = C2246m.f7694a;
        GestureDetectionService gestureDetectionService = this.f383j;
        String str = (String) obj;
        String str2 = (String) obj2;
        switch (i4) {
            case 0:
                boolean z4 = GestureDetectionService.f6735O0;
                AbstractC3284h.m5898e(str, "actionId");
                gestureDetectionService.m4095E("action_orb", str, str2);
                break;
            default:
                boolean z5 = GestureDetectionService.f6735O0;
                AbstractC3284h.m5898e(str, "featureKey");
                AbstractC3284h.m5898e(str2, "actionId");
                gestureDetectionService.m4095E(str, str2, null);
                break;
        }
        return c2246m;
    }
}
