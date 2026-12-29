package p157k;

import android.widget.PopupWindow;

/* JADX INFO: renamed from: k.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2374l implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2375m f8244i;

    public C2374l(C2375m c2375m) {
        this.f8244i = c2375m;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f8244i.mo4696c();
    }
}
