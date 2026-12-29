package p055L1;

import androidx.window.sidecar.SidecarDisplayFeature;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: L1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1019e extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public static final C1019e f3844j = new C1019e(1);

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Boolean mo64h(SidecarDisplayFeature sidecarDisplayFeature) {
        AbstractC3284h.m5898e(sidecarDisplayFeature, "$this$require");
        boolean z4 = true;
        if (sidecarDisplayFeature.getType() == 1 && sidecarDisplayFeature.getRect().width() != 0 && sidecarDisplayFeature.getRect().height() != 0) {
            z4 = false;
        }
        return Boolean.valueOf(z4);
    }
}
