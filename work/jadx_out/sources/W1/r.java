package W1;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* loaded from: classes.dex */
public final class r extends X1.a {
    public static final Parcelable.Creator<r> CREATOR = new A1.j(19);

    /* renamed from: k, reason: collision with root package name */
    public final int f3912k;

    /* renamed from: l, reason: collision with root package name */
    public final Account f3913l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3914m;

    /* renamed from: n, reason: collision with root package name */
    public final GoogleSignInAccount f3915n;

    public r(int i6, Account account, int i7, GoogleSignInAccount googleSignInAccount) {
        this.f3912k = i6;
        this.f3913l = account;
        this.f3914m = i7;
        this.f3915n = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f3912k);
        android.support.v4.media.session.i.V(parcel, 2, this.f3913l, i6);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f3914m);
        android.support.v4.media.session.i.V(parcel, 4, this.f3915n, i6);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
