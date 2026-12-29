package p013C2;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentSender;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.widget.HomescreenWidgetProvider;
import java.util.concurrent.ExecutorService;
import p056L2.RunnableC1031d;
import p056L2.RunnableC1032e;
import p117b.C1796j;
import p214w1.C3260a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.H */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0082H implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f229i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f230j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f231k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f232l;

    public /* synthetic */ RunnableC0082H(int i4, int i5, Object obj, Object obj2) {
        this.f229i = i5;
        this.f231k = obj;
        this.f230j = i4;
        this.f232l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f229i;
        Object obj = this.f232l;
        int i5 = this.f230j;
        Object obj2 = this.f231k;
        switch (i4) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj2;
                AppWidgetManager appWidgetManager = (AppWidgetManager) obj;
                MainActivity mainActivity2 = MainActivity.f6823T;
                try {
                    ExecutorService executorService = HomescreenWidgetProvider.f6906a;
                    AbstractC3284h.m5895b(appWidgetManager);
                    AbstractC3284h.m5898e(mainActivity, "context");
                    ExecutorService executorService2 = HomescreenWidgetProvider.f6906a;
                    int i6 = 1;
                    executorService2.execute(new RunnableC1032e(mainActivity, appWidgetManager, i5, i6));
                    AppWidgetManager appWidgetManager2 = AppWidgetManager.getInstance(mainActivity);
                    executorService2.execute(new RunnableC1031d(appWidgetManager2.getAppWidgetIds(new ComponentName(mainActivity, (Class<?>) HomescreenWidgetProvider.class)), mainActivity, appWidgetManager2, i6));
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            case 1:
                C1796j c1796j = (C1796j) obj2;
                IntentSender.SendIntentException sendIntentException = (IntentSender.SendIntentException) obj;
                AbstractC3284h.m5898e(c1796j, "this$0");
                AbstractC3284h.m5898e(sendIntentException, "$e");
                c1796j.m3674a(i5, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                break;
            default:
                ((C3260a) obj2).f11096b.mo4492h(i5, obj);
                break;
        }
    }

    public /* synthetic */ RunnableC0082H(MainActivity mainActivity, AppWidgetManager appWidgetManager, int i4) {
        this.f229i = 0;
        this.f231k = mainActivity;
        this.f232l = appWidgetManager;
        this.f230j = i4;
    }
}
