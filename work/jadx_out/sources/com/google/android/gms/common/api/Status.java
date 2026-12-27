package com.google.android.gms.common.api;

import A1.j;
import T1.b;
import W1.w;
import X1.a;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.i;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.Up;
import java.util.Arrays;
import m2.h;

/* loaded from: classes.dex */
public final class Status extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new j(15);

    /* renamed from: k, reason: collision with root package name */
    public final int f7100k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7101l;

    /* renamed from: m, reason: collision with root package name */
    public final PendingIntent f7102m;

    /* renamed from: n, reason: collision with root package name */
    public final b f7103n;

    public Status(int i6, String str, PendingIntent pendingIntent, b bVar) {
        this.f7100k = i6;
        this.f7101l = str;
        this.f7102m = pendingIntent;
        this.f7103n = bVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        if (this.f7100k != status.f7100k || !w.g(this.f7101l, status.f7101l) || !w.g(this.f7102m, status.f7102m) || !w.g(this.f7103n, status.f7103n)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7100k), this.f7101l, this.f7102m, this.f7103n});
    }

    public final String toString() {
        h hVar = new h(this);
        String str = this.f7101l;
        if (str == null) {
            int i6 = this.f7100k;
            switch (i6) {
                case -1:
                    str = "SUCCESS_CACHE";
                    break;
                case 0:
                    str = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    str = Up.j(i6, "unknown status code: ");
                    break;
                case 2:
                    str = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    str = "SERVICE_DISABLED";
                    break;
                case 4:
                    str = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    str = "INVALID_ACCOUNT";
                    break;
                case 6:
                    str = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    str = "NETWORK_ERROR";
                    break;
                case 8:
                    str = "INTERNAL_ERROR";
                    break;
                case 10:
                    str = "DEVELOPER_ERROR";
                    break;
                case 13:
                    str = "ERROR";
                    break;
                case 14:
                    str = "INTERRUPTED";
                    break;
                case 15:
                    str = "TIMEOUT";
                    break;
                case 16:
                    str = "CANCELED";
                    break;
                case 17:
                    str = "API_NOT_CONNECTED";
                    break;
                case 18:
                    str = "DEAD_CLIENT";
                    break;
                case 19:
                    str = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    str = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case C0898l7.zzm /* 21 */:
                    str = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    str = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        hVar.b(str, "statusCode");
        hVar.b(this.f7102m, "resolution");
        return hVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        i.f0(parcel, 1, 4);
        parcel.writeInt(this.f7100k);
        i.W(parcel, 2, this.f7101l);
        i.V(parcel, 3, this.f7102m, i6);
        i.V(parcel, 4, this.f7103n, i6);
        i.d0(parcel, b02);
    }
}
