package p135f1;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;
import p162l.ViewOnClickListenerC2476d0;

/* JADX INFO: renamed from: f1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2084c extends Filter {

    /* JADX INFO: renamed from: a */
    public AbstractC2083b f7229a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((ViewOnClickListenerC2476d0) this.f7229a).mo4307c((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorM4811g;
        ViewOnClickListenerC2476d0 viewOnClickListenerC2476d0 = (ViewOnClickListenerC2476d0) this.f7229a;
        SearchView searchView = viewOnClickListenerC2476d0.f8577t;
        String string = charSequence == null ? "" : charSequence.toString();
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursorM4811g = viewOnClickListenerC2476d0.m4811g(viewOnClickListenerC2476d0.f8578u, string);
                if (cursorM4811g != null) {
                    cursorM4811g.getCount();
                } else {
                    cursorM4811g = null;
                }
            } catch (RuntimeException e2) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e2);
            }
        } else {
            cursorM4811g = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorM4811g != null) {
            filterResults.count = cursorM4811g.getCount();
            filterResults.values = cursorM4811g;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        AbstractC2083b abstractC2083b = this.f7229a;
        Cursor cursor = abstractC2083b.f7223k;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((ViewOnClickListenerC2476d0) abstractC2083b).mo4306b((Cursor) obj);
    }
}
