package p018D2;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import p023E2.C0419l;
import p023E2.RunnableC0418k;

/* JADX INFO: renamed from: D2.z1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0378z1 implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1890a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1891b;

    public /* synthetic */ C0378z1(int i4, Object obj) {
        this.f1890a = i4;
        this.f1891b = obj;
    }

    /* JADX INFO: renamed from: a */
    private final void m890a(int i4) {
    }

    /* JADX INFO: renamed from: b */
    private final void m891b(int i4) {
    }

    /* JADX INFO: renamed from: c */
    private final void m892c(int i4) {
    }

    /* JADX INFO: renamed from: d */
    private final void m893d(int i4) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i4) {
        int i5 = this.f1890a;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i4) {
        switch (this.f1890a) {
            case 0:
                C0171D1 c0171d1 = (C0171D1) this.f1891b;
                Handler handler = c0171d1.f474f;
                if (i4 == 0) {
                    handler.post(new RunnableC0374y1(c0171d1, 0));
                    handler.postDelayed(new RunnableC0374y1(c0171d1, 1), 150L);
                    handler.postDelayed(new RunnableC0374y1(c0171d1, 2), 350L);
                }
                break;
            default:
                if (i4 == 0) {
                    C0419l c0419l = (C0419l) this.f1891b;
                    c0419l.f2054f.post(new RunnableC0418k(c0419l, 1));
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i4) {
        int i5 = this.f1890a;
    }
}
