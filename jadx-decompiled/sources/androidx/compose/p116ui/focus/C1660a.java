package androidx.compose.p116ui.focus;

import android.view.KeyEvent;
import java.util.ArrayList;
import p002A1.C0017c;
import p029F3.C0577Z;
import p035H.C0751v;
import p044J.C0902d;
import p045J0.EnumC0914j;
import p075Q.C1251h;
import p087T.AbstractC1363k;
import p087T.InterfaceC1364l;
import p103Y.AbstractC1461c;
import p103Y.C1459a;
import p103Y.C1462d;
import p103Y.C1463e;
import p103Y.C1464f;
import p103Y.C1468j;
import p103Y.C1469k;
import p103Y.C1472n;
import p103Y.C1475q;
import p103Y.C1476r;
import p103Y.InterfaceC1465g;
import p103Y.InterfaceC1473o;
import p107Z.C1507d;
import p149i0.InterfaceC2160c;
import p156j3.AbstractC2350m;
import p176o.AbstractC2588G;
import p176o.C2613v;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2751P;
import p186q0.AbstractC2779j;
import p186q0.C2736A;
import p186q0.C2788n0;
import p190r.AbstractC2864i;
import p191r0.C2966n;
import p191r0.C2968o;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: androidx.compose.ui.focus.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1660a implements InterfaceC1465g {

    /* JADX INFO: renamed from: a */
    public final C2966n f5812a;

    /* JADX INFO: renamed from: b */
    public final C1462d f5813b;

    /* JADX INFO: renamed from: c */
    public final C2968o f5814c;

    /* JADX INFO: renamed from: e */
    public final C1463e f5816e;

    /* JADX INFO: renamed from: h */
    public C2613v f5819h;

    /* JADX INFO: renamed from: d */
    public final C1475q f5815d = new C1475q();

    /* JADX INFO: renamed from: f */
    public final C1476r f5817f = new C1476r(0);

    /* JADX INFO: renamed from: g */
    public final InterfaceC1364l f5818g = new FocusPropertiesElement(new C1469k()).mo2415d(new AbstractC2751P() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        @Override // p186q0.AbstractC2751P
        /* JADX INFO: renamed from: e */
        public final AbstractC1363k mo3268e() {
            return this.f5810a.f5815d;
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // p186q0.AbstractC2751P
        /* JADX INFO: renamed from: f */
        public final /* bridge */ /* synthetic */ void mo3269f(AbstractC1363k abstractC1363k) {
        }

        public final int hashCode() {
            return this.f5810a.f5815d.hashCode();
        }
    });

    public C1660a(C0577Z c0577z, C2966n c2966n, C1462d c1462d, C2968o c2968o) {
        this.f5812a = c2966n;
        this.f5813b = c1462d;
        this.f5814c = c2968o;
        this.f5816e = new C1463e(c0577z, new C1462d(0, this, C1660a.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 0, 1));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3294a(int i4, boolean z4, boolean z5) {
        int iM5506d;
        C1476r c1476r = this.f5817f;
        C1464f c1464f = C1464f.f5122l;
        try {
            if (c1476r.f5151a) {
                C1476r.m2605a(c1476r);
            }
            c1476r.f5151a = true;
            ((C0902d) c1476r.f5153c).m1675c(c1464f);
            C1475q c1475q = this.f5815d;
            boolean zM2570e = (z4 || !((iM5506d = AbstractC2864i.m5506d(AbstractC1461c.m2586u(c1475q))) == 1 || iM5506d == 2 || iM5506d == 3)) ? AbstractC1461c.m2570e(c1475q, z4) : false;
            C1476r.m2606b(c1476r);
            if (zM2570e && z5) {
                this.f5813b.mo135a();
            }
            return zM2570e;
        } catch (Throwable th) {
            C1476r.m2606b(c1476r);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x038e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0390  */
    /* JADX WARN: Code duplicated, block: B:109:0x0396  */
    /* JADX WARN: Code duplicated, block: B:111:0x039c  */
    /* JADX WARN: Code duplicated, block: B:113:0x03a8 A[ADDED_TO_REGION, LOOP:14: B:113:0x03a8->B:142:0x03f7, LOOP_START, PHI: r7
      0x03a8: PHI (r7v34 T.k) = (r7v28 T.k), (r7v35 T.k) binds: [B:112:0x03a6, B:142:0x03f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:116:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:118:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:121:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:152:0x0410  */
    /* JADX WARN: Code duplicated, block: B:153:0x0416  */
    /* JADX WARN: Code duplicated, block: B:155:0x041c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0422  */
    /* JADX WARN: Code duplicated, block: B:159:0x042a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0436 A[ADDED_TO_REGION, LOOP:18: B:161:0x0436->B:190:0x0485, LOOP_START, PHI: r3
      0x0436: PHI (r3v12 T.k) = (r3v6 T.k), (r3v13 T.k) binds: [B:160:0x0434, B:190:0x0485] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:162:0x0438  */
    /* JADX WARN: Code duplicated, block: B:164:0x043e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0442  */
    /* JADX WARN: Code duplicated, block: B:169:0x0447  */
    /* JADX WARN: Code duplicated, block: B:171:0x044d  */
    /* JADX WARN: Code duplicated, block: B:193:0x048e  */
    /* JADX WARN: Code duplicated, block: B:200:0x049e  */
    /* JADX WARN: Code duplicated, block: B:201:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:326:0x0623  */
    /* JADX WARN: Code duplicated, block: B:390:0x040b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x040c A[EDGE_INSN: B:391:0x040c->B:150:0x040c BREAK  A[LOOP:13: B:110:0x039a->B:393:0x039a, LOOP_LABEL: LOOP:13: B:110:0x039a->B:393:0x039a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x03f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x0497 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x0499 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x049a A[EDGE_INSN: B:412:0x049a->B:198:0x049a BREAK  A[LOOP:17: B:158:0x0428->B:414:0x0428, LOOP_LABEL: LOOP:17: B:158:0x0428->B:414:0x0428], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x0485 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:0x0480 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r2v15, types: [T.k] */
    /* JADX WARN: Type inference failed for: r2v16, types: [T.k] */
    /* JADX WARN: Type inference failed for: r2v20, types: [T.k] */
    /* JADX WARN: Type inference failed for: r2v21, types: [T.k] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [T.k] */
    /* JADX WARN: Type inference failed for: r2v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35, types: [T.k] */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [J.d] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [J.d] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [J.d] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37, types: [J.d] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r7v121 */
    /* JADX WARN: Type inference failed for: r7v122 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [T.k] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21, types: [T.k] */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30, types: [T.k] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32, types: [T.k] */
    /* JADX WARN: Type inference failed for: r8v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v66 */
    /* JADX WARN: Type inference failed for: r8v67 */
    /* JADX WARN: Type inference failed for: r8v68 */
    /* JADX WARN: Type inference failed for: r8v69 */
    /* JADX WARN: Type inference failed for: r8v70 */
    /* JADX WARN: Type inference failed for: r8v71 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [J.d] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24, types: [J.d] */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX INFO: renamed from: b */
    public final boolean m3295b(KeyEvent keyEvent, InterfaceC3202a interfaceC3202a) {
        int i4;
        AbstractC1363k abstractC1363k;
        AbstractC1363k abstractC1363k2;
        C2736A c2736aM5296t;
        ?? M5282f;
        Object obj;
        AbstractC1363k abstractC1363k3;
        C0751v c0751v;
        ?? c0902d;
        AbstractC1363k abstractC1363k4;
        C2736A c2736aM5296t2;
        ?? M5282f2;
        Object obj2;
        C0751v c0751v2;
        ?? c0902d2;
        int size;
        C0751v c0751v3;
        long j4;
        int iNumberOfTrailingZeros;
        long[] jArr;
        if (this.f5816e.m2592a()) {
            throw new IllegalStateException("Dispatching key event while focus system is invalidated.");
        }
        long jM6042f = AbstractC3457a.m6042f(keyEvent.getKeyCode());
        int iM5210y = AbstractC2686a.m5210y(keyEvent);
        int i5 = 1;
        int i6 = -862048943;
        if (iM5210y != 2) {
            if (iM5210y == 1) {
                C2613v c2613v = this.f5819h;
                if (c2613v != null && c2613v.m5058a(jM6042f)) {
                    C2613v c2613v2 = this.f5819h;
                    if (c2613v2 != null) {
                        int iHashCode = Long.hashCode(jM6042f) * (-862048943);
                        int i7 = iHashCode ^ (iHashCode << 16);
                        int i8 = i7 & 127;
                        int i9 = c2613v2.f8957c;
                        int i10 = (i7 >>> 7) & i9;
                        int i11 = 0;
                        loop23: while (true) {
                            long[] jArr2 = c2613v2.f8955a;
                            int i12 = i10 >> 3;
                            int i13 = (i10 & 7) << 3;
                            long j5 = ((jArr2[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr2[i12] >>> i13);
                            long j6 = (((long) i8) * 72340172838076673L) ^ j5;
                            for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                                int iNumberOfTrailingZeros2 = ((Long.numberOfTrailingZeros(j7) >> 3) + i10) & i9;
                                if (c2613v2.f8956b[iNumberOfTrailingZeros2] == jM6042f) {
                                    i4 = iNumberOfTrailingZeros2;
                                    break loop23;
                                }
                            }
                            if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                                i4 = -1;
                                break;
                            }
                            i11 += 8;
                            i10 = (i10 + i11) & i9;
                        }
                        if (i4 >= 0) {
                            c2613v2.f8958d--;
                            long[] jArr3 = c2613v2.f8955a;
                            int i14 = c2613v2.f8957c;
                            int i15 = i4 >> 3;
                            int i16 = (i4 & 7) << 3;
                            long j8 = (254 << i16) | (jArr3[i15] & (~(255 << i16)));
                            jArr3[i15] = j8;
                            jArr3[(((i4 - 7) & i14) + (i14 & 7)) >> 3] = j8;
                        }
                    }
                }
            }
            return false;
        }
        C2613v c2613v3 = this.f5819h;
        if (c2613v3 == null) {
            c2613v3 = new C2613v(3);
            this.f5819h = c2613v3;
        }
        C2613v c2613v4 = c2613v3;
        int iHashCode2 = Long.hashCode(jM6042f) * (-862048943);
        int i17 = iHashCode2 ^ (iHashCode2 << 16);
        int i18 = i17 >>> 7;
        int i19 = i17 & 127;
        int i20 = c2613v4.f8957c;
        int i21 = i18 & i20;
        int i22 = 0;
        loop0: while (true) {
            long[] jArr4 = c2613v4.f8955a;
            int i23 = i21 >> 3;
            int i24 = i6;
            int i25 = (i21 & 7) << 3;
            long j9 = (jArr4[i23] >>> i25) | ((jArr4[i23 + 1] << (64 - i25)) & ((-i25) >> 63));
            long j10 = i19;
            long j11 = j9 ^ (j10 * 72340172838076673L);
            long j12 = (j11 - 72340172838076673L) & (~j11) & (-9187201950435737472L);
            while (j12 != 0) {
                iNumberOfTrailingZeros = (i21 + (Long.numberOfTrailingZeros(j12) >> 3)) & i20;
                int i26 = i5;
                if (c2613v4.f8956b[iNumberOfTrailingZeros] == jM6042f) {
                    break loop0;
                }
                j12 &= j12 - 1;
                i5 = i26;
            }
            int i27 = i5;
            if ((((~j9) << 6) & j9 & (-9187201950435737472L)) != 0) {
                int iM5059b = c2613v4.m5059b(i18);
                long j13 = 128;
                if (c2613v4.f8959e != 0 || ((c2613v4.f8955a[iM5059b >> 3] >> ((iM5059b & 7) << 3)) & 255) == 254) {
                    j4 = 128;
                } else {
                    int i28 = c2613v4.f8957c;
                    if (i28 <= 8 || Long.compareUnsigned(((long) c2613v4.f8958d) * 32, ((long) i28) * 25) > 0) {
                        j4 = 128;
                        int iM4999d = AbstractC2588G.m4999d(c2613v4.f8957c);
                        long[] jArr5 = c2613v4.f8955a;
                        long[] jArr6 = c2613v4.f8956b;
                        int i29 = c2613v4.f8957c;
                        c2613v4.m5060c(iM4999d);
                        long[] jArr7 = c2613v4.f8955a;
                        long[] jArr8 = c2613v4.f8956b;
                        int i30 = c2613v4.f8957c;
                        int i31 = 0;
                        while (i31 < i29) {
                            if (((jArr5[i31 >> 3] >> ((i31 & 7) << 3)) & 255) < 128) {
                                long j14 = jArr6[i31];
                                int iHashCode3 = Long.hashCode(j14) * i24;
                                int i32 = iHashCode3 ^ (iHashCode3 << 16);
                                jArr = jArr7;
                                int iM5059b2 = c2613v4.m5059b(i32 >>> 7);
                                long j15 = i32 & 127;
                                int i33 = iM5059b2 >> 3;
                                int i34 = (iM5059b2 & 7) << 3;
                                long j16 = (jArr[i33] & (~(255 << i34))) | (j15 << i34);
                                jArr[i33] = j16;
                                jArr[(((iM5059b2 - 7) & i30) + (i30 & 7)) >> 3] = j16;
                                jArr8[iM5059b2] = j14;
                            } else {
                                jArr = jArr7;
                            }
                            i31++;
                            jArr7 = jArr;
                            jArr5 = jArr5;
                            jArr6 = jArr6;
                        }
                    } else {
                        long[] jArr9 = c2613v4.f8955a;
                        int i35 = c2613v4.f8957c;
                        long[] jArr10 = c2613v4.f8956b;
                        AbstractC2588G.m4996a(jArr9, i35);
                        int i36 = 0;
                        int iM4997b = -1;
                        while (i36 != i35) {
                            int i37 = i36 >> 3;
                            int i38 = (i36 & 7) << 3;
                            long j17 = (jArr9[i37] >> i38) & 255;
                            if (j17 == j13) {
                                iM4997b = i36;
                                i36++;
                            } else if (j17 != 254) {
                                i36++;
                            } else {
                                int iHashCode4 = Long.hashCode(jArr10[i36]) * i24;
                                int i39 = iHashCode4 ^ (iHashCode4 << 16);
                                long j18 = j13;
                                int i40 = i39 >>> 7;
                                int iM5059b3 = c2613v4.m5059b(i40);
                                int i41 = i40 & i35;
                                if (((iM5059b3 - i41) & i35) / 8 == ((i36 - i41) & i35) / 8) {
                                    jArr9[i37] = (jArr9[i37] & (~(255 << i38))) | (((long) (i39 & 127)) << i38);
                                    jArr9[jArr9.length - 1] = (jArr9[0] & 72057594037927935L) | Long.MIN_VALUE;
                                } else {
                                    int i42 = iM5059b3 >> 3;
                                    long j19 = jArr9[i42];
                                    int i43 = (iM5059b3 & 7) << 3;
                                    if (((j19 >> i43) & 255) == j18) {
                                        jArr9[i42] = (j19 & (~(255 << i43))) | (((long) (i39 & 127)) << i43);
                                        jArr9[i37] = (jArr9[i37] & (~(255 << i38))) | (j18 << i38);
                                        jArr10[iM5059b3] = jArr10[i36];
                                        jArr10[i36] = 0;
                                        iM4997b = i36;
                                    } else {
                                        jArr9[i42] = (j19 & (~(255 << i43))) | (((long) (i39 & 127)) << i43);
                                        if (iM4997b == -1) {
                                            iM4997b = AbstractC2588G.m4997b(jArr9, i36 + 1, i35);
                                        }
                                        jArr10[iM4997b] = jArr10[iM5059b3];
                                        jArr10[iM5059b3] = jArr10[i36];
                                        jArr10[i36] = jArr10[iM4997b];
                                        i36--;
                                    }
                                    jArr9[jArr9.length - 1] = (jArr9[0] & 72057594037927935L) | Long.MIN_VALUE;
                                }
                                i36++;
                                j13 = j18;
                            }
                        }
                        j4 = j13;
                        c2613v4.f8959e = AbstractC2588G.m4998c(c2613v4.f8957c) - c2613v4.f8958d;
                    }
                    iM5059b = c2613v4.m5059b(i18);
                }
                iNumberOfTrailingZeros = iM5059b;
                c2613v4.f8958d++;
                int i44 = c2613v4.f8959e;
                long[] jArr11 = c2613v4.f8955a;
                int i45 = iNumberOfTrailingZeros >> 3;
                long j20 = jArr11[i45];
                int i46 = (iNumberOfTrailingZeros & 7) << 3;
                c2613v4.f8959e = i44 - (((j20 >> i46) & 255) == j4 ? i27 : 0);
                int i47 = c2613v4.f8957c;
                long j21 = (j20 & (~(255 << i46))) | (j10 << i46);
                jArr11[i45] = j21;
                jArr11[(((iNumberOfTrailingZeros - 7) & i47) + (i47 & 7)) >> 3] = j21;
                break;
            }
            i22 += 8;
            i21 = (i21 + i22) & i20;
            i6 = i24;
            i5 = i27;
        }
        c2613v4.f8956b[iNumberOfTrailingZeros] = jM6042f;
        C1475q c1475q = this.f5815d;
        C1475q c1475qM2572g = AbstractC1461c.m2572g(c1475q);
        if (c1475qM2572g != null) {
            AbstractC1363k abstractC1363k5 = c1475qM2572g.f4902i;
            if (!abstractC1363k5.f4914u) {
                AbstractC2350m.m4566D("visitLocalDescendants called on an unattached node");
                throw null;
            }
            if ((abstractC1363k5.f4905l & 9216) != 0) {
                abstractC1363k3 = null;
                for (AbstractC1363k abstractC1363k6 = abstractC1363k5.f4907n; abstractC1363k6 != null; abstractC1363k6 = abstractC1363k6.f4907n) {
                    int i48 = abstractC1363k6.f4904k;
                    if ((i48 & 9216) != 0) {
                        if ((i48 & 1024) != 0) {
                            break;
                        }
                        abstractC1363k3 = abstractC1363k6;
                    }
                }
            } else {
                abstractC1363k3 = null;
            }
            if (abstractC1363k3 == null) {
                if (c1475qM2572g != null) {
                    abstractC1363k4 = c1475qM2572g.f4902i;
                    if (abstractC1363k4.f4914u) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    c2736aM5296t2 = AbstractC2739D.m5296t(c1475qM2572g);
                    loop13: while (true) {
                        if (c2736aM5296t2 != null) {
                            M5282f2 = 0;
                            break;
                        }
                        if ((((AbstractC1363k) c2736aM5296t2.f9309C.f3046f).f4905l & 8192) != 0) {
                            while (abstractC1363k4 != null) {
                                if ((abstractC1363k4.f4904k & 8192) != 0) {
                                    c0902d2 = 0;
                                    M5282f2 = abstractC1363k4;
                                    while (M5282f2 != 0) {
                                        if (M5282f2 instanceof InterfaceC2160c) {
                                            break loop13;
                                        }
                                        if ((M5282f2.f4904k & 8192) == 0 && (M5282f2 instanceof AbstractC2779j)) {
                                            AbstractC1363k abstractC1363k7 = ((AbstractC2779j) M5282f2).f9542w;
                                            int i49 = 0;
                                            M5282f2 = M5282f2;
                                            c0902d2 = c0902d2;
                                            while (abstractC1363k7 != null) {
                                                if ((abstractC1363k7.f4904k & 8192) != 0) {
                                                    i49++;
                                                    c0902d2 = c0902d2;
                                                    if (i49 == 1) {
                                                        M5282f2 = abstractC1363k7;
                                                    } else {
                                                        if (c0902d2 == 0) {
                                                            c0902d2 = new C0902d(new AbstractC1363k[16]);
                                                        }
                                                        if (M5282f2 != 0) {
                                                            c0902d2.m1675c(M5282f2);
                                                            M5282f2 = 0;
                                                        }
                                                        c0902d2.m1675c(abstractC1363k7);
                                                    }
                                                }
                                                abstractC1363k7 = abstractC1363k7.f4907n;
                                                M5282f2 = M5282f2;
                                                c0902d2 = c0902d2;
                                            }
                                            if (i49 == 1) {
                                            }
                                        }
                                        M5282f2 = AbstractC2739D.m5282f(c0902d2);
                                    }
                                }
                                abstractC1363k4 = abstractC1363k4.f4906m;
                            }
                        }
                        c2736aM5296t2 = c2736aM5296t2.m5257q();
                        abstractC1363k4 = (c2736aM5296t2 != null || (c0751v2 = c2736aM5296t2.f9309C) == null) ? null : (C2788n0) c0751v2.f3045e;
                    }
                    obj2 = (InterfaceC2160c) M5282f2;
                    if (obj2 != null) {
                        abstractC1363k3 = ((AbstractC1363k) obj2).f4902i;
                    } else {
                        abstractC1363k = c1475q.f4902i;
                        if (abstractC1363k.f4914u) {
                            throw new IllegalStateException("visitAncestors called on an unattached node");
                        }
                        abstractC1363k2 = abstractC1363k.f4906m;
                        c2736aM5296t = AbstractC2739D.m5296t(c1475q);
                        loop17: while (true) {
                            if (c2736aM5296t != null) {
                                M5282f = 0;
                                break;
                            }
                            if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 8192) != 0) {
                                while (abstractC1363k2 != null) {
                                    if ((abstractC1363k2.f4904k & 8192) != 0) {
                                        M5282f = abstractC1363k2;
                                        c0902d = 0;
                                        while (M5282f != 0) {
                                            if (M5282f instanceof InterfaceC2160c) {
                                                break loop17;
                                            }
                                            if ((M5282f.f4904k & 8192) == 0 && (M5282f instanceof AbstractC2779j)) {
                                                AbstractC1363k abstractC1363k8 = ((AbstractC2779j) M5282f).f9542w;
                                                int i50 = 0;
                                                M5282f = M5282f;
                                                c0902d = c0902d;
                                                while (abstractC1363k8 != null) {
                                                    if ((abstractC1363k8.f4904k & 8192) != 0) {
                                                        i50++;
                                                        c0902d = c0902d;
                                                        if (i50 == 1) {
                                                            M5282f = abstractC1363k8;
                                                        } else {
                                                            if (c0902d == 0) {
                                                                c0902d = new C0902d(new AbstractC1363k[16]);
                                                            }
                                                            if (M5282f != 0) {
                                                                c0902d.m1675c(M5282f);
                                                                M5282f = 0;
                                                            }
                                                            c0902d.m1675c(abstractC1363k8);
                                                        }
                                                    }
                                                    abstractC1363k8 = abstractC1363k8.f4907n;
                                                    M5282f = M5282f;
                                                    c0902d = c0902d;
                                                }
                                                if (i50 == 1) {
                                                }
                                            }
                                            M5282f = AbstractC2739D.m5282f(c0902d);
                                        }
                                    }
                                    abstractC1363k2 = abstractC1363k2.f4906m;
                                }
                            }
                            c2736aM5296t = c2736aM5296t.m5257q();
                            abstractC1363k2 = (c2736aM5296t != null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
                        }
                        obj = (InterfaceC2160c) M5282f;
                        if (obj != null) {
                            abstractC1363k3 = ((AbstractC1363k) obj).f4902i;
                        } else {
                            abstractC1363k3 = null;
                        }
                    }
                } else {
                    abstractC1363k = c1475q.f4902i;
                    if (abstractC1363k.f4914u) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    abstractC1363k2 = abstractC1363k.f4906m;
                    c2736aM5296t = AbstractC2739D.m5296t(c1475q);
                    loop17: while (true) {
                        if (c2736aM5296t != null) {
                            M5282f = 0;
                            break;
                        }
                        if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 8192) != 0) {
                            while (abstractC1363k2 != null) {
                                if ((abstractC1363k2.f4904k & 8192) != 0) {
                                    M5282f = abstractC1363k2;
                                    c0902d = 0;
                                    while (M5282f != 0) {
                                        if (M5282f instanceof InterfaceC2160c) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((M5282f.f4904k & 8192) == 0) {
                                        }
                                        M5282f = AbstractC2739D.m5282f(c0902d);
                                    }
                                }
                                abstractC1363k2 = abstractC1363k2.f4906m;
                            }
                        }
                        c2736aM5296t = c2736aM5296t.m5257q();
                        if (c2736aM5296t != null) {
                        }
                    }
                    obj = (InterfaceC2160c) M5282f;
                    if (obj != null) {
                        abstractC1363k3 = ((AbstractC1363k) obj).f4902i;
                    } else {
                        abstractC1363k3 = null;
                    }
                }
            }
        } else if (c1475qM2572g != null) {
            abstractC1363k4 = c1475qM2572g.f4902i;
            if (abstractC1363k4.f4914u) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            c2736aM5296t2 = AbstractC2739D.m5296t(c1475qM2572g);
            loop13: while (true) {
                if (c2736aM5296t2 != null) {
                    M5282f2 = 0;
                    break;
                }
                if ((((AbstractC1363k) c2736aM5296t2.f9309C.f3046f).f4905l & 8192) != 0) {
                    while (abstractC1363k4 != null) {
                        if ((abstractC1363k4.f4904k & 8192) != 0) {
                            c0902d2 = 0;
                            M5282f2 = abstractC1363k4;
                            while (M5282f2 != 0) {
                                if (M5282f2 instanceof InterfaceC2160c) {
                                    break loop13;
                                    break loop13;
                                }
                                if ((M5282f2.f4904k & 8192) == 0) {
                                }
                                M5282f2 = AbstractC2739D.m5282f(c0902d2);
                            }
                        }
                        abstractC1363k4 = abstractC1363k4.f4906m;
                    }
                }
                c2736aM5296t2 = c2736aM5296t2.m5257q();
                if (c2736aM5296t2 != null) {
                }
            }
            obj2 = (InterfaceC2160c) M5282f2;
            if (obj2 != null) {
                abstractC1363k3 = ((AbstractC1363k) obj2).f4902i;
            } else {
                abstractC1363k = c1475q.f4902i;
                if (abstractC1363k.f4914u) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                abstractC1363k2 = abstractC1363k.f4906m;
                c2736aM5296t = AbstractC2739D.m5296t(c1475q);
                loop17: while (true) {
                    if (c2736aM5296t != null) {
                        M5282f = 0;
                        break;
                    }
                    if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 8192) != 0) {
                        while (abstractC1363k2 != null) {
                            if ((abstractC1363k2.f4904k & 8192) != 0) {
                                M5282f = abstractC1363k2;
                                c0902d = 0;
                                while (M5282f != 0) {
                                    if (M5282f instanceof InterfaceC2160c) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((M5282f.f4904k & 8192) == 0) {
                                    }
                                    M5282f = AbstractC2739D.m5282f(c0902d);
                                }
                            }
                            abstractC1363k2 = abstractC1363k2.f4906m;
                        }
                    }
                    c2736aM5296t = c2736aM5296t.m5257q();
                    if (c2736aM5296t != null) {
                    }
                }
                obj = (InterfaceC2160c) M5282f;
                if (obj != null) {
                    abstractC1363k3 = ((AbstractC1363k) obj).f4902i;
                } else {
                    abstractC1363k3 = null;
                }
            }
        } else {
            abstractC1363k = c1475q.f4902i;
            if (abstractC1363k.f4914u) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            abstractC1363k2 = abstractC1363k.f4906m;
            c2736aM5296t = AbstractC2739D.m5296t(c1475q);
            loop17: while (true) {
                if (c2736aM5296t != null) {
                    M5282f = 0;
                    break;
                }
                if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 8192) != 0) {
                    while (abstractC1363k2 != null) {
                        if ((abstractC1363k2.f4904k & 8192) != 0) {
                            M5282f = abstractC1363k2;
                            c0902d = 0;
                            while (M5282f != 0) {
                                if (M5282f instanceof InterfaceC2160c) {
                                    break loop17;
                                    break loop17;
                                }
                                if ((M5282f.f4904k & 8192) == 0) {
                                }
                                M5282f = AbstractC2739D.m5282f(c0902d);
                            }
                        }
                        abstractC1363k2 = abstractC1363k2.f4906m;
                    }
                }
                c2736aM5296t = c2736aM5296t.m5257q();
                if (c2736aM5296t != null) {
                }
            }
            obj = (InterfaceC2160c) M5282f;
            if (obj != null) {
                abstractC1363k3 = ((AbstractC1363k) obj).f4902i;
            } else {
                abstractC1363k3 = null;
            }
        }
        if (abstractC1363k3 != null) {
            AbstractC1363k abstractC1363k9 = abstractC1363k3.f4902i;
            if (!abstractC1363k9.f4914u) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC1363k abstractC1363k10 = abstractC1363k9.f4906m;
            C2736A c2736aM5296t3 = AbstractC2739D.m5296t(abstractC1363k3);
            ArrayList arrayList = null;
            while (c2736aM5296t3 != null) {
                if ((((AbstractC1363k) c2736aM5296t3.f9309C.f3046f).f4905l & 8192) != 0) {
                    while (abstractC1363k10 != null) {
                        if ((abstractC1363k10.f4904k & 8192) != 0) {
                            AbstractC1363k abstractC1363kM5282f = abstractC1363k10;
                            C0902d c0902d3 = null;
                            while (abstractC1363kM5282f != null) {
                                if (abstractC1363kM5282f instanceof InterfaceC2160c) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC1363kM5282f);
                                } else if ((abstractC1363kM5282f.f4904k & 8192) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                    int i51 = 0;
                                    for (AbstractC1363k abstractC1363k11 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k11 != null; abstractC1363k11 = abstractC1363k11.f4907n) {
                                        if ((abstractC1363k11.f4904k & 8192) != 0) {
                                            i51++;
                                            if (i51 == 1) {
                                                abstractC1363kM5282f = abstractC1363k11;
                                            } else {
                                                if (c0902d3 == null) {
                                                    c0902d3 = new C0902d(new AbstractC1363k[16]);
                                                }
                                                if (abstractC1363kM5282f != null) {
                                                    c0902d3.m1675c(abstractC1363kM5282f);
                                                    abstractC1363kM5282f = null;
                                                }
                                                c0902d3.m1675c(abstractC1363k11);
                                            }
                                        }
                                    }
                                    if (i51 == 1) {
                                    }
                                }
                                abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d3);
                            }
                        }
                        abstractC1363k10 = abstractC1363k10.f4906m;
                    }
                }
                c2736aM5296t3 = c2736aM5296t3.m5257q();
                abstractC1363k10 = (c2736aM5296t3 == null || (c0751v3 = c2736aM5296t3.f9309C) == null) ? null : (C2788n0) c0751v3.f3045e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i52 = size - 1;
                    if (((InterfaceC2160c) arrayList.get(size)).mo4376i(keyEvent)) {
                        return true;
                    }
                    if (i52 < 0) {
                        break;
                    }
                    size = i52;
                }
            }
            ?? M5282f3 = abstractC1363k3.f4902i;
            ?? c0902d4 = 0;
            while (M5282f3 != 0) {
                if (M5282f3 instanceof InterfaceC2160c) {
                    if (((InterfaceC2160c) M5282f3).mo4376i(keyEvent)) {
                        return true;
                    }
                } else if ((M5282f3.f4904k & 8192) != 0 && (M5282f3 instanceof AbstractC2779j)) {
                    AbstractC1363k abstractC1363k12 = ((AbstractC2779j) M5282f3).f9542w;
                    int i53 = 0;
                    M5282f3 = M5282f3;
                    c0902d4 = c0902d4;
                    while (abstractC1363k12 != null) {
                        if ((abstractC1363k12.f4904k & 8192) != 0) {
                            i53++;
                            c0902d4 = c0902d4;
                            if (i53 == 1) {
                                M5282f3 = abstractC1363k12;
                            } else {
                                if (c0902d4 == 0) {
                                    c0902d4 = new C0902d(new AbstractC1363k[16]);
                                }
                                if (M5282f3 != 0) {
                                    c0902d4.m1675c(M5282f3);
                                    M5282f3 = 0;
                                }
                                c0902d4.m1675c(abstractC1363k12);
                            }
                        }
                        abstractC1363k12 = abstractC1363k12.f4907n;
                        M5282f3 = M5282f3;
                        c0902d4 = c0902d4;
                    }
                    if (i53 == 1) {
                    }
                }
                M5282f3 = AbstractC2739D.m5282f(c0902d4);
            }
            if (((Boolean) interfaceC3202a.mo135a()).booleanValue()) {
                return true;
            }
            ?? M5282f4 = abstractC1363k3.f4902i;
            ?? c0902d5 = 0;
            while (M5282f4 != 0) {
                if (M5282f4 instanceof InterfaceC2160c) {
                    if (((InterfaceC2160c) M5282f4).mo4375M(keyEvent)) {
                        return true;
                    }
                } else if ((M5282f4.f4904k & 8192) != 0 && (M5282f4 instanceof AbstractC2779j)) {
                    AbstractC1363k abstractC1363k13 = ((AbstractC2779j) M5282f4).f9542w;
                    int i54 = 0;
                    M5282f4 = M5282f4;
                    c0902d5 = c0902d5;
                    while (abstractC1363k13 != null) {
                        if ((abstractC1363k13.f4904k & 8192) != 0) {
                            i54++;
                            c0902d5 = c0902d5;
                            if (i54 == 1) {
                                M5282f4 = abstractC1363k13;
                            } else {
                                if (c0902d5 == 0) {
                                    c0902d5 = new C0902d(new AbstractC1363k[16]);
                                }
                                if (M5282f4 != 0) {
                                    c0902d5.m1675c(M5282f4);
                                    M5282f4 = 0;
                                }
                                c0902d5.m1675c(abstractC1363k13);
                            }
                        }
                        abstractC1363k13 = abstractC1363k13.f4907n;
                        M5282f4 = M5282f4;
                        c0902d5 = c0902d5;
                    }
                    if (i54 == 1) {
                    }
                }
                M5282f4 = AbstractC2739D.m5282f(c0902d5);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i55 = 0; i55 < size2; i55++) {
                    if (((InterfaceC2160c) arrayList.get(i55)).mo4375M(keyEvent)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005d A[PHI: r12
      0x005d: PHI (r12v14 Y.n) = (r12v11 Y.n), (r12v18 Y.n) binds: [B:38:0x007a, B:24:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    public final Boolean m3296c(int i4, C1507d c1507d, InterfaceC3204c interfaceC3204c) {
        boolean zM2566a;
        C0751v c0751v;
        C1472n c1472n;
        C1472n c1472n2;
        boolean z4;
        C1475q c1475q = this.f5815d;
        C1475q c1475qM2572g = AbstractC1461c.m2572g(c1475q);
        int i5 = 4;
        C2968o c2968o = this.f5814c;
        C1475q c1475q2 = null;
        if (c1475qM2572g != null) {
            EnumC0914j enumC0914j = (EnumC0914j) c2968o.get();
            C1468j c1468jM2600C0 = c1475qM2572g.m2600C0();
            if (i4 == 1) {
                c1472n = c1468jM2600C0.f5130b;
            } else if (i4 == 2) {
                c1472n = c1468jM2600C0.f5131c;
            } else if (i4 == 5) {
                c1472n = c1468jM2600C0.f5132d;
            } else if (i4 == 6) {
                c1472n = c1468jM2600C0.f5133e;
            } else if (i4 == 3) {
                int iOrdinal = enumC0914j.ordinal();
                if (iOrdinal == 0) {
                    c1472n2 = c1468jM2600C0.f5136h;
                } else {
                    if (iOrdinal != 1) {
                        throw new C0017c();
                    }
                    c1472n2 = c1468jM2600C0.f5137i;
                }
                if (c1472n2 == C1472n.f5141b) {
                    c1472n2 = null;
                }
                if (c1472n2 == null) {
                    c1472n = c1468jM2600C0.f5134f;
                } else {
                    c1472n = c1472n2;
                }
            } else if (i4 == 4) {
                int iOrdinal2 = enumC0914j.ordinal();
                if (iOrdinal2 == 0) {
                    c1472n2 = c1468jM2600C0.f5137i;
                } else {
                    if (iOrdinal2 != 1) {
                        throw new C0017c();
                    }
                    c1472n2 = c1468jM2600C0.f5136h;
                }
                if (c1472n2 == C1472n.f5141b) {
                    c1472n2 = null;
                }
                if (c1472n2 == null) {
                    c1472n = c1468jM2600C0.f5135g;
                } else {
                    c1472n = c1472n2;
                }
            } else if (i4 == 7) {
                c1468jM2600C0.f5138j.getClass();
                c1472n = C1472n.f5141b;
            } else {
                if (i4 != 8) {
                    throw new IllegalStateException("invalid FocusDirection");
                }
                c1468jM2600C0.f5139k.getClass();
                c1472n = C1472n.f5141b;
            }
            C1472n c1472n3 = C1472n.f5142c;
            if (!AbstractC3284h.m5894a(c1472n, c1472n3)) {
                C1472n c1472n4 = C1472n.f5141b;
                if (!AbstractC3284h.m5894a(c1472n, c1472n4)) {
                    C0902d c0902d = c1472n.f5143a;
                    if (c1472n == c1472n4) {
                        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                    }
                    if (c1472n == c1472n3) {
                        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                    }
                    if (!c0902d.m1685m()) {
                        throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                    }
                    int i6 = c0902d.f3519k;
                    if (i6 > 0) {
                        Object[] objArr = c0902d.f3517i;
                        int i7 = 0;
                        boolean z5 = false;
                        do {
                            AbstractC1363k abstractC1363k = ((AbstractC1363k) ((InterfaceC1473o) objArr[i7])).f4902i;
                            if (!abstractC1363k.f4914u) {
                                throw new IllegalStateException("visitChildren called on an unattached node");
                            }
                            C0902d c0902d2 = new C0902d(new AbstractC1363k[16]);
                            AbstractC1363k abstractC1363k2 = abstractC1363k.f4907n;
                            if (abstractC1363k2 == null) {
                                AbstractC2739D.m5278b(c0902d2, abstractC1363k);
                            } else {
                                c0902d2.m1675c(abstractC1363k2);
                            }
                            while (c0902d2.m1685m()) {
                                AbstractC1363k abstractC1363kM5282f = (AbstractC1363k) c0902d2.m1687o(c0902d2.f3519k - 1);
                                if ((abstractC1363kM5282f.f4905l & 1024) == 0) {
                                    AbstractC2739D.m5278b(c0902d2, abstractC1363kM5282f);
                                } else {
                                    while (abstractC1363kM5282f != null) {
                                        if ((abstractC1363kM5282f.f4904k & 1024) != 0) {
                                            C0902d c0902d3 = null;
                                            while (abstractC1363kM5282f != null) {
                                                if (abstractC1363kM5282f instanceof C1475q) {
                                                    C1475q c1475q3 = (C1475q) abstractC1363kM5282f;
                                                    if (c1475q3.m2600C0().f5129a ? ((Boolean) interfaceC3204c.mo64h(c1475q3)).booleanValue() : AbstractC1461c.m2574i(c1475q3, 7, interfaceC3204c)) {
                                                        z5 = true;
                                                        break;
                                                    }
                                                } else if (((abstractC1363kM5282f.f4904k & 1024) != 0) && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                                    int i8 = 0;
                                                    for (AbstractC1363k abstractC1363k3 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4907n) {
                                                        if ((abstractC1363k3.f4904k & 1024) != 0) {
                                                            i8++;
                                                            if (i8 == 1) {
                                                                abstractC1363kM5282f = abstractC1363k3;
                                                            } else {
                                                                if (c0902d3 == null) {
                                                                    c0902d3 = new C0902d(new AbstractC1363k[16]);
                                                                }
                                                                if (abstractC1363kM5282f != null) {
                                                                    c0902d3.m1675c(abstractC1363kM5282f);
                                                                    abstractC1363kM5282f = null;
                                                                }
                                                                c0902d3.m1675c(abstractC1363k3);
                                                            }
                                                        }
                                                    }
                                                    if (i8 == 1) {
                                                    }
                                                }
                                                abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d3);
                                            }
                                            break;
                                        }
                                        abstractC1363kM5282f = abstractC1363kM5282f.f4907n;
                                    }
                                }
                            }
                            i7++;
                        } while (i7 < i6);
                        z4 = z5;
                    } else {
                        z4 = false;
                    }
                    return Boolean.valueOf(z4);
                }
            }
            return null;
        }
        c1475qM2572g = null;
        EnumC0914j enumC0914j2 = (EnumC0914j) c2968o.get();
        C1251h c1251h = new C1251h(c1475qM2572g, this, interfaceC3204c);
        if (i4 == 1 || i4 == 2) {
            if (i4 == 1) {
                zM2566a = AbstractC1461c.m2576k(c1475q, c1251h);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search");
                }
                zM2566a = AbstractC1461c.m2566a(c1475q, c1251h);
            }
            return Boolean.valueOf(zM2566a);
        }
        if (i4 == 3 || i4 == 4 || i4 == 5 || i4 == 6) {
            return AbstractC1461c.m2565J(i4, c1251h, c1475q, c1507d);
        }
        if (i4 == 7) {
            int iOrdinal3 = enumC0914j2.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    throw new C0017c();
                }
                i5 = 3;
            }
            C1475q c1475qM2572g2 = AbstractC1461c.m2572g(c1475q);
            if (c1475qM2572g2 != null) {
                return AbstractC1461c.m2565J(i5, c1251h, c1475qM2572g2, c1507d);
            }
            return null;
        }
        if (i4 != 8) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) C1459a.m2554a(i4))).toString());
        }
        C1475q c1475qM2572g3 = AbstractC1461c.m2572g(c1475q);
        if (c1475qM2572g3 != null) {
            AbstractC1363k abstractC1363k4 = c1475qM2572g3.f4902i;
            if (!abstractC1363k4.f4914u) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC1363k abstractC1363k5 = abstractC1363k4.f4906m;
            C2736A c2736aM5296t = AbstractC2739D.m5296t(c1475qM2572g3);
            loop5: while (c2736aM5296t != null) {
                if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 1024) != 0) {
                    while (abstractC1363k5 != null) {
                        if ((abstractC1363k5.f4904k & 1024) != 0) {
                            AbstractC1363k abstractC1363kM5282f2 = abstractC1363k5;
                            C0902d c0902d4 = null;
                            while (abstractC1363kM5282f2 != null) {
                                if (abstractC1363kM5282f2 instanceof C1475q) {
                                    C1475q c1475q4 = (C1475q) abstractC1363kM5282f2;
                                    if (c1475q4.m2600C0().f5129a) {
                                        c1475q2 = c1475q4;
                                        break loop5;
                                    }
                                } else if ((abstractC1363kM5282f2.f4904k & 1024) != 0 && (abstractC1363kM5282f2 instanceof AbstractC2779j)) {
                                    int i9 = 0;
                                    for (AbstractC1363k abstractC1363k6 = ((AbstractC2779j) abstractC1363kM5282f2).f9542w; abstractC1363k6 != null; abstractC1363k6 = abstractC1363k6.f4907n) {
                                        if ((abstractC1363k6.f4904k & 1024) != 0) {
                                            i9++;
                                            if (i9 == 1) {
                                                abstractC1363kM5282f2 = abstractC1363k6;
                                            } else {
                                                if (c0902d4 == null) {
                                                    c0902d4 = new C0902d(new AbstractC1363k[16]);
                                                }
                                                if (abstractC1363kM5282f2 != null) {
                                                    c0902d4.m1675c(abstractC1363kM5282f2);
                                                    abstractC1363kM5282f2 = null;
                                                }
                                                c0902d4.m1675c(abstractC1363k6);
                                            }
                                        }
                                    }
                                    if (i9 != 1) {
                                        abstractC1363kM5282f2 = AbstractC2739D.m5282f(c0902d4);
                                    }
                                }
                                abstractC1363kM5282f2 = AbstractC2739D.m5282f(c0902d4);
                            }
                        }
                        abstractC1363k5 = abstractC1363k5.f4906m;
                    }
                }
                c2736aM5296t = c2736aM5296t.m5257q();
                abstractC1363k5 = (c2736aM5296t == null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
            }
        }
        C1475q c1475q5 = c1475q2;
        return Boolean.valueOf((c1475q5 == null || c1475q5.equals(c1475q)) ? false : ((Boolean) c1251h.mo64h(c1475q5)).booleanValue());
    }
}
