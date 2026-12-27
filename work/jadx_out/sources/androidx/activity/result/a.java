package androidx.activity.result;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.h;

/* loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new h(4);

    /* renamed from: k, reason: collision with root package name */
    public final int f4815k;

    /* renamed from: l, reason: collision with root package name */
    public final Intent f4816l;

    public a(int i6, Intent intent) {
        this.f4815k = i6;
        this.f4816l = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i6 = this.f4815k;
        if (i6 != -1) {
            if (i6 != 0) {
                str = String.valueOf(i6);
            } else {
                str = "RESULT_CANCELED";
            }
        } else {
            str = "RESULT_OK";
        }
        sb.append(str);
        sb.append(", data=");
        sb.append(this.f4816l);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int i7;
        parcel.writeInt(this.f4815k);
        Intent intent = this.f4816l;
        if (intent == null) {
            i7 = 0;
        } else {
            i7 = 1;
        }
        parcel.writeInt(i7);
        if (intent != null) {
            intent.writeToParcel(parcel, i6);
        }
    }

    public a(Parcel parcel) {
        this.f4815k = parcel.readInt();
        this.f4816l = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
