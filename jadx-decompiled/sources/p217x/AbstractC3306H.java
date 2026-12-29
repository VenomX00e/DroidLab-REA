package p217x;

import android.os.Build;
import java.util.Locale;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: x.H */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3306H {

    /* JADX INFO: renamed from: a */
    public static final C3314g f11191a;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        f11191a = lowerCase.equals("robolectric") ? new C3314g() : null;
    }
}
