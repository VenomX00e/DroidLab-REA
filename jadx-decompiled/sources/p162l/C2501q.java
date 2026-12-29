package p162l;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import p013C2.RunnableC0083I;
import p013C2.RunnableC0131r;
import p023E2.C0417j;
import p190r.AbstractC2882r;
import p190r.C2825C;
import p190r.InterfaceC2823A;
import p190r.InterfaceC2877o0;
import p190r.InterfaceC2888x;

/* JADX INFO: renamed from: l.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2501q implements InterfaceC2877o0 {

    /* JADX INFO: renamed from: i */
    public final int f8668i;

    /* JADX INFO: renamed from: j */
    public final int f8669j;

    /* JADX INFO: renamed from: k */
    public final Object f8670k;

    public C2501q(C2503r c2503r, int i4, int i5) {
        this.f8670k = new WeakReference(c2503r);
        this.f8668i = i4;
        this.f8669j = i5;
    }

    /* JADX INFO: renamed from: b */
    public void m4847b(int i4) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0083I(this, i4));
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: c */
    public AbstractC2882r mo972c(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return ((C0417j) this.f8670k).mo972c(j4, abstractC2882r, abstractC2882r2, abstractC2882r3);
    }

    /* JADX INFO: renamed from: d */
    public void m4848d(Typeface typeface) {
        int i4;
        WeakReference weakReference = (WeakReference) this.f8670k;
        C2503r c2503r = (C2503r) weakReference.get();
        if (c2503r == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 28 && (i4 = this.f8668i) != -1) {
            typeface = Typeface.create(typeface, i4, (this.f8669j & 2) != 0);
        }
        c2503r.f8672a.post(new RunnableC0131r(weakReference, 22, typeface));
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: e */
    public AbstractC2882r mo974e(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return ((C0417j) this.f8670k).mo974e(j4, abstractC2882r, abstractC2882r2, abstractC2882r3);
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: g */
    public long mo975g(AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return ((long) (this.f8669j + this.f8668i)) * 1000000;
    }

    public C2501q(int i4, int i5, InterfaceC2888x interfaceC2888x) {
        this.f8668i = i4;
        this.f8669j = i5;
        this.f8670k = new C0417j((InterfaceC2823A) new C2825C(i4, i5, interfaceC2888x));
    }
}
