package p018D2;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p005B.AbstractC0025a;
import p013C2.C0112g;
import p013C2.RunnableC0075A;
import p024E3.AbstractC0437g;
import p080R0.AbstractC1312d;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2351n;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.Y1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0254Y1 implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1009i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f1010j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f1011k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f1012l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f1013m;

    public /* synthetic */ ViewOnClickListenerC0254Y1(FrameLayout frameLayout, C0279d3 c0279d3, String str, String str2) {
        this.f1009i = 2;
        this.f1012l = frameLayout;
        this.f1013m = c0279d3;
        this.f1010j = str;
        this.f1011k = str2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayListM4561g0;
        boolean z4;
        int i4 = this.f1009i;
        int i5 = 0;
        String str = this.f1011k;
        String str2 = this.f1010j;
        Object obj = this.f1013m;
        Object obj2 = this.f1012l;
        switch (i4) {
            case 0:
                C0343q2 c0343q2 = (C0343q2) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                c0343q2.m810b(false);
                if (str2.length() > 0) {
                    sharedPreferences.edit().putString("feature_config_smart_sidebar_tool_" + str + "_extra", str2).apply();
                }
                if (str2.length() == 0) {
                    String strM49k = AbstractC0025a.m49k("feature_config_smart_sidebar_tool_", str, "_extra", sharedPreferences, "");
                    str2 = strM49k != null ? strM49k : "";
                }
                String str3 = str2.length() != 0 ? str2 : null;
                GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
                if (gestureDetectionService == null) {
                    C0112g.m254k(c0343q2.f1668b, str, str3, 4);
                } else {
                    gestureDetectionService.m4095E("smart_sidebar", str, str3);
                }
                break;
            case 1:
                Context context = (Context) obj2;
                ImageView imageView = (ImageView) obj;
                WindowManager windowManager = AbstractC0196J2.f617a;
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("FlutterSharedPreferences", 0);
                String string = sharedPreferences2.getString("flutter.feature_config_omnisearch_pinned_apps", "");
                String str4 = string != null ? string : "";
                if (str4.length() == 0) {
                    arrayListM4561g0 = new ArrayList();
                } else {
                    List listM1026y0 = AbstractC0437g.m1026y0(str4, new String[]{","}, 6);
                    ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
                    Iterator it = listM1026y0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(AbstractC0437g.m1008E0((String) it.next()).toString());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList.get(i6);
                        i6++;
                        if (((String) obj3).length() > 0) {
                            arrayList2.add(obj3);
                        }
                    }
                    arrayListM4561g0 = AbstractC2349l.m4561g0(arrayList2);
                }
                if (arrayListM4561g0.contains(str2)) {
                    arrayListM4561g0.remove(str2);
                    z4 = false;
                } else {
                    arrayListM4561g0.add(str2);
                    z4 = true;
                }
                ArrayList arrayList3 = new ArrayList(AbstractC2351n.m4598J(arrayListM4561g0));
                int size2 = arrayListM4561g0.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj4 = arrayListM4561g0.get(i7);
                    i7++;
                    arrayList3.add(AbstractC0437g.m1008E0((String) obj4).toString());
                }
                ArrayList arrayList4 = new ArrayList();
                int size3 = arrayList3.size();
                while (i5 < size3) {
                    Object obj5 = arrayList3.get(i5);
                    i5++;
                    if (((String) obj5).length() > 0) {
                        arrayList4.add(obj5);
                    }
                }
                sharedPreferences2.edit().putString("flutter.feature_config_omnisearch_pinned_apps", AbstractC2349l.m4551W(arrayList4, ",", null, null, null, 62)).apply();
                imageView.setImageDrawable(new C0184G2(z4));
                LinearLayout linearLayout = AbstractC0196J2.f619c;
                if (linearLayout != null) {
                    AbstractC0196J2.m487f(context, linearLayout);
                }
                if (AbstractC0196J2.f620d != null) {
                    AbstractC0196J2.m488g(context, str);
                }
                MainActivity mainActivity = MainActivity.f6823T;
                if (mainActivity != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0075A(mainActivity, 3));
                    break;
                }
                break;
            default:
                Context context2 = ((FrameLayout) obj2).getContext();
                AbstractC3284h.m5897d(context2, "getContext(...)");
                AbstractC1312d.m2360F(context2);
                C0112g.m254k(((C0279d3) obj).f1098b, str2, str.length() != 0 ? str : null, 4);
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC0254Y1(Object obj, String str, Object obj2, String str2, int i4) {
        this.f1009i = i4;
        this.f1012l = obj;
        this.f1010j = str;
        this.f1013m = obj2;
        this.f1011k = str2;
    }
}
