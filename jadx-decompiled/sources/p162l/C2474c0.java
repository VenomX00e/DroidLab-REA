package p162l;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: renamed from: l.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2474c0 {

    /* JADX INFO: renamed from: a */
    public final TextView f8560a;

    /* JADX INFO: renamed from: b */
    public final TextView f8561b;

    /* JADX INFO: renamed from: c */
    public final ImageView f8562c;

    /* JADX INFO: renamed from: d */
    public final ImageView f8563d;

    /* JADX INFO: renamed from: e */
    public final ImageView f8564e;

    public C2474c0(View view) {
        this.f8560a = (TextView) view.findViewById(R.id.text1);
        this.f8561b = (TextView) view.findViewById(R.id.text2);
        this.f8562c = (ImageView) view.findViewById(R.id.icon1);
        this.f8563d = (ImageView) view.findViewById(R.id.icon2);
        this.f8564e = (ImageView) view.findViewById(com.lightsourcelabs.droidlab.R.id.edit_query);
    }
}
