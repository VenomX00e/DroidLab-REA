package p074P2;

import android.util.SparseArray;
import io.flutter.plugin.platform.C2276h;
import io.flutter.plugin.platform.C2277i;
import java.util.Iterator;

/* JADX INFO: renamed from: P2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1232a implements InterfaceC1233b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1234c f4507a;

    public C1232a(C1234c c1234c) {
        this.f4507a = c1234c;
    }

    @Override // p074P2.InterfaceC1233b
    /* JADX INFO: renamed from: a */
    public final void mo2232a() {
    }

    @Override // p074P2.InterfaceC1233b
    /* JADX INFO: renamed from: b */
    public final void mo2233b() {
        C1234c c1234c = this.f4507a;
        Iterator it = c1234c.f4531v.iterator();
        while (it.hasNext()) {
            ((InterfaceC1233b) it.next()).mo2233b();
        }
        C2277i c2277i = c1234c.f4528s;
        SparseArray sparseArray = c2277i.f7834s;
        while (sparseArray.size() > 0) {
            c2277i.f7823C.mo2684r(sparseArray.keyAt(0));
        }
        C2276h c2276h = c1234c.f4529t;
        SparseArray sparseArray2 = c2276h.f7814o;
        while (sparseArray2.size() > 0) {
            c2276h.f7820u.mo2684r(sparseArray2.keyAt(0));
        }
        c1234c.f4520k.f5217b = null;
    }
}
