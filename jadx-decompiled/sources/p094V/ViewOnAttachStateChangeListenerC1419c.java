package p094V;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.lifecycle.InterfaceC1765e;
import androidx.lifecycle.InterfaceC1783w;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import p013C2.RunnableC0104c;
import p038H3.AbstractC0777j;
import p038H3.C0770c;
import p045J0.C0916l;
import p045J0.InterfaceC0906b;
import p103Y.C1462d;
import p107Z.C1507d;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p176o.AbstractC2601j;
import p176o.C2597f;
import p176o.C2610s;
import p176o.C2611t;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.C2736A;
import p191r0.AbstractC2905H;
import p191r0.C2974r;
import p191r0.C2985w0;
import p195s.AbstractC3009C;
import p200t0.AbstractC3146a;
import p200t0.AbstractC3147b;
import p200t0.AbstractC3148c;
import p200t0.AbstractC3150e;
import p200t0.AbstractC3153h;
import p200t0.C3149d;
import p200t0.C3154i;
import p211v3.InterfaceC3204c;
import p213w0.AbstractC3247h;
import p213w0.C3240a;
import p213w0.C3245f;
import p213w0.C3248i;
import p213w0.C3252m;
import p213w0.C3255p;
import p216w3.AbstractC3284h;
import p223y0.C3382A;
import p223y0.C3387c;
import p223y0.C3407w;
import p223y0.C3408x;

