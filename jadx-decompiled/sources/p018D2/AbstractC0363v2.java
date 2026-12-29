package p018D2;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.lightsourcelabs.droidlab.ambient.SnapTextRefineActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p005B.AbstractC0025a;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.C2357t;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.v2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0363v2 {

    /* JADX INFO: renamed from: a */
    public static WindowManager f1820a;

    /* JADX INFO: renamed from: b */
    public static C0359u2 f1821b;

    /* JADX INFO: renamed from: c */
    public static List f1822c = C2357t.f8136i;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashSet f1823d = new LinkedHashSet();

    /* JADX INFO: renamed from: a */
    public static LinearLayout m851a(Context context, String str, String str2, InterfaceC3202a interfaceC3202a) {
        LinearLayout linearLayoutM43e = AbstractC0025a.m43e(context, 1, 1);
        linearLayoutM43e.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        linearLayoutM43e.setPadding(0, m853c(context, 8.0f), 0, m853c(context, 8.0f));
        ImageView imageView = new ImageView(context);
        int iM853c = m853c(context, 28.0f);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(iM853c, iM853c));
        imageView.setImageDrawable(new C0350s1(Color.parseColor("#ADC6FF"), str));
        TextView textView = new TextView(context);
        textView.setText(str2);
        textView.setTextColor(Color.parseColor("#B3FFFFFF"));
        textView.setTextSize(12.0f);
        textView.setTypeface(null, 1);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = m853c(context, 2.0f);
        textView.setLayoutParams(layoutParams);
        linearLayoutM43e.addView(imageView);
        linearLayoutM43e.addView(textView);
        linearLayoutM43e.setOnClickListener(new ViewOnClickListenerC0169D(2, interfaceC3202a));
        return linearLayoutM43e;
    }

    /* JADX INFO: renamed from: b */
    public static void m852b() {
        WindowManager windowManager;
        C0359u2 c0359u2 = f1821b;
        if (c0359u2 == null || (windowManager = f1820a) == null) {
            return;
        }
        try {
            windowManager.removeView(c0359u2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        f1821b = null;
    }

    /* JADX INFO: renamed from: c */
    public static int m853c(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: d */
    public static String m854d() {
        List listM4531m0;
        ArrayList arrayList = new ArrayList();
        List listM4560f0 = AbstractC2349l.m4560f0(f1823d);
        if (listM4560f0.size() <= 1) {
            listM4531m0 = AbstractC2349l.m4560f0(listM4560f0);
        } else {
            Object[] array = listM4560f0.toArray(new Comparable[0]);
            Comparable[] comparableArr = (Comparable[]) array;
            AbstractC3284h.m5898e(comparableArr, "<this>");
            if (comparableArr.length > 1) {
                Arrays.sort(comparableArr);
            }
            listM4531m0 = AbstractC2348k.m4531m0(array);
        }
        Iterator it = listM4531m0.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue >= 0 && iIntValue < f1822c.size()) {
                Object obj = ((Map) f1822c.get(iIntValue)).get("text");
                String str = obj instanceof String ? (String) obj : null;
                if (str == null) {
                    str = "";
                }
                arrayList.add(str);
            }
        }
        return AbstractC2349l.m4551W(arrayList, "\n", null, null, null, 62);
    }

    /* JADX INFO: renamed from: e */
    public static void m855e(Context context, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m856f(Context context, String str) {
        try {
            C0359u2 c0359u2 = f1821b;
            if (c0359u2 != null) {
                c0359u2.setVisibility(8);
            }
            Intent intent = new Intent(context, (Class<?>) SnapTextRefineActivity.class);
            intent.addFlags(268435456);
            intent.addFlags(8388608);
            intent.putExtra("text", str);
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
            C0359u2 c0359u3 = f1821b;
            if (c0359u3 != null) {
                c0359u3.setVisibility(0);
            }
            Toast.makeText(context, "Error opening selection panel", 0).show();
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m857g(Context context) {
        AbstractC3284h.m5898e(context, "context");
        if (Settings.canDrawOverlays(context)) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0185H(context, 15));
        }
    }
}
