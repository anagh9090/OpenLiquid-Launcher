package androidx.core.app;

import D0.a;
import D0.b;
import D0.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVar = remoteActionCompat.f5881a;
        boolean z5 = true;
        if (aVar.e(1)) {
            cVar = aVar.h();
        }
        remoteActionCompat.f5881a = (IconCompat) cVar;
        CharSequence charSequence = remoteActionCompat.f5882b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).e);
        }
        remoteActionCompat.f5882b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f5883c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).e);
        }
        remoteActionCompat.f5883c = charSequence2;
        remoteActionCompat.f5884d = (PendingIntent) aVar.g(remoteActionCompat.f5884d, 4);
        boolean z6 = remoteActionCompat.e;
        if (aVar.e(5)) {
            if (((b) aVar).e.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        remoteActionCompat.e = z6;
        boolean z7 = remoteActionCompat.f5885f;
        if (!aVar.e(6)) {
            z5 = z7;
        } else if (((b) aVar).e.readInt() == 0) {
            z5 = false;
        }
        remoteActionCompat.f5885f = z5;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f5881a;
        aVar.i(1);
        aVar.k(iconCompat);
        CharSequence charSequence = remoteActionCompat.f5882b;
        aVar.i(2);
        Parcel parcel = ((b) aVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f5883c;
        aVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f5884d;
        aVar.i(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z5 = remoteActionCompat.e;
        aVar.i(5);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = remoteActionCompat.f5885f;
        aVar.i(6);
        parcel.writeInt(z6 ? 1 : 0);
    }
}
