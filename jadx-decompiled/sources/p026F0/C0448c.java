package p026F0;

import android.graphics.Typeface;
import p008B2.C0039g;
import p011C0.AbstractC0070q;
import p011C0.C0059f;
import p011C0.C0063j;
import p011C0.C0064k;
import p011C0.C0065l;
import p011C0.C0073t;
import p211v3.InterfaceC3208g;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: F0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0448c extends AbstractC3285i implements InterfaceC3208g {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0449d f2141j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0448c(C0449d c0449d) {
        super(4);
        this.f2141j = c0449d;
    }

    @Override // p211v3.InterfaceC3208g
    /* JADX INFO: renamed from: j */
    public final Object mo1040j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i4 = ((C0063j) obj3).f174a;
        int i5 = ((C0064k) obj4).f175a;
        C0449d c0449d = this.f2141j;
        C0073t c0073tM141b = ((C0059f) c0449d.f2146m).m141b((AbstractC0070q) obj, (C0065l) obj2, i4, i5);
        if (c0073tM141b instanceof C0073t) {
            Object obj5 = c0073tM141b.f202i;
            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) obj5;
        }
        C0039g c0039g = new C0039g(c0073tM141b, c0449d.f2151r);
        c0449d.f2151r = c0039g;
        Object obj6 = c0039g.f100l;
        AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj6;
    }
}
