package androidx.lifecycle;

import android.view.View;
import com.lightsourcelabs.droidlab.R;
import p159k1.C2412i;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: androidx.lifecycle.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C1760Y extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C1760Y f6106k;

    /* JADX INFO: renamed from: l */
    public static final C1760Y f6107l;

    /* JADX INFO: renamed from: m */
    public static final C1760Y f6108m;

    /* JADX INFO: renamed from: n */
    public static final C1760Y f6109n;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f6110j;

    static {
        int i4 = 1;
        f6106k = new C1760Y(i4, 0);
        f6107l = new C1760Y(i4, 1);
        f6108m = new C1760Y(i4, 2);
        f6109n = new C1760Y(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1760Y(int i4, int i5) {
        super(i4);
        this.f6110j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f6110j) {
            case 0:
                View view = (View) obj;
                AbstractC3284h.m5898e(view, "currentView");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 1:
                View view2 = (View) obj;
                AbstractC3284h.m5898e(view2, "viewParent");
                Object tag = view2.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof InterfaceC1783w) {
                    return (InterfaceC1783w) tag;
                }
                return null;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                View view3 = (View) obj;
                AbstractC3284h.m5898e(view3, "view");
                Object parent2 = view3.getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            default:
                View view4 = (View) obj;
                AbstractC3284h.m5898e(view4, "view");
                Object tag2 = view4.getTag(R.id.view_tree_view_model_store_owner);
                if (tag2 instanceof InterfaceC1759X) {
                    return (InterfaceC1759X) tag2;
                }
                return null;
        }
    }
}
