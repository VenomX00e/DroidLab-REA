package p018D2;

import android.appwidget.AppWidgetHost;
import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: renamed from: D2.b1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0267b1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1056i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f1057j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0307j1 f1058k;

    public /* synthetic */ RunnableC0267b1(Context context, C0307j1 c0307j1, int i4) {
        this.f1056i = i4;
        this.f1057j = context;
        this.f1058k = c0307j1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f1056i;
        C0307j1 c0307j1 = this.f1058k;
        Context context = this.f1057j;
        switch (i4) {
            case 0:
                AppWidgetHost appWidgetHost = C0337p1.f1581a;
                C0337p1.m761i(context, c0307j1);
                ArrayList arrayList = C0337p1.f1583c;
                arrayList.remove(c0307j1);
                C0337p1.m752S(context);
                if (arrayList.isEmpty()) {
                    C0337p1.m749P();
                }
                break;
            case 1:
                AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
                C0337p1.m760h(context, c0307j1.f1290a);
                break;
            default:
                AppWidgetHost appWidgetHost3 = C0337p1.f1581a;
                C0337p1.m761i(context, c0307j1);
                ArrayList arrayList2 = C0337p1.f1583c;
                arrayList2.remove(c0307j1);
                C0337p1.m752S(context);
                if (arrayList2.isEmpty()) {
                    C0337p1.m749P();
                }
                break;
        }
    }
}
