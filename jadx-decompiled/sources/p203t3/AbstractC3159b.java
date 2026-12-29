package p203t3;

import androidx.datastore.preferences.protobuf.C1711k;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import p110Z2.C1537p;
import p156j3.AbstractC2362y;
import p163l0.AbstractC2517d;
import p167m.C2528a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: t3.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3159b extends AbstractC2517d {
    /* JADX INFO: renamed from: s */
    public static void m5799s(File file, File file2) throws IOException {
        if (!file.exists()) {
            throw new C3158a(file, null, "The source file doesn't exist.");
        }
        if (file2.exists() && !file2.delete()) {
            throw new C3158a(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new C1711k(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                AbstractC2362y.m4636h(fileInputStream, fileOutputStream);
                fileOutputStream.close();
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C2528a.m4937f(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                C2528a.m4937f(fileInputStream, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static byte[] m5800t(File file) throws IOException {
        AbstractC3284h.m5898e(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i4 = (int) length;
            byte[] bArrCopyOf = new byte[i4];
            int i5 = i4;
            int i6 = 0;
            while (i5 > 0) {
                int i7 = fileInputStream.read(bArrCopyOf, i6, i5);
                if (i7 < 0) {
                    break;
                }
                i5 -= i7;
                i6 += i7;
            }
            if (i5 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
                AbstractC3284h.m5897d(bArrCopyOf, "copyOf(...)");
            } else {
                int i8 = fileInputStream.read();
                if (i8 != -1) {
                    C1537p c1537p = new C1537p(8193);
                    c1537p.write(i8);
                    AbstractC2362y.m4636h(fileInputStream, c1537p);
                    int size = c1537p.size() + i4;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrM2783b = c1537p.m2783b();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    AbstractC3284h.m5897d(bArrCopyOf, "copyOf(...)");
                    System.arraycopy(bArrM2783b, 0, bArrCopyOf, i4, c1537p.size());
                }
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C2528a.m4937f(fileInputStream, th);
                throw th2;
            }
        }
    }
}
