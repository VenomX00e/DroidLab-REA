package p117b;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.C1753Q;
import p013C2.RunnableC0095V;
import p152i3.C2246m;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: b.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1797k extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f6277j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ AbstractActivityC1798l f6278k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1797k(AbstractActivityC1798l abstractActivityC1798l, int i4) {
        super(0);
        this.f6277j = i4;
        this.f6278k = abstractActivityC1798l;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f6277j) {
            case 0:
                AbstractActivityC1798l abstractActivityC1798l = this.f6278k;
                return new C1753Q(abstractActivityC1798l.getApplication(), abstractActivityC1798l, abstractActivityC1798l.getIntent() != null ? abstractActivityC1798l.getIntent().getExtras() : null);
            case 1:
                this.f6278k.reportFullyDrawn();
                return C2246m.f7694a;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractActivityC1798l abstractActivityC1798l2 = this.f6278k;
                return new C1799m(abstractActivityC1798l2.f6285n, new C1797k(abstractActivityC1798l2, 1));
            default:
                AbstractActivityC1798l abstractActivityC1798l3 = this.f6278k;
                C1805s c1805s = new C1805s(new RunnableC1789c(abstractActivityC1798l3, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
                        abstractActivityC1798l3.f6280i.mo3597a(new C1792f(c1805s, abstractActivityC1798l3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new RunnableC0095V(abstractActivityC1798l3, 27, c1805s));
                    }
                }
                return c1805s;
        }
    }
}
