package p087T;

import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: T.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1357e extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public static final C1357e f4896j = new C1357e(2);

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        String str = (String) obj;
        InterfaceC1362j interfaceC1362j = (InterfaceC1362j) obj2;
        if (str.length() == 0) {
            return interfaceC1362j.toString();
        }
        return str + ", " + interfaceC1362j;
    }
}
