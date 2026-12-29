package p051K1;

import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import p041I1.C0841i;
import p041I1.C0843k;
import p108Z0.InterfaceC1510a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: K1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0974f implements InterfaceC1510a, Consumer {

    /* JADX INFO: renamed from: a */
    public final Context f3729a;

    /* JADX INFO: renamed from: c */
    public C0843k f3731c;

    /* JADX INFO: renamed from: b */
    public final ReentrantLock f3730b = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f3732d = new LinkedHashSet();

    public C0974f(Context context) {
        this.f3729a = context;
    }

    @Override // p108Z0.InterfaceC1510a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo windowLayoutInfo) {
        AbstractC3284h.m5898e(windowLayoutInfo, "value");
        ReentrantLock reentrantLock = this.f3730b;
        reentrantLock.lock();
        try {
            this.f3731c = AbstractC0973e.m1770c(this.f3729a, windowLayoutInfo);
            Iterator it = this.f3732d.iterator();
            while (it.hasNext()) {
                ((InterfaceC1510a) it.next()).accept(this.f3731c);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1772b(C0841i c0841i) {
        ReentrantLock reentrantLock = this.f3730b;
        reentrantLock.lock();
        try {
            C0843k c0843k = this.f3731c;
            if (c0843k != null) {
                c0841i.accept(c0843k);
            }
            this.f3732d.add(c0841i);
        } finally {
            reentrantLock.unlock();
        }
    }
}
