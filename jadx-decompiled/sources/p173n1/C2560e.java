package p173n1;

import android.os.Build;
import java.util.ArrayList;
import p018D2.RunnableC0334o3;
import p023E2.C0417j;
import p156j3.AbstractC2362y;
import p162l.C2488j0;
import p167m.C2528a;

/* JADX INFO: renamed from: n1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2560e extends AbstractC2362y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2561f f8802a;

    public C2560e(C2561f c2561f) {
        this.f8802a = c2561f;
    }

    @Override // p156j3.AbstractC2362y
    /* JADX INFO: renamed from: l */
    public final void mo4642l(Throwable th) {
        this.f8802a.f8803a.m4966d(th);
    }

    @Override // p156j3.AbstractC2362y
    /* JADX INFO: renamed from: m */
    public final void mo4643m(C0417j c0417j) {
        C2561f c2561f = this.f8802a;
        c2561f.f8805c = c0417j;
        C0417j c0417j2 = c2561f.f8805c;
        C2564i c2564i = c2561f.f8803a;
        c2561f.f8804b = new C2488j0(c0417j2, c2564i.f8814g, c2564i.f8816i, Build.VERSION.SDK_INT >= 34 ? AbstractC2567l.m4967a() : C2528a.m4945n());
        C2564i c2564i2 = c2561f.f8803a;
        c2564i2.getClass();
        ArrayList arrayList = new ArrayList();
        c2564i2.f8808a.writeLock().lock();
        try {
            c2564i2.f8810c = 1;
            arrayList.addAll(c2564i2.f8809b);
            c2564i2.f8809b.clear();
            c2564i2.f8808a.writeLock().unlock();
            c2564i2.f8811d.post(new RunnableC0334o3(arrayList, c2564i2.f8810c, null));
        } catch (Throwable th) {
            c2564i2.f8808a.writeLock().unlock();
            throw th;
        }
    }
}
