package p068O1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.play_billing.AbstractBinderC1933e;
import com.google.android.gms.internal.play_billing.AbstractC1936f;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.EnumC1953k1;
import org.json.JSONException;
import org.json.JSONObject;
import p011C0.C0072s;
import p013C2.C0090P;
import p133e3.C2054N;
import p133e3.C2057c;
import p133e3.C2067m;
import p133e3.C2070p;
import p133e3.C2073s;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: O1.y */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC1161y extends AbstractBinderC1933e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f4328b = 0;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1130I f4329c;

    /* JADX INFO: renamed from: d */
    public final int f4330d;

    /* JADX INFO: renamed from: e */
    public final Object f4331e;

    public BinderC1161y(C0090P c0090p, C0072s c0072s, int i4) {
        super(0, "com.android.vending.billing.IInAppBillingCreateAlternativeBillingOnlyTokenCallback");
        this.f4331e = c0090p;
        this.f4329c = c0072s;
        this.f4330d = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractBinderC1933e
    /* JADX INFO: renamed from: g */
    public final boolean mo2019g(int i4, Parcel parcel, Parcel parcel2) {
        switch (this.f4328b) {
            case 0:
                if (i4 != 1) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundle = (Bundle) AbstractC1936f.m3976a(parcel);
                AbstractC1936f.m3977b(parcel);
                C0090P c0090p = (C0090P) this.f4331e;
                int i5 = this.f4330d;
                EnumC1953k1 enumC1953k1 = EnumC1953k1.f6662j;
                InterfaceC1130I interfaceC1130I = this.f4329c;
                if (bundle == null) {
                    C1144h c1144h = AbstractC1131J.f4171h;
                    ((C0072s) interfaceC1130I).m165u(AbstractC1129H.m2035b(71, 15, c1144h, null, enumC1953k1), i5);
                    c0090p.m176f(c1144h);
                    return true;
                }
                int iM4062a = AbstractC1987w.m4062a("BillingClient", bundle);
                C1144h c1144hM2037a = AbstractC1131J.m2037a(iM4062a, AbstractC1987w.m4067f("BillingClient", bundle));
                if (iM4062a != 0) {
                    AbstractC1987w.m4069h("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + iM4062a);
                    ((C0072s) interfaceC1130I).m165u(AbstractC1129H.m2035b(23, 15, c1144hM2037a, null, enumC1953k1), i5);
                    c0090p.m176f(c1144hM2037a);
                    return true;
                }
                try {
                    String strOptString = new JSONObject(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS")).optString("externalTransactionToken");
                    C2057c c2057c = (C2057c) c0090p.f262j;
                    C2073s c2073sM5202q = AbstractC2686a.m5202q(c1144hM2037a);
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    C2054N.m4296a(new C2067m(c2073sM5202q, strOptString), c2057c);
                    return true;
                } catch (JSONException e2) {
                    AbstractC1987w.m4070i("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e2);
                    C1144h c1144h2 = AbstractC1131J.f4171h;
                    ((C0072s) interfaceC1130I).m165u(AbstractC1129H.m2035b(72, 15, c1144h2, null, enumC1953k1), i5);
                    c0090p.m176f(c1144h2);
                    return true;
                }
            case 1:
                if (i4 != 1) {
                    return false;
                }
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle2 = (Bundle) AbstractC1936f.m3976a(parcel);
                AbstractC1936f.m3977b(parcel);
                C0090P c0090p2 = (C0090P) this.f4331e;
                int i6 = this.f4330d;
                EnumC1953k1 enumC1953k2 = EnumC1953k1.f6662j;
                InterfaceC1130I interfaceC1130I2 = this.f4329c;
                if (bundle2 != null) {
                    int iM4062a2 = AbstractC1987w.m4062a("BillingClient", bundle2);
                    String strM4067f = AbstractC1987w.m4067f("BillingClient", bundle2);
                    C1143g c1143gM2086a = C1144h.m2086a();
                    c1143gM2086a.f4262a = iM4062a2;
                    c1143gM2086a.f4263b = strM4067f;
                    if (iM4062a2 != 0) {
                        AbstractC1987w.m4069h("BillingClient", "getBillingConfig() failed. Response code: " + iM4062a2);
                        C1144h c1144hM2085a = c1143gM2086a.m2085a();
                        ((C0072s) interfaceC1130I2).m165u(AbstractC1129H.m2035b(23, 13, c1144hM2085a, null, enumC1953k2), i6);
                        c0090p2.m177g(c1144hM2085a);
                    } else if (bundle2.containsKey("BILLING_CONFIG")) {
                        try {
                            String strOptString2 = new JSONObject(bundle2.getString("BILLING_CONFIG")).optString("countryCode");
                            C1144h c1144hM2085a2 = c1143gM2086a.m2085a();
                            C2057c c2057c2 = (C2057c) c0090p2.f262j;
                            C2073s c2073sM5202q2 = AbstractC2686a.m5202q(c1144hM2085a2);
                            if (strOptString2 == null) {
                                strOptString2 = "";
                            }
                            C2054N.m4296a(new C2070p(c2073sM5202q2, strOptString2), c2057c2);
                        } catch (JSONException e4) {
                            AbstractC1987w.m4070i("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e4);
                            C1144h c1144h3 = AbstractC1131J.f4171h;
                            ((C0072s) interfaceC1130I2).m165u(AbstractC1129H.m2035b(65, 13, c1144h3, null, enumC1953k2), i6);
                            c0090p2.m177g(c1144h3);
                        }
                    } else {
                        AbstractC1987w.m4069h("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
                        c1143gM2086a.f4262a = 6;
                        C1144h c1144hM2085a3 = c1143gM2086a.m2085a();
                        ((C0072s) interfaceC1130I2).m165u(AbstractC1129H.m2035b(64, 13, c1144hM2085a3, null, enumC1953k2), i6);
                        c0090p2.m177g(c1144hM2085a3);
                    }
                    break;
                } else {
                    C1144h c1144h4 = AbstractC1131J.f4171h;
                    ((C0072s) interfaceC1130I2).m165u(AbstractC1129H.m2035b(63, 13, c1144h4, null, enumC1953k2), i6);
                    c0090p2.m177g(c1144h4);
                }
                parcel2.writeNoException();
                return true;
            default:
                if (i4 != 1) {
                    return false;
                }
                Parcelable.Creator creator3 = Bundle.CREATOR;
                Bundle bundle3 = (Bundle) AbstractC1936f.m3976a(parcel);
                AbstractC1936f.m3977b(parcel);
                C0090P c0090p3 = (C0090P) this.f4331e;
                int i7 = this.f4330d;
                EnumC1953k1 enumC1953k3 = EnumC1953k1.f6662j;
                InterfaceC1130I interfaceC1130I3 = this.f4329c;
                if (bundle3 == null) {
                    C1144h c1144h5 = AbstractC1131J.f4171h;
                    ((C0072s) interfaceC1130I3).m165u(AbstractC1129H.m2035b(67, 14, c1144h5, null, enumC1953k3), i7);
                    C2054N.m4296a(AbstractC2686a.m5202q(c1144h5), (C2057c) c0090p3.f262j);
                    return true;
                }
                int iM4062a3 = AbstractC1987w.m4062a("BillingClient", bundle3);
                C1144h c1144hM2037a2 = AbstractC1131J.m2037a(iM4062a3, AbstractC1987w.m4067f("BillingClient", bundle3));
                if (iM4062a3 != 0) {
                    AbstractC1987w.m4069h("BillingClient", "isAlternativeBillingOnlyAvailableAsync() failed. Response code: " + iM4062a3);
                    ((C0072s) interfaceC1130I3).m165u(AbstractC1129H.m2035b(23, 14, c1144hM2037a2, null, enumC1953k3), i7);
                }
                C2054N.m4296a(AbstractC2686a.m5202q(c1144hM2037a2), (C2057c) c0090p3.f262j);
                return true;
        }
    }

    public BinderC1161y(C0090P c0090p, C0072s c0072s, int i4, byte b4) {
        super(0, "com.android.vending.billing.IInAppBillingGetBillingConfigCallback");
        this.f4331e = c0090p;
        this.f4329c = c0072s;
        this.f4330d = i4;
    }

    public BinderC1161y(C0090P c0090p, C0072s c0072s, int i4, char c2) {
        super(0, "com.android.vending.billing.IInAppBillingIsAlternativeBillingOnlyAvailableCallback");
        this.f4331e = c0090p;
        this.f4329c = c0072s;
        this.f4330d = i4;
    }
}
