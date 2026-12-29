package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p005B.AbstractC0025a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1934e0 extends AbstractC1985v0 {
    private static final C1934e0 zzb;
    private InterfaceC1997z0 zzd = C1901P0.f6599m;

    static {
        C1934e0 c1934e0 = new C1934e0();
        zzb = c1934e0;
        AbstractC1985v0.m4054k(C1934e0.class, c1934e0);
    }

    /* JADX INFO: renamed from: n */
    public static C1931d0 m3965n() {
        return (C1931d0) zzb.m4056f();
    }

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
    /* JADX INFO: renamed from: o */
    public static void m3966o(C1934e0 c1934e0, ArrayList arrayList) {
        InterfaceC1997z0 interfaceC1997z0 = c1934e0.zzd;
        if (!((AbstractC1946i0) interfaceC1997z0).f6654i) {
            int size = interfaceC1997z0.size();
            c1934e0.zzd = interfaceC1997z0.mo3874a(size + size);
        }
        List list = c1934e0.zzd;
        Charset charset = AbstractC1861A0.f6498a;
        int size2 = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size2);
        } else if (list instanceof C1901P0) {
            C1901P0 c1901p0 = (C1901P0) list;
            int i4 = ((C1901P0) list).f6601k + size2;
            int length = c1901p0.f6600j.length;
            if (i4 > length) {
                if (length != 0) {
                    while (length < i4) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    c1901p0.f6600j = Arrays.copyOf(c1901p0.f6600j, length);
                } else {
                    c1901p0.f6600j = new Object[Math.max(i4, 10)];
                }
            }
        }
        int size3 = list.size();
        int size4 = arrayList.size();
        for (int i5 = 0; i5 < size4; i5++) {
            Object obj = arrayList.get(i5);
            if (obj == null) {
                String strM46h = AbstractC0025a.m46h(list.size() - size3, "Element at index ", " is null.");
                int size5 = list.size();
                while (true) {
                    size5--;
                    if (size5 < size3) {
                        throw new NullPointerException(strM46h);
                    }
                    list.remove(size5);
                }
            } else {
                list.add(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C1928c0.class});
        }
        if (i5 == 3) {
            return new C1934e0();
        }
        if (i5 == 4) {
            return new C1931d0(zzb);
        }
        if (i5 == 5) {
            return zzb;
        }
        throw null;
    }
}
