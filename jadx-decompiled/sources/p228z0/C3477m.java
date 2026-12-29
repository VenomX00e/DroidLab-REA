package p228z0;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: renamed from: z0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3477m implements InterfaceC3483s {
    @Override // p228z0.InterfaceC3483s
    /* JADX INFO: renamed from: a */
    public StaticLayout mo6100a(C3484t c3484t) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(c3484t.f11773a, 0, c3484t.f11774b, c3484t.f11775c, c3484t.f11776d);
        builderObtain.setTextDirection(c3484t.f11777e);
        builderObtain.setAlignment(c3484t.f11778f);
        builderObtain.setMaxLines(c3484t.f11779g);
        builderObtain.setEllipsize(c3484t.f11780h);
        builderObtain.setEllipsizedWidth(c3484t.f11781i);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(c3484t.f11783k);
        builderObtain.setBreakStrategy(c3484t.f11784l);
        builderObtain.setHyphenationFrequency(c3484t.f11787o);
        builderObtain.setIndents(null, null);
        int i4 = Build.VERSION.SDK_INT;
        AbstractC3478n.m6101a(builderObtain, c3484t.f11782j);
        if (i4 >= 28) {
            AbstractC3479o.m6102a(builderObtain, true);
        }
        if (i4 >= 33) {
            AbstractC3481q.m6106b(builderObtain, c3484t.f11785m, c3484t.f11786n);
        }
        return builderObtain.build();
    }
}
