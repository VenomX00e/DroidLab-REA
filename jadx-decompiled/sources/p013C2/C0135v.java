package p013C2;

import android.hardware.TriggerEvent;
import android.hardware.TriggerEventListener;
import com.lightsourcelabs.droidlab.GestureDetectionService;

/* JADX INFO: renamed from: C2.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0135v extends TriggerEventListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f391a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GestureDetectionService f392b;

    public /* synthetic */ C0135v(GestureDetectionService gestureDetectionService, int i4) {
        this.f391a = i4;
        this.f392b = gestureDetectionService;
    }

    @Override // android.hardware.TriggerEventListener
    public final void onTrigger(TriggerEvent triggerEvent) {
        switch (this.f391a) {
            case 0:
                GestureDetectionService gestureDetectionService = this.f392b;
                gestureDetectionService.f6758J0.post(new RunnableC0130q(gestureDetectionService, 6));
                break;
            default:
                GestureDetectionService gestureDetectionService2 = this.f392b;
                gestureDetectionService2.f6758J0.post(new RunnableC0130q(gestureDetectionService2, 7));
                break;
        }
    }
}
