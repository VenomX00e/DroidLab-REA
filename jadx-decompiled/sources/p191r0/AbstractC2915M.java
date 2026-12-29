package p191r0;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.C1746J;
import com.lightsourcelabs.droidlab.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p011C0.C0058e;
import p035H.AbstractC0746s0;
import p035H.C0655B;
import p035H.C0702Z;
import p035H.C0709b1;
import p035H.C0713d;
import p035H.C0721g;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0748t0;
import p035H.C0752v0;
import p035H.InterfaceC0717e0;
import p058M0.C1062m;
import p071P.AbstractC1197g;
import p075Q.AbstractC1256m;
import p075Q.C1255l;
import p075Q.InterfaceC1254k;
import p152i3.C2246m;
import p196s1.AbstractC3061b;
import p205u0.C3172a;
import p205u0.C3173b;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p229z1.C3493e;
import p229z1.InterfaceC3494f;

/* JADX INFO: renamed from: r0.M */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2915M {

    /* JADX INFO: renamed from: a */
    public static final C0655B f9989a = new C0655B(C2907I.f9959k);

    /* JADX INFO: renamed from: b */
    public static final C0709b1 f9990b = new C0709b1(C2907I.f9960l);

    /* JADX INFO: renamed from: c */
    public static final C0709b1 f9991c = new C0709b1(C2907I.f9961m);

    /* JADX INFO: renamed from: d */
    public static final C0709b1 f9992d = new C0709b1(C2907I.f9962n);

    /* JADX INFO: renamed from: e */
    public static final C0709b1 f9993e = new C0709b1(C2907I.f9963o);

    /* JADX INFO: renamed from: f */
    public static final C0709b1 f9994f = new C0709b1(C2907I.f9964p);

    /* JADX INFO: renamed from: a */
    public static final void m5579a(C2974r c2974r, InterfaceC3206e interfaceC3206e, C0741q c0741q, int i4) {
        InterfaceC0717e0 interfaceC0717e0;
        boolean z4;
        c0741q.m1447T(1396852028);
        int i5 = 19;
        if ((((c0741q.m1467i(c2974r) ? 4 : 2) | i4 | (c0741q.m1467i(interfaceC3206e) ? 32 : 16)) & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            Context context = c2974r.getContext();
            Object objM1438J = c0741q.m1438J();
            Object obj = C0733m.f2959a;
            if (objM1438J == obj) {
                objM1438J = C0713d.m1369G(new Configuration(context.getResources().getConfiguration()), C0702Z.f2914n);
                c0741q.m1457b0(objM1438J);
            }
            InterfaceC0717e0 interfaceC0717e1 = (InterfaceC0717e0) objM1438J;
            Object objM1438J2 = c0741q.m1438J();
            if (objM1438J2 == obj) {
                objM1438J2 = new C0058e(i5, interfaceC0717e1);
                c0741q.m1457b0(objM1438J2);
            }
            c2974r.setConfigurationChangeObserver((InterfaceC3204c) objM1438J2);
            Object objM1438J3 = c0741q.m1438J();
            if (objM1438J3 == obj) {
                objM1438J3 = new C2926S();
                c0741q.m1457b0(objM1438J3);
            }
            C2926S c2926s = (C2926S) objM1438J3;
            C2962l viewTreeOwners = c2974r.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            InterfaceC3494f interfaceC3494f = viewTreeOwners.f10140b;
            Object objM1438J4 = c0741q.m1438J();
            if (objM1438J4 == obj) {
                Object parent = c2974r.getParent();
                AbstractC3284h.m5896c(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                LinkedHashMap linkedHashMap = null;
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = InterfaceC1254k.class.getSimpleName() + ':' + strValueOf;
                C3493e savedStateRegistry = interfaceC3494f.getSavedStateRegistry();
                Bundle bundleM6117a = savedStateRegistry.m6117a(str);
                if (bundleM6117a != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleM6117a.keySet()) {
                        ArrayList parcelableArrayList = bundleM6117a.getParcelableArrayList(str2);
                        AbstractC3284h.m5896c(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                        linkedHashMap.put(str2, parcelableArrayList);
                        interfaceC0717e1 = interfaceC0717e1;
                    }
                }
                interfaceC0717e0 = interfaceC0717e1;
                C2964m c2964m = C2964m.f10152n;
                C0709b1 c0709b1 = AbstractC1256m.f4594a;
                C1255l c1255l = new C1255l(linkedHashMap, c2964m);
                try {
                    savedStateRegistry.m6119c(str, new C1746J(2, c1255l));
                    z4 = true;
                } catch (IllegalArgumentException unused) {
                    z4 = false;
                }
                Object c2947d0 = new C2947d0(c1255l, new C2949e0(z4, savedStateRegistry, str));
                c0741q.m1457b0(c2947d0);
                objM1438J4 = c2947d0;
            } else {
                interfaceC0717e0 = interfaceC0717e1;
            }
            Object obj2 = (C2947d0) objM1438J4;
            boolean zM1467i = c0741q.m1467i(obj2);
            Object objM1438J5 = c0741q.m1438J();
            if (zM1467i || objM1438J5 == obj) {
                objM1438J5 = new C0058e(20, obj2);
                c0741q.m1457b0(objM1438J5);
            }
            C0713d.m1383c(C2246m.f7694a, (InterfaceC3204c) objM1438J5, c0741q);
            Configuration configuration = (Configuration) interfaceC0717e0.getValue();
            Object objM1438J6 = c0741q.m1438J();
            if (objM1438J6 == obj) {
                objM1438J6 = new C3172a();
                c0741q.m1457b0(objM1438J6);
            }
            C3172a c3172a = (C3172a) objM1438J6;
            Object objM1438J7 = c0741q.m1438J();
            Object obj3 = objM1438J7;
            if (objM1438J7 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                c0741q.m1457b0(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object objM1438J8 = c0741q.m1438J();
            if (objM1438J8 == obj) {
                objM1438J8 = new ComponentCallbacks2C2911K(configuration3, c3172a);
                c0741q.m1457b0(objM1438J8);
            }
            ComponentCallbacks2C2911K componentCallbacks2C2911K = (ComponentCallbacks2C2911K) objM1438J8;
            boolean zM1467i2 = c0741q.m1467i(context);
            Object objM1438J9 = c0741q.m1438J();
            if (zM1467i2 || objM1438J9 == obj) {
                objM1438J9 = new C0721g(context, 14, componentCallbacks2C2911K);
                c0741q.m1457b0(objM1438J9);
            }
            C0713d.m1383c(c3172a, (InterfaceC3204c) objM1438J9, c0741q);
            Object objM1438J10 = c0741q.m1438J();
            if (objM1438J10 == obj) {
                objM1438J10 = new C3173b();
                c0741q.m1457b0(objM1438J10);
            }
            C3173b c3173b = (C3173b) objM1438J10;
            Object objM1438J11 = c0741q.m1438J();
            if (objM1438J11 == obj) {
                objM1438J11 = new ComponentCallbacks2C2913L(c3173b);
                c0741q.m1457b0(objM1438J11);
            }
            ComponentCallbacks2C2913L componentCallbacks2C2913L = (ComponentCallbacks2C2913L) objM1438J11;
            boolean zM1467i3 = c0741q.m1467i(context);
            Object objM1438J12 = c0741q.m1438J();
            if (zM1467i3 || objM1438J12 == obj) {
                objM1438J12 = new C0721g(context, 15, componentCallbacks2C2913L);
                c0741q.m1457b0(objM1438J12);
            }
            C0713d.m1383c(c3173b, (InterfaceC3204c) objM1438J12, c0741q);
            AbstractC0746s0 abstractC0746s0 = AbstractC2943b0.f10089t;
            C0713d.m1382b(new C0748t0[]{f9989a.mo1258a((Configuration) interfaceC0717e0.getValue()), f9990b.mo1258a(context), AbstractC3061b.f10510a.mo1258a(viewTreeOwners.f10139a), f9993e.mo1258a(interfaceC3494f), AbstractC1256m.f4594a.mo1258a(obj2), f9994f.mo1258a(c2974r.getView()), f9991c.mo1258a(c3172a), f9992d.mo1258a(c3173b), abstractC0746s0.mo1258a(Boolean.valueOf(((Boolean) c0741q.m1470l(abstractC0746s0)).booleanValue() | c2974r.getScrollCaptureInProgress$ui_release()))}, AbstractC1197g.m2143b(1471621628, new C2909J(c2974r, c2926s, interfaceC3206e, 0), c0741q), c0741q, 56);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C1062m(c2974r, interfaceC3206e, i4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5580b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
