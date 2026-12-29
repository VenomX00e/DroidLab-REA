package p227z;

import android.graphics.Rect;
import android.view.View;
import p087T.AbstractC1363k;
import p107Z.C1507d;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p179o3.AbstractC2672i;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.InterfaceC2777i;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: z.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3464g implements InterfaceC3458a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ InterfaceC2777i f11752i;

    public C3464g(InterfaceC2777i interfaceC2777i) {
        this.f11752i = interfaceC2777i;
    }

    @Override // p227z.InterfaceC3458a
    /* JADX INFO: renamed from: e */
    public final Object mo6068e(AbstractC2760Z abstractC2760Z, InterfaceC3202a interfaceC3202a, AbstractC2672i abstractC2672i) {
        InterfaceC2777i interfaceC2777i = this.f11752i;
        if (!((AbstractC1363k) interfaceC2777i).f4902i.f4914u) {
            AbstractC2350m.m4566D("Cannot get View because the Modifier node is not currently attached.");
            throw null;
        }
        View view = (View) AbstractC2739D.m5298v(AbstractC2739D.m5296t(interfaceC2777i));
        long jM5378P0 = abstractC2760Z.m5378P0(0L);
        C1507d c1507d = (C1507d) interfaceC3202a.mo135a();
        C1507d c1507dM2733e = c1507d != null ? c1507d.m2733e(jM5378P0) : null;
        if (c1507dM2733e != null) {
            view.requestRectangleOnScreen(new Rect((int) c1507dM2733e.f5256a, (int) c1507dM2733e.f5257b, (int) c1507dM2733e.f5258c, (int) c1507dM2733e.f5259d), false);
        }
        return C2246m.f7694a;
    }
}
