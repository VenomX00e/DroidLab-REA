package p146h2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p017D1.C0153a;
import p110Z2.C1522a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: h2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2144c extends AbstractC2526a {
    public static final Parcelable.Creator<C2144c> CREATOR = new C0153a(10);

    /* JADX INFO: renamed from: i */
    public final String f7408i;

    /* JADX INFO: renamed from: j */
    public final int f7409j;

    /* JADX INFO: renamed from: k */
    public final long f7410k;

    public C2144c(long j4, String str, int i4) {
        this.f7408i = str;
        this.f7409j = i4;
        this.f7410k = j4;
    }

    /* JADX INFO: renamed from: a */
    public final long m4326a() {
        long j4 = this.f7410k;
        return j4 == -1 ? this.f7409j : j4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2144c) {
            C2144c c2144c = (C2144c) obj;
            String str = this.f7408i;
            if (((str != null && str.equals(c2144c.f7408i)) || (str == null && c2144c.f7408i == null)) && m4326a() == c2144c.m4326a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7408i, Long.valueOf(m4326a())});
    }

    public final String toString() {
        C1522a c1522a = new C1522a(13, this);
        c1522a.m2765w(this.f7408i, "name");
        c1522a.m2765w(Long.valueOf(m4326a()), "version");
        return c1522a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4622u(parcel, 1, this.f7408i);
        AbstractC2360w.m4627z(parcel, 2, 4);
        parcel.writeInt(this.f7409j);
        long jM4326a = m4326a();
        AbstractC2360w.m4627z(parcel, 3, 8);
        parcel.writeLong(jM4326a);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }

    public C2144c(String str, long j4) {
        this.f7408i = str;
        this.f7410k = j4;
        this.f7409j = -1;
    }
}
