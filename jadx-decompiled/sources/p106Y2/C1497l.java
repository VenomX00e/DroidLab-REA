package p106Y2;

import android.util.Log;
import p078Q2.C1273g;
import p110Z2.C1522a;
import p110Z2.C1530i;

/* JADX INFO: renamed from: Y2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1497l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5213a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5214b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5215c;

    public /* synthetic */ C1497l(Object obj, int i4, Object obj2) {
        this.f5213a = i4;
        this.f5215c = obj;
        this.f5214b = obj2;
    }

    /* JADX INFO: renamed from: c */
    private final void m2706c() {
    }

    /* JADX INFO: renamed from: a */
    public final void m2707a(String str, String str2, Object obj) {
        switch (this.f5213a) {
            case 0:
                Log.e("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
                break;
            default:
                ((C1273g) this.f5214b).mo2127a(((C1530i) ((C1522a) this.f5215c).f5313k).f5321c.mo2778c(str, str2, obj));
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2708b() {
        switch (this.f5213a) {
            case 0:
                break;
            default:
                ((C1273g) this.f5214b).mo2127a(null);
                break;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2709d(Object obj) {
        switch (this.f5213a) {
            case 0:
                ((C1498m) this.f5215c).f5217b = (byte[]) this.f5214b;
                break;
            default:
                ((C1273g) this.f5214b).mo2127a(((C1530i) ((C1522a) this.f5215c).f5313k).f5321c.mo2776a(obj));
                break;
        }
    }
}
