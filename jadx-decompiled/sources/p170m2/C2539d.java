package p170m2;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC1859a;
import p074P2.C1235d;
import p146h2.C2144c;
import p155j2.C2326k;
import p160k2.C2425j;
import p197s2.AbstractC3063b;

/* JADX INFO: renamed from: m2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2539d extends AbstractC1859a {

    /* JADX INFO: renamed from: y */
    public final C2425j f8776y;

    public C2539d(Context context, Looper looper, C1235d c1235d, C2425j c2425j, C2326k c2326k, C2326k c2326k2) {
        super(context, looper, 270, c1235d, c2326k, c2326k2);
        this.f8776y = c2425j;
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: d */
    public final int mo4397d() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: l */
    public final IInterface mo3795l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof C2536a ? (C2536a) iInterfaceQueryLocalInterface : new C2536a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 1);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: m */
    public final C2144c[] mo3796m() {
        return AbstractC3063b.f10513b;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: n */
    public final Bundle mo3797n() {
        this.f8776y.getClass();
        return new Bundle();
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: p */
    public final String mo3799p() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: q */
    public final String mo3800q() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: r */
    public final boolean mo3801r() {
        return true;
    }
}
