package p187q1;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p013C2.RunnableC0136w;
import p072P0.C1204G;
import p072P0.C1208d;
import p108Z0.InterfaceC1510a;
import p110Z2.C1522a;
import p155j2.C2316a;
import p159k1.C2412i;

/* JADX INFO: renamed from: q1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2815l {

    /* JADX INFO: renamed from: a */
    public final ArrayList f9606a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final C1522a f9607b = new C1522a(22);

    /* JADX INFO: renamed from: c */
    public ArrayList f9608c;

    /* JADX INFO: renamed from: d */
    public C2804a f9609d;

    /* JADX INFO: renamed from: e */
    public final AtomicInteger f9610e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f9611f;

    /* JADX INFO: renamed from: g */
    public final int f9612g;

    /* JADX INFO: renamed from: h */
    public final C2316a f9613h;

    public C2815l() {
        new ArrayList();
        this.f9609d = null;
        new C2812i(this);
        this.f9610e = new AtomicInteger();
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        this.f9611f = new ArrayList();
        new C2316a(this);
        new CopyOnWriteArrayList();
        final int i4 = 0;
        new InterfaceC1510a(this) { // from class: q1.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2815l f9603b;

            {
                this.f9603b = this;
            }

            @Override // p108Z0.InterfaceC1510a
            public final void accept(Object obj) {
                switch (i4) {
                    case 0:
                        this.f9603b.m5438a(false);
                        break;
                    case 1:
                        if (((Integer) obj).intValue() == 80) {
                            this.f9603b.m5440c(false);
                        }
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        boolean z4 = ((C1208d) obj).f4462a;
                        this.f9603b.m5441d(false);
                        break;
                    default:
                        boolean z5 = ((C1204G) obj).f4461a;
                        this.f9603b.m5444g(false);
                        break;
                }
            }
        };
        final int i5 = 1;
        new InterfaceC1510a(this) { // from class: q1.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2815l f9603b;

            {
                this.f9603b = this;
            }

            @Override // p108Z0.InterfaceC1510a
            public final void accept(Object obj) {
                switch (i5) {
                    case 0:
                        this.f9603b.m5438a(false);
                        break;
                    case 1:
                        if (((Integer) obj).intValue() == 80) {
                            this.f9603b.m5440c(false);
                        }
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        boolean z4 = ((C1208d) obj).f4462a;
                        this.f9603b.m5441d(false);
                        break;
                    default:
                        boolean z5 = ((C1204G) obj).f4461a;
                        this.f9603b.m5444g(false);
                        break;
                }
            }
        };
        final int i6 = 2;
        new InterfaceC1510a(this) { // from class: q1.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2815l f9603b;

            {
                this.f9603b = this;
            }

            @Override // p108Z0.InterfaceC1510a
            public final void accept(Object obj) {
                switch (i6) {
                    case 0:
                        this.f9603b.m5438a(false);
                        break;
                    case 1:
                        if (((Integer) obj).intValue() == 80) {
                            this.f9603b.m5440c(false);
                        }
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        boolean z4 = ((C1208d) obj).f4462a;
                        this.f9603b.m5441d(false);
                        break;
                    default:
                        boolean z5 = ((C1204G) obj).f4461a;
                        this.f9603b.m5444g(false);
                        break;
                }
            }
        };
        final int i7 = 3;
        new InterfaceC1510a(this) { // from class: q1.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2815l f9603b;

            {
                this.f9603b = this;
            }

            @Override // p108Z0.InterfaceC1510a
            public final void accept(Object obj) {
                switch (i7) {
                    case 0:
                        this.f9603b.m5438a(false);
                        break;
                    case 1:
                        if (((Integer) obj).intValue() == 80) {
                            this.f9603b.m5440c(false);
                        }
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        boolean z4 = ((C1208d) obj).f4462a;
                        this.f9603b.m5441d(false);
                        break;
                    default:
                        boolean z5 = ((C1204G) obj).f4461a;
                        this.f9603b.m5444g(false);
                        break;
                }
            }
        };
        this.f9612g = -1;
        this.f9613h = new C2316a(9);
        new ArrayDeque();
        new RunnableC0136w(15, this);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m5436j(int i4) {
        return Log.isLoggable("FragmentManager", i4);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m5437k(DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g) {
        return dialogInterfaceOnCancelListenerC2810g == null || dialogInterfaceOnCancelListenerC2810g.f9590l;
    }

    /* JADX INFO: renamed from: a */
    public final void m5438a(boolean z4) {
        for (DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g : this.f9607b.m2749D()) {
            if (dialogInterfaceOnCancelListenerC2810g != null && z4) {
                dialogInterfaceOnCancelListenerC2810g.f9589k.m5438a(true);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5439b() {
        if (this.f9612g < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z4 = false;
        for (DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g : this.f9607b.m2749D()) {
            if (dialogInterfaceOnCancelListenerC2810g != null && m5437k(dialogInterfaceOnCancelListenerC2810g) && dialogInterfaceOnCancelListenerC2810g.f9589k.m5439b()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(dialogInterfaceOnCancelListenerC2810g);
                z4 = true;
            }
        }
        if (this.f9608c != null) {
            for (int i4 = 0; i4 < this.f9608c.size(); i4++) {
                DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g2 = (DialogInterfaceOnCancelListenerC2810g) this.f9608c.get(i4);
                if (arrayList == null || !arrayList.contains(dialogInterfaceOnCancelListenerC2810g2)) {
                    dialogInterfaceOnCancelListenerC2810g2.getClass();
                }
            }
        }
        this.f9608c = arrayList;
        return z4;
    }

    /* JADX INFO: renamed from: c */
    public final void m5440c(boolean z4) {
        for (DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g : this.f9607b.m2749D()) {
            if (dialogInterfaceOnCancelListenerC2810g != null && z4) {
                dialogInterfaceOnCancelListenerC2810g.f9589k.m5440c(true);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5441d(boolean z4) {
        for (DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g : this.f9607b.m2749D()) {
            if (dialogInterfaceOnCancelListenerC2810g != null && z4) {
                dialogInterfaceOnCancelListenerC2810g.f9589k.m5441d(true);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5442e() {
        if (this.f9612g < 1) {
            return false;
        }
        for (DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g : this.f9607b.m2749D()) {
            if (dialogInterfaceOnCancelListenerC2810g != null && dialogInterfaceOnCancelListenerC2810g.f9589k.m5442e()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m5443f() {
        if (this.f9612g < 1) {
            return;
        }
        for (DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g : this.f9607b.m2749D()) {
            if (dialogInterfaceOnCancelListenerC2810g != null) {
                dialogInterfaceOnCancelListenerC2810g.f9589k.m5443f();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5444g(boolean z4) {
        for (DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g : this.f9607b.m2749D()) {
            if (dialogInterfaceOnCancelListenerC2810g != null && z4) {
                dialogInterfaceOnCancelListenerC2810g.f9589k.m5444g(true);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m5445h() {
        boolean z4 = false;
        if (this.f9612g < 1) {
            return false;
        }
        for (DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g : this.f9607b.m2749D()) {
            if (dialogInterfaceOnCancelListenerC2810g != null && m5437k(dialogInterfaceOnCancelListenerC2810g) && dialogInterfaceOnCancelListenerC2810g.f9589k.m5445h()) {
                z4 = true;
            }
        }
        return z4;
    }

    /* JADX INFO: renamed from: i */
    public final void m5446i() {
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        sb.append("null");
        sb.append("}}");
        return sb.toString();
    }
}
