package androidx.core.graphics.drawable;

import D0.a;
import D0.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f5894a = aVar.f(iconCompat.f5894a, 1);
        byte[] bArr = iconCompat.f5896c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f5896c = bArr;
        iconCompat.f5897d = aVar.g(iconCompat.f5897d, 3);
        iconCompat.e = aVar.f(iconCompat.e, 4);
        iconCompat.f5898f = aVar.f(iconCompat.f5898f, 5);
        iconCompat.g = (ColorStateList) aVar.g(iconCompat.g, 6);
        String str = iconCompat.f5900i;
        if (aVar.e(7)) {
            str = ((b) aVar).e.readString();
        }
        iconCompat.f5900i = str;
        String str2 = iconCompat.f5901j;
        if (aVar.e(8)) {
            str2 = ((b) aVar).e.readString();
        }
        iconCompat.f5901j = str2;
        iconCompat.f5899h = PorterDuff.Mode.valueOf(iconCompat.f5900i);
        switch (iconCompat.f5894a) {
            case -1:
                Parcelable parcelable = iconCompat.f5897d;
                if (parcelable != null) {
                    iconCompat.f5895b = parcelable;
                    return iconCompat;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f5897d;
                if (parcelable2 != null) {
                    iconCompat.f5895b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f5896c;
                iconCompat.f5895b = bArr3;
                iconCompat.f5894a = 3;
                iconCompat.e = 0;
                iconCompat.f5898f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f5896c, Charset.forName("UTF-16"));
                iconCompat.f5895b = str3;
                if (iconCompat.f5894a == 2 && iconCompat.f5901j == null) {
                    iconCompat.f5901j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f5895b = iconCompat.f5896c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f5900i = iconCompat.f5899h.name();
        switch (iconCompat.f5894a) {
            case -1:
                iconCompat.f5897d = (Parcelable) iconCompat.f5895b;
                break;
            case 1:
            case 5:
                iconCompat.f5897d = (Parcelable) iconCompat.f5895b;
                break;
            case 2:
                iconCompat.f5896c = ((String) iconCompat.f5895b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f5896c = (byte[]) iconCompat.f5895b;
                break;
            case 4:
            case 6:
                iconCompat.f5896c = iconCompat.f5895b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i6 = iconCompat.f5894a;
        if (-1 != i6) {
            aVar.j(i6, 1);
        }
        byte[] bArr = iconCompat.f5896c;
        if (bArr != null) {
            aVar.i(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f5897d;
        if (parcelable != null) {
            aVar.i(3);
            ((b) aVar).e.writeParcelable(parcelable, 0);
        }
        int i7 = iconCompat.e;
        if (i7 != 0) {
            aVar.j(i7, 4);
        }
        int i8 = iconCompat.f5898f;
        if (i8 != 0) {
            aVar.j(i8, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            aVar.i(6);
            ((b) aVar).e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f5900i;
        if (str != null) {
            aVar.i(7);
            ((b) aVar).e.writeString(str);
        }
        String str2 = iconCompat.f5901j;
        if (str2 != null) {
            aVar.i(8);
            ((b) aVar).e.writeString(str2);
        }
    }
}
