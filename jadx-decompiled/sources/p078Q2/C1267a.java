package p078Q2;

import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: Q2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1267a {

    /* JADX INFO: renamed from: a */
    public final String f4602a;

    /* JADX INFO: renamed from: b */
    public final String f4603b;

    /* JADX INFO: renamed from: c */
    public final String f4604c;

    public C1267a(String str, String str2) {
        this.f4602a = str;
        this.f4603b = null;
        this.f4604c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1267a.class != obj.getClass()) {
            return false;
        }
        C1267a c1267a = (C1267a) obj;
        if (this.f4602a.equals(c1267a.f4602a)) {
            return this.f4604c.equals(c1267a.f4604c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4604c.hashCode() + (this.f4602a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DartEntrypoint( bundle path: ");
        sb.append(this.f4602a);
        sb.append(", function: ");
        return AbstractC1489d.m2667q(sb, this.f4604c, " )");
    }

    public C1267a(String str, String str2, String str3) {
        this.f4602a = str;
        this.f4603b = str2;
        this.f4604c = str3;
    }
}
