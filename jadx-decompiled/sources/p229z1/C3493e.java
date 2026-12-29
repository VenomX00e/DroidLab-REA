package p229z1;

import android.os.Bundle;
import androidx.lifecycle.C1771k;
import java.util.Iterator;
import java.util.Map;
import p172n.C2551b;
import p172n.C2552c;
import p172n.C2555f;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: z1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3493e {

    /* JADX INFO: renamed from: b */
    public boolean f11812b;

    /* JADX INFO: renamed from: c */
    public Bundle f11813c;

    /* JADX INFO: renamed from: d */
    public boolean f11814d;

    /* JADX INFO: renamed from: e */
    public C3489a f11815e;

    /* JADX INFO: renamed from: a */
    public final C2555f f11811a = new C2555f();

    /* JADX INFO: renamed from: f */
    public boolean f11816f = true;

    /* JADX INFO: renamed from: a */
    public final Bundle m6117a(String str) {
        AbstractC3284h.m5898e(str, "key");
        if (!this.f11814d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f11813c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.f11813c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f11813c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f11813c = null;
        return bundle2;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC3492d m6118b() {
        String str;
        InterfaceC3492d interfaceC3492d;
        Iterator it = this.f11811a.iterator();
        do {
            C2551b c2551b = (C2551b) it;
            if (!c2551b.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) c2551b.next();
            AbstractC3284h.m5897d(entry, "components");
            str = (String) entry.getKey();
            interfaceC3492d = (InterfaceC3492d) entry.getValue();
        } while (!AbstractC3284h.m5894a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return interfaceC3492d;
    }

    /* JADX INFO: renamed from: c */
    public final void m6119c(String str, InterfaceC3492d interfaceC3492d) {
        Object obj;
        AbstractC3284h.m5898e(interfaceC3492d, "provider");
        C2555f c2555f = this.f11811a;
        C2552c c2552cMo4958b = c2555f.mo4958b(str);
        if (c2552cMo4958b != null) {
            obj = c2552cMo4958b.f8789j;
        } else {
            C2552c c2552c = new C2552c(str, interfaceC3492d);
            c2555f.f8798l++;
            C2552c c2552c2 = c2555f.f8796j;
            if (c2552c2 == null) {
                c2555f.f8795i = c2552c;
                c2555f.f8796j = c2552c;
            } else {
                c2552c2.f8790k = c2552c;
                c2552c.f8791l = c2552c2;
                c2555f.f8796j = c2552c;
            }
            obj = null;
        }
        if (((InterfaceC3492d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6120d() {
        if (!this.f11816f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        C3489a c3489a = this.f11815e;
        if (c3489a == null) {
            c3489a = new C3489a(this);
        }
        this.f11815e = c3489a;
        try {
            C1771k.class.getDeclaredConstructor(null);
            C3489a c3489a2 = this.f11815e;
            if (c3489a2 != null) {
                c3489a2.f11808a.add(C1771k.class.getName());
            }
        } catch (NoSuchMethodException e2) {
            throw new IllegalArgumentException("Class " + C1771k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
        }
    }
}
