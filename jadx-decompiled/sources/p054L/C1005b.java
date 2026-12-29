package p054L;

import java.util.Collection;
import java.util.List;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: L.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1005b extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3814j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Collection f3815k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1005b(int i4, Collection collection) {
        super(1);
        this.f3814j = i4;
        this.f3815k = collection;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f3814j) {
            case 0:
                return Boolean.valueOf(this.f3815k.contains(obj));
            case 1:
                return Boolean.valueOf(this.f3815k.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.f3815k));
        }
    }
}
