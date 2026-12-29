package p003A2;

import java.util.Map;
import p008B2.C0037e;
import p225y2.C3451b;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3454e;

/* JADX INFO: renamed from: A2.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0018a implements InterfaceC3453d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40a;

    @Override // p225y2.InterfaceC3450a
    /* JADX INFO: renamed from: a */
    public final void mo11a(Object obj, Object obj2) {
        switch (this.f40a) {
            case 0:
                throw new C3451b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC3454e interfaceC3454e = (InterfaceC3454e) obj2;
                interfaceC3454e.mo31b(C0037e.f86g, entry.getKey());
                interfaceC3454e.mo31b(C0037e.f87h, entry.getValue());
                return;
            default:
                throw new C3451b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
