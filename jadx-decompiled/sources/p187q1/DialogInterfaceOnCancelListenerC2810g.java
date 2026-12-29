package p187q1;

import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.util.Log;
import android.view.ContextMenu;
import android.view.View;
import androidx.lifecycle.AbstractC1750N;
import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.C1738B;
import androidx.lifecycle.C1758W;
import androidx.lifecycle.C1785y;
import androidx.lifecycle.EnumC1775o;
import androidx.lifecycle.InterfaceC1759X;
import androidx.lifecycle.InterfaceC1770j;
import androidx.lifecycle.InterfaceC1783w;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p072P0.AbstractC1223s;
import p103Y.C1476r;
import p106Y2.AbstractC1489d;
import p162l.C2488j0;
import p229z1.C3493e;
import p229z1.InterfaceC3494f;

/* JADX INFO: renamed from: q1.g */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC2810g implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC1783w, InterfaceC1759X, InterfaceC1770j, InterfaceC3494f {

    /* JADX INFO: renamed from: x */
    public static final Object f9586x = new Object();

    /* JADX INFO: renamed from: i */
    public final int f9587i = -1;

    /* JADX INFO: renamed from: j */
    public final String f9588j = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: k */
    public final C2815l f9589k = new C2815l();

    /* JADX INFO: renamed from: l */
    public final boolean f9590l = true;

    /* JADX INFO: renamed from: m */
    public C2488j0 f9591m;

    /* JADX INFO: renamed from: n */
    public final EnumC1775o f9592n;

    /* JADX INFO: renamed from: o */
    public C1785y f9593o;

    /* JADX INFO: renamed from: p */
    public C1476r f9594p;

    /* JADX INFO: renamed from: q */
    public final ArrayList f9595q;

    /* JADX INFO: renamed from: r */
    public final C2809f f9596r;

    /* JADX INFO: renamed from: s */
    public final DialogInterfaceOnDismissListenerC2808e f9597s;

    /* JADX INFO: renamed from: t */
    public final boolean f9598t;

    /* JADX INFO: renamed from: u */
    public int f9599u;

    /* JADX INFO: renamed from: v */
    public boolean f9600v;

    /* JADX INFO: renamed from: w */
    public boolean f9601w;

    public DialogInterfaceOnCancelListenerC2810g() {
        new RunnableC2806c(this, 1);
        this.f9592n = EnumC1775o.f6127m;
        new C1738B();
        new AtomicInteger();
        this.f9595q = new ArrayList();
        this.f9596r = new C2809f(this);
        this.f9593o = new C1785y(this);
        this.f9594p = new C1476r(this);
        ArrayList arrayList = this.f9595q;
        C2809f c2809f = this.f9596r;
        if (!arrayList.contains(c2809f)) {
            if (this.f9587i >= 0) {
                DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g = c2809f.f9585a;
                dialogInterfaceOnCancelListenerC2810g.f9594p.m2608d();
                AbstractC1750N.m3579d(dialogInterfaceOnCancelListenerC2810g);
                dialogInterfaceOnCancelListenerC2810g.f9594p.m2609e(null);
            } else {
                arrayList.add(c2809f);
            }
        }
        new RunnableC2806c(this, 0);
        new DialogInterfaceOnCancelListenerC2807d(this);
        this.f9597s = new DialogInterfaceOnDismissListenerC2808e(this);
        this.f9598t = true;
        this.f9599u = -1;
        new C2809f(this);
    }

    @Override // androidx.lifecycle.InterfaceC1770j
    /* JADX INFO: renamed from: b */
    public final AbstractC1223s mo3595b() {
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    /* JADX INFO: renamed from: c */
    public final C2815l m5434c() {
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    /* JADX INFO: renamed from: d */
    public final View m5435d() {
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    @Override // androidx.lifecycle.InterfaceC1783w
    public final AbstractC1776p getLifecycle() {
        return this.f9593o;
    }

    @Override // p229z1.InterfaceC3494f
    public final C3493e getSavedStateRegistry() {
        return (C3493e) this.f9594p.f5153c;
    }

    @Override // androidx.lifecycle.InterfaceC1759X
    public final C1758W getViewModelStore() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.f9600v) {
            return;
        }
        if (C2815l.m5436j(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.f9601w) {
            return;
        }
        this.f9601w = true;
        this.f9600v = true;
        if (this.f9599u >= 0) {
            C2815l c2815lM5434c = m5434c();
            int i4 = this.f9599u;
            if (i4 < 0) {
                throw new IllegalArgumentException(AbstractC1489d.m2665o(i4, "Bad id: "));
            }
            synchronized (c2815lM5434c.f9606a) {
            }
            this.f9599u = -1;
            return;
        }
        C2804a c2804a = new C2804a(m5434c());
        C2817n c2817n = new C2817n();
        c2817n.f9614a = 3;
        c2817n.f9615b = this;
        c2804a.f9574a.add(c2817n);
        c2817n.f9616c = 0;
        c2817n.f9617d = 0;
        c2817n.f9618e = 0;
        c2817n.f9619f = 0;
        c2804a.m5432a(true);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f9588j);
        sb.append(")");
        return sb.toString();
    }
}
