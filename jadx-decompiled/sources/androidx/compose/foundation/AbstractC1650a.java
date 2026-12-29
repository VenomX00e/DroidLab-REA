package androidx.compose.foundation;

import p000A.C0003d;
import p087T.InterfaceC1364l;
import p112a0.AbstractC1550I;
import p112a0.AbstractC1570n;
import p112a0.InterfaceC1552K;

/* JADX INFO: renamed from: androidx.compose.foundation.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1650a {
    /* JADX INFO: renamed from: a */
    public static InterfaceC1364l m3275a(InterfaceC1364l interfaceC1364l, AbstractC1550I abstractC1550I, C0003d c0003d, int i4) {
        InterfaceC1552K interfaceC1552K = c0003d;
        if ((i4 & 2) != 0) {
            interfaceC1552K = AbstractC1570n.f5392a;
        }
        return interfaceC1364l.mo2415d(new BackgroundElement(0L, abstractC1550I, interfaceC1552K, 1));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1364l m3276b(InterfaceC1364l interfaceC1364l, long j4, InterfaceC1552K interfaceC1552K) {
        return interfaceC1364l.mo2415d(new BackgroundElement(j4, null, interfaceC1552K, 2));
    }
}
