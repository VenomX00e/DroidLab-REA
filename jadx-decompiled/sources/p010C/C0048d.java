package p010C;

import p011C0.InterfaceC0057d;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p111a.AbstractC1541a;
import p223y0.C3382A;
import p223y0.C3385a;
import p223y0.InterfaceC3396l;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0048d {

    /* JADX INFO: renamed from: a */
    public String f127a;

    /* JADX INFO: renamed from: b */
    public C3382A f128b;

    /* JADX INFO: renamed from: c */
    public InterfaceC0057d f129c;

    /* JADX INFO: renamed from: d */
    public int f130d;

    /* JADX INFO: renamed from: e */
    public boolean f131e;

    /* JADX INFO: renamed from: f */
    public int f132f;

    /* JADX INFO: renamed from: g */
    public int f133g;

    /* JADX INFO: renamed from: i */
    public InterfaceC0906b f135i;

    /* JADX INFO: renamed from: j */
    public C3385a f136j;

    /* JADX INFO: renamed from: k */
    public boolean f137k;

    /* JADX INFO: renamed from: m */
    public C0046b f139m;

    /* JADX INFO: renamed from: n */
    public InterfaceC3396l f140n;

    /* JADX INFO: renamed from: o */
    public EnumC0914j f141o;

    /* JADX INFO: renamed from: h */
    public long f134h = AbstractC0045a.f115a;

    /* JADX INFO: renamed from: l */
    public long f138l = AbstractC3457a.m6040e(0, 0);

    /* JADX INFO: renamed from: p */
    public long f142p = AbstractC1541a.m2795A(0, 0, 0, 0);

    public C0048d(String str, C3382A c3382a, InterfaceC0057d interfaceC0057d, int i4, boolean z4, int i5, int i6) {
        this.f127a = str;
        this.f128b = c3382a;
        this.f129c = interfaceC0057d;
        this.f130d = i4;
        this.f131e = z4;
        this.f132f = i5;
        this.f133g = i6;
    }

    /* JADX INFO: renamed from: a */
    public final void m134a(InterfaceC0906b interfaceC0906b) {
        long jM133a;
        InterfaceC0906b interfaceC0906b2 = this.f135i;
        if (interfaceC0906b != null) {
            int i4 = AbstractC0045a.f116b;
            jM133a = AbstractC0045a.m133a(interfaceC0906b.mo1705a(), interfaceC0906b.mo1707k());
        } else {
            jM133a = AbstractC0045a.f115a;
        }
        if (interfaceC0906b2 == null) {
            this.f135i = interfaceC0906b;
            this.f134h = jM133a;
            return;
        }
        if (interfaceC0906b == null || this.f134h != jM133a) {
            this.f135i = interfaceC0906b;
            this.f134h = jM133a;
            this.f136j = null;
            this.f140n = null;
            this.f141o = null;
            this.f142p = AbstractC1541a.m2795A(0, 0, 0, 0);
            this.f138l = AbstractC3457a.m6040e(0, 0);
            this.f137k = false;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.f136j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        long j4 = this.f134h;
        int i4 = AbstractC0045a.f116b;
        sb.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j4 >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j4 & 4294967295L)) + ')'));
        sb.append(')');
        return sb.toString();
    }
}
