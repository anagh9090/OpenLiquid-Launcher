package com.google.android.gms.auth.api.signin;

import A1.j;
import W1.w;
import X1.a;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.i;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class GoogleSignInAccount extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new j(11);

    /* renamed from: k, reason: collision with root package name */
    public final int f7083k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7084l;

    /* renamed from: m, reason: collision with root package name */
    public final String f7085m;

    /* renamed from: n, reason: collision with root package name */
    public final String f7086n;

    /* renamed from: o, reason: collision with root package name */
    public final String f7087o;

    /* renamed from: p, reason: collision with root package name */
    public final Uri f7088p;

    /* renamed from: q, reason: collision with root package name */
    public String f7089q;

    /* renamed from: r, reason: collision with root package name */
    public final long f7090r;

    /* renamed from: s, reason: collision with root package name */
    public final String f7091s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f7092t;

    /* renamed from: u, reason: collision with root package name */
    public final String f7093u;

    /* renamed from: v, reason: collision with root package name */
    public final String f7094v;

    /* renamed from: w, reason: collision with root package name */
    public final HashSet f7095w = new HashSet();

    public GoogleSignInAccount(int i6, String str, String str2, String str3, String str4, Uri uri, String str5, long j6, String str6, ArrayList arrayList, String str7, String str8) {
        this.f7083k = i6;
        this.f7084l = str;
        this.f7085m = str2;
        this.f7086n = str3;
        this.f7087o = str4;
        this.f7088p = uri;
        this.f7089q = str5;
        this.f7090r = j6;
        this.f7091s = str6;
        this.f7092t = arrayList;
        this.f7093u = str7;
        this.f7094v = str8;
    }

    public static GoogleSignInAccount b(String str) {
        Uri uri;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        if (!TextUtils.isEmpty(optString)) {
            uri = Uri.parse(optString);
        } else {
            uri = null;
        }
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            hashSet.add(new Scope(1, jSONArray.getString(i6)));
        }
        String optString2 = jSONObject.optString("id");
        if (jSONObject.has("tokenId")) {
            str2 = jSONObject.optString("tokenId");
        } else {
            str2 = null;
        }
        if (jSONObject.has("email")) {
            str3 = jSONObject.optString("email");
        } else {
            str3 = null;
        }
        if (jSONObject.has("displayName")) {
            str4 = jSONObject.optString("displayName");
        } else {
            str4 = null;
        }
        if (jSONObject.has("givenName")) {
            str5 = jSONObject.optString("givenName");
        } else {
            str5 = null;
        }
        if (jSONObject.has("familyName")) {
            str6 = jSONObject.optString("familyName");
        } else {
            str6 = null;
        }
        String string = jSONObject.getString("obfuscatedIdentifier");
        w.c(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, optString2, str2, str3, str4, uri, null, parseLong, string, new ArrayList(hashSet), str5, str6);
        if (jSONObject.has("serverAuthCode")) {
            str7 = jSONObject.optString("serverAuthCode");
        }
        googleSignInAccount.f7089q = str7;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof GoogleSignInAccount) {
                    GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
                    if (googleSignInAccount.f7091s.equals(this.f7091s)) {
                        HashSet hashSet = new HashSet(googleSignInAccount.f7092t);
                        hashSet.addAll(googleSignInAccount.f7095w);
                        HashSet hashSet2 = new HashSet(this.f7092t);
                        hashSet2.addAll(this.f7095w);
                        if (hashSet.equals(hashSet2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f7091s.hashCode() + 527) * 31;
        HashSet hashSet = new HashSet(this.f7092t);
        hashSet.addAll(this.f7095w);
        return hashSet.hashCode() + hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        i.f0(parcel, 1, 4);
        parcel.writeInt(this.f7083k);
        i.W(parcel, 2, this.f7084l);
        i.W(parcel, 3, this.f7085m);
        i.W(parcel, 4, this.f7086n);
        i.W(parcel, 5, this.f7087o);
        i.V(parcel, 6, this.f7088p, i6);
        i.W(parcel, 7, this.f7089q);
        i.f0(parcel, 8, 8);
        parcel.writeLong(this.f7090r);
        i.W(parcel, 9, this.f7091s);
        i.a0(parcel, 10, this.f7092t);
        i.W(parcel, 11, this.f7093u);
        i.W(parcel, 12, this.f7094v);
        i.d0(parcel, b02);
    }
}
