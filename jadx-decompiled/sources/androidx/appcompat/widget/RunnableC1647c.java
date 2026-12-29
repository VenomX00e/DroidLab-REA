package androidx.appcompat.widget;

import android.view.inputmethod.InputMethodManager;

/* JADX INFO: renamed from: androidx.appcompat.widget.c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1647c implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ SearchView.SearchAutoComplete f5736i;

    public RunnableC1647c(SearchView.SearchAutoComplete searchAutoComplete) {
        this.f5736i = searchAutoComplete;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SearchView.SearchAutoComplete searchAutoComplete = this.f5736i;
        if (searchAutoComplete.f5651n) {
            ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
            searchAutoComplete.f5651n = false;
        }
    }
}
