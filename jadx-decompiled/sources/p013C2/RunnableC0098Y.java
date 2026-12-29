package p013C2;

import android.view.KeyEvent;
import com.lightsourcelabs.droidlab.MainActivity;
import p018D2.C0248X;
import p110Z2.C1530i;
import p152i3.C2239f;
import p156j3.AbstractC2360w;

/* JADX INFO: renamed from: C2.Y */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0098Y implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f282i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f283j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f284k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ KeyEvent.Callback f285l;

    public /* synthetic */ RunnableC0098Y(KeyEvent.Callback callback, int i4, int i5, int i6) {
        this.f282i = i6;
        this.f285l = callback;
        this.f283j = i4;
        this.f284k = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f282i) {
            case 0:
                C1530i c1530i = ((MainActivity) this.f285l).f6858w;
                if (c1530i != null) {
                    c1530i.m2770a("onWidgetPinned", AbstractC2360w.m4614m(new C2239f("oldWidgetId", Integer.valueOf(this.f283j)), new C2239f("newWidgetId", Integer.valueOf(this.f284k))), null);
                }
                break;
            default:
                C0248X c0248x = (C0248X) this.f285l;
                if (c0248x != null) {
                    c0248x.scrollTo(this.f283j * this.f284k, 0);
                }
                break;
        }
    }
}
