package p133e3;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.AbstractC1978t;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.EnumC1953k1;
import java.util.ArrayList;
import java.util.HashMap;
import p002A1.C0017c;
import p005B.AbstractC0025a;
import p011C0.C0072s;
import p068O1.AbstractC1129H;
import p068O1.AbstractC1131J;
import p068O1.C1125D;
import p068O1.C1139c;
import p068O1.C1140d;
import p068O1.C1141e;
import p068O1.C1142f;
import p068O1.C1144h;
import p068O1.C1149m;
import p068O1.C1150n;
import p105Y1.C1485d;
import p159k1.C2412i;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: e3.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2065k implements Application.ActivityLifecycleCallbacks, InterfaceC2059e {

    /* JADX INFO: renamed from: o */
    public static final EnumC2049I f7144o = EnumC2049I.f7105k;

    /* JADX INFO: renamed from: i */
    public C1139c f7145i;

    /* JADX INFO: renamed from: j */
    public final C1485d f7146j;

    /* JADX INFO: renamed from: l */
    public final Context f7148l;

    /* JADX INFO: renamed from: m */
    public final C2061g f7149m;

    /* JADX INFO: renamed from: n */
    public final HashMap f7150n = new HashMap();

    /* JADX INFO: renamed from: k */
    public Activity f7147k = null;

    public C2065k(Context context, C2061g c2061g, C1485d c1485d) {
        this.f7146j = c1485d;
        this.f7148l = context;
        this.f7149m = c2061g;
    }

    /* JADX INFO: renamed from: a */
    public static C2055a m4301a() {
        return new C2055a("UNAVAILABLE", "BillingClient is unset. Try reconnecting.", null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:79:0x0117  */
    /* JADX INFO: renamed from: b */
    public final boolean m4302b(EnumC2069o enumC2069o) {
        String str;
        C1144h c1144h;
        C1139c c1139c = this.f7145i;
        if (c1139c == null) {
            throw m4301a();
        }
        switch (enumC2069o.ordinal()) {
            case 0:
                str = "jjj";
                break;
            case 1:
                str = "ggg";
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                str = "kkk";
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                str = "bbb";
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                str = "priceChangeConfirmation";
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                str = "fff";
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "subscriptions";
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "subscriptionsUpdate";
                break;
            default:
                throw new C0017c();
        }
        if (c1139c.m2080v()) {
            C1144h c1144h2 = AbstractC1131J.f4164a;
            switch (str) {
                case "subscriptions":
                    c1144h = c1139c.f4235k ? AbstractC1131J.f4172i : AbstractC1131J.f4175l;
                    c1139c.m2059H(9, 2, c1144h);
                    break;
                case "subscriptionsUpdate":
                    c1144h = c1139c.f4236l ? AbstractC1131J.f4172i : AbstractC1131J.f4176m;
                    c1139c.m2059H(10, 3, c1144h);
                    break;
                case "priceChangeConfirmation":
                    c1144h = c1139c.f4239o ? AbstractC1131J.f4172i : AbstractC1131J.f4177n;
                    c1139c.m2059H(35, 4, c1144h);
                    break;
                case "bbb":
                    c1144h = c1139c.f4241q ? AbstractC1131J.f4172i : AbstractC1131J.f4182s;
                    c1139c.m2059H(30, 5, c1144h);
                    break;
                case "aaa":
                    c1144h = c1139c.f4243s ? AbstractC1131J.f4172i : AbstractC1131J.f4178o;
                    c1139c.m2059H(31, 6, c1144h);
                    break;
                case "ddd":
                    c1144h = c1139c.f4242r ? AbstractC1131J.f4172i : AbstractC1131J.f4180q;
                    c1139c.m2059H(21, 7, c1144h);
                    break;
                case "ccc":
                    c1144h = c1139c.f4244t ? AbstractC1131J.f4172i : AbstractC1131J.f4179p;
                    c1139c.m2059H(19, 8, c1144h);
                    break;
                case "eee":
                    c1144h = c1139c.f4244t ? AbstractC1131J.f4172i : AbstractC1131J.f4179p;
                    c1139c.m2059H(61, 9, c1144h);
                    break;
                case "fff":
                    c1144h = c1139c.f4245u ? AbstractC1131J.f4172i : AbstractC1131J.f4181r;
                    c1139c.m2059H(20, 10, c1144h);
                    break;
                case "ggg":
                    c1144h = c1139c.f4246v ? AbstractC1131J.f4172i : AbstractC1131J.f4187x;
                    c1139c.m2059H(32, 11, c1144h);
                    break;
                case "hhh":
                    c1144h = c1139c.f4246v ? AbstractC1131J.f4172i : AbstractC1131J.f4188y;
                    c1139c.m2059H(33, 12, c1144h);
                    break;
                case "iii":
                    c1144h = c1139c.f4248x ? AbstractC1131J.f4172i : AbstractC1131J.f4160B;
                    c1139c.m2059H(60, 13, c1144h);
                    break;
                case "jjj":
                    c1144h = c1139c.f4249y ? AbstractC1131J.f4172i : AbstractC1131J.f4161C;
                    c1139c.m2059H(66, 14, c1144h);
                    break;
                case "kkk":
                    c1144h = c1139c.f4218A ? AbstractC1131J.f4172i : AbstractC1131J.f4189z;
                    c1139c.m2059H(121, 18, c1144h);
                    break;
                case "lll":
                    c1144h = c1139c.f4250z ? AbstractC1131J.f4172i : AbstractC1131J.f4183t;
                    c1139c.m2059H(104, 19, c1144h);
                    break;
                case "mmm":
                    c1144h = c1139c.f4218A ? AbstractC1131J.f4172i : AbstractC1131J.f4184u;
                    c1139c.m2059H(119, 20, c1144h);
                    break;
                case "nnn":
                    c1144h = c1139c.f4219B ? AbstractC1131J.f4172i : AbstractC1131J.f4185v;
                    c1139c.m2059H(138, 21, c1144h);
                    break;
                default:
                    AbstractC1987w.m4069h("BillingClient", "Unsupported feature: ".concat(str));
                    c1144h = AbstractC1131J.f4186w;
                    c1139c.m2059H(34, 1, c1144h);
                    break;
            }
        } else {
            c1144h = AbstractC1131J.f4173j;
            if (c1144h.f4265a != 0) {
                c1139c.m2060I(2, 5, c1144h);
            } else {
                try {
                    int i4 = AbstractC1129H.f4157a;
                    c1139c.m2075q(AbstractC1129H.m2036c(5, EnumC1953k1.f6662j));
                } catch (Throwable th) {
                    AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
                }
            }
        }
        return c1144h.f4265a == 0;
    }

    /* JADX INFO: renamed from: c */
    public final C2073s m4303c(C2071q c2071q) {
        boolean z4;
        boolean z5;
        boolean z6;
        String str;
        int i4;
        CharSequence charSequence;
        boolean z7;
        int iOrdinal;
        if (this.f7145i == null) {
            throw m4301a();
        }
        String str2 = c2071q.f7163a;
        String str3 = c2071q.f7167e;
        String str4 = c2071q.f7166d;
        EnumC2049I enumC2049I = c2071q.f7164b;
        String str5 = c2071q.f7168f;
        String str6 = c2071q.f7165c;
        HashMap map = this.f7150n;
        C1150n c1150n = (C1150n) map.get(str2);
        if (c1150n == null) {
            throw new C2055a("NOT_FOUND", AbstractC0025a.m48j("Details for product ", str2, " are not available. It might because products were not fetched prior to the call. Please fetch the products first. An example of how to fetch the products could be found here: https://github.com/flutter/packages/blob/main/packages/in_app_purchase/in_app_purchase/README.md#loading-products-for-sale"), null);
        }
        ArrayList arrayList = c1150n.f4300j;
        if (arrayList != null) {
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    throw new C2055a("INVALID_OFFER_TOKEN", "Offer token " + str6 + " for product " + str2 + " is not valid. Make sure to only pass offer tokens that belong to the product. To obtain offer tokens for a product, fetch the products. An example of how to fetch the products could be found here: https://github.com/flutter/packages/blob/main/packages/in_app_purchase/in_app_purchase/README.md#loading-products-for-sale", null);
                }
                Object obj = arrayList.get(i5);
                i5++;
                C1149m c1149m = (C1149m) obj;
                if (str6 != null && str6.equals(c1149m.f4287c)) {
                    break;
                }
            }
        }
        EnumC2049I enumC2049I2 = f7144o;
        if (str5 == null && enumC2049I != enumC2049I2) {
            throw new C2055a("IN_APP_PURCHASE_REQUIRE_OLD_PRODUCT", "launchBillingFlow failed because oldProduct is null. You must provide a valid oldProduct in order to use a replacement mode.", null);
        }
        if (str5 != null && !map.containsKey(str5)) {
            throw new C2055a("IN_APP_PURCHASE_INVALID_OLD_PRODUCT", AbstractC0025a.m48j("Details for product ", str5, " are not available. It might because products were not fetched prior to the call. Please fetch the products first. An example of how to fetch the products could be found here: https://github.com/flutter/packages/blob/main/packages/in_app_purchase/in_app_purchase/README.md#loading-products-for-sale"), null);
        }
        if (this.f7147k == null) {
            throw new C2055a("ACTIVITY_UNAVAILABLE", AbstractC0025a.m48j("Details for product ", str2, " are not available. This method must be run with the app in foreground."), null);
        }
        C0072s c0072s = new C0072s(11, false);
        c0072s.f200j = c1150n;
        if (c1150n.m2087a() != null) {
            c1150n.m2087a().getClass();
            String str7 = c1150n.m2087a().f4275d;
            if (str7 != null) {
                c0072s.f201k = str7;
            }
        }
        if (str6 != null) {
            if (TextUtils.isEmpty(str6)) {
                throw new IllegalArgumentException("offerToken can not be empty");
            }
            c0072s.f201k = str6;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C1140d(c0072s));
        C1141e c1141e = new C1141e();
        c1141e.f4255c = 0;
        c1141e.f4254b = true;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        if (str4 == null || str4.isEmpty()) {
            str4 = null;
        }
        if (str3 == null || str3.isEmpty()) {
            str3 = null;
        }
        if (str5 != null && !str5.isEmpty() && (str = c2071q.f7169g) != null) {
            if (enumC2049I == enumC2049I2 || (iOrdinal = enumC2049I.ordinal()) == 0) {
                i4 = 0;
            } else if (iOrdinal != 1) {
                i4 = 2;
                if (iOrdinal != 2) {
                    i4 = 3;
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            i4 = 5;
                            if (iOrdinal != 5) {
                                throw new C0017c();
                            }
                        } else {
                            i4 = 6;
                        }
                    }
                }
            } else {
                i4 = 1;
            }
            if (TextUtils.isEmpty(str)) {
                charSequence = null;
                if (TextUtils.isEmpty(null)) {
                    z7 = false;
                }
                boolean zIsEmpty = TextUtils.isEmpty(charSequence);
                if (!z7 && !zIsEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (z7 && zIsEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                C1125D c1125d = new C1125D();
                c1125d.f4149b = str;
                c1125d.f4148a = i4;
                C1141e c1141e2 = new C1141e();
                c1141e2.f4253a = (String) c1125d.f4149b;
                c1141e2.f4255c = c1125d.f4148a;
                c1141e = c1141e2;
            } else {
                charSequence = null;
            }
            z7 = true;
            boolean zIsEmpty2 = TextUtils.isEmpty(charSequence);
            if (!z7) {
            }
            if (z7) {
            }
            C1125D c1125d2 = new C1125D();
            c1125d2.f4149b = str;
            c1125d2.f4148a = i4;
            C1141e c1141e3 = new C1141e();
            c1141e3.f4253a = (String) c1125d2.f4149b;
            c1141e3.f4255c = c1125d2.f4148a;
            c1141e = c1141e3;
        }
        C1139c c1139c = this.f7145i;
        Activity activity = this.f7147k;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        if (zIsEmpty3) {
            throw new IllegalArgumentException("Details of the products must be provided.");
        }
        int size2 = arrayList3.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList3.get(i6);
            i6++;
            if (((C1140d) obj2) == null) {
                throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
            }
        }
        C1142f c1142f = new C1142f();
        if (!zIsEmpty3) {
            z4 = false;
            if (!((C1140d) arrayList3.get(0)).f4251a.f4292b.optString("packageName").isEmpty()) {
                z5 = true;
            }
            c1142f.f4256a = z5;
            c1142f.f4257b = str4;
            c1142f.f4258c = str3;
            z6 = true;
            if (TextUtils.isEmpty(c1141e.f4253a) && TextUtils.isEmpty(null)) {
                z6 = false;
            }
            boolean zIsEmpty4 = TextUtils.isEmpty(null);
            if (!z6 && !zIsEmpty4) {
                throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
            }
            if (c1141e.f4254b && !z6 && zIsEmpty4) {
                throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
            }
            C1125D c1125d3 = new C1125D();
            c1125d3.f4149b = c1141e.f4253a;
            c1125d3.f4148a = c1141e.f4255c;
            c1142f.f4259d = c1125d3;
            c1142f.f4261f = new ArrayList();
            c1142f.f4260e = AbstractC1978t.m4041k(arrayList3);
            return AbstractC2686a.m5202q(c1139c.mo2031d(activity, c1142f));
        }
        z4 = false;
        z5 = z4;
        c1142f.f4256a = z5;
        c1142f.f4257b = str4;
        c1142f.f4258c = str3;
        z6 = true;
        if (TextUtils.isEmpty(c1141e.f4253a)) {
            z6 = false;
        }
        boolean zIsEmpty5 = TextUtils.isEmpty(null);
        if (!z6) {
        }
        if (c1141e.f4254b) {
        }
        C1125D c1125d4 = new C1125D();
        c1125d4.f4149b = c1141e.f4253a;
        c1125d4.f4148a = c1141e.f4255c;
        c1142f.f4259d = c1125d4;
        c1142f.f4261f = new ArrayList();
        c1142f.f4260e = AbstractC1978t.m4041k(arrayList3);
        return AbstractC2686a.m5202q(c1139c.mo2031d(activity, c1142f));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Context context;
        if (this.f7147k != activity || (context = this.f7148l) == null) {
            return;
        }
        ((Application) context).unregisterActivityLifecycleCallbacks(this);
        C1139c c1139c = this.f7145i;
        if (c1139c != null) {
            c1139c.mo2030c();
            this.f7145i = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
