package p182p1;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p005B.AbstractC0025a;
import p159k1.C2412i;

/* JADX INFO: renamed from: p1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2681c {

    /* JADX INFO: renamed from: a */
    public final int f9093a;

    /* JADX INFO: renamed from: b */
    public final int f9094b;

    /* JADX INFO: renamed from: c */
    public final long f9095c;

    /* JADX INFO: renamed from: d */
    public final byte[] f9096d;

    public C2681c(byte[] bArr, int i4, int i5) {
        this(-1L, bArr, i4, i5);
    }

    /* JADX INFO: renamed from: a */
    public static C2681c m5139a(long j4, ByteOrder byteOrder) {
        long[] jArr = {j4};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C2685g.f9105C[4]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putInt((int) jArr[0]);
        return new C2681c(byteBufferWrap.array(), 4, 1);
    }

    /* JADX INFO: renamed from: b */
    public static C2681c m5140b(C2683e c2683e, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C2685g.f9105C[5]]);
        byteBufferWrap.order(byteOrder);
        C2683e c2683e2 = new C2683e[]{c2683e}[0];
        byteBufferWrap.putInt((int) c2683e2.f9101a);
        byteBufferWrap.putInt((int) c2683e2.f9102b);
        return new C2681c(byteBufferWrap.array(), 5, 1);
    }

    /* JADX INFO: renamed from: c */
    public static C2681c m5141c(int i4, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C2685g.f9105C[3]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putShort((short) new int[]{i4}[0]);
        return new C2681c(byteBufferWrap.array(), 3, 1);
    }

    /* JADX INFO: renamed from: d */
    public final double m5142d(ByteOrder byteOrder) throws Throwable {
        Object objM5145g = m5145g(byteOrder);
        if (objM5145g == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objM5145g instanceof String) {
            return Double.parseDouble((String) objM5145g);
        }
        if (objM5145g instanceof long[]) {
            long[] jArr = (long[]) objM5145g;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM5145g instanceof int[]) {
            int[] iArr = (int[]) objM5145g;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM5145g instanceof double[]) {
            double[] dArr = (double[]) objM5145g;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM5145g instanceof C2683e[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        C2683e[] c2683eArr = (C2683e[]) objM5145g;
        if (c2683eArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        C2683e c2683e = c2683eArr[0];
        return c2683e.f9101a / c2683e.f9102b;
    }

    /* JADX INFO: renamed from: e */
    public final int m5143e(ByteOrder byteOrder) throws Throwable {
        Object objM5145g = m5145g(byteOrder);
        if (objM5145g == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objM5145g instanceof String) {
            return Integer.parseInt((String) objM5145g);
        }
        if (objM5145g instanceof long[]) {
            long[] jArr = (long[]) objM5145g;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM5145g instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objM5145g;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    /* JADX INFO: renamed from: f */
    public final String m5144f(ByteOrder byteOrder) throws Throwable {
        Object objM5145g = m5145g(byteOrder);
        if (objM5145g == null) {
            return null;
        }
        if (objM5145g instanceof String) {
            return (String) objM5145g;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        if (objM5145g instanceof long[]) {
            long[] jArr = (long[]) objM5145g;
            while (i4 < jArr.length) {
                sb.append(jArr[i4]);
                i4++;
                if (i4 != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objM5145g instanceof int[]) {
            int[] iArr = (int[]) objM5145g;
            while (i4 < iArr.length) {
                sb.append(iArr[i4]);
                i4++;
                if (i4 != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objM5145g instanceof double[]) {
            double[] dArr = (double[]) objM5145g;
            while (i4 < dArr.length) {
                sb.append(dArr[i4]);
                i4++;
                if (i4 != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objM5145g instanceof C2683e[])) {
            return null;
        }
        C2683e[] c2683eArr = (C2683e[]) objM5145g;
        while (i4 < c2683eArr.length) {
            sb.append(c2683eArr[i4].f9101a);
            sb.append('/');
            sb.append(c2683eArr[i4].f9102b);
            i4++;
            if (i4 != c2683eArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:17:0x0032 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v23, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v24, types: [long[]] */
    /* JADX WARN: Type inference failed for: r14v25, types: [p1.e[]] */
    /* JADX WARN: Type inference failed for: r14v26, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v27, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v28, types: [p1.e[]] */
    /* JADX WARN: Type inference failed for: r14v29, types: [double[]] */
    /* JADX WARN: Type inference failed for: r14v30, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r14v31, types: [double[]] */
    /* JADX INFO: renamed from: g */
    public final Serializable m5145g(ByteOrder byteOrder) throws Throwable {
        C2680b c2680b;
        InputStream inputStream;
        ?? str;
        byte b4;
        byte[] bArr = this.f9096d;
        InputStream inputStream2 = null;
        try {
            try {
                c2680b = new C2680b(bArr);
                try {
                    c2680b.f9090k = byteOrder;
                    int i4 = this.f9093a;
                    int length = 0;
                    int i5 = this.f9094b;
                    switch (i4) {
                        case 1:
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            if (bArr.length == 1 && (b4 = bArr[0]) >= 0 && b4 <= 1) {
                                String str2 = new String(new char[]{(char) (b4 + 48)});
                                try {
                                    c2680b.close();
                                    return str2;
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                    return str2;
                                }
                            }
                            str = new String(bArr, C2685g.f9114L);
                            break;
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            if (i5 >= C2685g.f9106D.length) {
                                int i6 = 0;
                                while (true) {
                                    byte[] bArr2 = C2685g.f9106D;
                                    if (i6 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (bArr[i6] == bArr2[i6]) {
                                        i6++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < i5) {
                                byte b5 = bArr[length];
                                if (b5 == 0) {
                                    str = sb.toString();
                                } else {
                                    if (b5 >= 32) {
                                        sb.append((char) b5);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                break;
                            }
                            str = sb.toString();
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            str = new int[i5];
                            while (length < i5) {
                                str[length] = c2680b.readUnsignedShort();
                                length++;
                            }
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            str = new long[i5];
                            while (length < i5) {
                                str[length] = ((long) c2680b.readInt()) & 4294967295L;
                                length++;
                            }
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            str = new C2683e[i5];
                            while (length < i5) {
                                str[length] = new C2683e(((long) c2680b.readInt()) & 4294967295L, ((long) c2680b.readInt()) & 4294967295L);
                                length++;
                            }
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            str = new int[i5];
                            while (length < i5) {
                                str[length] = c2680b.readShort();
                                length++;
                            }
                            break;
                        case 9:
                            str = new int[i5];
                            while (length < i5) {
                                str[length] = c2680b.readInt();
                                length++;
                            }
                            break;
                        case 10:
                            str = new C2683e[i5];
                            while (length < i5) {
                                str[length] = new C2683e(c2680b.readInt(), c2680b.readInt());
                                length++;
                            }
                            break;
                        case 11:
                            str = new double[i5];
                            while (length < i5) {
                                str[length] = c2680b.readFloat();
                                length++;
                            }
                            break;
                        case 12:
                            str = new double[i5];
                            while (length < i5) {
                                str[length] = c2680b.readDouble();
                                length++;
                            }
                            break;
                        default:
                            try {
                                c2680b.close();
                                return null;
                            } catch (IOException e4) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                return null;
                            }
                    }
                    try {
                        c2680b.close();
                        return str;
                    } catch (IOException e5) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                        return str;
                    }
                } catch (IOException e6) {
                    e = e6;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (c2680b != null) {
                        try {
                            c2680b.close();
                        } catch (IOException e7) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e8) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                    }
                }
                throw th;
            }
        } catch (IOException e9) {
            e = e9;
            c2680b = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(C2685g.f9104B[this.f9093a]);
        sb.append(", data length:");
        return AbstractC0025a.m50l(sb, this.f9096d.length, ")");
    }

    public C2681c(long j4, byte[] bArr, int i4, int i5) {
        this.f9093a = i4;
        this.f9094b = i5;
        this.f9095c = j4;
        this.f9096d = bArr;
    }
}
