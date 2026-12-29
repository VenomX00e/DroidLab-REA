package p162l;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: l.E */
/* JADX INFO: loaded from: classes.dex */
public final class C2448E implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8490i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f8491j;

    public /* synthetic */ C2448E(int i4, Object obj) {
        this.f8490i = i4;
        this.f8491j = obj;
    }

    /* JADX INFO: renamed from: a */
    private final void m4797a(AdapterView adapterView) {
    }

    /* JADX INFO: renamed from: b */
    private final void m4798b(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i4, long j4) {
        C2454K c2454k;
        switch (this.f8490i) {
            case 0:
                if (i4 != -1 && (c2454k = ((AbstractC2452I) this.f8491j).f8504k) != null) {
                    c2454k.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) this.f8491j).m3239m(i4);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i4 = this.f8490i;
    }
}
