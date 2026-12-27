package android.support.v4.media.session;

import D.z;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import android.support.v4.media.MediaMetadataCompat;
import androidx.browser.trusted.TrustedWebActivityService;
import b.InterfaceC0212a;
import com.google.android.gms.common.api.Status;
import com.luutinhit.launcher6.compat.u;
import g2.AbstractC1766a;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class d extends Binder implements IInterface {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4763k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final Object f4764l;

    public d(r2.g gVar) {
        this.f4764l = gVar;
        attachInterface(this, "com.google.android.gms.appset.internal.IAppSetIdCallback");
    }

    public void O() {
        TrustedWebActivityService trustedWebActivityService = (TrustedWebActivityService) this.f4764l;
        int i6 = trustedWebActivityService.f5301l;
        if (i6 != -1) {
            if (i6 == Binder.getCallingUid()) {
            } else {
                throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
            }
        } else {
            trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
            trustedWebActivityService.b();
            throw null;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i6 = this.f4763k;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0089, code lost:
    
        r12 = r4.f5300k.getNotificationChannel(androidx.browser.trusted.TrustedWebActivityService.a(r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0099, code lost:
    
        if (r12 != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ac, code lost:
    
        if (r12 != 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x020d, code lost:
    
        if (super.onTransact(r12, r13, r14, r15) != false) goto L94;
     */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        Status createFromParcel;
        Q1.c createFromParcel2;
        IInterface queryLocalInterface;
        Bundle bundle;
        NotificationChannel notificationChannel;
        int importance;
        NotificationChannel notificationChannel2;
        int importance2;
        StatusBarNotification[] activeNotifications;
        NotificationChannel notificationChannel3;
        int importance3;
        Q1.b bVar = null;
        Bundle bundle2 = null;
        Bundle bundle3 = null;
        Notification notification = null;
        boolean z5 = false;
        switch (this.f4763k) {
            case 0:
                if (i6 != 1598968902) {
                    switch (i6) {
                        case 1:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            parcel.readString();
                            if (parcel.readInt() != 0) {
                            }
                            if (((WeakReference) this.f4764l).get() == null) {
                                return true;
                            }
                            throw new ClassCastException();
                        case 2:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            throw new AssertionError();
                        case 3:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            if (parcel.readInt() != 0) {
                                PlaybackStateCompat.CREATOR.createFromParcel(parcel);
                            }
                            if (((WeakReference) this.f4764l).get() == null) {
                                return true;
                            }
                            throw new ClassCastException();
                        case 4:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            if (parcel.readInt() != 0) {
                                MediaMetadataCompat.CREATOR.createFromParcel(parcel);
                            }
                            throw new AssertionError();
                        case 5:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                            throw new AssertionError();
                        case 6:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            if (parcel.readInt() != 0) {
                            }
                            throw new AssertionError();
                        case 7:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            if (parcel.readInt() != 0) {
                            }
                            throw new AssertionError();
                        case 8:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            if (parcel.readInt() != 0) {
                                ParcelableVolumeInfo.CREATOR.createFromParcel(parcel);
                            }
                            throw new AssertionError();
                        case 9:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            parcel.readInt();
                            if (((WeakReference) this.f4764l).get() == null) {
                                return true;
                            }
                            throw new ClassCastException();
                        case 10:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            parcel.readInt();
                            return true;
                        case 11:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            parcel.readInt();
                            if (((WeakReference) this.f4764l).get() == null) {
                                return true;
                            }
                            throw new ClassCastException();
                        case 12:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            parcel.readInt();
                            if (((WeakReference) this.f4764l).get() == null) {
                                return true;
                            }
                            throw new ClassCastException();
                        case 13:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            if (((WeakReference) this.f4764l).get() == null) {
                                return true;
                            }
                            throw new ClassCastException();
                        default:
                            return super.onTransact(i6, parcel, parcel2, i7);
                    }
                }
                parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            case 1:
                if (i6 > 16777215) {
                    break;
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (i6 != 1) {
                    return false;
                }
                Parcelable.Creator<Status> creator = Status.CREATOR;
                int i8 = AbstractC1766a.f21492a;
                if (parcel.readInt() == 0) {
                    createFromParcel = null;
                } else {
                    createFromParcel = creator.createFromParcel(parcel);
                }
                Status status = createFromParcel;
                Parcelable.Creator<Q1.c> creator2 = Q1.c.CREATOR;
                if (parcel.readInt() == 0) {
                    createFromParcel2 = null;
                } else {
                    createFromParcel2 = creator2.createFromParcel(parcel);
                }
                Q1.c cVar = createFromParcel2;
                if (cVar != null) {
                    bVar = new Q1.b(cVar.f2703k, cVar.f2704l);
                }
                r2.g gVar = (r2.g) this.f4764l;
                if (status.f7100k <= 0) {
                    gVar.b(bVar);
                } else {
                    gVar.a(new U1.d(status));
                }
                return true;
            default:
                TrustedWebActivityService trustedWebActivityService = (TrustedWebActivityService) this.f4764l;
                if (i6 != 9) {
                    if (i6 != 1598968902) {
                        switch (i6) {
                            case 2:
                                parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                                if (parcel.readInt() != 0) {
                                    bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                                } else {
                                    bundle = null;
                                }
                                O();
                                com.bumptech.glide.d.o("android.support.customtabs.trusted.PLATFORM_TAG", bundle);
                                com.bumptech.glide.d.o("android.support.customtabs.trusted.PLATFORM_ID", bundle);
                                com.bumptech.glide.d.o("android.support.customtabs.trusted.NOTIFICATION", bundle);
                                com.bumptech.glide.d.o("android.support.customtabs.trusted.CHANNEL_NAME", bundle);
                                String string = bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG");
                                int i9 = bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID");
                                Notification notification2 = (Notification) bundle.getParcelable("android.support.customtabs.trusted.NOTIFICATION");
                                String string2 = bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME");
                                if (trustedWebActivityService.f5300k != null) {
                                    if (new z(trustedWebActivityService).a()) {
                                        if (Build.VERSION.SDK_INT >= 26) {
                                            String a6 = TrustedWebActivityService.a(string2);
                                            NotificationManager notificationManager = trustedWebActivityService.f5300k;
                                            notificationManager.createNotificationChannel(org.lsposed.hiddenapibypass.h.c(a6, string2));
                                            notificationChannel = notificationManager.getNotificationChannel(a6);
                                            importance = notificationChannel.getImportance();
                                            if (importance != 0) {
                                                Notification.Builder c6 = u.c(trustedWebActivityService, notification2);
                                                c6.setChannelId(a6);
                                                notification = c6.build();
                                            }
                                            notificationChannel2 = trustedWebActivityService.f5300k.getNotificationChannel(a6);
                                            if (notificationChannel2 != null) {
                                                importance2 = notificationChannel2.getImportance();
                                                break;
                                            }
                                            notification2 = notification;
                                        }
                                        trustedWebActivityService.f5300k.notify(string, i9, notification2);
                                        z5 = true;
                                    }
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", z5);
                                    parcel2.writeNoException();
                                    parcel2.writeInt(1);
                                    bundle4.writeToParcel(parcel2, 1);
                                    return true;
                                }
                                throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
                            case 3:
                                parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                                if (parcel.readInt() != 0) {
                                    bundle3 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                                }
                                O();
                                com.bumptech.glide.d.o("android.support.customtabs.trusted.PLATFORM_TAG", bundle3);
                                com.bumptech.glide.d.o("android.support.customtabs.trusted.PLATFORM_ID", bundle3);
                                String string3 = bundle3.getString("android.support.customtabs.trusted.PLATFORM_TAG");
                                int i10 = bundle3.getInt("android.support.customtabs.trusted.PLATFORM_ID");
                                NotificationManager notificationManager2 = trustedWebActivityService.f5300k;
                                if (notificationManager2 != null) {
                                    notificationManager2.cancel(string3, i10);
                                    parcel2.writeNoException();
                                    return true;
                                }
                                throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
                            case 4:
                                parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                                O();
                                int c7 = trustedWebActivityService.c();
                                parcel2.writeNoException();
                                parcel2.writeInt(c7);
                                return true;
                            case 5:
                                parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                                O();
                                NotificationManager notificationManager3 = trustedWebActivityService.f5300k;
                                if (notificationManager3 != null) {
                                    if (Build.VERSION.SDK_INT >= 23) {
                                        activeNotifications = notificationManager3.getActiveNotifications();
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS", activeNotifications);
                                        parcel2.writeNoException();
                                        parcel2.writeInt(1);
                                        bundle5.writeToParcel(parcel2, 1);
                                        return true;
                                    }
                                    throw new IllegalStateException("onGetActiveNotifications cannot be called pre-M.");
                                }
                                throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
                            case 6:
                                parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                                if (parcel.readInt() != 0) {
                                    bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                                }
                                O();
                                com.bumptech.glide.d.o("android.support.customtabs.trusted.CHANNEL_NAME", bundle2);
                                String string4 = bundle2.getString("android.support.customtabs.trusted.CHANNEL_NAME");
                                if (trustedWebActivityService.f5300k != null) {
                                    if (new z(trustedWebActivityService).a()) {
                                        if (Build.VERSION.SDK_INT >= 26 && notificationChannel3 != null) {
                                            importance3 = notificationChannel3.getImportance();
                                            break;
                                        }
                                        z5 = true;
                                    }
                                    Bundle bundle6 = new Bundle();
                                    bundle6.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", z5);
                                    parcel2.writeNoException();
                                    parcel2.writeInt(1);
                                    bundle6.writeToParcel(parcel2, 1);
                                    return true;
                                }
                                throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
                            case 7:
                                parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                                O();
                                int c8 = trustedWebActivityService.c();
                                Bundle bundle7 = new Bundle();
                                if (c8 != -1) {
                                    bundle7.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(trustedWebActivityService.getResources(), c8));
                                }
                                parcel2.writeNoException();
                                parcel2.writeInt(1);
                                bundle7.writeToParcel(parcel2, 1);
                                return true;
                            default:
                                return super.onTransact(i6, parcel, parcel2, i7);
                        }
                    }
                    parcel2.writeString("android.support.customtabs.trusted.ITrustedWebActivityService");
                    return true;
                }
                parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                parcel.readString();
                if (parcel.readInt() != 0) {
                }
                IBinder readStrongBinder = parcel.readStrongBinder();
                O();
                if (readStrongBinder != null && (queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.customtabs.trusted.ITrustedWebActivityCallback")) != null && (queryLocalInterface instanceof InterfaceC0212a)) {
                }
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
        }
    }

    public d() {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.f4764l = new WeakReference(null);
    }

    public d(TrustedWebActivityService trustedWebActivityService) {
        this.f4764l = trustedWebActivityService;
        attachInterface(this, "android.support.customtabs.trusted.ITrustedWebActivityService");
    }
}
