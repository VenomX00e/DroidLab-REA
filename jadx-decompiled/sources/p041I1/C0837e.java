package p041I1;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import p010C.C0051g;
import p022E1.C0407a;
import p027F1.AbstractC0462e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0837e {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f3270a;

    /* JADX INFO: renamed from: b */
    public final C0407a f3271b;

    /* JADX INFO: renamed from: c */
    public final C0407a f3272c;

    public C0837e(ClassLoader classLoader, C0407a c0407a) {
        this.f3270a = classLoader;
        this.f3271b = c0407a;
        this.f3272c = new C0407a(classLoader);
    }

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent m1620a() {
        C0407a c0407a = this.f3272c;
        c0407a.getClass();
        boolean zM1621b = false;
        try {
            AbstractC3284h.m5897d(c0407a.f1969a.loadClass("androidx.window.extensions.WindowExtensionsProvider"), "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
            if (AbstractC3457a.m6029X("WindowExtensionsProvider#getWindowExtensions is not valid", new C0051g(4, c0407a)) && AbstractC3457a.m6029X("WindowExtensions#getWindowLayoutComponent is not valid", new C0836d(this, 3)) && AbstractC3457a.m6029X("FoldingFeature class is not valid", new C0836d(this, 0))) {
                int iM1051a = AbstractC0462e.m1051a();
                if (iM1051a == 1) {
                    zM1621b = m1621b();
                } else if (2 <= iM1051a && iM1051a <= Integer.MAX_VALUE && m1621b()) {
                    if (AbstractC3457a.m6029X("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new C0836d(this, 2))) {
                        zM1621b = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zM1621b) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1621b() {
        return AbstractC3457a.m6029X("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new C0836d(this, 1));
    }
}
