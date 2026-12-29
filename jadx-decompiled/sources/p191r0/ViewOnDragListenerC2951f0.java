package p191r0;

import android.view.DragEvent;
import android.view.View;
import androidx.compose.p116ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import p003A2.C0020c;
import p011C0.C0058e;
import p087T.AbstractC1363k;
import p097W.C1426c;
import p097W.C1427d;
import p097W.InterfaceC1424a;
import p159k1.C2412i;
import p176o.C2592a;
import p176o.C2597f;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2751P;
import p186q0.EnumC2790o0;
import p216w3.C3291o;

/* JADX INFO: renamed from: r0.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnDragListenerC2951f0 implements View.OnDragListener, InterfaceC1424a {

    /* JADX INFO: renamed from: a */
    public final C1427d f10104a = new C1427d();

    /* JADX INFO: renamed from: b */
    public final C2597f f10105b = new C2597f(0);

    /* JADX INFO: renamed from: c */
    public final DragAndDropModifierOnDragListener$modifier$1 f10106c = new AbstractC2751P() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        @Override // p186q0.AbstractC2751P
        /* JADX INFO: renamed from: e */
        public final AbstractC1363k mo3268e() {
            return this.f5837a.f10104a;
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // p186q0.AbstractC2751P
        /* JADX INFO: renamed from: f */
        public final /* bridge */ /* synthetic */ void mo3269f(AbstractC1363k abstractC1363k) {
        }

        public final int hashCode() {
            return this.f5837a.f10104a.hashCode();
        }
    };

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        C0020c c0020c = new C0020c(19, dragEvent);
        int action = dragEvent.getAction();
        EnumC2790o0 enumC2790o0 = EnumC2790o0.f9557i;
        C1427d c1427d = this.f10104a;
        switch (action) {
            case 1:
                C3291o c3291o = new C3291o();
                C0058e c0058e = new C0058e(c0020c, c1427d, c3291o);
                if (c0058e.mo64h(c1427d) == enumC2790o0) {
                    AbstractC2739D.m5299w(c1427d, c0058e);
                }
                boolean z4 = c3291o.f11160i;
                C2597f c2597f = this.f10105b;
                c2597f.getClass();
                C2592a c2592a = new C2592a(c2597f);
                while (c2592a.hasNext()) {
                    ((C1427d) c2592a.next()).m2528G0(c0020c);
                }
                return z4;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                c1427d.m2527F0(c0020c);
                return false;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return c1427d.m2524C0(c0020c);
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C1426c c1426c = new C1426c(1);
                if (c1426c.mo64h(c1427d) == enumC2790o0) {
                    AbstractC2739D.m5299w(c1427d, c1426c);
                    return false;
                }
                return false;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                c1427d.m2525D0(c0020c);
                return false;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                c1427d.m2526E0(c0020c);
                return false;
            default:
                return false;
        }
    }
}
