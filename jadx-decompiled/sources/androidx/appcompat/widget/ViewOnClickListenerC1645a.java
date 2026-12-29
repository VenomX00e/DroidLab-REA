package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* JADX INFO: renamed from: androidx.appcompat.widget.a */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC1645a implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ SearchView f5734i;

    public ViewOnClickListenerC1645a(SearchView searchView) {
        this.f5734i = searchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SearchView searchView = this.f5734i;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.f5646x;
        if (view == searchView.f5610B) {
            searchView.m3247u(false);
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
            View.OnClickListener onClickListener = searchView.f5628T;
            if (onClickListener != null) {
                onClickListener.onClick(searchView);
                return;
            }
            return;
        }
        if (view == searchView.f5612D) {
            searchView.m3237k();
            return;
        }
        if (view == searchView.f5611C) {
            searchView.m3241o();
            return;
        }
        if (view != searchView.f5613E) {
            if (view == searchAutoComplete) {
                searchView.m3236j();
                return;
            }
            return;
        }
        SearchableInfo searchableInfo = searchView.f5641j0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    searchView.getContext().startActivity(searchView.m3235i(searchView.f5625Q, searchableInfo));
                }
            } else {
                Intent intent = new Intent(searchView.f5624P);
                ComponentName searchActivity = searchableInfo.getSearchActivity();
                intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                searchView.getContext().startActivity(intent);
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }
}
