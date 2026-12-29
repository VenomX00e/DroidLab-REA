package p156j3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.compose.foundation.BorderModifierNodeElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import p002A1.C0017c;
import p008B2.C0039g;
import p011C0.AbstractC0070q;
import p011C0.C0063j;
import p011C0.C0064k;
import p011C0.C0065l;
import p014C3.InterfaceC0141b;
import p018D2.C0321m0;
import p019D3.AbstractC0388i;
import p021E0.AbstractC0406c;
import p021E0.C0404a;
import p021E0.C0405b;
import p031G0.C0629b;
import p035H.AbstractC0746s0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p040I0.C0820a;
import p040I0.C0824e;
import p040I0.C0826g;
import p040I0.C0828i;
import p040I0.C0830k;
import p040I0.C0831l;
import p040I0.C0832m;
import p040I0.InterfaceC0829j;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p071P.C1192b;
import p080R0.AbstractC1312d;
import p087T.C1353a;
import p087T.C1355c;
import p087T.InterfaceC1364l;
import p107Z.AbstractC1504a;
import p110Z2.C1522a;
import p111a.AbstractC1541a;
import p112a0.C1551J;
import p112a0.C1554M;
import p112a0.InterfaceC1552K;
import p123c0.AbstractC1849c;
import p123c0.C1852f;
import p146h2.C2148g;
import p152i3.C2239f;
import p152i3.C2246m;
import p154j0.InterfaceC2310a;
import p155j2.C2316a;
import p158k0.C2396o;
import p158k0.C2403v;
import p171m3.InterfaceC2547h;
import p173n1.C2558c;
import p173n1.C2569n;
import p173n1.C2570o;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p185q.AbstractC2708U;
import p190r.AbstractC2854d;
import p190r.AbstractC2881q0;
import p190r.C2838P;
import p190r.C2887w;
import p191r0.AbstractC2943b0;
import p199t.C3079K;
import p204u.AbstractC3170k;
import p204u.C3166g;
import p204u.C3171l;
import p211v3.InterfaceC3206e;
import p212w.C3237x;
import p216w3.AbstractC3284h;
import p216w3.C3280d;
import p216w3.InterfaceC3279c;
import p222y.C3356a;
import p222y.C3359d;
import p222y.C3367l;
import p222y.C3370o;
import p222y.C3376u;
import p222y.C3380y;
import p223y0.AbstractC3398n;
import p223y0.AbstractC3406v;
import p223y0.C3382A;
import p223y0.C3397m;
import p223y0.C3399o;
import p223y0.C3405u;

