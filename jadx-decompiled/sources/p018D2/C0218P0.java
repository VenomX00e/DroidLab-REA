package p018D2;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.Editable;
import android.text.TextWatcher;
import com.lightsourcelabs.droidlab.MainActivity;
import java.util.ArrayList;
import p019D3.AbstractC0388i;
import p024E3.AbstractC0437g;
import p156j3.AbstractC2349l;

/* JADX INFO: renamed from: D2.P0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0218P0 implements TextWatcher {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f777i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0214O0 f778j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Context f779k;

    public /* synthetic */ C0218P0(int i4, C0214O0 c0214o0, Context context) {
        this.f777i = i4;
        this.f778j = c0214o0;
        this.f779k = context;
    }

    /* JADX INFO: renamed from: a */
    private final void m521a(Editable editable) {
    }

    /* JADX INFO: renamed from: b */
    private final void m522b(Editable editable) {
    }

    /* JADX INFO: renamed from: c */
    private final void m523c(int i4, int i5, int i6, CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: d */
    private final void m524d(int i4, int i5, int i6, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i4 = this.f777i;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        int i7 = this.f777i;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        String string;
        String string2;
        int i7 = this.f777i;
        int i8 = 0;
        Context context = this.f779k;
        String str = "";
        C0214O0 c0214o0 = this.f778j;
        switch (i7) {
            case 0:
                String str2 = c0214o0.f734a;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                c0214o0.f740g = string;
                SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString("flutter.feature_config_floatpin_text_" + str2, string);
                String string3 = sharedPreferences.getString("flutter.feature_config_floatpin_saved_ids", "");
                str = string3 != null ? string3 : "";
                ArrayList arrayList = str.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(str, new String[]{","}, 6));
                if (string.length() > 0) {
                    if (!arrayList.contains(str2)) {
                        arrayList.add(str2);
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            if (((String) obj).length() > 0) {
                                arrayList2.add(obj);
                            }
                        }
                        editorEdit.putString("flutter.feature_config_floatpin_saved_ids", AbstractC2349l.m4551W(arrayList2, ",", null, null, null, 62));
                    }
                } else if (arrayList.contains(str2)) {
                    arrayList.remove(str2);
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = arrayList.size();
                    while (i8 < size2) {
                        Object obj2 = arrayList.get(i8);
                        i8++;
                        if (((String) obj2).length() > 0) {
                            arrayList3.add(obj2);
                        }
                    }
                    editorEdit.putString("flutter.feature_config_floatpin_saved_ids", AbstractC2349l.m4551W(arrayList3, ",", null, null, null, 62));
                }
                editorEdit.apply();
                MainActivity mainActivity = MainActivity.f6823T;
                AbstractC0388i.m913L();
                break;
            default:
                if (charSequence != null && (string2 = charSequence.toString()) != null) {
                    str = string2;
                }
                c0214o0.f741h = str;
                context.getSharedPreferences("FlutterSharedPreferences", 0).edit().putString("flutter.feature_config_floatpin_title_" + c0214o0.f734a, str).apply();
                MainActivity mainActivity2 = MainActivity.f6823T;
                AbstractC0388i.m913L();
                break;
        }
    }
}
