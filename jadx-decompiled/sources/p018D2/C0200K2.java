package p018D2;

import com.lightsourcelabs.droidlab.ambient.StandByActivity;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p009B3.C0044d;
import p019D3.AbstractC0388i;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p029F3.C0587e0;
import p029F3.C0614s;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0596j;
import p035H.C0724h0;
import p035H.C0741q;
import p048J3.C0957t;
import p053K3.C0997q;
import p152i3.C2239f;
import p152i3.C2246m;
import p159k1.C2412i;
import p171m3.InterfaceC2545f;
import p171m3.InterfaceC2546g;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.K2 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0200K2 implements InterfaceC3206e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f637i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f638j;

    public /* synthetic */ C0200K2(int i4, Object obj) {
        this.f637i = i4;
        this.f638j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x015c A[LOOP:1: B:56:0x012b->B:67:0x015c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0192 A[LOOP:3: B:71:0x0163->B:82:0x0192, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cb  */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x0046, please report this as an issue */
    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        Object next;
        String str;
        C2239f c2239f;
        String str2;
        Object next2;
        String str3;
        String str4;
        InterfaceC0574W interfaceC0574W = null;
        switch (this.f637i) {
            case 0:
                StandByActivity standByActivity = (StandByActivity) this.f638j;
                C0741q c0741q = (C0741q) obj;
                if ((((Integer) obj2).intValue() & 3) == 2) {
                    boolean z4 = StandByActivity.f6900F;
                    if (c0741q.m1429A()) {
                        c0741q.m1442O();
                    } else {
                        AbstractC0388i.m938j(standByActivity.f6903D, c0741q, 0);
                    }
                } else {
                    AbstractC0388i.m938j(standByActivity.f6903D, c0741q, 0);
                }
                return C2246m.f7694a;
            case 1:
                List list = (List) this.f638j;
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                AbstractC3284h.m5898e(charSequence, "$this$DelimitedRangesSequence");
                if (list.size() == 1) {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str5 = (String) list.get(0);
                    int iM1017p0 = AbstractC0437g.m1017p0(charSequence, str5, iIntValue, false, 4);
                    if (iM1017p0 < 0) {
                        c2239f = null;
                    } else {
                        c2239f = new C2239f(Integer.valueOf(iM1017p0), str5);
                    }
                } else {
                    int i4 = iIntValue >= 0 ? iIntValue : 0;
                    int i5 = new C0044d(i4, charSequence.length(), 1).f108j;
                    if (charSequence instanceof String) {
                        if (i4 > i5) {
                            c2239f = null;
                        } else {
                            int i6 = i4;
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        c2239f = new C2239f(Integer.valueOf(i6), str3);
                                    } else if (i6 != i5) {
                                        i6++;
                                    } else {
                                        c2239f = null;
                                    }
                                } while (!AbstractC0444n.m1032Z(0, i6, str4.length(), str4, (String) charSequence, false));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    c2239f = new C2239f(Integer.valueOf(i6), str3);
                                } else if (i6 != i5) {
                                    i6++;
                                } else {
                                    c2239f = null;
                                }
                            }
                        }
                    } else if (i4 > i5) {
                        c2239f = null;
                    } else {
                        int i7 = i4;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    c2239f = new C2239f(Integer.valueOf(i7), str);
                                } else if (i7 != i5) {
                                    i7++;
                                } else {
                                    c2239f = null;
                                }
                            } while (!AbstractC0437g.m1020s0(str2, 0, charSequence, i7, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                c2239f = new C2239f(Integer.valueOf(i7), str);
                            } else if (i7 != i5) {
                                i7++;
                            } else {
                                c2239f = null;
                            }
                        }
                    }
                }
                if (c2239f != null) {
                    return new C2239f(c2239f.f7683i, Integer.valueOf(((String) c2239f.f7684j).length()));
                }
                return null;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                char[] cArr = (char[]) this.f638j;
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                AbstractC3284h.m5898e(charSequence2, "$this$DelimitedRangesSequence");
                int iM1018q0 = AbstractC0437g.m1018q0(charSequence2, cArr, iIntValue2, false);
                if (iM1018q0 < 0) {
                    return null;
                }
                return new C2239f(Integer.valueOf(iM1018q0), 1);
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C0724h0 c0724h0 = (C0724h0) this.f638j;
                c0724h0.m1411h(AbstractC3457a.m6058o((((Float) obj2).floatValue() / 1400.0f) + c0724h0.m1410g(), 0.0f, 0.85f));
                return C2246m.f7694a;
            default:
                C0957t c0957t = (C0957t) this.f638j;
                int iIntValue3 = ((Integer) obj).intValue();
                InterfaceC2545f interfaceC2545f = (InterfaceC2545f) obj2;
                InterfaceC2546g key = interfaceC2545f.getKey();
                InterfaceC2545f interfaceC2545fMo1163s = c0957t.f3699m.mo1163s(key);
                if (key == C0614s.f2590j) {
                    InterfaceC0574W interfaceC0574W2 = (InterfaceC0574W) interfaceC2545fMo1163s;
                    InterfaceC0574W parent = (InterfaceC0574W) interfaceC2545f;
                    while (parent != null) {
                        if (parent != interfaceC0574W2 && (parent instanceof C0997q)) {
                            InterfaceC0596j interfaceC0596j = (InterfaceC0596j) C0587e0.f2559j.get((C0997q) parent);
                            parent = interfaceC0596j != null ? interfaceC0596j.getParent() : null;
                        } else {
                            interfaceC0574W = parent;
                            if (interfaceC0574W == interfaceC0574W2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC0574W + ", expected child of " + interfaceC0574W2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (interfaceC0574W2 != null) {
                                iIntValue3++;
                            }
                        }
                    }
                    if (interfaceC0574W == interfaceC0574W2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC0574W + ", expected child of " + interfaceC0574W2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (interfaceC0574W2 != null) {
                        iIntValue3++;
                    }
                } else if (interfaceC2545f != interfaceC2545fMo1163s) {
                    iIntValue3 = Integer.MIN_VALUE;
                } else {
                    iIntValue3++;
                }
                return Integer.valueOf(iIntValue3);
        }
    }
}
