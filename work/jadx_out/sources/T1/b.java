package T1;

import W1.w;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.C0898l7;
import java.util.Arrays;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class b extends X1.a {

    /* renamed from: k, reason: collision with root package name */
    public final int f3176k;

    /* renamed from: l, reason: collision with root package name */
    public final int f3177l;

    /* renamed from: m, reason: collision with root package name */
    public final PendingIntent f3178m;

    /* renamed from: n, reason: collision with root package name */
    public final String f3179n;

    /* renamed from: o, reason: collision with root package name */
    public static final b f3175o = new b(0);
    public static final Parcelable.Creator<b> CREATOR = new A1.j(12);

    public b(int i6, int i7, PendingIntent pendingIntent, String str) {
        this.f3176k = i6;
        this.f3177l = i7;
        this.f3178m = pendingIntent;
        this.f3179n = str;
    }

    public static String b(int i6) {
        if (i6 != 99) {
            if (i6 != 1500) {
                switch (i6) {
                    case -1:
                        return "UNKNOWN";
                    case 0:
                        return "SUCCESS";
                    case 1:
                        return "SERVICE_MISSING";
                    case 2:
                        return "SERVICE_VERSION_UPDATE_REQUIRED";
                    case 3:
                        return "SERVICE_DISABLED";
                    case 4:
                        return "SIGN_IN_REQUIRED";
                    case 5:
                        return "INVALID_ACCOUNT";
                    case 6:
                        return "RESOLUTION_REQUIRED";
                    case 7:
                        return "NETWORK_ERROR";
                    case 8:
                        return "INTERNAL_ERROR";
                    case 9:
                        return "SERVICE_INVALID";
                    case 10:
                        return "DEVELOPER_ERROR";
                    case 11:
                        return "LICENSE_CHECK_FAILED";
                    default:
                        switch (i6) {
                            case 13:
                                return "CANCELED";
                            case 14:
                                return "TIMEOUT";
                            case 15:
                                return "INTERRUPTED";
                            case 16:
                                return "API_UNAVAILABLE";
                            case 17:
                                return "SIGN_IN_FAILED";
                            case 18:
                                return "SERVICE_UPDATING";
                            case 19:
                                return "SERVICE_MISSING_PERMISSION";
                            case 20:
                                return "RESTRICTED_PROFILE";
                            case C0898l7.zzm /* 21 */:
                                return "API_VERSION_UPDATE_REQUIRED";
                            case 22:
                                return "RESOLUTION_ACTIVITY_NOT_FOUND";
                            case 23:
                                return "API_DISABLED";
                            case 24:
                                return "API_DISABLED_FOR_CONNECTION";
                            default:
                                return AbstractC1854a.n(i6, "UNKNOWN_ERROR_CODE(", ")");
                        }
                }
            }
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        return "UNFINISHED";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f3177l == bVar.f3177l && w.g(this.f3178m, bVar.f3178m) && w.g(this.f3179n, bVar.f3179n)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3177l), this.f3178m, this.f3179n});
    }

    public final String toString() {
        m2.h hVar = new m2.h(this);
        hVar.b(b(this.f3177l), "statusCode");
        hVar.b(this.f3178m, "resolution");
        hVar.b(this.f3179n, "message");
        return hVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f3176k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f3177l);
        android.support.v4.media.session.i.V(parcel, 3, this.f3178m, i6);
        android.support.v4.media.session.i.W(parcel, 4, this.f3179n);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    public b(int i6) {
        this(1, i6, null, null);
    }

    public b(int i6, PendingIntent pendingIntent) {
        this(1, i6, pendingIntent, null);
    }
}
