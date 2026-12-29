package p191r0;

import java.util.ArrayList;
import java.util.List;
import p186q0.InterfaceC2774g0;
import p213w0.C3246g;

/* JADX INFO: renamed from: r0.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2983v0 implements InterfaceC2774g0 {

    /* JADX INFO: renamed from: i */
    public final int f10273i;

    /* JADX INFO: renamed from: j */
    public final List f10274j;

    /* JADX INFO: renamed from: k */
    public Float f10275k = null;

    /* JADX INFO: renamed from: l */
    public Float f10276l = null;

    /* JADX INFO: renamed from: m */
    public C3246g f10277m = null;

    /* JADX INFO: renamed from: n */
    public C3246g f10278n = null;

    public C2983v0(int i4, ArrayList arrayList) {
        this.f10273i = i4;
        this.f10274j = arrayList;
    }

    @Override // p186q0.InterfaceC2774g0
    /* JADX INFO: renamed from: s */
    public final boolean mo5259s() {
        return this.f10274j.contains(this);
    }
}
