package androidx.compose.p116ui.graphics;

import p087T.InterfaceC1364l;
import p112a0.AbstractC1570n;
import p112a0.AbstractC1580x;
import p112a0.C1555N;
import p112a0.InterfaceC1552K;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1661a {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1364l m3297a(InterfaceC1364l interfaceC1364l, InterfaceC3204c interfaceC3204c) {
        return interfaceC1364l.mo2415d(new BlockGraphicsLayerElement(interfaceC3204c));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1364l m3298b(InterfaceC1364l interfaceC1364l, float f, float f4, float f5, InterfaceC1552K interfaceC1552K, int i4) {
        float f6 = (i4 & 1) != 0 ? 1.0f : f;
        float f7 = (i4 & 2) != 0 ? 1.0f : f4;
        float f8 = (i4 & 4) != 0 ? 1.0f : f5;
        long j4 = C1555N.f5372b;
        InterfaceC1552K interfaceC1552K2 = (i4 & 2048) != 0 ? AbstractC1570n.f5392a : interfaceC1552K;
        boolean z4 = (i4 & 4096) == 0;
        long j5 = AbstractC1580x.f5411a;
        return interfaceC1364l.mo2415d(new GraphicsLayerElement(f6, f7, f8, j4, interfaceC1552K2, z4, j5, j5));
    }
}
