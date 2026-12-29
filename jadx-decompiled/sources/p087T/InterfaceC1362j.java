package p087T;

import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: T.j */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1362j extends InterfaceC1364l {
    @Override // p087T.InterfaceC1364l
    /* JADX INFO: renamed from: a */
    default Object mo2413a(Object obj, InterfaceC3206e interfaceC3206e) {
        return interfaceC3206e.mo63f(obj, this);
    }

    @Override // p087T.InterfaceC1364l
    /* JADX INFO: renamed from: c */
    default boolean mo2414c(InterfaceC3204c interfaceC3204c) {
        return ((Boolean) interfaceC3204c.mo64h(this)).booleanValue();
    }
}
