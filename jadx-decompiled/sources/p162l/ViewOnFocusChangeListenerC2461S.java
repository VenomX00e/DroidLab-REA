package p162l;

import android.view.View;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: l.S */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnFocusChangeListenerC2461S implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SearchView f8544a;

    public ViewOnFocusChangeListenerC2461S(SearchView searchView) {
        this.f8544a = searchView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z4) {
        SearchView searchView = this.f8544a;
        View.OnFocusChangeListener onFocusChangeListener = searchView.f5627S;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(searchView, z4);
        }
    }
}
