package p149i0;

import android.view.KeyEvent;
import p087T.AbstractC1363k;
import p191r0.C2970p;

/* JADX INFO: renamed from: i0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2161d extends AbstractC1363k implements InterfaceC2160c {

    /* JADX INFO: renamed from: v */
    public C2970p f7446v;

    @Override // p149i0.InterfaceC2160c
    /* JADX INFO: renamed from: M */
    public final boolean mo4375M(KeyEvent keyEvent) {
        C2970p c2970p = this.f7446v;
        if (c2970p != null) {
            return ((Boolean) c2970p.mo64h(new C2159b(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // p149i0.InterfaceC2160c
    /* JADX INFO: renamed from: i */
    public final boolean mo4376i(KeyEvent keyEvent) {
        return false;
    }
}
