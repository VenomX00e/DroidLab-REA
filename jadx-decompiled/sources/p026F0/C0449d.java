package p026F0;

import android.text.Layout;
import android.text.TextPaint;
import java.text.BreakIterator;
import java.util.List;
import java.util.PriorityQueue;
import p003A2.C0020c;
import p008B2.C0039g;
import p011C0.InterfaceC0057d;
import p035H.C0743r;
import p035H.InterfaceC0706a1;
import p045J0.InterfaceC0906b;
import p152i3.C2239f;
import p173n1.C2564i;
import p223y0.C3382A;
import p223y0.C3400p;
import p223y0.InterfaceC3396l;
import p228z0.C3472h;
import p228z0.C3475k;

/* JADX INFO: renamed from: F0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0449d implements InterfaceC3396l {

    /* JADX INFO: renamed from: i */
    public final String f2142i;

    /* JADX INFO: renamed from: j */
    public final C3382A f2143j;

    /* JADX INFO: renamed from: k */
    public final List f2144k;

    /* JADX INFO: renamed from: l */
    public final List f2145l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC0057d f2146m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC0906b f2147n;

    /* JADX INFO: renamed from: o */
    public final C0451f f2148o;

    /* JADX INFO: renamed from: p */
    public final CharSequence f2149p;

    /* JADX INFO: renamed from: q */
    public final C3475k f2150q;

    /* JADX INFO: renamed from: r */
    public C0039g f2151r;

    /* JADX INFO: renamed from: s */
    public final boolean f2152s;

    /* JADX INFO: renamed from: t */
    public final int f2153t;

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 24221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public C0449d(java.lang.String r41, p223y0.C3382A r42, java.util.List r43, java.util.List r44, p011C0.InterfaceC0057d r45, p045J0.InterfaceC0906b r46) {
        /*
            Method dump skipped, instruction units count: 2422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p026F0.C0449d.<init>(java.lang.String, y0.A, java.util.List, java.util.List, C0.d, J0.b):void");
    }

    @Override // p223y0.InterfaceC3396l
    /* JADX INFO: renamed from: a */
    public final boolean mo693a() {
        C0039g c0039g = this.f2151r;
        if (c0039g != null ? c0039g.m90I() : false) {
            return true;
        }
        if (!this.f2152s) {
            C3400p c3400p = this.f2143j.f11445c;
            C0020c c0020c = C0455j.f2169a;
            C0020c c0020c2 = C0455j.f2169a;
            InterfaceC0706a1 interfaceC0706a1M23l = (InterfaceC0706a1) c0020c2.f43j;
            if (interfaceC0706a1M23l == null) {
                if (C2564i.f8807k != null) {
                    interfaceC0706a1M23l = c0020c2.m23l();
                    c0020c2.f43j = interfaceC0706a1M23l;
                } else {
                    interfaceC0706a1M23l = AbstractC0456k.f2170a;
                }
            }
            if (((Boolean) interfaceC0706a1M23l.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // p223y0.InterfaceC3396l
    /* JADX INFO: renamed from: b */
    public final float mo694b() {
        return this.f2150q.m6098b();
    }

    /* JADX INFO: renamed from: c */
    public final float m1041c() {
        C3475k c3475k = this.f2150q;
        if (!Float.isNaN(c3475k.f11769e)) {
            return c3475k.f11769e;
        }
        CharSequence charSequence = c3475k.f11765a;
        TextPaint textPaint = c3475k.f11766b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        lineInstance.setText(new C3472h(charSequence, charSequence.length()));
        PriorityQueue<C2239f> priorityQueue = new PriorityQueue(10, new C0743r(4));
        int i4 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new C2239f(Integer.valueOf(i4), Integer.valueOf(next)));
            } else {
                C2239f c2239f = (C2239f) priorityQueue.peek();
                if (c2239f != null && ((Number) c2239f.f7684j).intValue() - ((Number) c2239f.f7683i).intValue() < next - i4) {
                    priorityQueue.poll();
                    priorityQueue.add(new C2239f(Integer.valueOf(i4), Integer.valueOf(next)));
                }
            }
            i4 = next;
        }
        float fMax = 0.0f;
        for (C2239f c2239f2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) c2239f2.f7683i).intValue(), ((Number) c2239f2.f7684j).intValue(), textPaint));
        }
        c3475k.f11769e = fMax;
        return fMax;
    }
}
