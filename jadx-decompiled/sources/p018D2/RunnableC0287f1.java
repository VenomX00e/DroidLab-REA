package p018D2;

import android.appwidget.AppWidgetHost;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.f1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0287f1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1152i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0312k1 f1153j;

    public /* synthetic */ RunnableC0287f1(C0312k1 c0312k1, int i4) {
        this.f1152i = i4;
        this.f1153j = c0312k1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f1152i;
        EnumC0317l1 enumC0317l1 = EnumC0317l1.f1403l;
        C0312k1 c0312k1 = this.f1153j;
        switch (i4) {
            case 0:
                c0312k1.setVisibility(8);
                break;
            case 1:
                boolean z4 = c0312k1.f1342n;
                C0307j1 c0307j1 = c0312k1.f1337i;
                if (!z4) {
                    if (c0307j1.f1304o) {
                        AppWidgetHost appWidgetHost = C0337p1.f1581a;
                        Context context = c0312k1.getContext();
                        AbstractC3284h.m5897d(context, "getContext(...)");
                        C0337p1.m751R(context);
                    }
                    AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
                    C0337p1.m753a(c0307j1);
                    c0312k1.f1342n = true;
                    c0307j1.f1305p = enumC0317l1;
                    Context context2 = c0312k1.getContext();
                    AbstractC3284h.m5897d(context2, "getContext(...)");
                    C0337p1.m747N(context2, true);
                    ViewParent parent = c0312k1.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0);
                    int childCount = c0312k1.getChildCount();
                    for (int i5 = 0; i5 < childCount; i5++) {
                        View childAt = c0312k1.getChildAt(i5);
                        if (childAt != null) {
                            childAt.dispatchTouchEvent(motionEventObtain);
                        }
                    }
                    motionEventObtain.recycle();
                }
                break;
            default:
                boolean z5 = c0312k1.f1342n;
                C0307j1 c0307j2 = c0312k1.f1337i;
                if (!z5) {
                    if (c0307j2.f1304o) {
                        AppWidgetHost appWidgetHost3 = C0337p1.f1581a;
                        Context context3 = c0312k1.getContext();
                        AbstractC3284h.m5897d(context3, "getContext(...)");
                        C0337p1.m751R(context3);
                    }
                    AppWidgetHost appWidgetHost4 = C0337p1.f1581a;
                    C0337p1.m753a(c0307j2);
                    c0312k1.f1342n = true;
                    c0307j2.f1305p = enumC0317l1;
                    Context context4 = c0312k1.getContext();
                    AbstractC3284h.m5897d(context4, "getContext(...)");
                    C0337p1.m747N(context4, true);
                    ViewParent parent2 = c0312k1.getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                }
                break;
        }
    }
}
