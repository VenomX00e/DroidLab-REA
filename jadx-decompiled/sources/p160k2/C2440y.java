package p160k2;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: k2.y */
/* JADX INFO: loaded from: classes.dex */
public final class C2440y {

    /* JADX INFO: renamed from: d */
    public static final Uri f8451d = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a */
    public final String f8452a;

    /* JADX INFO: renamed from: b */
    public final String f8453b;

    /* JADX INFO: renamed from: c */
    public final boolean f8454c;

    public C2440y(String str, boolean z4) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        this.f8452a = str;
        if (TextUtils.isEmpty("com.google.android.gms")) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        this.f8453b = "com.google.android.gms";
        this.f8454c = z4;
    }

    /* JADX INFO: renamed from: a */
    public final Intent m4776a(Context context) {
        Bundle bundleCall;
        Intent intent = null;
        String str = this.f8452a;
        if (str == null) {
            return new Intent().setComponent(null);
        }
        if (this.f8454c) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", str);
            try {
                bundleCall = context.getContentResolver().call(f8451d, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e2) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e2.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
            }
        }
        return intent == null ? new Intent(str).setPackage(this.f8453b) : intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2440y)) {
            return false;
        }
        C2440y c2440y = (C2440y) obj;
        return AbstractC2433r.m4775d(this.f8452a, c2440y.f8452a) && AbstractC2433r.m4775d(this.f8453b, c2440y.f8453b) && AbstractC2433r.m4775d(null, null) && this.f8454c == c2440y.f8454c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8452a, this.f8453b, null, 4225, Boolean.valueOf(this.f8454c)});
    }

    public final String toString() {
        String str = this.f8452a;
        if (str != null) {
            return str;
        }
        AbstractC2433r.m4773b(null);
        throw null;
    }
}
