package p051K1;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import p022E1.C0407a;
import p027F1.C0461d;
import p041I1.C0841i;
import p046J1.InterfaceC0919a;
import p152i3.C2246m;
import p156j3.C2357t;
import p214w1.ExecutorC3262c;
import p216w3.AbstractC3296t;

/* JADX INFO: renamed from: K1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0971c implements InterfaceC0919a {

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent f3719a;

    /* JADX INFO: renamed from: b */
    public final C0407a f3720b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f3721c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f3722d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f3723e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f3724f = new LinkedHashMap();

    public C0971c(WindowLayoutComponent windowLayoutComponent, C0407a c0407a) {
        this.f3719a = windowLayoutComponent;
        this.f3720b = c0407a;
    }

    @Override // p046J1.InterfaceC0919a
    /* JADX INFO: renamed from: a */
    public final void mo1733a(Context context, ExecutorC3262c executorC3262c, C0841i c0841i) {
        C2246m c2246m;
        LinkedHashMap linkedHashMap = this.f3722d;
        ReentrantLock reentrantLock = this.f3721c;
        reentrantLock.lock();
        try {
            C0974f c0974f = (C0974f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f3723e;
            if (c0974f != null) {
                c0974f.m1772b(c0841i);
                linkedHashMap2.put(c0841i, context);
                c2246m = C2246m.f7694a;
            } else {
                c2246m = null;
            }
            if (c2246m == null) {
                C0974f c0974f2 = new C0974f(context);
                linkedHashMap.put(context, c0974f2);
                linkedHashMap2.put(c0841i, context);
                c0974f2.m1772b(c0841i);
                if (!(context instanceof Activity)) {
                    c0974f2.accept(new WindowLayoutInfo(C2357t.f8136i));
                } else {
                    this.f3724f.put(c0974f2, this.f3720b.m959a(this.f3719a, AbstractC3296t.m5905a(WindowLayoutInfo.class), (Activity) context, new C0970b(1, c0974f2, C0974f.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0, 0)));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p046J1.InterfaceC0919a
    /* JADX INFO: renamed from: b */
    public final void mo1734b(C0841i c0841i) {
        LinkedHashMap linkedHashMap = this.f3722d;
        LinkedHashMap linkedHashMap2 = this.f3723e;
        ReentrantLock reentrantLock = this.f3721c;
        reentrantLock.lock();
        try {
            Context context = (Context) linkedHashMap2.get(c0841i);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            C0974f c0974f = (C0974f) linkedHashMap.get(context);
            if (c0974f == null) {
                reentrantLock.unlock();
                return;
            }
            LinkedHashSet linkedHashSet = c0974f.f3732d;
            ReentrantLock reentrantLock2 = c0974f.f3730b;
            reentrantLock2.lock();
            try {
                linkedHashSet.remove(c0841i);
                reentrantLock2.unlock();
                linkedHashMap2.remove(c0841i);
                if (linkedHashSet.isEmpty()) {
                    linkedHashMap.remove(context);
                    C0461d c0461d = (C0461d) this.f3724f.remove(c0974f);
                    if (c0461d != null) {
                        c0461d.f2179a.invoke(c0461d.f2180b, c0461d.f2181c);
                    }
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock2.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
