package p162l;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: l.V */
/* JADX INFO: loaded from: classes.dex */
public final class C2464V implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ SearchView f8547i;

    public C2464V(SearchView searchView) {
        this.f8547i = searchView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i4, long j4) {
        this.f8547i.m3238l(i4);
    }
}
