package p018D2;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.a3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0264a3 extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1040a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f1041b;

    public /* synthetic */ C0264a3(float f, int i4) {
        this.f1040a = i4;
        this.f1041b = f;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f1040a) {
            case 0:
                AbstractC3284h.m5898e(view, "view");
                AbstractC3284h.m5898e(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f1041b);
                break;
            default:
                AbstractC3284h.m5898e(view, "view");
                AbstractC3284h.m5898e(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f1041b);
                break;
        }
    }
}
