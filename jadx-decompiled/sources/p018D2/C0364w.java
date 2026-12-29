package p018D2;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import p159k1.C2412i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.w */
/* JADX INFO: loaded from: classes.dex */
public final class C0364w extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1824a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1825b;

    public /* synthetic */ C0364w(int i4, Object obj) {
        this.f1824a = i4;
        this.f1825b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i4 = this.f1824a;
        Object obj = this.f1825b;
        switch (i4) {
            case 0:
                AbstractC3284h.m5898e(view, "view");
                AbstractC3284h.m5898e(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((C0376z) obj).m873d(28.0f));
                break;
            case 1:
                AbstractC3284h.m5898e(view, "view");
                AbstractC3284h.m5898e(outline, "outline");
                int width = view.getWidth();
                int height = view.getHeight();
                int i5 = C0205M.f657a;
                outline.setRoundRect(0, 0, width, height, C0205M.m509c((Context) obj, 7.0f));
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC3284h.m5898e(view, "view");
                AbstractC3284h.m5898e(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((C0236U) obj).m580a(28.0f));
                break;
            default:
                AbstractC3284h.m5898e(view, "view");
                AbstractC3284h.m5898e(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((C0246W1) obj).m599d(6.0f));
                break;
        }
    }
}