/* JADX INFO: renamed from: V.c */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1419c implements InterfaceC1765e, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: i */
    public final C2974r f5029i;

    /* JADX INFO: renamed from: j */
    public final C1462d f5030j;

    /* JADX INFO: renamed from: k */
    public C3149d f5031k;

    /* JADX INFO: renamed from: l */
    public final C2610s f5032l = new C2610s();

    /* JADX INFO: renamed from: m */
    public final C2611t f5033m = new C2611t();

    /* JADX INFO: renamed from: n */
    public final long f5034n = 100;

    /* JADX INFO: renamed from: o */
    public int f5035o = 1;

    /* JADX INFO: renamed from: p */
    public boolean f5036p = true;

    /* JADX INFO: renamed from: q */
    public final C2597f f5037q = new C2597f(0);

    /* JADX INFO: renamed from: r */
    public final C0770c f5038r = AbstractC0777j.m1561a(1, 6, null);

    /* JADX INFO: renamed from: s */
    public final Handler f5039s = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: t */
    public C2610s f5040t;

    /* JADX INFO: renamed from: u */
    public long f5041u;

    /* JADX INFO: renamed from: v */
    public final C2610s f5042v;

    /* JADX INFO: renamed from: w */
    public C2985w0 f5043w;

    /* JADX INFO: renamed from: x */
    public boolean f5044x;

    /* JADX INFO: renamed from: y */
    public final RunnableC0104c f5045y;

    public ViewOnAttachStateChangeListenerC1419c(C2974r c2974r, C1462d c1462d) {
        this.f5029i = c2974r;
        this.f5030j = c1462d;
        C2610s c2610s = AbstractC2601j.f8912a;
        AbstractC3284h.m5896c(c2610s, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f5040t = c2610s;
        this.f5042v = new C2610s();
        C3252m c3252mM5852a = c2974r.getSemanticsOwner().m5852a();
        AbstractC3284h.m5896c(c2610s, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f5043w = new C2985w0(c3252mM5852a, c2610s);
        this.f5045y = new RunnableC0104c(20, this);
    }

    @Override // androidx.lifecycle.InterfaceC1765e
    /* JADX INFO: renamed from: c */
    public final void mo2512c(InterfaceC1783w interfaceC1783w) {
        this.f5031k = (C3149d) this.f5030j.mo135a();
        m2521l(this.f5029i.getSemanticsOwner().m5852a());
        m2517h();
    }

    @Override // androidx.lifecycle.InterfaceC1765e
    /* JADX INFO: renamed from: d */
    public final void mo2513d(InterfaceC1783w interfaceC1783w) {
        m2522m(this.f5029i.getSemanticsOwner().m5852a());
        m2517h();
        this.f5031k = null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004f A[Catch: all -> 0x002e, PHI: r1 r5
      0x004f: PHI (r1v3 H3.b) = (r1v1 H3.b), (r1v2 H3.b), (r1v5 H3.b) binds: [B:24:0x004e, B:37:0x008e, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x004f: PHI (r5v5 V.c) = (r5v3 V.c), (r5v4 V.c), (r5v7 V.c) binds: [B:24:0x004e, B:37:0x008e, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004f, B:28:0x005c, B:30:0x0064, B:32:0x006d, B:33:0x0070, B:35:0x0074, B:36:0x007d, B:20:0x003d), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c A[Catch: all -> 0x002e, PHI: r1 r5 r9
      0x005c: PHI (r1v2 H3.b) = (r1v3 H3.b), (r1v4 H3.b) binds: [B:26:0x0059, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r5v4 V.c) = (r5v5 V.c), (r5v6 V.c) binds: [B:26:0x0059, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r9v6 java.lang.Object) = (r9v16 java.lang.Object), (r9v1 java.lang.Object) binds: [B:26:0x0059, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004f, B:28:0x005c, B:30:0x0064, B:32:0x006d, B:33:0x0070, B:35:0x0074, B:36:0x007d, B:20:0x003d), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0064 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004f, B:28:0x005c, B:30:0x0064, B:32:0x006d, B:33:0x0070, B:35:0x0074, B:36:0x007d, B:20:0x003d), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004f, B:28:0x005c, B:30:0x0064, B:32:0x006d, B:33:0x0070, B:35:0x0074, B:36:0x007d, B:20:0x003d), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004f, B:28:0x005c, B:30:0x0064, B:32:0x006d, B:33:0x0070, B:35:0x0074, B:36:0x007d, B:20:0x003d), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x008e -> B:25:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: e */
    public final java.lang.Object m2514e(p179o3.AbstractC2666c r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof p094V.C1418b
            if (r0 == 0) goto L13
            r0 = r9
            V.b r0 = (p094V.C1418b) r0
            int r1 = r0.f5028p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5028p = r1
            goto L18
        L13:
            V.b r0 = new V.b
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f5026n
            int r1 = r0.f5028p
            r2 = 2
            r3 = 1
            n3.a r4 = p175n3.EnumC2577a.f8847i
            if (r1 == 0) goto L41
            if (r1 == r3) goto L39
            if (r1 != r2) goto L31
            H3.b r1 = r0.f5025m
            V.c r5 = r0.f5024l
            p226y3.AbstractC3457a.m6026U(r9)     // Catch: java.lang.Throwable -> L2e
            goto L4f
        L2e:
            r9 = move-exception
            goto L9d
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L39:
            H3.b r1 = r0.f5025m
            V.c r5 = r0.f5024l
            p226y3.AbstractC3457a.m6026U(r9)     // Catch: java.lang.Throwable -> L2e
            goto L5c
        L41:
            p226y3.AbstractC3457a.m6026U(r9)
            H3.c r9 = r8.f5038r     // Catch: java.lang.Throwable -> L9b
            r9.getClass()     // Catch: java.lang.Throwable -> L9b
            H3.b r1 = new H3.b     // Catch: java.lang.Throwable -> L9b
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L9b
            r5 = r8
        L4f:
            r0.f5024l = r5     // Catch: java.lang.Throwable -> L2e
            r0.f5025m = r1     // Catch: java.lang.Throwable -> L2e
            r0.f5028p = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = r1.m1528b(r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r4) goto L5c
            goto L90
        L5c:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L91
            r1.m1529c()     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r5.m2516g()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L70
            r5.m2517h()     // Catch: java.lang.Throwable -> L2e
        L70:
            boolean r9 = r5.f5044x     // Catch: java.lang.Throwable -> L2e
            if (r9 != 0) goto L7d
            r5.f5044x = r3     // Catch: java.lang.Throwable -> L2e
            android.os.Handler r9 = r5.f5039s     // Catch: java.lang.Throwable -> L2e
            C2.c r6 = r5.f5045y     // Catch: java.lang.Throwable -> L2e
            r9.post(r6)     // Catch: java.lang.Throwable -> L2e
        L7d:
            o.f r9 = r5.f5037q     // Catch: java.lang.Throwable -> L2e
            r9.clear()     // Catch: java.lang.Throwable -> L2e
            long r6 = r5.f5034n     // Catch: java.lang.Throwable -> L2e
            r0.f5024l = r5     // Catch: java.lang.Throwable -> L2e
            r0.f5025m = r1     // Catch: java.lang.Throwable -> L2e
            r0.f5028p = r2     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = p029F3.AbstractC0624y.m1204g(r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r4) goto L4f
        L90:
            return r4
        L91:
            o.f r9 = r5.f5037q
            r9.clear()
            i3.m r9 = p152i3.C2246m.f7694a
            return r9
        L99:
            r5 = r8
            goto L9d
        L9b:
            r9 = move-exception
            goto L99
        L9d:
            o.f r0 = r5.f5037q
            r0.clear()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p094V.ViewOnAttachStateChangeListenerC1419c.m2514e(o3.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: f */
    public final C2610s m2515f() {
        if (this.f5036p) {
            this.f5036p = false;
            this.f5040t = AbstractC2905H.m5567i(this.f5029i.getSemanticsOwner());
            this.f5041u = System.currentTimeMillis();
        }
        return this.f5040t;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m2516g() {
        return this.f5031k != null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0070 A[LOOP:0: B:13:0x003a->B:24:0x0070, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0078 A[EDGE_INSN: B:77:0x0078->B:26:0x0078 BREAK  A[LOOP:0: B:13:0x003a->B:24:0x0070], SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public final void m2517h() {
        long j4;
        char c2;
        long j5;
        ArrayList arrayList;
        ArrayList arrayList2;
        C3149d c3149d = this.f5031k;
        if (c3149d == null) {
            return;
        }
        Object obj = c3149d.f10813a;
        View view = c3149d.f10814b;
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        C2610s c2610s = this.f5032l;
        if (c2610s.f8942e != 0) {
            ArrayList arrayList3 = new ArrayList();
            j4 = 255;
            Object[] objArr = c2610s.f8940c;
            long[] jArr = c2610s.f8938a;
            c2 = 7;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                j5 = -9187201950435737472L;
                while (true) {
                    long j6 = jArr[i4];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j6 & 255) < 128) {
                                arrayList3.add((C3154i) objArr[(i4 << 3) + i6]);
                            }
                            j6 >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            } else {
                j5 = -9187201950435737472L;
            }
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size = arrayList3.size();
            for (int i7 = 0; i7 < size; i7++) {
                arrayList4.add(((C3154i) arrayList3.get(i7)).f10815a);
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 34) {
                AbstractC3148c.m5787a(AbstractC3009C.m5705a(obj), arrayList4);
            } else if (i8 >= 29) {
                ViewStructure viewStructureM5782b = AbstractC3147b.m5782b(AbstractC3009C.m5705a(obj), view);
                AbstractC3146a.m5780a(viewStructureM5782b).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                AbstractC3147b.m5784d(AbstractC3009C.m5705a(obj), viewStructureM5782b);
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    AbstractC3147b.m5784d(AbstractC3009C.m5705a(obj), (ViewStructure) arrayList4.get(i9));
                }
                ViewStructure viewStructureM5782b2 = AbstractC3147b.m5782b(AbstractC3009C.m5705a(obj), view);
                AbstractC3146a.m5780a(viewStructureM5782b2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
                AbstractC3147b.m5784d(AbstractC3009C.m5705a(obj), viewStructureM5782b2);
            }
            c2610s.m5040a();
        } else {
            j4 = 255;
            c2 = 7;
            j5 = -9187201950435737472L;
        }
        C2611t c2611t = this.f5033m;
        if (c2611t.f8947d != 0) {
            ArrayList arrayList5 = new ArrayList();
            int[] iArr = c2611t.f8945b;
            long[] jArr2 = c2611t.f8944a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i10 = 0;
                while (true) {
                    long j7 = jArr2[i10];
                    ArrayList arrayList6 = arrayList5;
                    if ((((~j7) << c2) & j7 & j5) != j5) {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j7 & j4) < 128) {
                                arrayList2 = arrayList6;
                                arrayList2.add(Integer.valueOf(iArr[(i10 << 3) + i12]));
                            } else {
                                arrayList2 = arrayList6;
                            }
                            j7 >>= 8;
                            i12++;
                            arrayList6 = arrayList2;
                        }
                        arrayList = arrayList6;
                        if (i11 != 8) {
                            break;
                        }
                    } else {
                        arrayList = arrayList6;
                    }
                    if (i10 == length2) {
                        break;
                    }
                    i10++;
                    arrayList5 = arrayList;
                }
            } else {
                arrayList = arrayList5;
            }
            ArrayList arrayList7 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i13 = 0; i13 < size2; i13++) {
                arrayList7.add(Long.valueOf(((Number) arrayList.get(i13)).intValue()));
            }
            long[] jArr3 = new long[arrayList7.size()];
            int size3 = arrayList7.size();
            int i14 = 0;
            int i15 = 0;
            while (i14 < size3) {
                Object obj2 = arrayList7.get(i14);
                i14++;
                jArr3[i15] = ((Number) obj2).longValue();
                i15++;
            }
            int i16 = Build.VERSION.SDK_INT;
            if (i16 >= 34) {
                AbstractC3147b.m5786f(AbstractC3009C.m5705a(obj), AbstractC3150e.m5788a(view), jArr3);
            } else if (i16 >= 29) {
                ViewStructure viewStructureM5782b3 = AbstractC3147b.m5782b(AbstractC3009C.m5705a(obj), view);
                AbstractC3146a.m5780a(viewStructureM5782b3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                AbstractC3147b.m5784d(AbstractC3009C.m5705a(obj), viewStructureM5782b3);
                AbstractC3147b.m5786f(AbstractC3009C.m5705a(obj), AbstractC3150e.m5788a(view), jArr3);
                ViewStructure viewStructureM5782b4 = AbstractC3147b.m5782b(AbstractC3009C.m5705a(obj), view);
                AbstractC3146a.m5780a(viewStructureM5782b4).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
                AbstractC3147b.m5784d(AbstractC3009C.m5705a(obj), viewStructureM5782b4);
            }
            c2611t.m5049b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[LOOP:1: B:14:0x0044->B:29:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[EDGE_INSN: B:48:0x0094->B:30:0x0094 BREAK  A[LOOP:1: B:14:0x0044->B:29:0x0091], SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public final void m2518i(C3252m c3252m, C2985w0 c2985w0) {
        List listM5837h = C3252m.m5837h(c3252m, 4);
        int size = listM5837h.size();
        for (int i4 = 0; i4 < size; i4++) {
            C3252m c3252m2 = (C3252m) listM5837h.get(i4);
            if (m2515f().m5041b(c3252m2.f11042g) && !c2985w0.f10281b.m5050c(c3252m2.f11042g)) {
                m2521l(c3252m2);
            }
        }
        C2610s c2610s = this.f5042v;
        int[] iArr = c2610s.f8939b;
        long[] jArr = c2610s.f8938a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j4 = jArr[i5];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i5 != length) {
                        break;
                        break;
                    }
                    i5++;
                } else {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j4) < 128) {
                            int i8 = iArr[(i5 << 3) + i7];
                            if (!m2515f().m5041b(i8)) {
                                C2610s c2610s2 = this.f5032l;
                                if (c2610s2.m5042c(i8)) {
                                    c2610s2.m5046g(i8);
                                } else {
                                    this.f5033m.m5048a(i8);
                                }
                            }
                        }
                        j4 >>= 8;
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
        }
        List listM5837h2 = C3252m.m5837h(c3252m, 4);
        int size2 = listM5837h2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            C3252m c3252m3 = (C3252m) listM5837h2.get(i9);
            C2610s c2610sM2515f = m2515f();
            int i10 = c3252m3.f11042g;
            if (c2610sM2515f.m5041b(i10) && c2610s.m5041b(i10)) {
                Object objM5044e = c2610s.m5044e(i10);
                if (objM5044e == null) {
                    AbstractC2350m.m4567E("node not present in pruned tree before this change");
                    throw null;
                }
                m2518i(c3252m3, (C2985w0) objM5044e);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2519j(int i4, String str) {
        C3149d c3149d;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29 && (c3149d = this.f5031k) != null) {
            Object obj = c3149d.f10813a;
            AutofillId autofillIdM5781a = i5 >= 29 ? AbstractC3147b.m5781a(AbstractC3009C.m5705a(obj), AbstractC3150e.m5788a(c3149d.f10814b), i4) : null;
            if (autofillIdM5781a == null) {
                AbstractC2350m.m4567E("Invalid content capture ID");
                throw null;
            }
            if (i5 >= 29) {
                AbstractC3147b.m5785e(AbstractC3009C.m5705a(obj), autofillIdM5781a, str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1 A[LOOP:1: B:18:0x0055->B:35:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x009d A[EDGE_INSN: B:51:0x009d->B:33:0x009d BREAK  A[LOOP:1: B:18:0x0055->B:35:0x00a1], SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    public final void m2520k(C3252m c3252m, C2985w0 c2985w0) {
        C2611t c2611t = new C2611t();
        List listM5837h = C3252m.m5837h(c3252m, 4);
        C2736A c2736a = c3252m.f11038c;
        int size = listM5837h.size();
        int i4 = 0;
        while (true) {
            C2246m c2246m = C2246m.f7694a;
            C0770c c0770c = this.f5038r;
            C2597f c2597f = this.f5037q;
            if (i4 >= size) {
                C2611t c2611t2 = c2985w0.f10281b;
                int[] iArr = c2611t2.f8945b;
                long[] jArr = c2611t2.f8944a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr[i5];
                        int[] iArr2 = iArr;
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j4 & 255) < 128 && !c2611t.m5050c(iArr2[(i5 << 3) + i7])) {
                                    if (c2597f.add(c2736a)) {
                                        c0770c.mo1552q(c2246m);
                                        return;
                                    }
                                    return;
                                }
                                j4 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                            if (i5 != length) {
                                break;
                            }
                            i5++;
                            iArr = iArr2;
                        } else if (i5 != length) {
                            break;
                            break;
                        } else {
                            i5++;
                            iArr = iArr2;
                        }
                    }
                }
                List listM5837h2 = C3252m.m5837h(c3252m, 4);
                int size2 = listM5837h2.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    C3252m c3252m2 = (C3252m) listM5837h2.get(i8);
                    if (m2515f().m5041b(c3252m2.f11042g)) {
                        Object objM5044e = this.f5042v.m5044e(c3252m2.f11042g);
                        if (objM5044e == null) {
                            AbstractC2350m.m4567E("node not present in pruned tree before this change");
                            throw null;
                        }
                        m2520k(c3252m2, (C2985w0) objM5044e);
                    }
                }
                return;
            }
            C3252m c3252m3 = (C3252m) listM5837h.get(i4);
            C2610s c2610sM2515f = m2515f();
            int i9 = c3252m3.f11042g;
            if (c2610sM2515f.m5041b(i9)) {
                if (!c2985w0.f10281b.m5050c(i9)) {
                    if (c2597f.add(c2736a)) {
                        c0770c.mo1552q(c2246m);
                        return;
                    }
                    return;
                }
                c2611t.m5048a(i9);
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8 A[PHI: r11
      0x00a8: PHI (r11v15 android.view.autofill.AutofillId) = (r11v14 android.view.autofill.AutofillId), (r11v29 android.view.autofill.AutofillId) binds: [B:39:0x008c, B:44:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:72:0x0110  */
    /* JADX WARN: Code duplicated, block: B:75:0x0115  */
    /* JADX WARN: Code duplicated, block: B:78:0x0125  */
    /* JADX WARN: Code duplicated, block: B:81:0x012a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0139  */
    /* JADX WARN: Code duplicated, block: B:87:0x013e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0149  */
    /* JADX WARN: Code duplicated, block: B:98:0x017b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: l */
    public final void m2521l(C3252m c3252m) {
        InterfaceC3204c interfaceC3204c;
        int iNumberOfTrailingZeros;
        long j4;
        C3154i c3154i;
        ViewStructure viewStructure;
        ViewStructure viewStructure2;
        C3248i c3248i;
        LinkedHashMap linkedHashMap;
        Bundle bundleM5791a;
        Object obj;
        String str;
        Object obj2;
        List list;
        Object obj3;
        C3387c c3387c;
        Object obj4;
        List list2;
        Object obj5;
        C3408x c3408xM5569k;
        C3252m c3252mM5846j;
        C1507d c1507dMo5108j;
        AbstractC2760Z abstractC2760ZM5840c;
        AbstractC2760Z abstractC2760Z;
        InterfaceC3204c interfaceC3204c2;
        if (m2516g()) {
            LinkedHashMap linkedHashMap2 = c3252m.f11039d.f11031i;
            int i4 = c3252m.f11042g;
            Object obj6 = linkedHashMap2.get(C3255p.f11083v);
            Object obj7 = null;
            obj7 = null;
            obj7 = null;
            obj7 = null;
            obj7 = null;
            if (obj6 == null) {
                obj6 = null;
            }
            Boolean bool = (Boolean) obj6;
            if (this.f5035o == 1 && AbstractC3284h.m5894a(bool, Boolean.TRUE)) {
                Object obj8 = linkedHashMap2.get(AbstractC3247h.f11015k);
                if (obj8 == null) {
                    obj8 = null;
                }
                C3240a c3240a = (C3240a) obj8;
                if (c3240a != null && (interfaceC3204c2 = (InterfaceC3204c) c3240a.f10995b) != null) {
                }
            } else if (this.f5035o == 2 && AbstractC3284h.m5894a(bool, Boolean.FALSE)) {
                Object obj9 = linkedHashMap2.get(AbstractC3247h.f11015k);
                if (obj9 == null) {
                    obj9 = null;
                }
                C3240a c3240a2 = (C3240a) obj9;
                if (c3240a2 != null && (interfaceC3204c = (InterfaceC3204c) c3240a2.f10995b) != null) {
                }
            }
            C3149d c3149d = this.f5031k;
            char c2 = '\b';
            if (c3149d != null) {
                Object obj10 = c3149d.f10813a;
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 29) {
                    AutofillId autofillIdM5788a = AbstractC3150e.m5788a(this.f5029i);
                    C3252m c3252mM5846j2 = c3252m.m5846j();
                    if (c3252mM5846j2 != null) {
                        autofillIdM5788a = i5 >= 29 ? AbstractC3147b.m5781a(AbstractC3009C.m5705a(obj10), AbstractC3150e.m5788a(c3149d.f10814b), c3252mM5846j2.f11042g) : null;
                        if (autofillIdM5788a != null) {
                            j4 = i4;
                            if (i5 >= 29) {
                                c3154i = new C3154i(AbstractC3147b.m5783c(AbstractC3009C.m5705a(obj10), autofillIdM5788a, j4));
                            } else {
                                c3154i = null;
                            }
                            if (c3154i != null) {
                                viewStructure = c3154i.f10815a;
                                viewStructure2 = c3154i.f10815a;
                                c3248i = c3252m.f11039d;
                                linkedHashMap = c3248i.f11031i;
                                if (!linkedHashMap.containsKey(C3255p.f11057A)) {
                                    bundleM5791a = AbstractC3153h.m5791a(viewStructure2);
                                    if (bundleM5791a != null) {
                                        bundleM5791a.putLong("android.view.contentcapture.EventTimestamp", this.f5041u);
                                    }
                                    obj = linkedHashMap.get(C3255p.f11080s);
                                    if (obj == null) {
                                        obj = null;
                                    }
                                    str = (String) obj;
                                    if (str != null) {
                                        viewStructure2.setId(i4, null, null, str);
                                    }
                                    obj2 = linkedHashMap.get(C3255p.f11081t);
                                    if (obj2 == null) {
                                        obj2 = null;
                                    }
                                    list = (List) obj2;
                                    if (list != null) {
                                        AbstractC3153h.m5792b(viewStructure, "android.widget.TextView");
                                        AbstractC3153h.m5795e(viewStructure, AbstractC2686a.m5201p("\n", list));
                                    }
                                    obj3 = linkedHashMap.get(C3255p.f11084w);
                                    if (obj3 == null) {
                                        obj3 = null;
                                    }
                                    c3387c = (C3387c) obj3;
                                    if (c3387c != null) {
                                        AbstractC3153h.m5792b(viewStructure, "android.widget.EditText");
                                        AbstractC3153h.m5795e(viewStructure, c3387c);
                                    }
                                    obj4 = linkedHashMap.get(C3255p.f11062a);
                                    if (obj4 == null) {
                                        obj4 = null;
                                    }
                                    list2 = (List) obj4;
                                    if (list2 != null) {
                                        AbstractC3153h.m5793c(viewStructure2, AbstractC2686a.m5201p("\n", list2));
                                    }
                                    obj5 = linkedHashMap.get(C3255p.f11079r);
                                    if (obj5 == null) {
                                        obj5 = null;
                                    }
                                    if (((C3245f) obj5) != null) {
                                        AbstractC3153h.m5792b(viewStructure, "android.widget.ImageView");
                                    }
                                    c3408xM5569k = AbstractC2905H.m5569k(c3248i);
                                    if (c3408xM5569k != null) {
                                        C3407w c3407w = c3408xM5569k.f11596a;
                                        C3382A c3382a = c3407w.f11587b;
                                        InterfaceC0906b interfaceC0906b = c3407w.f11592g;
                                        AbstractC3153h.m5796f(viewStructure2, interfaceC0906b.mo1707k() * interfaceC0906b.mo1705a() * C0916l.m1724c(c3382a.f11443a.f11568b), 0, 0, 0);
                                    }
                                    c3252mM5846j = c3252m.m5846j();
                                    c1507dMo5108j = C1507d.f5255e;
                                    if (c3252mM5846j != null && (abstractC2760ZM5840c = c3252m.m5840c()) != null) {
                                        abstractC2760Z = abstractC2760ZM5840c.mo5369G0().f4914u ? abstractC2760ZM5840c : null;
                                        if (abstractC2760Z != null) {
                                            c1507dMo5108j = AbstractC2739D.m5294r(c3252mM5846j.f11036a, 8).mo5108j(abstractC2760Z, true);
                                        }
                                    }
                                    AbstractC3153h.m5794d(viewStructure2, (int) c1507dMo5108j.f5256a, (int) c1507dMo5108j.f5257b, 0, 0, (int) c1507dMo5108j.m2731c(), (int) c1507dMo5108j.m2730b());
                                    obj7 = c3154i;
                                }
                            }
                        }
                    } else {
                        j4 = i4;
                        if (i5 >= 29) {
                            c3154i = new C3154i(AbstractC3147b.m5783c(AbstractC3009C.m5705a(obj10), autofillIdM5788a, j4));
                        } else {
                            c3154i = null;
                        }
                        if (c3154i != null) {
                            viewStructure = c3154i.f10815a;
                            viewStructure2 = c3154i.f10815a;
                            c3248i = c3252m.f11039d;
                            linkedHashMap = c3248i.f11031i;
                            if (!linkedHashMap.containsKey(C3255p.f11057A)) {
                                bundleM5791a = AbstractC3153h.m5791a(viewStructure2);
                                if (bundleM5791a != null) {
                                    bundleM5791a.putLong("android.view.contentcapture.EventTimestamp", this.f5041u);
                                }
                                obj = linkedHashMap.get(C3255p.f11080s);
                                if (obj == null) {
                                    obj = null;
                                }
                                str = (String) obj;
                                if (str != null) {
                                    viewStructure2.setId(i4, null, null, str);
                                }
                                obj2 = linkedHashMap.get(C3255p.f11081t);
                                if (obj2 == null) {
                                    obj2 = null;
                                }
                                list = (List) obj2;
                                if (list != null) {
                                    AbstractC3153h.m5792b(viewStructure, "android.widget.TextView");
                                    AbstractC3153h.m5795e(viewStructure, AbstractC2686a.m5201p("\n", list));
                                }
                                obj3 = linkedHashMap.get(C3255p.f11084w);
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                c3387c = (C3387c) obj3;
                                if (c3387c != null) {
                                    AbstractC3153h.m5792b(viewStructure, "android.widget.EditText");
                                    AbstractC3153h.m5795e(viewStructure, c3387c);
                                }
                                obj4 = linkedHashMap.get(C3255p.f11062a);
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                list2 = (List) obj4;
                                if (list2 != null) {
                                    AbstractC3153h.m5793c(viewStructure2, AbstractC2686a.m5201p("\n", list2));
                                }
                                obj5 = linkedHashMap.get(C3255p.f11079r);
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                if (((C3245f) obj5) != null) {
                                    AbstractC3153h.m5792b(viewStructure, "android.widget.ImageView");
                                }
                                c3408xM5569k = AbstractC2905H.m5569k(c3248i);
                                if (c3408xM5569k != null) {
                                    C3407w c3407w2 = c3408xM5569k.f11596a;
                                    C3382A c3382a2 = c3407w2.f11587b;
                                    InterfaceC0906b interfaceC0906b2 = c3407w2.f11592g;
                                    AbstractC3153h.m5796f(viewStructure2, interfaceC0906b2.mo1707k() * interfaceC0906b2.mo1705a() * C0916l.m1724c(c3382a2.f11443a.f11568b), 0, 0, 0);
                                }
                                c3252mM5846j = c3252m.m5846j();
                                c1507dMo5108j = C1507d.f5255e;
                                if (c3252mM5846j != null) {
                                    if (abstractC2760ZM5840c.mo5369G0().f4914u) {
                                    }
                                    if (abstractC2760Z != null) {
                                        c1507dMo5108j = AbstractC2739D.m5294r(c3252mM5846j.f11036a, 8).mo5108j(abstractC2760Z, true);
                                    }
                                }
                                AbstractC3153h.m5794d(viewStructure2, (int) c1507dMo5108j.f5256a, (int) c1507dMo5108j.f5257b, 0, 0, (int) c1507dMo5108j.m2731c(), (int) c1507dMo5108j.m2730b());
                                obj7 = c3154i;
                            }
                        }
                    }
                }
            }
            if (obj7 != null) {
                C2611t c2611t = this.f5033m;
                if (c2611t.m5050c(i4)) {
                    int iHashCode = Integer.hashCode(i4) * (-862048943);
                    int i6 = iHashCode ^ (iHashCode << 16);
                    int i7 = i6 & 127;
                    int i8 = c2611t.f8946c;
                    int i9 = (i6 >>> 7) & i8;
                    int i10 = 0;
                    loop0: while (true) {
                        long[] jArr = c2611t.f8944a;
                        int i11 = i9 >> 3;
                        int i12 = (i9 & 7) << 3;
                        char c4 = c2;
                        int i13 = i9;
                        long j5 = (((-i12) >> 63) & (jArr[i11 + 1] << (64 - i12))) | (jArr[i11] >>> i12);
                        long j6 = (((long) i7) * 72340172838076673L) ^ j5;
                        for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                            iNumberOfTrailingZeros = (i13 + (Long.numberOfTrailingZeros(j7) >> 3)) & i8;
                            if (c2611t.f8945b[iNumberOfTrailingZeros] == i4) {
                                break loop0;
                            }
                        }
                        if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        } else {
                            i10 += 8;
                            i9 = (i13 + i10) & i8;
                            c2 = c4;
                        }
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        c2611t.m5053f(iNumberOfTrailingZeros);
                    }
                } else {
                    this.f5032l.m5047h(i4, obj7);
                }
            }
            List listM5837h = C3252m.m5837h(c3252m, 4);
            int size = listM5837h.size();
            for (int i14 = 0; i14 < size; i14++) {
                m2521l((C3252m) listM5837h.get(i14));
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m2522m(C3252m c3252m) {
        if (m2516g()) {
            int i4 = c3252m.f11042g;
            C2610s c2610s = this.f5032l;
            if (c2610s.m5042c(i4)) {
                c2610s.m5046g(i4);
            } else {
                this.f5033m.m5048a(i4);
            }
            List listM5837h = C3252m.m5837h(c3252m, 4);
            int size = listM5837h.size();
            for (int i5 = 0; i5 < size; i5++) {
                m2522m((C3252m) listM5837h.get(i5));
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f5039s.removeCallbacks(this.f5045y);
        this.f5031k = null;
    }
}
