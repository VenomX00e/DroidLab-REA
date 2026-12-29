package p013C2;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import p024E3.AbstractC0444n;
import p080R0.AbstractC1312d;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C2.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0115h0 {

    /* JADX INFO: renamed from: j */
    public static final ConcurrentHashMap f333j = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final String f334a;

    /* JADX INFO: renamed from: b */
    public final JSONArray f335b;

    /* JADX INFO: renamed from: c */
    public final Context f336c;

    /* JADX INFO: renamed from: d */
    public final Handler f337d;

    /* JADX INFO: renamed from: e */
    public final C0112g f338e;

    /* JADX INFO: renamed from: f */
    public int f339f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f340g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f341h;

    /* JADX INFO: renamed from: i */
    public volatile boolean f342i;

    public C0115h0(String str, JSONArray jSONArray, Context context, Handler handler, C0112g c0112g) {
        AbstractC3284h.m5898e(str, "routineId");
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(handler, "handler");
        this.f334a = str;
        this.f335b = jSONArray;
        this.f336c = context;
        this.f337d = handler;
        this.f338e = c0112g;
        this.f340g = new ArrayList();
        this.f341h = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m329a(final String str, final long j4, final long j5) {
        if (this.f342i) {
            return;
        }
        boolean z4 = C0112g.f323c;
        boolean zM2384o = AbstractC1312d.m2384o(this.f336c, str);
        long jCurrentTimeMillis = System.currentTimeMillis() - j4;
        if (!zM2384o && jCurrentTimeMillis < j5) {
            this.f337d.postDelayed(new Runnable() { // from class: C2.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f319i.m329a(str, j4, j5);
                }
            }, 300L);
        } else {
            this.f339f++;
            m330b(0L);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m330b(long j4) {
        if (this.f342i) {
            return;
        }
        if (j4 > 0) {
            this.f337d.postDelayed(new RunnableC0104c(3, this), j4);
        } else {
            m331c();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c */
    public final void m331c() {
        boolean zM2384o;
        Integer numM1038f0;
        if (this.f342i || this.f339f >= this.f335b.length()) {
            f333j.remove(this.f334a);
            return;
        }
        try {
            JSONObject jSONObject = this.f335b.getJSONObject(this.f339f);
            String strOptString = jSONObject.optString("actionId");
            String strOptString2 = (!jSONObject.has("extraData") || jSONObject.isNull("extraData")) ? null : jSONObject.optString("extraData");
            long jOptLong = jSONObject.optLong("delayMs", 0L);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("constraints");
            if (strOptString != null) {
                switch (strOptString.hashCode()) {
                    case -842770017:
                        if (strOptString.equals("END_REPEAT")) {
                            if (this.f340g.isEmpty()) {
                                this.f339f++;
                            } else {
                                C0113g0 c0113g0 = (C0113g0) AbstractC2349l.m4552X(this.f340g);
                                int i4 = c0113g0.f332c;
                                if (i4 < c0113g0.f331b) {
                                    c0113g0.f332c = i4 + 1;
                                    this.f339f = c0113g0.f330a + 1;
                                } else {
                                    ArrayList arrayList = this.f340g;
                                    arrayList.remove(AbstractC2350m.m4588q(arrayList));
                                    this.f339f++;
                                }
                            }
                            m330b(jOptLong);
                            return;
                        }
                        break;
                    case 2131257:
                        if (strOptString.equals("ELSE")) {
                            if (!this.f341h.isEmpty() ? ((Boolean) AbstractC2349l.m4552X(this.f341h)).booleanValue() : false) {
                                int i5 = this.f339f;
                                JSONArray jSONArray = this.f335b;
                                int length = i5 + 1;
                                int length2 = jSONArray.length();
                                int i6 = 0;
                                while (true) {
                                    if (length < length2) {
                                        String strOptString3 = jSONArray.getJSONObject(length).optString("actionId");
                                        if (AbstractC3284h.m5894a(strOptString3, "IF_CONDITION")) {
                                            i6++;
                                        } else if (!AbstractC3284h.m5894a(strOptString3, "END_IF")) {
                                            continue;
                                        } else if (i6 != 0) {
                                            i6--;
                                        }
                                        length++;
                                    } else {
                                        length = jSONArray.length();
                                    }
                                }
                                this.f339f = length + 1;
                            } else {
                                this.f339f++;
                            }
                            m330b(0L);
                            return;
                        }
                        break;
                    case 36929625:
                        if (strOptString.equals("IF_CONDITION")) {
                            boolean z4 = C0112g.f323c;
                            if (AbstractC1312d.m2384o(this.f336c, strOptString2)) {
                                this.f341h.add(Boolean.TRUE);
                                this.f339f++;
                            } else {
                                this.f341h.add(Boolean.FALSE);
                                int i7 = this.f339f;
                                JSONArray jSONArray2 = this.f335b;
                                int length3 = i7 + 1;
                                int length4 = jSONArray2.length();
                                int i8 = 0;
                                while (true) {
                                    if (length3 < length4) {
                                        String strOptString4 = jSONArray2.getJSONObject(length3).optString("actionId");
                                        if (AbstractC3284h.m5894a(strOptString4, "IF_CONDITION")) {
                                            i8++;
                                        } else if (!AbstractC3284h.m5894a(strOptString4, "ELSE") || i8 != 0) {
                                            if (!AbstractC3284h.m5894a(strOptString4, "END_IF")) {
                                                continue;
                                            } else if (i8 != 0) {
                                                i8--;
                                            }
                                        }
                                        length3++;
                                    } else {
                                        length3 = jSONArray2.length();
                                    }
                                }
                                this.f339f = length3;
                            }
                            m330b(0L);
                            return;
                        }
                        break;
                    case 64930147:
                        if (strOptString.equals("DELAY")) {
                            this.f339f++;
                            m330b(jOptLong);
                            return;
                        }
                        break;
                    case 463630695:
                        if (strOptString.equals("STOP_ROUTINE")) {
                            if (strOptString2 == null || strOptString2.length() == 0) {
                                zM2384o = true;
                            } else {
                                boolean z5 = C0112g.f323c;
                                zM2384o = AbstractC1312d.m2384o(this.f336c, strOptString2);
                            }
                            if (!zM2384o) {
                                this.f339f++;
                                m330b(0L);
                                return;
                            }
                            Log.d("ActionExecutor", "Studio routine " + this.f334a + " stopped by STOP_ROUTINE step at " + this.f339f);
                            this.f342i = true;
                            f333j.remove(this.f334a);
                            return;
                        }
                        break;
                    case 707886417:
                        if (strOptString.equals("REPEAT_N_TIMES")) {
                            this.f340g.add(new C0113g0(this.f339f, AbstractC3457a.m6059p((strOptString2 == null || (numM1038f0 = AbstractC0444n.m1038f0(strOptString2)) == null) ? 2 : numM1038f0.intValue(), 1, 50)));
                            this.f339f++;
                            m330b(0L);
                            return;
                        }
                        break;
                    case 1275447284:
                        if (strOptString.equals("WAIT_UNTIL")) {
                            m329a(strOptString2, System.currentTimeMillis(), AbstractC3457a.m6060q(jSONObject.optLong("timeoutMs", 10000L), 1000L, 60000L));
                            return;
                        }
                        break;
                    case 2049565473:
                        if (strOptString.equals("END_IF")) {
                            if (!this.f341h.isEmpty()) {
                                ArrayList arrayList2 = this.f341h;
                                arrayList2.remove(AbstractC2350m.m4588q(arrayList2));
                            }
                            this.f339f++;
                            m330b(0L);
                            return;
                        }
                        break;
                }
            }
            AbstractC3284h.m5895b(strOptString);
            if (strOptString.length() > 0) {
                if (C0112g.m252h(jSONArrayOptJSONArray, this.f336c)) {
                    this.f338e.m300j(strOptString, AbstractC1312d.m2365K(this.f336c, strOptString2), true);
                } else {
                    Log.d("ActionExecutor", "Skipped routine " + this.f334a + " step " + this.f339f + " (" + strOptString + "): step constraints not met");
                }
            }
            this.f339f++;
            m330b(jOptLong);
        } catch (Exception e2) {
            Log.e("ActionExecutor", "Error executing step " + this.f339f + " in routine " + this.f334a + ": " + e2.getMessage(), e2);
            this.f339f = this.f339f + 1;
            m330b(0L);
        }
    }
}
