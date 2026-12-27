package F;

import E.c;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.core.content.UnusedAppRestrictionsBackportService;

/* loaded from: classes.dex */
public final class b extends Binder implements c {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ UnusedAppRestrictionsBackportService f1192k;

    public b(UnusedAppRestrictionsBackportService unusedAppRestrictionsBackportService) {
        this.f1192k = unusedAppRestrictionsBackportService;
        attachInterface(this, c.f1032b);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [E.a, java.lang.Object] */
    @Override // android.os.Binder
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        E.b bVar;
        String str = c.f1032b;
        if (i6 >= 1 && i6 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i6 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i6 != 1) {
            return super.onTransact(i6, parcel, parcel2, i7);
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            bVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(E.b.f1031a);
            if (queryLocalInterface != null && (queryLocalInterface instanceof E.b)) {
                bVar = (E.b) queryLocalInterface;
            } else {
                ?? obj = new Object();
                obj.f1030k = readStrongBinder;
                bVar = obj;
            }
        }
        if (bVar == null) {
            return true;
        }
        this.f1192k.a();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
