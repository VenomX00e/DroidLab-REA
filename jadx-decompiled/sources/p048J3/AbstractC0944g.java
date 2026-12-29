package p048J3;

import java.util.ArrayList;
import p029F3.AbstractC0624y;
import p038H3.EnumC0768a;
import p038H3.InterfaceC0785r;
import p043I3.InterfaceC0879g;
import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p156j3.AbstractC2349l;
import p171m3.C2548i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J3.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0944g implements InterfaceC0954q {

    /* JADX INFO: renamed from: i */
    public final InterfaceC2547h f3668i;

    /* JADX INFO: renamed from: j */
    public final int f3669j;

    /* JADX INFO: renamed from: k */
    public final EnumC0768a f3670k;

    public AbstractC0944g(InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a) {
        this.f3668i = interfaceC2547h;
        this.f3669j = i4;
        this.f3670k = enumC0768a;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo1672a(InterfaceC0785r interfaceC0785r, InterfaceC2542c interfaceC2542c);

    /* JADX INFO: renamed from: b */
    public abstract AbstractC0944g mo1673b(InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a);

    /* JADX INFO: renamed from: c */
    public InterfaceC0879g mo1761c() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // p048J3.InterfaceC0954q
    /* JADX INFO: renamed from: j */
    public final InterfaceC0879g mo1642j(InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a) {
        InterfaceC2547h interfaceC2547h2 = this.f3668i;
        InterfaceC2547h interfaceC2547hMo1162o = interfaceC2547h.mo1162o(interfaceC2547h2);
        EnumC0768a enumC0768a2 = EnumC0768a.f3119i;
        EnumC0768a enumC0768a3 = this.f3670k;
        int i5 = this.f3669j;
        if (enumC0768a == enumC0768a2) {
            if (i5 != -3) {
                if (i4 == -3) {
                    i4 = i5;
                } else if (i5 != -2) {
                    if (i4 == -2) {
                        i4 = i5;
                    } else {
                        i4 += i5;
                        if (i4 < 0) {
                            i4 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            enumC0768a = enumC0768a3;
        }
        return (AbstractC3284h.m5894a(interfaceC2547hMo1162o, interfaceC2547h2) && i4 == i5 && enumC0768a == enumC0768a3) ? this : mo1673b(interfaceC2547hMo1162o, i4, enumC0768a);
    }

    @Override // p043I3.InterfaceC0879g
    /* JADX INFO: renamed from: q */
    public Object mo27q(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) {
        Object objM1203f = AbstractC0624y.m1203f(new C0942e(interfaceC0880h, this, null), interfaceC2542c);
        return objM1203f == EnumC2577a.f8847i ? objM1203f : C2246m.f7694a;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        C2548i c2548i = C2548i.f8781i;
        InterfaceC2547h interfaceC2547h = this.f3668i;
        if (interfaceC2547h != c2548i) {
            arrayList.add("context=" + interfaceC2547h);
        }
        int i4 = this.f3669j;
        if (i4 != -3) {
            arrayList.add("capacity=" + i4);
        }
        EnumC0768a enumC0768a = EnumC0768a.f3119i;
        EnumC0768a enumC0768a2 = this.f3670k;
        if (enumC0768a2 != enumC0768a) {
            arrayList.add("onBufferOverflow=" + enumC0768a2);
        }
        return getClass().getSimpleName() + '[' + AbstractC2349l.m4551W(arrayList, ", ", null, null, null, 62) + ']';
    }
}
