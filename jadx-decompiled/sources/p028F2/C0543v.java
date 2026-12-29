package p028F2;

import p112a0.C1549H;
import p152i3.C2246m;
import p190r.C2852c;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.v */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0543v implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2477i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2852c f2478j;

    public /* synthetic */ C0543v(C2852c c2852c, int i4) {
        this.f2477i = i4;
        this.f2478j = c2852c;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C1549H c1549h = (C1549H) obj;
        switch (this.f2477i) {
            case 0:
                AbstractC3284h.m5898e(c1549h, "$this$graphicsLayer");
                c1549h.m2860e(((Number) this.f2478j.m5469c()).floatValue());
                c1549h.m2859d(c1549h.f5352u.mo1705a() * 16.0f);
                break;
            default:
                AbstractC3284h.m5898e(c1549h, "$this$graphicsLayer");
                c1549h.m2860e(((Number) this.f2478j.m5469c()).floatValue());
                c1549h.m2859d(c1549h.f5352u.mo1705a() * 16.0f);
                break;
        }
        return C2246m.f7694a;
    }
}
