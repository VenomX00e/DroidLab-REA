package p069O2;

import io.flutter.embedding.engine.renderer.C2255h;
import io.flutter.embedding.engine.renderer.InterfaceC2256i;
import p013C2.RunnableC0104c;

/* JADX INFO: renamed from: O2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1175l implements InterfaceC2256i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2255h f4374a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC0104c f4375b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1176m f4376c;

    public C1175l(C1176m c1176m, C2255h c2255h, RunnableC0104c runnableC0104c) {
        this.f4376c = c1176m;
        this.f4374a = c2255h;
        this.f4375b = runnableC0104c;
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2256i
    /* JADX INFO: renamed from: a */
    public final void mo2104a() {
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2256i
    /* JADX INFO: renamed from: b */
    public final void mo2105b() {
        C1170g c1170g;
        this.f4374a.f7735a.removeIsDisplayingFlutterUiListener(this);
        this.f4375b.run();
        C1176m c1176m = this.f4376c;
        if ((c1176m.f4389l instanceof C1170g) || (c1170g = c1176m.f4388k) == null) {
            return;
        }
        c1170g.mo2113a();
        C1170g c1170g2 = c1176m.f4388k;
        if (c1170g2 != null) {
            c1170g2.f4358i.close();
            c1176m.removeView(c1176m.f4388k);
            c1176m.f4388k = null;
        }
    }
}
