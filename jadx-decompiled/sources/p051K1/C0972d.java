package p051K1;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import p041I1.C0841i;
import p046J1.InterfaceC0919a;
import p152i3.C2246m;
import p214w1.ExecutorC3262c;

/* JADX INFO: renamed from: K1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0972d implements InterfaceC0919a {

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent f3725a;

    /* JADX INFO: renamed from: b */
    public final ReentrantLock f3726b = new ReentrantLock();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f3727c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f3728d = new LinkedHashMap();

    public C0972d(WindowLayoutComponent windowLayoutComponent) {
        this.f3725a = windowLayoutComponent;
    }

    @Override // p046J1.InterfaceC0919a
    /* JADX INFO: renamed from: a */
    public final void mo1733a(Context context, ExecutorC3262c executorC3262c, C0841i c0841i) {
        C2246m c2246m;
        LinkedHashMap linkedHashMap = this.f3727c;
        ReentrantLock reentrantLock = this.f3726b;
        reentrantLock.lock();
        try {
            C0974f c0974f = (C0974f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f3728d;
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
                this.f3725a.addWindowLayoutInfoListener(context, c0974f2);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p046J1.InterfaceC0919a
    /* JADX INFO: renamed from: b */
    public final void mo1734b(C0841i c0841i) {
        LinkedHashMap linkedHashMap = this.f3727c;
        LinkedHashMap linkedHashMap2 = this.f3728d;
        ReentrantLock reentrantLock = this.f3726b;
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
                    this.f3725a.removeWindowLayoutInfoListener(c0974f);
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
