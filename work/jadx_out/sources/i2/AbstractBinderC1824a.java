package i2;

import A1.d;
import V1.y;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import h2.AbstractC1783a;
import k2.AbstractC1864a;
import k2.BinderC1865b;
import q2.e;

/* renamed from: i2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1824a extends Binder implements IInterface {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21840k;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i6 = this.f21840k;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (super.onTransact(r5, r6, r7, r8) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (super.onTransact(r5, r6, r7, r8) != false) goto L7;
     */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        Parcelable parcelable;
        boolean z5 = false;
        switch (this.f21840k) {
            case 0:
                if (i6 > 16777215) {
                    if (super.onTransact(i6, parcel, parcel2, i7)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return s2(i6, parcel, parcel2);
            case 1:
                if (i6 > 16777215) {
                    if (super.onTransact(i6, parcel, parcel2, i7)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return v2(parcel, i6);
            case 2:
                if (i6 > 16777215) {
                    break;
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                BinderC1865b binderC1865b = (BinderC1865b) this;
                if (i6 != 1) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                int i8 = AbstractC1864a.f21996a;
                if (parcel.readInt() == 0) {
                    parcelable = null;
                } else {
                    parcelable = (Parcelable) creator.createFromParcel(parcel);
                }
                Bundle bundle = (Bundle) parcelable;
                int dataAvail = parcel.dataAvail();
                if (dataAvail <= 0) {
                    binderC1865b.U2(bundle);
                    parcel2.writeNoException();
                    return true;
                }
                StringBuilder sb = new StringBuilder(56);
                sb.append("Parcel data not fully consumed, unread size: ");
                sb.append(dataAvail);
                throw new BadParcelableException(sb.toString());
            default:
                if (i6 > 16777215) {
                    break;
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                switch (i6) {
                    case 3:
                        break;
                    case 4:
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        break;
                    case 7:
                        break;
                    case 8:
                        e eVar = (e) AbstractC1783a.a(parcel, e.CREATOR);
                        y yVar = (y) this;
                        yVar.f3753m.post(new d(yVar, eVar, 22, z5));
                        break;
                    case 9:
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public boolean s2(int i6, Parcel parcel, Parcel parcel2) {
        return false;
    }

    public abstract boolean v2(Parcel parcel, int i6);

    public AbstractBinderC1824a(String str, int i6) {
        this.f21840k = i6;
        switch (i6) {
            case 1:
                attachInterface(this, str);
                return;
            default:
                attachInterface(this, str);
                return;
        }
    }
}
