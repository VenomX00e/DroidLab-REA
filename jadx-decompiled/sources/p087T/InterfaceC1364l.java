package p087T;

import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: T.l */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1364l {
    /* JADX INFO: renamed from: a */
    Object mo2413a(Object obj, InterfaceC3206e interfaceC3206e);

    /* JADX INFO: renamed from: c */
    boolean mo2414c(InterfaceC3204c interfaceC3204c);

    /* JADX INFO: renamed from: d */
    default InterfaceC1364l mo2415d(InterfaceC1364l interfaceC1364l) {
        return interfaceC1364l == C1361i.f4901a ? this : new C1358f(this, interfaceC1364l);
    }
}
