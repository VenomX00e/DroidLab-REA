package p023E2;

import android.graphics.Path;
import java.util.Iterator;
import java.util.List;
import p028F2.C0530o0;
import p107Z.C1506c;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1565i;
import p112a0.C1574r;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: E2.n */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0421n implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2077i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f2078j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2079k;

    public /* synthetic */ C0421n(Object obj, float f, int i4) {
        this.f2077i = i4;
        this.f2079k = obj;
        this.f2078j = f;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f2077i) {
            case 0:
                C0424q c0424q = (C0424q) this.f2079k;
                if (((Boolean) obj).booleanValue()) {
                    c0424q.f2096j = this.f2078j;
                }
                if (c0424q.f2097k || Math.abs(c0424q.f2093g - c0424q.f2096j) / c0424q.f2096j > 0.04f) {
                    c0424q.m995b();
                }
                break;
            default:
                List list = (List) this.f2079k;
                InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                long jM5193e = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) * 0.5f, C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.36f);
                float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.62f;
                for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                    C0530o0 c0530o0 = (C0530o0) it.next();
                    float f = c0530o0.f2434a;
                    float f4 = c0530o0.f2437d;
                    float f5 = f * fM2737b;
                    float f6 = c0530o0.f2435b + this.f2078j;
                    float f7 = 2 * f5;
                    long j4 = jM5193e;
                    interfaceC1850d.mo3744J(C1574r.m2986b(0.28f * f4, AbstractC1570n.m2962b(4290761983L)), f6 - 16.0f, 16.0f, AbstractC2686a.m5193e(C1506c.m2722d(jM5193e) - f5, C1506c.m2723e(jM5193e) - f5), AbstractC1541a.m2831k(f7, f7), new C1853g(c0530o0.f2436c * 0.9f, 30));
                    double radians = (float) Math.toRadians(f6);
                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(f4, AbstractC1570n.m2962b(4293587199L)), c0530o0.f2436c, AbstractC2686a.m5193e((((float) Math.cos(radians)) * f5) + C1506c.m2722d(j4), (f5 * ((float) Math.sin(radians))) + C1506c.m2723e(j4)), null, 120);
                    jM5193e = j4;
                }
                long j5 = jM5193e;
                InterfaceC1850d.m3756A(interfaceC1850d, C1574r.f5399c, 3.2f, j5, null, 120);
                Iterator it2 = AbstractC2348k.m4531m0(new Float[]{Float.valueOf(0.0f), Float.valueOf(90.0f)}).iterator();
                while (it2.hasNext()) {
                    double radians2 = (float) Math.toRadians(((Number) it2.next()).floatValue());
                    interfaceC1850d.mo3746N(C1574r.m2986b(0.5f, C1574r.f5399c), AbstractC2686a.m5193e(C1506c.m2722d(j5) - (((float) Math.cos(radians2)) * 12.0f), C1506c.m2723e(j5) - (((float) Math.sin(radians2)) * 12.0f)), AbstractC2686a.m5193e((((float) Math.cos(radians2)) * 12.0f) + C1506c.m2722d(j5), (((float) Math.sin(radians2)) * 12.0f) + C1506c.m2723e(j5)), 1.2f, (496 & 16) != 0 ? 0 : 0);
                }
                C1565i c1565iM2964d = AbstractC1570n.m2964d();
                Path path = c1565iM2964d.f5384a;
                c1565iM2964d.m2954f(0.0f, C1509f.m2737b(interfaceC1850d.mo3767c()));
                c1565iM2964d.m2953e(0.0f, C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.86f);
                path.quadTo(C1509f.m2739d(interfaceC1850d.mo3767c()) * 0.3f, C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.76f, C1509f.m2739d(interfaceC1850d.mo3767c()) * 0.55f, C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.85f);
                path.quadTo(C1509f.m2739d(interfaceC1850d.mo3767c()) * 0.8f, C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.92f, C1509f.m2739d(interfaceC1850d.mo3767c()), C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.83f);
                c1565iM2964d.m2953e(C1509f.m2739d(interfaceC1850d.mo3767c()), C1509f.m2737b(interfaceC1850d.mo3767c()));
                c1565iM2964d.m2951c();
                InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d, AbstractC1570n.m2962b(4278454029L), null, 60);
                break;
        }
        return C2246m.f7694a;
    }
}
