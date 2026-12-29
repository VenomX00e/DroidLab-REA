package p162l;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import p157k.MenuItemC2372j;

/* JADX INFO: renamed from: l.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2490k0 implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8633i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f8634j;

    public ViewOnClickListenerC2490k0(C2500p0 c2500p0) {
        this.f8634j = c2500p0;
        c2500p0.f8655a.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f8633i) {
            case 0:
                C2492l0 c2492l0 = ((Toolbar) this.f8634j).f5709Q;
                MenuItemC2372j menuItemC2372j = c2492l0 == null ? null : c2492l0.f8642j;
                if (menuItemC2372j != null) {
                    menuItemC2372j.collapseActionView();
                }
                break;
            default:
                C2500p0 c2500p0 = (C2500p0) this.f8634j;
                if (c2500p0.f8665k != null) {
                    c2500p0.getClass();
                }
                break;
        }
    }

    public ViewOnClickListenerC2490k0(Toolbar toolbar) {
        this.f8634j = toolbar;
    }
}
