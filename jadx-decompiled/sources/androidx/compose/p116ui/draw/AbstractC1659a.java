package androidx.compose.p116ui.draw;

import p087T.C1356d;
import p087T.InterfaceC1364l;
import p134f0.C2081a;
import p177o0.C2618A;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: androidx.compose.ui.draw.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1659a {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1364l m3292a(InterfaceC1364l interfaceC1364l, InterfaceC3204c interfaceC3204c) {
        return interfaceC1364l.mo2415d(new DrawBehindElement(interfaceC3204c));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1364l m3293b(InterfaceC1364l interfaceC1364l, C2081a c2081a, C1356d c1356d, C2618A c2618a) {
        return interfaceC1364l.mo2415d(new PainterElement(c2081a, c1356d, c2618a));
    }
}
