package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1929c1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f6638a = 0;

    static {
        if (AbstractC1923a1.f6634e && AbstractC1923a1.f6633d) {
            int i4 = AbstractC1949j0.f6656a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* bridge */ /* synthetic */ int m3952a(byte[] bArr, int i4, int i5) {
        int i6 = i5 - i4;
        byte b4 = bArr[i4 - 1];
        if (i6 == 0) {
            if (b4 <= -12) {
                return b4;
            }
            return -1;
        }
        if (i6 == 1) {
            byte b5 = bArr[i4];
            if (b4 > -12 || b5 > -65) {
                return -1;
            }
            return (b5 << 8) ^ b4;
        }
        if (i6 != 2) {
            throw new AssertionError();
        }
        byte b6 = bArr[i4];
        byte b7 = bArr[i4 + 1];
        if (b4 > -12 || b6 > -65 || b7 > -65) {
            return -1;
        }
        return (b7 << 16) ^ ((b6 << 8) ^ b4);
    }

    /* JADX INFO: renamed from: b */
    public static int m3953b(String str, byte[] bArr, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int length = str.length();
        int i9 = 0;
        while (true) {
            i6 = i4 + i5;
            if (i9 >= length || (i8 = i9 + i4) >= i6 || (cCharAt = str.charAt(i9)) >= 128) {
                break;
            }
            bArr[i8] = (byte) cCharAt;
            i9++;
        }
        if (i9 == length) {
            return i4 + length;
        }
        int i10 = i4 + i9;
        while (i9 < length) {
            char cCharAt2 = str.charAt(i9);
            if (cCharAt2 < 128 && i10 < i6) {
                bArr[i10] = (byte) cCharAt2;
                i10++;
            } else if (cCharAt2 < 2048 && i10 <= i6 - 2) {
                bArr[i10] = (byte) ((cCharAt2 >>> 6) | 960);
                bArr[i10 + 1] = (byte) ((cCharAt2 & '?') | 128);
                i10 += 2;
            } else {
                if ((cCharAt2 >= 55296 && cCharAt2 <= 57343) || i10 > i6 - 3) {
                    if (i10 > i6 - 4) {
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343 && ((i7 = i9 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i7)))) {
                            throw new C1926b1(i9, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i10);
                    }
                    int i11 = i9 + 1;
                    if (i11 != str.length()) {
                        char cCharAt3 = str.charAt(i11);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int i12 = i10 + 3;
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i10] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i10 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            bArr[i10 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i10 += 4;
                            bArr[i12] = (byte) ((codePoint & 63) | 128);
                            i9 = i11;
                        } else {
                            i9 = i11;
                        }
                    }
                    throw new C1926b1(i9 - 1, length);
                }
                bArr[i10] = (byte) ((cCharAt2 >>> '\f') | 480);
                bArr[i10 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                bArr[i10 + 2] = (byte) ((cCharAt2 & '?') | 128);
                i10 += 3;
            }
            i9++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static int m3954c(String str) {
        int length = str.length();
        int i4 = 0;
        int i5 = 0;
        while (i5 < length && str.charAt(i5) < 128) {
            i5++;
        }
        int i6 = length;
        while (i5 < length) {
            char cCharAt = str.charAt(i5);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                while (i5 < length2) {
                    char cCharAt2 = str.charAt(i5);
                    if (cCharAt2 < 2048) {
                        i4 += (127 - cCharAt2) >>> 31;
                    } else {
                        i4 += 2;
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i5) < 65536) {
                                throw new C1926b1(i5, length2);
                            }
                            i5++;
                        }
                    }
                    i5++;
                }
                i6 += i4;
                break;
            }
            i6 += (127 - cCharAt) >>> 31;
            i5++;
        }
        if (i6 >= length) {
            return i6;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i6) + 4294967296L));
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0076 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x007a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static boolean m3955d(byte[] bArr, int i4, int i5) {
        while (i4 < i5 && bArr[i4] >= 0) {
            i4++;
        }
        if (i4 >= i5) {
            return true;
        }
        while (i4 < i5) {
            int i6 = i4 + 1;
            int iM3952a = bArr[i4];
            if (iM3952a >= 0) {
                i4 = i6;
            } else if (iM3952a < -32) {
                if (i6 >= i5) {
                    if (iM3952a != 0) {
                        return false;
                    }
                    return true;
                }
                if (iM3952a < -62) {
                    return false;
                }
                i4 += 2;
                if (bArr[i6] > -65) {
                    return false;
                }
            } else if (iM3952a < -16) {
                if (i6 >= i5 - 1) {
                    iM3952a = m3952a(bArr, i6, i5);
                    if (iM3952a != 0) {
                        return false;
                    }
                    return true;
                }
                int i7 = i4 + 2;
                char c2 = bArr[i6];
                if (c2 > -65) {
                    return false;
                }
                if (iM3952a == -32 && c2 < -96) {
                    return false;
                }
                if (iM3952a == -19 && c2 >= -96) {
                    return false;
                }
                i4 += 3;
                if (bArr[i7] > -65) {
                    return false;
                }
            } else {
                if (i6 >= i5 - 2) {
                    iM3952a = m3952a(bArr, i6, i5);
                    if (iM3952a != 0) {
                        return false;
                    }
                    return true;
                }
                int i8 = i4 + 2;
                int i9 = bArr[i6];
                if (i9 > -65) {
                    return false;
                }
                if ((((i9 + 112) + (iM3952a << 28)) >> 30) != 0) {
                    return false;
                }
                int i10 = i4 + 3;
                if (bArr[i8] > -65) {
                    return false;
                }
                i4 += 4;
                if (bArr[i10] > -65) {
                    return false;
                }
            }
        }
        return true;
    }
}
