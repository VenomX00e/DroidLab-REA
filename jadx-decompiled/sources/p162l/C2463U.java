package p162l;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: l.U */
/* JADX INFO: loaded from: classes.dex */
public final class C2463U implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SearchView f8546a;

    public C2463U(SearchView searchView) {
        this.f8546a = searchView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
        this.f8546a.m3241o();
        return true;
    }
}
