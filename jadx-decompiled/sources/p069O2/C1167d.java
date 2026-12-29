package p069O2;

import android.os.Build;
import io.flutter.embedding.engine.renderer.C2255h;
import io.flutter.embedding.engine.renderer.InterfaceC2256i;
import java.util.Iterator;

/* JADX INFO: renamed from: O2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1167d implements InterfaceC2256i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4346a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4347b;

    public /* synthetic */ C1167d(int i4, Object obj) {
        this.f4346a = i4;
        this.f4347b = obj;
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2256i
    /* JADX INFO: renamed from: a */
    public final void mo2104a() {
        switch (this.f4346a) {
            case 0:
                ((C1169f) this.f4347b).f4348a.getClass();
                break;
            case 1:
                C1176m c1176m = (C1176m) this.f4347b;
                c1176m.f4392o = false;
                Iterator it = c1176m.f4391n.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2256i) it.next()).mo2104a();
                }
                break;
            default:
                ((C2255h) this.f4347b).f7737c = false;
                break;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2256i
    /* JADX INFO: renamed from: b */
    public final void mo2105b() {
        switch (this.f4346a) {
            case 0:
                C1169f c1169f = (C1169f) this.f4347b;
                AbstractActivityC1166c abstractActivityC1166c = c1169f.f4348a;
                if (Build.VERSION.SDK_INT >= 29) {
                    abstractActivityC1166c.reportFullyDrawn();
                } else {
                    abstractActivityC1166c.getClass();
                }
                c1169f.f4354g = true;
                break;
            case 1:
                C1176m c1176m = (C1176m) this.f4347b;
                c1176m.f4392o = true;
                Iterator it = c1176m.f4391n.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2256i) it.next()).mo2105b();
                }
                break;
            default:
                ((C2255h) this.f4347b).f7737c = true;
                break;
        }
    }
}
