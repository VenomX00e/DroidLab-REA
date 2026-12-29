package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p039I.C0792D;
import p159k1.C2412i;
import p190r.AbstractC2864i;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.N */
/* JADX INFO: loaded from: classes.dex */
public final class C1679N implements InterfaceC1688X {

    /* JADX INFO: renamed from: n */
    public static final int[] f5915n = new int[0];

    /* JADX INFO: renamed from: o */
    public static final Unsafe f5916o = AbstractC1712k0.m3503i();

    /* JADX INFO: renamed from: a */
    public final int[] f5917a;

    /* JADX INFO: renamed from: b */
    public final Object[] f5918b;

    /* JADX INFO: renamed from: c */
    public final int f5919c;

    /* JADX INFO: renamed from: d */
    public final int f5920d;

    /* JADX INFO: renamed from: e */
    public final AbstractC1691a f5921e;

    /* JADX INFO: renamed from: f */
    public final boolean f5922f;

    /* JADX INFO: renamed from: g */
    public final int[] f5923g;

    /* JADX INFO: renamed from: h */
    public final int f5924h;

    /* JADX INFO: renamed from: i */
    public final int f5925i;

    /* JADX INFO: renamed from: j */
    public final C1681P f5926j;

    /* JADX INFO: renamed from: k */
    public final C1668C f5927k;

    /* JADX INFO: renamed from: l */
    public final C1702f0 f5928l;

    /* JADX INFO: renamed from: m */
    public final C1675J f5929m;

    public C1679N(int[] iArr, Object[] objArr, int i4, int i5, AbstractC1691a abstractC1691a, int[] iArr2, int i6, int i7, C1681P c1681p, C1668C c1668c, C1702f0 c1702f0, C1719o c1719o, C1675J c1675j) {
        this.f5917a = iArr;
        this.f5918b = objArr;
        this.f5919c = i4;
        this.f5920d = i5;
        this.f5922f = abstractC1691a instanceof AbstractC1732v;
        this.f5923g = iArr2;
        this.f5924h = i6;
        this.f5925i = i7;
        this.f5926j = c1681p;
        this.f5927k = c1668c;
        this.f5928l = c1702f0;
        this.f5921e = abstractC1691a;
        this.f5929m = c1675j;
    }

