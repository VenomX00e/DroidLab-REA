package androidx.compose.p116ui.layout;

import p087T.InterfaceC1364l;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3207f;

/* JADX INFO: renamed from: androidx.compose.ui.layout.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1665a {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1364l m3302a(InterfaceC3207f interfaceC3207f) {
        return new LayoutElement(interfaceC3207f);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1364l m3303b(InterfaceC3204c interfaceC3204c) {
        return new OnGloballyPositionedElement(interfaceC3204c);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1364l m3304c(InterfaceC1364l interfaceC1364l, InterfaceC3204c interfaceC3204c) {
        return interfaceC1364l.mo2415d(new OnSizeChangedModifier(interfaceC3204c));
    }
}
