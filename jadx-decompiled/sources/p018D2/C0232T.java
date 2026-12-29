package p018D2;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import p127d0.C2014m;
import p159k1.C2412i;
import p191r0.C2898D0;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.T */
/* JADX INFO: loaded from: classes.dex */
public final class C0232T extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f871a;

    public /* synthetic */ C0232T(int i4) {
        this.f871a = i4;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.f871a) {
            case 0:
                AbstractC3284h.m5898e(view, "view");
                AbstractC3284h.m5898e(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getWidth() / 2.0f);
                break;
            case 1:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if ((view instanceof C2014m) && (outline2 = ((C2014m) view).f7002m) != null) {
                    outline.set(outline2);
                    break;
                }
                break;
            default:
                AbstractC3284h.m5896c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
                Outline outlineM5647b = ((C2898D0) view).f9930m.m5647b();
                AbstractC3284h.m5895b(outlineM5647b);
                outline.set(outlineM5647b);
                break;
        }
    }
}
