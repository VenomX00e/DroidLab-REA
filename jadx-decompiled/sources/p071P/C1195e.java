package p071P;

import p035H.AbstractC0746s0;
import p035H.InterfaceC0715d1;
import p035H.InterfaceC0740p0;
import p057M.C1036c;
import p057M.C1046m;

/* JADX INFO: renamed from: P.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1195e extends C1036c implements InterfaceC0740p0 {

    /* JADX INFO: renamed from: l */
    public static final C1195e f4449l = new C1195e(C1046m.f3903e, 0);

    @Override // p057M.C1036c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0746s0) {
            return super.containsKey((AbstractC0746s0) obj);
        }
        return false;
    }

    @Override // p156j3.AbstractC2343f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC0715d1) {
            return super.containsValue((InterfaceC0715d1) obj);
        }
        return false;
    }

    @Override // p057M.C1036c, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC0746s0) {
            return (InterfaceC0715d1) super.get((AbstractC0746s0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC0746s0) ? obj2 : (InterfaceC0715d1) super.getOrDefault((AbstractC0746s0) obj, (InterfaceC0715d1) obj2);
    }
}
