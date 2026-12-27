package A1;

import W1.C;
import W1.C0141f;
import W1.C0142g;
import W1.C0143h;
import W1.s;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.C0898l7;

/* loaded from: classes.dex */
public final class j implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43a;

    public /* synthetic */ j(int i6) {
        this.f43a = i6;
    }

    public static void a(C0143h c0143h, Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(c0143h.f3872k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(c0143h.f3873l);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(c0143h.f3874m);
        android.support.v4.media.session.i.W(parcel, 4, c0143h.f3875n);
        android.support.v4.media.session.i.U(parcel, 5, c0143h.f3876o);
        android.support.v4.media.session.i.Z(parcel, 6, c0143h.f3877p, i6);
        android.support.v4.media.session.i.S(parcel, 7, c0143h.f3878q);
        android.support.v4.media.session.i.V(parcel, 8, c0143h.f3879r, i6);
        android.support.v4.media.session.i.Z(parcel, 10, c0143h.f3880s, i6);
        android.support.v4.media.session.i.Z(parcel, 11, c0143h.f3881t, i6);
        android.support.v4.media.session.i.f0(parcel, 12, 4);
        parcel.writeInt(c0143h.f3882u ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 13, 4);
        parcel.writeInt(c0143h.f3883v);
        boolean z5 = c0143h.f3884w;
        android.support.v4.media.session.i.f0(parcel, 14, 4);
        parcel.writeInt(z5 ? 1 : 0);
        android.support.v4.media.session.i.W(parcel, 15, c0143h.f3885x);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 775
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:64)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r30) {
        /*
            Method dump skipped, instructions count: 2652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A1.j.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i6) {
        switch (this.f43a) {
            case 0:
                return new i[i6];
            case 1:
                return new C1.a[i6];
            case 2:
                return new ParcelImpl[i6];
            case 3:
                return new D1.c[i6];
            case 4:
                return new AdOverlayInfoParcel[i6];
            case 5:
                return new E1.a[i6];
            case 6:
                return new G3.h[i6];
            case 7:
                return new G3.j[i6];
            case 8:
                return new H3.h[i6];
            case 9:
                return new Q1.c[i6];
            case 10:
                return new R.i[i6];
            case 11:
                return new GoogleSignInAccount[i6];
            case 12:
                return new T1.b[i6];
            case 13:
                return new T1.d[i6];
            case 14:
                return new Scope[i6];
            case 15:
                return new Status[i6];
            case 16:
                return new C0141f[i6];
            case 17:
                return new W1.n[i6];
            case 18:
                return new W1.k[i6];
            case 19:
                return new W1.r[i6];
            case 20:
                return new s[i6];
            case C0898l7.zzm /* 21 */:
                return new W1.m[i6];
            case 22:
                return new C[i6];
            case 23:
                return new C0142g[i6];
            case 24:
                return new C0143h[i6];
            case 25:
                return new MediaBrowserCompat$MediaItem[i6];
            case 26:
                return new MediaDescriptionCompat[i6];
            case 27:
                return new MediaMetadataCompat[i6];
            case 28:
                return new RatingCompat[i6];
            default:
                return new MediaSessionCompat$QueueItem[i6];
        }
    }
}
