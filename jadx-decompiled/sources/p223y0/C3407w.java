package p223y0;

import java.util.List;
import p005B.AbstractC0025a;
import p011C0.InterfaceC0057d;
import p045J0.C0905a;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.w */
/* JADX INFO: loaded from: classes.dex */
public final class C3407w {

    /* JADX INFO: renamed from: a */
    public final C3387c f11586a;

    /* JADX INFO: renamed from: b */
    public final C3382A f11587b;

    /* JADX INFO: renamed from: c */
    public final List f11588c;

    /* JADX INFO: renamed from: d */
    public final int f11589d;

    /* JADX INFO: renamed from: e */
    public final boolean f11590e;

    /* JADX INFO: renamed from: f */
    public final int f11591f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC0906b f11592g;

    /* JADX INFO: renamed from: h */
    public final EnumC0914j f11593h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC0057d f11594i;

    /* JADX INFO: renamed from: j */
    public final long f11595j;

    public C3407w(C3387c c3387c, C3382A c3382a, List list, int i4, boolean z4, int i5, InterfaceC0906b interfaceC0906b, EnumC0914j enumC0914j, InterfaceC0057d interfaceC0057d, long j4) {
        this.f11586a = c3387c;
        this.f11587b = c3382a;
        this.f11588c = list;
        this.f11589d = i4;
        this.f11590e = z4;
        this.f11591f = i5;
        this.f11592g = interfaceC0906b;
        this.f11593h = enumC0914j;
        this.f11594i = interfaceC0057d;
        this.f11595j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3407w)) {
            return false;
        }
        C3407w c3407w = (C3407w) obj;
        return AbstractC3284h.m5894a(this.f11586a, c3407w.f11586a) && AbstractC3284h.m5894a(this.f11587b, c3407w.f11587b) && this.f11588c.equals(c3407w.f11588c) && this.f11589d == c3407w.f11589d && this.f11590e == c3407w.f11590e && this.f11591f == c3407w.f11591f && AbstractC3284h.m5894a(this.f11592g, c3407w.f11592g) && this.f11593h == c3407w.f11593h && AbstractC3284h.m5894a(this.f11594i, c3407w.f11594i) && C0905a.m1691b(this.f11595j, c3407w.f11595j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f11595j) + ((this.f11594i.hashCode() + ((this.f11593h.hashCode() + ((this.f11592g.hashCode() + AbstractC0025a.m40b(this.f11591f, AbstractC1489d.m2662l((((this.f11588c.hashCode() + ((this.f11587b.hashCode() + (this.f11586a.hashCode() * 31)) * 31)) * 31) + this.f11589d) * 31, 31, this.f11590e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.f11586a);
        sb.append(", style=");
        sb.append(this.f11587b);
        sb.append(", placeholders=");
        sb.append(this.f11588c);
        sb.append(", maxLines=");
        sb.append(this.f11589d);
        sb.append(", softWrap=");
        sb.append(this.f11590e);
        sb.append(", overflow=");
        int i4 = this.f11591f;
        if (i4 == 1) {
            str = "Clip";
        } else if (i4 == 2) {
            str = "Ellipsis";
        } else {
            str = i4 == 3 ? "Visible" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", density=");
        sb.append(this.f11592g);
        sb.append(", layoutDirection=");
        sb.append(this.f11593h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.f11594i);
        sb.append(", constraints=");
        sb.append((Object) C0905a.m1700k(this.f11595j));
        sb.append(')');
        return sb.toString();
    }
}