    /* JADX INFO: renamed from: F */
    public static Field m3338F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX INFO: renamed from: K */
    public static int m3339K(int i4) {
        return (i4 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m3340p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1732v) {
            return ((AbstractC1732v) obj).m3555g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x025b  */
    /* JADX WARN: Code duplicated, block: B:121:0x025e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0275  */
    /* JADX WARN: Code duplicated, block: B:125:0x0278  */
    /* JADX WARN: Code duplicated, block: B:162:0x0334  */
    /* JADX WARN: Code duplicated, block: B:177:0x037e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0388  */
    /* JADX WARN: Code duplicated, block: B:183:0x0398  */
    /* JADX INFO: renamed from: w */
    public static C1679N m3341w(C1687W c1687w, C1681P c1681p, C1668C c1668c, C1702f0 c1702f0, C1719o c1719o, C1675J c1675j) {
        int i4;
        int iCharAt;
        int i5;
        int i6;
        int i7;
        int[] iArr;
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
        int i21;
        int i22;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i23;
        int i24;
        int i25;
        int i26;
        Field fieldM3338F;
        char cCharAt9;
        int i27;
        int i28;
        int i29;
        Object obj;
        Field fieldM3338F2;
        int i30;
        Object obj2;
        Field fieldM3338F3;
        int i31;
        char cCharAt10;
        int i32;
        char cCharAt11;
        int i33;
        char cCharAt12;
        int i34;
        char cCharAt13;
        String str = c1687w.f5942b;
        int length = str.length();
        int i35 = 55296;
        if (str.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i4 = i36 + 1;
                if (str.charAt(i36) < 55296) {
                    break;
                }
                i36 = i4;
            }
        } else {
            i4 = 1;
        }
        int i37 = i4 + 1;
        int iCharAt2 = str.charAt(i4);
        if (iCharAt2 >= 55296) {
            int i38 = iCharAt2 & 8191;
            int i39 = 13;
            while (true) {
                i34 = i37 + 1;
                cCharAt13 = str.charAt(i37);
                if (cCharAt13 < 55296) {
                    break;
                }
                i38 |= (cCharAt13 & 8191) << i39;
                i39 += 13;
                i37 = i34;
            }
            iCharAt2 = i38 | (cCharAt13 << i39);
            i37 = i34;
        }
        if (iCharAt2 == 0) {
            i6 = 0;
            i9 = 0;
            iCharAt = 0;
            i5 = 0;
            i8 = 0;
            i10 = 0;
            iArr = f5915n;
            i7 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt3 = str.charAt(i37);
            if (iCharAt3 >= 55296) {
                int i41 = iCharAt3 & 8191;
                int i42 = 13;
                while (true) {
                    i18 = i40 + 1;
                    cCharAt8 = str.charAt(i40);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt8 & 8191) << i42;
                    i42 += 13;
                    i40 = i18;
                }
                iCharAt3 = i41 | (cCharAt8 << i42);
                i40 = i18;
            }
            int i43 = i40 + 1;
            int iCharAt4 = str.charAt(i40);
            if (iCharAt4 >= 55296) {
                int i44 = iCharAt4 & 8191;
                int i45 = 13;
                while (true) {
                    i17 = i43 + 1;
                    cCharAt7 = str.charAt(i43);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt7 & 8191) << i45;
                    i45 += 13;
                    i43 = i17;
                }
                iCharAt4 = i44 | (cCharAt7 << i45);
                i43 = i17;
            }
            int i46 = i43 + 1;
            int iCharAt5 = str.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i47 = iCharAt5 & 8191;
                int i48 = 13;
                while (true) {
                    i16 = i46 + 1;
                    cCharAt6 = str.charAt(i46);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt6 & 8191) << i48;
                    i48 += 13;
                    i46 = i16;
                }
                iCharAt5 = i47 | (cCharAt6 << i48);
                i46 = i16;
            }
            int i49 = i46 + 1;
            int iCharAt6 = str.charAt(i46);
            if (iCharAt6 >= 55296) {
                int i50 = iCharAt6 & 8191;
                int i51 = 13;
                while (true) {
                    i15 = i49 + 1;
                    cCharAt5 = str.charAt(i49);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt5 & 8191) << i51;
                    i51 += 13;
                    i49 = i15;
                }
                iCharAt6 = i50 | (cCharAt5 << i51);
                i49 = i15;
            }
            int i52 = i49 + 1;
            iCharAt = str.charAt(i49);
            if (iCharAt >= 55296) {
                int i53 = iCharAt & 8191;
                int i54 = 13;
                while (true) {
                    i14 = i52 + 1;
                    cCharAt4 = str.charAt(i52);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt4 & 8191) << i54;
                    i54 += 13;
                    i52 = i14;
                }
                iCharAt = i53 | (cCharAt4 << i54);
                i52 = i14;
            }
            int i55 = i52 + 1;
            int iCharAt7 = str.charAt(i52);
            if (iCharAt7 >= 55296) {
                int i56 = iCharAt7 & 8191;
                int i57 = 13;
                while (true) {
                    i13 = i55 + 1;
                    cCharAt3 = str.charAt(i55);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt3 & 8191) << i57;
                    i57 += 13;
                    i55 = i13;
                }
                iCharAt7 = i56 | (cCharAt3 << i57);
                i55 = i13;
            }
            int i58 = i55 + 1;
            int iCharAt8 = str.charAt(i55);
            if (iCharAt8 >= 55296) {
                int i59 = iCharAt8 & 8191;
                int i60 = 13;
                while (true) {
                    i12 = i58 + 1;
                    cCharAt2 = str.charAt(i58);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt2 & 8191) << i60;
                    i60 += 13;
                    i58 = i12;
                }
                iCharAt8 = i59 | (cCharAt2 << i60);
                i58 = i12;
            }
            int i61 = i58 + 1;
            int iCharAt9 = str.charAt(i58);
            if (iCharAt9 >= 55296) {
                int i62 = iCharAt9 & 8191;
                int i63 = 13;
                while (true) {
                    i11 = i61 + 1;
                    cCharAt = str.charAt(i61);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i62 |= (cCharAt & 8191) << i63;
                    i63 += 13;
                    i61 = i11;
                }
                iCharAt9 = i62 | (cCharAt << i63);
                i61 = i11;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i64 = (iCharAt3 * 2) + iCharAt4;
            int i65 = iCharAt7;
            i5 = iCharAt5;
            i6 = i65;
            i7 = iCharAt3;
            i37 = i61;
            iArr = iArr2;
            i8 = iCharAt6;
            i9 = i64;
            i10 = iCharAt9;
        }
        Unsafe unsafe = f5916o;
        Object[] objArr = c1687w.f5943c;
        Class<?> cls = c1687w.f5941a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i66 = i10 + i6;
        int i67 = i66;
        int i68 = i10;
        int i69 = 0;
        int i70 = 0;
        while (i37 < length) {
            int i71 = i37 + 1;
            int iCharAt10 = str.charAt(i37);
            if (iCharAt10 >= i35) {
                int i72 = iCharAt10 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i33 = i73 + 1;
                    cCharAt12 = str.charAt(i73);
                    i19 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i72 |= (cCharAt12 & 8191) << i74;
                    i74 += 13;
                    i73 = i33;
                    length = i19;
                }
                iCharAt10 = i72 | (cCharAt12 << i74);
                i20 = i33;
            } else {
                i19 = length;
                i20 = i71;
            }
            int i75 = i20 + 1;
            int iCharAt11 = str.charAt(i20);
            Object[] objArr3 = objArr;
            char c2 = 55296;
            if (iCharAt11 >= 55296) {
                int i76 = iCharAt11 & 8191;
                int i77 = 13;
                while (true) {
                    i32 = i75 + 1;
                    cCharAt11 = str.charAt(i75);
                    if (cCharAt11 < c2) {
                        break;
                    }
                    i76 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i75 = i32;
                    c2 = 55296;
                }
                iCharAt11 = i76 | (cCharAt11 << i77);
                i75 = i32;
            }
            int i78 = iCharAt11 & 255;
            int i79 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i69] = i70;
                i69++;
            }
            int[] iArr4 = iArr3;
            if (i78 >= 51) {
                int i80 = i75 + 1;
                int iCharAt12 = str.charAt(i75);
                char c4 = 55296;
                if (iCharAt12 >= 55296) {
                    int i81 = iCharAt12 & 8191;
                    int i82 = 13;
                    while (true) {
                        i31 = i80 + 1;
                        cCharAt10 = str.charAt(i80);
                        if (cCharAt10 < c4) {
                            break;
                        }
                        i81 |= (cCharAt10 & 8191) << i82;
                        i82 += 13;
                        i80 = i31;
                        c4 = 55296;
                    }
                    iCharAt12 = i81 | (cCharAt10 << i82);
                    i80 = i31;
                }
                int i83 = i78 - 51;
                int i84 = i80;
                if (i83 == 9 || i83 == 17) {
                    i28 = i9 + 1;
                    objArr2[((i70 / 3) * 2) + 1] = objArr3[i9];
                } else {
                    if (i83 == 12 && (AbstractC2864i.m5503a(c1687w.m3380a(), 1) || (iCharAt11 & 2048) != 0)) {
                        i28 = i9 + 1;
                        objArr2[((i70 / 3) * 2) + 1] = objArr3[i9];
                    }
                    i29 = iCharAt12 * 2;
                    obj = objArr3[i29];
                    if (obj instanceof Field) {
                        fieldM3338F2 = (Field) obj;
                    } else {
                        fieldM3338F2 = m3338F(cls, (String) obj);
                        objArr3[i29] = fieldM3338F2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM3338F2);
                    i30 = i29 + 1;
                    obj2 = objArr3[i30];
                    if (obj2 instanceof Field) {
                        fieldM3338F3 = (Field) obj2;
                    } else {
                        fieldM3338F3 = m3338F(cls, (String) obj2);
                        objArr3[i30] = fieldM3338F3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM3338F3);
                    int i85 = i7;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    i26 = iObjectFieldOffset3;
                    i21 = i85;
                    i25 = i9;
                    i23 = i84;
                    i24 = 0;
                    cls = cls;
                }
                i9 = i28;
                i29 = iCharAt12 * 2;
                obj = objArr3[i29];
                if (obj instanceof Field) {
                    fieldM3338F2 = (Field) obj;
                } else {
                    fieldM3338F2 = m3338F(cls, (String) obj);
                    objArr3[i29] = fieldM3338F2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM3338F2);
                i30 = i29 + 1;
                obj2 = objArr3[i30];
                if (obj2 instanceof Field) {
                    fieldM3338F3 = (Field) obj2;
                } else {
                    fieldM3338F3 = m3338F(cls, (String) obj2);
                    objArr3[i30] = fieldM3338F3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldM3338F3);
                int i86 = i7;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                i26 = iObjectFieldOffset5;
                i21 = i86;
                i25 = i9;
                i23 = i84;
                i24 = 0;
                cls = cls;
            } else {
                int i87 = i9 + 1;
                Field fieldM3338F4 = m3338F(cls, (String) objArr3[i9]);
                if (i78 == 9 || i78 == 17) {
                    i21 = i7;
                    objArr2[((i70 / 3) * 2) + 1] = fieldM3338F4.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        i21 = i7;
                        i27 = i9 + 2;
                        objArr2[((i70 / 3) * 2) + 1] = objArr3[i87];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        i21 = i7;
                        if (c1687w.m3380a() == 1 || (iCharAt11 & 2048) != 0) {
                            i27 = i9 + 2;
                            objArr2[((i70 / 3) * 2) + 1] = objArr3[i87];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM3338F4);
                        if ((iCharAt11 & 4096) != 0 || i78 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i23 = i75;
                            i24 = 0;
                        } else {
                            int i88 = i75 + 1;
                            int iCharAt13 = str.charAt(i75);
                            if (iCharAt13 >= 55296) {
                                int i89 = iCharAt13 & 8191;
                                int i90 = 13;
                                while (true) {
                                    i23 = i88 + 1;
                                    cCharAt9 = str.charAt(i88);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i89 |= (cCharAt9 & 8191) << i90;
                                    i90 += 13;
                                    i88 = i23;
                                }
                                iCharAt13 = i89 | (cCharAt9 << i90);
                            } else {
                                i23 = i88;
                            }
                            int i91 = (iCharAt13 / 32) + (i21 * 2);
                            Object obj3 = objArr3[i91];
                            if (obj3 instanceof Field) {
                                fieldM3338F = (Field) obj3;
                            } else {
                                fieldM3338F = m3338F(cls, (String) obj3);
                                objArr3[i91] = fieldM3338F;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM3338F);
                            i24 = iCharAt13 % 32;
                        }
                        if (i78 >= 18 || i78 > 49) {
                            i25 = i22;
                            i26 = iObjectFieldOffset;
                        } else {
                            iArr[i67] = iObjectFieldOffset;
                            i25 = i22;
                            i26 = iObjectFieldOffset;
                            i67++;
                        }
                    } else {
                        if (i78 == 50) {
                            int i92 = i68 + 1;
                            iArr[i68] = i70;
                            int i93 = (i70 / 3) * 2;
                            int i94 = i9 + 2;
                            objArr2[i93] = objArr3[i87];
                            if ((iCharAt11 & 2048) != 0) {
                                i22 = i9 + 3;
                                objArr2[i93 + 1] = objArr3[i94];
                                i21 = i7;
                                i68 = i92;
                            } else {
                                i22 = i94;
                                i68 = i92;
                                i21 = i7;
                            }
                        } else {
                            i21 = i7;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM3338F4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i23 = i75;
                            i24 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i23 = i75;
                            i24 = 0;
                        }
                        if (i78 >= 18) {
                            i25 = i22;
                            i26 = iObjectFieldOffset;
                        } else {
                            i25 = i22;
                            i26 = iObjectFieldOffset;
                        }
                    }
                    i22 = i27;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM3338F4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i23 = i75;
                        i24 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i23 = i75;
                        i24 = 0;
                    }
                    if (i78 >= 18) {
                        i25 = i22;
                        i26 = iObjectFieldOffset;
                    } else {
                        i25 = i22;
                        i26 = iObjectFieldOffset;
                    }
                }
                i22 = i87;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM3338F4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i23 = i75;
                    i24 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i23 = i75;
                    i24 = 0;
                }
                if (i78 >= 18) {
                    i25 = i22;
                    i26 = iObjectFieldOffset;
                } else {
                    i25 = i22;
                    i26 = iObjectFieldOffset;
                }
            }
            int i95 = i70 + 1;
            iArr4[i70] = i79;
            int i96 = i70 + 2;
            String str2 = str;
            iArr4[i95] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i78 << 20) | i26;
            i70 += 3;
            iArr4[i96] = (i24 << 20) | iObjectFieldOffset2;
            cls = cls;
            objArr = objArr3;
            str = str2;
            length = i19;
            i7 = i21;
            i37 = i23;
            i35 = 55296;
            i9 = i25;
            iArr3 = iArr4;
        }
        return new C1679N(iArr3, objArr2, i5, i8, c1687w.f5941a, iArr, i10, i66, c1681p, c1668c, c1702f0, c1719o, c1675j);
    }

    /* JADX INFO: renamed from: x */
    public static long m3342x(int i4) {
        return i4 & 1048575;
    }

    /* JADX INFO: renamed from: y */
    public static int m3343y(long j4, Object obj) {
        return ((Integer) AbstractC1712k0.f6004c.m3490h(j4, obj)).intValue();
    }

    /* JADX INFO: renamed from: z */
    public static long m3344z(long j4, Object obj) {
        return ((Long) AbstractC1712k0.f6004c.m3490h(j4, obj)).longValue();
    }

    /* JADX INFO: renamed from: A */
    public final int m3345A(int i4) {
        if (i4 >= this.f5919c && i4 <= this.f5920d) {
            int[] iArr = this.f5917a;
            int length = (iArr.length / 3) - 1;
            int i5 = 0;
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
        }
        return -1;
    }

    /* JADX INFO: renamed from: B */
    public final void m3346B(Object obj, long j4, C0792D c0792d, InterfaceC1688X interfaceC1688X, C1717n c1717n) throws C1735y {
        int iMo3459u;
        this.f5927k.getClass();
        InterfaceC1733w interfaceC1733wM3327a = C1668C.m3327a(j4, obj);
        AbstractC1709j abstractC1709j = (AbstractC1709j) c0792d.f3178d;
        int i4 = c0792d.f3175a;
        if ((i4 & 7) != 3) {
            throw C1736z.m3562b();
        }
        do {
            AbstractC1732v abstractC1732vMo3363h = interfaceC1688X.mo3363h();
            c0792d.m1578d(abstractC1732vMo3363h, interfaceC1688X, c1717n);
            interfaceC1688X.mo3359d(abstractC1732vMo3363h);
            ((C1686V) interfaceC1733wM3327a).add(abstractC1732vMo3363h);
            if (abstractC1709j.mo3441c() || c0792d.f3177c != 0) {
                return;
            } else {
                iMo3459u = abstractC1709j.mo3459u();
            }
        } while (iMo3459u == i4);
        c0792d.f3177c = iMo3459u;
    }

    /* JADX INFO: renamed from: C */
    public final void m3347C(Object obj, int i4, C0792D c0792d, InterfaceC1688X interfaceC1688X, C1717n c1717n) throws C1736z {
        int iMo3459u;
        this.f5927k.getClass();
        InterfaceC1733w interfaceC1733wM3327a = C1668C.m3327a(i4 & 1048575, obj);
        AbstractC1709j abstractC1709j = (AbstractC1709j) c0792d.f3178d;
        int i5 = c0792d.f3175a;
        if ((i5 & 7) != 2) {
            throw C1736z.m3562b();
        }
        do {
            AbstractC1732v abstractC1732vMo3363h = interfaceC1688X.mo3363h();
            c0792d.m1579e(abstractC1732vMo3363h, interfaceC1688X, c1717n);
            interfaceC1688X.mo3359d(abstractC1732vMo3363h);
            ((C1686V) interfaceC1733wM3327a).add(abstractC1732vMo3363h);
            if (abstractC1709j.mo3441c() || c0792d.f3177c != 0) {
                return;
            } else {
                iMo3459u = abstractC1709j.mo3459u();
            }
        } while (iMo3459u == i5);
        c0792d.f3177c = iMo3459u;
    }

    /* JADX INFO: renamed from: D */
    public final void m3348D(int i4, C0792D c0792d, Object obj) throws C1735y {
        AbstractC1709j abstractC1709j = (AbstractC1709j) c0792d.f3178d;
        if ((536870912 & i4) != 0) {
            c0792d.m1599y(2);
            AbstractC1712k0.m3509o(i4 & 1048575, obj, abstractC1709j.mo3458t());
        } else if (!this.f5922f) {
            AbstractC1712k0.m3509o(i4 & 1048575, obj, c0792d.m1581g());
        } else {
            c0792d.m1599y(2);
            AbstractC1712k0.m3509o(i4 & 1048575, obj, abstractC1709j.mo3457s());
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m3349E(int i4, C0792D c0792d, Object obj) throws C1735y {
        int i5 = 536870912 & i4;
        C1668C c1668c = this.f5927k;
        if (i5 != 0) {
            c1668c.getClass();
            c0792d.m1595u(C1668C.m3327a(i4 & 1048575, obj), true);
        } else {
            c1668c.getClass();
            c0792d.m1595u(C1668C.m3327a(i4 & 1048575, obj), false);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m3350G(int i4, Object obj) {
        int i5 = this.f5917a[i4 + 2];
        long j4 = 1048575 & i5;
        if (j4 == 1048575) {
            return;
        }
        AbstractC1712k0.m3507m(obj, j4, (1 << (i5 >>> 20)) | AbstractC1712k0.f6004c.m3488f(j4, obj));
    }

    /* JADX INFO: renamed from: H */
    public final void m3351H(int i4, int i5, Object obj) {
        AbstractC1712k0.m3507m(obj, this.f5917a[i5 + 2] & 1048575, i4);
    }

    /* JADX INFO: renamed from: I */
    public final void m3352I(Object obj, int i4, AbstractC1691a abstractC1691a) {
        f5916o.putObject(obj, m3354L(i4) & 1048575, abstractC1691a);
        m3350G(i4, obj);
    }

    /* JADX INFO: renamed from: J */
    public final void m3353J(Object obj, int i4, int i5, AbstractC1691a abstractC1691a) {
        f5916o.putObject(obj, m3354L(i5) & 1048575, abstractC1691a);
        m3351H(i4, i5, obj);
    }

    /* JADX INFO: renamed from: L */
    public final int m3354L(int i4) {
        return this.f5917a[i4 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: M */
    public final void m3355M(Object obj, C1671F c1671f) throws IOException {
        int i4;
        int i5;
        boolean z4;
        C1679N c1679n = this;
        int[] iArr = c1679n.f5917a;
        int length = iArr.length;
        Unsafe unsafe = f5916o;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int iM3354L = c1679n.m3354L(i8);
            int i10 = iArr[i8];
            int iM3339K = m3339K(iM3354L);
            if (iM3339K <= 17) {
                int i11 = iArr[i8 + 2];
                int i12 = i11 & i6;
                if (i12 != i7) {
                    i9 = i12 == i6 ? 0 : unsafe.getInt(obj, i12);
                    i7 = i12;
                }
                i4 = 1 << (i11 >>> 20);
            } else {
                i4 = 0;
            }
            long j4 = iM3354L & i6;
            switch (iM3339K) {
                case 0:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        double dMo3465d = AbstractC1712k0.f6004c.mo3465d(j4, obj);
                        C1713l c1713l = (C1713l) c1671f.f5904a;
                        c1713l.getClass();
                        c1713l.m3517C0(Double.doubleToRawLongBits(dMo3465d), i10);
                    }
                    break;
                case 1:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        float fMo3466e = AbstractC1712k0.f6004c.mo3466e(j4, obj);
                        C1713l c1713l2 = (C1713l) c1671f.f5904a;
                        c1713l2.getClass();
                        c1713l2.m3515A0(i10, Float.floatToRawIntBits(fMo3466e));
                    }
                    c1679n = this;
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3527M0(unsafe.getLong(obj, j4), i10);
                    }
                    c1679n = this;
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3527M0(unsafe.getLong(obj, j4), i10);
                    }
                    c1679n = this;
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3519E0(i10, unsafe.getInt(obj, j4));
                    }
                    c1679n = this;
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3517C0(unsafe.getLong(obj, j4), i10);
                    }
                    c1679n = this;
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3515A0(i10, unsafe.getInt(obj, j4));
                    }
                    c1679n = this;
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3538x0(i10, AbstractC1712k0.f6004c.mo3464c(j4, obj));
                    }
                    c1679n = this;
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        Object object = unsafe.getObject(obj, j4);
                        if (object instanceof String) {
                            ((C1713l) c1671f.f5904a).m3522H0(i10, (String) object);
                        } else {
                            ((C1713l) c1671f.f5904a).m3539y0(i10, (C1703g) object);
                        }
                    }
                    c1679n = this;
                    break;
                case 9:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3521G0(i10, (AbstractC1691a) unsafe.getObject(obj, j4), c1679n.m3368m(i8));
                    }
                    break;
                case 10:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3539y0(i10, (C1703g) unsafe.getObject(obj, j4));
                    }
                    c1679n = this;
                    break;
                case 11:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3525K0(i10, unsafe.getInt(obj, j4));
                    }
                    c1679n = this;
                    break;
                case 12:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3519E0(i10, unsafe.getInt(obj, j4));
                    }
                    c1679n = this;
                    break;
                case 13:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3515A0(i10, unsafe.getInt(obj, j4));
                    }
                    c1679n = this;
                    break;
                case 14:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        ((C1713l) c1671f.f5904a).m3517C0(unsafe.getLong(obj, j4), i10);
                    }
                    c1679n = this;
                    break;
                case 15:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        int i13 = unsafe.getInt(obj, j4);
                        ((C1713l) c1671f.f5904a).m3525K0(i10, (i13 >> 31) ^ (i13 << 1));
                    }
                    c1679n = this;
                    break;
                case 16:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        long j5 = unsafe.getLong(obj, j4);
                        ((C1713l) c1671f.f5904a).m3527M0((j5 >> 63) ^ (j5 << 1), i10);
                    }
                    c1679n = this;
                    break;
                case 17:
                    if (c1679n.m3370o(obj, i8, i7, i9, i4)) {
                        c1671f.m3330a(i10, unsafe.getObject(obj, j4), c1679n.m3368m(i8));
                    }
                    break;
                case 18:
                    i7 = i7;
                    AbstractC1689Y.m3394n(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 19:
                    i7 = i7;
                    AbstractC1689Y.m3398r(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 20:
                    i7 = i7;
                    AbstractC1689Y.m3400t(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 21:
                    i7 = i7;
                    AbstractC1689Y.m3406z(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 22:
                    i7 = i7;
                    AbstractC1689Y.m3399s(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 23:
                    i7 = i7;
                    AbstractC1689Y.m3397q(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 24:
                    i7 = i7;
                    AbstractC1689Y.m3396p(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 25:
                    i7 = i7;
                    AbstractC1689Y.m3393m(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 26:
                    i5 = i7;
                    int i14 = iArr[i8];
                    List list = (List) unsafe.getObject(obj, j4);
                    Class cls = AbstractC1689Y.f5945a;
                    if (list != null && !list.isEmpty()) {
                        c1671f.getClass();
                        for (int i15 = 0; i15 < list.size(); i15++) {
                            ((C1713l) c1671f.f5904a).m3522H0(i14, (String) list.get(i15));
                        }
                    }
                    i7 = i5;
                    break;
                case 27:
                    i5 = i7;
                    int i16 = iArr[i8];
                    List list2 = (List) unsafe.getObject(obj, j4);
                    InterfaceC1688X interfaceC1688XM3368m = c1679n.m3368m(i8);
                    Class cls2 = AbstractC1689Y.f5945a;
                    if (list2 != null && !list2.isEmpty()) {
                        c1671f.getClass();
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            ((C1713l) c1671f.f5904a).m3521G0(i16, (AbstractC1691a) list2.get(i17), interfaceC1688XM3368m);
                        }
                    }
                    i7 = i5;
                    break;
                case 28:
                    i5 = i7;
                    int i18 = iArr[i8];
                    List list3 = (List) unsafe.getObject(obj, j4);
                    Class cls3 = AbstractC1689Y.f5945a;
                    if (list3 != null && !list3.isEmpty()) {
                        c1671f.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((C1713l) c1671f.f5904a).m3539y0(i18, (C1703g) list3.get(i19));
                        }
                    }
                    i7 = i5;
                    break;
                case 29:
                    z4 = false;
                    AbstractC1689Y.m3405y(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 30:
                    z4 = false;
                    AbstractC1689Y.m3395o(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 31:
                    z4 = false;
                    AbstractC1689Y.m3401u(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 32:
                    z4 = false;
                    AbstractC1689Y.m3402v(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 33:
                    z4 = false;
                    AbstractC1689Y.m3403w(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 34:
                    z4 = false;
                    AbstractC1689Y.m3404x(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, false);
                    i7 = i7;
                    break;
                case 35:
                    i5 = i7;
                    AbstractC1689Y.m3394n(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 36:
                    i5 = i7;
                    AbstractC1689Y.m3398r(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 37:
                    i5 = i7;
                    AbstractC1689Y.m3400t(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 38:
                    i5 = i7;
                    AbstractC1689Y.m3406z(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 39:
                    i5 = i7;
                    AbstractC1689Y.m3399s(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 40:
                    i5 = i7;
                    AbstractC1689Y.m3397q(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 41:
                    i5 = i7;
                    AbstractC1689Y.m3396p(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 42:
                    i5 = i7;
                    AbstractC1689Y.m3393m(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 43:
                    i5 = i7;
                    AbstractC1689Y.m3405y(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 44:
                    i5 = i7;
                    AbstractC1689Y.m3395o(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 45:
                    i5 = i7;
                    AbstractC1689Y.m3401u(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 46:
                    i5 = i7;
                    AbstractC1689Y.m3402v(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 47:
                    i5 = i7;
                    AbstractC1689Y.m3403w(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 48:
                    i5 = i7;
                    AbstractC1689Y.m3404x(iArr[i8], (List) unsafe.getObject(obj, j4), c1671f, true);
                    i7 = i5;
                    break;
                case 49:
                    i5 = i7;
                    int i20 = iArr[i8];
                    List list4 = (List) unsafe.getObject(obj, j4);
                    InterfaceC1688X interfaceC1688XM3368m2 = c1679n.m3368m(i8);
                    Class cls4 = AbstractC1689Y.f5945a;
                    if (list4 != null && !list4.isEmpty()) {
                        c1671f.getClass();
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            c1671f.m3330a(i20, list4.get(i21), interfaceC1688XM3368m2);
                        }
                    }
                    i7 = i5;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j4);
                    if (object2 != null) {
                        int i22 = 2;
                        Object obj2 = c1679n.f5918b[(i8 / 3) * 2];
                        c1679n.f5929m.getClass();
                        C1672G c1672g = ((C1673H) obj2).f5908a;
                        C1713l c1713l3 = (C1713l) c1671f.f5904a;
                        c1713l3.getClass();
                        for (Map.Entry entry : ((C1674I) object2).entrySet()) {
                            c1713l3.m3524J0(i10, i22);
                            c1713l3.m3526L0(C1673H.m3331a(c1672g, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            C1723q.m3545b(c1713l3, c1672g.f5905a, 1, key);
                            i22 = 2;
                            C1723q.m3545b(c1713l3, c1672g.f5906b, 2, value);
                            i7 = i7;
                        }
                    }
                    i5 = i7;
                    i7 = i5;
                    break;
                case 51:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        double dDoubleValue = ((Double) AbstractC1712k0.f6004c.m3490h(j4, obj)).doubleValue();
                        C1713l c1713l4 = (C1713l) c1671f.f5904a;
                        c1713l4.getClass();
                        c1713l4.m3517C0(Double.doubleToRawLongBits(dDoubleValue), i10);
                    }
                    break;
                case 52:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        float fFloatValue = ((Float) AbstractC1712k0.f6004c.m3490h(j4, obj)).floatValue();
                        C1713l c1713l5 = (C1713l) c1671f.f5904a;
                        c1713l5.getClass();
                        c1713l5.m3515A0(i10, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3527M0(m3344z(j4, obj), i10);
                    }
                    break;
                case 54:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3527M0(m3344z(j4, obj), i10);
                    }
                    break;
                case 55:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3519E0(i10, m3343y(j4, obj));
                    }
                    break;
                case 56:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3517C0(m3344z(j4, obj), i10);
                    }
                    break;
                case 57:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3515A0(i10, m3343y(j4, obj));
                    }
                    break;
                case 58:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3538x0(i10, ((Boolean) AbstractC1712k0.f6004c.m3490h(j4, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        Object object3 = unsafe.getObject(obj, j4);
                        if (object3 instanceof String) {
                            ((C1713l) c1671f.f5904a).m3522H0(i10, (String) object3);
                        } else {
                            ((C1713l) c1671f.f5904a).m3539y0(i10, (C1703g) object3);
                        }
                    }
                    break;
                case 60:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3521G0(i10, (AbstractC1691a) unsafe.getObject(obj, j4), c1679n.m3368m(i8));
                    }
                    break;
                case 61:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3539y0(i10, (C1703g) unsafe.getObject(obj, j4));
                    }
                    break;
                case 62:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3525K0(i10, m3343y(j4, obj));
                    }
                    break;
                case 63:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3519E0(i10, m3343y(j4, obj));
                    }
                    break;
                case 64:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3515A0(i10, m3343y(j4, obj));
                    }
                    break;
                case 65:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        ((C1713l) c1671f.f5904a).m3517C0(m3344z(j4, obj), i10);
                    }
                    break;
                case 66:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        int iM3343y = m3343y(j4, obj);
                        ((C1713l) c1671f.f5904a).m3525K0(i10, (iM3343y >> 31) ^ (iM3343y << 1));
                    }
                    break;
                case 67:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        long jM3344z = m3344z(j4, obj);
                        ((C1713l) c1671f.f5904a).m3527M0((jM3344z << 1) ^ (jM3344z >> 63), i10);
                    }
                    break;
                case 68:
                    if (c1679n.m3371q(i10, i8, obj)) {
                        c1671f.m3330a(i10, unsafe.getObject(obj, j4), c1679n.m3368m(i8));
                    }
                    break;
                default:
                    break;
            }
            i8 += 3;
            i6 = 1048575;
        }
        c1679n.f5928l.getClass();
        ((AbstractC1732v) obj).unknownFields.m3423d(c1671f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: a */
    public final void mo3356a(Object obj, Object obj2) {
        Object obj3;
        if (!m3340p(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i4 = 0;
        while (true) {
            int[] iArr = this.f5917a;
            if (i4 >= iArr.length) {
                AbstractC1689Y.m3391k(this.f5928l, obj, obj2);
                return;
            }
            int iM3354L = m3354L(i4);
            long j4 = 1048575 & iM3354L;
            int i5 = iArr[i4];
            switch (m3339K(iM3354L)) {
                case 0:
                    if (!m3369n(i4, obj2)) {
                        obj3 = obj;
                    } else {
                        AbstractC1710j0 abstractC1710j0 = AbstractC1712k0.f6004c;
                        obj3 = obj;
                        abstractC1710j0.mo3469l(obj3, j4, abstractC1710j0.mo3465d(j4, obj2));
                        m3350G(i4, obj3);
                    }
                    break;
                case 1:
                    if (m3369n(i4, obj2)) {
                        AbstractC1710j0 abstractC1710j1 = AbstractC1712k0.f6004c;
                        abstractC1710j1.mo3470m(obj, j4, abstractC1710j1.mo3466e(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3508n(obj, j4, AbstractC1712k0.f6004c.m3489g(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3508n(obj, j4, AbstractC1712k0.f6004c.m3489g(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3507m(obj, j4, AbstractC1712k0.f6004c.m3488f(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3508n(obj, j4, AbstractC1712k0.f6004c.m3489g(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3507m(obj, j4, AbstractC1712k0.f6004c.m3488f(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m3369n(i4, obj2)) {
                        AbstractC1710j0 abstractC1710j2 = AbstractC1712k0.f6004c;
                        abstractC1710j2.mo3467j(obj, j4, abstractC1710j2.mo3464c(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3509o(j4, obj, AbstractC1712k0.f6004c.m3490h(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m3373s(obj, i4, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3509o(j4, obj, AbstractC1712k0.f6004c.m3490h(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3507m(obj, j4, AbstractC1712k0.f6004c.m3488f(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3507m(obj, j4, AbstractC1712k0.f6004c.m3488f(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3507m(obj, j4, AbstractC1712k0.f6004c.m3488f(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3508n(obj, j4, AbstractC1712k0.f6004c.m3489g(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3507m(obj, j4, AbstractC1712k0.f6004c.m3488f(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m3369n(i4, obj2)) {
                        AbstractC1712k0.m3508n(obj, j4, AbstractC1712k0.f6004c.m3489g(j4, obj2));
                        m3350G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m3373s(obj, i4, obj2);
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
                    this.f5927k.getClass();
                    AbstractC1710j0 abstractC1710j3 = AbstractC1712k0.f6004c;
                    InterfaceC1733w interfaceC1733wM3379d = (InterfaceC1733w) abstractC1710j3.m3490h(j4, obj);
                    InterfaceC1733w interfaceC1733w = (InterfaceC1733w) abstractC1710j3.m3490h(j4, obj2);
                    C1686V c1686v = (C1686V) interfaceC1733wM3379d;
                    int i6 = c1686v.f5940k;
                    int i7 = ((C1686V) interfaceC1733w).f5940k;
                    if (i6 > 0 && i7 > 0) {
                        if (!((AbstractC1693b) interfaceC1733wM3379d).f5957i) {
                            interfaceC1733wM3379d = c1686v.m3379d(i7 + i6);
                        }
                        ((AbstractC1693b) interfaceC1733wM3379d).addAll(interfaceC1733w);
                    }
                    if (i6 > 0) {
                        interfaceC1733w = interfaceC1733wM3379d;
                    }
                    AbstractC1712k0.m3509o(j4, obj, interfaceC1733w);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = AbstractC1689Y.f5945a;
                    AbstractC1710j0 abstractC1710j4 = AbstractC1712k0.f6004c;
                    Object objM3490h = abstractC1710j4.m3490h(j4, obj);
                    Object objM3490h2 = abstractC1710j4.m3490h(j4, obj2);
                    this.f5929m.getClass();
                    AbstractC1712k0.m3509o(j4, obj, C1675J.m3334a(objM3490h, objM3490h2));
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
                    if (m3371q(i5, i4, obj2)) {
                        AbstractC1712k0.m3509o(j4, obj, AbstractC1712k0.f6004c.m3490h(j4, obj2));
                        m3351H(i5, i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m3374t(obj, i4, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m3371q(i5, i4, obj2)) {
                        AbstractC1712k0.m3509o(j4, obj, AbstractC1712k0.f6004c.m3490h(j4, obj2));
                        m3351H(i5, i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m3374t(obj, i4, obj2);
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

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: b */
    public final void mo3357b(Object obj, C1671F c1671f) throws IOException {
        c1671f.getClass();
        m3355M(obj, c1671f);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: c */
    public final int mo3358c(AbstractC1732v abstractC1732v) {
        int i4;
        int iM3560b;
        int i5;
        int[] iArr = this.f5917a;
        int length = iArr.length;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7 += 3) {
            int iM3354L = m3354L(i7);
            int i8 = iArr[i7];
            long j4 = 1048575 & iM3354L;
            int i9 = 1237;
            int iHashCode = 37;
            switch (m3339K(iM3354L)) {
                case 0:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1734x.m3560b(Double.doubleToLongBits(AbstractC1712k0.f6004c.mo3465d(j4, abstractC1732v)));
                    i6 = iM3560b + i4;
                    break;
                case 1:
                    i4 = i6 * 53;
                    iM3560b = Float.floatToIntBits(AbstractC1712k0.f6004c.mo3466e(j4, abstractC1732v));
                    i6 = iM3560b + i4;
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1734x.m3560b(AbstractC1712k0.f6004c.m3489g(j4, abstractC1732v));
                    i6 = iM3560b + i4;
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1734x.m3560b(AbstractC1712k0.f6004c.m3489g(j4, abstractC1732v));
                    i6 = iM3560b + i4;
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1712k0.f6004c.m3488f(j4, abstractC1732v);
                    i6 = iM3560b + i4;
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1734x.m3560b(AbstractC1712k0.f6004c.m3489g(j4, abstractC1732v));
                    i6 = iM3560b + i4;
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1712k0.f6004c.m3488f(j4, abstractC1732v);
                    i6 = iM3560b + i4;
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    i5 = i6 * 53;
                    boolean zMo3464c = AbstractC1712k0.f6004c.mo3464c(j4, abstractC1732v);
                    Charset charset = AbstractC1734x.f6052a;
                    if (zMo3464c) {
                        i9 = 1231;
                    }
                    i6 = i9 + i5;
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    i4 = i6 * 53;
                    iM3560b = ((String) AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v)).hashCode();
                    i6 = iM3560b + i4;
                    break;
                case 9:
                    Object objM3490h = AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v);
                    if (objM3490h != null) {
                        iHashCode = objM3490h.hashCode();
                    }
                    i6 = (i6 * 53) + iHashCode;
                    break;
                case 10:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v).hashCode();
                    i6 = iM3560b + i4;
                    break;
                case 11:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1712k0.f6004c.m3488f(j4, abstractC1732v);
                    i6 = iM3560b + i4;
                    break;
                case 12:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1712k0.f6004c.m3488f(j4, abstractC1732v);
                    i6 = iM3560b + i4;
                    break;
                case 13:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1712k0.f6004c.m3488f(j4, abstractC1732v);
                    i6 = iM3560b + i4;
                    break;
                case 14:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1734x.m3560b(AbstractC1712k0.f6004c.m3489g(j4, abstractC1732v));
                    i6 = iM3560b + i4;
                    break;
                case 15:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1712k0.f6004c.m3488f(j4, abstractC1732v);
                    i6 = iM3560b + i4;
                    break;
                case 16:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1734x.m3560b(AbstractC1712k0.f6004c.m3489g(j4, abstractC1732v));
                    i6 = iM3560b + i4;
                    break;
                case 17:
                    Object objM3490h2 = AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v);
                    if (objM3490h2 != null) {
                        iHashCode = objM3490h2.hashCode();
                    }
                    i6 = (i6 * 53) + iHashCode;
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
                    i4 = i6 * 53;
                    iM3560b = AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v).hashCode();
                    i6 = iM3560b + i4;
                    break;
                case 50:
                    i4 = i6 * 53;
                    iM3560b = AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v).hashCode();
                    i6 = iM3560b + i4;
                    break;
                case 51:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = AbstractC1734x.m3560b(Double.doubleToLongBits(((Double) AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v)).doubleValue()));
                        i6 = iM3560b + i4;
                    }
                    break;
                case 52:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = Float.floatToIntBits(((Float) AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v)).floatValue());
                        i6 = iM3560b + i4;
                    }
                    break;
                case 53:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = AbstractC1734x.m3560b(m3344z(j4, abstractC1732v));
                        i6 = iM3560b + i4;
                    }
                    break;
                case 54:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = AbstractC1734x.m3560b(m3344z(j4, abstractC1732v));
                        i6 = iM3560b + i4;
                    }
                    break;
                case 55:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = m3343y(j4, abstractC1732v);
                        i6 = iM3560b + i4;
                    }
                    break;
                case 56:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = AbstractC1734x.m3560b(m3344z(j4, abstractC1732v));
                        i6 = iM3560b + i4;
                    }
                    break;
                case 57:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = m3343y(j4, abstractC1732v);
                        i6 = iM3560b + i4;
                    }
                    break;
                case 58:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i5 = i6 * 53;
                        boolean zBooleanValue = ((Boolean) AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v)).booleanValue();
                        Charset charset2 = AbstractC1734x.f6052a;
                        if (zBooleanValue) {
                            i9 = 1231;
                        }
                        i6 = i9 + i5;
                    }
                    break;
                case 59:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = ((String) AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v)).hashCode();
                        i6 = iM3560b + i4;
                    }
                    break;
                case 60:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v).hashCode();
                        i6 = iM3560b + i4;
                    }
                    break;
                case 61:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v).hashCode();
                        i6 = iM3560b + i4;
                    }
                    break;
                case 62:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = m3343y(j4, abstractC1732v);
                        i6 = iM3560b + i4;
                    }
                    break;
                case 63:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = m3343y(j4, abstractC1732v);
                        i6 = iM3560b + i4;
                    }
                    break;
                case 64:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = m3343y(j4, abstractC1732v);
                        i6 = iM3560b + i4;
                    }
                    break;
                case 65:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = AbstractC1734x.m3560b(m3344z(j4, abstractC1732v));
                        i6 = iM3560b + i4;
                    }
                    break;
                case 66:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = m3343y(j4, abstractC1732v);
                        i6 = iM3560b + i4;
                    }
                    break;
                case 67:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = AbstractC1734x.m3560b(m3344z(j4, abstractC1732v));
                        i6 = iM3560b + i4;
                    }
                    break;
                case 68:
                    if (m3371q(i8, i7, abstractC1732v)) {
                        i4 = i6 * 53;
                        iM3560b = AbstractC1712k0.f6004c.m3490h(j4, abstractC1732v).hashCode();
                        i6 = iM3560b + i4;
                    }
                    break;
            }
        }
        this.f5928l.getClass();
        return abstractC1732v.unknownFields.hashCode() + (i6 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: d */
    public final void mo3359d(Object obj) {
        if (m3340p(obj)) {
            if (obj instanceof AbstractC1732v) {
                AbstractC1732v abstractC1732v = (AbstractC1732v) obj;
                abstractC1732v.m3558k(Integer.MAX_VALUE);
                abstractC1732v.memoizedHashCode = 0;
                abstractC1732v.m3556h();
            }
            int[] iArr = this.f5917a;
            int length = iArr.length;
            for (int i4 = 0; i4 < length; i4 += 3) {
                int iM3354L = m3354L(i4);
                long j4 = 1048575 & iM3354L;
                int iM3339K = m3339K(iM3354L);
                if (iM3339K != 9) {
                    if (iM3339K != 60 && iM3339K != 68) {
                        switch (iM3339K) {
                            case 17:
                                if (m3369n(i4, obj)) {
                                    m3368m(i4).mo3359d(f5916o.getObject(obj, j4));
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
                                this.f5927k.getClass();
                                AbstractC1693b abstractC1693b = (AbstractC1693b) ((InterfaceC1733w) AbstractC1712k0.f6004c.m3490h(j4, obj));
                                if (abstractC1693b.f5957i) {
                                    abstractC1693b.f5957i = false;
                                }
                                break;
                            case 50:
                                Unsafe unsafe = f5916o;
                                Object object = unsafe.getObject(obj, j4);
                                if (object != null) {
                                    this.f5929m.getClass();
                                    ((C1674I) object).f5911i = false;
                                    unsafe.putObject(obj, j4, object);
                                }
                                break;
                        }
                    } else if (m3371q(iArr[i4], i4, obj)) {
                        m3368m(i4).mo3359d(f5916o.getObject(obj, j4));
                    }
                } else if (m3369n(i4, obj)) {
                    m3368m(i4).mo3359d(f5916o.getObject(obj, j4));
                }
            }
            this.f5928l.getClass();
            C1700e0 c1700e0 = ((AbstractC1732v) obj).unknownFields;
            if (c1700e0.f5976e) {
                c1700e0.f5976e = false;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: e */
    public final boolean mo3360e(Object obj) {
        int i4;
        int i5;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i8 < this.f5924h) {
            int i9 = this.f5923g[i8];
            int[] iArr = this.f5917a;
            int i10 = iArr[i9];
            int iM3354L = m3354L(i9);
            int i11 = iArr[i9 + 2];
            int i12 = i11 & 1048575;
            int i13 = 1 << (i11 >>> 20);
            if (i12 != i6) {
                if (i12 != 1048575) {
                    i7 = f5916o.getInt(obj, i12);
                }
                i5 = i7;
                i4 = i12;
            } else {
                int i14 = i7;
                i4 = i6;
                i5 = i14;
            }
            if ((268435456 & iM3354L) == 0 || m3370o(obj, i9, i4, i5, i13)) {
                int iM3339K = m3339K(iM3354L);
                if (iM3339K == 9 || iM3339K == 17) {
                    if (m3370o(obj, i9, i4, i5, i13)) {
                        if (!m3368m(i9).mo3360e(AbstractC1712k0.f6004c.m3490h(iM3354L & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i8++;
                    i6 = i4;
                    i7 = i5;
                } else {
                    if (iM3339K != 27) {
                        if (iM3339K == 60 || iM3339K == 68) {
                            if (m3371q(i10, i9, obj)) {
                                if (!m3368m(i9).mo3360e(AbstractC1712k0.f6004c.m3490h(iM3354L & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i8++;
                            i6 = i4;
                            i7 = i5;
                        } else if (iM3339K != 49) {
                            if (iM3339K != 50) {
                                continue;
                            } else {
                                Object objM3490h = AbstractC1712k0.f6004c.m3490h(iM3354L & 1048575, obj);
                                this.f5929m.getClass();
                                C1674I c1674i = (C1674I) objM3490h;
                                if (c1674i.isEmpty()) {
                                    continue;
                                } else {
                                    if (((C1673H) this.f5918b[(i9 / 3) * 2]).f5908a.f5906b.f6037i != EnumC1730t0.MESSAGE) {
                                        continue;
                                    } else {
                                        InterfaceC1688X interfaceC1688XM3377a = null;
                                        for (Object obj2 : c1674i.values()) {
                                            if (interfaceC1688XM3377a == null) {
                                                interfaceC1688XM3377a = C1685U.f5935c.m3377a(obj2.getClass());
                                            }
                                            if (!interfaceC1688XM3377a.mo3360e(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i8++;
                            i6 = i4;
                            i7 = i5;
                        }
                    }
                    List list = (List) AbstractC1712k0.f6004c.m3490h(iM3354L & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC1688X interfaceC1688XM3368m = m3368m(i9);
                        for (int i15 = 0; i15 < list.size(); i15++) {
                            if (interfaceC1688XM3368m.mo3360e(list.get(i15))) {
                            }
                        }
                    }
                    i8++;
                    i6 = i4;
                    i7 = i5;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: f */
    public final boolean mo3361f(AbstractC1732v abstractC1732v, AbstractC1732v abstractC1732v2) {
        int[] iArr = this.f5917a;
        int length = iArr.length;
        int i4 = 0;
        while (true) {
            boolean zM3392l = true;
            if (i4 < length) {
                int iM3354L = m3354L(i4);
                long j4 = iM3354L & 1048575;
                switch (m3339K(iM3354L)) {
                    case 0:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j0 = AbstractC1712k0.f6004c;
                            if (Double.doubleToLongBits(abstractC1710j0.mo3465d(j4, abstractC1732v)) != Double.doubleToLongBits(abstractC1710j0.mo3465d(j4, abstractC1732v2))) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case 1:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j1 = AbstractC1712k0.f6004c;
                            if (Float.floatToIntBits(abstractC1710j1.mo3466e(j4, abstractC1732v)) != Float.floatToIntBits(abstractC1710j1.mo3466e(j4, abstractC1732v2))) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j2 = AbstractC1712k0.f6004c;
                            if (abstractC1710j2.m3489g(j4, abstractC1732v) != abstractC1710j2.m3489g(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j3 = AbstractC1712k0.f6004c;
                            if (abstractC1710j3.m3489g(j4, abstractC1732v) != abstractC1710j3.m3489g(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j4 = AbstractC1712k0.f6004c;
                            if (abstractC1710j4.m3488f(j4, abstractC1732v) != abstractC1710j4.m3488f(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j5 = AbstractC1712k0.f6004c;
                            if (abstractC1710j5.m3489g(j4, abstractC1732v) != abstractC1710j5.m3489g(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j6 = AbstractC1712k0.f6004c;
                            if (abstractC1710j6.m3488f(j4, abstractC1732v) != abstractC1710j6.m3488f(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j7 = AbstractC1712k0.f6004c;
                            if (abstractC1710j7.mo3464c(j4, abstractC1732v) != abstractC1710j7.mo3464c(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j8 = AbstractC1712k0.f6004c;
                            if (!AbstractC1689Y.m3392l(abstractC1710j8.m3490h(j4, abstractC1732v), abstractC1710j8.m3490h(j4, abstractC1732v2))) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case 9:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j9 = AbstractC1712k0.f6004c;
                            if (!AbstractC1689Y.m3392l(abstractC1710j9.m3490h(j4, abstractC1732v), abstractC1710j9.m3490h(j4, abstractC1732v2))) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case 10:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j10 = AbstractC1712k0.f6004c;
                            if (!AbstractC1689Y.m3392l(abstractC1710j10.m3490h(j4, abstractC1732v), abstractC1710j10.m3490h(j4, abstractC1732v2))) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case 11:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j11 = AbstractC1712k0.f6004c;
                            if (abstractC1710j11.m3488f(j4, abstractC1732v) != abstractC1710j11.m3488f(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case 12:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j12 = AbstractC1712k0.f6004c;
                            if (abstractC1710j12.m3488f(j4, abstractC1732v) != abstractC1710j12.m3488f(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case 13:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j13 = AbstractC1712k0.f6004c;
                            if (abstractC1710j13.m3488f(j4, abstractC1732v) != abstractC1710j13.m3488f(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case 14:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j14 = AbstractC1712k0.f6004c;
                            if (abstractC1710j14.m3489g(j4, abstractC1732v) != abstractC1710j14.m3489g(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case 15:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j15 = AbstractC1712k0.f6004c;
                            if (abstractC1710j15.m3488f(j4, abstractC1732v) != abstractC1710j15.m3488f(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case 16:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j16 = AbstractC1712k0.f6004c;
                            if (abstractC1710j16.m3489g(j4, abstractC1732v) != abstractC1710j16.m3489g(j4, abstractC1732v2)) {
                                zM3392l = false;
                            }
                        }
                        break;
                    case 17:
                        if (!m3365j(abstractC1732v, abstractC1732v2, i4)) {
                            zM3392l = false;
                        } else {
                            AbstractC1710j0 abstractC1710j17 = AbstractC1712k0.f6004c;
                            if (!AbstractC1689Y.m3392l(abstractC1710j17.m3490h(j4, abstractC1732v), abstractC1710j17.m3490h(j4, abstractC1732v2))) {
                                zM3392l = false;
                            }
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
                        AbstractC1710j0 abstractC1710j18 = AbstractC1712k0.f6004c;
                        zM3392l = AbstractC1689Y.m3392l(abstractC1710j18.m3490h(j4, abstractC1732v), abstractC1710j18.m3490h(j4, abstractC1732v2));
                        break;
                    case 50:
                        AbstractC1710j0 abstractC1710j19 = AbstractC1712k0.f6004c;
                        zM3392l = AbstractC1689Y.m3392l(abstractC1710j19.m3490h(j4, abstractC1732v), abstractC1710j19.m3490h(j4, abstractC1732v2));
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
                        AbstractC1710j0 abstractC1710j20 = AbstractC1712k0.f6004c;
                        if (abstractC1710j20.m3488f(j5, abstractC1732v) != abstractC1710j20.m3488f(j5, abstractC1732v2) || !AbstractC1689Y.m3392l(abstractC1710j20.m3490h(j4, abstractC1732v), abstractC1710j20.m3490h(j4, abstractC1732v2))) {
                            zM3392l = false;
                        }
                        break;
                }
                if (zM3392l) {
                    i4 += 3;
                }
            } else {
                this.f5928l.getClass();
                if (abstractC1732v.unknownFields.equals(abstractC1732v2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x038c  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cd  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: g */
    public final int mo3362g(AbstractC1732v abstractC1732v) {
        int i4;
        int iM3512q0;
        int iM3512q1;
        int iM3512q2;
        int iM3514s0;
        int iM3512q3;
        int iM3514s1;
        int iM3512q4;
        int iM3512q5;
        int iM3510o0;
        int iM3512q6;
        int iMo3415a;
        int iM3383c;
        int iM3512q7;
        int size;
        int iM3389i;
        int iM3512q8;
        int iM3512q9;
        int size2;
        int iM3512q10;
        int iM3513r0;
        int iM3514s2;
        int iMo3415a2;
        int iM3512q11;
        int iM3513r1;
        C1679N c1679n = this;
        AbstractC1732v abstractC1732v2 = abstractC1732v;
        Unsafe unsafe = f5916o;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int iM3510o1 = 0;
        while (true) {
            int[] iArr = c1679n.f5917a;
            if (i6 >= iArr.length) {
                c1679n.f5928l.getClass();
                return abstractC1732v2.unknownFields.m3421b() + iM3510o1;
            }
            int iM3354L = c1679n.m3354L(i6);
            int iM3339K = m3339K(iM3354L);
            int i8 = iArr[i6];
            int i9 = iArr[i6 + 2];
            int i10 = i9 & 1048575;
            if (iM3339K <= 17) {
                if (i10 != i5) {
                    i7 = i10 == 1048575 ? 0 : unsafe.getInt(abstractC1732v2, i10);
                    i5 = i10;
                }
                i4 = 1 << (i9 >>> 20);
            } else {
                i4 = 0;
            }
            long j4 = iM3354L & 1048575;
            if (iM3339K >= EnumC1725r.f6026j.f6030i) {
                int i11 = EnumC1725r.f6027k.f6030i;
            }
            switch (iM3339K) {
                case 0:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        iM3512q0 = C1713l.m3512q0(i8);
                        iM3383c = iM3512q0 + 8;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 1:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        iM3512q1 = C1713l.m3512q0(i8);
                        iM3512q5 = iM3512q1 + 4;
                        iM3510o1 += iM3512q5;
                    }
                    c1679n = this;
                    abstractC1732v2 = abstractC1732v;
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        long j5 = unsafe.getLong(abstractC1732v2, j4);
                        iM3512q2 = C1713l.m3512q0(i8);
                        iM3514s0 = C1713l.m3514s0(j5);
                        iM3510o1 += iM3514s0 + iM3512q2;
                    }
                    c1679n = this;
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        long j6 = unsafe.getLong(abstractC1732v2, j4);
                        iM3512q2 = C1713l.m3512q0(i8);
                        iM3514s0 = C1713l.m3514s0(j6);
                        iM3510o1 += iM3514s0 + iM3512q2;
                    }
                    c1679n = this;
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        int i12 = unsafe.getInt(abstractC1732v2, j4);
                        iM3512q3 = C1713l.m3512q0(i8);
                        iM3514s1 = C1713l.m3514s0(i12);
                        iM3510o0 = iM3514s1 + iM3512q3;
                        iM3510o1 += iM3510o0;
                    }
                    c1679n = this;
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        iM3512q4 = C1713l.m3512q0(i8);
                        iM3512q5 = iM3512q4 + 8;
                        iM3510o1 += iM3512q5;
                    }
                    c1679n = this;
                    abstractC1732v2 = abstractC1732v;
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        iM3512q1 = C1713l.m3512q0(i8);
                        iM3512q5 = iM3512q1 + 4;
                        iM3510o1 += iM3512q5;
                    }
                    c1679n = this;
                    abstractC1732v2 = abstractC1732v;
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        iM3512q5 = C1713l.m3512q0(i8) + 1;
                        iM3510o1 += iM3512q5;
                    }
                    c1679n = this;
                    abstractC1732v2 = abstractC1732v;
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        Object object = unsafe.getObject(abstractC1732v2, j4);
                        iM3510o1 = (object instanceof C1703g ? C1713l.m3510o0(i8, (C1703g) object) : C1713l.m3511p0((String) object) + C1713l.m3512q0(i8)) + iM3510o1;
                    }
                    c1679n = this;
                    break;
                case 9:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        Object object2 = unsafe.getObject(abstractC1732v2, j4);
                        InterfaceC1688X interfaceC1688XM3368m = c1679n.m3368m(i6);
                        Class cls = AbstractC1689Y.f5945a;
                        int iM3512q12 = C1713l.m3512q0(i8);
                        int iMo3415a3 = ((AbstractC1691a) object2).mo3415a(interfaceC1688XM3368m);
                        iM3510o1 += C1713l.m3513r0(iMo3415a3) + iMo3415a3 + iM3512q12;
                    }
                    break;
                case 10:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        iM3510o0 = C1713l.m3510o0(i8, (C1703g) unsafe.getObject(abstractC1732v2, j4));
                        iM3510o1 += iM3510o0;
                    }
                    c1679n = this;
                    break;
                case 11:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        int i13 = unsafe.getInt(abstractC1732v2, j4);
                        iM3512q3 = C1713l.m3512q0(i8);
                        iM3514s1 = C1713l.m3513r0(i13);
                        iM3510o0 = iM3514s1 + iM3512q3;
                        iM3510o1 += iM3510o0;
                    }
                    c1679n = this;
                    break;
                case 12:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        int i14 = unsafe.getInt(abstractC1732v2, j4);
                        iM3512q3 = C1713l.m3512q0(i8);
                        iM3514s1 = C1713l.m3514s0(i14);
                        iM3510o0 = iM3514s1 + iM3512q3;
                        iM3510o1 += iM3510o0;
                    }
                    c1679n = this;
                    break;
                case 13:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        iM3512q1 = C1713l.m3512q0(i8);
                        iM3512q5 = iM3512q1 + 4;
                        iM3510o1 += iM3512q5;
                    }
                    c1679n = this;
                    abstractC1732v2 = abstractC1732v;
                    break;
                case 14:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        iM3512q4 = C1713l.m3512q0(i8);
                        iM3512q5 = iM3512q4 + 8;
                        iM3510o1 += iM3512q5;
                    }
                    c1679n = this;
                    abstractC1732v2 = abstractC1732v;
                    break;
                case 15:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        int i15 = unsafe.getInt(abstractC1732v2, j4);
                        iM3512q3 = C1713l.m3512q0(i8);
                        iM3514s1 = C1713l.m3513r0((i15 >> 31) ^ (i15 << 1));
                        iM3510o0 = iM3514s1 + iM3512q3;
                        iM3510o1 += iM3510o0;
                    }
                    c1679n = this;
                    break;
                case 16:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        long j7 = unsafe.getLong(abstractC1732v2, j4);
                        iM3512q2 = C1713l.m3512q0(i8);
                        iM3514s0 = C1713l.m3514s0((j7 << 1) ^ (j7 >> 63));
                        iM3510o1 += iM3514s0 + iM3512q2;
                    }
                    c1679n = this;
                    break;
                case 17:
                    if (c1679n.m3370o(abstractC1732v2, i6, i5, i7, i4)) {
                        AbstractC1691a abstractC1691a = (AbstractC1691a) unsafe.getObject(abstractC1732v2, j4);
                        InterfaceC1688X interfaceC1688XM3368m2 = c1679n.m3368m(i6);
                        iM3512q6 = C1713l.m3512q0(i8) * 2;
                        iMo3415a = abstractC1691a.mo3415a(interfaceC1688XM3368m2);
                        iM3383c = iMo3415a + iM3512q6;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 18:
                    iM3383c = AbstractC1689Y.m3383c(i8, (List) unsafe.getObject(abstractC1732v2, j4));
                    iM3510o1 += iM3383c;
                    break;
                case 19:
                    iM3383c = AbstractC1689Y.m3382b(i8, (List) unsafe.getObject(abstractC1732v2, j4));
                    iM3510o1 += iM3383c;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls2 = AbstractC1689Y.f5945a;
                    if (list.size() == 0) {
                        iM3512q7 = 0;
                    } else {
                        iM3512q7 = (C1713l.m3512q0(i8) * list.size()) + AbstractC1689Y.m3385e(list);
                    }
                    iM3510o1 += iM3512q7;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls3 = AbstractC1689Y.f5945a;
                    size = list2.size();
                    if (size == 0) {
                        iM3512q7 = 0;
                    } else {
                        iM3389i = AbstractC1689Y.m3389i(list2);
                        iM3512q8 = C1713l.m3512q0(i8);
                        iM3512q7 = (iM3512q8 * size) + iM3389i;
                    }
                    iM3510o1 += iM3512q7;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls4 = AbstractC1689Y.f5945a;
                    size = list3.size();
                    if (size == 0) {
                        iM3512q7 = 0;
                    } else {
                        iM3389i = AbstractC1689Y.m3384d(list3);
                        iM3512q8 = C1713l.m3512q0(i8);
                        iM3512q7 = (iM3512q8 * size) + iM3389i;
                    }
                    iM3510o1 += iM3512q7;
                    break;
                case 23:
                    iM3383c = AbstractC1689Y.m3383c(i8, (List) unsafe.getObject(abstractC1732v2, j4));
                    iM3510o1 += iM3383c;
                    break;
                case 24:
                    iM3383c = AbstractC1689Y.m3382b(i8, (List) unsafe.getObject(abstractC1732v2, j4));
                    iM3510o1 += iM3383c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls5 = AbstractC1689Y.f5945a;
                    int size3 = list4.size();
                    iM3510o1 += size3 == 0 ? 0 : (C1713l.m3512q0(i8) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls6 = AbstractC1689Y.f5945a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iM3512q7 = 0;
                    } else {
                        iM3512q7 = C1713l.m3512q0(i8) * size4;
                        for (int i16 = 0; i16 < size4; i16++) {
                            Object obj = list5.get(i16);
                            if (obj instanceof C1703g) {
                                int size5 = ((C1703g) obj).size();
                                iM3512q7 = C1713l.m3513r0(size5) + size5 + iM3512q7;
                            } else {
                                iM3512q7 = C1713l.m3511p0((String) obj) + iM3512q7;
                            }
                        }
                    }
                    iM3510o1 += iM3512q7;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(abstractC1732v2, j4);
                    InterfaceC1688X interfaceC1688XM3368m3 = c1679n.m3368m(i6);
                    Class cls7 = AbstractC1689Y.f5945a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iM3512q9 = 0;
                    } else {
                        iM3512q9 = C1713l.m3512q0(i8) * size6;
                        for (int i17 = 0; i17 < size6; i17++) {
                            int iMo3415a4 = ((AbstractC1691a) list6.get(i17)).mo3415a(interfaceC1688XM3368m3);
                            iM3512q9 += C1713l.m3513r0(iMo3415a4) + iMo3415a4;
                        }
                    }
                    iM3510o1 += iM3512q9;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls8 = AbstractC1689Y.f5945a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iM3512q7 = 0;
                    } else {
                        iM3512q7 = C1713l.m3512q0(i8) * size7;
                        for (int i18 = 0; i18 < list7.size(); i18++) {
                            int size8 = ((C1703g) list7.get(i18)).size();
                            iM3512q7 += C1713l.m3513r0(size8) + size8;
                        }
                    }
                    iM3510o1 += iM3512q7;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls9 = AbstractC1689Y.f5945a;
                    size = list8.size();
                    if (size == 0) {
                        iM3512q7 = 0;
                    } else {
                        iM3389i = AbstractC1689Y.m3388h(list8);
                        iM3512q8 = C1713l.m3512q0(i8);
                        iM3512q7 = (iM3512q8 * size) + iM3389i;
                    }
                    iM3510o1 += iM3512q7;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls10 = AbstractC1689Y.f5945a;
                    size = list9.size();
                    if (size == 0) {
                        iM3512q7 = 0;
                    } else {
                        iM3389i = AbstractC1689Y.m3381a(list9);
                        iM3512q8 = C1713l.m3512q0(i8);
                        iM3512q7 = (iM3512q8 * size) + iM3389i;
                    }
                    iM3510o1 += iM3512q7;
                    break;
                case 31:
                    iM3383c = AbstractC1689Y.m3382b(i8, (List) unsafe.getObject(abstractC1732v2, j4));
                    iM3510o1 += iM3383c;
                    break;
                case 32:
                    iM3383c = AbstractC1689Y.m3383c(i8, (List) unsafe.getObject(abstractC1732v2, j4));
                    iM3510o1 += iM3383c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls11 = AbstractC1689Y.f5945a;
                    size = list10.size();
                    if (size == 0) {
                        iM3512q7 = 0;
                    } else {
                        iM3389i = AbstractC1689Y.m3386f(list10);
                        iM3512q8 = C1713l.m3512q0(i8);
                        iM3512q7 = (iM3512q8 * size) + iM3389i;
                    }
                    iM3510o1 += iM3512q7;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls12 = AbstractC1689Y.f5945a;
                    size = list11.size();
                    if (size == 0) {
                        iM3512q7 = 0;
                    } else {
                        iM3389i = AbstractC1689Y.m3387g(list11);
                        iM3512q8 = C1713l.m3512q0(i8);
                        iM3512q7 = (iM3512q8 * size) + iM3389i;
                    }
                    iM3510o1 += iM3512q7;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls13 = AbstractC1689Y.f5945a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls14 = AbstractC1689Y.f5945a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 37:
                    size2 = AbstractC1689Y.m3385e((List) unsafe.getObject(abstractC1732v2, j4));
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 38:
                    size2 = AbstractC1689Y.m3389i((List) unsafe.getObject(abstractC1732v2, j4));
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 39:
                    size2 = AbstractC1689Y.m3384d((List) unsafe.getObject(abstractC1732v2, j4));
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls15 = AbstractC1689Y.f5945a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls16 = AbstractC1689Y.f5945a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls17 = AbstractC1689Y.f5945a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 43:
                    size2 = AbstractC1689Y.m3388h((List) unsafe.getObject(abstractC1732v2, j4));
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 44:
                    size2 = AbstractC1689Y.m3381a((List) unsafe.getObject(abstractC1732v2, j4));
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls18 = AbstractC1689Y.f5945a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(abstractC1732v2, j4);
                    Class cls19 = AbstractC1689Y.f5945a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 47:
                    size2 = AbstractC1689Y.m3386f((List) unsafe.getObject(abstractC1732v2, j4));
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 48:
                    size2 = AbstractC1689Y.m3387g((List) unsafe.getObject(abstractC1732v2, j4));
                    if (size2 > 0) {
                        iM3512q10 = C1713l.m3512q0(i8);
                        iM3513r0 = C1713l.m3513r0(size2);
                        iM3514s2 = iM3513r0 + iM3512q10;
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC1732v2, j4);
                    InterfaceC1688X interfaceC1688XM3368m4 = c1679n.m3368m(i6);
                    Class cls20 = AbstractC1689Y.f5945a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        iMo3415a2 = 0;
                    } else {
                        iMo3415a2 = 0;
                        for (int i19 = 0; i19 < size9; i19++) {
                            iMo3415a2 += ((AbstractC1691a) list19.get(i19)).mo3415a(interfaceC1688XM3368m4) + (C1713l.m3512q0(i8) * 2);
                        }
                    }
                    iM3510o1 += iMo3415a2;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractC1732v2, j4);
                    Object obj2 = c1679n.f5918b[(i6 / 3) * 2];
                    c1679n.f5929m.getClass();
                    C1674I c1674i = (C1674I) object3;
                    C1673H c1673h = (C1673H) obj2;
                    if (c1674i.isEmpty()) {
                        iM3512q9 = 0;
                    } else {
                        iM3512q9 = 0;
                        for (Map.Entry entry : c1674i.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            c1673h.getClass();
                            int iM3512q13 = C1713l.m3512q0(i8);
                            int iM3331a = C1673H.m3331a(c1673h.f5908a, key, value);
                            iM3512q9 += C1713l.m3513r0(iM3331a) + iM3331a + iM3512q13;
                        }
                    }
                    iM3510o1 += iM3512q9;
                    break;
                case 51:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        iM3512q0 = C1713l.m3512q0(i8);
                        iM3383c = iM3512q0 + 8;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 52:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        iM3512q11 = C1713l.m3512q0(i8);
                        iM3383c = iM3512q11 + 4;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 53:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        long jM3344z = m3344z(j4, abstractC1732v2);
                        size2 = C1713l.m3512q0(i8);
                        iM3514s2 = C1713l.m3514s0(jM3344z);
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 54:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        long jM3344z2 = m3344z(j4, abstractC1732v2);
                        size2 = C1713l.m3512q0(i8);
                        iM3514s2 = C1713l.m3514s0(jM3344z2);
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 55:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        int iM3343y = m3343y(j4, abstractC1732v2);
                        iM3512q6 = C1713l.m3512q0(i8);
                        iMo3415a = C1713l.m3514s0(iM3343y);
                        iM3383c = iMo3415a + iM3512q6;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 56:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        iM3512q0 = C1713l.m3512q0(i8);
                        iM3383c = iM3512q0 + 8;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 57:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        iM3512q11 = C1713l.m3512q0(i8);
                        iM3383c = iM3512q11 + 4;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 58:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        iM3383c = C1713l.m3512q0(i8) + 1;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 59:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        Object object4 = unsafe.getObject(abstractC1732v2, j4);
                        iM3510o1 = (object4 instanceof C1703g ? C1713l.m3510o0(i8, (C1703g) object4) : C1713l.m3511p0((String) object4) + C1713l.m3512q0(i8)) + iM3510o1;
                    }
                    break;
                case 60:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        Object object5 = unsafe.getObject(abstractC1732v2, j4);
                        InterfaceC1688X interfaceC1688XM3368m5 = c1679n.m3368m(i6);
                        Class cls21 = AbstractC1689Y.f5945a;
                        int iM3512q14 = C1713l.m3512q0(i8);
                        int iMo3415a5 = ((AbstractC1691a) object5).mo3415a(interfaceC1688XM3368m5);
                        iM3513r1 = C1713l.m3513r0(iMo3415a5) + iMo3415a5 + iM3512q14;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 61:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        iM3383c = C1713l.m3510o0(i8, (C1703g) unsafe.getObject(abstractC1732v2, j4));
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 62:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        int iM3343y2 = m3343y(j4, abstractC1732v2);
                        iM3512q6 = C1713l.m3512q0(i8);
                        iMo3415a = C1713l.m3513r0(iM3343y2);
                        iM3383c = iMo3415a + iM3512q6;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 63:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        int iM3343y3 = m3343y(j4, abstractC1732v2);
                        iM3512q6 = C1713l.m3512q0(i8);
                        iMo3415a = C1713l.m3514s0(iM3343y3);
                        iM3383c = iMo3415a + iM3512q6;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 64:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        iM3512q11 = C1713l.m3512q0(i8);
                        iM3383c = iM3512q11 + 4;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 65:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        iM3512q0 = C1713l.m3512q0(i8);
                        iM3383c = iM3512q0 + 8;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 66:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        int iM3343y4 = m3343y(j4, abstractC1732v2);
                        iM3512q6 = C1713l.m3512q0(i8);
                        iMo3415a = C1713l.m3513r0((iM3343y4 >> 31) ^ (iM3343y4 << 1));
                        iM3383c = iMo3415a + iM3512q6;
                        iM3510o1 += iM3383c;
                    }
                    break;
                case 67:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        long jM3344z3 = m3344z(j4, abstractC1732v2);
                        size2 = C1713l.m3512q0(i8);
                        iM3514s2 = C1713l.m3514s0((jM3344z3 << 1) ^ (jM3344z3 >> 63));
                        iM3513r1 = iM3514s2 + size2;
                        iM3510o1 += iM3513r1;
                    }
                    break;
                case 68:
                    if (c1679n.m3371q(i8, i6, abstractC1732v2)) {
                        iM3383c = ((AbstractC1691a) unsafe.getObject(abstractC1732v2, j4)).mo3415a(c1679n.m3368m(i6)) + (C1713l.m3512q0(i8) * 2);
                        iM3510o1 += iM3383c;
                    }
                    break;
            }
            i6 += 3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: h */
    public final AbstractC1732v mo3363h() {
        this.f5926j.getClass();
        return ((AbstractC1732v) this.f5921e).m3557i();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19401. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: i */
    public final void mo3364i(java.lang.Object r19, p039I.C0792D r20, androidx.datastore.preferences.protobuf.C1717n r21) {
        /*
            Method dump skipped, instruction units count: 1940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1679N.mo3364i(java.lang.Object, I.D, androidx.datastore.preferences.protobuf.n):void");
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3365j(AbstractC1732v abstractC1732v, AbstractC1732v abstractC1732v2, int i4) {
        return m3369n(i4, abstractC1732v) == m3369n(i4, abstractC1732v2);
    }

    /* JADX INFO: renamed from: k */
    public final void m3366k(Object obj, int i4, Object obj2) {
        int i5 = this.f5917a[i4];
        if (AbstractC1712k0.f6004c.m3490h(m3354L(i4) & 1048575, obj) == null) {
            return;
        }
        m3367l(i4);
    }

    /* JADX INFO: renamed from: l */
    public final void m3367l(int i4) {
        if (this.f5918b[((i4 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC1688X m3368m(int i4) {
        int i5 = (i4 / 3) * 2;
        Object[] objArr = this.f5918b;
        InterfaceC1688X interfaceC1688X = (InterfaceC1688X) objArr[i5];
        if (interfaceC1688X != null) {
            return interfaceC1688X;
        }
        InterfaceC1688X interfaceC1688XM3377a = C1685U.f5935c.m3377a((Class) objArr[i5 + 1]);
        objArr[i5] = interfaceC1688XM3377a;
        return interfaceC1688XM3377a;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m3369n(int i4, Object obj) {
        int i5 = this.f5917a[i4 + 2];
        long j4 = i5 & 1048575;
        if (j4 == 1048575) {
            int iM3354L = m3354L(i4);
            long j5 = iM3354L & 1048575;
            switch (m3339K(iM3354L)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC1712k0.f6004c.mo3465d(j5, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC1712k0.f6004c.mo3466e(j5, obj)) == 0) {
                        return false;
                    }
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    if (AbstractC1712k0.f6004c.m3489g(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    if (AbstractC1712k0.f6004c.m3489g(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    if (AbstractC1712k0.f6004c.m3488f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    if (AbstractC1712k0.f6004c.m3489g(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (AbstractC1712k0.f6004c.m3488f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    return AbstractC1712k0.f6004c.mo3464c(j5, obj);
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    Object objM3490h = AbstractC1712k0.f6004c.m3490h(j5, obj);
                    if (objM3490h instanceof String) {
                        return !((String) objM3490h).isEmpty();
                    }
                    if (objM3490h instanceof C1703g) {
                        return !C1703g.f5979k.equals(objM3490h);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (AbstractC1712k0.f6004c.m3490h(j5, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !C1703g.f5979k.equals(AbstractC1712k0.f6004c.m3490h(j5, obj));
                case 11:
                    if (AbstractC1712k0.f6004c.m3488f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (AbstractC1712k0.f6004c.m3488f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (AbstractC1712k0.f6004c.m3488f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (AbstractC1712k0.f6004c.m3489g(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (AbstractC1712k0.f6004c.m3488f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC1712k0.f6004c.m3489g(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC1712k0.f6004c.m3490h(j5, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i5 >>> 20)) & AbstractC1712k0.f6004c.m3488f(j4, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m3370o(Object obj, int i4, int i5, int i6, int i7) {
        if (i5 == 1048575) {
            return m3369n(i4, obj);
        }
        return (i6 & i7) != 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m3371q(int i4, int i5, Object obj) {
        return AbstractC1712k0.f6004c.m3488f((long) (this.f5917a[i5 + 2] & 1048575), obj) == i4;
    }

    /* JADX INFO: renamed from: r */
    public final void m3372r(Object obj, int i4, Object obj2, C1717n c1717n, C0792D c0792d) throws C1735y {
        long jM3354L = m3354L(i4) & 1048575;
        Object objM3490h = AbstractC1712k0.f6004c.m3490h(jM3354L, obj);
        C1675J c1675j = this.f5929m;
        if (objM3490h == null) {
            c1675j.getClass();
            objM3490h = C1674I.f5910j.m3333b();
            AbstractC1712k0.m3509o(jM3354L, obj, objM3490h);
        } else {
            c1675j.getClass();
            if (!((C1674I) objM3490h).f5911i) {
                C1674I c1674iM3333b = C1674I.f5910j.m3333b();
                C1675J.m3334a(c1674iM3333b, objM3490h);
                AbstractC1712k0.m3509o(jM3354L, obj, c1674iM3333b);
                objM3490h = c1674iM3333b;
            }
        }
        c1675j.getClass();
        C1674I c1674i = (C1674I) objM3490h;
        C1672G c1672g = ((C1673H) obj2).f5908a;
        c0792d.m1599y(2);
        AbstractC1709j abstractC1709j = (AbstractC1709j) c0792d.f3178d;
        int iMo3443e = abstractC1709j.mo3443e(abstractC1709j.mo3460v());
        Object obj3 = c1672g.f5907c;
        Object objM1585k = "";
        Object objM1585k2 = obj3;
        while (true) {
            try {
                int iM1575a = c0792d.m1575a();
                if (iM1575a == Integer.MAX_VALUE || abstractC1709j.mo3441c()) {
                    break;
                }
                if (iM1575a == 1) {
                    objM1585k = c0792d.m1585k(c1672g.f5905a, null, null);
                } else if (iM1575a != 2) {
                    try {
                        if (!c0792d.m1600z()) {
                            throw new C1736z("Unable to parse map entry.");
                        }
                    } catch (C1735y unused) {
                        if (!c0792d.m1600z()) {
                            throw new C1736z("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM1585k2 = c0792d.m1585k(c1672g.f5906b, obj3.getClass(), c1717n);
                }
            } catch (Throwable th) {
                abstractC1709j.mo3442d(iMo3443e);
                throw th;
            }
        }
        c1674i.put(objM1585k, objM1585k2);
        abstractC1709j.mo3442d(iMo3443e);
    }

    /* JADX INFO: renamed from: s */
    public final void m3373s(Object obj, int i4, Object obj2) {
        if (m3369n(i4, obj2)) {
            long jM3354L = m3354L(i4) & 1048575;
            Unsafe unsafe = f5916o;
            Object object = unsafe.getObject(obj2, jM3354L);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f5917a[i4] + " is present but null: " + obj2);
            }
            InterfaceC1688X interfaceC1688XM3368m = m3368m(i4);
            if (!m3369n(i4, obj)) {
                if (m3340p(object)) {
                    AbstractC1732v abstractC1732vMo3363h = interfaceC1688XM3368m.mo3363h();
                    interfaceC1688XM3368m.mo3356a(abstractC1732vMo3363h, object);
                    unsafe.putObject(obj, jM3354L, abstractC1732vMo3363h);
                } else {
                    unsafe.putObject(obj, jM3354L, object);
                }
                m3350G(i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM3354L);
            if (!m3340p(object2)) {
                AbstractC1732v abstractC1732vMo3363h2 = interfaceC1688XM3368m.mo3363h();
                interfaceC1688XM3368m.mo3356a(abstractC1732vMo3363h2, object2);
                unsafe.putObject(obj, jM3354L, abstractC1732vMo3363h2);
                object2 = abstractC1732vMo3363h2;
            }
            interfaceC1688XM3368m.mo3356a(object2, object);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m3374t(Object obj, int i4, Object obj2) {
        int[] iArr = this.f5917a;
        int i5 = iArr[i4];
        if (m3371q(i5, i4, obj2)) {
            long jM3354L = m3354L(i4) & 1048575;
            Unsafe unsafe = f5916o;
            Object object = unsafe.getObject(obj2, jM3354L);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i4] + " is present but null: " + obj2);
            }
            InterfaceC1688X interfaceC1688XM3368m = m3368m(i4);
            if (!m3371q(i5, i4, obj)) {
                if (m3340p(object)) {
                    AbstractC1732v abstractC1732vMo3363h = interfaceC1688XM3368m.mo3363h();
                    interfaceC1688XM3368m.mo3356a(abstractC1732vMo3363h, object);
                    unsafe.putObject(obj, jM3354L, abstractC1732vMo3363h);
                } else {
                    unsafe.putObject(obj, jM3354L, object);
                }
                m3351H(i5, i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM3354L);
            if (!m3340p(object2)) {
                AbstractC1732v abstractC1732vMo3363h2 = interfaceC1688XM3368m.mo3363h();
                interfaceC1688XM3368m.mo3356a(abstractC1732vMo3363h2, object2);
                unsafe.putObject(obj, jM3354L, abstractC1732vMo3363h2);
                object2 = abstractC1732vMo3363h2;
            }
            interfaceC1688XM3368m.mo3356a(object2, object);
        }
    }

    /* JADX INFO: renamed from: u */
    public final Object m3375u(int i4, Object obj) {
        InterfaceC1688X interfaceC1688XM3368m = m3368m(i4);
        long jM3354L = m3354L(i4) & 1048575;
        if (!m3369n(i4, obj)) {
            return interfaceC1688XM3368m.mo3363h();
        }
        Object object = f5916o.getObject(obj, jM3354L);
        if (m3340p(object)) {
            return object;
        }
        AbstractC1732v abstractC1732vMo3363h = interfaceC1688XM3368m.mo3363h();
        if (object != null) {
            interfaceC1688XM3368m.mo3356a(abstractC1732vMo3363h, object);
        }
        return abstractC1732vMo3363h;
    }

    /* JADX INFO: renamed from: v */
    public final Object m3376v(int i4, int i5, Object obj) {
        InterfaceC1688X interfaceC1688XM3368m = m3368m(i5);
        if (!m3371q(i4, i5, obj)) {
            return interfaceC1688XM3368m.mo3363h();
        }
        Object object = f5916o.getObject(obj, m3354L(i5) & 1048575);
        if (m3340p(object)) {
            return object;
        }
        AbstractC1732v abstractC1732vMo3363h = interfaceC1688XM3368m.mo3363h();
        if (object != null) {
            interfaceC1688XM3368m.mo3356a(abstractC1732vMo3363h, object);
        }
        return abstractC1732vMo3363h;
    }
}
