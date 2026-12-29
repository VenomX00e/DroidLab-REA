package p162l;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.lightsourcelabs.droidlab.R;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import p069O2.C1173j;
import p076Q0.AbstractC1259a;
import p106Y2.AbstractC1489d;
import p135f1.AbstractC2083b;
import p135f1.C2082a;

/* JADX INFO: renamed from: l.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2476d0 extends AbstractC2083b implements View.OnClickListener {

    /* JADX INFO: renamed from: G */
    public static final /* synthetic */ int f8567G = 0;

    /* JADX INFO: renamed from: A */
    public int f8568A;

    /* JADX INFO: renamed from: B */
    public int f8569B;

    /* JADX INFO: renamed from: C */
    public int f8570C;

    /* JADX INFO: renamed from: D */
    public int f8571D;

    /* JADX INFO: renamed from: E */
    public int f8572E;

    /* JADX INFO: renamed from: F */
    public int f8573F;

    /* JADX INFO: renamed from: q */
    public final int f8574q;

    /* JADX INFO: renamed from: r */
    public final int f8575r;

    /* JADX INFO: renamed from: s */
    public final LayoutInflater f8576s;

    /* JADX INFO: renamed from: t */
    public final SearchView f8577t;

    /* JADX INFO: renamed from: u */
    public final SearchableInfo f8578u;

    /* JADX INFO: renamed from: v */
    public final Context f8579v;

    /* JADX INFO: renamed from: w */
    public final WeakHashMap f8580w;

    /* JADX INFO: renamed from: x */
    public final int f8581x;

    /* JADX INFO: renamed from: y */
    public int f8582y;

    /* JADX INFO: renamed from: z */
    public ColorStateList f8583z;

    public ViewOnClickListenerC2476d0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.f7222j = true;
        this.f7223k = null;
        this.f7221i = false;
        this.f7224l = context;
        this.f7225m = -1;
        this.f7226n = new C1173j(this);
        this.f7227o = new C2082a(0, this);
        this.f8575r = suggestionRowLayout;
        this.f8574q = suggestionRowLayout;
        this.f8576s = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f8582y = 1;
        this.f8568A = -1;
        this.f8569B = -1;
        this.f8570C = -1;
        this.f8571D = -1;
        this.f8572E = -1;
        this.f8573F = -1;
        this.f8577t = searchView;
        this.f8578u = searchableInfo;
        this.f8581x = searchView.getSuggestionCommitIconResId();
        this.f8579v = context;
        this.f8580w = weakHashMap;
    }

    /* JADX INFO: renamed from: h */
    public static String m4808h(Cursor cursor, int i4) {
        if (i4 == -1) {
            return null;
        }
        try {
            return cursor.getString(i4);
        } catch (Exception e2) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e2);
            return null;
        }
    }

    @Override // p135f1.AbstractC2083b
    /* JADX INFO: renamed from: a */
    public final void mo4305a(View view, Cursor cursor) {
        int i4;
        Drawable drawableM4810f;
        CharSequence charSequenceM4808h;
        C2474c0 c2474c0 = (C2474c0) view.getTag();
        int i5 = this.f8573F;
        int i6 = i5 != -1 ? cursor.getInt(i5) : 0;
        TextView textView = c2474c0.f8560a;
        TextView textView2 = c2474c0.f8561b;
        ImageView imageView = c2474c0.f8564e;
        if (textView != null) {
            String strM4808h = m4808h(cursor, this.f8568A);
            textView.setText(strM4808h);
            if (TextUtils.isEmpty(strM4808h)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        if (textView2 != null) {
            String strM4808h2 = m4808h(cursor, this.f8570C);
            if (strM4808h2 != null) {
                if (this.f8583z == null) {
                    TypedValue typedValue = new TypedValue();
                    this.f7224l.getTheme().resolveAttribute(R.attr.textColorSearchUrl, typedValue, true);
                    this.f8583z = this.f7224l.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strM4808h2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f8583z, null), 0, strM4808h2.length(), 33);
                charSequenceM4808h = spannableString;
            } else {
                charSequenceM4808h = m4808h(cursor, this.f8569B);
            }
            if (TextUtils.isEmpty(charSequenceM4808h)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(charSequenceM4808h);
            if (TextUtils.isEmpty(charSequenceM4808h)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
            }
        }
        ImageView imageView2 = c2474c0.f8562c;
        if (imageView2 != null) {
            int i7 = this.f8571D;
            if (i7 == -1) {
                drawableM4810f = null;
            } else {
                drawableM4810f = m4810f(cursor.getString(i7));
                if (drawableM4810f == null) {
                    ComponentName searchActivity = this.f8578u.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap weakHashMap = this.f8580w;
                    if (weakHashMap.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = (Drawable.ConstantState) weakHashMap.get(strFlattenToShortString);
                        drawableM4810f = constantState == null ? null : constantState.newDrawable(this.f8579v.getResources());
                    } else {
                        PackageManager packageManager = this.f7224l.getPackageManager();
                        try {
                            ActivityInfo activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            int iconResource = activityInfo.getIconResource();
                            if (iconResource != 0) {
                                Drawable drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                                if (drawable == null) {
                                    StringBuilder sbM2668r = AbstractC1489d.m2668r(iconResource, "Invalid icon resource ", " for ");
                                    sbM2668r.append(searchActivity.flattenToShortString());
                                    Log.w("SuggestionsAdapter", sbM2668r.toString());
                                    drawableM4810f = null;
                                } else {
                                    drawableM4810f = drawable;
                                }
                            } else {
                                drawableM4810f = null;
                            }
                        } catch (PackageManager.NameNotFoundException e2) {
                            Log.w("SuggestionsAdapter", e2.toString());
                        }
                        weakHashMap.put(strFlattenToShortString, drawableM4810f == null ? null : drawableM4810f.getConstantState());
                    }
                    if (drawableM4810f == null) {
                        drawableM4810f = this.f7224l.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView2.setImageDrawable(drawableM4810f);
            if (drawableM4810f == null) {
                imageView2.setVisibility(4);
            } else {
                imageView2.setVisibility(0);
                drawableM4810f.setVisible(false, false);
                drawableM4810f.setVisible(true, false);
            }
        }
        ImageView imageView3 = c2474c0.f8563d;
        if (imageView3 == null) {
            i4 = 1;
        } else {
            int i8 = this.f8572E;
            Drawable drawableM4810f2 = i8 == -1 ? null : m4810f(cursor.getString(i8));
            imageView3.setImageDrawable(drawableM4810f2);
            if (drawableM4810f2 == null) {
                imageView3.setVisibility(8);
                i4 = 1;
            } else {
                imageView3.setVisibility(0);
                drawableM4810f2.setVisible(false, false);
                i4 = 1;
                drawableM4810f2.setVisible(true, false);
            }
        }
        int i9 = this.f8582y;
        if (i9 != 2 && (i9 != i4 || (i6 & 1) == 0)) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        imageView.setTag(textView.getText());
        imageView.setOnClickListener(this);
    }

    @Override // p135f1.AbstractC2083b
    /* JADX INFO: renamed from: b */
    public final void mo4306b(Cursor cursor) {
        try {
            super.mo4306b(cursor);
            if (cursor != null) {
                this.f8568A = cursor.getColumnIndex("suggest_text_1");
                this.f8569B = cursor.getColumnIndex("suggest_text_2");
                this.f8570C = cursor.getColumnIndex("suggest_text_2_url");
                this.f8571D = cursor.getColumnIndex("suggest_icon_1");
                this.f8572E = cursor.getColumnIndex("suggest_icon_2");
                this.f8573F = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e2) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e2);
        }
    }

    @Override // p135f1.AbstractC2083b
    /* JADX INFO: renamed from: c */
    public final String mo4307c(Cursor cursor) {
        String strM4808h;
        String strM4808h2;
        if (cursor == null) {
            return null;
        }
        String strM4808h3 = m4808h(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strM4808h3 != null) {
            return strM4808h3;
        }
        SearchableInfo searchableInfo = this.f8578u;
        if (searchableInfo.shouldRewriteQueryFromData() && (strM4808h2 = m4808h(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strM4808h2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (strM4808h = m4808h(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strM4808h;
    }

    @Override // p135f1.AbstractC2083b
    /* JADX INFO: renamed from: d */
    public final View mo4308d(ViewGroup viewGroup) {
        View viewInflate = this.f8576s.inflate(this.f8574q, viewGroup, false);
        viewInflate.setTag(new C2474c0(viewInflate));
        ((ImageView) viewInflate.findViewById(R.id.edit_query)).setImageResource(this.f8581x);
        return viewInflate;
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m4809e(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f7224l.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX INFO: renamed from: f */
    public final Drawable m4810f(String str) {
        WeakHashMap weakHashMap = this.f8580w;
        Context context = this.f8579v;
        Drawable drawableM4809e = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i4 = Integer.parseInt(str);
                String str2 = "android.resource://" + context.getPackageName() + "/" + i4;
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakHashMap.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Drawable drawableM2254b = AbstractC1259a.m2254b(context, i4);
                if (drawableM2254b != null) {
                    weakHashMap.put(str2, drawableM2254b.getConstantState());
                }
                return drawableM2254b;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: ".concat(str));
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) weakHashMap.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableM4809e = m4809e(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e2) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e2);
                            }
                            drawableM4809e = drawableCreateFromStream;
                        } catch (Throwable th) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e4) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e4);
                            }
                            throw th;
                        }
                    }
                } catch (FileNotFoundException e5) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e5.getMessage());
                    if (drawableM4809e != null) {
                        weakHashMap.put(str, drawableM4809e.getConstantState());
                    }
                    return drawableM4809e;
                }
                if (drawableM4809e != null) {
                    weakHashMap.put(str, drawableM4809e.getConstantState());
                }
            }
        }
        return drawableM4809e;
    }

    /* JADX INFO: renamed from: g */
    public final Cursor m4811g(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f7224l.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // p135f1.AbstractC2083b, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i4, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i4, view, viewGroup);
        } catch (RuntimeException e2) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e2);
            View viewInflate = this.f8576s.inflate(this.f8575r, viewGroup, false);
            if (viewInflate != null) {
                ((C2474c0) viewInflate.getTag()).f8560a.setText(e2.toString());
            }
            return viewInflate;
        }
    }

    @Override // p135f1.AbstractC2083b, android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i4, view, viewGroup);
        } catch (RuntimeException e2) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e2);
            View viewMo4308d = mo4308d(viewGroup);
            ((C2474c0) viewMo4308d.getTag()).f8560a.setText(e2.toString());
            return viewMo4308d;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f7223k;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f7223k;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f8577t.m3240n((CharSequence) tag);
        }
    }
}
