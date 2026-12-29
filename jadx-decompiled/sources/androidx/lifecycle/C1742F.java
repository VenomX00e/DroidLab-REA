package androidx.lifecycle;

import android.os.Handler;
import p013C2.RunnableC0104c;
import p106Y2.C1496k;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: androidx.lifecycle.F */
/* JADX INFO: loaded from: classes.dex */
public final class C1742F implements InterfaceC1783w {

    /* JADX INFO: renamed from: q */
    public static final C1742F f6064q = new C1742F();

    /* JADX INFO: renamed from: i */
    public int f6065i;

    /* JADX INFO: renamed from: j */
    public int f6066j;

    /* JADX INFO: renamed from: m */
    public Handler f6069m;

    /* JADX INFO: renamed from: k */
    public boolean f6067k = true;

    /* JADX INFO: renamed from: l */
    public boolean f6068l = true;

    /* JADX INFO: renamed from: n */
    public final C1785y f6070n = new C1785y(this);

    /* JADX INFO: renamed from: o */
    public final RunnableC0104c f6071o = new RunnableC0104c(22, this);

    /* JADX INFO: renamed from: p */
    public final C1496k f6072p = new C1496k(14, this);

    /* JADX INFO: renamed from: b */
    public final void m3568b() {
        int i4 = this.f6066j + 1;
        this.f6066j = i4;
        if (i4 == 1) {
            if (this.f6067k) {
                this.f6070n.m3602e(EnumC1774n.ON_RESUME);
                this.f6067k = false;
            } else {
                Handler handler = this.f6069m;
                AbstractC3284h.m5895b(handler);
                handler.removeCallbacks(this.f6071o);
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC1783w
    public final AbstractC1776p getLifecycle() {
        return this.f6070n;
    }
}
