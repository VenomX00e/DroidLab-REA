package p117b;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p013C2.RunnableC0082H;
import p072P0.AbstractC1205a;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p130e.C2018a;
import p130e.C2020c;
import p130e.C2023f;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1796j {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f6269a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f6270b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f6271c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final ArrayList f6272d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final transient LinkedHashMap f6273e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f6274f = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    public final Bundle f6275g = new Bundle();

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractActivityC1798l f6276h;

    public C1796j(AbstractActivityC1798l abstractActivityC1798l) {
        this.f6276h = abstractActivityC1798l;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3674a(int i4, int i5, Intent intent) {
        String str = (String) this.f6269a.get(Integer.valueOf(i4));
        if (str == null) {
            return false;
        }
        C2020c c2020c = (C2020c) this.f6273e.get(str);
        if ((c2020c != null ? c2020c.f7017a : null) != null) {
            ArrayList arrayList = this.f6272d;
            if (arrayList.contains(str)) {
                c2020c.f7017a.m2038a(new C2018a(intent, i5));
                arrayList.remove(str);
                return true;
            }
        }
        this.f6274f.remove(str);
        this.f6275g.putParcelable(str, new C2018a(intent, i5));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m3675b(int i4, C1485d c1485d, C2023f c2023f) {
        Bundle bundleExtra;
        int i5;
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c2023f);
        AbstractC3284h.m5897d(intentPutExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
        Bundle extras = intentPutExtra.getExtras();
        AbstractActivityC1798l abstractActivityC1798l = this.f6276h;
        if (extras != null) {
            Bundle extras2 = intentPutExtra.getExtras();
            AbstractC3284h.m5895b(extras2);
            if (extras2.getClassLoader() == null) {
                intentPutExtra.setExtrasClassLoader(abstractActivityC1798l.getClassLoader());
            }
        }
        if (intentPutExtra.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentPutExtra.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentPutExtra.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentPutExtra.getAction())) {
            String[] stringArrayExtra = intentPutExtra.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            HashSet hashSet = new HashSet();
            for (int i6 = 0; i6 < stringArrayExtra.length; i6++) {
                if (TextUtils.isEmpty(stringArrayExtra[i6])) {
                    throw new IllegalArgumentException(AbstractC1489d.m2667q(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
                }
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i6], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i6));
                }
            }
            int size = hashSet.size();
            String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
            if (size > 0) {
                if (size == stringArrayExtra.length) {
                    return;
                }
                int i7 = 0;
                for (int i8 = 0; i8 < stringArrayExtra.length; i8++) {
                    if (!hashSet.contains(Integer.valueOf(i8))) {
                        strArr[i7] = stringArrayExtra[i8];
                        i7++;
                    }
                }
            }
            AbstractC1205a.m2155b(abstractActivityC1798l, stringArrayExtra, i4);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentPutExtra.getAction())) {
            abstractActivityC1798l.startActivityForResult(intentPutExtra, i4, bundle);
            return;
        }
        C2023f c2023f2 = (C2023f) intentPutExtra.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            AbstractC3284h.m5895b(c2023f2);
            i5 = i4;
            try {
                abstractActivityC1798l.startIntentSenderForResult(c2023f2.f7021i, i5, c2023f2.f7022j, c2023f2.f7023k, c2023f2.f7024l, 0, bundle);
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                new Handler(Looper.getMainLooper()).post(new RunnableC0082H(i5, 1, this, e));
            }
        } catch (IntentSender.SendIntentException e4) {
            e = e4;
            i5 = i4;
        }
    }
}
