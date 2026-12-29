package p135f1;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import p069O2.C1173j;
import p106Y2.AbstractC1489d;
import p162l.ViewOnClickListenerC2476d0;

/* JADX INFO: renamed from: f1.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2083b extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: i */
    public boolean f7221i;

    /* JADX INFO: renamed from: j */
    public boolean f7222j;

    /* JADX INFO: renamed from: k */
    public Cursor f7223k;

    /* JADX INFO: renamed from: l */
    public Context f7224l;

    /* JADX INFO: renamed from: m */
    public int f7225m;

    /* JADX INFO: renamed from: n */
    public C1173j f7226n;

    /* JADX INFO: renamed from: o */
    public C2082a f7227o;

    /* JADX INFO: renamed from: p */
    public C2084c f7228p;

    /* JADX INFO: renamed from: a */
    public abstract void mo4305a(View view, Cursor cursor);

    /* JADX INFO: renamed from: b */
    public void mo4306b(Cursor cursor) {
        Cursor cursor2 = this.f7223k;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C1173j c1173j = this.f7226n;
                if (c1173j != null) {
                    cursor2.unregisterContentObserver(c1173j);
                }
                C2082a c2082a = this.f7227o;
                if (c2082a != null) {
                    cursor2.unregisterDataSetObserver(c2082a);
                }
            }
            this.f7223k = cursor;
            if (cursor != null) {
                C1173j c1173j2 = this.f7226n;
                if (c1173j2 != null) {
                    cursor.registerContentObserver(c1173j2);
                }
                C2082a c2082a2 = this.f7227o;
                if (c2082a2 != null) {
                    cursor.registerDataSetObserver(c2082a2);
                }
                this.f7225m = cursor.getColumnIndexOrThrow("_id");
                this.f7221i = true;
                notifyDataSetChanged();
            } else {
                this.f7225m = -1;
                this.f7221i = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo4307c(Cursor cursor);

    /* JADX INFO: renamed from: d */
    public abstract View mo4308d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f7221i || (cursor = this.f7223k) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i4, View view, ViewGroup viewGroup) {
        if (!this.f7221i) {
            return null;
        }
        this.f7223k.moveToPosition(i4);
        if (view == null) {
            ViewOnClickListenerC2476d0 viewOnClickListenerC2476d0 = (ViewOnClickListenerC2476d0) this;
            view = viewOnClickListenerC2476d0.f8576s.inflate(viewOnClickListenerC2476d0.f8575r, viewGroup, false);
        }
        mo4305a(view, this.f7223k);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f7228p == null) {
            C2084c c2084c = new C2084c();
            c2084c.f7229a = this;
            this.f7228p = c2084c;
        }
        return this.f7228p;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i4) {
        Cursor cursor;
        if (!this.f7221i || (cursor = this.f7223k) == null) {
            return null;
        }
        cursor.moveToPosition(i4);
        return this.f7223k;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        Cursor cursor;
        if (this.f7221i && (cursor = this.f7223k) != null && cursor.moveToPosition(i4)) {
            return this.f7223k.getLong(this.f7225m);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i4, View view, ViewGroup viewGroup) {
        if (!this.f7221i) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f7223k.moveToPosition(i4)) {
            throw new IllegalStateException(AbstractC1489d.m2665o(i4, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = mo4308d(viewGroup);
        }
        mo4305a(view, this.f7223k);
        return view;
    }
}
