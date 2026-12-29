package p182p1;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import p005B.AbstractC0025a;

/* JADX INFO: renamed from: p1.b */
/* JADX INFO: loaded from: classes.dex */
public class C2680b extends InputStream implements DataInput {

    /* JADX INFO: renamed from: i */
    public final DataInputStream f9088i;

    /* JADX INFO: renamed from: j */
    public int f9089j;

    /* JADX INFO: renamed from: k */
    public ByteOrder f9090k;

    /* JADX INFO: renamed from: l */
    public byte[] f9091l;

    /* JADX INFO: renamed from: m */
    public final int f9092m;

    public C2680b(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this(byteArrayInputStream, 0);
        this.f9092m = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public final void m5138a(int i4) throws IOException {
        int i5 = 0;
        while (i5 < i4) {
            int i6 = i4 - i5;
            DataInputStream dataInputStream = this.f9088i;
            int iSkip = (int) dataInputStream.skip(i6);
            if (iSkip <= 0) {
                if (this.f9091l == null) {
                    this.f9091l = new byte[8192];
                }
                iSkip = dataInputStream.read(this.f9091l, 0, Math.min(8192, i6));
                if (iSkip == -1) {
                    throw new EOFException(AbstractC0025a.m46h(i4, "Reached EOF while skipping ", " bytes."));
                }
            }
            i5 += iSkip;
        }
        this.f9089j += i5;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f9088i.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i4) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f9089j++;
        return this.f9088i.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f9089j++;
        return this.f9088i.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.f9089j++;
        int i4 = this.f9088i.read();
        if (i4 >= 0) {
            return (byte) i4;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f9089j += 2;
        return this.f9088i.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i4, int i5) throws IOException {
        this.f9089j += i5;
        this.f9088i.readFully(bArr, i4, i5);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.f9089j += 4;
        DataInputStream dataInputStream = this.f9088i;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        int i6 = dataInputStream.read();
        int i7 = dataInputStream.read();
        if ((i4 | i5 | i6 | i7) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9090k;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i7 << 24) + (i6 << 16) + (i5 << 8) + i4;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i4 << 24) + (i5 << 16) + (i6 << 8) + i7;
        }
        throw new IOException("Invalid byte order: " + this.f9090k);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        long j4;
        long j5;
        this.f9089j += 8;
        DataInputStream dataInputStream = this.f9088i;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        int i6 = dataInputStream.read();
        int i7 = dataInputStream.read();
        int i8 = dataInputStream.read();
        int i9 = dataInputStream.read();
        int i10 = dataInputStream.read();
        int i11 = dataInputStream.read();
        if ((i4 | i5 | i6 | i7 | i8 | i9 | i10 | i11) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9090k;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            j4 = (((long) i11) << 56) + (((long) i10) << 48) + (((long) i9) << 40) + (((long) i8) << 32) + (((long) i7) << 24) + (((long) i6) << 16) + (((long) i5) << 8);
            j5 = i4;
        } else {
            if (byteOrder != ByteOrder.BIG_ENDIAN) {
                throw new IOException("Invalid byte order: " + this.f9090k);
            }
            j4 = (((long) i4) << 56) + (((long) i5) << 48) + (((long) i6) << 40) + (((long) i7) << 32) + (((long) i8) << 24) + (((long) i9) << 16) + (((long) i10) << 8);
            j5 = i11;
        }
        return j4 + j5;
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        this.f9089j += 2;
        DataInputStream dataInputStream = this.f9088i;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        if ((i4 | i5) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9090k;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (short) ((i5 << 8) + i4);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (short) ((i4 << 8) + i5);
        }
        throw new IOException("Invalid byte order: " + this.f9090k);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f9089j += 2;
        return this.f9088i.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f9089j++;
        return this.f9088i.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.f9089j += 2;
        DataInputStream dataInputStream = this.f9088i;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        if ((i4 | i5) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9090k;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i5 << 8) + i4;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i4 << 8) + i5;
        }
        throw new IOException("Invalid byte order: " + this.f9090k);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i4) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2680b(InputStream inputStream) {
        this(inputStream, 0);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i5) throws IOException {
        int i6 = this.f9088i.read(bArr, i4, i5);
        this.f9089j += i6;
        return i6;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.f9089j += bArr.length;
        this.f9088i.readFully(bArr);
    }

    public C2680b(InputStream inputStream, int i4) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f9088i = dataInputStream;
        dataInputStream.mark(0);
        this.f9089j = 0;
        this.f9090k = byteOrder;
        this.f9092m = inputStream instanceof C2680b ? ((C2680b) inputStream).f9092m : -1;
    }
}
