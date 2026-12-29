package p027F1;

import androidx.window.extensions.WindowExtensionsProvider;
import p216w3.AbstractC3296t;

/* JADX INFO: renamed from: F1.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0462e {
    static {
        AbstractC3296t.m5905a(AbstractC0462e.class).m5890b();
    }

    /* JADX INFO: renamed from: a */
    public static int m1051a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return 0;
        }
    }
}
