package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C1711k;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p159k1.C2412i;
import p190r.AbstractC2864i;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.L0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1893L0 implements InterfaceC1904R0 {

    /* JADX INFO: renamed from: j */
    public static final int[] f6571j = new int[0];

    /* JADX INFO: renamed from: k */
    public static final Unsafe f6572k = AbstractC1923a1.m3944i();

    /* JADX INFO: renamed from: a */
    public final int[] f6573a;

    /* JADX INFO: renamed from: b */
    public final Object[] f6574b;

    /* JADX INFO: renamed from: c */
    public final int f6575c;

    /* JADX INFO: renamed from: d */
    public final int f6576d;

    /* JADX INFO: renamed from: e */
    public final AbstractC1943h0 f6577e;

    /* JADX INFO: renamed from: f */
    public final int[] f6578f;

    /* JADX INFO: renamed from: g */
    public final int f6579g;

    /* JADX INFO: renamed from: h */
    public final int f6580h;

    /* JADX INFO: renamed from: i */
    public final C1979t0 f6581i;

    public C1893L0(int[] iArr, Object[] objArr, int i4, int i5, AbstractC1943h0 abstractC1943h0, int[] iArr2, int i6, int i7, C1979t0 c1979t0, C1979t0 c1979t1) {
        this.f6573a = iArr;
        this.f6574b = objArr;
        this.f6575c = i4;
        this.f6576d = i5;
        this.f6578f = iArr2;
        this.f6579g = i6;
        this.f6580h = i7;
        this.f6581i = c1979t0;
        this.f6577e = abstractC1943h0;
    }

    /* JADX INFO: renamed from: E */
    public static Field m3839E(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e2) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbM52n = AbstractC0025a.m52n("Field ", str, " for ", name, " not found. Known fields are ");
            sbM52n.append(string);
            throw new RuntimeException(sbM52n.toString(), e2);
        }
    }

    /* JADX INFO: renamed from: r */
    public static boolean m3840r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1985v0) {
            return ((AbstractC1985v0) obj).m4060m();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0274  */
    /* JADX WARN: Code duplicated, block: B:126:0x0277  */
    /* JADX WARN: Code duplicated, block: B:129:0x0290  */
    /* JADX WARN: Code duplicated, block: B:130:0x0293  */
    /* JADX WARN: Code duplicated, block: B:171:0x035d  */
    /* JADX WARN: Code duplicated, block: B:186:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b5  */
    /* JADX INFO: renamed from: u */
    public static C1893L0 m3841u(C1903Q0 c1903q0, C1979t0 c1979t0, C1979t0 c1979t1) {
        int i4;
        int iCharAt;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        char cCharAt;
        int i12;
        char cCharAt2;
        int i13;
        char cCharAt3;
        int i14;
        char cCharAt4;
        int i15;
        char cCharAt5;
        int i16;
        char cCharAt6;
        int i17;
        char cCharAt7;
        int i18;
        char cCharAt8;
        int i19;
        int i20;
        Object[] objArr;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Field fieldM3839E;
        char cCharAt9;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldM3839E2;
        int i31;
        Object obj2;
        Field fieldM3839E3;
        int i32;
        char cCharAt10;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        if (!(c1903q0 instanceof C1903Q0)) {
            c1903q0.getClass();
            throw new ClassCastException();
        }
        String str = c1903q0.f6603b;
        int length = str.length();
        int i36 = 55296;
        if (str.charAt(0) >= 55296) {
            int i37 = 1;
            while (true) {
                i4 = i37 + 1;
                if (str.charAt(i37) < 55296) {
                    break;
                }
                i37 = i4;
            }
        } else {
            i4 = 1;
        }
        int i38 = i4 + 1;
        int iCharAt2 = str.charAt(i4);
        if (iCharAt2 >= 55296) {
            int i39 = iCharAt2 & 8191;
            int i40 = 13;
            while (true) {
                i35 = i38 + 1;
                cCharAt13 = str.charAt(i38);
                if (cCharAt13 < 55296) {
                    break;
                }
                i39 |= (cCharAt13 & 8191) << i40;
                i40 += 13;
                i38 = i35;
            }
            iCharAt2 = i39 | (cCharAt13 << i40);
            i38 = i35;
        }
        if (iCharAt2 == 0) {
            i7 = 0;
            i9 = 0;
            iCharAt = 0;
            i6 = 0;
            i8 = 0;
            i10 = 0;
            iArr = f6571j;
            i5 = 0;
        } else {
            int i41 = i38 + 1;
            int iCharAt3 = str.charAt(i38);
            if (iCharAt3 >= 55296) {
                int i42 = iCharAt3 & 8191;
                int i43 = 13;
                while (true) {
                    i18 = i41 + 1;
                    cCharAt8 = str.charAt(i41);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt8 & 8191) << i43;
                    i43 += 13;
                    i41 = i18;
                }
                iCharAt3 = i42 | (cCharAt8 << i43);
                i41 = i18;
            }
            int i44 = i41 + 1;
            int iCharAt4 = str.charAt(i41);
            if (iCharAt4 >= 55296) {
                int i45 = iCharAt4 & 8191;
                int i46 = 13;
                while (true) {
                    i17 = i44 + 1;
                    cCharAt7 = str.charAt(i44);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt7 & 8191) << i46;
                    i46 += 13;
                    i44 = i17;
                }
                iCharAt4 = i45 | (cCharAt7 << i46);
                i44 = i17;
            }
            int i47 = i44 + 1;
            int iCharAt5 = str.charAt(i44);
            if (iCharAt5 >= 55296) {
                int i48 = iCharAt5 & 8191;
                int i49 = 13;
                while (true) {
                    i16 = i47 + 1;
                    cCharAt6 = str.charAt(i47);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt6 & 8191) << i49;
                    i49 += 13;
                    i47 = i16;
                }
                iCharAt5 = i48 | (cCharAt6 << i49);
                i47 = i16;
            }
            int i50 = i47 + 1;
            int iCharAt6 = str.charAt(i47);
            if (iCharAt6 >= 55296) {
                int i51 = iCharAt6 & 8191;
                int i52 = 13;
                while (true) {
                    i15 = i50 + 1;
                    cCharAt5 = str.charAt(i50);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt5 & 8191) << i52;
                    i52 += 13;
                    i50 = i15;
                }
                iCharAt6 = i51 | (cCharAt5 << i52);
                i50 = i15;
            }
            int i53 = i50 + 1;
            iCharAt = str.charAt(i50);
            if (iCharAt >= 55296) {
                int i54 = iCharAt & 8191;
                int i55 = 13;
                while (true) {
                    i14 = i53 + 1;
                    cCharAt4 = str.charAt(i53);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt4 & 8191) << i55;
                    i55 += 13;
                    i53 = i14;
                }
                iCharAt = i54 | (cCharAt4 << i55);
                i53 = i14;
            }
            int i56 = i53 + 1;
            int iCharAt7 = str.charAt(i53);
            if (iCharAt7 >= 55296) {
                int i57 = iCharAt7 & 8191;
                int i58 = 13;
                while (true) {
                    i13 = i56 + 1;
                    cCharAt3 = str.charAt(i56);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt3 & 8191) << i58;
                    i58 += 13;
                    i56 = i13;
                }
                iCharAt7 = i57 | (cCharAt3 << i58);
                i56 = i13;
            }
            int i59 = i56 + 1;
            int iCharAt8 = str.charAt(i56);
            if (iCharAt8 >= 55296) {
                int i60 = iCharAt8 & 8191;
                int i61 = 13;
                while (true) {
                    i12 = i59 + 1;
                    cCharAt2 = str.charAt(i59);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt2 & 8191) << i61;
                    i61 += 13;
                    i59 = i12;
                }
                iCharAt8 = i60 | (cCharAt2 << i61);
                i59 = i12;
            }
            int i62 = i59 + 1;
            int iCharAt9 = str.charAt(i59);
            if (iCharAt9 >= 55296) {
                int i63 = iCharAt9 & 8191;
                int i64 = 13;
                while (true) {
                    i11 = i62 + 1;
                    cCharAt = str.charAt(i62);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i63 |= (cCharAt & 8191) << i64;
                    i64 += 13;
                    i62 = i11;
                }
                iCharAt9 = i63 | (cCharAt << i64);
                i62 = i11;
            }
            int i65 = iCharAt3 + iCharAt3 + iCharAt4;
            i5 = iCharAt3;
            i38 = i62;
            iArr = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i66 = iCharAt7;
            i6 = iCharAt5;
            i7 = i66;
            i8 = iCharAt6;
            i9 = i65;
            i10 = iCharAt9;
        }
        Unsafe unsafe = f6572k;
        Object[] objArr2 = c1903q0.f6604c;
        Class<?> cls = c1903q0.f6602a.getClass();
        int i67 = i10 + i7;
        int i68 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[i68];
        int i69 = i67;
        int i70 = i10;
        int i71 = 0;
        int i72 = 0;
        while (i38 < length) {
            int i73 = i38 + 1;
            int iCharAt10 = str.charAt(i38);
            if (iCharAt10 >= i36) {
                int i74 = iCharAt10 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i34 = i75 + 1;
                    cCharAt12 = str.charAt(i75);
                    i19 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i74 |= (cCharAt12 & 8191) << i76;
                    i76 += 13;
                    i75 = i34;
                    length = i19;
                }
                iCharAt10 = i74 | (cCharAt12 << i76);
                i20 = i34;
            } else {
                i19 = length;
                i20 = i73;
            }
            int i77 = i20 + 1;
            int iCharAt11 = str.charAt(i20);
            Object[] objArr4 = objArr2;
            char c2 = 55296;
            if (iCharAt11 >= 55296) {
                int i78 = iCharAt11 & 8191;
                int i79 = 13;
                while (true) {
                    i33 = i77 + 1;
                    cCharAt11 = str.charAt(i77);
                    if (cCharAt11 < c2) {
                        break;
                    }
                    i78 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i77 = i33;
                    c2 = 55296;
                }
                iCharAt11 = i78 | (cCharAt11 << i79);
                i77 = i33;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i71] = i72;
                i71++;
            }
            int i80 = iCharAt11 & 255;
            int i81 = iCharAt10;
            int i82 = iCharAt11 & 2048;
            if (i80 >= 51) {
                int i83 = i77 + 1;
                int iCharAt12 = str.charAt(i77);
                char c4 = 55296;
                if (iCharAt12 >= 55296) {
                    int i84 = iCharAt12 & 8191;
                    int i85 = i83;
                    int i86 = 13;
                    while (true) {
                        i32 = i85 + 1;
                        cCharAt10 = str.charAt(i85);
                        if (cCharAt10 < c4) {
                            break;
                        }
                        i84 |= (cCharAt10 & 8191) << i86;
                        i86 += 13;
                        i85 = i32;
                        c4 = 55296;
                    }
                    iCharAt12 = i84 | (cCharAt10 << i86);
                    i27 = i32;
                } else {
                    i27 = i83;
                }
                int i87 = i27;
                int i88 = i80 - 51;
                int i89 = iCharAt12;
                if (i88 == 9 || i88 == 17) {
                    i28 = i9 + 1;
                    int i90 = i72 / 3;
                    objArr3[i90 + i90 + 1] = objArr4[i9];
                } else {
                    if (i88 != 12) {
                        i29 = i82;
                    } else if (c1903q0.m3876a() == 1 || i82 != 0) {
                        i28 = i9 + 1;
                        int i91 = i72 / 3;
                        objArr3[i91 + i91 + 1] = objArr4[i9];
                    } else {
                        i29 = 0;
                    }
                    i30 = i89 + i89;
                    i82 = i29;
                    obj = objArr4[i30];
                    if (obj instanceof Field) {
                        fieldM3839E2 = (Field) obj;
                    } else {
                        fieldM3839E2 = m3839E(cls, (String) obj);
                        objArr4[i30] = fieldM3839E2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM3839E2);
                    i31 = i30 + 1;
                    obj2 = objArr4[i31];
                    if (obj2 instanceof Field) {
                        fieldM3839E3 = (Field) obj2;
                    } else {
                        fieldM3839E3 = m3839E(cls, (String) obj2);
                        objArr4[i31] = fieldM3839E3;
                    }
                    i22 = i87;
                    i25 = iObjectFieldOffset3;
                    i21 = 55296;
                    objArr = objArr3;
                    i5 = i5;
                    cls = cls;
                    i24 = 0;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM3839E3);
                }
                i9 = i28;
                i29 = i82;
                i30 = i89 + i89;
                i82 = i29;
                obj = objArr4[i30];
                if (obj instanceof Field) {
                    fieldM3839E2 = (Field) obj;
                } else {
                    fieldM3839E2 = m3839E(cls, (String) obj);
                    objArr4[i30] = fieldM3839E2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM3839E2);
                i31 = i30 + 1;
                obj2 = objArr4[i31];
                if (obj2 instanceof Field) {
                    fieldM3839E3 = (Field) obj2;
                } else {
                    fieldM3839E3 = m3839E(cls, (String) obj2);
                    objArr4[i31] = fieldM3839E3;
                }
                i22 = i87;
                i25 = iObjectFieldOffset4;
                i21 = 55296;
                objArr = objArr3;
                i5 = i5;
                cls = cls;
                i24 = 0;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM3839E3);
            } else {
                int i92 = i9 + 1;
                Field fieldM3839E4 = m3839E(cls, (String) objArr4[i9]);
                objArr = objArr3;
                if (i80 == 9 || i80 == 17) {
                    int i93 = i72 / 3;
                    objArr[i93 + i93 + 1] = fieldM3839E4.getType();
                } else {
                    if (i80 != 27) {
                        if (i80 == 49) {
                            i9 += 2;
                            i26 = 1;
                        } else if (i80 == 12 || i80 == 30 || i80 == 44) {
                            i5 = i5;
                            if (c1903q0.m3876a() == 1 || i82 != 0) {
                                i9 += 2;
                                int i94 = i72 / 3;
                                objArr[i94 + i94 + 1] = objArr4[i92];
                                cls = cls;
                            } else {
                                cls = cls;
                                i9 = i92;
                                i82 = 0;
                            }
                        } else if (i80 == 50) {
                            int i95 = i9 + 2;
                            i70++;
                            iArr[i70] = i72;
                            int i96 = i72 / 3;
                            int i97 = i96 + i96;
                            objArr[i97] = objArr4[i92];
                            if (i82 != 0) {
                                i9 += 3;
                                objArr[i97 + 1] = objArr4[i95];
                            } else {
                                i9 = i95;
                                i82 = 0;
                            }
                            i5 = i5;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM3839E4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i80 > 17) {
                            i21 = 55296;
                            i22 = i77;
                            i23 = 0;
                        } else {
                            int i98 = i77 + 1;
                            int iCharAt13 = str.charAt(i77);
                            if (iCharAt13 >= 55296) {
                                int i99 = iCharAt13 & 8191;
                                int i100 = 13;
                                while (true) {
                                    i22 = i98 + 1;
                                    cCharAt9 = str.charAt(i98);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i99 |= (cCharAt9 & 8191) << i100;
                                    i100 += 13;
                                    i98 = i22;
                                }
                                iCharAt13 = i99 | (cCharAt9 << i100);
                            } else {
                                i22 = i98;
                            }
                            int i101 = (iCharAt13 / 32) + i5 + i5;
                            Object obj3 = objArr4[i101];
                            if (obj3 instanceof Field) {
                                fieldM3839E = (Field) obj3;
                            } else {
                                fieldM3839E = m3839E(cls, (String) obj3);
                                objArr4[i101] = fieldM3839E;
                            }
                            i23 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM3839E);
                            i21 = 55296;
                        }
                        if (i80 >= 18 && i80 <= 49) {
                            iArr[i69] = iObjectFieldOffset;
                            i69++;
                        }
                        i24 = i23;
                        i25 = iObjectFieldOffset;
                    } else {
                        i26 = 1;
                        i9 += 2;
                    }
                    int i102 = i72 / 3;
                    objArr[i102 + i102 + i26] = objArr4[i92];
                    cls = cls;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM3839E4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        i21 = 55296;
                        i22 = i77;
                        i23 = 0;
                    } else {
                        i21 = 55296;
                        i22 = i77;
                        i23 = 0;
                    }
                    if (i80 >= 18) {
                        iArr[i69] = iObjectFieldOffset;
                        i69++;
                    }
                    i24 = i23;
                    i25 = iObjectFieldOffset;
                }
                cls = cls;
                i9 = i92;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM3839E4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    i21 = 55296;
                    i22 = i77;
                    i23 = 0;
                } else {
                    i21 = 55296;
                    i22 = i77;
                    i23 = 0;
                }
                if (i80 >= 18) {
                    iArr[i69] = iObjectFieldOffset;
                    i69++;
                }
                i24 = i23;
                i25 = iObjectFieldOffset;
            }
            int i103 = i82;
            int i104 = i72 + 1;
            iArr2[i72] = i81;
            int i105 = i72 + 2;
            String str2 = str;
            iArr2[i104] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i103 != 0 ? Integer.MIN_VALUE : 0) | (i80 << 20) | i25;
            i72 += 3;
            iArr2[i105] = (i24 << 20) | iObjectFieldOffset2;
            cls = cls;
            objArr2 = objArr4;
            i36 = i21;
            length = i19;
            objArr3 = objArr;
            i5 = i5;
            i38 = i22;
            str = str2;
        }
        return new C1893L0(iArr2, objArr3, i6, i8, c1903q0.f6602a, iArr, i10, i67, c1979t0, c1979t1);
    }

    /* JADX INFO: renamed from: v */
    public static int m3842v(long j4, Object obj) {
        return ((Integer) AbstractC1923a1.m3943h(j4, obj)).intValue();
    }

    /* JADX INFO: renamed from: x */
    public static int m3843x(int i4) {
        return (i4 >>> 20) & 255;
    }

    /* JADX INFO: renamed from: z */
    public static long m3844z(long j4, Object obj) {
        return ((Long) AbstractC1923a1.m3943h(j4, obj)).longValue();
    }

    /* JADX INFO: renamed from: A */
    public final InterfaceC1991x0 m3845A(int i4) {
        int i5 = i4 / 3;
        return (InterfaceC1991x0) this.f6574b[i5 + i5 + 1];
    }

    /* JADX INFO: renamed from: B */
    public final InterfaceC1904R0 m3846B(int i4) {
        int i5 = i4 / 3;
        int i6 = i5 + i5;
        Object[] objArr = this.f6574b;
        InterfaceC1904R0 interfaceC1904R0 = (InterfaceC1904R0) objArr[i6];
        if (interfaceC1904R0 != null) {
            return interfaceC1904R0;
        }
        InterfaceC1904R0 interfaceC1904R0M3872a = C1899O0.f6595c.m3872a((Class) objArr[i6 + 1]);
        objArr[i6] = interfaceC1904R0M3872a;
        return interfaceC1904R0M3872a;
    }

    /* JADX INFO: renamed from: C */
    public final Object m3847C(int i4, Object obj) {
        InterfaceC1904R0 interfaceC1904R0M3846B = m3846B(i4);
        int iM3869y = m3869y(i4) & 1048575;
        if (!m3864p(i4, obj)) {
            return interfaceC1904R0M3846B.mo3853e();
        }
        Object object = f6572k.getObject(obj, iM3869y);
        if (m3840r(object)) {
            return object;
        }
        AbstractC1985v0 abstractC1985v0Mo3853e = interfaceC1904R0M3846B.mo3853e();
        if (object != null) {
            interfaceC1904R0M3846B.mo3850b(abstractC1985v0Mo3853e, object);
        }
        return abstractC1985v0Mo3853e;
    }

    /* JADX INFO: renamed from: D */
    public final Object m3848D(int i4, int i5, Object obj) {
        InterfaceC1904R0 interfaceC1904R0M3846B = m3846B(i5);
        if (!m3866s(i4, i5, obj)) {
            return interfaceC1904R0M3846B.mo3853e();
        }
        Object object = f6572k.getObject(obj, m3869y(i5) & 1048575);
        if (m3840r(object)) {
            return object;
        }
        AbstractC1985v0 abstractC1985v0Mo3853e = interfaceC1904R0M3846B.mo3853e();
        if (object != null) {
            interfaceC1904R0M3846B.mo3850b(abstractC1985v0Mo3853e, object);
        }
        return abstractC1985v0Mo3853e;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: a */
    public final void mo3849a(Object obj) {
        if (!m3840r(obj)) {
            return;
        }
        if (obj instanceof AbstractC1985v0) {
            AbstractC1985v0 abstractC1985v0 = (AbstractC1985v0) obj;
            abstractC1985v0.m4059l();
            abstractC1985v0.zza = 0;
            abstractC1985v0.m4058j();
        }
        int i4 = 0;
        while (true) {
            int[] iArr = this.f6573a;
            if (i4 >= iArr.length) {
                this.f6581i.getClass();
                C1912V0 c1912v0 = ((AbstractC1985v0) obj).zzc;
                if (c1912v0.f6625e) {
                    c1912v0.f6625e = false;
                    return;
                }
                return;
            }
            int iM3869y = m3869y(i4);
            int i5 = 1048575 & iM3869y;
            int iM3843x = m3843x(iM3869y);
            long j4 = i5;
            if (iM3843x != 9) {
                if (iM3843x != 60 && iM3843x != 68) {
                    switch (iM3843x) {
                        case 17:
                            if (m3864p(i4, obj)) {
                                m3846B(i4).mo3849a(f6572k.getObject(obj, j4));
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            AbstractC1946i0 abstractC1946i0 = (AbstractC1946i0) ((InterfaceC1997z0) AbstractC1923a1.m3943h(j4, obj));
                            if (abstractC1946i0.f6654i) {
                                abstractC1946i0.f6654i = false;
                            }
                            break;
                        case 50:
                            Unsafe unsafe = f6572k;
                            Object object = unsafe.getObject(obj, j4);
                            if (object != null) {
                                ((C1882H0) object).f6554i = false;
                                unsafe.putObject(obj, j4, object);
                            }
                            break;
                    }
                } else if (m3866s(iArr[i4], i4, obj)) {
                    m3846B(i4).mo3849a(f6572k.getObject(obj, j4));
                }
            } else if (m3864p(i4, obj)) {
                m3846B(i4).mo3849a(f6572k.getObject(obj, j4));
            }
            i4 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: b */
    public final void mo3850b(Object obj, Object obj2) {
        Object obj3;
        if (!m3840r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i4 = 0;
        while (true) {
            int[] iArr = this.f6573a;
            if (i4 >= iArr.length) {
                AbstractC1906S0.m3892p(obj, obj2);
                return;
            }
            int iM3869y = m3869y(i4);
            int i5 = iM3869y & 1048575;
            int iM3843x = m3843x(iM3869y);
            int i6 = iArr[i4];
            long j4 = i5;
            switch (iM3843x) {
                case 0:
                    if (!m3864p(i4, obj2)) {
                        obj3 = obj;
                    } else {
                        AbstractC1920Z0 abstractC1920Z0 = AbstractC1923a1.f6632c;
                        obj3 = obj;
                        abstractC1920Z0.mo3913e(obj3, j4, abstractC1920Z0.mo3909a(j4, obj2));
                        m3860l(i4, obj3);
                    }
                    break;
                case 1:
                    if (m3864p(i4, obj2)) {
                        AbstractC1920Z0 abstractC1920Z1 = AbstractC1923a1.f6632c;
                        abstractC1920Z1.mo3914f(obj, j4, abstractC1920Z1.mo3910b(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3946k(obj, j4, AbstractC1923a1.m3941f(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3946k(obj, j4, AbstractC1923a1.m3941f(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3945j(obj, j4, AbstractC1923a1.m3940e(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3946k(obj, j4, AbstractC1923a1.m3941f(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3945j(obj, j4, AbstractC1923a1.m3940e(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m3864p(i4, obj2)) {
                        AbstractC1920Z0 abstractC1920Z2 = AbstractC1923a1.f6632c;
                        abstractC1920Z2.mo3911c(obj, j4, abstractC1920Z2.mo3915g(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3947l(j4, obj, AbstractC1923a1.m3943h(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m3858j(obj, i4, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3947l(j4, obj, AbstractC1923a1.m3943h(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3945j(obj, j4, AbstractC1923a1.m3940e(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3945j(obj, j4, AbstractC1923a1.m3940e(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3945j(obj, j4, AbstractC1923a1.m3940e(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3946k(obj, j4, AbstractC1923a1.m3941f(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3945j(obj, j4, AbstractC1923a1.m3940e(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m3864p(i4, obj2)) {
                        AbstractC1923a1.m3946k(obj, j4, AbstractC1923a1.m3941f(j4, obj2));
                        m3860l(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m3858j(obj, i4, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    InterfaceC1997z0 interfaceC1997z0Mo3874a = (InterfaceC1997z0) AbstractC1923a1.m3943h(j4, obj);
                    InterfaceC1997z0 interfaceC1997z0 = (InterfaceC1997z0) AbstractC1923a1.m3943h(j4, obj2);
                    int size = interfaceC1997z0Mo3874a.size();
                    int size2 = interfaceC1997z0.size();
                    if (size > 0 && size2 > 0) {
                        if (!((AbstractC1946i0) interfaceC1997z0Mo3874a).f6654i) {
                            interfaceC1997z0Mo3874a = interfaceC1997z0Mo3874a.mo3874a(size2 + size);
                        }
                        interfaceC1997z0Mo3874a.addAll(interfaceC1997z0);
                    }
                    if (size > 0) {
                        interfaceC1997z0 = interfaceC1997z0Mo3874a;
                    }
                    AbstractC1923a1.m3947l(j4, obj, interfaceC1997z0);
                    obj3 = obj;
                    break;
                case 50:
                    C1979t0 c1979t0 = AbstractC1906S0.f6608a;
                    AbstractC1923a1.m3947l(j4, obj, C1979t0.m4043c(AbstractC1923a1.m3943h(j4, obj), AbstractC1923a1.m3943h(j4, obj2)));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (m3866s(i6, i4, obj2)) {
                        AbstractC1923a1.m3947l(j4, obj, AbstractC1923a1.m3943h(j4, obj2));
                        AbstractC1923a1.m3945j(obj, iArr[i4 + 2] & 1048575, i6);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m3859k(obj, i4, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m3866s(i6, i4, obj2)) {
                        AbstractC1923a1.m3947l(j4, obj, AbstractC1923a1.m3943h(j4, obj2));
                        AbstractC1923a1.m3945j(obj, iArr[i4 + 2] & 1048575, i6);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m3859k(obj, i4, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i4 += 3;
            obj = obj3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: c */
    public final void mo3851c(Object obj, C1879G0 c1879g0) throws C1711k {
        int i4;
        Unsafe unsafe = f6572k;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        while (true) {
            int[] iArr = this.f6573a;
            if (i6 >= iArr.length) {
                ((AbstractC1985v0) obj).zzc.m3907d(c1879g0);
                return;
            }
            int iM3869y = m3869y(i6);
            int iM3843x = m3843x(iM3869y);
            int i9 = iArr[i6];
            if (iM3843x <= 17) {
                int i10 = iArr[i6 + 2];
                int i11 = i10 & i5;
                if (i11 != i8) {
                    i7 = i11 == i5 ? 0 : unsafe.getInt(obj, i11);
                    i8 = i11;
                }
                i4 = 1 << (i10 >>> 20);
            } else {
                i4 = 0;
            }
            long j4 = iM3869y & i5;
            switch (iM3843x) {
                case 0:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4023c0(Double.doubleToRawLongBits(AbstractC1923a1.f6632c.mo3909a(j4, obj)), i9);
                    }
                    break;
                case 1:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4021a0(i9, Float.floatToRawIntBits(AbstractC1923a1.f6632c.mo3910b(j4, obj)));
                    }
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4031k0(unsafe.getLong(obj, j4), i9);
                    }
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4031k0(unsafe.getLong(obj, j4), i9);
                    }
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4025e0(i9, unsafe.getInt(obj, j4));
                    }
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4023c0(unsafe.getLong(obj, j4), i9);
                    }
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4021a0(i9, unsafe.getInt(obj, j4));
                    }
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (!m3865q(obj, i6, i8, i7, i4)) {
                        continue;
                    } else {
                        byte bMo3915g = AbstractC1923a1.f6632c.mo3915g(j4, obj);
                        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
                        c1964o0.m4030j0(i9 << 3);
                        int i12 = c1964o0.f6691h;
                        try {
                            int i13 = i12 + 1;
                            try {
                                c1964o0.f6689f[i12] = bMo3915g;
                                c1964o0.f6691h = i13;
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                                i12 = i13;
                                throw new C1711k(i12, c1964o0.f6690g, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e4) {
                            e = e4;
                        }
                    }
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        Object object = unsafe.getObject(obj, j4);
                        if (object instanceof String) {
                            ((C1964o0) c1879g0.f6544a).m4027g0(i9, (String) object);
                        } else {
                            ((C1964o0) c1879g0.f6544a).m4020Z(i9, (C1961n0) object);
                        }
                    }
                    break;
                case 9:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        c1879g0.m3831d(i9, unsafe.getObject(obj, j4), m3846B(i6));
                    }
                    break;
                case 10:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4020Z(i9, (C1961n0) unsafe.getObject(obj, j4));
                    }
                    break;
                case 11:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4029i0(i9, unsafe.getInt(obj, j4));
                    }
                    break;
                case 12:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4025e0(i9, unsafe.getInt(obj, j4));
                    }
                    break;
                case 13:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4021a0(i9, unsafe.getInt(obj, j4));
                    }
                    break;
                case 14:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        ((C1964o0) c1879g0.f6544a).m4023c0(unsafe.getLong(obj, j4), i9);
                    }
                    break;
                case 15:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        int i14 = unsafe.getInt(obj, j4);
                        ((C1964o0) c1879g0.f6544a).m4029i0(i9, (i14 >> 31) ^ (i14 + i14));
                    }
                    break;
                case 16:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        long j5 = unsafe.getLong(obj, j4);
                        ((C1964o0) c1879g0.f6544a).m4031k0((j5 >> 63) ^ (j5 + j5), i9);
                    }
                    break;
                case 17:
                    if (m3865q(obj, i6, i8, i7, i4)) {
                        c1879g0.m3830c(i9, unsafe.getObject(obj, j4), m3846B(i6));
                    }
                    break;
                case 18:
                    AbstractC1906S0.m3894r(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 19:
                    AbstractC1906S0.m3898v(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 20:
                    AbstractC1906S0.m3900x(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 21:
                    AbstractC1906S0.m3880d(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 22:
                    AbstractC1906S0.m3899w(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 23:
                    AbstractC1906S0.m3897u(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 24:
                    AbstractC1906S0.m3896t(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 25:
                    AbstractC1906S0.m3893q(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 26:
                    int i15 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j4);
                    C1979t0 c1979t0 = AbstractC1906S0.f6608a;
                    if (list != null && !list.isEmpty()) {
                        c1879g0.getClass();
                        for (int i16 = 0; i16 < list.size(); i16++) {
                            ((C1964o0) c1879g0.f6544a).m4027g0(i15, (String) list.get(i16));
                        }
                    }
                    break;
                case 27:
                    int i17 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j4);
                    InterfaceC1904R0 interfaceC1904R0M3846B = m3846B(i6);
                    C1979t0 c1979t1 = AbstractC1906S0.f6608a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i18 = 0; i18 < list2.size(); i18++) {
                            c1879g0.m3831d(i17, list2.get(i18), interfaceC1904R0M3846B);
                        }
                    }
                    break;
                case 28:
                    int i19 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j4);
                    C1979t0 c1979t2 = AbstractC1906S0.f6608a;
                    if (list3 != null && !list3.isEmpty()) {
                        c1879g0.getClass();
                        for (int i20 = 0; i20 < list3.size(); i20++) {
                            ((C1964o0) c1879g0.f6544a).m4020Z(i19, (C1961n0) list3.get(i20));
                        }
                    }
                    break;
                case 29:
                    AbstractC1906S0.m3879c(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 30:
                    AbstractC1906S0.m3895s(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 31:
                    AbstractC1906S0.m3901y(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 32:
                    AbstractC1906S0.m3902z(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 33:
                    AbstractC1906S0.m3877a(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 34:
                    AbstractC1906S0.m3878b(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, false);
                    break;
                case 35:
                    AbstractC1906S0.m3894r(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 36:
                    AbstractC1906S0.m3898v(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 37:
                    AbstractC1906S0.m3900x(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 38:
                    AbstractC1906S0.m3880d(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 39:
                    AbstractC1906S0.m3899w(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 40:
                    AbstractC1906S0.m3897u(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 41:
                    AbstractC1906S0.m3896t(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 42:
                    AbstractC1906S0.m3893q(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 43:
                    AbstractC1906S0.m3879c(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 44:
                    AbstractC1906S0.m3895s(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 45:
                    AbstractC1906S0.m3901y(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 46:
                    AbstractC1906S0.m3902z(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 47:
                    AbstractC1906S0.m3877a(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 48:
                    AbstractC1906S0.m3878b(iArr[i6], (List) unsafe.getObject(obj, j4), c1879g0, true);
                    break;
                case 49:
                    int i21 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j4);
                    InterfaceC1904R0 interfaceC1904R0M3846B2 = m3846B(i6);
                    C1979t0 c1979t3 = AbstractC1906S0.f6608a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i22 = 0; i22 < list4.size(); i22++) {
                            c1879g0.m3830c(i21, list4.get(i22), interfaceC1904R0M3846B2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j4) != null) {
                        int i23 = i6 / 3;
                        throw AbstractC2864i.m5504b(this.f6574b[i23 + i23]);
                    }
                    break;
                    break;
                case 51:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4023c0(Double.doubleToRawLongBits(((Double) AbstractC1923a1.m3943h(j4, obj)).doubleValue()), i9);
                    }
                    break;
                case 52:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4021a0(i9, Float.floatToRawIntBits(((Float) AbstractC1923a1.m3943h(j4, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4031k0(m3844z(j4, obj), i9);
                    }
                    break;
                case 54:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4031k0(m3844z(j4, obj), i9);
                    }
                    break;
                case 55:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4025e0(i9, m3842v(j4, obj));
                    }
                    break;
                case 56:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4023c0(m3844z(j4, obj), i9);
                    }
                    break;
                case 57:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4021a0(i9, m3842v(j4, obj));
                    }
                    break;
                case 58:
                    if (!m3866s(i9, i6, obj)) {
                        continue;
                    } else {
                        byte bBooleanValue = ((Boolean) AbstractC1923a1.m3943h(j4, obj)).booleanValue();
                        C1964o0 c1964o1 = (C1964o0) c1879g0.f6544a;
                        c1964o1.m4030j0(i9 << 3);
                        int i24 = c1964o1.f6691h;
                        try {
                            int i25 = i24 + 1;
                            try {
                                c1964o1.f6689f[i24] = bBooleanValue;
                                c1964o1.f6691h = i25;
                            } catch (IndexOutOfBoundsException e5) {
                                e = e5;
                                i24 = i25;
                                throw new C1711k(i24, c1964o1.f6690g, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e6) {
                            e = e6;
                        }
                    }
                    break;
                case 59:
                    if (m3866s(i9, i6, obj)) {
                        Object object2 = unsafe.getObject(obj, j4);
                        if (object2 instanceof String) {
                            ((C1964o0) c1879g0.f6544a).m4027g0(i9, (String) object2);
                        } else {
                            ((C1964o0) c1879g0.f6544a).m4020Z(i9, (C1961n0) object2);
                        }
                    }
                    break;
                case 60:
                    if (m3866s(i9, i6, obj)) {
                        c1879g0.m3831d(i9, unsafe.getObject(obj, j4), m3846B(i6));
                    }
                    break;
                case 61:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4020Z(i9, (C1961n0) unsafe.getObject(obj, j4));
                    }
                    break;
                case 62:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4029i0(i9, m3842v(j4, obj));
                    }
                    break;
                case 63:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4025e0(i9, m3842v(j4, obj));
                    }
                    break;
                case 64:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4021a0(i9, m3842v(j4, obj));
                    }
                    break;
                case 65:
                    if (m3866s(i9, i6, obj)) {
                        ((C1964o0) c1879g0.f6544a).m4023c0(m3844z(j4, obj), i9);
                    }
                    break;
                case 66:
                    if (m3866s(i9, i6, obj)) {
                        int iM3842v = m3842v(j4, obj);
                        ((C1964o0) c1879g0.f6544a).m4029i0(i9, (iM3842v >> 31) ^ (iM3842v + iM3842v));
                    }
                    break;
                case 67:
                    if (m3866s(i9, i6, obj)) {
                        long jM3844z = m3844z(j4, obj);
                        ((C1964o0) c1879g0.f6544a).m4031k0((jM3844z >> 63) ^ (jM3844z + jM3844z), i9);
                    }
                    break;
                case 68:
                    if (m3866s(i9, i6, obj)) {
                        c1879g0.m3830c(i9, unsafe.getObject(obj, j4), m3846B(i6));
                    }
                    break;
            }
            i6 += 3;
            i5 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[PHI: r1
      0x00db: PHI (r1v34 int) = (r1v10 int), (r1v35 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: d */
    public final int mo3852d(AbstractC1985v0 abstractC1985v0) {
        int i4;
        long jDoubleToLongBits;
        int i5;
        int iFloatToIntBits;
        int i6;
        int i7;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = this.f6573a;
            if (i8 >= iArr.length) {
                return abstractC1985v0.zzc.hashCode() + (i9 * 53);
            }
            int iM3869y = m3869y(i8);
            int i10 = 1048575 & iM3869y;
            int iM3843x = m3843x(iM3869y);
            int i11 = iArr[i8];
            long j4 = i10;
            int i12 = 1237;
            int iHashCode = 37;
            switch (iM3843x) {
                case 0:
                    i4 = i9 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(AbstractC1923a1.f6632c.mo3909a(j4, abstractC1985v0));
                    Charset charset = AbstractC1861A0.f6498a;
                    i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i5 = i9 * 53;
                    iFloatToIntBits = Float.floatToIntBits(AbstractC1923a1.f6632c.mo3910b(j4, abstractC1985v0));
                    i9 = iFloatToIntBits + i5;
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    i4 = i9 * 53;
                    jDoubleToLongBits = AbstractC1923a1.m3941f(j4, abstractC1985v0);
                    Charset charset2 = AbstractC1861A0.f6498a;
                    i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    i4 = i9 * 53;
                    jDoubleToLongBits = AbstractC1923a1.m3941f(j4, abstractC1985v0);
                    Charset charset3 = AbstractC1861A0.f6498a;
                    i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    i5 = i9 * 53;
                    iFloatToIntBits = AbstractC1923a1.m3940e(j4, abstractC1985v0);
                    i9 = iFloatToIntBits + i5;
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    i4 = i9 * 53;
                    jDoubleToLongBits = AbstractC1923a1.m3941f(j4, abstractC1985v0);
                    Charset charset4 = AbstractC1861A0.f6498a;
                    i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    i5 = i9 * 53;
                    iFloatToIntBits = AbstractC1923a1.m3940e(j4, abstractC1985v0);
                    i9 = iFloatToIntBits + i5;
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    i6 = i9 * 53;
                    boolean zMo3915g = AbstractC1923a1.f6632c.mo3915g(j4, abstractC1985v0);
                    Charset charset5 = AbstractC1861A0.f6498a;
                    if (zMo3915g) {
                        i12 = 1231;
                    }
                    i9 = i12 + i6;
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    i5 = i9 * 53;
                    iFloatToIntBits = ((String) AbstractC1923a1.m3943h(j4, abstractC1985v0)).hashCode();
                    i9 = iFloatToIntBits + i5;
                    break;
                case 9:
                    i7 = i9 * 53;
                    Object objM3943h = AbstractC1923a1.m3943h(j4, abstractC1985v0);
                    if (objM3943h != null) {
                        iHashCode = objM3943h.hashCode();
                    }
                    i9 = i7 + iHashCode;
                    break;
                case 10:
                    i5 = i9 * 53;
                    iFloatToIntBits = AbstractC1923a1.m3943h(j4, abstractC1985v0).hashCode();
                    i9 = iFloatToIntBits + i5;
                    break;
                case 11:
                    i5 = i9 * 53;
                    iFloatToIntBits = AbstractC1923a1.m3940e(j4, abstractC1985v0);
                    i9 = iFloatToIntBits + i5;
                    break;
                case 12:
                    i5 = i9 * 53;
                    iFloatToIntBits = AbstractC1923a1.m3940e(j4, abstractC1985v0);
                    i9 = iFloatToIntBits + i5;
                    break;
                case 13:
                    i5 = i9 * 53;
                    iFloatToIntBits = AbstractC1923a1.m3940e(j4, abstractC1985v0);
                    i9 = iFloatToIntBits + i5;
                    break;
                case 14:
                    i4 = i9 * 53;
                    jDoubleToLongBits = AbstractC1923a1.m3941f(j4, abstractC1985v0);
                    Charset charset6 = AbstractC1861A0.f6498a;
                    i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i5 = i9 * 53;
                    iFloatToIntBits = AbstractC1923a1.m3940e(j4, abstractC1985v0);
                    i9 = iFloatToIntBits + i5;
                    break;
                case 16:
                    i4 = i9 * 53;
                    jDoubleToLongBits = AbstractC1923a1.m3941f(j4, abstractC1985v0);
                    Charset charset7 = AbstractC1861A0.f6498a;
                    i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i7 = i9 * 53;
                    Object objM3943h2 = AbstractC1923a1.m3943h(j4, abstractC1985v0);
                    if (objM3943h2 != null) {
                        iHashCode = objM3943h2.hashCode();
                    }
                    i9 = i7 + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i5 = i9 * 53;
                    iFloatToIntBits = AbstractC1923a1.m3943h(j4, abstractC1985v0).hashCode();
                    i9 = iFloatToIntBits + i5;
                    break;
                case 50:
                    i5 = i9 * 53;
                    iFloatToIntBits = AbstractC1923a1.m3943h(j4, abstractC1985v0).hashCode();
                    i9 = iFloatToIntBits + i5;
                    break;
                case 51:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i4 = i9 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) AbstractC1923a1.m3943h(j4, abstractC1985v0)).doubleValue());
                        Charset charset8 = AbstractC1861A0.f6498a;
                        i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i5 = i9 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) AbstractC1923a1.m3943h(j4, abstractC1985v0)).floatValue());
                        i9 = iFloatToIntBits + i5;
                    }
                    break;
                case 53:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i4 = i9 * 53;
                        jDoubleToLongBits = m3844z(j4, abstractC1985v0);
                        Charset charset9 = AbstractC1861A0.f6498a;
                        i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i4 = i9 * 53;
                        jDoubleToLongBits = m3844z(j4, abstractC1985v0);
                        Charset charset10 = AbstractC1861A0.f6498a;
                        i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i5 = i9 * 53;
                        iFloatToIntBits = m3842v(j4, abstractC1985v0);
                        i9 = iFloatToIntBits + i5;
                    }
                    break;
                case 56:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i4 = i9 * 53;
                        jDoubleToLongBits = m3844z(j4, abstractC1985v0);
                        Charset charset11 = AbstractC1861A0.f6498a;
                        i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i5 = i9 * 53;
                        iFloatToIntBits = m3842v(j4, abstractC1985v0);
                        i9 = iFloatToIntBits + i5;
                    }
                    break;
                case 58:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i6 = i9 * 53;
                        boolean zBooleanValue = ((Boolean) AbstractC1923a1.m3943h(j4, abstractC1985v0)).booleanValue();
                        Charset charset12 = AbstractC1861A0.f6498a;
                        if (zBooleanValue) {
                            i12 = 1231;
                        }
                        i9 = i12 + i6;
                    }
                    break;
                case 59:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i5 = i9 * 53;
                        iFloatToIntBits = ((String) AbstractC1923a1.m3943h(j4, abstractC1985v0)).hashCode();
                        i9 = iFloatToIntBits + i5;
                    }
                    break;
                case 60:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i5 = i9 * 53;
                        iFloatToIntBits = AbstractC1923a1.m3943h(j4, abstractC1985v0).hashCode();
                        i9 = iFloatToIntBits + i5;
                    }
                    break;
                case 61:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i5 = i9 * 53;
                        iFloatToIntBits = AbstractC1923a1.m3943h(j4, abstractC1985v0).hashCode();
                        i9 = iFloatToIntBits + i5;
                    }
                    break;
                case 62:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i5 = i9 * 53;
                        iFloatToIntBits = m3842v(j4, abstractC1985v0);
                        i9 = iFloatToIntBits + i5;
                    }
                    break;
                case 63:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i5 = i9 * 53;
                        iFloatToIntBits = m3842v(j4, abstractC1985v0);
                        i9 = iFloatToIntBits + i5;
                    }
                    break;
                case 64:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i5 = i9 * 53;
                        iFloatToIntBits = m3842v(j4, abstractC1985v0);
                        i9 = iFloatToIntBits + i5;
                    }
                    break;
                case 65:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i4 = i9 * 53;
                        jDoubleToLongBits = m3844z(j4, abstractC1985v0);
                        Charset charset13 = AbstractC1861A0.f6498a;
                        i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i5 = i9 * 53;
                        iFloatToIntBits = m3842v(j4, abstractC1985v0);
                        i9 = iFloatToIntBits + i5;
                    }
                    break;
                case 67:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i4 = i9 * 53;
                        jDoubleToLongBits = m3844z(j4, abstractC1985v0);
                        Charset charset14 = AbstractC1861A0.f6498a;
                        i9 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (m3866s(i11, i8, abstractC1985v0)) {
                        i5 = i9 * 53;
                        iFloatToIntBits = AbstractC1923a1.m3943h(j4, abstractC1985v0).hashCode();
                        i9 = iFloatToIntBits + i5;
                    }
                    break;
            }
            i8 += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: e */
    public final AbstractC1985v0 mo3853e() {
        return (AbstractC1985v0) ((AbstractC1985v0) this.f6577e).mo3806d(4);
    }

    /* JADX WARN: Code duplicated, block: B:142:0x03be  */
    /* JADX WARN: Code duplicated, block: B:186:0x04dc  */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: f */
    public final int mo3854f(AbstractC1943h0 abstractC1943h0) {
        int i4;
        int iM4017W;
        int iM4018X;
        int iM3884h;
        int i5;
        int iMo3987b;
        int iM4017W2;
        int size;
        int iM3890n;
        int iM4017W3;
        int iM4017W4;
        int iM4017W5;
        int iMo3987b2;
        int iM4017W6;
        int iM4018X2;
        Unsafe unsafe = f6572k;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int iM2659i = 0;
        while (true) {
            int[] iArr = this.f6573a;
            if (i8 >= iArr.length) {
                return ((AbstractC1985v0) abstractC1943h0).zzc.m3905a() + iM2659i;
            }
            int iM3869y = m3869y(i8);
            int iM3843x = m3843x(iM3869y);
            int i10 = iArr[i8];
            int i11 = iArr[i8 + 2];
            int i12 = i11 & i6;
            if (iM3843x <= 17) {
                if (i12 != i7) {
                    i9 = i12 == i6 ? 0 : unsafe.getInt(abstractC1943h0, i12);
                    i7 = i12;
                }
                i4 = 1 << (i11 >>> 20);
            } else {
                i4 = 0;
            }
            int i13 = iM3869y & i6;
            if (iM3843x >= EnumC1976s0.f6707j.f6711i) {
                EnumC1976s0.f6708k.getClass();
            }
            long j4 = i13;
            switch (iM3843x) {
                case 0:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 8, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 1:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 4, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        long j5 = unsafe.getLong(abstractC1943h0, j4);
                        iM4017W = C1964o0.m4017W(i10 << 3);
                        iM4018X = C1964o0.m4018X(j5);
                        iM3884h = iM4018X + iM4017W;
                        iM2659i += iM3884h;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        long j6 = unsafe.getLong(abstractC1943h0, j4);
                        iM4017W = C1964o0.m4017W(i10 << 3);
                        iM4018X = C1964o0.m4018X(j6);
                        iM3884h = iM4018X + iM4017W;
                        iM2659i += iM3884h;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        long j7 = unsafe.getInt(abstractC1943h0, j4);
                        iM4017W = C1964o0.m4017W(i10 << 3);
                        iM4018X = C1964o0.m4018X(j7);
                        iM3884h = iM4018X + iM4017W;
                        iM2659i += iM3884h;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 8, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 4, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 1, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(abstractC1943h0, j4);
                        if (object instanceof C1961n0) {
                            int iM4017W7 = C1964o0.m4017W(i14);
                            int iMo4000d = ((C1961n0) object).mo4000d();
                            iM2659i = AbstractC1489d.m2660j(iMo4000d, iMo4000d, iM4017W7, iM2659i);
                        } else {
                            iM4017W = C1964o0.m4017W(i14);
                            iM4018X = C1964o0.m4016V((String) object);
                            iM3884h = iM4018X + iM4017W;
                            iM2659i += iM3884h;
                        }
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 9:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        Object object2 = unsafe.getObject(abstractC1943h0, j4);
                        InterfaceC1904R0 interfaceC1904R0M3846B = m3846B(i8);
                        C1979t0 c1979t0 = AbstractC1906S0.f6608a;
                        int iM4017W8 = C1964o0.m4017W(i10 << 3);
                        int iMo3987b3 = ((AbstractC1943h0) object2).mo3987b(interfaceC1904R0M3846B);
                        iM2659i = AbstractC1489d.m2660j(iMo3987b3, iMo3987b3, iM4017W8, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 10:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        C1961n0 c1961n0 = (C1961n0) unsafe.getObject(abstractC1943h0, j4);
                        int iM4017W9 = C1964o0.m4017W(i10 << 3);
                        int iMo4000d2 = c1961n0.mo4000d();
                        iM2659i = AbstractC1489d.m2660j(iMo4000d2, iMo4000d2, iM4017W9, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 11:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        iM2659i = AbstractC1489d.m2659i(unsafe.getInt(abstractC1943h0, j4), C1964o0.m4017W(i10 << 3), iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 12:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        long j8 = unsafe.getInt(abstractC1943h0, j4);
                        iM4017W = C1964o0.m4017W(i10 << 3);
                        iM4018X = C1964o0.m4018X(j8);
                        iM3884h = iM4018X + iM4017W;
                        iM2659i += iM3884h;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 13:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 4, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 14:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 8, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 15:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        int i15 = unsafe.getInt(abstractC1943h0, j4);
                        iM2659i = AbstractC1489d.m2659i((i15 >> 31) ^ (i15 + i15), C1964o0.m4017W(i10 << 3), iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 16:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        long j9 = unsafe.getLong(abstractC1943h0, j4);
                        iM4017W = C1964o0.m4017W(i10 << 3);
                        iM4018X = C1964o0.m4018X((j9 >> 63) ^ (j9 + j9));
                        iM3884h = iM4018X + iM4017W;
                        iM2659i += iM3884h;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 17:
                    if (m3865q(abstractC1943h0, i8, i7, i9, i4)) {
                        AbstractC1943h0 abstractC1943h1 = (AbstractC1943h0) unsafe.getObject(abstractC1943h0, j4);
                        InterfaceC1904R0 interfaceC1904R0M3846B2 = m3846B(i8);
                        int iM4017W10 = C1964o0.m4017W(i10 << 3);
                        i5 = iM4017W10 + iM4017W10;
                        iMo3987b = abstractC1943h1.mo3987b(interfaceC1904R0M3846B2);
                        iM3884h = iMo3987b + i5;
                        iM2659i += iM3884h;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 18:
                    iM3884h = AbstractC1906S0.m3884h(i10, (List) unsafe.getObject(abstractC1943h0, j4));
                    iM2659i += iM3884h;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 19:
                    iM3884h = AbstractC1906S0.m3883g(i10, (List) unsafe.getObject(abstractC1943h0, j4));
                    iM2659i += iM3884h;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t1 = AbstractC1906S0.f6608a;
                    if (list.size() == 0) {
                        iM4017W2 = 0;
                    } else {
                        iM4017W2 = (C1964o0.m4017W(i10 << 3) * list.size()) + AbstractC1906S0.m3886j(list);
                    }
                    iM2659i += iM4017W2;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t2 = AbstractC1906S0.f6608a;
                    size = list2.size();
                    if (size == 0) {
                        iM4017W4 = 0;
                    } else {
                        iM3890n = AbstractC1906S0.m3890n(list2);
                        iM4017W3 = C1964o0.m4017W(i10 << 3);
                        iM4017W4 = (iM4017W3 * size) + iM3890n;
                    }
                    iM2659i += iM4017W4;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t3 = AbstractC1906S0.f6608a;
                    size = list3.size();
                    if (size == 0) {
                        iM4017W4 = 0;
                    } else {
                        iM3890n = AbstractC1906S0.m3885i(list3);
                        iM4017W3 = C1964o0.m4017W(i10 << 3);
                        iM4017W4 = (iM4017W3 * size) + iM3890n;
                    }
                    iM2659i += iM4017W4;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 23:
                    iM3884h = AbstractC1906S0.m3884h(i10, (List) unsafe.getObject(abstractC1943h0, j4));
                    iM2659i += iM3884h;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 24:
                    iM3884h = AbstractC1906S0.m3883g(i10, (List) unsafe.getObject(abstractC1943h0, j4));
                    iM2659i += iM3884h;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t4 = AbstractC1906S0.f6608a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM4017W2 = 0;
                    } else {
                        iM4017W2 = (C1964o0.m4017W(i10 << 3) + 1) * size2;
                    }
                    iM2659i += iM4017W2;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t5 = AbstractC1906S0.f6608a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iM4017W4 = 0;
                    } else {
                        iM4017W4 = C1964o0.m4017W(i10 << 3) * size3;
                        for (int i16 = 0; i16 < size3; i16++) {
                            Object obj = list5.get(i16);
                            if (obj instanceof C1961n0) {
                                int iMo4000d3 = ((C1961n0) obj).mo4000d();
                                iM4017W4 = AbstractC1489d.m2659i(iMo4000d3, iMo4000d3, iM4017W4);
                            } else {
                                iM4017W4 = C1964o0.m4016V((String) obj) + iM4017W4;
                            }
                        }
                    }
                    iM2659i += iM4017W4;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(abstractC1943h0, j4);
                    InterfaceC1904R0 interfaceC1904R0M3846B3 = m3846B(i8);
                    C1979t0 c1979t6 = AbstractC1906S0.f6608a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iM4017W5 = 0;
                    } else {
                        iM4017W5 = C1964o0.m4017W(i10 << 3) * size4;
                        for (int i17 = 0; i17 < size4; i17++) {
                            int iMo3987b4 = ((AbstractC1943h0) list6.get(i17)).mo3987b(interfaceC1904R0M3846B3);
                            iM4017W5 = AbstractC1489d.m2659i(iMo3987b4, iMo3987b4, iM4017W5);
                        }
                    }
                    iM2659i += iM4017W5;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t7 = AbstractC1906S0.f6608a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iM4017W4 = 0;
                    } else {
                        iM4017W4 = C1964o0.m4017W(i10 << 3) * size5;
                        for (int i18 = 0; i18 < list7.size(); i18++) {
                            int iMo4000d4 = ((C1961n0) list7.get(i18)).mo4000d();
                            iM4017W4 = AbstractC1489d.m2659i(iMo4000d4, iMo4000d4, iM4017W4);
                        }
                    }
                    iM2659i += iM4017W4;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t8 = AbstractC1906S0.f6608a;
                    size = list8.size();
                    if (size == 0) {
                        iM4017W4 = 0;
                    } else {
                        iM3890n = AbstractC1906S0.m3889m(list8);
                        iM4017W3 = C1964o0.m4017W(i10 << 3);
                        iM4017W4 = (iM4017W3 * size) + iM3890n;
                    }
                    iM2659i += iM4017W4;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t9 = AbstractC1906S0.f6608a;
                    size = list9.size();
                    if (size == 0) {
                        iM4017W4 = 0;
                    } else {
                        iM3890n = AbstractC1906S0.m3882f(list9);
                        iM4017W3 = C1964o0.m4017W(i10 << 3);
                        iM4017W4 = (iM4017W3 * size) + iM3890n;
                    }
                    iM2659i += iM4017W4;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 31:
                    iM3884h = AbstractC1906S0.m3883g(i10, (List) unsafe.getObject(abstractC1943h0, j4));
                    iM2659i += iM3884h;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 32:
                    iM3884h = AbstractC1906S0.m3884h(i10, (List) unsafe.getObject(abstractC1943h0, j4));
                    iM2659i += iM3884h;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t10 = AbstractC1906S0.f6608a;
                    size = list10.size();
                    if (size == 0) {
                        iM4017W4 = 0;
                    } else {
                        iM3890n = AbstractC1906S0.m3887k(list10);
                        iM4017W3 = C1964o0.m4017W(i10 << 3);
                        iM4017W4 = (iM4017W3 * size) + iM3890n;
                    }
                    iM2659i += iM4017W4;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t11 = AbstractC1906S0.f6608a;
                    size = list11.size();
                    if (size == 0) {
                        iM4017W4 = 0;
                    } else {
                        iM3890n = AbstractC1906S0.m3888l(list11);
                        iM4017W3 = C1964o0.m4017W(i10 << 3);
                        iM4017W4 = (iM4017W3 * size) + iM3890n;
                    }
                    iM2659i += iM4017W4;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t12 = AbstractC1906S0.f6608a;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        iM2659i = AbstractC1489d.m2660j(size6, C1964o0.m4017W(i10 << 3), size6, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t13 = AbstractC1906S0.f6608a;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        iM2659i = AbstractC1489d.m2660j(size7, C1964o0.m4017W(i10 << 3), size7, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 37:
                    int iM3886j = AbstractC1906S0.m3886j((List) unsafe.getObject(abstractC1943h0, j4));
                    if (iM3886j > 0) {
                        iM2659i = AbstractC1489d.m2660j(iM3886j, C1964o0.m4017W(i10 << 3), iM3886j, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 38:
                    int iM3890n2 = AbstractC1906S0.m3890n((List) unsafe.getObject(abstractC1943h0, j4));
                    if (iM3890n2 > 0) {
                        iM2659i = AbstractC1489d.m2660j(iM3890n2, C1964o0.m4017W(i10 << 3), iM3890n2, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 39:
                    int iM3885i = AbstractC1906S0.m3885i((List) unsafe.getObject(abstractC1943h0, j4));
                    if (iM3885i > 0) {
                        iM2659i = AbstractC1489d.m2660j(iM3885i, C1964o0.m4017W(i10 << 3), iM3885i, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t14 = AbstractC1906S0.f6608a;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        iM2659i = AbstractC1489d.m2660j(size8, C1964o0.m4017W(i10 << 3), size8, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t15 = AbstractC1906S0.f6608a;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        iM2659i = AbstractC1489d.m2660j(size9, C1964o0.m4017W(i10 << 3), size9, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t16 = AbstractC1906S0.f6608a;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        iM2659i = AbstractC1489d.m2660j(size10, C1964o0.m4017W(i10 << 3), size10, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 43:
                    int iM3889m = AbstractC1906S0.m3889m((List) unsafe.getObject(abstractC1943h0, j4));
                    if (iM3889m > 0) {
                        iM2659i = AbstractC1489d.m2660j(iM3889m, C1964o0.m4017W(i10 << 3), iM3889m, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 44:
                    int iM3882f = AbstractC1906S0.m3882f((List) unsafe.getObject(abstractC1943h0, j4));
                    if (iM3882f > 0) {
                        iM2659i = AbstractC1489d.m2660j(iM3882f, C1964o0.m4017W(i10 << 3), iM3882f, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t17 = AbstractC1906S0.f6608a;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        iM2659i = AbstractC1489d.m2660j(size11, C1964o0.m4017W(i10 << 3), size11, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(abstractC1943h0, j4);
                    C1979t0 c1979t18 = AbstractC1906S0.f6608a;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        iM2659i = AbstractC1489d.m2660j(size12, C1964o0.m4017W(i10 << 3), size12, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 47:
                    int iM3887k = AbstractC1906S0.m3887k((List) unsafe.getObject(abstractC1943h0, j4));
                    if (iM3887k > 0) {
                        iM2659i = AbstractC1489d.m2660j(iM3887k, C1964o0.m4017W(i10 << 3), iM3887k, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 48:
                    int iM3888l = AbstractC1906S0.m3888l((List) unsafe.getObject(abstractC1943h0, j4));
                    if (iM3888l > 0) {
                        iM2659i = AbstractC1489d.m2660j(iM3888l, C1964o0.m4017W(i10 << 3), iM3888l, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC1943h0, j4);
                    InterfaceC1904R0 interfaceC1904R0M3846B4 = m3846B(i8);
                    C1979t0 c1979t19 = AbstractC1906S0.f6608a;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        iMo3987b2 = 0;
                    } else {
                        iMo3987b2 = 0;
                        for (int i19 = 0; i19 < size13; i19++) {
                            AbstractC1943h0 abstractC1943h2 = (AbstractC1943h0) list19.get(i19);
                            int iM4017W11 = C1964o0.m4017W(i10 << 3);
                            iMo3987b2 += abstractC1943h2.mo3987b(interfaceC1904R0M3846B4) + iM4017W11 + iM4017W11;
                        }
                    }
                    iM2659i += iMo3987b2;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 50:
                    int i20 = i8 / 3;
                    C1882H0 c1882h0 = (C1882H0) unsafe.getObject(abstractC1943h0, j4);
                    if (this.f6574b[i20 + i20] != null) {
                        throw new ClassCastException();
                    }
                    if (c1882h0.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = c1882h0.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 51:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 8, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 52:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 4, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 53:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        long jM3844z = m3844z(j4, abstractC1943h0);
                        iM4017W6 = C1964o0.m4017W(i10 << 3);
                        iM4018X2 = C1964o0.m4018X(jM3844z);
                        iM2659i += iM4018X2 + iM4017W6;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 54:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        long jM3844z2 = m3844z(j4, abstractC1943h0);
                        iM4017W6 = C1964o0.m4017W(i10 << 3);
                        iM4018X2 = C1964o0.m4018X(jM3844z2);
                        iM2659i += iM4018X2 + iM4017W6;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 55:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        long jM3842v = m3842v(j4, abstractC1943h0);
                        iM4017W6 = C1964o0.m4017W(i10 << 3);
                        iM4018X2 = C1964o0.m4018X(jM3842v);
                        iM2659i += iM4018X2 + iM4017W6;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 56:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 8, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 57:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 4, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 58:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 1, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 59:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        int i21 = i10 << 3;
                        Object object3 = unsafe.getObject(abstractC1943h0, j4);
                        if (object3 instanceof C1961n0) {
                            int iM4017W12 = C1964o0.m4017W(i21);
                            int iMo4000d5 = ((C1961n0) object3).mo4000d();
                            iM2659i = AbstractC1489d.m2660j(iMo4000d5, iMo4000d5, iM4017W12, iM2659i);
                        } else {
                            iM4017W6 = C1964o0.m4017W(i21);
                            iM4018X2 = C1964o0.m4016V((String) object3);
                            iM2659i += iM4018X2 + iM4017W6;
                        }
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 60:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        Object object4 = unsafe.getObject(abstractC1943h0, j4);
                        InterfaceC1904R0 interfaceC1904R0M3846B5 = m3846B(i8);
                        C1979t0 c1979t20 = AbstractC1906S0.f6608a;
                        int iM4017W13 = C1964o0.m4017W(i10 << 3);
                        int iMo3987b5 = ((AbstractC1943h0) object4).mo3987b(interfaceC1904R0M3846B5);
                        iM2659i = AbstractC1489d.m2660j(iMo3987b5, iMo3987b5, iM4017W13, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 61:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        C1961n0 c1961n1 = (C1961n0) unsafe.getObject(abstractC1943h0, j4);
                        int iM4017W14 = C1964o0.m4017W(i10 << 3);
                        int iMo4000d6 = c1961n1.mo4000d();
                        iM2659i = AbstractC1489d.m2660j(iMo4000d6, iMo4000d6, iM4017W14, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 62:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        iM2659i = AbstractC1489d.m2659i(m3842v(j4, abstractC1943h0), C1964o0.m4017W(i10 << 3), iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 63:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        long jM3842v2 = m3842v(j4, abstractC1943h0);
                        iM4017W6 = C1964o0.m4017W(i10 << 3);
                        iM4018X2 = C1964o0.m4018X(jM3842v2);
                        iM2659i += iM4018X2 + iM4017W6;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 64:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 4, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 65:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        iM2659i = AbstractC1489d.m2659i(i10 << 3, 8, iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 66:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        int iM3842v = m3842v(j4, abstractC1943h0);
                        iM2659i = AbstractC1489d.m2659i((iM3842v >> 31) ^ (iM3842v + iM3842v), C1964o0.m4017W(i10 << 3), iM2659i);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 67:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        long jM3844z3 = m3844z(j4, abstractC1943h0);
                        iM4017W6 = C1964o0.m4017W(i10 << 3);
                        iM4018X2 = C1964o0.m4018X((jM3844z3 >> 63) ^ (jM3844z3 + jM3844z3));
                        iM2659i += iM4018X2 + iM4017W6;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 68:
                    if (m3866s(i10, i8, abstractC1943h0)) {
                        AbstractC1943h0 abstractC1943h3 = (AbstractC1943h0) unsafe.getObject(abstractC1943h0, j4);
                        InterfaceC1904R0 interfaceC1904R0M3846B6 = m3846B(i8);
                        int iM4017W15 = C1964o0.m4017W(i10 << 3);
                        i5 = iM4017W15 + iM4017W15;
                        iMo3987b = abstractC1943h3.mo3987b(interfaceC1904R0M3846B6);
                        iM3884h = iMo3987b + i5;
                        iM2659i += iM3884h;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                default:
                    i8 += 3;
                    i6 = 1048575;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: g */
    public final void mo3855g(Object obj, byte[] bArr, int i4, int i5, C1952k0 c1952k0) {
        m3867t(obj, bArr, i4, i5, 0, c1952k0);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: h */
    public final boolean mo3856h(Object obj) {
        int i4;
        int i5;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        while (i7 < this.f6579g) {
            int i9 = this.f6578f[i7];
            int[] iArr = this.f6573a;
            int i10 = iArr[i9];
            int iM3869y = m3869y(i9);
            int i11 = iArr[i9 + 2];
            int i12 = i11 & 1048575;
            int i13 = 1 << (i11 >>> 20);
            if (i12 != i8) {
                if (i12 != 1048575) {
                    i6 = f6572k.getInt(obj, i12);
                }
                i5 = i6;
                i4 = i12;
            } else {
                int i14 = i6;
                i4 = i8;
                i5 = i14;
            }
            if ((268435456 & iM3869y) == 0 || m3865q(obj, i9, i4, i5, i13)) {
                int iM3843x = m3843x(iM3869y);
                if (iM3843x != 9 && iM3843x != 17) {
                    if (iM3843x != 27) {
                        if (iM3843x == 60 || iM3843x == 68) {
                            if (!m3866s(i10, i9, obj) || m3846B(i9).mo3856h(AbstractC1923a1.m3943h(iM3869y & 1048575, obj))) {
                            }
                        } else if (iM3843x != 49) {
                            if (iM3843x == 50 && !((C1882H0) AbstractC1923a1.m3943h(iM3869y & 1048575, obj)).isEmpty()) {
                                int i15 = i9 / 3;
                                throw AbstractC2864i.m5504b(this.f6574b[i15 + i15]);
                            }
                        }
                        i7++;
                        i8 = i4;
                        i6 = i5;
                    }
                    List list = (List) AbstractC1923a1.m3943h(iM3869y & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC1904R0 interfaceC1904R0M3846B = m3846B(i9);
                        for (int i16 = 0; i16 < list.size(); i16++) {
                            if (interfaceC1904R0M3846B.mo3856h(list.get(i16))) {
                            }
                        }
                    }
                    i7++;
                    i8 = i4;
                    i6 = i5;
                } else if (!m3865q(obj, i9, i4, i5, i13) || m3846B(i9).mo3856h(AbstractC1923a1.m3943h(iM3869y & 1048575, obj))) {
                    i7++;
                    i8 = i4;
                    i6 = i5;
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: i */
    public final boolean mo3857i(AbstractC1985v0 abstractC1985v0, AbstractC1985v0 abstractC1985v1) {
        boolean zM3881e;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f6573a;
            if (i4 < iArr.length) {
                int iM3869y = m3869y(i4);
                long j4 = iM3869y & 1048575;
                switch (m3843x(iM3869y)) {
                    case 0:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4)) {
                            AbstractC1920Z0 abstractC1920Z0 = AbstractC1923a1.f6632c;
                            if (Double.doubleToLongBits(abstractC1920Z0.mo3909a(j4, abstractC1985v0)) == Double.doubleToLongBits(abstractC1920Z0.mo3909a(j4, abstractC1985v1))) {
                                continue;
                                i4 += 3;
                            }
                        }
                        break;
                    case 1:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4)) {
                            AbstractC1920Z0 abstractC1920Z1 = AbstractC1923a1.f6632c;
                            if (Float.floatToIntBits(abstractC1920Z1.mo3910b(j4, abstractC1985v0)) == Float.floatToIntBits(abstractC1920Z1.mo3910b(j4, abstractC1985v1))) {
                                continue;
                                i4 += 3;
                            }
                        }
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1923a1.m3941f(j4, abstractC1985v0) == AbstractC1923a1.m3941f(j4, abstractC1985v1)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1923a1.m3941f(j4, abstractC1985v0) == AbstractC1923a1.m3941f(j4, abstractC1985v1)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1923a1.m3940e(j4, abstractC1985v0) == AbstractC1923a1.m3940e(j4, abstractC1985v1)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1923a1.m3941f(j4, abstractC1985v0) == AbstractC1923a1.m3941f(j4, abstractC1985v1)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1923a1.m3940e(j4, abstractC1985v0) == AbstractC1923a1.m3940e(j4, abstractC1985v1)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4)) {
                            AbstractC1920Z0 abstractC1920Z2 = AbstractC1923a1.f6632c;
                            if (abstractC1920Z2.mo3915g(j4, abstractC1985v0) == abstractC1920Z2.mo3915g(j4, abstractC1985v1)) {
                                continue;
                                i4 += 3;
                            }
                        }
                        break;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1906S0.m3881e(AbstractC1923a1.m3943h(j4, abstractC1985v0), AbstractC1923a1.m3943h(j4, abstractC1985v1))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 9:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1906S0.m3881e(AbstractC1923a1.m3943h(j4, abstractC1985v0), AbstractC1923a1.m3943h(j4, abstractC1985v1))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 10:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1906S0.m3881e(AbstractC1923a1.m3943h(j4, abstractC1985v0), AbstractC1923a1.m3943h(j4, abstractC1985v1))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 11:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1923a1.m3940e(j4, abstractC1985v0) == AbstractC1923a1.m3940e(j4, abstractC1985v1)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 12:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1923a1.m3940e(j4, abstractC1985v0) == AbstractC1923a1.m3940e(j4, abstractC1985v1)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 13:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1923a1.m3940e(j4, abstractC1985v0) == AbstractC1923a1.m3940e(j4, abstractC1985v1)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 14:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1923a1.m3941f(j4, abstractC1985v0) == AbstractC1923a1.m3941f(j4, abstractC1985v1)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 15:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1923a1.m3940e(j4, abstractC1985v0) == AbstractC1923a1.m3940e(j4, abstractC1985v1)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 16:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1923a1.m3941f(j4, abstractC1985v0) == AbstractC1923a1.m3941f(j4, abstractC1985v1)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 17:
                        if (m3863o(abstractC1985v0, abstractC1985v1, i4) && AbstractC1906S0.m3881e(AbstractC1923a1.m3943h(j4, abstractC1985v0), AbstractC1923a1.m3943h(j4, abstractC1985v1))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zM3881e = AbstractC1906S0.m3881e(AbstractC1923a1.m3943h(j4, abstractC1985v0), AbstractC1923a1.m3943h(j4, abstractC1985v1));
                        break;
                    case 50:
                        zM3881e = AbstractC1906S0.m3881e(AbstractC1923a1.m3943h(j4, abstractC1985v0), AbstractC1923a1.m3943h(j4, abstractC1985v1));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j5 = iArr[i4 + 2] & 1048575;
                        if (AbstractC1923a1.m3940e(j5, abstractC1985v0) == AbstractC1923a1.m3940e(j5, abstractC1985v1) && AbstractC1906S0.m3881e(AbstractC1923a1.m3943h(j4, abstractC1985v0), AbstractC1923a1.m3943h(j4, abstractC1985v1))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    default:
                        continue;
                        i4 += 3;
                        break;
                }
                if (zM3881e) {
                    i4 += 3;
                }
            } else if (abstractC1985v0.zzc.equals(abstractC1985v1.zzc)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m3858j(Object obj, int i4, Object obj2) {
        if (m3864p(i4, obj2)) {
            int iM3869y = m3869y(i4) & 1048575;
            Unsafe unsafe = f6572k;
            long j4 = iM3869y;
            Object object = unsafe.getObject(obj2, j4);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f6573a[i4] + " is present but null: " + obj2.toString());
            }
            InterfaceC1904R0 interfaceC1904R0M3846B = m3846B(i4);
            if (!m3864p(i4, obj)) {
                if (m3840r(object)) {
                    AbstractC1985v0 abstractC1985v0Mo3853e = interfaceC1904R0M3846B.mo3853e();
                    interfaceC1904R0M3846B.mo3850b(abstractC1985v0Mo3853e, object);
                    unsafe.putObject(obj, j4, abstractC1985v0Mo3853e);
                } else {
                    unsafe.putObject(obj, j4, object);
                }
                m3860l(i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j4);
            if (!m3840r(object2)) {
                AbstractC1985v0 abstractC1985v0Mo3853e2 = interfaceC1904R0M3846B.mo3853e();
                interfaceC1904R0M3846B.mo3850b(abstractC1985v0Mo3853e2, object2);
                unsafe.putObject(obj, j4, abstractC1985v0Mo3853e2);
                object2 = abstractC1985v0Mo3853e2;
            }
            interfaceC1904R0M3846B.mo3850b(object2, object);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3859k(Object obj, int i4, Object obj2) {
        int[] iArr = this.f6573a;
        int i5 = iArr[i4];
        if (m3866s(i5, i4, obj2)) {
            int iM3869y = m3869y(i4) & 1048575;
            Unsafe unsafe = f6572k;
            long j4 = iM3869y;
            Object object = unsafe.getObject(obj2, j4);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i4] + " is present but null: " + obj2.toString());
            }
            InterfaceC1904R0 interfaceC1904R0M3846B = m3846B(i4);
            if (!m3866s(i5, i4, obj)) {
                if (m3840r(object)) {
                    AbstractC1985v0 abstractC1985v0Mo3853e = interfaceC1904R0M3846B.mo3853e();
                    interfaceC1904R0M3846B.mo3850b(abstractC1985v0Mo3853e, object);
                    unsafe.putObject(obj, j4, abstractC1985v0Mo3853e);
                } else {
                    unsafe.putObject(obj, j4, object);
                }
                AbstractC1923a1.m3945j(obj, iArr[i4 + 2] & 1048575, i5);
                return;
            }
            Object object2 = unsafe.getObject(obj, j4);
            if (!m3840r(object2)) {
                AbstractC1985v0 abstractC1985v0Mo3853e2 = interfaceC1904R0M3846B.mo3853e();
                interfaceC1904R0M3846B.mo3850b(abstractC1985v0Mo3853e2, object2);
                unsafe.putObject(obj, j4, abstractC1985v0Mo3853e2);
                object2 = abstractC1985v0Mo3853e2;
            }
            interfaceC1904R0M3846B.mo3850b(object2, object);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3860l(int i4, Object obj) {
        int i5 = this.f6573a[i4 + 2];
        long j4 = 1048575 & i5;
        if (j4 == 1048575) {
            return;
        }
        AbstractC1923a1.m3945j(obj, j4, (1 << (i5 >>> 20)) | AbstractC1923a1.m3940e(j4, obj));
    }

    /* JADX INFO: renamed from: m */
    public final void m3861m(Object obj, int i4, Object obj2) {
        f6572k.putObject(obj, m3869y(i4) & 1048575, obj2);
        m3860l(i4, obj);
    }

    /* JADX INFO: renamed from: n */
    public final void m3862n(int i4, int i5, Object obj, Object obj2) {
        f6572k.putObject(obj, m3869y(i5) & 1048575, obj2);
        AbstractC1923a1.m3945j(obj, this.f6573a[i5 + 2] & 1048575, i4);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m3863o(AbstractC1985v0 abstractC1985v0, AbstractC1985v0 abstractC1985v1, int i4) {
        return m3864p(i4, abstractC1985v0) == m3864p(i4, abstractC1985v1);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m3864p(int i4, Object obj) {
        int i5 = this.f6573a[i4 + 2];
        long j4 = i5 & 1048575;
        if (j4 == 1048575) {
            int iM3869y = m3869y(i4);
            long j5 = iM3869y & 1048575;
            switch (m3843x(iM3869y)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC1923a1.f6632c.mo3909a(j5, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC1923a1.f6632c.mo3910b(j5, obj)) == 0) {
                        return false;
                    }
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    if (AbstractC1923a1.m3941f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    if (AbstractC1923a1.m3941f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    if (AbstractC1923a1.m3940e(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    if (AbstractC1923a1.m3941f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (AbstractC1923a1.m3940e(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    return AbstractC1923a1.f6632c.mo3915g(j5, obj);
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    Object objM3943h = AbstractC1923a1.m3943h(j5, obj);
                    if (objM3943h instanceof String) {
                        if (((String) objM3943h).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objM3943h instanceof C1961n0)) {
                            throw new IllegalArgumentException();
                        }
                        if (C1961n0.f6679k.equals(objM3943h)) {
                            return false;
                        }
                    }
                case 9:
                    if (AbstractC1923a1.m3943h(j5, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (C1961n0.f6679k.equals(AbstractC1923a1.m3943h(j5, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (AbstractC1923a1.m3940e(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (AbstractC1923a1.m3940e(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (AbstractC1923a1.m3940e(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (AbstractC1923a1.m3941f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (AbstractC1923a1.m3940e(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC1923a1.m3941f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC1923a1.m3943h(j5, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i5 >>> 20)) & AbstractC1923a1.m3940e(j4, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m3865q(Object obj, int i4, int i5, int i6, int i7) {
        if (i5 == 1048575) {
            return m3864p(i4, obj);
        }
        return (i6 & i7) != 0;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m3866s(int i4, int i5, Object obj) {
        return AbstractC1923a1.m3940e((long) (this.f6573a[i5 + 2] & 1048575), obj) == i4;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 39121. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: t */
    public final int m3867t(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, com.google.android.gms.internal.play_billing.C1952k0 r43) {
        /*
            Method dump skipped, instruction units count: 3912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1893L0.m3867t(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.k0):int");
    }

    /* JADX INFO: renamed from: w */
    public final int m3868w(int i4, int i5) {
        int[] iArr = this.f6573a;
        int length = (iArr.length / 3) - 1;
        while (i5 <= length) {
            int i6 = (length + i5) >>> 1;
            int i7 = i6 * 3;
            int i8 = iArr[i7];
            if (i4 == i8) {
                return i7;
            }
            if (i4 < i8) {
                length = i6 - 1;
            } else {
                i5 = i6 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: y */
    public final int m3869y(int i4) {
        return this.f6573a[i4 + 1];
    }
}
