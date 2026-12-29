package p229z1;

import android.view.View;
import com.lightsourcelabs.droidlab.R;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: z1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3495g extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C3495g f11817k;

    /* JADX INFO: renamed from: l */
    public static final C3495g f11818l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11819j;

    static {
        int i4 = 1;
        f11817k = new C3495g(i4, 0);
        f11818l = new C3495g(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3495g(int i4, int i5) {
        super(i4);
        this.f11819j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f11819j) {
            case 0:
                View view = (View) obj;
                AbstractC3284h.m5898e(view, "view");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                AbstractC3284h.m5898e(view2, "view");
                Object tag = view2.getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag instanceof InterfaceC3494f) {
                    return (InterfaceC3494f) tag;
                }
                return null;
        }
    }
}
