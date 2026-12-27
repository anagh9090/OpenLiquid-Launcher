package T1;

import W1.u;
import android.os.Parcel;
import android.os.RemoteException;
import i2.AbstractBinderC1824a;
import i2.AbstractC1825b;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class n extends AbstractBinderC1824a implements u {

    /* renamed from: l, reason: collision with root package name */
    public final int f3205l;

    public n(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 0);
        if (bArr.length == 25) {
            this.f3205l = Arrays.hashCode(bArr);
            return;
        }
        throw new IllegalArgumentException();
    }

    public static byte[] A2(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public abstract byte[] U2();

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof u)) {
            try {
                u uVar = (u) obj;
                if (((n) uVar).f3205l == this.f3205l) {
                    return Arrays.equals(U2(), (byte[]) d2.b.U2(new d2.b(((n) uVar).U2())));
                }
                return false;
            } catch (RemoteException unused) {
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3205l;
    }

    @Override // i2.AbstractBinderC1824a
    public final boolean s2(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.f3205l);
            return true;
        }
        d2.b bVar = new d2.b(U2());
        parcel2.writeNoException();
        AbstractC1825b.c(parcel2, bVar);
        return true;
    }
}
