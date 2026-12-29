package p214w1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: renamed from: w1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3269j {

    /* JADX INFO: renamed from: a */
    public final int f11123a;

    /* JADX INFO: renamed from: b */
    public final int f11124b;

    /* JADX INFO: renamed from: c */
    public final long f11125c;

    /* JADX INFO: renamed from: d */
    public final long f11126d;

    public C3269j(int i4, int i5, long j4, long j5) {
        this.f11123a = i4;
        this.f11124b = i5;
        this.f11125c = j4;
        this.f11126d = j5;
    }

    /* JADX INFO: renamed from: a */
    public static C3269j m5883a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            C3269j c3269j = new C3269j(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return c3269j;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5884b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f11123a);
            dataOutputStream.writeInt(this.f11124b);
            dataOutputStream.writeLong(this.f11125c);
            dataOutputStream.writeLong(this.f11126d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C3269j)) {
            C3269j c3269j = (C3269j) obj;
            if (this.f11124b == c3269j.f11124b && this.f11125c == c3269j.f11125c && this.f11123a == c3269j.f11123a && this.f11126d == c3269j.f11126d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f11124b), Long.valueOf(this.f11125c), Integer.valueOf(this.f11123a), Long.valueOf(this.f11126d));
    }
}
