package p222y;

import java.util.List;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: y.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3358c extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C3358c f11334k;

    /* JADX INFO: renamed from: l */
    public static final C3358c f11335l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11336j;

    static {
        int i4 = 1;
        f11334k = new C3358c(i4, 0);
        f11335l = new C3358c(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3358c(int i4, int i5) {
        super(i4);
        this.f11336j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f11336j) {
            case 0:
                List list = (List) obj;
                Object obj2 = list.get(0);
                AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new C3359d(iIntValue, ((Float) obj3).floatValue(), new C3357b(0, list));
            default:
                return C2246m.f7694a;
        }
    }
}
