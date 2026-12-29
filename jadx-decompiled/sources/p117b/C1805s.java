package p117b;

import android.os.Build;
import android.util.Log;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ListIterator;
import p156j3.C2347j;
import p187q1.C2804a;
import p187q1.C2812i;
import p187q1.C2815l;

/* JADX INFO: renamed from: b.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1805s {

    /* JADX INFO: renamed from: a */
    public final Runnable f6311a;

    /* JADX INFO: renamed from: b */
    public final C2347j f6312b = new C2347j();

    /* JADX INFO: renamed from: c */
    public C2812i f6313c;

    /* JADX INFO: renamed from: d */
    public final OnBackInvokedCallback f6314d;

    /* JADX INFO: renamed from: e */
    public OnBackInvokedDispatcher f6315e;

    /* JADX INFO: renamed from: f */
    public boolean f6316f;

    public C1805s(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallbackM3682a;
        this.f6311a = runnable;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            if (i4 >= 34) {
                onBackInvokedCallbackM3682a = C1804r.f6310a.m3685a(new C1800n(this, 0), new C1800n(this, 1), new C1801o(this, 0), new C1801o(this, 1));
            } else {
                onBackInvokedCallbackM3682a = C1802p.f6305a.m3682a(new C1801o(this, 2));
            }
            this.f6314d = onBackInvokedCallbackM3682a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3686a() {
        Object objPrevious;
        C2812i c2812i = this.f6313c;
        if (c2812i == null) {
            C2347j c2347j = this.f6312b;
            ListIterator listIterator = c2347j.listIterator(c2347j.mo1846b());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((C2812i) objPrevious).f9604a);
            c2812i = (C2812i) objPrevious;
        }
        this.f6313c = null;
        if (c2812i != null) {
            C2815l c2815l = c2812i.f9605b;
            if (C2815l.m5436j(3)) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + c2815l);
            }
            C2804a c2804a = c2815l.f9609d;
            if (c2804a == null) {
                c2815l.f9609d = null;
                return;
            }
            c2804a.f9576c = false;
            c2804a.m5432a(false);
            c2815l.m5446i();
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3687b() {
        Object objPrevious;
        C2812i c2812i = this.f6313c;
        if (c2812i == null) {
            C2347j c2347j = this.f6312b;
            ListIterator listIterator = c2347j.listIterator(c2347j.mo1846b());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((C2812i) objPrevious).f9604a);
            c2812i = (C2812i) objPrevious;
        }
        this.f6313c = null;
        if (c2812i == null) {
            this.f6311a.run();
            return;
        }
        C2815l c2815l = c2812i.f9605b;
        if (C2815l.m5436j(3)) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + c2815l);
        }
        c2815l.m5446i();
        throw null;
    }
}
