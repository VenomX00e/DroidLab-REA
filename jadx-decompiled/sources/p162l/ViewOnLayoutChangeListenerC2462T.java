package p162l;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.lightsourcelabs.droidlab.R;

/* JADX INFO: renamed from: l.T */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnLayoutChangeListenerC2462T implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SearchView f8545a;

    public ViewOnLayoutChangeListenerC2462T(SearchView searchView) {
        this.f8545a = searchView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        int dimensionPixelSize;
        SearchView searchView = this.f8545a;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.f5646x;
        View view2 = searchView.f5614F;
        if (view2.getWidth() > 1) {
            Resources resources = searchView.getContext().getResources();
            int paddingLeft = searchView.f5648z.getPaddingLeft();
            Rect rect = new Rect();
            boolean zM4855a = AbstractC2506s0.m4855a(searchView);
            if (searchView.f5629U) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width);
            } else {
                dimensionPixelSize = 0;
            }
            searchAutoComplete.getDropDownBackground().getPadding(rect);
            searchAutoComplete.setDropDownHorizontalOffset(zM4855a ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }
}
