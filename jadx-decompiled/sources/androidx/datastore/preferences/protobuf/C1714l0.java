package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import p183p2.AbstractC2686a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1714l0 extends AbstractC3457a {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f6016c;

    public /* synthetic */ C1714l0(int i4) {
        this.f6016c = i4;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[LOOP:2: B:23:0x0055->B:26:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x012d A[SYNTHETIC] */
    @Override // p226y3.AbstractC3457a
    /* JADX INFO: renamed from: w */
    public final String mo3541w(byte[] bArr, int i4, int i5) throws C1736z {
        int i6;
        byte b4;
        int i7;
        byte b5;
        byte b6;
        byte b7;
        switch (this.f6016c) {
            case 0:
                if ((i4 | i5 | ((bArr.length - i4) - i5)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i5)));
                }
                int i8 = i4 + i5;
                char[] cArr = new char[i5];
                int i9 = 0;
                while (i4 < i8) {
                    byte b8 = bArr[i4];
                    if (b8 < 0) {
                        while (i4 < i8) {
                            i6 = i4 + 1;
                            b4 = bArr[i4];
                            if (b4 < 0) {
                                i7 = i9 + 1;
                                cArr[i9] = (char) b4;
                                while (i6 < i8) {
                                    b5 = bArr[i6];
                                    if (b5 >= 0) {
                                        i6++;
                                        cArr[i7] = (char) b5;
                                        i7++;
                                    } else {
                                        i9 = i7;
                                        i4 = i6;
                                    }
                                }
                                i9 = i7;
                                i4 = i6;
                            } else if (b4 < -32) {
                                if (i6 < i8) {
                                    throw C1736z.m3561a();
                                }
                                i4 += 2;
                                byte b9 = bArr[i6];
                                int i10 = i9 + 1;
                                if (b4 >= -62 || AbstractC2686a.m5175E(b9)) {
                                    throw C1736z.m3561a();
                                }
                                cArr[i9] = (char) ((b9 & 63) | ((b4 & 31) << 6));
                                i9 = i10;
                            } else {
                                if (b4 >= -16) {
                                    if (i6 < i8 - 2) {
                                        throw C1736z.m3561a();
                                    }
                                    b7 = bArr[i6];
                                    int i11 = i4 + 3;
                                    byte b10 = bArr[i4 + 2];
                                    i4 += 4;
                                    byte b11 = bArr[i11];
                                    int i12 = i9 + 1;
                                    if (!AbstractC2686a.m5175E(b7)) {
                                        if ((((b7 + 112) + (b4 << 28)) >> 30) != 0 && !AbstractC2686a.m5175E(b10) && !AbstractC2686a.m5175E(b11)) {
                                            int i13 = ((b7 & 63) << 12) | ((b4 & 7) << 18) | ((b10 & 63) << 6) | (b11 & 63);
                                            cArr[i9] = (char) ((i13 >>> 10) + 55232);
                                            cArr[i12] = (char) ((i13 & 1023) + 56320);
                                            i9 += 2;
                                        }
                                    }
                                    throw C1736z.m3561a();
                                }
                                if (i6 < i8 - 1) {
                                    throw C1736z.m3561a();
                                }
                                int i14 = i4 + 2;
                                b6 = bArr[i6];
                                i4 += 3;
                                byte b12 = bArr[i14];
                                int i15 = i9 + 1;
                                if (!AbstractC2686a.m5175E(b6) || ((b4 == -32 && b6 < -96) || ((b4 == -19 && b6 >= -96) || AbstractC2686a.m5175E(b12)))) {
                                    throw C1736z.m3561a();
                                }
                                cArr[i9] = (char) (((b6 & 63) << 6) | ((b4 & 15) << 12) | (b12 & 63));
                                i9 = i15;
                            }
                        }
                        return new String(cArr, 0, i9);
                    }
                    i4++;
                    cArr[i9] = (char) b8;
                    i9++;
                }
                while (i4 < i8) {
                    i6 = i4 + 1;
                    b4 = bArr[i4];
                    if (b4 < 0) {
                        if (b4 < -32) {
                            if (i6 < i8) {
                                throw C1736z.m3561a();
                            }
                            i4 += 2;
                            byte b13 = bArr[i6];
                            int i16 = i9 + 1;
                            if (b4 >= -62) {
                            }
                            throw C1736z.m3561a();
                        }
                        if (b4 >= -16) {
                            if (i6 < i8 - 1) {
                                throw C1736z.m3561a();
                            }
                            int i17 = i4 + 2;
                            b6 = bArr[i6];
                            i4 += 3;
                            byte b14 = bArr[i17];
                            int i18 = i9 + 1;
                            if (AbstractC2686a.m5175E(b6)) {
                            }
                            throw C1736z.m3561a();
                        }
                        if (i6 < i8 - 2) {
                            throw C1736z.m3561a();
                        }
                        b7 = bArr[i6];
                        int i19 = i4 + 3;
                        byte b15 = bArr[i4 + 2];
                        i4 += 4;
                        byte b16 = bArr[i19];
                        int i110 = i9 + 1;
                        if (!AbstractC2686a.m5175E(b7)) {
                            if ((((b7 + 112) + (b4 << 28)) >> 30) != 0) {
                            }
                        }
                        throw C1736z.m3561a();
                    }
                    i7 = i9 + 1;
                    cArr[i9] = (char) b4;
                    while (i6 < i8) {
                        b5 = bArr[i6];
                        if (b5 >= 0) {
                            i6++;
                            cArr[i7] = (char) b5;
                            i7++;
                        } else {
                            i9 = i7;
                            i4 = i6;
                        }
                    }
                    i9 = i7;
                    i4 = i6;
                }
                return new String(cArr, 0, i9);
            default:
                Charset charset = AbstractC1734x.f6052a;
                String str = new String(bArr, i4, i5, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i4, i5 + i4))) {
                    throw C1736z.m3561a();
                }
                return str;
        }
    }

    @Override // p226y3.AbstractC3457a
    /* JADX INFO: renamed from: z */
    public final int mo3542z(String str, byte[] bArr, int i4, int i5) {
        int i6;
        int i7;
        char cCharAt;
        long j4;
        char c2;
        long j5;
        long j6;
        char c4;
        int i8;
        char cCharAt2;
        switch (this.f6016c) {
            case 0:
                int length = str.length();
                int i9 = i5 + i4;
                int i10 = 0;
                while (i10 < length && (i7 = i10 + i4) < i9 && (cCharAt = str.charAt(i10)) < 128) {
                    bArr[i7] = (byte) cCharAt;
                    i10++;
                }
                if (i10 == length) {
                    return i4 + length;
                }
                int i11 = i4 + i10;
                while (i10 < length) {
                    char cCharAt3 = str.charAt(i10);
                    if (cCharAt3 < 128 && i11 < i9) {
                        bArr[i11] = (byte) cCharAt3;
                        i11++;
                    } else if (cCharAt3 < 2048 && i11 <= i9 - 2) {
                        int i12 = i11 + 1;
                        bArr[i11] = (byte) ((cCharAt3 >>> 6) | 960);
                        i11 += 2;
                        bArr[i12] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i11 > i9 - 3) {
                            if (i11 > i9 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i6 = i10 + 1) == str.length() || !Character.isSurrogatePair(cCharAt3, str.charAt(i6)))) {
                                    throw new C1716m0(i10, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i11);
                            }
                            int i13 = i10 + 1;
                            if (i13 != str.length()) {
                                char cCharAt4 = str.charAt(i13);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i11] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i11 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i14 = i11 + 3;
                                    bArr[i11 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i11 += 4;
                                    bArr[i14] = (byte) ((codePoint & 63) | 128);
                                    i10 = i13;
                                } else {
                                    i10 = i13;
                                }
                            }
                            throw new C1716m0(i10 - 1, length);
                        }
                        bArr[i11] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i15 = i11 + 2;
                        bArr[i11 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i11 += 3;
                        bArr[i15] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i10++;
                }
                return i11;
            default:
                long j7 = i4;
                long j8 = ((long) i5) + j7;
                int length2 = str.length();
                if (length2 > i5 || bArr.length - i5 < i4) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i4 + i5));
                }
                int i16 = 0;
                while (true) {
                    j4 = 1;
                    c2 = 128;
                    if (i16 < length2 && (cCharAt2 = str.charAt(i16)) < 128) {
                        AbstractC1712k0.m3504j(bArr, j7, (byte) cCharAt2);
                        i16++;
                        j7 = 1 + j7;
                    }
                }
                if (i16 == length2) {
                    return (int) j7;
                }
                while (i16 < length2) {
                    char cCharAt5 = str.charAt(i16);
                    if (cCharAt5 < c2 && j7 < j8) {
                        AbstractC1712k0.m3504j(bArr, j7, (byte) cCharAt5);
                        c4 = c2;
                        j5 = j4;
                        j6 = j7 + j4;
                    } else if (cCharAt5 >= 2048 || j7 > j8 - 2) {
                        j5 = j4;
                        if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j7 > j8 - 3) {
                            long j9 = j7;
                            if (j9 > j8 - 4) {
                                if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i8 = i16 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i8)))) {
                                    throw new C1716m0(i16, length2);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt5 + " at index " + j9);
                            }
                            int i17 = i16 + 1;
                            if (i17 != length2) {
                                char cCharAt6 = str.charAt(i17);
                                if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                    int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                    AbstractC1712k0.m3504j(bArr, j9, (byte) ((codePoint2 >>> 18) | 240));
                                    c4 = 128;
                                    AbstractC1712k0.m3504j(bArr, j9 + j5, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                    AbstractC1712k0.m3504j(bArr, j9 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                    AbstractC1712k0.m3504j(bArr, j9 + 3, (byte) ((codePoint2 & 63) | 128));
                                    j6 = j9 + 4;
                                    i16 = i17;
                                } else {
                                    i16 = i17;
                                }
                            }
                            throw new C1716m0(i16 - 1, length2);
                        }
                        AbstractC1712k0.m3504j(bArr, j7, (byte) ((cCharAt5 >>> '\f') | 480));
                        long j10 = j7;
                        AbstractC1712k0.m3504j(bArr, j7 + j5, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                        j6 = j10 + 3;
                        AbstractC1712k0.m3504j(bArr, j10 + 2, (byte) ((cCharAt5 & '?') | 128));
                        c4 = 128;
                    } else {
                        j5 = j4;
                        AbstractC1712k0.m3504j(bArr, j7, (byte) ((cCharAt5 >>> 6) | 960));
                        AbstractC1712k0.m3504j(bArr, j7 + j5, (byte) ((cCharAt5 & '?') | c2));
                        j6 = j7 + 2;
                        c4 = c2;
                    }
                    i16++;
                    c2 = c4;
                    j7 = j6;
                    j4 = j5;
                }
                return (int) j7;
        }
    }
}
