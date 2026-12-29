package p177o0;

import java.util.Map;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: o0.z */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2660z extends InterfaceC0906b {
    EnumC0914j getLayoutDirection();

    /* JADX INFO: renamed from: o */
    boolean mo5109o();

    /* JADX INFO: renamed from: p0 */
    default InterfaceC2659y mo5110p0(int i4, int i5, Map map, InterfaceC3204c interfaceC3204c) {
        return mo5111w(i4, i5, map, interfaceC3204c);
    }

    /* JADX INFO: renamed from: w */
    InterfaceC2659y mo5111w(int i4, int i5, Map map, InterfaceC3204c interfaceC3204c);
}
