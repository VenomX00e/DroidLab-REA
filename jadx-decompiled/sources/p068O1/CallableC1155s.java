package p068O1;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.internal.play_billing.AbstractC1978t;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1921a;
import com.google.android.gms.internal.play_billing.C1972r;
import com.google.android.gms.internal.play_billing.C1990x;
import com.google.android.gms.internal.play_billing.InterfaceC1927c;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import p011C0.C0072s;
import p013C2.C0090P;
import p053K3.C1000t;
import p106Y2.AbstractC1489d;
import p109Z1.C1518h;
import p133e3.C2054N;
import p133e3.C2057c;
import p159k1.C2412i;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: O1.s */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC1155s implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4312a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1139c f4313b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4314c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f4315d;

    public /* synthetic */ CallableC1155s(C1139c c1139c, Object obj, Object obj2, int i4) {
        this.f4312a = i4;
        this.f4313b = c1139c;
        this.f4314c = obj;
        this.f4315d = obj2;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0234 */
    /* JADX WARN: Code duplicated, block: B:101:0x024d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0259  */
    /* JADX WARN: Code duplicated, block: B:115:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0198  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:86:0x0225 A[LOOP:0: B:17:0x0085->B:86:0x0225, LOOP_END] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m2089a() throws Throwable {
        Exception exc;
        C0072s c0072sM2058G;
        List list;
        InterfaceC1927c interfaceC1927c;
        int i4;
        Bundle bundle;
        Bundle bundleM3930j;
        C1144h c1144hM2085a;
        int i5;
        ArrayList<String> stringArrayList;
        ArrayList<String> stringArrayList2;
        ArrayList<String> stringArrayList3;
        int i6;
        boolean z4;
        JSONObject jSONObject;
        C1139c c1139c = this.f4313b;
        Exception exc2 = null;
        int i7 = 9;
        if (!c1139c.m2081w()) {
            C1144h c1144h = AbstractC1131J.f4173j;
            c1139c.m2060I(2, 9, c1144h);
            C0090P c0090p = (C0090P) this.f4314c;
            C1972r c1972r = AbstractC1978t.f6712j;
            c0090p.m178h(c1144h, C1990x.f6726m);
            return null;
        }
        String str = (String) this.f4315d;
        if (TextUtils.isEmpty(str)) {
            AbstractC1987w.m4069h("BillingClient", "Please provide a valid product type.");
            C1144h c1144h2 = AbstractC1131J.f4168e;
            c1139c.m2060I(50, 9, c1144h2);
            C0090P c0090p2 = (C0090P) this.f4314c;
            C1972r c1972r2 = AbstractC1978t.f6712j;
            c0090p2.m178h(c1144h2, C1990x.f6726m);
            return null;
        }
        AbstractC1987w.m4068g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList = new ArrayList();
        boolean z5 = c1139c.f4240p;
        boolean z6 = c1139c.f4247w;
        c1139c.f4220C.getClass();
        boolean z7 = c1139c.f4220C.f4268a;
        long jLongValue = c1139c.f4223F.longValue();
        Bundle bundle2 = new Bundle();
        AbstractC1987w.m4063b(bundle2, c1139c.f4227c, c1139c.f4228d, jLongValue);
        int i8 = 1;
        if (z5) {
            bundle2.putBoolean("enablePendingPurchases", true);
        }
        if (z6 && z7) {
            bundle2.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        String string = null;
        while (true) {
            try {
                synchronized (c1139c.f4225a) {
                    try {
                        interfaceC1927c = c1139c.f4233i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                throw th;
                            } catch (DeadObjectException e2) {
                                e = e2;
                                c0072sM2058G = c1139c.m2058G(AbstractC1131J.f4173j, 52, "Got exception trying to get purchases try to reconnect", e);
                                list = (List) c0072sM2058G.f200j;
                                if (list != null) {
                                    ((C0090P) this.f4314c).m178h((C1144h) c0072sM2058G.f201k, list);
                                } else {
                                    C0090P c0090p3 = (C0090P) this.f4314c;
                                    C1144h c1144h3 = (C1144h) c0072sM2058G.f201k;
                                    C1972r c1972r3 = AbstractC1978t.f6712j;
                                    c0090p3.m178h(c1144h3, C1990x.f6726m);
                                }
                                return exc;
                            } catch (Exception e4) {
                                e = e4;
                                c0072sM2058G = c1139c.m2058G(AbstractC1131J.f4171h, 52, "Got exception trying to get purchases try to reconnect", e);
                                list = (List) c0072sM2058G.f200j;
                                if (list != null) {
                                    ((C0090P) this.f4314c).m178h((C1144h) c0072sM2058G.f201k, list);
                                } else {
                                    C0090P c0090p4 = (C0090P) this.f4314c;
                                    C1144h c1144h4 = (C1144h) c0072sM2058G.f201k;
                                    C1972r c1972r4 = AbstractC1978t.f6712j;
                                    c0090p4.m178h(c1144h4, C1990x.f6726m);
                                }
                                return exc;
                            }
                        }
                    }
                }
                if (interfaceC1927c == null) {
                    c0072sM2058G = c1139c.m2058G(AbstractC1131J.f4173j, 107, "Service has been reset to null", exc2);
                } else {
                    if (c1139c.f4240p) {
                        if (c1139c.f4219B) {
                            i4 = 26;
                        } else if (c1139c.f4218A) {
                            i4 = 24;
                        } else {
                            i4 = c1139c.f4247w ? 19 : i7;
                        }
                        bundle = bundle2;
                        bundleM3930j = ((C1921a) interfaceC1927c).m3930j(i4, c1139c.f4231g.getPackageName(), str, string, bundle);
                    } else {
                        bundleM3930j = ((C1921a) interfaceC1927c).m3929i(c1139c.f4231g.getPackageName(), str, string);
                        bundle = bundle2;
                    }
                    C1144h c1144h5 = AbstractC1131J.f4171h;
                    if (bundleM3930j == null) {
                        AbstractC1987w.m4069h("BillingClient", "getPurchase() got null owned items list");
                        i5 = 54;
                    } else {
                        int iM4062a = AbstractC1987w.m4062a("BillingClient", bundleM3930j);
                        String strM4067f = AbstractC1987w.m4067f("BillingClient", bundleM3930j);
                        C1143g c1143gM2086a = C1144h.m2086a();
                        c1143gM2086a.f4262a = iM4062a;
                        c1143gM2086a.f4263b = strM4067f;
                        c1144hM2085a = c1143gM2086a.m2085a();
                        if (iM4062a != 0) {
                            AbstractC1987w.m4069h("BillingClient", "getPurchase() failed. Response code: " + iM4062a);
                            i5 = 23;
                        } else if (bundleM3930j.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundleM3930j.containsKey("INAPP_PURCHASE_DATA_LIST") && bundleM3930j.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                            ArrayList<String> stringArrayList4 = bundleM3930j.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                            ArrayList<String> stringArrayList5 = bundleM3930j.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                            ArrayList<String> stringArrayList6 = bundleM3930j.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                            if (stringArrayList4 == null) {
                                AbstractC1987w.m4069h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                                i5 = 56;
                            } else if (stringArrayList5 == null) {
                                AbstractC1987w.m4069h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                                i5 = 57;
                            } else if (stringArrayList6 == null) {
                                AbstractC1987w.m4069h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                                i5 = 58;
                            } else {
                                c1144hM2085a = AbstractC1131J.f4172i;
                                i5 = i8;
                            }
                        } else {
                            AbstractC1987w.m4069h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                            i5 = 55;
                        }
                        if (c1144hM2085a != AbstractC1131J.f4172i) {
                            c0072sM2058G = c1139c.m2058G(c1144hM2085a, i5, "Purchase bundle invalid", exc2);
                        } else {
                            stringArrayList = bundleM3930j.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                            stringArrayList2 = bundleM3930j.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                            stringArrayList3 = bundleM3930j.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                            exc = exc2;
                            z4 = false;
                            for (i6 = 0; i6 < stringArrayList2.size(); i6++) {
                                String str2 = stringArrayList2.get(i6);
                                String str3 = stringArrayList3.get(i6);
                                AbstractC1987w.m4068g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i6))));
                                try {
                                    Purchase purchase = new Purchase(str2, str3);
                                    jSONObject = purchase.f6447c;
                                    if (TextUtils.isEmpty(jSONObject.optString("token", jSONObject.optString("purchaseToken")))) {
                                        AbstractC1987w.m4069h("BillingClient", "BUG: empty/null token!");
                                        z4 = true;
                                    }
                                    arrayList.add(purchase);
                                } catch (JSONException e5) {
                                    c0072sM2058G = c1139c.m2058G(AbstractC1131J.f4171h, 51, "Got an exception trying to decode the purchase!", e5);
                                }
                            }
                            if (z4) {
                                i7 = 9;
                                c1139c.m2060I(26, 9, c1144h5);
                            } else {
                                i7 = 9;
                            }
                            string = bundleM3930j.getString("INAPP_CONTINUATION_TOKEN");
                            AbstractC1987w.m4068g("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                            if (TextUtils.isEmpty(string)) {
                                c0072sM2058G = new C0072s(15, AbstractC1131J.f4172i, arrayList, false);
                                break;
                            }
                            bundle2 = bundle;
                            exc2 = exc;
                            i8 = 1;
                        }
                    }
                    c1144hM2085a = c1144h5;
                    if (c1144hM2085a != AbstractC1131J.f4172i) {
                        c0072sM2058G = c1139c.m2058G(c1144hM2085a, i5, "Purchase bundle invalid", exc2);
                    } else {
                        stringArrayList = bundleM3930j.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        stringArrayList2 = bundleM3930j.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        stringArrayList3 = bundleM3930j.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        exc = exc2;
                        z4 = false;
                        while (i6 < stringArrayList2.size()) {
                            String str4 = stringArrayList2.get(i6);
                            String str5 = stringArrayList3.get(i6);
                            AbstractC1987w.m4068g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i6))));
                            Purchase purchase2 = new Purchase(str4, str5);
                            jSONObject = purchase2.f6447c;
                            if (TextUtils.isEmpty(jSONObject.optString("token", jSONObject.optString("purchaseToken")))) {
                                AbstractC1987w.m4069h("BillingClient", "BUG: empty/null token!");
                                z4 = true;
                            }
                            arrayList.add(purchase2);
                        }
                        if (z4) {
                            i7 = 9;
                            c1139c.m2060I(26, 9, c1144h5);
                        } else {
                            i7 = 9;
                        }
                        string = bundleM3930j.getString("INAPP_CONTINUATION_TOKEN");
                        AbstractC1987w.m4068g("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                        if (TextUtils.isEmpty(string)) {
                            c0072sM2058G = new C0072s(15, AbstractC1131J.f4172i, arrayList, false);
                            break;
                        }
                        bundle2 = bundle;
                        exc2 = exc;
                        i8 = 1;
                    }
                }
                exc = exc2;
                break;
            } catch (DeadObjectException e6) {
                e = e6;
                exc = exc2;
            } catch (Exception e7) {
                e = e7;
                exc = exc2;
            }
        }
        list = (List) c0072sM2058G.f200j;
        if (list != null) {
            ((C0090P) this.f4314c).m178h((C1144h) c0072sM2058G.f201k, list);
        } else {
            C0090P c0090p5 = (C0090P) this.f4314c;
            C1144h c1144h6 = (C1144h) c0072sM2058G.f201k;
            C1972r c1972r5 = AbstractC1978t.f6712j;
            c0090p5.m178h(c1144h6, C1990x.f6726m);
        }
        return exc;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x02f1 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0429 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v21, types: [C2.P] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() throws Throwable {
        InterfaceC1927c interfaceC1927c;
        Exception exc;
        C0090P c0090p;
        DeadObjectException deadObjectException;
        C0090P c0090p2;
        InterfaceC1927c interfaceC1927c2;
        int i4;
        String strM4067f;
        C1122A c1122a;
        InterfaceC1927c interfaceC1927c3;
        ArrayList arrayList;
        int i5;
        Bundle bundleM4064c;
        InterfaceC1927c interfaceC1927c4;
        ?? r4 = 5;
        r4 = 5;
        Exception exc2 = null;
        int i6 = 107;
        switch (this.f4312a) {
            case 0:
                C1139c c1139c = this.f4313b;
                C0090P c0090p3 = (C0090P) this.f4314c;
                C1000t c1000t = (C1000t) this.f4315d;
                try {
                    if (!c1139c.m2081w()) {
                        C1144h c1144h = AbstractC1131J.f4173j;
                        c1139c.m2060I(2, 3, c1144h);
                        c0090p3.m175e(c1144h);
                    } else if (TextUtils.isEmpty(c1000t.f3806j)) {
                        AbstractC1987w.m4069h("BillingClient", "Please provide a valid purchase token.");
                        C1144h c1144h2 = AbstractC1131J.f4170g;
                        c1139c.m2060I(26, 3, c1144h2);
                        c0090p3.m175e(c1144h2);
                    } else if (c1139c.f4240p) {
                        synchronized (c1139c.f4225a) {
                            interfaceC1927c = c1139c.f4233i;
                            break;
                        }
                        if (interfaceC1927c == null) {
                            c1139c.m2068j(c0090p3, AbstractC1131J.f4173j, 107, null);
                        } else {
                            String packageName = c1139c.f4231g.getPackageName();
                            String str = c1000t.f3806j;
                            String str2 = c1139c.f4227c;
                            String str3 = c1139c.f4228d;
                            long jLongValue = c1139c.f4223F.longValue();
                            int i7 = AbstractC1987w.f6721a;
                            Bundle bundle = new Bundle();
                            AbstractC1987w.m4063b(bundle, str2, str3, jLongValue);
                            Bundle bundleM3925e = ((C1921a) interfaceC1927c).m3925e(packageName, str, bundle);
                            C2054N.m4296a(AbstractC2686a.m5202q(AbstractC1131J.m2037a(AbstractC1987w.m4062a("BillingClient", bundleM3925e), AbstractC1987w.m4067f("BillingClient", bundleM3925e))), (C2057c) c0090p3.f262j);
                        }
                    } else {
                        C1144h c1144h3 = AbstractC1131J.f4164a;
                        c1139c.m2060I(27, 3, c1144h3);
                        c0090p3.m175e(c1144h3);
                    }
                } catch (DeadObjectException e2) {
                    c1139c.m2068j(c0090p3, AbstractC1131J.f4173j, 28, e2);
                } catch (Exception e4) {
                    c1139c.m2068j(c0090p3, AbstractC1131J.f4171h, 28, e4);
                }
                return null;
            case 1:
                C1139c c1139c2 = this.f4313b;
                C0090P c0090p4 = (C0090P) this.f4314c;
                C1000t c1000t2 = (C1000t) this.f4315d;
                if (!c1139c2.m2081w()) {
                    C1144h c1144h4 = AbstractC1131J.f4173j;
                    c1139c2.m2060I(2, 4, c1144h4);
                    C2054N.m4296a(AbstractC2686a.m5202q(c1144h4), (C2057c) c0090p4.f262j);
                    return null;
                }
                String str4 = c1000t2.f3806j;
                try {
                    AbstractC1987w.m4068g("BillingClient", "Consuming purchase with token: " + str4);
                    try {
                        synchronized (c1139c2.f4225a) {
                            try {
                                interfaceC1927c2 = c1139c2.f4233i;
                            } catch (Throwable th) {
                                th = th;
                                while (true) {
                                    throw th;
                                }
                            }
                            break;
                        }
                        try {
                            if (interfaceC1927c2 != null) {
                                if (c1139c2.f4240p) {
                                    String packageName2 = c1139c2.f4231g.getPackageName();
                                    boolean z4 = c1139c2.f4240p;
                                    String str5 = c1139c2.f4227c;
                                    String str6 = c1139c2.f4228d;
                                    long jLongValue2 = c1139c2.f4223F.longValue();
                                    Bundle bundle2 = new Bundle();
                                    if (z4) {
                                        AbstractC1987w.m4063b(bundle2, str5, str6, jLongValue2);
                                    }
                                    Bundle bundleM3926f = ((C1921a) interfaceC1927c2).m3926f(packageName2, str4, bundle2);
                                    i4 = bundleM3926f.getInt("RESPONSE_CODE");
                                    strM4067f = AbstractC1987w.m4067f("BillingClient", bundleM3926f);
                                } else {
                                    String packageName3 = c1139c2.f4231g.getPackageName();
                                    C1921a c1921a = (C1921a) interfaceC1927c2;
                                    Parcel parcelM3956a = c1921a.m3956a();
                                    parcelM3956a.writeInt(3);
                                    parcelM3956a.writeString(packageName3);
                                    parcelM3956a.writeString(str4);
                                    Parcel parcelM3957b = c1921a.m3957b(parcelM3956a, 5);
                                    i4 = parcelM3957b.readInt();
                                    parcelM3957b.recycle();
                                    strM4067f = "";
                                }
                                C1144h c1144hM2037a = AbstractC1131J.m2037a(i4, strM4067f);
                                if (i4 == 0) {
                                    AbstractC1987w.m4068g("BillingClient", "Successfully consumed purchase.");
                                    C2054N.m4296a(AbstractC2686a.m5202q(c1144hM2037a), (C2057c) c0090p4.f262j);
                                    return null;
                                }
                                c1139c2.m2070l(c0090p4, c1144hM2037a, 23, "Error consuming purchase with token. Response code: " + i4, null);
                                return null;
                            }
                            r4 = c0090p4;
                            try {
                                c1139c2.m2070l(r4, AbstractC1131J.f4173j, 107, "Service has been reset to null.", null);
                                return null;
                            } catch (DeadObjectException e5) {
                                e = e5;
                            } catch (Exception e6) {
                                e = e6;
                                exc = e;
                                c0090p = r4;
                                c1139c2.m2070l(c0090p, AbstractC1131J.f4171h, 29, "Error consuming purchase!", exc);
                                return null;
                            }
                        } catch (DeadObjectException e7) {
                            deadObjectException = e7;
                            c0090p2 = c0090p4;
                        } catch (Exception e8) {
                            exc = e8;
                            c0090p = c0090p4;
                            c1139c2.m2070l(c0090p, AbstractC1131J.f4171h, 29, "Error consuming purchase!", exc);
                            return null;
                        }
                    } catch (DeadObjectException e9) {
                        e = e9;
                    } catch (Exception e10) {
                        e = e10;
                    }
                } catch (DeadObjectException e11) {
                    e = e11;
                    r4 = c0090p4;
                } catch (Exception e12) {
                    e = e12;
                    r4 = c0090p4;
                }
                deadObjectException = e;
                c0090p2 = r4;
                c1139c2.m2070l(c0090p2, AbstractC1131J.f4173j, 29, "Error consuming purchase!", deadObjectException);
                return null;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C1139c c1139c3 = this.f4313b;
                C1518h c1518h = (C1518h) this.f4314c;
                C1151o c1151o = (C1151o) this.f4315d;
                int i8 = 12;
                if (!c1139c3.m2081w()) {
                    C1144h c1144h5 = AbstractC1131J.f4173j;
                    c1139c3.m2060I(2, 7, c1144h5);
                    C1972r c1972r = AbstractC1978t.f6712j;
                    C1990x c1990x = C1990x.f6726m;
                    c1518h.m2744b(c1144h5, new C0072s(c1990x, i8, c1990x));
                } else {
                    if (c1139c3.f4245u) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        int i9 = 0;
                        String str7 = ((C1152p) c1151o.f4302a.get(0)).f4304b;
                        AbstractC1978t abstractC1978t = c1151o.f4302a;
                        int size = abstractC1978t.size();
                        int i10 = 0;
                        while (i10 < size) {
                            int i11 = i10 + 20;
                            ArrayList arrayList4 = new ArrayList(abstractC1978t.subList(i10, i11 > size ? size : i11));
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            int size2 = arrayList4.size();
                            for (int i12 = i9; i12 < size2; i12++) {
                                arrayList5.add(((C1152p) arrayList4.get(i12)).f4303a);
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putStringArrayList("ITEM_ID_LIST", arrayList5);
                            String str8 = c1139c3.f4227c;
                            bundle3.putString("playBillingLibraryVersion", str8);
                            try {
                                synchronized (c1139c3.f4225a) {
                                    try {
                                        interfaceC1927c3 = c1139c3.f4233i;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i6 = 43;
                                        while (true) {
                                            throw th;
                                        }
                                    }
                                    break;
                                }
                                if (interfaceC1927c3 == null) {
                                    c1122a = c1139c3.m2054B(AbstractC1131J.f4173j, i6, "Service has been reset to null.", exc2);
                                    break;
                                } else {
                                    boolean z5 = c1139c3.f4247w && c1139c3.f4220C.f4268a;
                                    c1139c3.m2057E();
                                    c1139c3.m2057E();
                                    c1139c3.m2057E();
                                    c1139c3.m2057E();
                                    C1145i c1145i = new C1145i(z5);
                                    int i13 = true != c1139c3.f4248x ? 17 : 20;
                                    String packageName4 = c1139c3.f4231g.getPackageName();
                                    AbstractC1978t abstractC1978t2 = abstractC1978t;
                                    Bundle bundleM4065d = AbstractC1987w.m4065d(str8, c1139c3.f4228d, arrayList4, c1145i, c1139c3.f4223F.longValue());
                                    ArrayList arrayList6 = arrayList4;
                                    int i14 = i11;
                                    int i15 = i13;
                                    i6 = 43;
                                    try {
                                        Bundle bundleM3931k = ((C1921a) interfaceC1927c3).m3931k(i15, packageName4, str7, bundle3, bundleM4065d);
                                        if (bundleM3931k == null) {
                                            c1122a = c1139c3.m2054B(AbstractC1131J.f4159A, 44, "queryProductDetailsAsync got empty product details response.", null);
                                        } else if (bundleM3931k.containsKey("DETAILS_LIST")) {
                                            ArrayList<String> stringArrayList = bundleM3931k.getStringArrayList("DETAILS_LIST");
                                            if (stringArrayList == null) {
                                                c1122a = c1139c3.m2054B(AbstractC1131J.f4159A, 46, "queryProductDetailsAsync got null response list", null);
                                            } else {
                                                ArrayList arrayList7 = new ArrayList();
                                                int size3 = stringArrayList.size();
                                                int i16 = 0;
                                                while (i16 < size3) {
                                                    try {
                                                        C1150n c1150n = new C1150n(stringArrayList.get(i16));
                                                        AbstractC1987w.m4068g("BillingClient", "Got product details: ".concat(c1150n.toString()));
                                                        arrayList7.add(c1150n);
                                                        i16++;
                                                        i14 = i14;
                                                    } catch (JSONException e13) {
                                                        c1122a = c1139c3.m2054B(AbstractC1131J.m2037a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e13);
                                                    }
                                                }
                                                int i17 = i14;
                                                ArrayList<String> stringArrayList2 = bundleM3931k.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                                                new ArrayList();
                                                try {
                                                    ArrayList arrayList8 = new ArrayList();
                                                    if (stringArrayList2 != null) {
                                                        int size4 = stringArrayList2.size();
                                                        int i18 = 0;
                                                        while (i18 < size4) {
                                                            String str9 = stringArrayList2.get(i18);
                                                            i18++;
                                                            C1153q c1153q = new C1153q(str9);
                                                            AbstractC1987w.m4068g("BillingClient", "Got unfetchedProduct: ".concat(c1153q.toString()));
                                                            arrayList8.add(c1153q);
                                                        }
                                                    } else {
                                                        int size5 = arrayList6.size();
                                                        int i19 = 0;
                                                        while (i19 < size5) {
                                                            Object obj = arrayList6.get(i19);
                                                            i19++;
                                                            C1152p c1152p = (C1152p) obj;
                                                            int size6 = arrayList7.size();
                                                            int i20 = 0;
                                                            while (true) {
                                                                if (i20 >= size6) {
                                                                    arrayList = arrayList6;
                                                                    i5 = size5;
                                                                    arrayList8.add(new C1153q(new JSONObject().put("productId", c1152p.f4303a).put("type", c1152p.f4304b).put("statusCode", 0).toString()));
                                                                }
                                                                Object obj2 = arrayList7.get(i20);
                                                                i20++;
                                                                C1150n c1150n2 = (C1150n) obj2;
                                                                arrayList = arrayList6;
                                                                i5 = size5;
                                                                if (c1152p.f4303a.equals(c1150n2.f4293c) && c1152p.f4304b.equals(c1150n2.f4294d)) {
                                                                }
                                                                arrayList6 = arrayList;
                                                                size5 = i5;
                                                                break;
                                                                break;
                                                            }
                                                            arrayList6 = arrayList;
                                                            size5 = i5;
                                                        }
                                                    }
                                                    arrayList2.addAll(arrayList7);
                                                    arrayList3.addAll(arrayList8);
                                                    i10 = i17;
                                                    abstractC1978t = abstractC1978t2;
                                                    exc2 = null;
                                                    i6 = 107;
                                                    i9 = 0;
                                                } catch (JSONException e14) {
                                                    c1122a = c1139c3.m2054B(AbstractC1131J.m2037a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e14);
                                                }
                                            }
                                        } else {
                                            int iM4062a = AbstractC1987w.m4062a("BillingClient", bundleM3931k);
                                            String strM4067f2 = AbstractC1987w.m4067f("BillingClient", bundleM3931k);
                                            c1122a = iM4062a != 0 ? c1139c3.m2054B(AbstractC1131J.m2037a(iM4062a, strM4067f2), 23, AbstractC1489d.m2665o(iM4062a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : c1139c3.m2054B(AbstractC1131J.m2037a(6, strM4067f2), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                                        }
                                    } catch (DeadObjectException e15) {
                                        e = e15;
                                        c1122a = c1139c3.m2054B(AbstractC1131J.f4173j, i6, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                                    } catch (Exception e16) {
                                        e = e16;
                                        c1122a = c1139c3.m2054B(AbstractC1131J.f4171h, i6, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                                    }
                                }
                            } catch (DeadObjectException e17) {
                                e = e17;
                                i6 = 43;
                            } catch (Exception e18) {
                                e = e18;
                                i6 = 43;
                            }
                            c1518h.m2744b(AbstractC1131J.m2037a(c1122a.f4138a, (String) c1122a.f4141d), new C0072s((ArrayList) c1122a.f4139b, 12, (ArrayList) c1122a.f4140c));
                            return null;
                        }
                        c1122a = new C1122A(0, "", arrayList2, arrayList3);
                        c1518h.m2744b(AbstractC1131J.m2037a(c1122a.f4138a, (String) c1122a.f4141d), new C0072s((ArrayList) c1122a.f4139b, 12, (ArrayList) c1122a.f4140c));
                        return null;
                    }
                    AbstractC1987w.m4069h("BillingClient", "Querying product details is not supported.");
                    C1144h c1144h6 = AbstractC1131J.f4181r;
                    c1139c3.m2060I(20, 7, c1144h6);
                    C1972r c1972r2 = AbstractC1978t.f6712j;
                    C1990x c1990x2 = C1990x.f6726m;
                    c1518h.m2744b(c1144h6, new C0072s(c1990x2, i8, c1990x2));
                }
                return null;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return m2089a();
            default:
                C1139c c1139c4 = this.f4313b;
                String str10 = (String) this.f4314c;
                String str11 = (String) this.f4315d;
                try {
                    synchronized (c1139c4.f4225a) {
                        interfaceC1927c4 = c1139c4.f4233i;
                        break;
                    }
                    if (interfaceC1927c4 == null) {
                        return AbstractC1987w.m4064c(107, AbstractC1131J.f4173j);
                    }
                    return ((C1921a) interfaceC1927c4).m3927g(c1139c4.f4231g.getPackageName(), str10, str11);
                } catch (DeadObjectException e19) {
                    C1144h c1144h7 = AbstractC1131J.f4173j;
                    String strM2034a = AbstractC1129H.m2034a(e19);
                    bundleM4064c = AbstractC1987w.m4064c(5, c1144h7);
                    if (strM2034a != null) {
                        bundleM4064c.putString("ADDITIONAL_LOG_DETAILS", strM2034a);
                    }
                    return bundleM4064c;
                } catch (Exception e20) {
                    C1144h c1144h8 = AbstractC1131J.f4171h;
                    String strM2034a2 = AbstractC1129H.m2034a(e20);
                    bundleM4064c = AbstractC1987w.m4064c(5, c1144h8);
                    if (strM2034a2 != null) {
                        bundleM4064c.putString("ADDITIONAL_LOG_DETAILS", strM2034a2);
                    }
                    return bundleM4064c;
                }
        }
    }

    public CallableC1155s(C1139c c1139c, C0090P c0090p, String str) {
        this.f4312a = 3;
        this.f4314c = c0090p;
        this.f4315d = str;
        Objects.requireNonNull(c1139c);
        this.f4313b = c1139c;
    }
}
