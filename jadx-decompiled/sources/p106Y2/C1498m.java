package p106Y2;

import java.util.HashMap;
import p078Q2.C1268b;
import p110Z2.C1530i;
import p110Z2.C1539r;

/* JADX INFO: renamed from: Y2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1498m {

    /* JADX INFO: renamed from: a */
    public final boolean f5216a;

    /* JADX INFO: renamed from: b */
    public byte[] f5217b;

    /* JADX INFO: renamed from: c */
    public final C1530i f5218c;

    /* JADX INFO: renamed from: d */
    public C1497l f5219d;

    /* JADX INFO: renamed from: e */
    public boolean f5220e;

    /* JADX INFO: renamed from: f */
    public boolean f5221f;

    public C1498m(C1268b c1268b, boolean z4) {
        C1530i c1530i = new C1530i(c1268b, "flutter/restoration", C1539r.f5329a);
        this.f5220e = false;
        this.f5221f = false;
        C1496k c1496k = new C1496k(2, this);
        this.f5218c = c1530i;
        this.f5216a = z4;
        c1530i.m2772c(c1496k);
    }

    /* JADX INFO: renamed from: a */
    public static HashMap m2710a(byte[] bArr) {
        HashMap map = new HashMap();
        map.put("enabled", Boolean.TRUE);
        map.put("data", bArr);
        return map;
    }
}
