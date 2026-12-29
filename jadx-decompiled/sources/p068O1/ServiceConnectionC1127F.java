package p068O1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.play_billing.AbstractBinderC1942h;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1939g;
import com.google.android.gms.internal.play_billing.InterfaceC1945i;

/* JADX INFO: renamed from: O1.F */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC1127F implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1128G f4151a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC1945i c1939g;
        AbstractC1987w.m4068g("BillingClientTesting", "Billing Override Service connected.");
        C1128G c1128g = this.f4151a;
        int i4 = AbstractBinderC1942h.f6653b;
        if (iBinder == null) {
            c1939g = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
            c1939g = iInterfaceQueryLocalInterface instanceof InterfaceC1945i ? (InterfaceC1945i) iInterfaceQueryLocalInterface : new C1939g(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", 0);
        }
        c1128g.f4154J = c1939g;
        c1128g.f4153I = 2;
        c1128g.m2025Q(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC1987w.m4069h("BillingClientTesting", "Billing Override Service disconnected.");
        C1128G c1128g = this.f4151a;
        c1128g.f4154J = null;
        c1128g.f4153I = 0;
    }
}
