package p056L2;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import com.lightsourcelabs.droidlab.widget.HomescreenWidgetProvider;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import p146h2.C2148g;

/* JADX INFO: renamed from: L2.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1032e implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3877i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f3878j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ AppWidgetManager f3879k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f3880l;

    public /* synthetic */ RunnableC1032e(Context context, AppWidgetManager appWidgetManager, int i4, int i5) {
        this.f3877i = i5;
        this.f3878j = context;
        this.f3879k = appWidgetManager;
        this.f3880l = i4;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int i4 = this.f3877i;
        int i5 = this.f3880l;
        AppWidgetManager appWidgetManager = this.f3879k;
        Context context = this.f3878j;
        switch (i4) {
            case 0:
                ExecutorService executorService = HomescreenWidgetProvider.f6906a;
                C2148g.m4342I(context, appWidgetManager, i5);
                break;
            default:
                ExecutorService executorService2 = HomescreenWidgetProvider.f6906a;
                C2148g.m4342I(context, appWidgetManager, i5);
                break;
        }
    }
}
