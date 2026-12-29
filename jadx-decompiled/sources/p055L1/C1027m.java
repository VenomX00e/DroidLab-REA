package p055L1;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import p003A2.C0020c;
import p041I1.C0841i;
import p041I1.C0843k;
import p046J1.InterfaceC0919a;
import p152i3.C2246m;
import p156j3.C2357t;
import p214w1.ExecutorC3262c;

/* JADX INFO: renamed from: L1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1027m implements InterfaceC0919a {

    /* JADX INFO: renamed from: c */
    public static volatile C1027m f3861c;

    /* JADX INFO: renamed from: d */
    public static final ReentrantLock f3862d = new ReentrantLock();

    /* JADX INFO: renamed from: a */
    public final InterfaceC1015a f3863a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f3864b = new CopyOnWriteArrayList();

    public C1027m(C1025k c1025k) {
        this.f3863a = c1025k;
        if (c1025k != null) {
            c1025k.m1893d(new C0020c(10, this));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p046J1.InterfaceC0919a
    /* JADX INFO: renamed from: a */
    public final void mo1733a(Context context, ExecutorC3262c executorC3262c, C0841i c0841i) {
        Object next;
        WindowManager.LayoutParams attributes;
        C2246m c2246m = null;
        iBinder = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        C2357t c2357t = C2357t.f8136i;
        if (activity != null) {
            ReentrantLock reentrantLock = f3862d;
            reentrantLock.lock();
            try {
                InterfaceC1015a interfaceC1015a = this.f3863a;
                if (interfaceC1015a == null) {
                    c0841i.accept(new C0843k(c2357t));
                    reentrantLock.unlock();
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f3864b;
                boolean z4 = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        if (((C1026l) it.next()).f3858a.equals(activity)) {
                            z4 = true;
                            break;
                        }
                    }
                }
                C1026l c1026l = new C1026l(activity, executorC3262c, c0841i);
                copyOnWriteArrayList.add(c1026l);
                if (z4) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!activity.equals(((C1026l) next).f3858a));
                    C1026l c1026l2 = (C1026l) next;
                    C0843k c0843k = c1026l2 != null ? c1026l2.f3860c : null;
                    if (c0843k != null) {
                        c1026l.f3860c = c0843k;
                        c1026l.f3859b.accept(c0843k);
                    }
                } else {
                    C1025k c1025k = (C1025k) interfaceC1015a;
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        c1025k.m1892c(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1024j(c1025k, activity));
                    }
                }
                reentrantLock.unlock();
                c2246m = C2246m.f7694a;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        if (c2246m == null) {
            c0841i.accept(new C0843k(c2357t));
        }
    }

    @Override // p046J1.InterfaceC0919a
    /* JADX INFO: renamed from: b */
    public final void mo1734b(C0841i c0841i) {
        synchronized (f3862d) {
            try {
                if (this.f3863a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (C1026l c1026l : this.f3864b) {
                    if (c1026l.f3859b == c0841i) {
                        arrayList.add(c1026l);
                    }
                }
                this.f3864b.removeAll(arrayList);
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    Activity activity = ((C1026l) obj).f3858a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f3864b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((C1026l) it.next()).f3858a.equals(activity)) {
                                }
                            }
                        }
                    }
                    InterfaceC1015a interfaceC1015a = this.f3863a;
                    if (interfaceC1015a != null) {
                        ((C1025k) interfaceC1015a).m1891b(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
