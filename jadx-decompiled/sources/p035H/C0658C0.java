package p035H;

import android.os.Trace;
import java.util.List;
import java.util.Set;
import p044J.C0902d;
import p079R.AbstractC1298p;
import p079R.C1285c;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p176o.C2585D;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: H.C0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0658C0 extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0662E0 f2729j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2585D f2730k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C2585D f2731l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ List f2732m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ List f2733n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2585D f2734o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ List f2735p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C2585D f2736q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Set f2737r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0658C0(C0662E0 c0662e0, C2585D c2585d, C2585D c2585d2, List list, List list2, C2585D c2585d3, List list3, C2585D c2585d4, Set set) {
        super(1);
        this.f2729j = c0662e0;
        this.f2730k = c2585d;
        this.f2731l = c2585d2;
        this.f2732m = list;
        this.f2733n = list2;
        this.f2734o = c2585d3;
        this.f2735p = list3;
        this.f2736q = c2585d4;
        this.f2737r = set;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016a  */
    /* JADX WARN: Code duplicated, block: B:105:0x017b A[Catch: all -> 0x0197, Exception -> 0x0199, TryCatch #9 {Exception -> 0x0199, blocks: (B:100:0x0161, B:103:0x016b, B:105:0x017b, B:107:0x0185, B:109:0x018b), top: B:221:0x0161, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0185 A[Catch: all -> 0x0197, Exception -> 0x0199, TryCatch #9 {Exception -> 0x0199, blocks: (B:100:0x0161, B:103:0x016b, B:105:0x017b, B:107:0x0185, B:109:0x018b), top: B:221:0x0161, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x018b A[Catch: all -> 0x0197, Exception -> 0x0199, TRY_LEAVE, TryCatch #9 {Exception -> 0x0199, blocks: (B:100:0x0161, B:103:0x016b, B:105:0x017b, B:107:0x0185, B:109:0x018b), top: B:221:0x0161, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ad A[LOOP:2: B:103:0x016b->B:121:0x01ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x01c8 A[Catch: all -> 0x00d2, TryCatch #6 {all -> 0x00d2, blocks: (B:29:0x0065, B:30:0x006a, B:40:0x0088, B:41:0x0089, B:42:0x008f, B:44:0x0096, B:47:0x009e, B:60:0x00ce, B:69:0x00e7, B:91:0x0147, B:98:0x015b, B:122:0x01b5, B:128:0x01c8, B:129:0x01ca, B:131:0x01ce, B:132:0x01cf, B:134:0x01e2, B:135:0x01e3, B:126:0x01c4, B:127:0x01c7, B:125:0x01bf, B:95:0x0155, B:96:0x0158, B:94:0x0151, B:67:0x00e3, B:68:0x00e6, B:65:0x00db, B:147:0x0208, B:149:0x0211, B:175:0x027a, B:177:0x0280, B:178:0x0283, B:180:0x0289, B:181:0x0294, B:183:0x029a, B:184:0x02a7, B:189:0x02b2, B:151:0x0219, B:152:0x021b, B:174:0x0279, B:190:0x02ba, B:191:0x02bb, B:197:0x02ca, B:198:0x02cd, B:193:0x02c2, B:199:0x02ce, B:200:0x02cf, B:31:0x006b, B:33:0x0071, B:34:0x0074, B:39:0x0083, B:130:0x01cb, B:72:0x00f8, B:75:0x0109, B:77:0x0117, B:79:0x0121, B:81:0x0127, B:136:0x01e4, B:138:0x01eb, B:140:0x01f7, B:145:0x0202, B:93:0x014b, B:100:0x0161, B:103:0x016b, B:105:0x017b, B:107:0x0185, B:109:0x018b, B:124:0x01b9, B:49:0x00a4, B:51:0x00ab, B:56:0x00bb, B:58:0x00c2, B:64:0x00d5, B:192:0x02bc, B:153:0x021c, B:155:0x0227, B:157:0x0233, B:159:0x0239, B:162:0x0240, B:163:0x0243, B:165:0x024b, B:167:0x0257, B:169:0x025d, B:172:0x026d, B:171:0x0265, B:173:0x0270), top: B:217:0x0065, inners: #0, #1, #2, #4, #5, #7, #9, #10, #11, #12, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:208:0x01cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x01b5 A[EDGE_INSN: B:237:0x01b5->B:122:0x01b5 BREAK  A[LOOP:2: B:103:0x016b->B:121:0x01ad], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x01b5 A[EDGE_INSN: B:238:0x01b5->B:122:0x01b5 BREAK  A[LOOP:2: B:103:0x016b->B:121:0x01ad], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0147 A[EDGE_INSN: B:242:0x0147->B:91:0x0147 BREAK  A[LOOP:4: B:75:0x0109->B:90:0x0140], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0147 A[EDGE_INSN: B:243:0x0147->B:91:0x0147 BREAK  A[LOOP:4: B:75:0x0109->B:90:0x0140], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0106  */
    /* JADX WARN: Code duplicated, block: B:77:0x0117 A[Catch: all -> 0x0133, Exception -> 0x0135, TryCatch #4 {Exception -> 0x0135, blocks: (B:72:0x00f8, B:75:0x0109, B:77:0x0117, B:79:0x0121, B:81:0x0127), top: B:213:0x00f8, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0121 A[Catch: all -> 0x0133, Exception -> 0x0135, TryCatch #4 {Exception -> 0x0135, blocks: (B:72:0x00f8, B:75:0x0109, B:77:0x0117, B:79:0x0121, B:81:0x0127), top: B:213:0x00f8, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0127 A[Catch: all -> 0x0133, Exception -> 0x0135, TRY_LEAVE, TryCatch #4 {Exception -> 0x0135, blocks: (B:72:0x00f8, B:75:0x0109, B:77:0x0117, B:79:0x0121, B:81:0x0127), top: B:213:0x00f8, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0140 A[LOOP:4: B:75:0x0109->B:90:0x0140, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x0159  */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        boolean zM1280u;
        int i4;
        Object[] objArr;
        long[] jArr;
        long j4;
        int length;
        int i5;
        long j5;
        Object[] objArr2;
        int i6;
        int i7;
        Object[] objArr3;
        long[] jArr2;
        int length2;
        int i8;
        long j6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z4;
        long jLongValue = ((Number) obj).longValue();
        C0662E0 c0662e0 = this.f2729j;
        synchronized (c0662e0.f2755b) {
            zM1280u = c0662e0.m1280u();
        }
        if (zM1280u) {
            C0662E0 c0662e1 = this.f2729j;
            Trace.beginSection("Recomposer:animation");
            try {
                c0662e1.f2754a.m1407d(jLongValue);
                synchronized (AbstractC1298p.f4705b) {
                    C2585D c2585d = ((C1285c) AbstractC1298p.f4712i.get()).f4666h;
                    if (c2585d != null) {
                        z4 = c2585d.m4992h();
                    }
                }
                if (z4) {
                    AbstractC1298p.m2302a();
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        C0662E0 c0662e2 = this.f2729j;
        C2585D c2585d2 = this.f2730k;
        C2585D c2585d3 = this.f2731l;
        List list = this.f2732m;
        List list2 = this.f2733n;
        C2585D c2585d4 = this.f2734o;
        List list3 = this.f2735p;
        C2585D c2585d5 = this.f2736q;
        Set set = this.f2737r;
        Trace.beginSection("Recomposer:recompose");
        try {
            C0662E0.m1264q(c0662e2);
            synchronized (c0662e2.f2755b) {
                try {
                    C0902d c0902d = c0662e2.f2761h;
                    int i14 = c0902d.f3519k;
                    if (i14 > 0) {
                        Object[] objArr4 = c0902d.f3517i;
                        int i15 = 0;
                        do {
                            list.add((C0753w) objArr4[i15]);
                            i15++;
                        } while (i15 < i14);
                    }
                    c0662e2.f2761h.m1680h();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c2585d2.m4986b();
            c2585d3.m4986b();
            while (true) {
                if (list.isEmpty() && list2.isEmpty()) {
                    break;
                }
                try {
                    try {
                        int size = list.size();
                        for (int i16 = 0; i16 < size; i16++) {
                            C0753w c0753w = (C0753w) list.get(i16);
                            C0753w c0753wM1263p = C0662E0.m1263p(c0662e2, c0753w, c2585d2);
                            if (c0753wM1263p != null) {
                                list3.add(c0753wM1263p);
                            }
                            c2585d3.m4985a(c0753w);
                        }
                        list.clear();
                        if (c2585d2.m4992h() || c0662e2.f2761h.m1685m()) {
                            synchronized (c0662e2.f2755b) {
                                try {
                                    List listM1282w = c0662e2.m1282w();
                                    int size2 = listM1282w.size();
                                    for (int i17 = 0; i17 < size2; i17++) {
                                        C0753w c0753w2 = (C0753w) listM1282w.get(i17);
                                        if (!c2585d3.m4987c(c0753w2) && c0753w2.m1523s(set)) {
                                            list.add(c0753w2);
                                        }
                                    }
                                    C0902d c0902d2 = c0662e2.f2761h;
                                    int i18 = c0902d2.f3519k;
                                    int i19 = 0;
                                    for (int i20 = 0; i20 < i18; i20++) {
                                        C0753w c0753w3 = (C0753w) c0902d2.f3517i[i20];
                                        if (!c2585d3.m4987c(c0753w3) && !list.contains(c0753w3)) {
                                            list.add(c0753w3);
                                            i19++;
                                        } else if (i19 > 0) {
                                            Object[] objArr5 = c0902d2.f3517i;
                                            objArr5[i20 - i19] = objArr5[i20];
                                        }
                                    }
                                    int i21 = i18 - i19;
                                    AbstractC2348k.m4537s0(c0902d2.f3517i, i21, i18);
                                    c0902d2.f3519k = i21;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        }
                        if (list.isEmpty()) {
                            try {
                                C0660D0.m1262q(list2, c0662e2);
                                while (!list2.isEmpty()) {
                                    List listM1283y = c0662e2.m1283y(list2, c2585d2);
                                    c2585d4.getClass();
                                    for (Object obj2 : listM1283y) {
                                        c2585d4.f8878b[c2585d4.m4988d(obj2)] = obj2;
                                    }
                                    C0660D0.m1262q(list2, c0662e2);
                                }
                            } catch (Exception e2) {
                                c0662e2.m1284z(e2, null);
                                C0660D0.m1261p(c0662e2, list, list2, list3, c2585d4, c2585d5, c2585d2, c2585d3);
                            }
                        }
                    } catch (Exception e4) {
                        c0662e2.m1284z(e4, null);
                        C0660D0.m1261p(c0662e2, list, list2, list3, c2585d4, c2585d5, c2585d2, c2585d3);
                        list.clear();
                    }
                } catch (Throwable th4) {
                    list.clear();
                    throw th4;
                }
                Trace.endSection();
                return C2246m.f7694a;
            }
            if (list3.isEmpty()) {
                i4 = 8;
                if (c2585d4.m4992h()) {
                    c2585d5.m4993i(c2585d4);
                    objArr = c2585d4.f8878b;
                    jArr = c2585d4.f8877a;
                    j4 = 128;
                    length = jArr.length - 2;
                    if (length >= 0) {
                        i5 = 0;
                        while (true) {
                            j5 = jArr[i5];
                            objArr2 = objArr;
                            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                if (i5 != length) {
                                    break;
                                    break;
                                }
                                i5++;
                                objArr = objArr2;
                            } else {
                                i6 = 8 - ((~(i5 - length)) >>> 31);
                                for (i7 = 0; i7 < i6; i7++) {
                                    if ((j5 & 255) < 128) {
                                        ((C0753w) objArr2[(i5 << 3) + i7]).m1510f();
                                    }
                                    j5 >>= 8;
                                }
                                if (i6 == 8) {
                                    break;
                                    break;
                                }
                                if (i5 != length) {
                                    break;
                                    break;
                                }
                                i5++;
                                objArr = objArr2;
                            }
                        }
                    }
                    c2585d4.m4986b();
                } else {
                    j4 = 128;
                }
                if (c2585d5.m4992h()) {
                    objArr3 = c2585d5.f8878b;
                    jArr2 = c2585d5.f8877a;
                    length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        i8 = 0;
                        while (true) {
                            j6 = jArr2[i8];
                            i9 = i4;
                            i10 = length2;
                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                i12 = 8 - ((~(i8 - i10)) >>> 31);
                                for (i13 = 0; i13 < i12; i13++) {
                                    if ((j6 & 255) < j4) {
                                        ((C0753w) objArr3[(i8 << 3) + i13]).m1511g();
                                    }
                                    j6 >>= i9;
                                }
                                i11 = i9;
                                if (i12 == i11) {
                                    break;
                                    break;
                                }
                            } else {
                                i11 = i9;
                            }
                            if (i8 != i10) {
                                break;
                                break;
                            }
                            i8++;
                            int i22 = i11;
                            length2 = i10;
                            i4 = i22;
                        }
                    }
                    c2585d5.m4986b();
                    synchronized (c0662e2.f2755b) {
                        c0662e2.m1279t();
                        AbstractC1298p.m2312k().mo2276m();
                        c2585d3.m4986b();
                        c2585d2.m4986b();
                        c0662e2.f2767n = null;
                    }
                } else {
                    synchronized (c0662e2.f2755b) {
                        c0662e2.m1279t();
                        AbstractC1298p.m2312k().mo2276m();
                        c2585d3.m4986b();
                        c2585d2.m4986b();
                        c0662e2.f2767n = null;
                    }
                }
            } else {
                try {
                    try {
                        int size3 = list3.size();
                        for (int i23 = 0; i23 < size3; i23++) {
                            c2585d5.m4985a((C0753w) list3.get(i23));
                        }
                        int size4 = list3.size();
                        for (int i24 = 0; i24 < size4; i24++) {
                            ((C0753w) list3.get(i24)).m1508d();
                        }
                        list3.clear();
                        i4 = 8;
                        if (c2585d4.m4992h()) {
                            try {
                                try {
                                    c2585d5.m4993i(c2585d4);
                                    objArr = c2585d4.f8878b;
                                    jArr = c2585d4.f8877a;
                                    j4 = 128;
                                    length = jArr.length - 2;
                                    if (length >= 0) {
                                        i5 = 0;
                                        while (true) {
                                            j5 = jArr[i5];
                                            objArr2 = objArr;
                                            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                if (i5 != length) {
                                                    break;
                                                    break;
                                                }
                                                i5++;
                                                objArr = objArr2;
                                            } else {
                                                i6 = 8 - ((~(i5 - length)) >>> 31);
                                                while (i7 < i6) {
                                                    if ((j5 & 255) < 128) {
                                                        ((C0753w) objArr2[(i5 << 3) + i7]).m1510f();
                                                    }
                                                    j5 >>= 8;
                                                }
                                                if (i6 == 8) {
                                                    break;
                                                }
                                                if (i5 != length) {
                                                    break;
                                                }
                                                i5++;
                                                objArr = objArr2;
                                            }
                                        }
                                    }
                                    c2585d4.m4986b();
                                } catch (Exception e5) {
                                    c0662e2.m1284z(e5, null);
                                    C0660D0.m1261p(c0662e2, list, list2, list3, c2585d4, c2585d5, c2585d2, c2585d3);
                                    c2585d4.m4986b();
                                }
                            } catch (Throwable th5) {
                                c2585d4.m4986b();
                                throw th5;
                            }
                        } else {
                            j4 = 128;
                        }
                        if (c2585d5.m4992h()) {
                            try {
                                try {
                                    objArr3 = c2585d5.f8878b;
                                    jArr2 = c2585d5.f8877a;
                                    length2 = jArr2.length - 2;
                                    if (length2 >= 0) {
                                        i8 = 0;
                                        while (true) {
                                            j6 = jArr2[i8];
                                            i9 = i4;
                                            i10 = length2;
                                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                i12 = 8 - ((~(i8 - i10)) >>> 31);
                                                while (i13 < i12) {
                                                    if ((j6 & 255) < j4) {
                                                        ((C0753w) objArr3[(i8 << 3) + i13]).m1511g();
                                                    }
                                                    j6 >>= i9;
                                                }
                                                i11 = i9;
                                                if (i12 == i11) {
                                                    break;
                                                }
                                            } else {
                                                i11 = i9;
                                            }
                                            if (i8 != i10) {
                                                break;
                                            }
                                            i8++;
                                            int i25 = i11;
                                            length2 = i10;
                                            i4 = i25;
                                        }
                                    }
                                    c2585d5.m4986b();
                                    synchronized (c0662e2.f2755b) {
                                        c0662e2.m1279t();
                                    }
                                    AbstractC1298p.m2312k().mo2276m();
                                    c2585d3.m4986b();
                                    c2585d2.m4986b();
                                    c0662e2.f2767n = null;
                                } catch (Exception e6) {
                                    c0662e2.m1284z(e6, null);
                                    C0660D0.m1261p(c0662e2, list, list2, list3, c2585d4, c2585d5, c2585d2, c2585d3);
                                    c2585d5.m4986b();
                                }
                            } catch (Throwable th6) {
                                c2585d5.m4986b();
                                throw th6;
                            }
                        } else {
                            synchronized (c0662e2.f2755b) {
                                c0662e2.m1279t();
                                AbstractC1298p.m2312k().mo2276m();
                                c2585d3.m4986b();
                                c2585d2.m4986b();
                                c0662e2.f2767n = null;
                            }
                        }
                    } catch (Exception e7) {
                        c0662e2.m1284z(e7, null);
                        C0660D0.m1261p(c0662e2, list, list2, list3, c2585d4, c2585d5, c2585d2, c2585d3);
                        list3.clear();
                    }
                } catch (Throwable th7) {
                    list3.clear();
                    throw th7;
                }
            }
            Trace.endSection();
            return C2246m.f7694a;
        } catch (Throwable th8) {
            Trace.endSection();
            throw th8;
        }
    }
}
