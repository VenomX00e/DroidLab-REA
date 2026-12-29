package p195s;

import java.util.ArrayList;
import p107Z.C1506c;
import p152i3.C2246m;
import p156j3.AbstractC2349l;
import p158k0.C2388g;
import p158k0.C2393l;
import p158k0.C2394m;
import p158k0.C2401t;
import p158k0.EnumC2389h;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2671h;
import p199t.AbstractC3141x0;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3044k extends AbstractC2671h implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public int f10433k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f10434l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C3046m f10435m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3044k(C3046m c3046m, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f10435m = c3046m;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3044k) mo584k((C2401t) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3044k c3044k = new C3044k(this.f10435m, interfaceC2542c);
        c3044k.f10434l = obj;
        return c3044k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        if (r13 == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r13 == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        return r4;
     */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0057 -> B:17:0x005a). Please report as a decompilation issue!!! */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        C2401t c2401t;
        Object obj2;
        int i4 = this.f10433k;
        C3046m c3046m = this.f10435m;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 != 0) {
            if (i4 == 1) {
                c2401t = (C2401t) this.f10434l;
                AbstractC3457a.m6026U(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2401t = (C2401t) this.f10434l;
                AbstractC3457a.m6026U(obj);
            }
            ?? r13 = ((C2388g) obj).f8298a;
            ArrayList arrayList = new ArrayList(r13.size());
            int size = r13.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                Object obj3 = r13.get(i6);
                if (((C2394m) obj3).f8310d) {
                    arrayList.add(obj3);
                }
            }
            int size2 = arrayList.size();
            while (true) {
                if (i5 >= size2) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList.get(i5);
                long j4 = ((C2394m) obj2).f8307a;
                C2393l c2393l = c3046m.f10445o;
                if (c2393l != null && j4 == c2393l.f8306a) {
                    break;
                }
                i5++;
            }
            C2394m c2394m = (C2394m) obj2;
            if (c2394m == null) {
                c2394m = (C2394m) AbstractC2349l.m4548T(arrayList);
            }
            if (c2394m != null) {
                c3046m.f10445o = new C2393l(c2394m.f8307a);
                c3046m.f10439i = new C1506c(c2394m.f8309c);
            }
            if (arrayList.isEmpty()) {
                c3046m.f10445o = null;
                return C2246m.f7694a;
            }
            this.f10434l = c2401t;
            this.f10433k = 2;
            obj = c2401t.m4723b(EnumC2389h.f8301j, this);
        } else {
            AbstractC3457a.m6026U(obj);
            c2401t = (C2401t) this.f10434l;
            this.f10434l = c2401t;
            this.f10433k = 1;
            obj = AbstractC3141x0.m5770a(c2401t, (2 & 1) != 0, EnumC2389h.f8301j, this);
        }
        C2394m c2394m2 = (C2394m) obj;
        c3046m.f10445o = new C2393l(c2394m2.f8307a);
        c3046m.f10439i = new C1506c(c2394m2.f8309c);
        this.f10434l = c2401t;
        this.f10433k = 2;
        obj = c2401t.m4723b(EnumC2389h.f8301j, this);
    }
}
