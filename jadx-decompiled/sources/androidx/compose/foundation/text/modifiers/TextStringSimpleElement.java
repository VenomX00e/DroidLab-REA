package androidx.compose.foundation.text.modifiers;

import p005B.AbstractC0025a;
import p010C.C0048d;
import p010C.C0053i;
import p011C0.InterfaceC0057d;
import p087T.AbstractC1363k;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2751P;
import p216w3.AbstractC3284h;
import p223y0.C3382A;
import p226y3.AbstractC3457a;

/* JADX INFO: loaded from: classes.dex */
public final class TextStringSimpleElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final String f5799a;

    /* JADX INFO: renamed from: b */
    public final C3382A f5800b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0057d f5801c;

    /* JADX INFO: renamed from: d */
    public final int f5802d;

    /* JADX INFO: renamed from: e */
    public final boolean f5803e;

    /* JADX INFO: renamed from: f */
    public final int f5804f;

    /* JADX INFO: renamed from: g */
    public final int f5805g;

    public TextStringSimpleElement(String str, C3382A c3382a, InterfaceC0057d interfaceC0057d, int i4, boolean z4, int i5, int i6) {
        this.f5799a = str;
        this.f5800b = c3382a;
        this.f5801c = interfaceC0057d;
        this.f5802d = i4;
        this.f5803e = z4;
        this.f5804f = i5;
        this.f5805g = i6;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C0053i c0053i = new C0053i();
        c0053i.f159v = this.f5799a;
        c0053i.f160w = this.f5800b;
        c0053i.f161x = this.f5801c;
        c0053i.f162y = this.f5802d;
        c0053i.f163z = this.f5803e;
        c0053i.f153A = this.f5804f;
        c0053i.f154B = this.f5805g;
        return c0053i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        textStringSimpleElement.getClass();
        return AbstractC3284h.m5894a(this.f5799a, textStringSimpleElement.f5799a) && AbstractC3284h.m5894a(this.f5800b, textStringSimpleElement.f5800b) && AbstractC3284h.m5894a(this.f5801c, textStringSimpleElement.f5801c) && this.f5802d == textStringSimpleElement.f5802d && this.f5803e == textStringSimpleElement.f5803e && this.f5804f == textStringSimpleElement.f5804f && this.f5805g == textStringSimpleElement.f5805g;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:0x0086 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        boolean z4;
        String str;
        String str2;
        boolean z5;
        C3382A c3382a;
        boolean z6;
        boolean z7;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z8;
        boolean z9;
        InterfaceC0057d interfaceC0057d;
        InterfaceC0057d interfaceC0057d2;
        int i8;
        int i9;
        C0053i c0053i = (C0053i) abstractC1363k;
        c0053i.getClass();
        C3382A c3382a2 = c0053i.f160w;
        boolean z10 = true;
        C3382A c3382a3 = this.f5800b;
        if (c3382a3 != c3382a2) {
            if (!c3382a3.f11443a.m5967b(c3382a2.f11443a)) {
                z4 = true;
            }
            str = c0053i.f159v;
            str2 = this.f5799a;
            if (AbstractC3284h.m5894a(str, str2)) {
                z5 = false;
            } else {
                c0053i.f159v = str2;
                c0053i.f158F = null;
                z5 = true;
            }
            c3382a = c0053i.f160w;
            if (c3382a != c3382a3) {
                if (AbstractC3284h.m5894a(c3382a.f11444b, c3382a3.f11444b) || !c3382a.f11443a.m5966a(c3382a3.f11443a)) {
                    z6 = false;
                }
                z7 = !z6;
                c0053i.f160w = c3382a3;
                i4 = c0053i.f154B;
                i5 = this.f5805g;
                if (i4 != i5) {
                    c0053i.f154B = i5;
                    z7 = true;
                }
                i6 = c0053i.f153A;
                i7 = this.f5804f;
                if (i6 != i7) {
                    c0053i.f153A = i7;
                    z7 = true;
                }
                z8 = c0053i.f163z;
                z9 = this.f5803e;
                if (z8 != z9) {
                    c0053i.f163z = z9;
                    z7 = true;
                }
                interfaceC0057d = c0053i.f161x;
                interfaceC0057d2 = this.f5801c;
                if (!AbstractC3284h.m5894a(interfaceC0057d, interfaceC0057d2)) {
                    c0053i.f161x = interfaceC0057d2;
                    z7 = true;
                }
                i8 = c0053i.f162y;
                i9 = this.f5802d;
                if (i8 == i9) {
                    z10 = z7;
                } else {
                    c0053i.f162y = i9;
                }
                if (z5 || z10) {
                    C0048d c0048dM137C0 = c0053i.m137C0();
                    String str3 = c0053i.f159v;
                    C3382A c3382a4 = c0053i.f160w;
                    InterfaceC0057d interfaceC0057d3 = c0053i.f161x;
                    int i10 = c0053i.f162y;
                    boolean z11 = c0053i.f163z;
                    int i11 = c0053i.f153A;
                    int i12 = c0053i.f154B;
                    c0048dM137C0.f127a = str3;
                    c0048dM137C0.f128b = c3382a4;
                    c0048dM137C0.f129c = interfaceC0057d3;
                    c0048dM137C0.f130d = i10;
                    c0048dM137C0.f131e = z11;
                    c0048dM137C0.f132f = i11;
                    c0048dM137C0.f133g = i12;
                    c0048dM137C0.f136j = null;
                    c0048dM137C0.f140n = null;
                    c0048dM137C0.f141o = null;
                    c0048dM137C0.f142p = AbstractC1541a.m2795A(0, 0, 0, 0);
                    c0048dM137C0.f138l = AbstractC3457a.m6040e(0, 0);
                    c0048dM137C0.f137k = false;
                }
                if (c0053i.f4914u) {
                    if (z5 || (z4 && c0053i.f157E != null)) {
                        AbstractC2739D.m5291o(c0053i);
                    }
                    if (z5 || z10) {
                        AbstractC2739D.m5290n(c0053i);
                        AbstractC2739D.m5289m(c0053i);
                    }
                    if (z4) {
                        AbstractC2739D.m5289m(c0053i);
                    }
                }
                return;
            }
            c3382a.getClass();
            z6 = true;
            z7 = !z6;
            c0053i.f160w = c3382a3;
            i4 = c0053i.f154B;
            i5 = this.f5805g;
            if (i4 != i5) {
                c0053i.f154B = i5;
                z7 = true;
            }
            i6 = c0053i.f153A;
            i7 = this.f5804f;
            if (i6 != i7) {
                c0053i.f153A = i7;
                z7 = true;
            }
            z8 = c0053i.f163z;
            z9 = this.f5803e;
            if (z8 != z9) {
                c0053i.f163z = z9;
                z7 = true;
            }
            interfaceC0057d = c0053i.f161x;
            interfaceC0057d2 = this.f5801c;
            if (!AbstractC3284h.m5894a(interfaceC0057d, interfaceC0057d2)) {
                c0053i.f161x = interfaceC0057d2;
                z7 = true;
            }
            i8 = c0053i.f162y;
            i9 = this.f5802d;
            if (i8 == i9) {
                z10 = z7;
            } else {
                c0053i.f162y = i9;
            }
            if (z5) {
                C0048d c0048dM137C1 = c0053i.m137C0();
                String str4 = c0053i.f159v;
                C3382A c3382a5 = c0053i.f160w;
                InterfaceC0057d interfaceC0057d4 = c0053i.f161x;
                int i13 = c0053i.f162y;
                boolean z12 = c0053i.f163z;
                int i14 = c0053i.f153A;
                int i15 = c0053i.f154B;
                c0048dM137C1.f127a = str4;
                c0048dM137C1.f128b = c3382a5;
                c0048dM137C1.f129c = interfaceC0057d4;
                c0048dM137C1.f130d = i13;
                c0048dM137C1.f131e = z12;
                c0048dM137C1.f132f = i14;
                c0048dM137C1.f133g = i15;
                c0048dM137C1.f136j = null;
                c0048dM137C1.f140n = null;
                c0048dM137C1.f141o = null;
                c0048dM137C1.f142p = AbstractC1541a.m2795A(0, 0, 0, 0);
                c0048dM137C1.f138l = AbstractC3457a.m6040e(0, 0);
                c0048dM137C1.f137k = false;
            } else {
                C0048d c0048dM137C2 = c0053i.m137C0();
                String str5 = c0053i.f159v;
                C3382A c3382a6 = c0053i.f160w;
                InterfaceC0057d interfaceC0057d5 = c0053i.f161x;
                int i16 = c0053i.f162y;
                boolean z13 = c0053i.f163z;
                int i17 = c0053i.f153A;
                int i18 = c0053i.f154B;
                c0048dM137C2.f127a = str5;
                c0048dM137C2.f128b = c3382a6;
                c0048dM137C2.f129c = interfaceC0057d5;
                c0048dM137C2.f130d = i16;
                c0048dM137C2.f131e = z13;
                c0048dM137C2.f132f = i17;
                c0048dM137C2.f133g = i18;
                c0048dM137C2.f136j = null;
                c0048dM137C2.f140n = null;
                c0048dM137C2.f141o = null;
                c0048dM137C2.f142p = AbstractC1541a.m2795A(0, 0, 0, 0);
                c0048dM137C2.f138l = AbstractC3457a.m6040e(0, 0);
                c0048dM137C2.f137k = false;
            }
            if (c0053i.f4914u) {
                return;
            }
            if (z5) {
                AbstractC2739D.m5291o(c0053i);
            } else {
                AbstractC2739D.m5291o(c0053i);
            }
            if (z5) {
                AbstractC2739D.m5290n(c0053i);
                AbstractC2739D.m5289m(c0053i);
            } else {
                AbstractC2739D.m5290n(c0053i);
                AbstractC2739D.m5289m(c0053i);
            }
            if (z4) {
                AbstractC2739D.m5289m(c0053i);
            }
        }
        c3382a3.getClass();
        z4 = false;
        str = c0053i.f159v;
        str2 = this.f5799a;
        if (AbstractC3284h.m5894a(str, str2)) {
            z5 = false;
        } else {
            c0053i.f159v = str2;
            c0053i.f158F = null;
            z5 = true;
        }
        c3382a = c0053i.f160w;
        if (c3382a != c3382a3) {
            if (AbstractC3284h.m5894a(c3382a.f11444b, c3382a3.f11444b)) {
            }
            z6 = false;
            z7 = !z6;
            c0053i.f160w = c3382a3;
            i4 = c0053i.f154B;
            i5 = this.f5805g;
            if (i4 != i5) {
                c0053i.f154B = i5;
                z7 = true;
            }
            i6 = c0053i.f153A;
            i7 = this.f5804f;
            if (i6 != i7) {
                c0053i.f153A = i7;
                z7 = true;
            }
            z8 = c0053i.f163z;
            z9 = this.f5803e;
            if (z8 != z9) {
                c0053i.f163z = z9;
                z7 = true;
            }
            interfaceC0057d = c0053i.f161x;
            interfaceC0057d2 = this.f5801c;
            if (!AbstractC3284h.m5894a(interfaceC0057d, interfaceC0057d2)) {
                c0053i.f161x = interfaceC0057d2;
                z7 = true;
            }
            i8 = c0053i.f162y;
            i9 = this.f5802d;
            if (i8 == i9) {
                z10 = z7;
            } else {
                c0053i.f162y = i9;
            }
            if (z5) {
                C0048d c0048dM137C3 = c0053i.m137C0();
                String str6 = c0053i.f159v;
                C3382A c3382a7 = c0053i.f160w;
                InterfaceC0057d interfaceC0057d6 = c0053i.f161x;
                int i19 = c0053i.f162y;
                boolean z14 = c0053i.f163z;
                int i110 = c0053i.f153A;
                int i111 = c0053i.f154B;
                c0048dM137C3.f127a = str6;
                c0048dM137C3.f128b = c3382a7;
                c0048dM137C3.f129c = interfaceC0057d6;
                c0048dM137C3.f130d = i19;
                c0048dM137C3.f131e = z14;
                c0048dM137C3.f132f = i110;
                c0048dM137C3.f133g = i111;
                c0048dM137C3.f136j = null;
                c0048dM137C3.f140n = null;
                c0048dM137C3.f141o = null;
                c0048dM137C3.f142p = AbstractC1541a.m2795A(0, 0, 0, 0);
                c0048dM137C3.f138l = AbstractC3457a.m6040e(0, 0);
                c0048dM137C3.f137k = false;
            } else {
                C0048d c0048dM137C4 = c0053i.m137C0();
                String str7 = c0053i.f159v;
                C3382A c3382a8 = c0053i.f160w;
                InterfaceC0057d interfaceC0057d7 = c0053i.f161x;
                int i112 = c0053i.f162y;
                boolean z15 = c0053i.f163z;
                int i113 = c0053i.f153A;
                int i114 = c0053i.f154B;
                c0048dM137C4.f127a = str7;
                c0048dM137C4.f128b = c3382a8;
                c0048dM137C4.f129c = interfaceC0057d7;
                c0048dM137C4.f130d = i112;
                c0048dM137C4.f131e = z15;
                c0048dM137C4.f132f = i113;
                c0048dM137C4.f133g = i114;
                c0048dM137C4.f136j = null;
                c0048dM137C4.f140n = null;
                c0048dM137C4.f141o = null;
                c0048dM137C4.f142p = AbstractC1541a.m2795A(0, 0, 0, 0);
                c0048dM137C4.f138l = AbstractC3457a.m6040e(0, 0);
                c0048dM137C4.f137k = false;
            }
            if (c0053i.f4914u) {
                return;
            }
            if (z5) {
                AbstractC2739D.m5291o(c0053i);
            } else {
                AbstractC2739D.m5291o(c0053i);
            }
            if (z5) {
                AbstractC2739D.m5290n(c0053i);
                AbstractC2739D.m5289m(c0053i);
            } else {
                AbstractC2739D.m5290n(c0053i);
                AbstractC2739D.m5289m(c0053i);
            }
            if (z4) {
                AbstractC2739D.m5289m(c0053i);
            }
        }
        c3382a.getClass();
        z6 = true;
        z7 = !z6;
        c0053i.f160w = c3382a3;
        i4 = c0053i.f154B;
        i5 = this.f5805g;
        if (i4 != i5) {
            c0053i.f154B = i5;
            z7 = true;
        }
        i6 = c0053i.f153A;
        i7 = this.f5804f;
        if (i6 != i7) {
            c0053i.f153A = i7;
            z7 = true;
        }
        z8 = c0053i.f163z;
        z9 = this.f5803e;
        if (z8 != z9) {
            c0053i.f163z = z9;
            z7 = true;
        }
        interfaceC0057d = c0053i.f161x;
        interfaceC0057d2 = this.f5801c;
        if (!AbstractC3284h.m5894a(interfaceC0057d, interfaceC0057d2)) {
            c0053i.f161x = interfaceC0057d2;
            z7 = true;
        }
        i8 = c0053i.f162y;
        i9 = this.f5802d;
        if (i8 == i9) {
            z10 = z7;
        } else {
            c0053i.f162y = i9;
        }
        if (z5) {
            C0048d c0048dM137C5 = c0053i.m137C0();
            String str8 = c0053i.f159v;
            C3382A c3382a9 = c0053i.f160w;
            InterfaceC0057d interfaceC0057d8 = c0053i.f161x;
            int i115 = c0053i.f162y;
            boolean z16 = c0053i.f163z;
            int i116 = c0053i.f153A;
            int i117 = c0053i.f154B;
            c0048dM137C5.f127a = str8;
            c0048dM137C5.f128b = c3382a9;
            c0048dM137C5.f129c = interfaceC0057d8;
            c0048dM137C5.f130d = i115;
            c0048dM137C5.f131e = z16;
            c0048dM137C5.f132f = i116;
            c0048dM137C5.f133g = i117;
            c0048dM137C5.f136j = null;
            c0048dM137C5.f140n = null;
            c0048dM137C5.f141o = null;
            c0048dM137C5.f142p = AbstractC1541a.m2795A(0, 0, 0, 0);
            c0048dM137C5.f138l = AbstractC3457a.m6040e(0, 0);
            c0048dM137C5.f137k = false;
        } else {
            C0048d c0048dM137C6 = c0053i.m137C0();
            String str9 = c0053i.f159v;
            C3382A c3382a10 = c0053i.f160w;
            InterfaceC0057d interfaceC0057d9 = c0053i.f161x;
            int i118 = c0053i.f162y;
            boolean z17 = c0053i.f163z;
            int i119 = c0053i.f153A;
            int i1110 = c0053i.f154B;
            c0048dM137C6.f127a = str9;
            c0048dM137C6.f128b = c3382a10;
            c0048dM137C6.f129c = interfaceC0057d9;
            c0048dM137C6.f130d = i118;
            c0048dM137C6.f131e = z17;
            c0048dM137C6.f132f = i119;
            c0048dM137C6.f133g = i1110;
            c0048dM137C6.f136j = null;
            c0048dM137C6.f140n = null;
            c0048dM137C6.f141o = null;
            c0048dM137C6.f142p = AbstractC1541a.m2795A(0, 0, 0, 0);
            c0048dM137C6.f138l = AbstractC3457a.m6040e(0, 0);
            c0048dM137C6.f137k = false;
        }
        if (c0053i.f4914u) {
            return;
        }
        if (z5) {
            AbstractC2739D.m5291o(c0053i);
        } else {
            AbstractC2739D.m5291o(c0053i);
        }
        if (z5) {
            AbstractC2739D.m5290n(c0053i);
            AbstractC2739D.m5289m(c0053i);
        } else {
            AbstractC2739D.m5290n(c0053i);
            AbstractC2739D.m5289m(c0053i);
        }
        if (z4) {
            AbstractC2739D.m5289m(c0053i);
        }
    }

    public final int hashCode() {
        return (((AbstractC1489d.m2662l(AbstractC0025a.m40b(this.f5802d, (this.f5801c.hashCode() + ((this.f5800b.hashCode() + (this.f5799a.hashCode() * 31)) * 31)) * 31, 31), 31, this.f5803e) + this.f5804f) * 31) + this.f5805g) * 31;
    }
}
