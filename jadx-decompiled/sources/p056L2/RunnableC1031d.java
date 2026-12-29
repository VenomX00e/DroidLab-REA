package p056L2;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import com.lightsourcelabs.droidlab.widget.HomescreenWidgetProvider;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import p146h2.C2148g;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: L2.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1031d implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3873i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int[] f3874j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Context f3875k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AppWidgetManager f3876l;

    public /* synthetic */ RunnableC1031d(int[] iArr, Context context, AppWidgetManager appWidgetManager, int i4) {
        this.f3873i = i4;
        this.f3874j = iArr;
        this.f3875k = context;
        this.f3876l = appWidgetManager;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int i4 = this.f3873i;
        int i5 = 0;
        AppWidgetManager appWidgetManager = this.f3876l;
        Context context = this.f3875k;
        int[] iArr = this.f3874j;
        switch (i4) {
            case 0:
                ExecutorService executorService = HomescreenWidgetProvider.f6906a;
                int length = iArr.length;
                while (i5 < length) {
                    int i6 = iArr[i5];
                    ExecutorService executorService2 = HomescreenWidgetProvider.f6906a;
                    C2148g.m4342I(context, appWidgetManager, i6);
                    i5++;
                }
                break;
            default:
                AbstractC3284h.m5895b(iArr);
                int length2 = iArr.length;
                while (i5 < length2) {
                    int i7 = iArr[i5];
                    ExecutorService executorService3 = HomescreenWidgetProvider.f6906a;
                    C2148g.m4342I(context, appWidgetManager, i7);
                    i5++;
                }
                break;
        }
    }
}
