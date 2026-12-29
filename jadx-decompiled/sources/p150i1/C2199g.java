package p150i1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2199g extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public Iterator f7583m;

    /* JADX INFO: renamed from: n */
    public Object f7584n;

    /* JADX INFO: renamed from: o */
    public int f7585o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f7586p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ List f7587q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ArrayList f7588r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2199g(List list, ArrayList arrayList, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7587q = list;
        this.f7588r = arrayList;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2199g) mo584k(obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2199g c2199g = new C2199g(this.f7587q, this.f7588r, interfaceC2542c);
        c2199g.f7586p = obj;
        return c2199g;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        Iterator it;
        List list;
        int i4 = this.f7585o;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            obj = this.f7586p;
            it = this.f7587q.iterator();
            list = this.f7588r;
        } else if (i4 == 1) {
            Object obj2 = this.f7584n;
            Iterator it2 = this.f7583m;
            List list2 = (List) this.f7586p;
            AbstractC3457a.m6026U(obj);
            if (((Boolean) obj).booleanValue()) {
                list2.add(new C2197f(1, null));
                this.f7586p = list2;
                this.f7583m = it2;
                this.f7584n = null;
                this.f7585o = 2;
                throw null;
            }
            obj = obj2;
            it = it2;
            list = list2;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f7583m;
            list = (List) this.f7586p;
            AbstractC3457a.m6026U(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        }
        this.f7586p = list;
        this.f7583m = it;
        this.f7584n = obj;
        this.f7585o = 1;
        throw null;
    }
}
