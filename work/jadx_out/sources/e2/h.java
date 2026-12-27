package e2;

import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import d2.InterfaceC1722a;
import i2.AbstractC1825b;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class h extends AbstractC1379w5 {
    public final InterfaceC1722a F3(d2.b bVar, String str, int i6) {
        Parcel Q5 = Q();
        AbstractC1825b.c(Q5, bVar);
        Q5.writeString(str);
        Q5.writeInt(i6);
        return AbstractC1854a.k(O(Q5, 4));
    }

    public final InterfaceC1722a d3(d2.b bVar, String str, int i6) {
        Parcel Q5 = Q();
        AbstractC1825b.c(Q5, bVar);
        Q5.writeString(str);
        Q5.writeInt(i6);
        return AbstractC1854a.k(O(Q5, 2));
    }

    public final InterfaceC1722a w3(d2.b bVar, String str, int i6, d2.b bVar2) {
        Parcel Q5 = Q();
        AbstractC1825b.c(Q5, bVar);
        Q5.writeString(str);
        Q5.writeInt(i6);
        AbstractC1825b.c(Q5, bVar2);
        return AbstractC1854a.k(O(Q5, 8));
    }
}
