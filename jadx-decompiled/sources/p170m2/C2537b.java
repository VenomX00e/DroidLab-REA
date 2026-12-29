package p170m2;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import p074P2.C1235d;
import p111a.AbstractC1541a;
import p151i2.InterfaceC2225c;
import p151i2.InterfaceC2229g;
import p151i2.InterfaceC2230h;
import p155j2.C2326k;
import p159k1.C2412i;
import p160k2.C2425j;
import p190r.AbstractC2864i;
import p193r2.C3003d;
import p215w2.C3272a;

/* JADX INFO: renamed from: m2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2537b extends AbstractC1541a {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f8774b;

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: q */
    public InterfaceC2225c mo2852q(Context context, Looper looper, C1235d c1235d, Object obj, InterfaceC2229g interfaceC2229g, InterfaceC2230h interfaceC2230h) {
        switch (this.f8774b) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                c1235d.getClass();
                Integer num = (Integer) c1235d.f4539f;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new C3272a(context, looper, c1235d, bundle, interfaceC2229g, interfaceC2230h);
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                throw AbstractC2864i.m5504b(obj);
            default:
                return super.mo2852q(context, looper, c1235d, obj, interfaceC2229g, interfaceC2230h);
        }
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: r */
    public InterfaceC2225c mo2853r(Context context, Looper looper, C1235d c1235d, Object obj, C2326k c2326k, C2326k c2326k2) {
        switch (this.f8774b) {
            case 0:
                return new C2539d(context, looper, c1235d, (C2425j) obj, c2326k, c2326k2);
            case 1:
                return new C3003d(context, looper, 258, c1235d, c2326k, c2326k2);
            default:
                return super.mo2853r(context, looper, c1235d, obj, c2326k, c2326k2);
        }
    }
}
