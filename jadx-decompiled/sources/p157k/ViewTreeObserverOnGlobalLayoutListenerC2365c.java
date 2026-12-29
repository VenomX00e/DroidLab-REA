package p157k;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import p162l.C2455L;

/* JADX INFO: renamed from: k.c */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2365c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8154i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC2373k f8155j;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC2365c(AbstractC2373k abstractC2373k, int i4) {
        this.f8154i = i4;
        this.f8155j = abstractC2373k;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f8154i) {
            case 0:
                ViewOnKeyListenerC2368f viewOnKeyListenerC2368f = (ViewOnKeyListenerC2368f) this.f8155j;
                ArrayList arrayList = viewOnKeyListenerC2368f.f8177p;
                if (viewOnKeyListenerC2368f.mo4654k() && arrayList.size() > 0) {
                    int i4 = 0;
                    if (!((C2367e) arrayList.get(0)).f8160a.f8500C) {
                        View view = viewOnKeyListenerC2368f.f8184w;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                ((C2367e) obj).f8160a.mo4649d();
                            }
                        } else {
                            viewOnKeyListenerC2368f.dismiss();
                        }
                    }
                    break;
                }
                break;
            default:
                ViewOnKeyListenerC2380r viewOnKeyListenerC2380r = (ViewOnKeyListenerC2380r) this.f8155j;
                C2455L c2455l = viewOnKeyListenerC2380r.f8264p;
                if (viewOnKeyListenerC2380r.mo4654k() && !c2455l.f8500C) {
                    View view2 = viewOnKeyListenerC2380r.f8269u;
                    if (view2 != null && view2.isShown()) {
                        c2455l.mo4649d();
                    } else {
                        viewOnKeyListenerC2380r.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
