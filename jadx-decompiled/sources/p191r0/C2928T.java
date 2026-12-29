package p191r0;

import android.view.ViewConfiguration;

/* JADX INFO: renamed from: r0.T */
/* JADX INFO: loaded from: classes.dex */
public final class C2928T implements InterfaceC2894B0 {

    /* JADX INFO: renamed from: a */
    public final ViewConfiguration f10036a;

    public C2928T(ViewConfiguration viewConfiguration) {
        this.f10036a = viewConfiguration;
    }

    @Override // p191r0.InterfaceC2894B0
    /* JADX INFO: renamed from: a */
    public final float mo5552a() {
        return this.f10036a.getScaledMaximumFlingVelocity();
    }

    @Override // p191r0.InterfaceC2894B0
    /* JADX INFO: renamed from: b */
    public final float mo5430b() {
        return this.f10036a.getScaledTouchSlop();
    }
}
