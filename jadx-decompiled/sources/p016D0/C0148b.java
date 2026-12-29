package p016D0;

import p005B.AbstractC0025a;
import p021E0.C0405b;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0148b {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f404e = 0;

    /* JADX INFO: renamed from: a */
    public final boolean f405a;

    /* JADX INFO: renamed from: b */
    public final int f406b;

    /* JADX INFO: renamed from: c */
    public final int f407c;

    /* JADX INFO: renamed from: d */
    public final C0405b f408d;

    static {
        new C0148b();
    }

    public C0148b() {
        C0405b c0405b = C0405b.f1965k;
        this.f405a = true;
        this.f406b = 1;
        this.f407c = 1;
        this.f408d = c0405b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0148b)) {
            return false;
        }
        C0148b c0148b = (C0148b) obj;
        c0148b.getClass();
        return this.f405a == c0148b.f405a && this.f406b == c0148b.f406b && this.f407c == c0148b.f407c && AbstractC3284h.m5894a(this.f408d, c0148b.f408d);
    }

    public final int hashCode() {
        return this.f408d.f1966i.hashCode() + AbstractC0025a.m40b(this.f407c, AbstractC0025a.m40b(this.f406b, AbstractC1489d.m2662l(AbstractC0025a.m40b(0, Boolean.hashCode(false) * 31, 31), 31, this.f405a), 31), 961);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ImeOptions(singleLine=false, capitalization=");
        String str2 = "None";
        sb.append((Object) "None");
        sb.append(", autoCorrect=");
        sb.append(this.f405a);
        sb.append(", keyboardType=");
        int i4 = this.f406b;
        if (i4 == 0) {
            str = "Unspecified";
        } else if (i4 == 1) {
            str = "Text";
        } else if (i4 == 2) {
            str = "Ascii";
        } else if (i4 == 3) {
            str = "Number";
        } else if (i4 == 4) {
            str = "Phone";
        } else if (i4 == 5) {
            str = "Uri";
        } else if (i4 == 6) {
            str = "Email";
        } else if (i4 == 7) {
            str = "Password";
        } else if (i4 == 8) {
            str = "NumberPassword";
        } else {
            str = i4 == 9 ? "Decimal" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", imeAction=");
        int i5 = this.f407c;
        if (i5 == -1) {
            str2 = "Unspecified";
        } else if (i5 != 0) {
            if (i5 == 1) {
                str2 = "Default";
            } else if (i5 == 2) {
                str2 = "Go";
            } else if (i5 == 3) {
                str2 = "Search";
            } else if (i5 == 4) {
                str2 = "Send";
            } else if (i5 == 5) {
                str2 = "Previous";
            } else if (i5 == 6) {
                str2 = "Next";
            } else {
                str2 = i5 == 7 ? "Done" : "Invalid";
            }
        }
        sb.append((Object) str2);
        sb.append(", platformImeOptions=null, hintLocales=");
        sb.append(this.f408d);
        sb.append(')');
        return sb.toString();
    }
}
