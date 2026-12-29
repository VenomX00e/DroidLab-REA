package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractC2526a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C0153a(4);

    /* JADX INFO: renamed from: i */
    public final int f6451i;

    /* JADX INFO: renamed from: j */
    public final String f6452j;

    /* JADX INFO: renamed from: k */
    public final String f6453k;

    /* JADX INFO: renamed from: l */
    public final String f6454l;

    /* JADX INFO: renamed from: m */
    public final String f6455m;

    /* JADX INFO: renamed from: n */
    public final Uri f6456n;

    /* JADX INFO: renamed from: o */
    public String f6457o;

    /* JADX INFO: renamed from: p */
    public final long f6458p;

    /* JADX INFO: renamed from: q */
    public final String f6459q;

    /* JADX INFO: renamed from: r */
    public final List f6460r;

    /* JADX INFO: renamed from: s */
    public final String f6461s;

    /* JADX INFO: renamed from: t */
    public final String f6462t;

    /* JADX INFO: renamed from: u */
    public final HashSet f6463u = new HashSet();

    public GoogleSignInAccount(int i4, String str, String str2, String str3, String str4, Uri uri, String str5, long j4, String str6, ArrayList arrayList, String str7, String str8) {
        this.f6451i = i4;
        this.f6452j = str;
        this.f6453k = str2;
        this.f6454l = str3;
        this.f6455m = str4;
        this.f6456n = uri;
        this.f6457o = str5;
        this.f6458p = j4;
        this.f6459q = str6;
        this.f6460r = arrayList;
        this.f6461s = str7;
        this.f6462t = str8;
    }

    /* JADX INFO: renamed from: a */
    public static GoogleSignInAccount m3776a(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j4 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i4 = 0; i4 < length; i4++) {
            hashSet.add(new Scope(1, jSONArray.getString(i4)));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        if (TextUtils.isEmpty(string)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j4, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f6457o = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.f6459q.equals(this.f6459q)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.f6460r);
        hashSet.addAll(googleSignInAccount.f6463u);
        HashSet hashSet2 = new HashSet(this.f6460r);
        hashSet2.addAll(this.f6463u);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int iHashCode = this.f6459q.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f6460r);
        hashSet.addAll(this.f6463u);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(this.f6451i);
        AbstractC2360w.m4622u(parcel, 2, this.f6452j);
        AbstractC2360w.m4622u(parcel, 3, this.f6453k);
        AbstractC2360w.m4622u(parcel, 4, this.f6454l);
        AbstractC2360w.m4622u(parcel, 5, this.f6455m);
        AbstractC2360w.m4621t(parcel, 6, this.f6456n, i4);
        AbstractC2360w.m4622u(parcel, 7, this.f6457o);
        AbstractC2360w.m4627z(parcel, 8, 8);
        parcel.writeLong(this.f6458p);
        AbstractC2360w.m4622u(parcel, 9, this.f6459q);
        AbstractC2360w.m4624w(parcel, 10, this.f6460r);
        AbstractC2360w.m4622u(parcel, 11, this.f6461s);
        AbstractC2360w.m4622u(parcel, 12, this.f6462t);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
