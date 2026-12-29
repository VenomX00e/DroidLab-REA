package p117b;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1803q implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC3204c f6306a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC3204c f6307b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC3202a f6308c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC3202a f6309d;

    public C1803q(InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2, InterfaceC3202a interfaceC3202a, InterfaceC3202a interfaceC3202a2) {
        this.f6306a = interfaceC3204c;
        this.f6307b = interfaceC3204c2;
        this.f6308c = interfaceC3202a;
        this.f6309d = interfaceC3202a2;
    }

    public final void onBackCancelled() {
        this.f6309d.mo135a();
    }

    public final void onBackInvoked() {
        this.f6308c.mo135a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractC3284h.m5898e(backEvent, "backEvent");
        this.f6307b.mo64h(new C1788b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractC3284h.m5898e(backEvent, "backEvent");
        this.f6306a.mo64h(new C1788b(backEvent));
    }
}
