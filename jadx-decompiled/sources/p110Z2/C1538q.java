package p110Z2;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p159k1.C2412i;

/* JADX INFO: renamed from: Z2.q */
/* JADX INFO: loaded from: classes.dex */
public class C1538q implements InterfaceC1534m {

    /* JADX INFO: renamed from: a */
    public static final C1538q f5326a = new C1538q();

    /* JADX INFO: renamed from: b */
    public static final boolean f5327b;

    /* JADX INFO: renamed from: c */
    public static final Charset f5328c;

    static {
        f5327b = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
        f5328c = Charset.forName("UTF8");
    }

    /* JADX INFO: renamed from: c */
    public static void m2784c(ByteBuffer byteBuffer, int i4) {
        int iPosition = byteBuffer.position() % i4;
        if (iPosition != 0) {
            byteBuffer.position((byteBuffer.position() + i4) - iPosition);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m2785d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        int i4 = byteBuffer.get() & 255;
        if (i4 < 254) {
            return i4;
        }
        return i4 == 254 ? byteBuffer.getChar() : byteBuffer.getInt();
    }

    /* JADX INFO: renamed from: g */
    public static void m2786g(C1537p c1537p, int i4) {
        int size = c1537p.size() % i4;
        if (size != 0) {
            for (int i5 = 0; i5 < i4 - size; i5++) {
                c1537p.write(0);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m2787h(C1537p c1537p, int i4) {
        if (f5327b) {
            c1537p.write(i4);
            c1537p.write(i4 >>> 8);
            c1537p.write(i4 >>> 16);
            c1537p.write(i4 >>> 24);
            return;
        }
        c1537p.write(i4 >>> 24);
        c1537p.write(i4 >>> 16);
        c1537p.write(i4 >>> 8);
        c1537p.write(i4);
    }

    /* JADX INFO: renamed from: i */
    public static void m2788i(C1537p c1537p, long j4) {
        if (f5327b) {
            c1537p.write((byte) j4);
            c1537p.write((byte) (j4 >>> 8));
            c1537p.write((byte) (j4 >>> 16));
            c1537p.write((byte) (j4 >>> 24));
            c1537p.write((byte) (j4 >>> 32));
            c1537p.write((byte) (j4 >>> 40));
            c1537p.write((byte) (j4 >>> 48));
            c1537p.write((byte) (j4 >>> 56));
            return;
        }
        c1537p.write((byte) (j4 >>> 56));
        c1537p.write((byte) (j4 >>> 48));
        c1537p.write((byte) (j4 >>> 40));
        c1537p.write((byte) (j4 >>> 32));
        c1537p.write((byte) (j4 >>> 24));
        c1537p.write((byte) (j4 >>> 16));
        c1537p.write((byte) (j4 >>> 8));
        c1537p.write((byte) j4);
    }

    /* JADX INFO: renamed from: j */
    public static void m2789j(C1537p c1537p, int i4) {
        if (i4 < 254) {
            c1537p.write(i4);
            return;
        }
        if (i4 > 65535) {
            c1537p.write(255);
            m2787h(c1537p, i4);
            return;
        }
        c1537p.write(254);
        if (f5327b) {
            c1537p.write(i4);
            c1537p.write(i4 >>> 8);
        } else {
            c1537p.write(i4 >>> 8);
            c1537p.write(i4);
        }
    }

    @Override // p110Z2.InterfaceC1534m
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo2774a(Object obj) {
        if (obj == null) {
            return null;
        }
        C1537p c1537p = new C1537p();
        mo2792k(c1537p, obj);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c1537p.size());
        byteBufferAllocateDirect.put(c1537p.m2782a(), 0, c1537p.size());
        return byteBufferAllocateDirect;
    }

    @Override // p110Z2.InterfaceC1534m
    /* JADX INFO: renamed from: b */
    public final Object mo2775b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        byteBuffer.order(ByteOrder.nativeOrder());
        Object objM2790e = m2790e(byteBuffer);
        if (byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        return objM2790e;
    }

    /* JADX INFO: renamed from: e */
    public final Object m2790e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            return mo2791f(byteBuffer.get(), byteBuffer);
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    /* JADX INFO: renamed from: f */
    public Object mo2791f(byte b4, ByteBuffer byteBuffer) {
        Charset charset = f5328c;
        int i4 = 0;
        switch (b4) {
            case 0:
                return null;
            case 1:
                return Boolean.TRUE;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return Boolean.FALSE;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return Integer.valueOf(byteBuffer.getInt());
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return Long.valueOf(byteBuffer.getLong());
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                byte[] bArr = new byte[m2785d(byteBuffer)];
                byteBuffer.get(bArr);
                return new BigInteger(new String(bArr, charset), 16);
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                m2784c(byteBuffer, 8);
                return Double.valueOf(byteBuffer.getDouble());
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                byte[] bArr2 = new byte[m2785d(byteBuffer)];
                byteBuffer.get(bArr2);
                return new String(bArr2, charset);
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                byte[] bArr3 = new byte[m2785d(byteBuffer)];
                byteBuffer.get(bArr3);
                return bArr3;
            case 9:
                int iM2785d = m2785d(byteBuffer);
                int[] iArr = new int[iM2785d];
                m2784c(byteBuffer, 4);
                byteBuffer.asIntBuffer().get(iArr);
                byteBuffer.position((iM2785d * 4) + byteBuffer.position());
                return iArr;
            case 10:
                int iM2785d2 = m2785d(byteBuffer);
                long[] jArr = new long[iM2785d2];
                m2784c(byteBuffer, 8);
                byteBuffer.asLongBuffer().get(jArr);
                byteBuffer.position((iM2785d2 * 8) + byteBuffer.position());
                return jArr;
            case 11:
                int iM2785d3 = m2785d(byteBuffer);
                double[] dArr = new double[iM2785d3];
                m2784c(byteBuffer, 8);
                byteBuffer.asDoubleBuffer().get(dArr);
                byteBuffer.position((iM2785d3 * 8) + byteBuffer.position());
                return dArr;
            case 12:
                int iM2785d4 = m2785d(byteBuffer);
                ArrayList arrayList = new ArrayList(iM2785d4);
                while (i4 < iM2785d4) {
                    arrayList.add(m2790e(byteBuffer));
                    i4++;
                }
                return arrayList;
            case 13:
                int iM2785d5 = m2785d(byteBuffer);
                HashMap map = new HashMap();
                while (i4 < iM2785d5) {
                    map.put(m2790e(byteBuffer), m2790e(byteBuffer));
                    i4++;
                }
                return map;
            case 14:
                int iM2785d6 = m2785d(byteBuffer);
                float[] fArr = new float[iM2785d6];
                m2784c(byteBuffer, 4);
                byteBuffer.asFloatBuffer().get(fArr);
                byteBuffer.position((iM2785d6 * 4) + byteBuffer.position());
                return fArr;
            default:
                throw new IllegalArgumentException("Message corrupted");
        }
    }

    /* JADX INFO: renamed from: k */
    public void mo2792k(C1537p c1537p, Object obj) {
        int i4 = 0;
        if (obj == null || obj.equals(null)) {
            c1537p.write(0);
            return;
        }
        if (obj instanceof Boolean) {
            c1537p.write(((Boolean) obj).booleanValue() ? 1 : 2);
            return;
        }
        boolean z4 = obj instanceof Number;
        Charset charset = f5328c;
        if (z4) {
            if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
                c1537p.write(3);
                m2787h(c1537p, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Long) {
                c1537p.write(4);
                m2788i(c1537p, ((Long) obj).longValue());
                return;
            }
            if ((obj instanceof Float) || (obj instanceof Double)) {
                c1537p.write(6);
                m2786g(c1537p, 8);
                m2788i(c1537p, Double.doubleToLongBits(((Number) obj).doubleValue()));
                return;
            } else {
                if (!(obj instanceof BigInteger)) {
                    throw new IllegalArgumentException("Unsupported Number type: " + obj.getClass());
                }
                c1537p.write(5);
                byte[] bytes = ((BigInteger) obj).toString(16).getBytes(charset);
                m2789j(c1537p, bytes.length);
                c1537p.write(bytes, 0, bytes.length);
                return;
            }
        }
        if (obj instanceof CharSequence) {
            c1537p.write(7);
            byte[] bytes2 = obj.toString().getBytes(charset);
            m2789j(c1537p, bytes2.length);
            c1537p.write(bytes2, 0, bytes2.length);
            return;
        }
        if (obj instanceof byte[]) {
            c1537p.write(8);
            byte[] bArr = (byte[]) obj;
            m2789j(c1537p, bArr.length);
            c1537p.write(bArr, 0, bArr.length);
            return;
        }
        if (obj instanceof int[]) {
            c1537p.write(9);
            int[] iArr = (int[]) obj;
            m2789j(c1537p, iArr.length);
            m2786g(c1537p, 4);
            int length = iArr.length;
            while (i4 < length) {
                m2787h(c1537p, iArr[i4]);
                i4++;
            }
            return;
        }
        if (obj instanceof long[]) {
            c1537p.write(10);
            long[] jArr = (long[]) obj;
            m2789j(c1537p, jArr.length);
            m2786g(c1537p, 8);
            int length2 = jArr.length;
            while (i4 < length2) {
                m2788i(c1537p, jArr[i4]);
                i4++;
            }
            return;
        }
        if (obj instanceof double[]) {
            c1537p.write(11);
            double[] dArr = (double[]) obj;
            m2789j(c1537p, dArr.length);
            m2786g(c1537p, 8);
            int length3 = dArr.length;
            while (i4 < length3) {
                m2788i(c1537p, Double.doubleToLongBits(dArr[i4]));
                i4++;
            }
            return;
        }
        if (obj instanceof List) {
            c1537p.write(12);
            List list = (List) obj;
            m2789j(c1537p, list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                mo2792k(c1537p, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            c1537p.write(13);
            Map map = (Map) obj;
            m2789j(c1537p, map.size());
            for (Map.Entry entry : map.entrySet()) {
                mo2792k(c1537p, entry.getKey());
                mo2792k(c1537p, entry.getValue());
            }
            return;
        }
        if (!(obj instanceof float[])) {
            throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass() + "'");
        }
        c1537p.write(14);
        float[] fArr = (float[]) obj;
        m2789j(c1537p, fArr.length);
        m2786g(c1537p, 4);
        int length4 = fArr.length;
        while (i4 < length4) {
            m2787h(c1537p, Float.floatToIntBits(fArr[i4]));
            i4++;
        }
    }
}
