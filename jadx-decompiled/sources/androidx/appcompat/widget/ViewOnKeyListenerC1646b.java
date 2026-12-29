package androidx.appcompat.widget;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.appcompat.widget.b */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC1646b implements View.OnKeyListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ SearchView f5735i;

    public ViewOnKeyListenerC1646b(SearchView searchView) {
        this.f5735i = searchView;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
        SearchView searchView = this.f5735i;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.f5646x;
        if (searchView.f5641j0 != null) {
            if (!searchAutoComplete.isPopupShowing() || searchAutoComplete.getListSelection() == -1) {
                if (TextUtils.getTrimmedLength(searchAutoComplete.getText()) != 0 && keyEvent.hasNoModifiers() && keyEvent.getAction() == 1 && i4 == 66) {
                    view.cancelLongPress();
                    searchView.getContext().startActivity(searchView.m3234h("android.intent.action.SEARCH", null, null, searchAutoComplete.getText().toString()));
                    return true;
                }
            } else if (searchView.f5641j0 != null && searchView.f5631W != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
                if (i4 == 66 || i4 == 84 || i4 == 61) {
                    searchView.m3238l(searchAutoComplete.getListSelection());
                    return true;
                }
                if (i4 == 21 || i4 == 22) {
                    searchAutoComplete.setSelection(i4 == 21 ? 0 : searchAutoComplete.length());
                    searchAutoComplete.setListSelection(0);
                    searchAutoComplete.clearListSelection();
                    Method method = SearchView.f5608o0.f8550c;
                    if (method != null) {
                        try {
                            method.invoke(searchAutoComplete, Boolean.TRUE);
                        } catch (Exception unused) {
                        }
                    }
                    return true;
                }
                if (i4 == 19) {
                    searchAutoComplete.getListSelection();
                    return false;
                }
            }
        }
        return false;
    }
}
