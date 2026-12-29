package p191r0;

import android.graphics.Matrix;
import android.view.View;
import p035H.C0741q;
import p152i3.C2246m;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: r0.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C2938Y extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public static final C2938Y f10053k;

    /* JADX INFO: renamed from: l */
    public static final C2938Y f10054l;

    /* JADX INFO: renamed from: m */
    public static final C2938Y f10055m;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10056j;

    static {
        int i4 = 2;
        f10053k = new C2938Y(i4, 0);
        f10054l = new C2938Y(i4, 1);
        f10055m = new C2938Y(i4, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2938Y(int i4, int i5) {
        super(i4);
        this.f10056j = i5;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f10056j) {
            case 0:
                C0741q c0741q = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q.m1429A()) {
                    c0741q.m1442O();
                }
                break;
            case 1:
                ((InterfaceC2945c0) obj).mo5608H((Matrix) obj2);
                break;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                break;
        }
        return C2246m.f7694a;
    }
}
