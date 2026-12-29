package p068O1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.internal.play_billing.AbstractC1967p0;
import com.google.android.gms.internal.play_billing.AbstractC1978t;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1899O0;
import com.google.android.gms.internal.play_billing.C1935e1;
import com.google.android.gms.internal.play_billing.C1972r;
import com.google.android.gms.internal.play_billing.C1990x;
import com.google.android.gms.internal.play_billing.EnumC1953k1;
import java.util.ArrayList;
import org.json.JSONException;
import p011C0.C0072s;
import p013C2.C0090P;
import p019D3.AbstractC0388i;
import p106Y2.C1496k;

/* JADX INFO: renamed from: O1.L */
/* JADX INFO: loaded from: classes.dex */
public final class C1133L extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public boolean f4192a;

    /* JADX INFO: renamed from: b */
    public final boolean f4193b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1134M f4194c;

    public C1133L(C1134M c1134m, boolean z4) {
        this.f4194c = c1134m;
        this.f4193b = z4;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m2039a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f4192a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f4193b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f4192a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m2040b(Context context) {
        if (!this.f4192a) {
            AbstractC1987w.m4069h("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.f4192a = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2041c(Bundle bundle, C1144h c1144h, int i4, EnumC1953k1 enumC1953k1, long j4, boolean z4) {
        AbstractC1967p0 abstractC1967p0M927Z;
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") == null) {
                ((C0072s) ((InterfaceC1130I) this.f4194c.f4199e)).m167w(AbstractC1129H.m2035b(23, i4, c1144h, null, enumC1953k1), j4, z4);
                return;
            }
            InterfaceC1130I interfaceC1130I = (InterfaceC1130I) this.f4194c.f4199e;
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i5 = AbstractC1967p0.f6692a;
            synchronized (AbstractC1967p0.class) {
                int i6 = AbstractC1967p0.f6692a;
                C1899O0 c1899o0 = C1899O0.f6595c;
                abstractC1967p0M927Z = AbstractC0388i.m927Z();
                int i7 = AbstractC1967p0.f6692a;
            }
            ((C0072s) interfaceC1130I).m167w(C1935e1.m3967n(byteArray, abstractC1967p0M927Z), j4, z4);
        } catch (Throwable unused) {
            AbstractC1987w.m4069h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022d  */
    /* JADX WARN: Code duplicated, block: B:102:0x023b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b4;
        EnumC1953k1 enumC1953k1;
        C1144h c1144hM4066e;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    b4 = 2;
                } else {
                    b4 = -1;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                b4 = 1;
            } else {
                b4 = -1;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            b4 = 0;
        } else {
            b4 = -1;
        }
        EnumC1953k1 enumC1953k2 = EnumC1953k1.f6664l;
        EnumC1953k1 enumC1953k3 = EnumC1953k1.f6663k;
        EnumC1953k1 enumC1953k4 = EnumC1953k1.f6665m;
        if (b4 == 0) {
            enumC1953k1 = enumC1953k3;
        } else if (b4 != 1) {
            enumC1953k1 = b4 != 2 ? EnumC1953k1.f6662j : enumC1953k4;
        } else {
            enumC1953k1 = enumC1953k2;
        }
        int i4 = (enumC1953k1.equals(enumC1953k2) || enumC1953k1.equals(enumC1953k4)) ? 2 : enumC1953k1.equals(enumC1953k3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        ArrayList arrayList = null;
        C1134M c1134m = this.f4194c;
        if (extras == null) {
            AbstractC1987w.m4069h("BillingBroadcastManager", "Bundle is null.");
            InterfaceC1130I interfaceC1130I = (InterfaceC1130I) c1134m.f4199e;
            C1144h c1144h = AbstractC1131J.f4171h;
            ((C0072s) interfaceC1130I).m164t(AbstractC1129H.m2035b(11, i4, c1144h, null, enumC1953k1));
            C1496k c1496k = (C1496k) c1134m.f4197c;
            if (c1496k != null) {
                c1496k.m2704y(c1144h, null);
                return;
            }
            return;
        }
        if (i4 == 2) {
            int i5 = AbstractC1987w.f6721a;
            C1143g c1143gM2086a = C1144h.m2086a();
            c1143gM2086a.f4262a = AbstractC1987w.m4062a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                AbstractC1987w.m4069h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    AbstractC1987w.m4068g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else {
                    if (obj instanceof Integer) {
                        iIntValue = ((Integer) obj).intValue();
                    } else {
                        AbstractC1987w.m4069h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                    }
                    c1143gM2086a.f4264c = iIntValue;
                    c1143gM2086a.f4263b = AbstractC1987w.m4067f("BillingBroadcastManager", intent.getExtras());
                    c1144hM4066e = c1143gM2086a.m2085a();
                }
            }
            iIntValue = 0;
            c1143gM2086a.f4264c = iIntValue;
            c1143gM2086a.f4263b = AbstractC1987w.m4067f("BillingBroadcastManager", intent.getExtras());
            c1144hM4066e = c1143gM2086a.m2085a();
        } else {
            c1144hM4066e = AbstractC1987w.m4066e(intent, "BillingBroadcastManager");
        }
        C1144h c1144h2 = c1144hM4066e;
        long j4 = extras.getLong("billingClientTransactionId", 0L);
        boolean z4 = extras.getBoolean("wasServiceAutoReconnected", false);
        if (enumC1953k1.equals(enumC1953k3) || enumC1953k1.equals(enumC1953k2)) {
            ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
            ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
            ArrayList arrayList2 = new ArrayList();
            if (stringArrayList == null || stringArrayList2 == null) {
                Purchase purchaseM4071j = AbstractC1987w.m4071j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
                if (purchaseM4071j == null) {
                    AbstractC1987w.m4068g("BillingHelper", "Couldn't find single purchase data as well.");
                } else {
                    arrayList2.add(purchaseM4071j);
                }
                if (c1144h2.f4265a == 0) {
                    ((C0072s) ((InterfaceC1130I) c1134m.f4199e)).m169y(AbstractC1129H.m2036c(i4, enumC1953k1), j4, z4);
                } else {
                    m2041c(extras, c1144h2, i4, enumC1953k1, j4, z4);
                }
                ((C1496k) c1134m.f4197c).m2704y(c1144h2, arrayList);
                return;
            }
            AbstractC1987w.m4068g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i6 = 0; i6 < stringArrayList.size() && i6 < stringArrayList2.size(); i6++) {
                Purchase purchaseM4071j2 = AbstractC1987w.m4071j(stringArrayList.get(i6), stringArrayList2.get(i6));
                if (purchaseM4071j2 != null) {
                    arrayList2.add(purchaseM4071j2);
                }
            }
            arrayList = arrayList2;
            if (c1144h2.f4265a == 0) {
                ((C0072s) ((InterfaceC1130I) c1134m.f4199e)).m169y(AbstractC1129H.m2036c(i4, enumC1953k1), j4, z4);
            } else {
                m2041c(extras, c1144h2, i4, enumC1953k1, j4, z4);
            }
            ((C1496k) c1134m.f4197c).m2704y(c1144h2, arrayList);
            return;
        }
        if (enumC1953k1.equals(enumC1953k4)) {
            if (c1144h2.f4265a != 0) {
                m2041c(extras, c1144h2, i4, enumC1953k1, j4, z4);
                C1496k c1496k2 = (C1496k) c1134m.f4197c;
                C1972r c1972r = AbstractC1978t.f6712j;
                c1496k2.m2704y(c1144h2, C1990x.f6726m);
                return;
            }
            c1134m.getClass();
            C1496k c1496k3 = (C1496k) c1134m.f4197c;
            InterfaceC1130I interfaceC1130I2 = (InterfaceC1130I) c1134m.f4199e;
            C0090P c0090p = (C0090P) c1134m.f4198d;
            if (c0090p == null) {
                AbstractC1987w.m4069h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                C1144h c1144h3 = AbstractC1131J.f4171h;
                ((C0072s) interfaceC1130I2).m167w(AbstractC1129H.m2035b(77, i4, c1144h3, null, enumC1953k1), j4, z4);
                C1972r c1972r2 = AbstractC1978t.f6712j;
                c1496k3.m2704y(c1144h3, C1990x.f6726m);
                return;
            }
            String string = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
            if (string == null) {
                AbstractC1987w.m4069h("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                C1144h c1144h4 = AbstractC1131J.f4171h;
                ((C0072s) interfaceC1130I2).m167w(AbstractC1129H.m2035b(16, i4, c1144h4, null, enumC1953k1), j4, z4);
                C1972r c1972r3 = AbstractC1978t.f6712j;
                c1496k3.m2704y(c1144h4, C1990x.f6726m);
                return;
            }
            try {
                c0090p.m179i(new C0072s(string));
                ((C0072s) interfaceC1130I2).m169y(AbstractC1129H.m2036c(i4, enumC1953k1), j4, z4);
            } catch (JSONException unused) {
                AbstractC1987w.m4069h("BillingBroadcastManager", "Error when parsing invalid user choice data: [" + string + "]");
                C1144h c1144h5 = AbstractC1131J.f4171h;
                ((C0072s) interfaceC1130I2).m167w(AbstractC1129H.m2035b(17, i4, c1144h5, null, enumC1953k1), j4, z4);
                C1972r c1972r4 = AbstractC1978t.f6712j;
                c1496k3.m2704y(c1144h5, C1990x.f6726m);
            }
        }
    }
}
