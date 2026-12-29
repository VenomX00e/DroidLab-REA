package p035H;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p176o.C2585D;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3207f;

/* JADX INFO: renamed from: H.D0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0660D0 extends AbstractC2672i implements InterfaceC3207f {

    /* JADX INFO: renamed from: m */
    public List f2738m;

    /* JADX INFO: renamed from: n */
    public List f2739n;

    /* JADX INFO: renamed from: o */
    public List f2740o;

    /* JADX INFO: renamed from: p */
    public C2585D f2741p;

    /* JADX INFO: renamed from: q */
    public C2585D f2742q;

    /* JADX INFO: renamed from: r */
    public C2585D f2743r;

    /* JADX INFO: renamed from: s */
    public Set f2744s;

    /* JADX INFO: renamed from: t */
    public C2585D f2745t;

    /* JADX INFO: renamed from: u */
    public int f2746u;

    /* JADX INFO: renamed from: v */
    public /* synthetic */ InterfaceC0705a0 f2747v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ C0662E0 f2748w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0660D0(C0662E0 c0662e0, InterfaceC2542c interfaceC2542c) {
        super(3, interfaceC2542c);
        this.f2748w = c0662e0;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0077 A[Catch: all -> 0x0029, LOOP:1: B:12:0x0041->B:22:0x0077, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x0052, B:16:0x005c, B:18:0x0062, B:19:0x006f, B:24:0x0082, B:27:0x008f, B:29:0x009a, B:31:0x00a4, B:33:0x00aa, B:34:0x00b4, B:37:0x00bc, B:38:0x00bf, B:41:0x00cf, B:43:0x00da, B:45:0x00e4, B:47:0x00ea, B:48:0x00f7, B:51:0x00ff, B:52:0x0102, B:22:0x0077), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc A[Catch: all -> 0x0029, LOOP:3: B:27:0x008f->B:37:0x00bc, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x0052, B:16:0x005c, B:18:0x0062, B:19:0x006f, B:24:0x0082, B:27:0x008f, B:29:0x009a, B:31:0x00a4, B:33:0x00aa, B:34:0x00b4, B:37:0x00bc, B:38:0x00bf, B:41:0x00cf, B:43:0x00da, B:45:0x00e4, B:47:0x00ea, B:48:0x00f7, B:51:0x00ff, B:52:0x0102, B:22:0x0077), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ff A[Catch: all -> 0x0029, LOOP:5: B:41:0x00cf->B:51:0x00ff, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x0052, B:16:0x005c, B:18:0x0062, B:19:0x006f, B:24:0x0082, B:27:0x008f, B:29:0x009a, B:31:0x00a4, B:33:0x00aa, B:34:0x00b4, B:37:0x00bc, B:38:0x00bf, B:41:0x00cf, B:43:0x00da, B:45:0x00e4, B:47:0x00ea, B:48:0x00f7, B:51:0x00ff, B:52:0x0102, B:22:0x0077), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0082 A[EDGE_INSN: B:61:0x0082->B:24:0x0082 BREAK  A[LOOP:1: B:12:0x0041->B:22:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf A[EDGE_INSN: B:66:0x00bf->B:38:0x00bf BREAK  A[LOOP:3: B:27:0x008f->B:37:0x00bc], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0102 A[EDGE_INSN: B:71:0x0102->B:52:0x0102 BREAK  A[LOOP:5: B:41:0x00cf->B:51:0x00ff], SYNTHETIC] */
    /* JADX INFO: renamed from: p */
    public static final void m1261p(C0662E0 c0662e0, List list, List list2, List list3, C2585D c2585d, C2585D c2585d2, C2585D c2585d3, C2585D c2585d4) {
        char c2;
        long j4;
        long j5;
        synchronized (c0662e0.f2755b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i4 = 0; i4 < size; i4++) {
                    C0753w c0753w = (C0753w) list3.get(i4);
                    c0753w.m1505a();
                    c0662e0.m1267A(c0753w);
                }
                list3.clear();
                Object[] objArr = c2585d.f8878b;
                long[] jArr = c2585d.f8877a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    j4 = 255;
                    while (true) {
                        long j6 = jArr[i5];
                        c2 = 7;
                        j5 = -9187201950435737472L;
                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i5 != length) {
                                break;
                                break;
                            }
                            i5++;
                        } else {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j6 & 255) < 128) {
                                    C0753w c0753w2 = (C0753w) objArr[(i5 << 3) + i7];
                                    c0753w2.m1505a();
                                    c0662e0.m1267A(c0753w2);
                                }
                                j6 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            } else if (i5 != length) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                } else {
                    c2 = 7;
                    j4 = 255;
                    j5 = -9187201950435737472L;
                }
                c2585d.m4986b();
                Object[] objArr2 = c2585d2.f8878b;
                long[] jArr2 = c2585d2.f8877a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j7 = jArr2[i8];
                        if ((((~j7) << c2) & j7 & j5) == j5) {
                            if (i8 != length2) {
                                break;
                                break;
                            }
                            i8++;
                        } else {
                            int i9 = 8 - ((~(i8 - length2)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((j7 & j4) < 128) {
                                    ((C0753w) objArr2[(i8 << 3) + i10]).m1511g();
                                }
                                j7 >>= 8;
                            }
                            if (i9 != 8) {
                                break;
                            } else if (i8 != length2) {
                                break;
                            } else {
                                i8++;
                            }
                        }
                    }
                }
                c2585d2.m4986b();
                c2585d3.m4986b();
                Object[] objArr3 = c2585d4.f8878b;
                long[] jArr3 = c2585d4.f8877a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j8 = jArr3[i11];
                        if ((((~j8) << c2) & j8 & j5) == j5) {
                            if (i11 != length3) {
                                break;
                                break;
                            }
                            i11++;
                        } else {
                            int i12 = 8 - ((~(i11 - length3)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((j8 & j4) < 128) {
                                    C0753w c0753w3 = (C0753w) objArr3[(i11 << 3) + i13];
                                    c0753w3.m1505a();
                                    c0662e0.m1267A(c0753w3);
                                }
                                j8 >>= 8;
                            }
                            if (i12 != 8) {
                                break;
                            } else if (i11 != length3) {
                                break;
                            } else {
                                i11++;
                            }
                        }
                    }
                }
                c2585d4.m4986b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m1262q(List list, C0662E0 c0662e0) {
        list.clear();
        synchronized (c0662e0.f2755b) {
            try {
                ArrayList arrayList = c0662e0.f2763j;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    list.add((AbstractC0711c0) arrayList.get(i4));
                }
                c0662e0.f2763j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        C0660D0 c0660d0 = new C0660D0(this.f2748w, (InterfaceC2542c) obj3);
        c0660d0.f2747v = (InterfaceC0705a0) obj2;
        c0660d0.mo585n(C2246m.f7694a);
        return EnumC2577a.f8847i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0099 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d0 A[Catch: all -> 0x00e7, TRY_LEAVE, TryCatch #0 {, blocks: (B:19:0x00c8, B:22:0x00d0), top: B:67:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:43:0x0123  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0123 -> B:44:0x012b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01d2 -> B:12:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final java.lang.Object mo585n(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p035H.C0660D0.mo585n(java.lang.Object):java.lang.Object");
    }
}
