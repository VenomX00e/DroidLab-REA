package p191r0;

import android.view.ViewParent;

/* JADX INFO: renamed from: r0.W0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2935W0 {

    /* JADX INFO: renamed from: a */
    public static final C2935W0 f10051a = new C2935W0();

    /* JADX INFO: renamed from: a */
    public final void m5586a(C2974r c2974r) {
        ViewParent parent = c2974r.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(c2974r, c2974r);
        }
    }
}