/* JADX INFO: renamed from: j3.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2360w {

    /* JADX INFO: renamed from: a */
    public static Boolean f8139a;

    /* JADX INFO: renamed from: b */
    public static Boolean f8140b;

    /* JADX INFO: renamed from: c */
    public static Boolean f8141c;

    /* JADX INFO: renamed from: d */
    public static Boolean f8142d;

    /* JADX INFO: renamed from: a */
    public static final void m4602a(C3359d c3359d, InterfaceC1364l interfaceC1364l, C3237x c3237x, C3367l c3367l, float f, C1355c c1355c, C3166g c3166g, boolean z4, InterfaceC2310a interfaceC2310a, C3171l c3171l, C1192b c1192b, C0741q c0741q, int i4) {
        C1355c c1355c2;
        InterfaceC2310a interfaceC2310a2;
        int i5;
        C3367l c3367l2;
        C3166g c3166g2;
        C3237x c3237x2;
        C3171l c3171l2;
        float f4;
        boolean z5;
        boolean z6;
        C3367l c3367l3;
        C1355c c1355c3;
        C3171l c3171l3;
        InterfaceC2310a interfaceC2310a3;
        C3166g c3166g3;
        C3237x c3237x3;
        c0741q.m1447T(1870896258);
        int i6 = 2;
        int i7 = i4 | (c0741q.m1465g(c3359d) ? 4 : 2) | 911961472;
        if ((306783379 & i7) == 306783378 && c0741q.m1429A()) {
            c0741q.m1442O();
            c3237x3 = c3237x;
            c3367l3 = c3367l;
            f4 = f;
            c1355c3 = c1355c;
            c3166g3 = c3166g;
            z6 = z4;
            interfaceC2310a3 = interfaceC2310a;
            c3171l3 = c3171l;
        } else {
            c0741q.m1443P(-127, 0, null, null);
            if ((i4 & 1) == 0 || c0741q.m1484z()) {
                float f5 = 0;
                C3237x c3237x4 = new C3237x(f5, f5, f5, f5);
                float f6 = 0;
                c1355c2 = C1353a.f4887s;
                int i8 = (i7 & 14) | 196608;
                C3380y c3380y = new C3380y();
                float f7 = AbstractC2708U.f9209a;
                AbstractC0746s0 abstractC0746s0 = AbstractC2943b0.f10075f;
                InterfaceC0906b interfaceC0906b = (InterfaceC0906b) c0741q.m1470l(abstractC0746s0);
                boolean zM1460d = c0741q.m1460d(interfaceC0906b.mo1705a());
                Object objM1438J = c0741q.m1438J();
                Object obj = C0733m.f2959a;
                if (zM1460d || objM1438J == obj) {
                    objM1438J = new C2887w(new C2396o(interfaceC0906b));
                    c0741q.m1457b0(objM1438J);
                }
                C2887w c2887w = (C2887w) objM1438J;
                Object obj2 = AbstractC2881q0.f9859a;
                C2838P c2838pM5486m = AbstractC2854d.m5486m(1, Float.valueOf(1));
                Object obj3 = (InterfaceC0906b) c0741q.m1470l(abstractC0746s0);
                Object obj4 = (EnumC0914j) c0741q.m1470l(AbstractC2943b0.f10081l);
                boolean zM1465g = ((((i8 & 14) ^ 6) > 4 && c0741q.m1465g(c3359d)) || (i8 & 6) == 4) | c0741q.m1465g(c2887w) | c0741q.m1465g(c2838pM5486m) | c0741q.m1465g(c3380y) | c0741q.m1465g(obj3) | c0741q.m1465g(obj4);
                Object objM1438J2 = c0741q.m1438J();
                if (zM1465g || objM1438J2 == obj) {
                    C1522a c1522a = new C1522a(c3359d, new C0629b(c3359d, i6, obj4), c3380y);
                    float f8 = AbstractC3170k.f10859a;
                    objM1438J2 = new C3166g(c1522a, c2887w, c2838pM5486m);
                    c0741q.m1457b0(objM1438J2);
                }
                C3166g c3166g4 = (C3166g) objM1438J2;
                int i9 = i7 & (-29360129);
                int i10 = (i7 & 14) | 432;
                boolean z7 = (((i10 & 14) ^ 6) > 4 && c0741q.m1465g(c3359d)) || (i10 & 6) == 4;
                Object objM1438J3 = c0741q.m1438J();
                if (z7 || objM1438J3 == obj) {
                    objM1438J3 = new C3356a(c3359d);
                    c0741q.m1457b0(objM1438J3);
                }
                interfaceC2310a2 = (C3356a) objM1438J3;
                i5 = i9;
                c3367l2 = C3367l.f11380a;
                c3166g2 = c3166g4;
                c3237x2 = c3237x4;
                c3171l2 = C3171l.f10860a;
                f4 = f6;
                z5 = true;
            } else {
                c0741q.m1442O();
                i5 = i7 & (-29360129);
                c3237x2 = c3237x;
                c3367l2 = c3367l;
                f4 = f;
                c1355c2 = c1355c;
                c3166g2 = c3166g;
                z5 = z4;
                interfaceC2310a2 = interfaceC2310a;
                c3171l2 = c3171l;
            }
            c0741q.m1477s();
            AbstractC2350m.m4572a(interfaceC1364l, c3359d, c3237x2, c3166g2, z5, f4, c3367l2, interfaceC2310a2, c1355c2, c3171l2, c1192b, c0741q, ((i5 << 3) & 112) | 920153478, 224688);
            C1355c c1355c4 = c1355c2;
            z6 = z5;
            c3367l3 = c3367l2;
            c1355c3 = c1355c4;
            c3171l3 = c3171l2;
            interfaceC2310a3 = interfaceC2310a2;
            c3166g3 = c3166g2;
            c3237x3 = c3237x2;
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C3370o(c3359d, interfaceC1364l, c3237x3, c3367l3, f4, c1355c3, c3166g3, z6, interfaceC2310a3, c3171l3, c1192b, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f A[LOOP:0: B:22:0x0062->B:26:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x004a A[EDGE_INSN: B:31:0x004a->B:18:0x004a BREAK  A[LOOP:0: B:22:0x0062->B:26:0x006f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0056 -> B:21:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public static final java.lang.Object m4603b(p158k0.C2401t r6, p179o3.AbstractC2664a r7) {
        /*
            boolean r0 = r7 instanceof p199t.C3078J
            if (r0 == 0) goto L13
            r0 = r7
            t.J r0 = (p199t.C3078J) r0
            int r1 = r0.f10566n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10566n = r1
            goto L18
        L13:
            t.J r0 = new t.J
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f10565m
            int r1 = r0.f10566n
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L28
            k0.t r6 = r0.f10564l
            p226y3.AbstractC3457a.m6026U(r7)
            goto L59
        L28:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L30:
            p226y3.AbstractC3457a.m6026U(r7)
            k0.v r7 = r6.f8343m
            k0.g r7 = r7.f8354z
            java.lang.Object r7 = r7.f8298a
            int r1 = r7.size()
            r4 = r2
        L3e:
            if (r4 >= r1) goto L75
            java.lang.Object r5 = r7.get(r4)
            k0.m r5 = (p158k0.C2394m) r5
            boolean r5 = r5.f8310d
            if (r5 == 0) goto L72
        L4a:
            r0.f10564l = r6
            r0.f10566n = r3
            k0.h r7 = p158k0.EnumC2389h.f8302k
            java.lang.Object r7 = r6.m4723b(r7, r0)
            n3.a r1 = p175n3.EnumC2577a.f8847i
            if (r7 != r1) goto L59
            return r1
        L59:
            k0.g r7 = (p158k0.C2388g) r7
            java.lang.Object r7 = r7.f8298a
            int r1 = r7.size()
            r4 = r2
        L62:
            if (r4 >= r1) goto L75
            java.lang.Object r5 = r7.get(r4)
            k0.m r5 = (p158k0.C2394m) r5
            boolean r5 = r5.f8310d
            if (r5 == 0) goto L6f
            goto L4a
        L6f:
            int r4 = r4 + 1
            goto L62
        L72:
            int r4 = r4 + 1
            goto L3e
        L75:
            i3.m r6 = p152i3.C2246m.f7694a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p156j3.AbstractC2360w.m4603b(k0.t, o3.a):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public static final Object m4604c(C2403v c2403v, InterfaceC3206e interfaceC3206e, AbstractC2672i abstractC2672i) {
        InterfaceC2547h interfaceC2547h = abstractC2672i.f9069j;
        AbstractC3284h.m5895b(interfaceC2547h);
        Object objM4724C0 = c2403v.m4724C0(new C3079K(interfaceC2547h, interfaceC3206e, null), abstractC2672i);
        return objM4724C0 == EnumC2577a.f8847i ? objM4724C0 : C2246m.f7694a;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1364l m4605d(InterfaceC1364l interfaceC1364l, float f, long j4, InterfaceC1552K interfaceC1552K) {
        return interfaceC1364l.mo2415d(new BorderModifierNodeElement(f, new C1554M(j4), interfaceC1552K));
    }

    /* JADX INFO: renamed from: e */
    public static C2570o m4606e(Context context) {
        ProviderInfo providerInfo;
        C0321m0 c0321m0;
        ApplicationInfo applicationInfo;
        C2316a c2558c = Build.VERSION.SDK_INT >= 28 ? new C2558c(2) : new C2316a(2);
        PackageManager packageManager = context.getPackageManager();
        AbstractC0388i.m947s(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            c0321m0 = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrMo4487a = c2558c.mo4487a(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrMo4487a) {
                    arrayList.add(signature.toByteArray());
                }
                c0321m0 = new C0321m0(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                c0321m0 = null;
            }
        }
        if (c0321m0 == null) {
            return null;
        }
        return new C2570o(new C2569n(context, c0321m0));
    }

    /* JADX INFO: renamed from: f */
    public static final int m4607f(int i4, Object obj, C3376u c3376u) {
        int iM5951b;
        return (obj == null || c3376u.m5952c() == 0 || (i4 < c3376u.m5952c() && obj.equals(c3376u.m5953d(i4))) || (iM5951b = c3376u.m5951b(obj)) == -1) ? i4 : iM5951b;
    }

    /* JADX INFO: renamed from: g */
    public static final Class m4608g(C3280d c3280d) {
        Class clsMo5889a = c3280d.mo5889a();
        AbstractC3284h.m5896c(clsMo5889a, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsMo5889a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: h */
    public static final Class m4609h(InterfaceC0141b interfaceC0141b) {
        AbstractC3284h.m5898e(interfaceC0141b, "<this>");
        Class clsMo5889a = ((InterfaceC3279c) interfaceC0141b).mo5889a();
        if (clsMo5889a.isPrimitive()) {
            String name = clsMo5889a.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsMo5889a;
    }

    /* JADX INFO: renamed from: i */
    public static Object m4610i(HashMap map, Object obj) {
        AbstractC3284h.m5898e(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    /* JADX INFO: renamed from: j */
    public static boolean m4611j(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f8139a == null) {
            f8139a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f8139a.booleanValue();
        if (f8140b == null) {
            f8140b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f8140b.booleanValue() && Build.VERSION.SDK_INT >= 30;
    }

    /* JADX INFO: renamed from: k */
    public static int m4612k(int i4) {
        if (i4 < 0) {
            return i4;
        }
        if (i4 < 3) {
            return i4 + 1;
        }
        if (i4 < 1073741824) {
            return (int) ((i4 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: l */
    public static Map m4613l(C2239f c2239f) {
        AbstractC3284h.m5898e(c2239f, "pair");
        Map mapSingletonMap = Collections.singletonMap(c2239f.f7683i, c2239f.f7684j);
        AbstractC3284h.m5897d(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: m */
    public static Map m4614m(C2239f... c2239fArr) {
        if (c2239fArr.length <= 0) {
            return C2358u.f8137i;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m4612k(c2239fArr.length));
        m4616o(linkedHashMap, c2239fArr);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: n */
    public static LinkedHashMap m4615n(C2239f... c2239fArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(m4612k(c2239fArr.length));
        m4616o(linkedHashMap, c2239fArr);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: o */
    public static final void m4616o(HashMap map, C2239f[] c2239fArr) {
        for (C2239f c2239f : c2239fArr) {
            map.put(c2239f.f7683i, c2239f.f7684j);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final C3382A m4617p(C3382A c3382a, EnumC0914j enumC0914j) {
        AbstractC0070q abstractC0070q;
        long j4;
        C3405u c3405u = c3382a.f11443a;
        InterfaceC0829j interfaceC0829j = AbstractC3406v.f11585d;
        InterfaceC0829j interfaceC0829j2 = c3405u.f11567a;
        long j5 = c3405u.f11574h;
        if (interfaceC0829j2.equals(C0828i.f3244a)) {
            interfaceC0829j2 = AbstractC3406v.f11585d;
        }
        InterfaceC0829j interfaceC0829j3 = interfaceC0829j2;
        long j6 = c3405u.f11568b;
        if (AbstractC1312d.m2355A(j6)) {
            j6 = AbstractC3406v.f11582a;
        }
        C0065l c0065l = c3405u.f11569c;
        if (c0065l == null) {
            c0065l = C0065l.f179m;
        }
        C0065l c0065l2 = c0065l;
        C0063j c0063j = c3405u.f11570d;
        C0063j c0063j2 = new C0063j(c0063j != null ? c0063j.f174a : 0);
        C0064k c0064k = c3405u.f11571e;
        C0064k c0064k2 = new C0064k(c0064k != null ? c0064k.f175a : 1);
        AbstractC0070q abstractC0070q2 = c3405u.f11572f;
        if (abstractC0070q2 == null) {
            abstractC0070q2 = AbstractC0070q.f190a;
        }
        String str = c3405u.f11573g;
        if (str == null) {
            str = "";
        }
        if (AbstractC1312d.m2355A(j5)) {
            j5 = AbstractC3406v.f11583b;
        }
        long j7 = j5;
        C0820a c0820a = c3405u.f11575i;
        C0820a c0820a2 = new C0820a(c0820a != null ? c0820a.f3229a : 0.0f);
        C0830k c0830k = c3405u.f11576j;
        if (c0830k == null) {
            c0830k = C0830k.f3245c;
        }
        C0830k c0830k2 = c0830k;
        C0405b c0405b = c3405u.f11577k;
        if (c0405b == null) {
            C0405b c0405b2 = C0405b.f1965k;
            C0039g c0039g = AbstractC0406c.f1968a;
            c0039g.getClass();
            LocaleList localeList = LocaleList.getDefault();
            synchronized (((C2148g) c0039g.f100l)) {
                abstractC0070q = abstractC0070q2;
                try {
                    C0405b c0405b3 = (C0405b) c0039g.f99k;
                    if (c0405b3 == null || localeList != ((LocaleList) c0039g.f98j)) {
                        int size = localeList.size();
                        ArrayList arrayList = new ArrayList(size);
                        int i4 = 0;
                        while (i4 < size) {
                            arrayList.add(new C0404a(localeList.get(i4)));
                            i4++;
                            size = size;
                            j6 = j6;
                        }
                        j4 = j6;
                        C0405b c0405b4 = new C0405b(arrayList);
                        c0039g.f98j = localeList;
                        c0039g.f99k = c0405b4;
                        c0405b = c0405b4;
                    } else {
                        j4 = j6;
                        c0405b = c0405b3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            abstractC0070q = abstractC0070q2;
            j4 = j6;
        }
        long j8 = c3405u.f11578l;
        if (j8 == 16) {
            j8 = AbstractC3406v.f11584c;
        }
        C0826g c0826g = c3405u.f11579m;
        if (c0826g == null) {
            c0826g = C0826g.f3240b;
        }
        C1551J c1551j = c3405u.f11580n;
        if (c1551j == null) {
            c1551j = C1551J.f5357d;
        }
        AbstractC1849c abstractC1849c = c3405u.f11581o;
        if (abstractC1849c == null) {
            abstractC1849c = C1852f.f6426b;
        }
        C3405u c3405u2 = new C3405u(interfaceC0829j3, j4, c0065l2, c0063j2, c0064k2, abstractC0070q, str, j7, c0820a2, c0830k2, c0405b, j8, c0826g, c1551j, abstractC1849c);
        C3397m c3397m = c3382a.f11444b;
        int i5 = AbstractC3398n.f11497b;
        int i6 = c3397m.f11487a;
        long j9 = c3397m.f11489c;
        int i7 = 5;
        if (i6 == Integer.MIN_VALUE) {
            i6 = 5;
        }
        int i8 = c3397m.f11488b;
        if (i8 == 3) {
            int iOrdinal = enumC0914j.ordinal();
            if (iOrdinal == 0) {
                i7 = 4;
            } else if (iOrdinal != 1) {
                throw new C0017c();
            }
        } else if (i8 == Integer.MIN_VALUE) {
            int iOrdinal2 = enumC0914j.ordinal();
            if (iOrdinal2 == 0) {
                i7 = 1;
            } else {
                if (iOrdinal2 != 1) {
                    throw new C0017c();
                }
                i7 = 2;
            }
        } else {
            i7 = i8;
        }
        if (AbstractC1312d.m2355A(j9)) {
            j9 = AbstractC3398n.f11496a;
        }
        long j10 = j9;
        C0831l c0831l = c3397m.f11490d;
        if (c0831l == null) {
            c0831l = C0831l.f3248c;
        }
        C3399o c3399o = c3397m.f11491e;
        C0824e c0824e = c3397m.f11492f;
        int i9 = c3397m.f11493g;
        if (i9 == 0) {
            i9 = AbstractC1541a.f5332a;
        }
        int i10 = i9;
        int i11 = c3397m.f11494h;
        int i12 = i11 == Integer.MIN_VALUE ? 1 : i11;
        C0832m c0832m = c3397m.f11495i;
        if (c0832m == null) {
            c0832m = C0832m.f3251c;
        }
        return new C3382A(c3405u2, new C3397m(i6, i7, j10, c0831l, c3399o, c0824e, i10, i12, c0832m), c3382a.f11445c);
    }

    /* JADX INFO: renamed from: q */
    public static final long m4618q(float f, long j4) {
        return AbstractC1541a.m2825f(Math.max(0.0f, AbstractC1504a.m2714b(j4) - f), Math.max(0.0f, AbstractC1504a.m2715c(j4) - f));
    }

    /* JADX INFO: renamed from: r */
    public static LinkedHashMap m4619r(Map map) {
        AbstractC3284h.m5898e(map, "<this>");
        return new LinkedHashMap(map);
    }

    /* JADX INFO: renamed from: s */
    public static void m4620s(Parcel parcel, int i4, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iM4625x = m4625x(parcel, i4);
        parcel.writeBundle(bundle);
        m4626y(parcel, iM4625x);
    }

    /* JADX INFO: renamed from: t */
    public static void m4621t(Parcel parcel, int i4, Parcelable parcelable, int i5) {
        if (parcelable == null) {
            return;
        }
        int iM4625x = m4625x(parcel, i4);
        parcelable.writeToParcel(parcel, i5);
        m4626y(parcel, iM4625x);
    }

    /* JADX INFO: renamed from: u */
    public static void m4622u(Parcel parcel, int i4, String str) {
        if (str == null) {
            return;
        }
        int iM4625x = m4625x(parcel, i4);
        parcel.writeString(str);
        m4626y(parcel, iM4625x);
    }

    /* JADX INFO: renamed from: v */
    public static void m4623v(Parcel parcel, int i4, Parcelable[] parcelableArr, int i5) {
        if (parcelableArr == null) {
            return;
        }
        int iM4625x = m4625x(parcel, i4);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i5);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        m4626y(parcel, iM4625x);
    }

    /* JADX INFO: renamed from: w */
    public static void m4624w(Parcel parcel, int i4, List list) {
        if (list == null) {
            return;
        }
        int iM4625x = m4625x(parcel, i4);
        int size = list.size();
        parcel.writeInt(size);
        for (int i5 = 0; i5 < size; i5++) {
            Parcelable parcelable = (Parcelable) list.get(i5);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        m4626y(parcel, iM4625x);
    }

    /* JADX INFO: renamed from: x */
    public static int m4625x(Parcel parcel, int i4) {
        parcel.writeInt(i4 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX INFO: renamed from: y */
    public static void m4626y(Parcel parcel, int i4) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i4 - 4);
        parcel.writeInt(iDataPosition - i4);
        parcel.setDataPosition(iDataPosition);
    }

    /* JADX INFO: renamed from: z */
    public static void m4627z(Parcel parcel, int i4, int i5) {
        parcel.writeInt(i4 | (i5 << 16));
    }
}
