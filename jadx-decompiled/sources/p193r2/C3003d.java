package p193r2;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.AbstractC1859a;
import p146h2.C2144c;

/* JADX INFO: renamed from: r2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3003d extends AbstractC1859a {
    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: d */
    public final int mo4397d() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: l */
    public final /* synthetic */ IInterface mo3795l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
        return iInterfaceQueryLocalInterface instanceof C3004e ? (C3004e) iInterfaceQueryLocalInterface : new C3004e(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: m */
    public final C2144c[] mo3796m() {
        return AbstractC3001b.f10326d;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: p */
    public final String mo3799p() {
        return "com.google.android.gms.auth.blockstore.internal.IBlockstoreService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: q */
    public final String mo3800q() {
        return "com.google.android.gms.auth.blockstore.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: r */
    public final boolean mo3801r() {
        return true;
    }
}
