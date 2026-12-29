package p191r0;

import android.view.View;
import androidx.lifecycle.EnumC1774n;
import androidx.lifecycle.InterfaceC1781u;
import androidx.lifecycle.InterfaceC1783w;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import p029F3.AbstractC0624y;
import p029F3.C0590g;
import p029F3.InterfaceC0588f;
import p035H.C0662E0;
import p035H.C0694V;
import p035H.C0736n0;
import p053K3.C0983c;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p216w3.C3295s;

/* JADX INFO: renamed from: r0.P0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2922P0 implements InterfaceC1781u {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0983c f10008i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0736n0 f10009j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0662E0 f10010k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C3295s f10011l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ View f10012m;

    public C2922P0(C0983c c0983c, C0736n0 c0736n0, C0662E0 c0662e0, C3295s c3295s, View view) {
        this.f10008i = c0983c;
        this.f10009j = c0736n0;
        this.f10010k = c0662e0;
        this.f10011l = c3295s;
        this.f10012m = view;
    }

    @Override // androidx.lifecycle.InterfaceC1781u
    /* JADX INFO: renamed from: b */
    public final void mo3574b(InterfaceC1783w interfaceC1783w, EnumC1774n enumC1774n) throws IllegalAccessException, InvocationTargetException {
        boolean z4;
        int i4 = AbstractC2916M0.f9995a[enumC1774n.ordinal()];
        InterfaceC0588f interfaceC0588fM1279t = null;
        if (i4 == 1) {
            AbstractC0624y.m1215r(this.f10008i, null, new C2920O0(this.f10011l, this.f10010k, interfaceC1783w, this, this.f10012m, null), 1);
            return;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                if (i4 != 4) {
                    return;
                }
                this.f10010k.m1278s();
                return;
            } else {
                C0662E0 c0662e0 = this.f10010k;
                synchronized (c0662e0.f2755b) {
                    c0662e0.f2770q = true;
                }
                return;
            }
        }
        C0736n0 c0736n0 = this.f10009j;
        if (c0736n0 != null) {
            C0694V c0694v = (C0694V) c0736n0.f2968k;
            synchronized (c0694v.f2884a) {
                try {
                    synchronized (c0694v.f2884a) {
                        z4 = c0694v.f2887d;
                    }
                    if (!z4) {
                        ArrayList arrayList = c0694v.f2885b;
                        c0694v.f2885b = c0694v.f2886c;
                        c0694v.f2886c = arrayList;
                        c0694v.f2887d = true;
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            ((InterfaceC2542c) arrayList.get(i5)).resumeWith(C2246m.f7694a);
                        }
                        arrayList.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0662E0 c0662e1 = this.f10010k;
        synchronized (c0662e1.f2755b) {
            if (c0662e1.f2770q) {
                c0662e1.f2770q = false;
                interfaceC0588fM1279t = c0662e1.m1279t();
            }
        }
        if (interfaceC0588fM1279t != null) {
            ((C0590g) interfaceC0588fM1279t).resumeWith(C2246m.f7694a);
        }
    }
}
