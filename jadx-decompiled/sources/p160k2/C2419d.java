package p160k2;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import p017D1.C0153a;
import p146h2.C2144c;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: k2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2419d extends AbstractC2526a {
    public static final Parcelable.Creator<C2419d> CREATOR = new C0153a(20);

    /* JADX INFO: renamed from: w */
    public static final Scope[] f8379w = new Scope[0];

    /* JADX INFO: renamed from: x */
    public static final C2144c[] f8380x = new C2144c[0];

    /* JADX INFO: renamed from: i */
    public final int f8381i;

    /* JADX INFO: renamed from: j */
    public final int f8382j;

    /* JADX INFO: renamed from: k */
    public final int f8383k;

    /* JADX INFO: renamed from: l */
    public String f8384l;

    /* JADX INFO: renamed from: m */
    public IBinder f8385m;

    /* JADX INFO: renamed from: n */
    public Scope[] f8386n;

    /* JADX INFO: renamed from: o */
    public Bundle f8387o;

    /* JADX INFO: renamed from: p */
    public Account f8388p;

    /* JADX INFO: renamed from: q */
    public C2144c[] f8389q;

    /* JADX INFO: renamed from: r */
    public C2144c[] f8390r;

    /* JADX INFO: renamed from: s */
    public final boolean f8391s;

    /* JADX INFO: renamed from: t */
    public final int f8392t;

    /* JADX INFO: renamed from: u */
    public boolean f8393u;

    /* JADX INFO: renamed from: v */
    public final String f8394v;

    public C2419d(int i4, int i5, int i6, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C2144c[] c2144cArr, C2144c[] c2144cArr2, boolean z4, int i7, boolean z5, String str2) {
        scopeArr = scopeArr == null ? f8379w : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        C2144c[] c2144cArr3 = f8380x;
        c2144cArr = c2144cArr == null ? c2144cArr3 : c2144cArr;
        c2144cArr2 = c2144cArr2 == null ? c2144cArr3 : c2144cArr2;
        this.f8381i = i4;
        this.f8382j = i5;
        this.f8383k = i6;
        if ("com.google.android.gms".equals(str)) {
            this.f8384l = "com.google.android.gms";
        } else {
            this.f8384l = str;
        }
        if (i4 < 2) {
            Account accountM4760a = null;
            if (iBinder != null) {
                int i8 = AbstractBinderC2416a.f8372b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface c2415c = iInterfaceQueryLocalInterface instanceof InterfaceC2420e ? (InterfaceC2420e) iInterfaceQueryLocalInterface : new C2415C(iBinder);
                if (c2415c != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            accountM4760a = ((C2415C) c2415c).m4760a();
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                        }
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th;
                    }
                }
            }
            this.f8388p = accountM4760a;
        } else {
            this.f8385m = iBinder;
            this.f8388p = account;
        }
        this.f8386n = scopeArr;
        this.f8387o = bundle;
        this.f8389q = c2144cArr;
        this.f8390r = c2144cArr2;
        this.f8391s = z4;
        this.f8392t = i7;
        this.f8393u = z5;
        this.f8394v = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        C0153a.m429a(this, parcel, i4);
    }
}
