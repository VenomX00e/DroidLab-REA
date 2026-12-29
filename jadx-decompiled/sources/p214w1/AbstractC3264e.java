package p214w1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import p106Y2.AbstractC1489d;
import p155j2.C2316a;

/* JADX INFO: renamed from: w1.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3264e {

    /* JADX INFO: renamed from: a */
    public static final C2316a f11112a = new C2316a(13);

    /* JADX INFO: renamed from: b */
    public static final byte[] f11113b = {112, 114, 111, 0};

    /* JADX INFO: renamed from: c */
    public static final byte[] f11114c = {112, 114, 109, 0};

    /* JADX INFO: renamed from: d */
    public static final byte[] f11115d = {48, 49, 53, 0};

    /* JADX INFO: renamed from: e */
    public static final byte[] f11116e = {48, 49, 48, 0};

    /* JADX INFO: renamed from: f */
    public static final byte[] f11117f = {48, 48, 57, 0};

    /* JADX INFO: renamed from: g */
    public static final byte[] f11118g = {48, 48, 53, 0};

    /* JADX INFO: renamed from: h */
    public static final byte[] f11119h = {48, 48, 49, 0};

    /* JADX INFO: renamed from: i */
    public static final byte[] f11120i = {48, 48, 49, 0};

    /* JADX INFO: renamed from: j */
    public static final byte[] f11121j = {48, 48, 50, 0};

    /* JADX INFO: renamed from: a */
    public static byte[] m5859a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m5860b(C3261b[] c3261bArr, byte[] bArr) throws IOException {
        int length = 0;
        for (C3261b c3261b : c3261bArr) {
            length += ((((c3261b.f11109g * 2) + 7) & (-8)) / 8) + (c3261b.f11107e * 2) + m5862d(c3261b.f11103a, c3261b.f11104b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + c3261b.f11108f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, f11117f)) {
            for (C3261b c3261b2 : c3261bArr) {
                m5874p(byteArrayOutputStream, c3261b2, m5862d(c3261b2.f11103a, c3261b2.f11104b, bArr));
                m5876r(byteArrayOutputStream, c3261b2);
                int[] iArr = c3261b2.f11110h;
                int length2 = iArr.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length2) {
                    int i6 = iArr[i4];
                    m5879u(byteArrayOutputStream, i6 - i5);
                    i4++;
                    i5 = i6;
                }
                m5875q(byteArrayOutputStream, c3261b2);
            }
        } else {
            for (C3261b c3261b3 : c3261bArr) {
                m5874p(byteArrayOutputStream, c3261b3, m5862d(c3261b3.f11103a, c3261b3.f11104b, bArr));
            }
            for (C3261b c3261b4 : c3261bArr) {
                m5876r(byteArrayOutputStream, c3261b4);
                int[] iArr2 = c3261b4.f11110h;
                int length3 = iArr2.length;
                int i7 = 0;
                int i8 = 0;
                while (i7 < length3) {
                    int i9 = iArr2[i7];
                    m5879u(byteArrayOutputStream, i9 - i8);
                    i7++;
                    i8 = i9;
                }
                m5875q(byteArrayOutputStream, c3261b4);
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5861c(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z4 = true;
        for (File file2 : fileArrListFiles) {
            z4 = m5861c(file2) && z4;
        }
        return z4;
    }

    /* JADX INFO: renamed from: d */
    public static String m5862d(String str, String str2, byte[] bArr) {
        byte[] bArr2 = f11119h;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f11118g;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                return AbstractC1489d.m2667q(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: e */
    public static void m5863e(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m5864f(InputStream inputStream, int i4) throws IOException {
        byte[] bArr = new byte[i4];
        int i5 = 0;
        while (i5 < i4) {
            int i6 = inputStream.read(bArr, i5, i4 - i5);
            if (i6 < 0) {
                throw new IllegalStateException(AbstractC1489d.m2665o(i4, "Not enough bytes to read: "));
            }
            i5 += i6;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: g */
    public static int[] m5865g(ByteArrayInputStream byteArrayInputStream, int i4) {
        int[] iArr = new int[i4];
        int iM5871m = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            iM5871m += (int) m5871m(byteArrayInputStream, 2);
            iArr[i5] = iM5871m;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m5866h(FileInputStream fileInputStream, int i4, int i5) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i5];
            byte[] bArr2 = new byte[2048];
            int i6 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i6 < i4) {
                int i7 = fileInputStream.read(bArr2);
                if (i7 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i4 + " bytes");
                }
                inflater.setInput(bArr2, 0, i7);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i5 - iInflate);
                    i6 += i7;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i6 == i4) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i4 + " actual=" + i6);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public static C3261b[] m5867i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C3261b[] c3261bArr) throws IOException {
        byte[] bArr3 = f11120i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f11121j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iM5871m = (int) m5871m(fileInputStream, 2);
            byte[] bArrM5866h = m5866h(fileInputStream, (int) m5871m(fileInputStream, 4), (int) m5871m(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM5866h);
            try {
                C3261b[] c3261bArrM5869k = m5869k(byteArrayInputStream, bArr2, iM5871m, c3261bArr);
                byteArrayInputStream.close();
                return c3261bArrM5869k;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f11115d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iM5871m2 = (int) m5871m(fileInputStream, 1);
        byte[] bArrM5866h2 = m5866h(fileInputStream, (int) m5871m(fileInputStream, 4), (int) m5871m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrM5866h2);
        try {
            C3261b[] c3261bArrM5868j = m5868j(byteArrayInputStream2, iM5871m2, c3261bArr);
            byteArrayInputStream2.close();
            return c3261bArrM5868j;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: j */
    public static C3261b[] m5868j(ByteArrayInputStream byteArrayInputStream, int i4, C3261b[] c3261bArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C3261b[0];
        }
        if (i4 != c3261bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i4];
        int[] iArr = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int iM5871m = (int) m5871m(byteArrayInputStream, 2);
            iArr[i5] = (int) m5871m(byteArrayInputStream, 2);
            strArr[i5] = new String(m5864f(byteArrayInputStream, iM5871m), StandardCharsets.UTF_8);
        }
        for (int i6 = 0; i6 < i4; i6++) {
            C3261b c3261b = c3261bArr[i6];
            if (!c3261b.f11104b.equals(strArr[i6])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i7 = iArr[i6];
            c3261b.f11107e = i7;
            c3261b.f11110h = m5865g(byteArrayInputStream, i7);
        }
        return c3261bArr;
    }

    /* JADX INFO: renamed from: k */
    public static C3261b[] m5869k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i4, C3261b[] c3261bArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new C3261b[0];
        }
        if (i4 != c3261bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i5 = 0; i5 < i4; i5++) {
            m5871m(byteArrayInputStream, 2);
            String str = new String(m5864f(byteArrayInputStream, (int) m5871m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jM5871m = m5871m(byteArrayInputStream, 4);
            int iM5871m = (int) m5871m(byteArrayInputStream, 2);
            C3261b c3261b = null;
            if (c3261bArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i6 = 0; i6 < c3261bArr.length; i6++) {
                    if (c3261bArr[i6].f11104b.equals(strSubstring)) {
                        c3261b = c3261bArr[i6];
                        break;
                    }
                }
            }
            if (c3261b == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            c3261b.f11106d = jM5871m;
            int[] iArrM5865g = m5865g(byteArrayInputStream, iM5871m);
            if (Arrays.equals(bArr, f11119h)) {
                c3261b.f11107e = iM5871m;
                c3261b.f11110h = iArrM5865g;
            }
        }
        return c3261bArr;
    }

    /* JADX INFO: renamed from: l */
    public static C3261b[] m5870l(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, f11116e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iM5871m = (int) m5871m(fileInputStream, 1);
        byte[] bArrM5866h = m5866h(fileInputStream, (int) m5871m(fileInputStream, 4), (int) m5871m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM5866h);
        try {
            C3261b[] c3261bArrM5872n = m5872n(byteArrayInputStream, str, iM5871m);
            byteArrayInputStream.close();
            return c3261bArrM5872n;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    public static long m5871m(InputStream inputStream, int i4) throws IOException {
        byte[] bArrM5864f = m5864f(inputStream, i4);
        long j4 = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            j4 += ((long) (bArrM5864f[i5] & 255)) << (i5 * 8);
        }
        return j4;
    }

    /* JADX INFO: renamed from: n */
    public static C3261b[] m5872n(ByteArrayInputStream byteArrayInputStream, String str, int i4) throws IOException {
        int i5 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new C3261b[0];
        }
        C3261b[] c3261bArr = new C3261b[i4];
        for (int i6 = 0; i6 < i4; i6++) {
            int iM5871m = (int) m5871m(byteArrayInputStream, 2);
            int iM5871m2 = (int) m5871m(byteArrayInputStream, 2);
            c3261bArr[i6] = new C3261b(str, new String(m5864f(byteArrayInputStream, iM5871m), StandardCharsets.UTF_8), m5871m(byteArrayInputStream, 4), iM5871m2, (int) m5871m(byteArrayInputStream, 4), (int) m5871m(byteArrayInputStream, 4), new int[iM5871m2], new TreeMap());
        }
        int i7 = 0;
        while (i7 < i4) {
            C3261b c3261b = c3261bArr[i7];
            int iAvailable = byteArrayInputStream.available();
            int i8 = c3261b.f11108f;
            int i9 = c3261b.f11109g;
            TreeMap treeMap = c3261b.f11111i;
            int i10 = iAvailable - i8;
            int iM5871m3 = i5;
            while (byteArrayInputStream.available() > i10) {
                iM5871m3 += (int) m5871m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iM5871m3), 1);
                int iM5871m4 = (int) m5871m(byteArrayInputStream, 2);
                while (iM5871m4 > 0) {
                    m5871m(byteArrayInputStream, 2);
                    int iM5871m5 = (int) m5871m(byteArrayInputStream, 1);
                    if (iM5871m5 != 6 && iM5871m5 != 7) {
                        while (iM5871m5 > 0) {
                            m5871m(byteArrayInputStream, 1);
                            int i11 = i5;
                            int i12 = i7;
                            for (int iM5871m6 = (int) m5871m(byteArrayInputStream, 1); iM5871m6 > 0; iM5871m6--) {
                                m5871m(byteArrayInputStream, 2);
                            }
                            iM5871m5--;
                            i5 = i11;
                            i7 = i12;
                        }
                    }
                    iM5871m4--;
                    i5 = i5;
                    i7 = i7;
                }
            }
            int i13 = i5;
            int i14 = i7;
            if (byteArrayInputStream.available() != i10) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            c3261b.f11110h = m5865g(byteArrayInputStream, c3261b.f11107e);
            BitSet bitSetValueOf = BitSet.valueOf(m5864f(byteArrayInputStream, (((i9 * 2) + 7) & (-8)) / 8));
            for (int i15 = i13; i15 < i9; i15++) {
                int i16 = bitSetValueOf.get(i15) ? 2 : i13;
                if (bitSetValueOf.get(i15 + i9)) {
                    i16 |= 4;
                }
                if (i16 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i15));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i13);
                    }
                    treeMap.put(Integer.valueOf(i15), Integer.valueOf(i16 | numValueOf.intValue()));
                }
            }
            i7 = i14 + 1;
            i5 = i13;
        }
        return c3261bArr;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m5873o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C3261b[] c3261bArr) throws IOException {
        long j4;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f11115d;
        int i4 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f11116e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrM5860b = m5860b(c3261bArr, bArr3);
                m5878t(byteArrayOutputStream, c3261bArr.length, 1);
                m5878t(byteArrayOutputStream, bArrM5860b.length, 4);
                byte[] bArrM5859a = m5859a(bArrM5860b);
                m5878t(byteArrayOutputStream, bArrM5859a.length, 4);
                byteArrayOutputStream.write(bArrM5859a);
                return true;
            }
            byte[] bArr4 = f11118g;
            if (Arrays.equals(bArr, bArr4)) {
                m5878t(byteArrayOutputStream, c3261bArr.length, 1);
                for (C3261b c3261b : c3261bArr) {
                    int size = c3261b.f11111i.size() * 4;
                    String strM5862d = m5862d(c3261b.f11103a, c3261b.f11104b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    m5879u(byteArrayOutputStream, strM5862d.getBytes(charset).length);
                    m5879u(byteArrayOutputStream, c3261b.f11110h.length);
                    m5878t(byteArrayOutputStream, size, 4);
                    m5878t(byteArrayOutputStream, c3261b.f11105c, 4);
                    byteArrayOutputStream.write(strM5862d.getBytes(charset));
                    Iterator it = c3261b.f11111i.keySet().iterator();
                    while (it.hasNext()) {
                        m5879u(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        m5879u(byteArrayOutputStream, 0);
                    }
                    for (int i5 : c3261b.f11110h) {
                        m5879u(byteArrayOutputStream, i5);
                    }
                }
                return true;
            }
            byte[] bArr5 = f11117f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrM5860b2 = m5860b(c3261bArr, bArr5);
                m5878t(byteArrayOutputStream, c3261bArr.length, 1);
                m5878t(byteArrayOutputStream, bArrM5860b2.length, 4);
                byte[] bArrM5859a2 = m5859a(bArrM5860b2);
                m5878t(byteArrayOutputStream, bArrM5859a2.length, 4);
                byteArrayOutputStream.write(bArrM5859a2);
                return true;
            }
            byte[] bArr6 = f11119h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            m5879u(byteArrayOutputStream, c3261bArr.length);
            for (C3261b c3261b2 : c3261bArr) {
                String str = c3261b2.f11103a;
                TreeMap treeMap = c3261b2.f11111i;
                String strM5862d2 = m5862d(str, c3261b2.f11104b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                m5879u(byteArrayOutputStream, strM5862d2.getBytes(charset2).length);
                m5879u(byteArrayOutputStream, treeMap.size());
                m5879u(byteArrayOutputStream, c3261b2.f11110h.length);
                m5878t(byteArrayOutputStream, c3261b2.f11105c, 4);
                byteArrayOutputStream.write(strM5862d2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    m5879u(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i6 : c3261b2.f11110h) {
                    m5879u(byteArrayOutputStream, i6);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            m5879u(byteArrayOutputStream2, c3261bArr.length);
            int i7 = 2;
            int i8 = 2;
            for (C3261b c3261b3 : c3261bArr) {
                m5878t(byteArrayOutputStream2, c3261b3.f11105c, 4);
                m5878t(byteArrayOutputStream2, c3261b3.f11106d, 4);
                m5878t(byteArrayOutputStream2, c3261b3.f11109g, 4);
                String strM5862d3 = m5862d(c3261b3.f11103a, c3261b3.f11104b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strM5862d3.getBytes(charset3).length;
                m5879u(byteArrayOutputStream2, length2);
                i8 = i8 + 14 + length2;
                byteArrayOutputStream2.write(strM5862d3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i8 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray.length);
            }
            C3271l c3271l = new C3271l(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(c3271l);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i9 = 0;
            int i10 = 0;
            while (i9 < c3261bArr.length) {
                try {
                    C3261b c3261b4 = c3261bArr[i9];
                    m5879u(byteArrayOutputStream3, i9);
                    m5879u(byteArrayOutputStream3, c3261b4.f11107e);
                    i10 = i10 + 4 + (c3261b4.f11107e * i7);
                    int[] iArr = c3261b4.f11110h;
                    int length3 = iArr.length;
                    int i11 = i4;
                    int i12 = i7;
                    int i13 = i11;
                    while (i13 < length3) {
                        int i14 = iArr[i13];
                        m5879u(byteArrayOutputStream3, i14 - i11);
                        i13++;
                        i11 = i14;
                    }
                    i9++;
                    i7 = i12;
                    i4 = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i10 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray2.length);
            }
            C3271l c3271l2 = new C3271l(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(c3271l2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i15 = 0;
            int i16 = 0;
            while (i15 < c3261bArr.length) {
                try {
                    C3261b c3261b5 = c3261bArr[i15];
                    Iterator it3 = c3261b5.f11111i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        m5875q(byteArrayOutputStream5, c3261b5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            m5876r(byteArrayOutputStream6, c3261b5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            m5879u(byteArrayOutputStream4, i15);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i17 = i16 + 6;
                            ArrayList arrayList4 = arrayList3;
                            m5878t(byteArrayOutputStream4, length4, 4);
                            m5879u(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i16 = i17 + length4;
                            i15++;
                            arrayList3 = arrayList4;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i16 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i16 + ", does not match actual size " + byteArray5.length);
            }
            C3271l c3271l3 = new C3271l(4, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(c3271l3);
            long j5 = 4;
            long size2 = j5 + j5 + 4 + ((long) (arrayList2.size() * 16));
            m5878t(byteArrayOutputStream, arrayList2.size(), 4);
            int i18 = 0;
            while (i18 < arrayList2.size()) {
                C3271l c3271l4 = (C3271l) arrayList2.get(i18);
                int i19 = c3271l4.f11130a;
                byte[] bArr7 = c3271l4.f11131b;
                if (i19 == 1) {
                    j4 = 0;
                } else if (i19 == 2) {
                    j4 = 1;
                } else if (i19 == 3) {
                    j4 = 2;
                } else if (i19 == 4) {
                    j4 = 3;
                } else {
                    if (i19 != 5) {
                        throw null;
                    }
                    j4 = 4;
                }
                m5878t(byteArrayOutputStream, j4, 4);
                m5878t(byteArrayOutputStream, size2, 4);
                if (c3271l4.f11132c) {
                    long length5 = bArr7.length;
                    byte[] bArrM5859a3 = m5859a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrM5859a3);
                    m5878t(byteArrayOutputStream, bArrM5859a3.length, 4);
                    m5878t(byteArrayOutputStream, length5, 4);
                    length = bArrM5859a3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    m5878t(byteArrayOutputStream, bArr7.length, 4);
                    m5878t(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i18++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i20 = 0; i20 < arrayList6.size(); i20++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i20));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m5874p(ByteArrayOutputStream byteArrayOutputStream, C3261b c3261b, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        m5879u(byteArrayOutputStream, str.getBytes(charset).length);
        m5879u(byteArrayOutputStream, c3261b.f11107e);
        m5878t(byteArrayOutputStream, c3261b.f11108f, 4);
        m5878t(byteArrayOutputStream, c3261b.f11105c, 4);
        m5878t(byteArrayOutputStream, c3261b.f11109g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* JADX INFO: renamed from: q */
    public static void m5875q(ByteArrayOutputStream byteArrayOutputStream, C3261b c3261b) throws IOException {
        byte[] bArr = new byte[(((c3261b.f11109g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c3261b.f11111i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i4 = iIntValue / 8;
                bArr[i4] = (byte) (bArr[i4] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i5 = iIntValue + c3261b.f11109g;
                int i6 = i5 / 8;
                bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: r */
    public static void m5876r(ByteArrayOutputStream byteArrayOutputStream, C3261b c3261b) throws IOException {
        int i4 = 0;
        for (Map.Entry entry : c3261b.f11111i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                m5879u(byteArrayOutputStream, iIntValue - i4);
                m5879u(byteArrayOutputStream, 0);
                i4 = iIntValue;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x01c8 A[Catch: all -> 0x01d6, TRY_LEAVE, TryCatch #30 {all -> 0x01d6, blocks: (B:124:0x01bc, B:126:0x01c8, B:135:0x01d9), top: B:249:0x01bc, outer: #30 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x01d9 A[Catch: all -> 0x01d6, TRY_ENTER, TRY_LEAVE, TryCatch #30 {all -> 0x01d6, blocks: (B:124:0x01bc, B:126:0x01c8, B:135:0x01d9), top: B:249:0x01bc, outer: #30 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:150:0x0200  */
    /* JADX WARN: Code duplicated, block: B:151:0x0204  */
    /* JADX WARN: Code duplicated, block: B:159:0x021e A[Catch: all -> 0x0240, TRY_LEAVE, TryCatch #15 {all -> 0x0240, blocks: (B:156:0x0216, B:157:0x0218, B:159:0x021e), top: B:227:0x0216 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x026d  */
    /* JADX WARN: Code duplicated, block: B:204:0x0277  */
    /* JADX WARN: Code duplicated, block: B:209:0x0284 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:211:0x0288  */
    /* JADX WARN: Code duplicated, block: B:251:0x0208 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x01b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public static void m5877s(Context context, Executor executor, InterfaceC3263d interfaceC3263d, boolean z4) {
        char c2;
        FileInputStream fileInputStreamM5857a;
        byte[] bArr;
        C3261b[] c3261bArrM5870l;
        InterfaceC3263d interfaceC3263d2;
        C3261b[] c3261bArr;
        byte[] bArr2;
        byte[] bArr3;
        boolean z5;
        ByteArrayInputStream byteArrayInputStream;
        FileOutputStream fileOutputStream;
        Throwable th;
        byte[] bArr4;
        int i4;
        boolean z6;
        ByteArrayOutputStream byteArrayOutputStream;
        int i5;
        C3260a c3260a;
        boolean z7;
        boolean z8;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z4) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j4 = dataInputStream.readLong();
                            dataInputStream.close();
                            z8 = j4 == packageInfo.lastUpdateTime;
                            if (z8) {
                                interfaceC3263d.mo4492h(2, null);
                            }
                        } catch (Throwable th2) {
                            try {
                                dataInputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (IOException unused) {
                        z8 = false;
                    }
                } else {
                    z8 = false;
                }
                if (z8) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    AbstractC3270k.m5887c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i6 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            C3260a c3260a2 = new C3260a(assets, executor, interfaceC3263d, name, file2);
            byte[] bArr5 = c3260a2.f11097c;
            if (bArr5 == null) {
                c3260a2.m5858b(3, Integer.valueOf(i6));
            } else {
                try {
                    try {
                        if (file2.exists()) {
                            if (!file2.canWrite()) {
                                c3260a2.m5858b(4, null);
                            }
                            if (z6 || !z4) {
                                z7 = 0;
                            } else {
                                z7 = c2;
                            }
                            AbstractC3270k.m5887c(context, z7);
                        }
                        try {
                            file2.createNewFile();
                        } catch (IOException unused2) {
                            c2 = 1;
                            c3260a2.m5858b(4, null);
                            z6 = false;
                        }
                        fileInputStreamM5857a = c3260a2.m5857a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e2) {
                        interfaceC3263d.mo4492h(6, e2);
                        fileInputStreamM5857a = null;
                    } catch (IOException e4) {
                        interfaceC3263d.mo4492h(7, e4);
                        fileInputStreamM5857a = null;
                    }
                    if (fileInputStreamM5857a != null) {
                        try {
                            if (!Arrays.equals(bArr, m5864f(fileInputStreamM5857a, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            c3261bArrM5870l = m5870l(fileInputStreamM5857a, m5864f(fileInputStreamM5857a, 4), c3260a2.f11099e);
                            try {
                                fileInputStreamM5857a.close();
                            } catch (IOException e5) {
                                interfaceC3263d.mo4492h(7, e5);
                            }
                            c3260a2.f11101g = c3261bArrM5870l;
                        } catch (IOException e6) {
                            interfaceC3263d.mo4492h(7, e6);
                            try {
                                fileInputStreamM5857a.close();
                            } catch (IOException e7) {
                                interfaceC3263d.mo4492h(7, e7);
                            }
                            c3261bArrM5870l = null;
                        } catch (IllegalStateException e8) {
                            interfaceC3263d.mo4492h(8, e8);
                            fileInputStreamM5857a.close();
                            c3261bArrM5870l = null;
                        }
                    }
                    C3261b[] c3261bArr2 = c3260a2.f11101g;
                    if (c3261bArr2 != null && (i5 = Build.VERSION.SDK_INT) <= 34) {
                        switch (i5) {
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                                try {
                                    FileInputStream fileInputStreamM5857a2 = c3260a2.m5857a(assets, "dexopt/baseline.profm");
                                    if (fileInputStreamM5857a2 != null) {
                                        try {
                                            if (!Arrays.equals(f11114c, m5864f(fileInputStreamM5857a2, 4))) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            c3260a2.f11101g = m5867i(fileInputStreamM5857a2, m5864f(fileInputStreamM5857a2, 4), bArr5, c3261bArr2);
                                            fileInputStreamM5857a2.close();
                                            c3260a = c3260a2;
                                        } catch (Throwable th4) {
                                            try {
                                                fileInputStreamM5857a2.close();
                                                throw th4;
                                            } catch (Throwable th5) {
                                                th4.addSuppressed(th5);
                                                throw th4;
                                            }
                                        }
                                    } else {
                                        if (fileInputStreamM5857a2 != null) {
                                            fileInputStreamM5857a2.close();
                                        }
                                        c3260a = null;
                                    }
                                } catch (FileNotFoundException e9) {
                                    interfaceC3263d.mo4492h(9, e9);
                                } catch (IOException e10) {
                                    interfaceC3263d.mo4492h(7, e10);
                                } catch (IllegalStateException e11) {
                                    c3260a2.f11101g = null;
                                    interfaceC3263d.mo4492h(8, e11);
                                }
                                if (c3260a != null) {
                                    c3260a2 = c3260a;
                                    break;
                                }
                            default:
                                interfaceC3263d2 = c3260a2.f11096b;
                                c3261bArr = c3260a2.f11101g;
                                bArr2 = c3260a2.f11097c;
                                if (c3261bArr != null && bArr2 != null) {
                                    if (c3260a2.f11100f) {
                                        throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    }
                                    try {
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        try {
                                            byteArrayOutputStream.write(bArr);
                                            byteArrayOutputStream.write(bArr2);
                                            if (m5873o(byteArrayOutputStream, bArr2, c3261bArr)) {
                                                c3260a2.f11102h = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                c3260a2.f11101g = null;
                                            } else {
                                                interfaceC3263d2.mo4492h(5, null);
                                                c3260a2.f11101g = null;
                                                byteArrayOutputStream.close();
                                            }
                                        } catch (Throwable th6) {
                                            try {
                                                byteArrayOutputStream.close();
                                                throw th6;
                                            } catch (Throwable th7) {
                                                th6.addSuppressed(th7);
                                                throw th6;
                                            }
                                        }
                                    } catch (IOException e12) {
                                        interfaceC3263d2.mo4492h(7, e12);
                                    } catch (IllegalStateException e13) {
                                        interfaceC3263d2.mo4492h(8, e13);
                                    }
                                }
                                bArr3 = c3260a2.f11102h;
                                if (bArr3 != null) {
                                    z5 = false;
                                    c2 = 1;
                                } else {
                                    try {
                                        if (c3260a2.f11100f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        try {
                                            try {
                                                byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                                try {
                                                    fileOutputStream = new FileOutputStream(c3260a2.f11098d);
                                                    try {
                                                        try {
                                                            bArr4 = new byte[512];
                                                            while (true) {
                                                                i4 = byteArrayInputStream.read(bArr4);
                                                                if (i4 > 0) {
                                                                    fileOutputStream.write(bArr4, 0, i4);
                                                                } else {
                                                                    c2 = 1;
                                                                    try {
                                                                        c3260a2.m5858b(1, null);
                                                                        fileOutputStream.close();
                                                                        byteArrayInputStream.close();
                                                                        c3260a2.f11102h = null;
                                                                        c3260a2.f11101g = null;
                                                                        z5 = true;
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                    }
                                                                }
                                                                th = th;
                                                                try {
                                                                    fileOutputStream.close();
                                                                    throw th;
                                                                } catch (Throwable th9) {
                                                                    th.addSuppressed(th9);
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            Throwable th11 = th;
                                                            try {
                                                                byteArrayInputStream.close();
                                                                throw th11;
                                                            } catch (Throwable th12) {
                                                                th11.addSuppressed(th12);
                                                                throw th11;
                                                            }
                                                        }
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                }
                                            } catch (FileNotFoundException e14) {
                                                e = e14;
                                                c3260a2.m5858b(6, e);
                                                c3260a2.f11102h = null;
                                                c3260a2.f11101g = null;
                                                z5 = false;
                                            } catch (IOException e15) {
                                                e = e15;
                                                c3260a2.m5858b(7, e);
                                                c3260a2.f11102h = null;
                                                c3260a2.f11101g = null;
                                                z5 = false;
                                            }
                                        } catch (FileNotFoundException e16) {
                                            e = e16;
                                            c2 = 1;
                                            c3260a2.m5858b(6, e);
                                            c3260a2.f11102h = null;
                                            c3260a2.f11101g = null;
                                            z5 = false;
                                        } catch (IOException e17) {
                                            e = e17;
                                            c2 = 1;
                                            c3260a2.m5858b(7, e);
                                            c3260a2.f11102h = null;
                                            c3260a2.f11101g = null;
                                            z5 = false;
                                        }
                                    } catch (Throwable th15) {
                                        c3260a2.f11102h = null;
                                        c3260a2.f11101g = null;
                                        throw th15;
                                    }
                                }
                                if (z5) {
                                    m5863e(packageInfo, filesDir);
                                }
                                z6 = z5;
                                if (z6) {
                                    z7 = 0;
                                } else {
                                    z7 = 0;
                                }
                                AbstractC3270k.m5887c(context, z7);
                        }
                    }
                    interfaceC3263d2 = c3260a2.f11096b;
                    c3261bArr = c3260a2.f11101g;
                    bArr2 = c3260a2.f11097c;
                    if (c3261bArr != null) {
                        if (c3260a2.f11100f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        byteArrayOutputStream.write(bArr);
                        byteArrayOutputStream.write(bArr2);
                        if (m5873o(byteArrayOutputStream, bArr2, c3261bArr)) {
                            interfaceC3263d2.mo4492h(5, null);
                            c3260a2.f11101g = null;
                            byteArrayOutputStream.close();
                        } else {
                            c3260a2.f11102h = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            c3260a2.f11101g = null;
                        }
                    }
                    bArr3 = c3260a2.f11102h;
                    if (bArr3 != null) {
                        if (c3260a2.f11100f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        byteArrayInputStream = new ByteArrayInputStream(bArr3);
                        fileOutputStream = new FileOutputStream(c3260a2.f11098d);
                        bArr4 = new byte[512];
                        while (true) {
                            i4 = byteArrayInputStream.read(bArr4);
                            if (i4 > 0) {
                                fileOutputStream.write(bArr4, 0, i4);
                            } else {
                                c2 = 1;
                                c3260a2.m5858b(1, null);
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                c3260a2.f11102h = null;
                                c3260a2.f11101g = null;
                                z5 = true;
                            }
                            th = th;
                            fileOutputStream.close();
                            throw th;
                        }
                    }
                    z5 = false;
                    c2 = 1;
                    if (z5) {
                        m5863e(packageInfo, filesDir);
                    }
                    z6 = z5;
                    if (z6) {
                        z7 = 0;
                    } else {
                        z7 = 0;
                    }
                    AbstractC3270k.m5887c(context, z7);
                } catch (Throwable th16) {
                    try {
                        fileInputStreamM5857a.close();
                        throw th16;
                    } catch (IOException e18) {
                        interfaceC3263d.mo4492h(7, e18);
                        throw th16;
                    }
                }
                c3260a2.f11100f = true;
                bArr = f11113b;
                c2 = '\b';
            }
            c2 = 1;
            z6 = false;
            if (z6) {
                z7 = 0;
            } else {
                z7 = 0;
            }
            AbstractC3270k.m5887c(context, z7);
        } catch (PackageManager.NameNotFoundException e19) {
            interfaceC3263d.mo4492h(7, e19);
            AbstractC3270k.m5887c(context, false);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m5878t(ByteArrayOutputStream byteArrayOutputStream, long j4, int i4) throws IOException {
        byte[] bArr = new byte[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            bArr[i5] = (byte) ((j4 >> (i5 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: u */
    public static void m5879u(ByteArrayOutputStream byteArrayOutputStream, int i4) throws IOException {
        m5878t(byteArrayOutputStream, i4, 2);
    }
}
