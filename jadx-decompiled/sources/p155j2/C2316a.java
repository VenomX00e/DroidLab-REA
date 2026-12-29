package p155j2;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Log;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.lightsourcelabs.droidlab.R;
import java.util.concurrent.CopyOnWriteArrayList;
import p157k.InterfaceC2376n;
import p157k.MenuC2371i;
import p159k1.C2412i;
import p176o.C2596e;
import p176o.C2604m;
import p187q1.C2815l;
import p214w1.InterfaceC3263d;

/* JADX INFO: renamed from: j2.a */
/* JADX INFO: loaded from: classes.dex */
public class C2316a implements InterfaceC2376n, InterfaceC3263d {

    /* JADX INFO: renamed from: j */
    public static C2316a f8047j;

    /* JADX INFO: renamed from: k */
    public static C2316a f8048k;

    /* JADX INFO: renamed from: l */
    public static C2316a f8049l;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8050i;

    public /* synthetic */ C2316a(int i4) {
        this.f8050i = i4;
    }

    /* JADX INFO: renamed from: e */
    private final void m4485e() {
    }

    /* JADX INFO: renamed from: g */
    private final void m4486g(int i4, Object obj) {
    }

    /* JADX INFO: renamed from: a */
    public Signature[] mo4487a(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // p157k.InterfaceC2376n
    /* JADX INFO: renamed from: b */
    public void mo4488b(MenuC2371i menuC2371i, boolean z4) {
    }

    /* JADX INFO: renamed from: c */
    public boolean mo4489c(CharSequence charSequence) {
        return false;
    }

    @Override // p157k.InterfaceC2376n
    /* JADX INFO: renamed from: d */
    public boolean mo4490d(MenuC2371i menuC2371i) {
        return false;
    }

    @Override // p214w1.InterfaceC3263d
    /* JADX INFO: renamed from: f */
    public void mo4491f() {
        switch (this.f8050i) {
            case 13:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // p214w1.InterfaceC3263d
    /* JADX INFO: renamed from: h */
    public void mo4492h(int i4, Object obj) {
        String str;
        switch (this.f8050i) {
            case 13:
                break;
            default:
                switch (i4) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i4 == 6 || i4 == 7 || i4 == 8) {
                    Log.e("ProfileInstaller", str, (Throwable) obj);
                } else {
                    Log.d("ProfileInstaller", str);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m4493i(Preference preference) {
        switch (this.f8050i) {
            case 11:
                EditTextPreference editTextPreference = (EditTextPreference) preference;
                if (TextUtils.isEmpty(null)) {
                    return editTextPreference.f6151i.getString(R.string.not_set);
                }
                return null;
            default:
                ListPreference listPreference = (ListPreference) preference;
                if (TextUtils.isEmpty(null)) {
                    return listPreference.f6151i.getString(R.string.not_set);
                }
                return null;
        }
    }

    public C2316a(C2815l c2815l) {
        this.f8050i = 8;
        new CopyOnWriteArrayList();
    }

    public C2316a() {
        this.f8050i = 22;
        new C2596e(0);
        new C2604m((Object) null);
    }
}
