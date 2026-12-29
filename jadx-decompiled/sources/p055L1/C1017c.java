package p055L1;

import androidx.window.sidecar.SidecarDisplayFeature;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: L1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1017c extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public static final C1017c f3842j = new C1017c(1);

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Boolean mo64h(SidecarDisplayFeature sidecarDisplayFeature) {
        AbstractC3284h.m5898e(sidecarDisplayFeature, "$this$require");
        boolean z4 = true;
        if (sidecarDisplayFeature.getType() != 1 && sidecarDisplayFeature.getType() != 2) {
            z4 = false;
        }
        return Boolean.valueOf(z4);
    }
}
