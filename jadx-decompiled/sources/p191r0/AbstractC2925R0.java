package p191r0;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.lightsourcelabs.droidlab.R;
import java.util.LinkedHashMap;
import p003A2.C0020c;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p029F3.C0603m0;
import p035H.AbstractC0747t;
import p038H3.AbstractC0777j;
import p038H3.C0770c;
import p043I3.AbstractC0860G;
import p043I3.C0867N;
import p043I3.InterfaceC0868O;
import p053K3.AbstractC0994n;
import p053K3.C0983c;
import p061M3.C1090e;
import p069O2.C1173j;
import p080R0.AbstractC1312d;
import p163l0.AbstractC2517d;

/* JADX INFO: renamed from: r0.R0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2925R0 {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashMap f10033a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0868O m5582a(Context context) {
        InterfaceC0868O interfaceC0868O;
        LinkedHashMap linkedHashMap = f10033a;
        synchronized (linkedHashMap) {
            try {
                Object objM1667i = linkedHashMap.get(context);
                if (objM1667i == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    C0770c c0770cM1561a = AbstractC0777j.m1561a(-1, 6, null);
                    C0020c c0020c = new C0020c(new C2924Q0(contentResolver, uriFor, new C1173j(c0770cM1561a, AbstractC1312d.m2382j(Looper.getMainLooper()), 3), c0770cM1561a, context, null));
                    C0603m0 c0603m0M1200c = AbstractC0624y.m1200c();
                    C1090e c1090e = AbstractC0557E.f2515a;
                    objM1667i = AbstractC0860G.m1667i(c0020c, new C0983c(AbstractC2517d.m4923p(c0603m0M1200c, AbstractC0994n.f3799a)), new C0867N(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objM1667i);
                }
                interfaceC0868O = (InterfaceC0868O) objM1667i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC0868O;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC0747t m5583b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC0747t) {
            return (AbstractC0747t) tag;
        }
        return null;
    }
}
