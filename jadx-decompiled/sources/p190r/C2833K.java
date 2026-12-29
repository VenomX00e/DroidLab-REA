package p190r;

import android.content.Context;
import p035H.InterfaceC0673K;
import p159k1.C2412i;
import p191r0.ComponentCallbacks2C2911K;
import p191r0.ComponentCallbacks2C2913L;
import p217x.C3303E;

/* JADX INFO: renamed from: r.K */
/* JADX INFO: loaded from: classes.dex */
public final class C2833K implements InterfaceC0673K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9662a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9663b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9664c;

    public /* synthetic */ C2833K(Object obj, int i4, Object obj2) {
        this.f9662a = i4;
        this.f9663b = obj;
        this.f9664c = obj2;
    }

    @Override // p035H.InterfaceC0673K
    /* JADX INFO: renamed from: a */
    public final void mo1308a() {
        switch (this.f9662a) {
            case 0:
                C2831I c2831i = (C2831I) this.f9663b;
                c2831i.f9654a.m1686n((C2827E) this.f9664c);
                break;
            case 1:
                C2861g0 c2861g0 = (C2861g0) this.f9663b;
                c2861g0.f9790j.remove((C2861g0) this.f9664c);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C2861g0 c2861g1 = (C2861g0) this.f9663b;
                C2846Y c2846y = (C2846Y) ((C2847Z) this.f9664c).f9718b.getValue();
                if (c2846y != null) {
                    c2861g1.f9789i.remove(c2846y.f9713i);
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ((Context) this.f9663b).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C2911K) this.f9664c);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                ((Context) this.f9663b).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C2913L) this.f9664c);
                break;
            default:
                ((C3303E) this.f9663b).f11180c.add(this.f9664c);
                break;
        }
    }
}
