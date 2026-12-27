package s0;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;

/* renamed from: s0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC2108j extends Binder implements InterfaceC2105g {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f23938k;

    public BinderC2108j(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f23938k = multiInstanceInvalidationService;
        attachInterface(this, InterfaceC2105g.f23926j);
    }

    public final void O(int i6, String[] strArr) {
        I4.d.e(strArr, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f23938k;
        synchronized (multiInstanceInvalidationService.f6501m) {
            try {
                String str = (String) multiInstanceInvalidationService.f6500l.get(Integer.valueOf(i6));
                if (str == null) {
                    return;
                }
                int beginBroadcast = multiInstanceInvalidationService.f6501m.beginBroadcast();
                for (int i7 = 0; i7 < beginBroadcast; i7++) {
                    try {
                        Object broadcastCookie = multiInstanceInvalidationService.f6501m.getBroadcastCookie(i7);
                        I4.d.c(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                        Integer num = (Integer) broadcastCookie;
                        int intValue = num.intValue();
                        String str2 = (String) multiInstanceInvalidationService.f6500l.get(num);
                        if (i6 != intValue && str.equals(str2)) {
                            try {
                                ((InterfaceC2104f) multiInstanceInvalidationService.f6501m.getBroadcastItem(i7)).m1(strArr);
                            } catch (RemoteException unused) {
                            }
                        }
                    } finally {
                        multiInstanceInvalidationService.f6501m.finishBroadcast();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int Q(InterfaceC2104f interfaceC2104f, String str) {
        I4.d.e(interfaceC2104f, "callback");
        int i6 = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f23938k;
        synchronized (multiInstanceInvalidationService.f6501m) {
            try {
                int i7 = multiInstanceInvalidationService.f6499k + 1;
                multiInstanceInvalidationService.f6499k = i7;
                if (multiInstanceInvalidationService.f6501m.register(interfaceC2104f, Integer.valueOf(i7))) {
                    multiInstanceInvalidationService.f6500l.put(Integer.valueOf(i7), str);
                    i6 = i7;
                } else {
                    multiInstanceInvalidationService.f6499k--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i6;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [s0.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [s0.e, java.lang.Object] */
    @Override // android.os.Binder
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        String str = InterfaceC2105g.f23926j;
        if (i6 >= 1 && i6 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i6 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        InterfaceC2104f interfaceC2104f = null;
        InterfaceC2104f interfaceC2104f2 = null;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return super.onTransact(i6, parcel, parcel2, i7);
                }
                O(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(InterfaceC2104f.f23925i);
                if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC2104f)) {
                    interfaceC2104f2 = (InterfaceC2104f) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.f23924k = readStrongBinder;
                    interfaceC2104f2 = obj;
                }
            }
            int readInt = parcel.readInt();
            I4.d.e(interfaceC2104f2, "callback");
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.f23938k;
            synchronized (multiInstanceInvalidationService.f6501m) {
                multiInstanceInvalidationService.f6501m.unregister(interfaceC2104f2);
            }
            parcel2.writeNoException();
            return true;
        }
        IBinder readStrongBinder2 = parcel.readStrongBinder();
        if (readStrongBinder2 != null) {
            IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface(InterfaceC2104f.f23925i);
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof InterfaceC2104f)) {
                interfaceC2104f = (InterfaceC2104f) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.f23924k = readStrongBinder2;
                interfaceC2104f = obj2;
            }
        }
        int Q5 = Q(interfaceC2104f, parcel.readString());
        parcel2.writeNoException();
        parcel2.writeInt(Q5);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
