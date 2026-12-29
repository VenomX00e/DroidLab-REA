package p023E2;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import java.util.concurrent.atomic.AtomicBoolean;
import p011C0.C0072s;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: E2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0413f extends AccessibilityService.GestureResultCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0072s f2019a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC3204c f2020b;

    public C0413f(C0072s c0072s, InterfaceC3204c interfaceC3204c) {
        this.f2019a = c0072s;
        this.f2020b = interfaceC3204c;
    }

    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
    public final void onCancelled(GestureDescription gestureDescription) {
        C0072s c0072s = this.f2019a;
        ((AtomicBoolean) c0072s.f201k).set(false);
        c0072s.getClass();
        InterfaceC3204c interfaceC3204c = this.f2020b;
        if (interfaceC3204c != null) {
            interfaceC3204c.mo64h(Boolean.FALSE);
        }
    }

    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
    public final void onCompleted(GestureDescription gestureDescription) {
        ((AtomicBoolean) this.f2019a.f201k).set(false);
        InterfaceC3204c interfaceC3204c = this.f2020b;
        if (interfaceC3204c != null) {
            interfaceC3204c.mo64h(Boolean.TRUE);
        }
    }
}
