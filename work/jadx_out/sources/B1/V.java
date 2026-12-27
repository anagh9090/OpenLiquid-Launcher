package B1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.InterfaceC0247Aa;

/* loaded from: classes.dex */
public final class V extends AbstractC1379w5 implements X {
    @Override // B1.X
    public final InterfaceC0247Aa getAdapterCreator() {
        Parcel f0 = f0(Q(), 2);
        InterfaceC0247Aa G32 = BinderC1479ya.G3(f0.readStrongBinder());
        f0.recycle();
        return G32;
    }

    @Override // B1.X
    public final H0 getLiteSdkVersion() {
        Parcel f0 = f0(Q(), 1);
        H0 h02 = (H0) AbstractC1467y5.a(f0, H0.CREATOR);
        f0.recycle();
        return h02;
    }
}
