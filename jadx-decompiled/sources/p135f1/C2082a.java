package p135f1;

import android.database.DataSetObserver;
import p162l.AbstractC2452I;
import p162l.ViewOnClickListenerC2476d0;

/* JADX INFO: renamed from: f1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2082a extends DataSetObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7219a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7220b;

    public /* synthetic */ C2082a(int i4, Object obj) {
        this.f7219a = i4;
        this.f7220b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f7219a) {
            case 0:
                ViewOnClickListenerC2476d0 viewOnClickListenerC2476d0 = (ViewOnClickListenerC2476d0) this.f7220b;
                viewOnClickListenerC2476d0.f7221i = true;
                viewOnClickListenerC2476d0.notifyDataSetChanged();
                break;
            default:
                AbstractC2452I abstractC2452I = (AbstractC2452I) this.f7220b;
                if (abstractC2452I.f8501D.isShowing()) {
                    abstractC2452I.mo4649d();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f7219a) {
            case 0:
                ViewOnClickListenerC2476d0 viewOnClickListenerC2476d0 = (ViewOnClickListenerC2476d0) this.f7220b;
                viewOnClickListenerC2476d0.f7221i = false;
                viewOnClickListenerC2476d0.notifyDataSetInvalidated();
                break;
            default:
                ((AbstractC2452I) this.f7220b).dismiss();
                break;
        }
    }
}
