package p018D2;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.WindowManager;
import androidx.appcompat.widget.SearchView;
import p024E3.AbstractC0437g;

/* JADX INFO: renamed from: D2.H2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0188H2 implements TextWatcher {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f558i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f559j;

    public /* synthetic */ C0188H2(int i4, Object obj) {
        this.f558i = i4;
        this.f559j = obj;
    }

    /* JADX INFO: renamed from: a */
    private final void m468a(Editable editable) {
    }

    /* JADX INFO: renamed from: b */
    private final void m469b(Editable editable) {
    }

    /* JADX INFO: renamed from: c */
    private final void m470c(int i4, int i5, int i6, CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: d */
    private final void m471d(int i4, int i5, int i6, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i4 = this.f558i;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        int i7 = this.f558i;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        String string;
        String string2;
        int i7 = this.f558i;
        Object obj = this.f559j;
        switch (i7) {
            case 0:
                if (charSequence == null || (string2 = charSequence.toString()) == null || (string = AbstractC0437g.m1008E0(string2).toString()) == null) {
                    string = "";
                }
                WindowManager windowManager = AbstractC0196J2.f617a;
                AbstractC0196J2.m488g((Context) obj, string);
                break;
            default:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.f5646x.getText();
                searchView.f5638g0 = text;
                boolean zIsEmpty = TextUtils.isEmpty(text);
                searchView.m3246t(!zIsEmpty);
                int i8 = 8;
                if (searchView.f5637f0 && !searchView.f5630V && zIsEmpty) {
                    searchView.f5611C.setVisibility(8);
                    i8 = 0;
                }
                searchView.f5613E.setVisibility(i8);
                searchView.m3242p();
                searchView.m3245s();
                charSequence.toString();
                break;
        }
    }
}
