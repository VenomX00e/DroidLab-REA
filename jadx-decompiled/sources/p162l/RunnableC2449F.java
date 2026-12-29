package p162l;

import java.lang.reflect.Field;
import p113a1.AbstractC1583A;

/* JADX INFO: renamed from: l.F */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2449F implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8492i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC2452I f8493j;

    public /* synthetic */ RunnableC2449F(AbstractC2452I abstractC2452I, int i4) {
        this.f8492i = i4;
        this.f8493j = abstractC2452I;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f8492i;
        AbstractC2452I abstractC2452I = this.f8493j;
        switch (i4) {
            case 0:
                C2454K c2454k = abstractC2452I.f8504k;
                if (c2454k != null) {
                    c2454k.setListSelectionHidden(true);
                    c2454k.requestLayout();
                }
                break;
            default:
                C2454K c2454k2 = abstractC2452I.f8504k;
                if (c2454k2 != null) {
                    Field field = AbstractC1583A.f5416a;
                    if (c2454k2.isAttachedToWindow() && abstractC2452I.f8504k.getCount() > abstractC2452I.f8504k.getChildCount() && abstractC2452I.f8504k.getChildCount() <= Integer.MAX_VALUE) {
                        abstractC2452I.f8501D.setInputMethodMode(2);
                        abstractC2452I.mo4649d();
                        break;
                    }
                }
                break;
        }
    }
}
