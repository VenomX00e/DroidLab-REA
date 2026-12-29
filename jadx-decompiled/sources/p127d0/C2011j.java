package p127d0;

import android.graphics.Outline;
import p112a0.C1565i;
import p112a0.InterfaceC1546E;

/* JADX INFO: renamed from: d0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2011j {

    /* JADX INFO: renamed from: a */
    public static final C2011j f6994a = new C2011j();

    /* JADX INFO: renamed from: a */
    public final void m4252a(Outline outline, InterfaceC1546E interfaceC1546E) {
        if (!(interfaceC1546E instanceof C1565i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((C1565i) interfaceC1546E).f5384a);
    }
}
