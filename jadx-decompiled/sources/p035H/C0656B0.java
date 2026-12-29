package p035H;

import java.util.List;
import p008B2.C0039g;
import p013C2.C0090P;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0620v;
import p043I3.C0870Q;
import p048J3.AbstractC0940c;
import p049K.InterfaceC0965b;
import p053K3.C1000t;
import p057M.C1036c;
import p062N.C1099a;
import p062N.C1100b;
import p066O.C1120b;
import p079R.AbstractC1298p;
import p079R.C1296n;
import p152i3.C2246m;
import p156j3.AbstractC2349l;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H.B0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0656B0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C0090P f2723m;

    /* JADX INFO: renamed from: n */
    public int f2724n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f2725o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0662E0 f2726p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C0660D0 f2727q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ InterfaceC0705a0 f2728r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0656B0(C0662E0 c0662e0, C0660D0 c0660d0, InterfaceC0705a0 interfaceC0705a0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2726p = c0662e0;
        this.f2727q = c0660d0;
        this.f2728r = interfaceC0705a0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0656B0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0656B0 c0656b0 = new C0656B0(this.f2726p, this.f2727q, this.f2728r, interfaceC2542c);
        c0656b0.f2725o = obj;
        return c0656b0;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x011b A[Catch: all -> 0x011e, TryCatch #6 {all -> 0x011e, blocks: (B:55:0x0117, B:57:0x011b, B:60:0x0120), top: B:104:0x0117 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0141 A[Catch: all -> 0x0144, TryCatch #1 {all -> 0x0144, blocks: (B:71:0x013d, B:73:0x0141, B:76:0x0146), top: B:96:0x013d }] */
    /* JADX WARN: Code duplicated, block: B:96:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.Collection] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        InterfaceC0574W interfaceC0574WM1209l;
        C0870Q c0870q;
        Object obj2;
        C1100b c1100b;
        C0090P c0090p;
        List listM1282w;
        C0662E0 c0662e0;
        C0662E0 c0662e1;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        int i4 = this.f2724n;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0090p = this.f2723m;
            interfaceC0574WM1209l = (InterfaceC0574W) this.f2725o;
            try {
                AbstractC3457a.m6026U(obj);
                c0090p.m174c();
                c0662e1 = this.f2726p;
                synchronized (c0662e1.f2755b) {
                    try {
                        if (c0662e1.f2756c == interfaceC0574WM1209l) {
                            c0662e1.f2756c = null;
                        }
                        c0662e1.m1279t();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C0870Q c0870q2 = C0662E0.f2752v;
                C0702Z.m1361b(this.f2726p.f2774u);
                return C2246m.f7694a;
            } catch (Throwable th2) {
                th = th2;
                c0090p.m174c();
                c0662e0 = this.f2726p;
                synchronized (c0662e0.f2755b) {
                    try {
                        if (c0662e0.f2756c == interfaceC0574WM1209l) {
                            c0662e0.f2756c = null;
                        }
                        c0662e0.m1279t();
                        C0870Q c0870q3 = C0662E0.f2752v;
                        C0702Z.m1361b(this.f2726p.f2774u);
                        throw th;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        AbstractC3457a.m6026U(obj);
        interfaceC0574WM1209l = AbstractC0624y.m1209l(((InterfaceC0620v) this.f2725o).mo1127h());
        C0662E0 c0662e2 = this.f2726p;
        synchronized (c0662e2.f2755b) {
            Throwable th4 = c0662e2.f2757d;
            if (th4 != null) {
                throw th4;
            }
            if (((EnumC0754w0) c0662e2.f2771r.getValue()).compareTo(EnumC0754w0.f3076j) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (c0662e2.f2756c != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            c0662e2.f2756c = interfaceC0574WM1209l;
            c0662e2.m1279t();
        }
        C0654A0 c0654a0 = new C0654A0(0, this.f2726p);
        C0039g c0039g = AbstractC1298p.f4704a;
        AbstractC1298p.m2307f(C1296n.f4700l);
        synchronized (AbstractC1298p.f4705b) {
            AbstractC1298p.f4710g = AbstractC2349l.m4555a0(AbstractC1298p.f4710g, c0654a0);
        }
        C0090P c0090p2 = new C0090P(3, c0654a0);
        C0870Q c0870q4 = C0662E0.f2752v;
        C0702Z c0702z = this.f2726p.f2774u;
        do {
            c0870q = C0662E0.f2752v;
            obj2 = (InterfaceC0965b) c0870q.getValue();
            c1100b = (C1100b) obj2;
            C1120b c1120b = C1120b.f4135a;
            C1036c c1036c = c1100b.f4093k;
            if (!c1036c.containsKey(c0702z)) {
                if (c1100b.isEmpty()) {
                    c1100b = new C1100b(c0702z, c0702z, c1036c.m1903a(c0702z, new C1099a(c1120b, c1120b)));
                } else {
                    Object obj3 = c1100b.f4092j;
                    Object obj4 = c1036c.get(obj3);
                    AbstractC3284h.m5895b(obj4);
                    c1100b = new C1100b(c1100b.f4091i, c0702z, c1036c.m1903a(obj3, new C1099a(((C1099a) obj4).f4088a, c0702z)).m1903a(c0702z, new C1099a(obj3, c1120b)));
                }
            }
            if (obj2 == c1100b) {
                break;
            }
            C1000t c1000t = AbstractC0940c.f3660b;
            if (obj2 == null) {
                obj2 = c1000t;
            }
        } while (!c0870q.m1671g(obj2, c1100b));
        try {
            C0662E0 c0662e3 = this.f2726p;
            synchronized (c0662e3.f2755b) {
                listM1282w = c0662e3.m1282w();
            }
            int size = listM1282w.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((C0753w) listM1282w.get(i5)).m1521q();
            }
            C0760z0 c0760z0 = new C0760z0(this.f2727q, this.f2728r, null);
            this.f2725o = interfaceC0574WM1209l;
            this.f2723m = c0090p2;
            this.f2724n = 1;
            if (AbstractC0624y.m1203f(c0760z0, this) == enumC2577a) {
                return enumC2577a;
            }
            c0090p = c0090p2;
            c0090p.m174c();
            c0662e1 = this.f2726p;
            synchronized (c0662e1.f2755b) {
                if (c0662e1.f2756c == interfaceC0574WM1209l) {
                    c0662e1.f2756c = null;
                }
                c0662e1.m1279t();
                C0870Q c0870q5 = C0662E0.f2752v;
                C0702Z.m1361b(this.f2726p.f2774u);
                return C2246m.f7694a;
            }
        } catch (Throwable th5) {
            th = th5;
            c0090p = c0090p2;
            c0090p.m174c();
            c0662e0 = this.f2726p;
            synchronized (c0662e0.f2755b) {
                if (c0662e0.f2756c == interfaceC0574WM1209l) {
                    c0662e0.f2756c = null;
                }
                c0662e0.m1279t();
            }
            C0870Q c0870q6 = C0662E0.f2752v;
            C0702Z.m1361b(this.f2726p.f2774u);
            throw th;
        }
    }
}
