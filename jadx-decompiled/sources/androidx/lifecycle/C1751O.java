package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import p010C.C0051g;
import p152i3.C2243j;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;
import p229z1.C3493e;
import p229z1.InterfaceC3492d;

/* JADX INFO: renamed from: androidx.lifecycle.O */
/* JADX INFO: loaded from: classes.dex */
public final class C1751O implements InterfaceC3492d {

    /* JADX INFO: renamed from: a */
    public final C3493e f6089a;

    /* JADX INFO: renamed from: b */
    public boolean f6090b;

    /* JADX INFO: renamed from: c */
    public Bundle f6091c;

    /* JADX INFO: renamed from: d */
    public final C2243j f6092d;

    public C1751O(C3493e c3493e, InterfaceC1759X interfaceC1759X) {
        AbstractC3284h.m5898e(c3493e, "savedStateRegistry");
        this.f6089a = c3493e;
        this.f6092d = AbstractC2686a.m5179I(new C0051g(12, interfaceC1759X));
    }

    @Override // p229z1.InterfaceC3492d
    /* JADX INFO: renamed from: a */
    public final Bundle mo3572a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f6091c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((C1752P) this.f6092d.getValue()).f6093b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleMo3572a = ((C1747K) entry.getValue()).f6082e.mo3572a();
            if (!AbstractC3284h.m5894a(bundleMo3572a, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleMo3572a);
            }
        }
        this.f6090b = false;
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public final void m3583b() {
        if (this.f6090b) {
            return;
        }
        Bundle bundleM6117a = this.f6089a.m6117a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f6091c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleM6117a != null) {
            bundle.putAll(bundleM6117a);
        }
        this.f6091c = bundle;
        this.f6090b = true;
    }
}
