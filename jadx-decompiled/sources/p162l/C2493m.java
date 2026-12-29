package p162l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.lightsourcelabs.droidlab.R;
import p074P2.C1235d;

/* JADX INFO: renamed from: l.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2493m {

    /* JADX INFO: renamed from: b */
    public static final PorterDuff.Mode f8644b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    public static C2493m f8645c;

    /* JADX INFO: renamed from: a */
    public C2457N f8646a;

    /* JADX INFO: renamed from: b */
    public static synchronized void m4841b() {
        if (f8645c == null) {
            C2493m c2493m = new C2493m();
            f8645c = c2493m;
            c2493m.f8646a = C2457N.m4800b();
            C2457N c2457n = f8645c.f8646a;
            C1235d c1235d = new C1235d();
            c1235d.f4534a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
            c1235d.f4535b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
            c1235d.f4536c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl_dark, R.drawable.abc_text_select_handle_middle_mtrl_dark, R.drawable.abc_text_select_handle_right_mtrl_dark, R.drawable.abc_text_select_handle_left_mtrl_light, R.drawable.abc_text_select_handle_middle_mtrl_light, R.drawable.abc_text_select_handle_right_mtrl_light};
            c1235d.f4537d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
            c1235d.f4538e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
            c1235d.f4539f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
            synchronized (c2457n) {
                c2457n.f8533e = c1235d;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m4842c(Drawable drawable, C2484h0 c2484h0, int[] iArr) {
        PorterDuff.Mode mode = C2457N.f8526f;
        if (AbstractC2511x.m4895a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z4 = c2484h0.f8619d;
        if (!z4 && !c2484h0.f8618c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterM4801e = null;
        ColorStateList colorStateList = z4 ? c2484h0.f8616a : null;
        PorterDuff.Mode mode2 = c2484h0.f8618c ? c2484h0.f8617b : C2457N.f8526f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterM4801e = C2457N.m4801e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterM4801e);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Drawable m4843a(Context context, int i4) {
        return this.f8646a.m4803c(context, i4);
    }
}
