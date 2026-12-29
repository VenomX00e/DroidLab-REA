package p215w2;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC1859a;
import p074P2.C1235d;
import p151i2.InterfaceC2225c;
import p151i2.InterfaceC2229g;
import p151i2.InterfaceC2230h;

/* JADX INFO: renamed from: w2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3272a extends AbstractC1859a implements InterfaceC2225c {

    /* JADX INFO: renamed from: A */
    public final Bundle f11133A;

    /* JADX INFO: renamed from: B */
    public final Integer f11134B;

    /* JADX INFO: renamed from: y */
    public final boolean f11135y;

    /* JADX INFO: renamed from: z */
    public final C1235d f11136z;

    public C3272a(Context context, Looper looper, C1235d c1235d, Bundle bundle, InterfaceC2229g interfaceC2229g, InterfaceC2230h interfaceC2230h) {
        super(context, looper, 44, c1235d, interfaceC2229g, interfaceC2230h);
        this.f11135y = true;
        this.f11136z = c1235d;
        this.f11133A = bundle;
        this.f11134B = (Integer) c1235d.f4539f;
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: d */
    public final int mo4397d() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a, p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: i */
    public final boolean mo3792i() {
        return this.f11135y;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: l */
    public final IInterface mo3795l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof C3274c ? (C3274c) iInterfaceQueryLocalInterface : new C3274c(iBinder, "com.google.android.gms.signin.internal.ISignInService", 1);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: n */
    public final Bundle mo3797n() {
        C1235d c1235d = this.f11136z;
        boolean zEquals = this.f6475c.getPackageName().equals((String) c1235d.f4536c);
        Bundle bundle = this.f11133A;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) c1235d.f4536c);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: p */
    public final String mo3799p() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1859a
    /* JADX INFO: renamed from: q */
    public final String mo3800q() {
        return "com.google.android.gms.signin.service.START";
    }
}
