package p029F3;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: F3.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0585d0 implements InterfaceC0571T {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2552j = AtomicIntegerFieldUpdater.newUpdater(C0585d0.class, "_isCompleting$volatile");

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2553k = AtomicReferenceFieldUpdater.newUpdater(C0585d0.class, Object.class, "_rootCause$volatile");

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2554l = AtomicReferenceFieldUpdater.newUpdater(C0585d0.class, Object.class, "_exceptionsHolder$volatile");
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    /* JADX INFO: renamed from: i */
    public final C0591g0 f2555i;

    public C0585d0(C0591g0 c0591g0, Throwable th) {
        this.f2555i = c0591g0;
        this._rootCause$volatile = th;
    }

    /* JADX INFO: renamed from: a */
    public final void m1131a(Throwable th) {
        Throwable thM1132c = m1132c();
        if (thM1132c == null) {
            f2553k.set(this, th);
            return;
        }
        if (th == thM1132c) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2554l;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            atomicReferenceFieldUpdater.set(this, th);
            return;
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
                return;
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
        if (th == obj) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(th);
        atomicReferenceFieldUpdater.set(this, arrayList);
    }

    @Override // p029F3.InterfaceC0571T
    /* JADX INFO: renamed from: b */
    public final boolean mo1095b() {
        return m1132c() == null;
    }

    /* JADX INFO: renamed from: c */
    public final Throwable m1132c() {
        return (Throwable) f2553k.get(this);
    }

    @Override // p029F3.InterfaceC0571T
    /* JADX INFO: renamed from: d */
    public final C0591g0 mo1096d() {
        return this.f2555i;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1133e() {
        return m1132c() != null;
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList m1134f(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2554l;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else {
            if (!(obj instanceof ArrayList)) {
                throw new IllegalStateException(("State is " + obj).toString());
            }
            arrayList = (ArrayList) obj;
        }
        Throwable thM1132c = m1132c();
        if (thM1132c != null) {
            arrayList.add(0, thM1132c);
        }
        if (th != null && !th.equals(thM1132c)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, AbstractC0624y.f2607h);
        return arrayList;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finishing[cancelling=");
        sb.append(m1133e());
        sb.append(", completing=");
        sb.append(f2552j.get(this) != 0);
        sb.append(", rootCause=");
        sb.append(m1132c());
        sb.append(", exceptions=");
        sb.append(f2554l.get(this));
        sb.append(", list=");
        sb.append(this.f2555i);
        sb.append(']');
        return sb.toString();
    }
}
