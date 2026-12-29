package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.R;
import java.lang.reflect.Field;
import p113a1.AbstractC1583A;
import p138g.AbstractC2126a;
import p157k.InterfaceC2378p;
import p157k.MenuC2371i;
import p157k.MenuItemC2372j;
import p162l.C2488j0;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC2378p, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: i */
    public MenuItemC2372j f5526i;

    /* JADX INFO: renamed from: j */
    public ImageView f5527j;

    /* JADX INFO: renamed from: k */
    public RadioButton f5528k;

    /* JADX INFO: renamed from: l */
    public TextView f5529l;

    /* JADX INFO: renamed from: m */
    public CheckBox f5530m;

    /* JADX INFO: renamed from: n */
    public TextView f5531n;

    /* JADX INFO: renamed from: o */
    public ImageView f5532o;

    /* JADX INFO: renamed from: p */
    public ImageView f5533p;

    /* JADX INFO: renamed from: q */
    public LinearLayout f5534q;

    /* JADX INFO: renamed from: r */
    public final Drawable f5535r;

    /* JADX INFO: renamed from: s */
    public final int f5536s;

    /* JADX INFO: renamed from: t */
    public final Context f5537t;

    /* JADX INFO: renamed from: u */
    public boolean f5538u;

    /* JADX INFO: renamed from: v */
    public final Drawable f5539v;

    /* JADX INFO: renamed from: w */
    public final boolean f5540w;

    /* JADX INFO: renamed from: x */
    public LayoutInflater f5541x;

    /* JADX INFO: renamed from: y */
    public boolean f5542y;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C2488j0 c2488j0M4819k = C2488j0.m4819k(getContext(), attributeSet, AbstractC2126a.f7374n, R.attr.listMenuViewStyle);
        this.f5535r = c2488j0M4819k.m4825f(5);
        TypedArray typedArray = (TypedArray) c2488j0M4819k.f8628c;
        this.f5536s = typedArray.getResourceId(1, -1);
        this.f5538u = typedArray.getBoolean(7, false);
        this.f5537t = context;
        this.f5539v = c2488j0M4819k.m4825f(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f5540w = typedArrayObtainStyledAttributes.hasValue(0);
        c2488j0M4819k.m4832n();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f5541x == null) {
            this.f5541x = LayoutInflater.from(getContext());
        }
        return this.f5541x;
    }

    private void setSubMenuArrowVisible(boolean z4) {
        ImageView imageView = this.f5532o;
        if (imageView != null) {
            imageView.setVisibility(z4 ? 0 : 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    @Override // p157k.InterfaceC2378p
    /* JADX INFO: renamed from: a */
    public final void mo3213a(MenuItemC2372j menuItemC2372j) {
        boolean z4;
        int i4;
        String string;
        boolean z5;
        this.f5526i = menuItemC2372j;
        setVisibility(menuItemC2372j.isVisible() ? 0 : 8);
        setTitle(menuItemC2372j.f8221e);
        setCheckable(menuItemC2372j.isCheckable());
        if (menuItemC2372j.f8230n.mo4679n()) {
            if ((menuItemC2372j.f8230n.mo4678m() ? menuItemC2372j.f8226j : menuItemC2372j.f8224h) != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        menuItemC2372j.f8230n.mo4678m();
        if (z4) {
            MenuItemC2372j menuItemC2372j2 = this.f5526i;
            if (menuItemC2372j2.f8230n.mo4679n()) {
                if ((menuItemC2372j2.f8230n.mo4678m() ? menuItemC2372j2.f8226j : menuItemC2372j2.f8224h) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            } else {
                z5 = false;
            }
            i4 = z5 ? 0 : 8;
        }
        if (i4 == 0) {
            TextView textView = this.f5531n;
            MenuItemC2372j menuItemC2372j3 = this.f5526i;
            MenuC2371i menuC2371i = menuItemC2372j3.f8230n;
            Context context = menuC2371i.f8195a;
            char c2 = menuC2371i.mo4678m() ? menuItemC2372j3.f8226j : menuItemC2372j3.f8224h;
            if (c2 == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i5 = menuC2371i.mo4678m() ? menuItemC2372j3.f8227k : menuItemC2372j3.f8225i;
                MenuItemC2372j.m4685a(sb, i5, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                MenuItemC2372j.m4685a(sb, i5, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                MenuItemC2372j.m4685a(sb, i5, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                MenuItemC2372j.m4685a(sb, i5, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                MenuItemC2372j.m4685a(sb, i5, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                MenuItemC2372j.m4685a(sb, i5, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (c2 == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c2 == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c2 != ' ') {
                    sb.append(c2);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f5531n.getVisibility() != i4) {
            this.f5531n.setVisibility(i4);
        }
        setIcon(menuItemC2372j.getIcon());
        setEnabled(menuItemC2372j.isEnabled());
        setSubMenuArrowVisible(menuItemC2372j.hasSubMenu());
        setContentDescription(menuItemC2372j.f8233q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f5533p;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f5533p.getLayoutParams();
        rect.top = this.f5533p.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // p157k.InterfaceC2378p
    public MenuItemC2372j getItemData() {
        return this.f5526i;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Field field = AbstractC1583A.f5416a;
        setBackground(this.f5535r);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f5529l = textView;
        int i4 = this.f5536s;
        if (i4 != -1) {
            textView.setTextAppearance(this.f5537t, i4);
        }
        this.f5531n = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f5532o = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f5539v);
        }
        this.f5533p = (ImageView) findViewById(R.id.group_divider);
        this.f5534q = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        if (this.f5527j != null && this.f5538u) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f5527j.getLayoutParams();
            int i6 = layoutParams.height;
            if (i6 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i6;
            }
        }
        super.onMeasure(i4, i5);
    }

    public void setCheckable(boolean z4) {
        CompoundButton compoundButton;
        View view;
        if (!z4 && this.f5528k == null && this.f5530m == null) {
            return;
        }
        if ((this.f5526i.f8240x & 4) != 0) {
            if (this.f5528k == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f5528k = radioButton;
                LinearLayout linearLayout = this.f5534q;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f5528k;
            view = this.f5530m;
        } else {
            if (this.f5530m == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f5530m = checkBox;
                LinearLayout linearLayout2 = this.f5534q;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f5530m;
            view = this.f5528k;
        }
        if (z4) {
            compoundButton.setChecked(this.f5526i.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f5530m;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f5528k;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z4) {
        CompoundButton compoundButton;
        if ((this.f5526i.f8240x & 4) != 0) {
            if (this.f5528k == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f5528k = radioButton;
                LinearLayout linearLayout = this.f5534q;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f5528k;
        } else {
            if (this.f5530m == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f5530m = checkBox;
                LinearLayout linearLayout2 = this.f5534q;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f5530m;
        }
        compoundButton.setChecked(z4);
    }

    public void setForceShowIcon(boolean z4) {
        this.f5542y = z4;
        this.f5538u = z4;
    }

    public void setGroupDividerEnabled(boolean z4) {
        ImageView imageView = this.f5533p;
        if (imageView != null) {
            imageView.setVisibility((this.f5540w || !z4) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        MenuC2371i menuC2371i = this.f5526i.f8230n;
        boolean z4 = this.f5542y;
        if (z4 || this.f5538u) {
            ImageView imageView = this.f5527j;
            if (imageView == null && drawable == null && !this.f5538u) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f5527j = imageView2;
                LinearLayout linearLayout = this.f5534q;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f5538u) {
                this.f5527j.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f5527j;
            if (!z4) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f5527j.getVisibility() != 0) {
                this.f5527j.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f5529l.getVisibility() != 8) {
                this.f5529l.setVisibility(8);
            }
        } else {
            this.f5529l.setText(charSequence);
            if (this.f5529l.getVisibility() != 0) {
                this.f5529l.setVisibility(0);
            }
        }
    }
}
