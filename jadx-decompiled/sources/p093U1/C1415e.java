package p093U1;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
import p011C0.C0072s;

/* JADX INFO: renamed from: U1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1415e {

    /* JADX INFO: renamed from: a */
    public final C0072s f5020a;

    /* JADX INFO: renamed from: b */
    public final C1414d f5021b;

    /* JADX INFO: renamed from: c */
    public final HashMap f5022c;

    public C1415e(Context context, C1414d c1414d) {
        C0072s c0072s = new C0072s(context);
        this.f5022c = new HashMap();
        this.f5020a = c0072s;
        this.f5021b = c1414d;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC1416f m2508a(String str) {
        if (this.f5022c.containsKey(str)) {
            return (InterfaceC1416f) this.f5022c.get(str);
        }
        CctBackendFactory cctBackendFactoryM159m = this.f5020a.m159m(str);
        if (cctBackendFactoryM159m == null) {
            return null;
        }
        C1414d c1414d = this.f5021b;
        InterfaceC1416f interfaceC1416fCreate = cctBackendFactoryM159m.create(new C1412b(c1414d.f5017a, c1414d.f5018b, c1414d.f5019c, str));
        this.f5022c.put(str, interfaceC1416fCreate);
        return interfaceC1416fCreate;
    }
}
