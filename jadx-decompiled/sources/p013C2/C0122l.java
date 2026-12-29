package p013C2;

import com.lightsourcelabs.droidlab.R;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: C2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0122l {

    /* JADX INFO: renamed from: a */
    public final String f360a;

    /* JADX INFO: renamed from: b */
    public final String f361b;

    /* JADX INFO: renamed from: c */
    public final String f362c;

    public C0122l(String str, String str2, String str3) {
        this.f360a = str;
        this.f361b = str2;
        this.f362c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0122l)) {
            return false;
        }
        C0122l c0122l = (C0122l) obj;
        return this.f360a.equals(c0122l.f360a) && this.f361b.equals(c0122l.f361b) && this.f362c.equals(c0122l.f362c);
    }

    public final int hashCode() {
        return AbstractC0025a.m40b(R.mipmap.launcher_icon, AbstractC0025a.m41c(AbstractC0025a.m41c(this.f360a.hashCode() * 31, 31, this.f361b), 31, this.f362c), 31);
    }

    public final String toString() {
        return AbstractC1489d.m2667q(AbstractC0025a.m52n("ShortcutItem(id=", this.f360a, ", title=", this.f361b, ", subtitle="), this.f362c, ", iconRes=2131492865, extraData=null)");
    }
}
